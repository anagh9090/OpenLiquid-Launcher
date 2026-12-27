package w3;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.role.RoleManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.Toast;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1588j1;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.V2;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.ioslauncher.IOSLauncher;
import java.lang.reflect.Array;
import java.util.Arrays;
import l3.C1893f;
import p3.RunnableC2009d;

/* loaded from: classes.dex */
public abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f24789a = {"preference_liquid_glass", "preference_realtime_liquid_glass", "preference_weather_widget_liquid_glass", "preference_glass_highlight_auto_sensor", "preference_blur_dock", "preference_blur_folder", "preference_blur_widget", "preference_blur_search", "preference_show_icon_labels", "preference_label_color_auto", "preference_dock_hidden", "preference_apps_library_enabled", "preference_widgets_page_enabled", "dark_mode", "iphone_8_style", "dark_mode_auto"};

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f24790b = {"preference_liquid_glass_progress", "preference_glass_style", "preference_glass_refraction_height", "preference_glass_refraction", "preference_glass_highlight_angle", "preference_glass_overlay_color", "preference_glass_overlay_alpha", "preference_blur_radius_percent", "preference_icon_corner_radius_percent", "preference_icon_corner_radius_dp", "preference_icon_seasonal_overlay", "preference_label_size_percent", "preference_label_color", "icon_padding_edge_progress", "use_grid_size", "color_icon_style", "color_tinted_app", "color_tinted_hue_pos", "color_tinted_sat_pos"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f24791c = {"icon_padding_edge"};

    /* renamed from: d, reason: collision with root package name */
    public static HandlerThread f24792d;
    public static Point e;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (v(r7) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A(Context context) {
        boolean z5;
        boolean z6;
        try {
            try {
                Rect rect = f3.f18250a;
                boolean z7 = false;
                try {
                    z5 = Build.MANUFACTURER.toLowerCase().contains("vivo");
                } catch (Throwable unused) {
                    z5 = false;
                }
                if (!z5) {
                    try {
                        z6 = Build.MANUFACTURER.toLowerCase().contains("huawei");
                    } catch (Throwable unused2) {
                        z6 = false;
                    }
                    if (!z6) {
                    }
                }
                z7 = true;
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.HOME");
                intent.addFlags(270532608);
                if (z7) {
                    intent.setClass(context, IOSLauncher.class);
                }
                context.startActivity(intent);
            } catch (Throwable unused3) {
                Intent intent2 = new Intent("android.intent.action.MAIN");
                intent2.addCategory("android.intent.category.HOME");
                intent2.addFlags(270532608);
                intent2.setClass(context, IOSLauncher.class);
                context.startActivity(intent2);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void C(Activity activity) {
        boolean shouldShowRequestPermissionRationale;
        if (f3.f18255h) {
            shouldShowRequestPermissionRationale = activity.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION");
            if (shouldShowRequestPermissionRationale) {
                android.support.v4.media.session.i.E(activity, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 68);
            } else {
                E(activity, "android.permission.ACCESS_FINE_LOCATION");
            }
        }
    }

    public static boolean D(int i6) {
        if (i6 != 21 && i6 != 22 && i6 != 19 && i6 != 20 && i6 != 122 && i6 != 123 && i6 != 92 && i6 != 93 && i6 != 67 && i6 != 112) {
            return false;
        }
        return true;
    }

    public static void E(Activity activity, String str) {
        try {
            Toast.makeText(activity, activity.getString(R.string.grant, str), 1).show();
            activity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:com.luutinhit.launcherios")));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void F(Context context, SharedPreferences.Editor editor, int i6) {
        int e4;
        if (e(i6, 80, 130) <= 100) {
            e4 = e(Math.round(((r8 - 80) / 20.0f) * 10.0f), 0, 10);
        } else {
            e4 = e(Math.round(((r8 - 100) / 30.0f) * 10.0f) + 10, 10, 20);
        }
        int e6 = e(e4, 0, 20);
        float k5 = k(context, e6);
        editor.putInt("icon_padding_edge_progress", e6);
        editor.putFloat("icon_padding_edge", k5);
    }

    public static boolean a(Context context, Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra("extra_hard_restart_launcher", false);
        try {
            if (intent.getBooleanExtra("extra_manual_highlight_angle", false)) {
                C1893f.f22309A = SystemClock.uptimeMillis();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        if (booleanExtra) {
            return true;
        }
        Bundle bundleExtra = intent.getBundleExtra("extra_canonical_prefs_bundle");
        if (bundleExtra != null && !bundleExtra.isEmpty()) {
            SharedPreferences.Editor edit = e5.b.x(context.getApplicationContext()).edit();
            for (String str : bundleExtra.keySet()) {
                Object obj = bundleExtra.get(str);
                if (obj instanceof Boolean) {
                    edit.putBoolean(str, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Integer) {
                    edit.putInt(str, ((Integer) obj).intValue());
                } else if (obj instanceof Float) {
                    edit.putFloat(str, ((Float) obj).floatValue());
                } else if (obj instanceof String) {
                    edit.putString(str, (String) obj);
                }
            }
            edit.apply();
            return false;
        }
        return false;
    }

    public static void b(Context context, String str, boolean z5, boolean z6) {
        Bundle bundle = new Bundle(1);
        bundle.putBoolean(str, z5);
        c(context, bundle, false, z6);
    }

    public static void c(Context context, Bundle bundle, boolean z5, boolean z6) {
        Context applicationContext = context.getApplicationContext();
        Intent intent = new Intent("com.luutinhit.launcherios.ACTION_THEME_STUDIO_APPLIED");
        intent.setPackage(applicationContext.getPackageName());
        if (!bundle.isEmpty()) {
            intent.putExtra("extra_canonical_prefs_bundle", bundle);
        }
        if (z5) {
            intent.putExtra("extra_manual_highlight_angle", true);
        }
        if (z6) {
            intent.putExtra("extra_hard_restart_launcher", true);
            f3.f18262o.execute(new RunnableC2009d(3, applicationContext, intent));
        } else {
            try {
                applicationContext.sendBroadcast(intent);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public static void d(Context context, boolean z5, boolean z6) {
        try {
            Context applicationContext = context.getApplicationContext();
            SharedPreferences x2 = e5.b.x(applicationContext);
            String[] strArr = f24789a;
            Bundle bundle = new Bundle(36);
            for (int i6 = 0; i6 < 16; i6++) {
                String str = strArr[i6];
                if (x2.contains(str)) {
                    bundle.putBoolean(str, x2.getBoolean(str, false));
                }
            }
            String[] strArr2 = f24790b;
            for (int i7 = 0; i7 < 19; i7++) {
                String str2 = strArr2[i7];
                if (x2.contains(str2)) {
                    bundle.putInt(str2, x2.getInt(str2, 0));
                }
            }
            String str3 = f24791c[0];
            if (x2.contains(str3)) {
                bundle.putFloat(str3, x2.getFloat(str3, 0.0f));
            }
            c(applicationContext, bundle, z5, z6);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static int e(int i6, int i7, int i8) {
        return Math.max(i7, Math.min(i8, i6));
    }

    public static int f(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return 45;
        }
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        if (width < 4 || height < 4) {
            return 45;
        }
        int min = Math.min(24, width);
        int min2 = Math.min(40, height);
        int i6 = min * min2;
        float[] fArr = new float[i6];
        float[] fArr2 = new float[i6];
        float[] fArr3 = new float[i6];
        int i7 = 0;
        int i8 = 0;
        float f6 = 0.0f;
        float f7 = 0.0f;
        while (i7 < min2) {
            float f8 = (i7 + 0.5f) / min2;
            int min3 = Math.min(height - 1, Math.round(height * f8));
            float f9 = (f8 * 2.0f) - 1.0f;
            int i9 = 0;
            while (i9 < min) {
                float f10 = f9;
                float f11 = (i9 + 0.5f) / min;
                float f12 = (f11 * 2.0f) - 1.0f;
                int pixel = bitmap2.getPixel(Math.min(width - 1, Math.round(width * f11)), min3);
                float blue = ((Color.blue(pixel) * 0.0722f) + ((Color.green(pixel) * 0.7152f) + (Color.red(pixel) * 0.2126f))) / 255.0f;
                fArr[i8] = blue;
                fArr2[i8] = f12;
                fArr3[i8] = f10;
                f6 += blue;
                if (blue > f7) {
                    f7 = blue;
                }
                i8++;
                i9++;
                bitmap2 = bitmap;
                f9 = f10;
            }
            i7++;
            bitmap2 = bitmap;
        }
        if (i8 <= 0) {
            return 45;
        }
        float f13 = f6 / i8;
        float f14 = f7 - f13;
        if (f14 < 0.05f) {
            return 45;
        }
        float f15 = (f14 * 0.42f) + f13;
        double d6 = 0.0d;
        double d7 = 0.0d;
        double d8 = 0.0d;
        for (int i10 = 0; i10 < i8; i10++) {
            float f16 = fArr[i10] - f15;
            double d9 = d6;
            if (f16 > 0.0f) {
                double d10 = f16;
                double d11 = d10 * d10 * d10;
                d7 = (fArr2[i10] * d11) + d7;
                d6 = d9 + d11;
                d8 = (fArr3[i10] * d11) + d8;
            }
        }
        double d12 = d6;
        if (d12 <= 1.0E-9d) {
            return 45;
        }
        float f17 = (float) (d8 / d12);
        if (((float) Math.hypot((float) (d7 / d12), f17)) < 0.08f) {
            if (f17 >= -0.02f) {
                return 45;
            }
            return 90;
        }
        int round = Math.round((float) (((Math.toDegrees(Math.atan2(-f17, -r0)) % 360.0d) + 360.0d) % 360.0d)) % 360;
        if (round < 0) {
            return round + 360;
        }
        return round;
    }

    public static int[][] g(int i6, int i7) {
        int[] iArr = {i6, i7};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr);
        for (int i8 = 0; i8 < i6; i8++) {
            Arrays.fill(iArr2[i8], -1);
        }
        return iArr2;
    }

    public static int[][] h(CellLayout cellLayout) {
        V2 shortcutsAndWidgets = cellLayout.getShortcutsAndWidgets();
        int countX = cellLayout.getCountX();
        int countY = cellLayout.getCountY();
        boolean f6 = shortcutsAndWidgets.f();
        int[][] g = g(countX, countY);
        for (int i6 = 0; i6 < shortcutsAndWidgets.getChildCount(); i6++) {
            View childAt = shortcutsAndWidgets.getChildAt(i6);
            if (childAt.isFocusable()) {
                int i7 = ((com.luutinhit.launcher6.L) childAt.getLayoutParams()).f17099a;
                int i8 = ((com.luutinhit.launcher6.L) childAt.getLayoutParams()).f17100b;
                if (f6) {
                    i7 = (countX - i7) - 1;
                }
                g[i7][i8] = i6;
            }
        }
        return g;
    }

    public static int[][] i(CellLayout cellLayout, CellLayout cellLayout2, int i6) {
        boolean z5;
        V2 shortcutsAndWidgets = cellLayout.getShortcutsAndWidgets();
        V2 shortcutsAndWidgets2 = cellLayout2.getShortcutsAndWidgets();
        if (cellLayout2.getCountX() > cellLayout.getCountX()) {
            z5 = true;
        } else {
            z5 = false;
        }
        int countX = cellLayout2.getCountX();
        int countY = cellLayout2.getCountY() + cellLayout.getCountY();
        int[][] g = g(countX, countY);
        if (z5) {
            for (int i7 = 0; i7 < countY; i7++) {
                g[i6][i7] = -11;
            }
        }
        for (int i8 = 0; i8 < shortcutsAndWidgets.getChildCount(); i8++) {
            View childAt = shortcutsAndWidgets.getChildAt(i8);
            if (childAt.isFocusable()) {
                int i9 = ((com.luutinhit.launcher6.L) childAt.getLayoutParams()).f17099a;
                int i10 = ((com.luutinhit.launcher6.L) childAt.getLayoutParams()).f17100b;
                if (z5 && i9 >= i6) {
                    i9++;
                }
                g[i9][i10] = i8;
            }
        }
        for (int childCount = shortcutsAndWidgets2.getChildCount() - 1; childCount >= 0; childCount--) {
            g[((com.luutinhit.launcher6.L) shortcutsAndWidgets2.getChildAt(childCount).getLayoutParams()).f17099a][cellLayout.getCountY()] = shortcutsAndWidgets.getChildCount() + childCount;
        }
        return g;
    }

    public static int[][] j(CellLayout cellLayout, int i6, int i7) {
        V2 shortcutsAndWidgets = cellLayout.getShortcutsAndWidgets();
        int[][] g = g(cellLayout.getCountX() + 1, cellLayout.getCountY());
        for (int i8 = 0; i8 < shortcutsAndWidgets.getChildCount(); i8++) {
            View childAt = shortcutsAndWidgets.getChildAt(i8);
            if (childAt.isFocusable()) {
                int i9 = ((com.luutinhit.launcher6.L) childAt.getLayoutParams()).f17099a;
                int i10 = ((com.luutinhit.launcher6.L) childAt.getLayoutParams()).f17100b;
                if (i6 < 0) {
                    g[i9 - i6][i10] = i8;
                } else {
                    g[i9][i10] = i8;
                }
            }
        }
        if (i6 < 0) {
            g[0][i7] = 100;
            return g;
        }
        g[i6][i7] = 100;
        return g;
    }

    public static float k(Context context, int i6) {
        float f6;
        int e4 = e(i6, 0, 20);
        try {
            TypedValue typedValue = new TypedValue();
            context.getApplicationContext().getResources().getValue(R.dimen.icon_padding_percent, typedValue, true);
            f6 = typedValue.getFloat();
        } catch (Throwable unused) {
            f6 = 0.72f;
        }
        float f7 = f6 / 100.0f;
        if (e4 < 10) {
            return f6 - ((10 - e4) * f7);
        }
        return f6 + ((e4 - 10) * f7);
    }

    public static Launcher l(Context context) {
        if (context == null) {
            return null;
        }
        while (context instanceof ContextWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (context instanceof Launcher) {
                return (Launcher) context;
            }
            Context baseContext = contextWrapper.getBaseContext();
            if (baseContext == context) {
                break;
            }
            context = baseContext;
        }
        if (context instanceof Launcher) {
            return (Launcher) context;
        }
        T1 t12 = T1.f17364j;
        if (t12 == null) {
            return null;
        }
        return t12.d();
    }

    public static int m(int i6, int i7, int i8, int i9, boolean z5, int[][] iArr) {
        int i10;
        int i11;
        if (iArr != null) {
            int i12 = -1;
            int i13 = -1;
            for (int i14 = 0; i14 < i7; i14++) {
                for (int i15 = 0; i15 < i8; i15++) {
                    if (iArr[i14][i15] == i6) {
                        i12 = i14;
                        i13 = i15;
                    }
                }
            }
            int i16 = i12 + i9;
            int i17 = -1;
            while (i16 >= 0 && i16 < i7) {
                i17 = q(i16, i13, i7, i8, iArr);
                if (i17 != -1 && i17 != -11) {
                    return i17;
                }
                i16 += i9;
            }
            boolean z6 = false;
            boolean z7 = false;
            for (int i18 = 1; i18 < i8; i18++) {
                int i19 = i18 * i9;
                int i20 = i13 + i19;
                int i21 = i13 - i19;
                int i22 = i19 + i12;
                if (q(i22, i20, i7, i8, iArr) == -11) {
                    z6 = true;
                }
                if (q(i22, i21, i7, i8, iArr) == -11) {
                    z7 = true;
                }
                while (i22 >= 0 && i22 < i7) {
                    if (z6 && i22 < i7 - 1) {
                        i10 = i9;
                    } else {
                        i10 = 0;
                    }
                    int q5 = q(i22, i10 + i20, i7, i8, iArr);
                    if (q5 != -1) {
                        return q5;
                    }
                    if (z7 && i22 < i7 - 1) {
                        i11 = -i9;
                    } else {
                        i11 = 0;
                    }
                    i17 = q(i22, i11 + i21, i7, i8, iArr);
                    if (i17 != -1) {
                        return i17;
                    }
                    i22 += i9;
                }
            }
            if (i6 == 100) {
                if (z5) {
                    if (i9 >= 0) {
                        return -4;
                    }
                    return -8;
                }
                if (i9 < 0) {
                    return -4;
                }
                return -8;
            }
            return i17;
        }
        throw new IllegalStateException("Dpad navigation requires a matrix.");
    }

    public static int n(int i6, int i7, int i8, int i9, int[][] iArr) {
        int i10;
        int i11;
        if (iArr != null) {
            int i12 = -1;
            int i13 = -1;
            for (int i14 = 0; i14 < i7; i14++) {
                for (int i15 = 0; i15 < i8; i15++) {
                    if (iArr[i14][i15] == i6) {
                        i13 = i14;
                        i12 = i15;
                    }
                }
            }
            int i16 = i12 + i9;
            int i17 = -1;
            while (i16 >= 0 && i16 < i8 && i16 >= 0) {
                i17 = q(i13, i16, i7, i8, iArr);
                if (i17 != -1 && i17 != -11) {
                    return i17;
                }
                i16 += i9;
            }
            boolean z5 = false;
            boolean z6 = false;
            for (int i18 = 1; i18 < i7; i18++) {
                int i19 = i18 * i9;
                int i20 = i13 + i19;
                int i21 = i13 - i19;
                int i22 = i19 + i12;
                if (q(i20, i22, i7, i8, iArr) == -11) {
                    z5 = true;
                }
                if (q(i21, i22, i7, i8, iArr) == -11) {
                    z6 = true;
                }
                while (i22 >= 0 && i22 < i8) {
                    if (z5 && i22 < i8 - 1) {
                        i10 = i9;
                    } else {
                        i10 = 0;
                    }
                    int q5 = q(i10 + i20, i22, i7, i8, iArr);
                    if (q5 != -1) {
                        return q5;
                    }
                    if (z6 && i22 < i8 - 1) {
                        i11 = -i9;
                    } else {
                        i11 = 0;
                    }
                    i17 = q(i11 + i21, i22, i7, i8, iArr);
                    if (i17 != -1) {
                        return i17;
                    }
                    i22 += i9;
                }
            }
            return i17;
        }
        throw new IllegalStateException("Dpad navigation requires a matrix.");
    }

    public static int o(int i6, int i7, int i8, int i9, boolean z5, int[][] iArr) {
        int length;
        int length2;
        if (iArr == null) {
            length = -1;
        } else {
            length = iArr.length;
        }
        if (iArr == null) {
            length2 = -1;
        } else {
            length2 = iArr[0].length;
        }
        if (i6 != 92) {
            if (i6 != 93) {
                if (i6 == 122) {
                    return -6;
                }
                if (i6 == 123) {
                    return -7;
                }
                switch (i6) {
                    case 19:
                        return n(i7, length, length2, -1, iArr);
                    case 20:
                        return n(i7, length, length2, 1, iArr);
                    case C0898l7.zzm /* 21 */:
                        int m5 = m(i7, length, length2, -1, z5, iArr);
                        if (!z5 && m5 == -1 && i8 > 0) {
                            return -2;
                        }
                        if (z5 && m5 == -1 && i8 < i9 - 1) {
                            return -10;
                        }
                        return m5;
                    case 22:
                        int m6 = m(i7, length, length2, 1, z5, iArr);
                        if (!z5 && m6 == -1 && i8 < i9 - 1) {
                            return -9;
                        }
                        if (z5 && m6 == -1 && i8 > 0) {
                            return -5;
                        }
                        return m6;
                    default:
                        return -1;
                }
            }
            if (i8 >= i9 - 1) {
                return -7;
            }
            return -8;
        }
        if (i8 <= 0) {
            return -6;
        }
        return -3;
    }

    public static boolean p(Context context, Intent intent, String str) {
        String permissionToOp;
        PackageManager packageManager = context.getPackageManager();
        ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
        if (resolveActivity != null) {
            if (!TextUtils.isEmpty(resolveActivity.activityInfo.permission)) {
                if (!TextUtils.isEmpty(str) && packageManager.checkPermission(resolveActivity.activityInfo.permission, str) == 0) {
                    if (f3.f18255h) {
                        permissionToOp = AppOpsManager.permissionToOp(resolveActivity.activityInfo.permission);
                        if (!TextUtils.isEmpty(permissionToOp)) {
                            try {
                                if (packageManager.getApplicationInfo(str, 0).targetSdkVersion >= 23) {
                                    return true;
                                }
                            } catch (PackageManager.NameNotFoundException unused) {
                            }
                        } else {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static int q(int i6, int i7, int i8, int i9, int[][] iArr) {
        int i10;
        if (i6 < 0 || i6 >= i8 || i7 < 0 || i7 >= i9 || (i10 = iArr[i6][i7]) == -1) {
            return -1;
        }
        return i10;
    }

    public static boolean r(PackageManager packageManager, String str, int i6) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, i6);
            if (applicationInfo != null) {
                if (applicationInfo.enabled) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static boolean s(PackageManager packageManager, String str) {
        return r(packageManager, str, 8192);
    }

    public static boolean t(ApplicationInfo applicationInfo) {
        if (!f3.f18254f || (applicationInfo.flags & 1073741824) == 0) {
            return false;
        }
        return true;
    }

    public static boolean u(PackageManager packageManager, String str) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (t(applicationInfo)) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static boolean v(Context context) {
        Object systemService;
        boolean isRoleAvailable;
        boolean isRoleHeld;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                systemService = context.getSystemService((Class<Object>) AbstractC1588j1.i());
                RoleManager a6 = D.a(systemService);
                if (a6 != null) {
                    isRoleAvailable = a6.isRoleAvailable("android.app.role.HOME");
                    if (isRoleAvailable) {
                        isRoleHeld = a6.isRoleHeld("android.app.role.HOME");
                        if (isRoleHeld) {
                            return true;
                        }
                    }
                }
            }
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
            if (resolveActivity != null && resolveActivity.activityInfo != null) {
                if (context.getPackageName().equals(resolveActivity.activityInfo.packageName)) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean w(Context context) {
        if (f3.f18255h && android.support.v4.media.session.i.f(context, "android.permission.READ_CALENDAR") != 0) {
            return false;
        }
        return true;
    }

    public static boolean x(Context context) {
        if (f3.f18255h && android.support.v4.media.session.i.f(context, "android.permission.READ_CONTACTS") != 0) {
            return false;
        }
        return true;
    }

    public static boolean y(Context context) {
        if (f3.f18255h && android.support.v4.media.session.i.f(context, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            return false;
        }
        return true;
    }

    public static boolean z(Context context) {
        if (f3.f18255h) {
            if (android.support.v4.media.session.i.f(context, "android.permission.READ_EXTERNAL_STORAGE") != 0 || android.support.v4.media.session.i.f(context, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    public abstract boolean B(String str);
}
