package com.luutinhit.launcher6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public class WallpaperChangedReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        SharedPreferences.Editor editor;
        int intExtra;
        if (intent != null) {
            try {
                if ("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED".equals(intent.getAction()) && context != null) {
                    SharedPreferences x2 = e5.b.x(context.getApplicationContext());
                    if (intent.hasExtra("extra_wallpaper_id") && (intExtra = intent.getIntExtra("extra_wallpaper_id", -1)) != -1) {
                        editor = x2.edit().putInt("wallpaper_id", intExtra);
                    } else {
                        editor = null;
                    }
                    if (intent.hasExtra("extra_not_show_blur_dialog")) {
                        boolean booleanExtra = intent.getBooleanExtra("extra_not_show_blur_dialog", false);
                        if (editor == null) {
                            editor = x2.edit();
                        }
                        editor.putBoolean("not_show_suggest_blur_effect_dialog", booleanExtra);
                    }
                    if (editor != null) {
                        editor.apply();
                    }
                    if (intent.getBooleanExtra("extra_sync_prefs_only", false)) {
                        return;
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        T1 t12 = T1.f17364j;
        if (t12 != null) {
            t12.f17368d = true;
            Launcher d6 = t12.d();
            if (d6 != null && d6.getBlurWallpaperProvider() != null) {
                d6.getBlurWallpaperProvider().y();
            }
        }
    }
}
