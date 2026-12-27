package w3;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import com.luutinhit.launcher6.Launcher;

/* loaded from: classes.dex */
public abstract class P {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f24691a = false;

    /* renamed from: b, reason: collision with root package name */
    public static volatile O f24692b = O.f24675r;

    /* renamed from: c, reason: collision with root package name */
    public static volatile float f24693c = 45.0f;

    public static float a(float f6) {
        float f7;
        float f8;
        int i6 = f24692b.f24684k;
        if (i6 >= 0 && i6 != 50) {
            if (i6 < 50) {
                f7 = (i6 / 50.0f) * 0.65f;
                f8 = 0.35f;
            } else {
                f7 = ((i6 - 50) / 50.0f) * 0.65f;
                f8 = 1.0f;
            }
            return Math.max(0.02f, Math.min(0.65f, f6 * (f7 + f8)));
        }
        return f6;
    }

    public static float b(float f6) {
        float f7;
        float f8;
        int i6 = f24692b.f24685l;
        if (i6 >= 0 && i6 != 62) {
            if (i6 < 62) {
                f7 = (i6 / 62.0f) * 0.65f;
                f8 = 0.35f;
            } else {
                f7 = ((i6 - 62) / 38.0f) * 0.55f;
                f8 = 1.0f;
            }
            return Math.max(0.02f, Math.min(0.75f, f6 * (f7 + f8)));
        }
        return f6;
    }

    public static int c(int i6, int i7, int i8) {
        return Math.max(i7, Math.min(i8, i6));
    }

    public static int d(int i6, int i7) {
        int c6 = c(i7, 0, 100);
        if (c6 <= 0) {
            return 0;
        }
        return Color.argb(Math.round((c6 / 100.0f) * 168.0f), Color.red(i6), Color.green(i6), Color.blue(i6));
    }

    public static void e(Context context) {
        if (!f24691a && context != null) {
            i(context);
        }
    }

    public static boolean f() {
        O o5 = f24692b;
        if (Launcher.isUseLiquidGlass && o5.f24683j == 0 && o5.f24689p) {
            return true;
        }
        return false;
    }

    public static void g(SharedPreferences sharedPreferences, SharedPreferences.Editor editor, String str, String str2) {
        if (!sharedPreferences.contains(str2) && sharedPreferences.contains(str)) {
            editor.putInt(str2, sharedPreferences.getInt(str, 0));
        }
    }

    public static synchronized void h(Context context) {
        Context applicationContext;
        SharedPreferences x2;
        synchronized (P.class) {
            if (context == null) {
                return;
            }
            try {
                applicationContext = context.getApplicationContext();
                x2 = e5.b.x(applicationContext);
            } finally {
            }
            if (x2.getInt("launcher_config_schema_version", 0) >= 1) {
                return;
            }
            SharedPreferences.Editor edit = x2.edit();
            g(x2, edit, "ts_blur_percent", "preference_blur_radius_percent");
            g(x2, edit, "ts_corner_radius_percent", "preference_icon_corner_radius_percent");
            g(x2, edit, "ts_blur_strength", "preference_liquid_glass_progress");
            g(x2, edit, "ts_refraction_height", "preference_glass_refraction_height");
            g(x2, edit, "ts_refraction", "preference_glass_refraction");
            g(x2, edit, "ts_highlight_angle", "preference_glass_highlight_angle");
            if (!x2.contains("preference_glass_highlight_auto_sensor") && x2.contains("ts_highlight_auto_sensor")) {
                edit.putBoolean("preference_glass_highlight_auto_sensor", x2.getBoolean("ts_highlight_auto_sensor", false));
            }
            g(x2, edit, "ts_overlay_color", "preference_glass_overlay_color");
            g(x2, edit, "ts_overlay_alpha", "preference_glass_overlay_alpha");
            g(x2, edit, "ts_seasonal_overlay", "preference_icon_seasonal_overlay");
            if (!x2.contains("preference_label_color_auto") && x2.contains("ts_label_color_auto")) {
                edit.putBoolean("preference_label_color_auto", x2.getBoolean("ts_label_color_auto", false));
            }
            g(x2, edit, "ts_label_color", "preference_label_color");
            if (!x2.contains("icon_padding_edge_progress") && x2.contains("ts_icon_size_percent")) {
                j0.F(applicationContext, edit, x2.getInt("ts_icon_size_percent", 100));
            }
            edit.remove("ts_blur_percent");
            edit.remove("ts_corner_radius_percent");
            edit.remove("ts_icon_size_percent");
            edit.remove("ts_blur_strength");
            edit.remove("ts_refraction_height");
            edit.remove("ts_refraction");
            edit.remove("ts_highlight_angle");
            edit.remove("ts_highlight_auto_sensor");
            edit.remove("ts_overlay_color");
            edit.remove("ts_overlay_alpha");
            edit.remove("ts_seasonal_overlay");
            edit.remove("ts_label_color_auto");
            edit.remove("ts_label_color");
            edit.putInt("launcher_config_schema_version", 1);
            edit.apply();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized void i(Context context) {
        boolean z5;
        int i6;
        int i7;
        boolean z6;
        int i8;
        int i9;
        int i10;
        synchronized (P.class) {
            if (context == null) {
                return;
            }
            try {
                Context applicationContext = context.getApplicationContext();
                h(applicationContext);
                SharedPreferences x2 = e5.b.x(applicationContext);
                boolean z7 = x2.getBoolean("preference_show_icon_labels", true);
                int c6 = c(x2.getInt("preference_label_size_percent", 100), 80, 120);
                boolean z8 = x2.getBoolean("preference_label_color_auto", true);
                int i11 = x2.getInt("preference_label_color", -1) | (-16777216);
                boolean z9 = x2.getBoolean("preference_dock_hidden", false);
                boolean z10 = x2.getBoolean("preference_apps_library_enabled", true);
                boolean z11 = x2.getBoolean("preference_widgets_page_enabled", true);
                if (x2.contains("preference_blur_radius_percent")) {
                    z5 = true;
                    i6 = c(x2.getInt("preference_blur_radius_percent", 70), 0, 100);
                } else {
                    z5 = true;
                    i6 = -1;
                }
                if (x2.contains("preference_glass_style")) {
                    i7 = -16777216;
                    i8 = c(x2.getInt("preference_glass_style", 0), 0, 2);
                } else {
                    i7 = -16777216;
                    if (x2.contains("preference_liquid_glass")) {
                        z6 = x2.getBoolean("preference_liquid_glass", false);
                    } else {
                        z6 = com.bumptech.glide.e.L(applicationContext);
                    }
                    i8 = !z6;
                }
                int i12 = i8;
                if (x2.contains("preference_glass_refraction_height")) {
                    i9 = c(x2.getInt("preference_glass_refraction_height", 50), 0, 100);
                } else {
                    i9 = -1;
                }
                if (x2.contains("preference_glass_refraction")) {
                    i10 = c(x2.getInt("preference_glass_refraction", 62), 0, 100);
                } else {
                    i10 = -1;
                }
                float c7 = c(x2.getInt("preference_glass_highlight_angle", 45), 0, 360);
                boolean z12 = x2.getBoolean("preference_glass_highlight_auto_sensor", false);
                int i13 = x2.getInt("preference_glass_overlay_color", -1) | i7;
                int i14 = i6;
                int c8 = c(x2.getInt("preference_glass_overlay_alpha", 0), 0, 100);
                boolean M5 = com.bumptech.glide.e.M(applicationContext);
                if (x2.contains("preference_realtime_liquid_glass")) {
                    M5 = x2.getBoolean("preference_realtime_liquid_glass", M5);
                }
                boolean z13 = M5;
                int c9 = c(x2.getInt("preference_icon_seasonal_overlay", 0), 0, 8);
                com.luutinhit.launcher6.ioslauncher.j.g(applicationContext);
                int i15 = f24692b.f24676a + 1;
                f24693c = c7;
                f24692b = new O(i15, z7, c6, z8, i11, z9, z10, z11, i14, i12, i9, i10, z12, i13, c8, z13, c9);
                f24691a = z5;
            } finally {
            }
        }
    }
}
