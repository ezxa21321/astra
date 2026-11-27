package com.exteragram.messenger.utils.ui;

import android.content.Context;
import android.os.Build;
import org.telegram.messenger.ApplicationLoader;

/** Android system colors used by the player's Material You palette. */
public final class MonetUtils {
    private MonetUtils() { }
    public static int getSecondaryContainerColor(boolean dark) {
        Context context = ApplicationLoader.applicationContext;
        if (Build.VERSION.SDK_INT >= 34) return context.getColor(dark ? android.R.color.system_secondary_container_dark : android.R.color.system_secondary_container_light);
        return context.getColor(dark ? android.R.color.system_accent2_700 : android.R.color.system_accent2_100);
    }
    public static int getOnSecondaryContainerColor(boolean dark) {
        Context context = ApplicationLoader.applicationContext;
        if (Build.VERSION.SDK_INT >= 34) return context.getColor(dark ? android.R.color.system_on_secondary_container_dark : android.R.color.system_on_secondary_container_light);
        return context.getColor(dark ? android.R.color.system_accent2_100 : android.R.color.system_accent2_900);
    }
}
