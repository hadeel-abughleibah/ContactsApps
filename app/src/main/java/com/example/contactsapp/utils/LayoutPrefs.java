package com.example.contactsapp.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class LayoutPrefs {
    private static final String PREF_NAME = "contacts_layout_prefs";
    private static final String KEY_IS_GRID = "is_grid_layout";

    public static boolean isGridLayout(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean(KEY_IS_GRID, false);
    }

    public static void setGridLayout(Context context, boolean isGrid) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putBoolean(KEY_IS_GRID, isGrid).apply();
    }
}
