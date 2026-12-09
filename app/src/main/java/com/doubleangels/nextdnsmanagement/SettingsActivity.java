package com.doubleangels.nextdnsmanagement;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.SwitchPreference;

import com.doubleangels.nextdnsmanagement.biometriclock.BiometricLock;
import com.doubleangels.nextdnsmanagement.sharedpreferences.SharedPreferencesManager;
import com.doubleangels.nextdnsmanagement.utils.ExternalLinkHandler;
import com.doubleangels.nextdnsmanagement.utils.InsetsHelper;

import java.util.Locale;

/**
 * Activity for application settings. It initializes shared preferences,
 * configures dark mode settings, and loads the SettingsFragment.
 */
public class SettingsActivity extends BaseActivity {

    /**
     * Called when the activity is created to initialize preferences and views.
     *
     * @param savedInstanceState Bundle containing saved state data, if any.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        setupInsets();

        if (SharedPreferencesManager.isInitialized()) {
            finishSettingsStartup();
        } else {
            AppStartupHelper.initializePreferencesAsync(this, null, this::finishSettingsStartup);
        }
    }

    private void finishSettingsStartup() {
        if (isFinishing()) {
            return;
        }
        setupDarkModeForActivity(SharedPreferencesManager.getString("dark_mode", "match"));
        initializeViews();
    }

    private void setupInsets() {
        View root = findViewById(R.id.root);
        InsetsHelper.installOnRoot(root);
        View settingsContainer = findViewById(R.id.settings);
        InsetsHelper.applySystemBarPadding(settingsContainer);
    }

    @Override
    protected void attachBaseContext(Context newBase) {
        // Retrieve the current configuration
        Configuration config = newBase.getResources().getConfiguration();
        // Get the primary locale from the configuration, or default if empty
        Locale newLocale = (!config.getLocales().isEmpty()) ? config.getLocales().get(0) : Locale.getDefault();
        // Create a new configuration overriding the locale
        Configuration overrideConfig = new Configuration(config);
        overrideConfig.setLocale(newLocale);
        // Create a localized context with the new configuration
        Context localizedContext = newBase.createConfigurationContext(overrideConfig);
        super.attachBaseContext(localizedContext);
    }

    /**
     * Configures the dark mode settings for the activity.
     *
     * @param darkMode The dark mode setting value from shared preferences.
     */
    public void setupDarkModeForActivity(String darkMode) {
        if (darkMode.contains("match")) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
        } else if (darkMode.contains("on")) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }
    }

    /**
     * Initializes the settings fragment view.
     */
    private void initializeViews() {
        // Replace the container with the SettingsFragment
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.settings, new SettingsFragment())
                .commit();
    }

    /**
     * Fragment for displaying and handling settings preferences.
     */
    public static class SettingsFragment extends PreferenceFragmentCompat {

        /**
         * Called during fragment creation to initialize the preference hierarchy from
         * an XML resource.
         *
         * @param savedInstanceState Saved state, if any.
         * @param rootKey            The key of the preference hierarchy.
         */
        @Override
        public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
            setPreferencesFromResource(R.xml.root_preferences, rootKey);
            if (!SharedPreferencesManager.isInitialized()) {
                return;
            }
            try {
                // Retrieve references to various preferences
                SwitchPreference appLockPreference = findPreference("app_lock_enable");
                ListPreference darkModePreference = findPreference("dark_mode");
                final BiometricLock biometricLock = new BiometricLock((AppCompatActivity) requireContext());

                // Hide app lock when storage is not encrypted or biometrics are unavailable
                if (!SharedPreferencesManager.isUsingEncryptedStorage() || !biometricLock.canAuthenticate()) {
                    setPreferenceVisibility("applock", false);
                }
                // Set up change listeners for each preference
                if (appLockPreference != null) {
                    setupAppLockChangeListener(appLockPreference);
                }
                if (darkModePreference != null) {
                    setupDarkModeChangeListener(darkModePreference);
                }
                // Setup buttons that perform various actions
                setupButtonForIntent("author_button");
                setupButton("feedback_button", R.string.tally_feedback_url);
                setupButton("github_button", R.string.github_url);
                setupButton("github_issue_button", R.string.github_issues_url);
                setupButton("donation_button", R.string.donation_url);
                setupButton("redact_button", R.string.redact_url);
                setupButton("tally_issues_button", R.string.tally_issues_url);
                setupButton("translate_button", R.string.tally_incorrect_translation_url);
                setupButton("privacy_policy_button", R.string.privacy_policy_url);
                setupButton("nextdns_privacy_policy_button", R.string.nextdns_privacy_policy_url);
                setupButton("nextdns_user_agreement_button", R.string.nextdns_user_agreement_url);
                setupButtonForIntent("permission_button");
                setupButton("version_button", R.string.versions_url);
                // Set the version name as the summary for the version preference
                String versionName = BuildConfig.VERSION_NAME;
                Preference versionPreference = findPreference("version_button");
                if (versionPreference != null) {
                    versionPreference.setSummary(versionName);
                }
            } catch (Exception ignored) {
            }
        }

        /**
         * Sets the visibility for a given preference key.
         *
         * @param key        The key of the preference.
         * @param visibility The visibility flag.
         */
        private void setPreferenceVisibility(String key, Boolean visibility) {
            Preference preference = findPreference(key);
            if (preference != null) {
                preference.setVisible(visibility);
            }
        }

        /**
         * Sets up a button preference that performs an action when clicked.
         *
         * @param buttonKey    The key for the button preference.
         * @param textResource The text resource to use for the action.
         */
        private void setupButton(String buttonKey, int textResource) {
            Preference button = findPreference(buttonKey);
            if (button != null) {
                button.setOnPreferenceClickListener(preference -> {
                    ExternalLinkHandler.openExternalLink(requireContext(),
                            Uri.parse(getString(textResource)));
                    return true;
                });
            }
        }

        /**
         * Sets up a button preference that starts a new activity based on its key.
         *
         * @param buttonKey The key for the button preference.
         */
        private void setupButtonForIntent(String buttonKey) {
            Preference button = findPreference(buttonKey);
            if (button != null) {
                button.setOnPreferenceClickListener(preference -> {
                    try {
                        // Launch the appropriate activity based on the button key
                        if ("author_button".equals(buttonKey)) {
                            requireActivity().startActivity(
                                    new Intent(requireActivity(), AuthorActivity.class));
                        } else if ("permission_button".equals(buttonKey)) {
                            requireActivity().startActivity(
                                    new Intent(requireActivity(), PermissionActivity.class));
                        }
                    } catch (SecurityException e) {
                        Toast.makeText(getContext(), R.string.activity_open_security_error,
                                Toast.LENGTH_LONG).show();
                    }
                    return true;
                });
            }
        }

        /**
         * Sets up a listener to handle changes to the dark mode preference.
         *
         * @param setting The dark mode list preference.
         */
        private void setupDarkModeChangeListener(ListPreference setting) {
            setting.setOnPreferenceChangeListener((preference, newValue) -> {
                try {
                    SharedPreferencesManager.putString("dark_mode", newValue.toString());

                    // Apply the dark mode change immediately
                    if (getActivity() instanceof SettingsActivity) {
                        ((SettingsActivity) getActivity()).setupDarkModeForActivity(newValue.toString());
                    }
                } catch (Exception ignored) {
                }
                return true;
            });
        }

        /**
         * Sets up a listener to handle changes to the app lock preference.
         * Requires biometric authentication to disable app lock for security.
         *
         * @param setting The app lock switch preference.
         */
        private void setupAppLockChangeListener(SwitchPreference setting) {
            setting.setOnPreferenceChangeListener((preference, newValue) -> {
                try {
                    boolean newValueBoolean = (Boolean) newValue;
                    boolean currentValue = SharedPreferencesManager.getBoolean("app_lock_enable", false);

                    // Require biometric authentication to enable or disable app lock
                    if (currentValue != newValueBoolean) {
                        final BiometricLock biometricLock = new BiometricLock((AppCompatActivity) requireContext());
                        if (biometricLock.canAuthenticate()) {
                            String promptTitle = newValueBoolean
                                    ? getString(R.string.enable_app_lock_title)
                                    : getString(R.string.disable_app_lock_title);
                            String promptSubtitle = newValueBoolean
                                    ? getString(R.string.enable_app_lock_subtitle)
                                    : getString(R.string.disable_app_lock_subtitle);
                            biometricLock.showPrompt(
                                    promptTitle,
                                    promptSubtitle,
                                    getString(R.string.app_lock_confirm_action),
                                    new BiometricLock.BiometricLockCallback() {
                                        @Override
                                        public void onAuthenticationSucceeded() {
                                            SharedPreferencesManager.putBoolean("app_lock_enable", newValueBoolean);
                                            setting.setChecked(newValueBoolean);
                                        }

                                        @Override
                                        public void onAuthenticationError(int errorCode, String error) {
                                            setting.setChecked(currentValue);
                                        }

                                        @Override
                                        public void onAuthenticationFailed() {
                                            setting.setChecked(currentValue);
                                        }
                                    });
                        } else {
                            setting.setChecked(currentValue);
                        }
                        return false;
                    }
                } catch (Exception ignored) {
                }
                return true;
            });
        }

    }
}
