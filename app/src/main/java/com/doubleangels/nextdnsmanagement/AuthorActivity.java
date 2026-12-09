package com.doubleangels.nextdnsmanagement;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.doubleangels.nextdnsmanagement.utils.ExternalLinkHandler;
import com.doubleangels.nextdnsmanagement.utils.InsetsHelper;

import java.util.Locale;

/**
 * Activity displaying information about the author, including links to GitHub
 * and email.
 */
public class AuthorActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_author);
        setupInsets();

        setupPersonalLinks();
    }

    @Override
    protected void attachBaseContext(Context newBase) {
        Configuration config = newBase.getResources().getConfiguration();
        Locale newLocale = (!config.getLocales().isEmpty()) ? config.getLocales().get(0) : Locale.getDefault();
        Configuration overrideConfig = new Configuration(config);
        overrideConfig.setLocale(newLocale);
        Context localizedContext = newBase.createConfigurationContext(overrideConfig);
        super.attachBaseContext(localizedContext);
    }

    private void setupInsets() {
        View root = findViewById(R.id.root);
        InsetsHelper.installOnRoot(root);
        InsetsHelper.applySystemBarPadding(root);
    }

    private void setupPersonalLinks() {
        ImageView githubButton = findViewById(R.id.githubImageView);
        if (githubButton == null) {
            return;
        }

        githubButton.setOnClickListener(view -> ExternalLinkHandler.openExternalLink(this,
                Uri.parse(getString(R.string.github_profile_url))));
    }
}
