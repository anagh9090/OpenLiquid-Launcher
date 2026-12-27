package com.bumptech.glide;

import P4.C0114w;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.internal.ads.L;
import com.google.android.gms.internal.ads.R7;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import com.luutinhit.launcherios.themestudio.ui.GlassSurfaceView;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import k0.AbstractC1854a;
import k0.C1855b;
import m3.C1957e;
import r0.AbstractC2057L;
import r0.a0;
import w4.AbstractC2210g;
import x0.C2223c;
import x0.C2224d;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static Method f6763a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f6764b;

    /* renamed from: c, reason: collision with root package name */
    public static Field f6765c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f6766d;

    public e() {
        new ConcurrentHashMap();
    }

    public static m2.h A(ThemeStudioActivity themeStudioActivity, int i6, String str) {
        LinearLayout linearLayout = new LinearLayout(themeStudioActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = D(themeStudioActivity, 6.0f);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(themeStudioActivity);
        textView.setText(i6);
        textView.setTextColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_text_secondary));
        textView.setTextSize(2, 11.0f);
        textView.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.rightMargin = D(themeStudioActivity, 4.0f);
        linearLayout.addView(textView, layoutParams2);
        TextView r5 = r(themeStudioActivity, str);
        linearLayout.addView(r5);
        return new m2.h(linearLayout, r5, 8, false);
    }

    public static LinearLayout B(ThemeStudioActivity themeStudioActivity) {
        LinearLayout linearLayout = new LinearLayout(themeStudioActivity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        return linearLayout;
    }

    public static TextView C(ThemeStudioActivity themeStudioActivity, int i6) {
        TextView textView = new TextView(themeStudioActivity);
        textView.setText(i6);
        textView.setTextColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_text_secondary));
        textView.setTextSize(0, themeStudioActivity.getResources().getDimension(R.dimen.ts_tile_label_size));
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setIncludeFontPadding(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = D(themeStudioActivity, 3.0f);
        layoutParams.gravity = 1;
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    public static int D(Context context, float f6) {
        return Math.round(f6 * context.getResources().getDisplayMetrics().density);
    }

    public static int E(int i6) {
        return (int) (i6 * Resources.getSystem().getDisplayMetrics().density);
    }

    public static final int G(Cursor cursor, String str) {
        String str2;
        I4.d.e(cursor, "c");
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
                    String[] columnNames = cursor.getColumnNames();
                    I4.d.d(columnNames, "columnNames");
                    String concat = ".".concat(str);
                    String str3 = "." + str + '`';
                    int length = columnNames.length;
                    int i6 = 0;
                    int i7 = 0;
                    while (i7 < length) {
                        String str4 = columnNames[i7];
                        int i8 = i6 + 1;
                        if (str4.length() >= str.length() + 2) {
                            I4.d.e(concat, "suffix");
                            if (!str4.endsWith(concat)) {
                                if (str4.charAt(0) == '`') {
                                    I4.d.e(str3, "suffix");
                                    if (str4.endsWith(str3)) {
                                    }
                                } else {
                                    continue;
                                }
                            }
                            columnIndex = i6;
                            break;
                        }
                        i7++;
                        i6 = i8;
                    }
                }
                columnIndex = -1;
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames2 = cursor.getColumnNames();
            I4.d.d(columnNames2, "c.columnNames");
            str2 = AbstractC2210g.c0(columnNames2);
        } catch (Exception unused) {
            str2 = "unknown";
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + str2);
    }

    public static C2223c J(C2224d c2224d, SQLiteDatabase sQLiteDatabase) {
        I4.d.e(c2224d, "refHolder");
        C2223c c2223c = c2224d.f24998a;
        if (c2223c != null && c2223c.f24997k.equals(sQLiteDatabase)) {
            return c2223c;
        }
        C2223c c2223c2 = new C2223c(sQLiteDatabase);
        c2224d.f24998a = c2223c2;
        return c2223c2;
    }

    public static boolean K() {
        try {
            if (Class.forName("android.os.Looper").getDeclaredMethod("getMainLooper", null).invoke(null, null) == null) {
                return false;
            }
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }

    public static boolean L(Context context) {
        if (!f3.A() && !f3.w(context)) {
            return false;
        }
        return true;
    }

    public static boolean M(Context context) {
        Boolean bool = f3.f18264q;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        boolean z5 = false;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && !activityManager.isLowRamDevice()) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                int availableProcessors = Runtime.getRuntime().availableProcessors();
                if (!f3.A() ? !(f3.x() || !f3.w(context) || memoryInfo.totalMem < 2411724800L || availableProcessors < 4) : !(memoryInfo.totalMem < 1887436800 || availableProcessors < 4)) {
                    z5 = true;
                }
            }
        } catch (Throwable unused) {
        }
        f3.f18264q = Boolean.valueOf(z5);
        return z5;
    }

    public static final void V(Object obj) {
        if (!(obj instanceof v4.c)) {
        } else {
            throw ((v4.c) obj).f24394k;
        }
    }

    public static void W(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((GlassSurfaceView) arrayList.get(i6)).b0();
        }
    }

    public static void X(ThemeStudioActivity themeStudioActivity, R3.g gVar, boolean z5) {
        float f6;
        float f7;
        int i6;
        float f8 = themeStudioActivity.getResources().getDisplayMetrics().density;
        if (z5) {
            f7 = 2.0f;
            f6 = f8 * 2.0f;
        } else {
            f6 = f8 * 0.9f;
            f7 = 1.0f;
        }
        float max = Math.max(f7, f6);
        if (z5) {
            i6 = R.color.ts_glass_selected_border;
        } else {
            i6 = R.color.ts_thumb_border_inactive;
        }
        gVar.c(android.support.v4.media.session.i.l(themeStudioActivity, i6), max);
    }

    public static void Z(Context context) {
        boolean z5;
        Object obj = E1.j.f1072b;
        if (((Boolean) R7.f9953a.t()).booleanValue()) {
            try {
                if (Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0) {
                    synchronized (E1.j.f1072b) {
                        z5 = E1.j.f1073c;
                    }
                    if (!z5) {
                        W2.a e = new D1.h(context).e();
                        E1.k.g("Updating ad debug logging enablement.");
                        L.n(e, "AdDebugLogUpdater.updateEnablement");
                    }
                }
            } catch (Exception unused) {
                E1.k.j(5);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, t.h] */
    /* JADX WARN: Type inference failed for: r2v0, types: [t.k, java.lang.Object] */
    public static t.j a(C0114w c0114w) {
        ?? obj = new Object();
        obj.f24095c = new Object();
        t.j jVar = new t.j(obj);
        obj.f24094b = jVar;
        obj.f24093a = AbstractC1854a.class;
        try {
            c0114w.v(false, true, new C1855b(obj, c0114w));
            obj.f24093a = "Deferred.asListenableFuture";
            return jVar;
        } catch (Exception e) {
            jVar.f24099l.i(e);
            return jVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int e(Context context, String str) {
        String str2;
        int i6;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) != -1) {
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 23) {
                str2 = D.c.j(str);
            } else {
                str2 = null;
            }
            if (str2 != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int myUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                int i8 = 1;
                if (myUid2 == myUid && Objects.equals(packageName2, packageName)) {
                    if (i7 >= 29) {
                        AppOpsManager b2 = D.h.b(context);
                        int callingUid = Binder.getCallingUid();
                        if (b2 == null) {
                            i6 = 1;
                        } else {
                            i6 = b2.checkOpNoThrow(str2, callingUid, packageName);
                        }
                        if (i6 == 0) {
                            String a6 = D.h.a(context);
                            if (b2 != null) {
                                i8 = b2.checkOpNoThrow(str2, myUid, a6);
                            }
                        }
                        if (i6 == 0) {
                            return -2;
                        }
                    } else if (i7 >= 23) {
                        i8 = D.c.i((AppOpsManager) D.c.g(context), str2, packageName);
                    }
                } else if (i7 >= 23) {
                    i8 = D.c.i((AppOpsManager) D.c.g(context), str2, packageName);
                }
                i6 = i8;
                if (i6 == 0) {
                }
            }
            return 0;
        }
        return -1;
    }

    public static float g(float f6, float f7, float f8) {
        if (f7 <= f8) {
            if (f6 < f7) {
                return f7;
            }
            if (f6 > f8) {
                return f8;
            }
            return f6;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f8 + " is less than minimum " + f7 + '.');
    }

    public static int h(int i6, int i7, int i8) {
        if (i7 <= i8) {
            if (i6 < i7) {
                return i7;
            }
            if (i6 > i8) {
                return i8;
            }
            return i6;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i8 + " is less than minimum " + i7 + '.');
    }

    public static int i(a0 a0Var, androidx.emoji2.text.e eVar, View view, View view2, AbstractC2057L abstractC2057L, boolean z5) {
        if (abstractC2057L.v() != 0 && a0Var.b() != 0 && view != null && view2 != null) {
            if (!z5) {
                return Math.abs(AbstractC2057L.I(view) - AbstractC2057L.I(view2)) + 1;
            }
            return Math.min(eVar.l(), eVar.b(view2) - eVar.e(view));
        }
        return 0;
    }

    public static int j(a0 a0Var, androidx.emoji2.text.e eVar, View view, View view2, AbstractC2057L abstractC2057L, boolean z5, boolean z6) {
        int max;
        if (abstractC2057L.v() == 0 || a0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(AbstractC2057L.I(view), AbstractC2057L.I(view2));
        int max2 = Math.max(AbstractC2057L.I(view), AbstractC2057L.I(view2));
        if (z6) {
            max = Math.max(0, (a0Var.b() - max2) - 1);
        } else {
            max = Math.max(0, min);
        }
        if (!z5) {
            return max;
        }
        return Math.round((max * (Math.abs(eVar.b(view2) - eVar.e(view)) / (Math.abs(AbstractC2057L.I(view) - AbstractC2057L.I(view2)) + 1))) + (eVar.k() - eVar.e(view)));
    }

    public static int k(a0 a0Var, androidx.emoji2.text.e eVar, View view, View view2, AbstractC2057L abstractC2057L, boolean z5) {
        if (abstractC2057L.v() != 0 && a0Var.b() != 0 && view != null && view2 != null) {
            if (!z5) {
                return a0Var.b();
            }
            return (int) (((eVar.b(view2) - eVar.e(view)) / (Math.abs(AbstractC2057L.I(view) - AbstractC2057L.I(view2)) + 1)) * a0Var.b());
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.emoji2.text.e, androidx.emoji2.text.o] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static androidx.emoji2.text.o l(Context context) {
        T1.j jVar;
        ProviderInfo providerInfo;
        L.d dVar;
        ApplicationInfo applicationInfo;
        if (Build.VERSION.SDK_INT >= 28) {
            jVar = new T1.j(24);
        } else {
            jVar = new T1.j(24);
        }
        PackageManager packageManager = context.getPackageManager();
        d.j(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (it.hasNext()) {
                providerInfo = it.next().providerInfo;
                if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                    break;
                }
            } else {
                providerInfo = null;
                break;
            }
        }
        if (providerInfo != null) {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] o5 = jVar.o(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : o5) {
                    arrayList.add(signature.toByteArray());
                }
                dVar = new L.d(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (dVar != null) {
                return null;
            }
            return new androidx.emoji2.text.e(new androidx.emoji2.text.n(context, dVar));
        }
        dVar = null;
        if (dVar != null) {
        }
    }

    public static GlassSurfaceView m(ThemeStudioActivity themeStudioActivity, C1957e c1957e, ArrayList arrayList, boolean z5) {
        GlassSurfaceView glassSurfaceView = new GlassSurfaceView(themeStudioActivity, null);
        glassSurfaceView.setCornerRadiusPx(themeStudioActivity.getResources().getDimension(R.dimen.ts_card_radius));
        glassSurfaceView.setBackdropManager(c1957e);
        int dimensionPixelSize = themeStudioActivity.getResources().getDimensionPixelSize(R.dimen.ts_card_padding_h);
        int dimensionPixelSize2 = themeStudioActivity.getResources().getDimensionPixelSize(R.dimen.ts_card_padding_v);
        glassSurfaceView.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (z5) {
            layoutParams.topMargin = themeStudioActivity.getResources().getDimensionPixelSize(R.dimen.ts_card_gap);
        }
        glassSurfaceView.setLayoutParams(layoutParams);
        arrayList.add(glassSurfaceView);
        return glassSurfaceView;
    }

    public static LinearLayout n(ThemeStudioActivity themeStudioActivity) {
        LinearLayout linearLayout = new LinearLayout(themeStudioActivity);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    public static LinearLayout o(ThemeStudioActivity themeStudioActivity, int i6, int i7) {
        LinearLayout linearLayout = new LinearLayout(themeStudioActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        ImageView imageView = new ImageView(themeStudioActivity);
        imageView.setImageResource(i6);
        int dimensionPixelSize = themeStudioActivity.getResources().getDimensionPixelSize(R.dimen.ts_card_icon_size);
        android.support.v4.media.session.i.H(imageView, ColorStateList.valueOf(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_card_icon_tint)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams.rightMargin = D(themeStudioActivity, 7.0f);
        linearLayout.addView(imageView, layoutParams);
        TextView textView = new TextView(themeStudioActivity);
        textView.setText(i7);
        textView.setTextColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_text_primary));
        textView.setTextSize(0, themeStudioActivity.getResources().getDimension(R.dimen.ts_card_title_size));
        textView.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        return linearLayout;
    }

    public static m2.h p(ThemeStudioActivity themeStudioActivity, int i6, int i7, String str) {
        LinearLayout linearLayout = new LinearLayout(themeStudioActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(themeStudioActivity);
        imageView.setImageResource(i6);
        int dimensionPixelSize = themeStudioActivity.getResources().getDimensionPixelSize(R.dimen.ts_card_icon_size);
        android.support.v4.media.session.i.H(imageView, ColorStateList.valueOf(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_card_icon_tint)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams.rightMargin = D(themeStudioActivity, 7.0f);
        linearLayout.addView(imageView, layoutParams);
        TextView textView = new TextView(themeStudioActivity);
        textView.setText(i7);
        textView.setTextColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_text_primary));
        textView.setTextSize(0, themeStudioActivity.getResources().getDimension(R.dimen.ts_card_title_size));
        textView.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.rightMargin = D(themeStudioActivity, 4.0f);
        linearLayout.addView(textView, layoutParams2);
        TextView r5 = r(themeStudioActivity, str);
        linearLayout.addView(r5);
        return new m2.h(linearLayout, r5, 8, false);
    }

    public static ImageView q(ThemeStudioActivity themeStudioActivity) {
        int dimensionPixelSize = themeStudioActivity.getResources().getDimensionPixelSize(R.dimen.ts_badge_check_size);
        ImageView imageView = new ImageView(themeStudioActivity);
        imageView.setImageResource(R.drawable.ic_widget_check);
        android.support.v4.media.session.i.H(imageView, ColorStateList.valueOf(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_check_blue)));
        int D5 = D(themeStudioActivity, 2.5f);
        imageView.setPadding(D5, D5, D5, D5);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_thumb_check_bg));
        imageView.setBackground(gradientDrawable);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 8388693);
        int D6 = D(themeStudioActivity, 2.0f);
        layoutParams.setMargins(D6, D6, D6, D6);
        imageView.setLayoutParams(layoutParams);
        imageView.setVisibility(8);
        return imageView;
    }

    public static TextView r(ThemeStudioActivity themeStudioActivity, String str) {
        int D5 = D(themeStudioActivity, 23.0f);
        TextView textView = new TextView(themeStudioActivity);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(2, 7.6f);
        textView.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setIncludeFontPadding(false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(788529151);
        gradientDrawable.setStroke(Math.max(1, D(themeStudioActivity, 0.75f)), 1627389951);
        textView.setBackground(gradientDrawable);
        textView.setLayoutParams(new LinearLayout.LayoutParams(D5, D5));
        return textView;
    }

    public static final v4.c s(Throwable th) {
        I4.d.e(th, "exception");
        return new v4.c(th);
    }

    public static R3.b y(ThemeStudioActivity themeStudioActivity, int i6, int i7, int i8, String str) {
        R3.b bVar = new R3.b(themeStudioActivity);
        bVar.setShowBadge(false);
        bVar.f2914C = i6;
        bVar.f2915D = Math.max(i6 + 1, i7);
        bVar.f2917F = str;
        bVar.b(i8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, themeStudioActivity.getResources().getDimensionPixelSize(R.dimen.ts_slider_height));
        layoutParams.topMargin = D(themeStudioActivity, 4.0f);
        bVar.setLayoutParams(layoutParams);
        return bVar;
    }

    public static R3.g z(ThemeStudioActivity themeStudioActivity, float f6) {
        R3.g gVar = new R3.g(f6 * themeStudioActivity.getResources().getDisplayMetrics().density);
        gVar.a(0);
        X(themeStudioActivity, gVar, false);
        return gVar;
    }

    public L.i F(L.i[] iVarArr, int i6) {
        int i7;
        boolean z5;
        int i8;
        new P2.e(6);
        if ((i6 & 1) == 0) {
            i7 = 400;
        } else {
            i7 = 700;
        }
        if ((i6 & 2) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        L.i iVar = null;
        int i9 = Integer.MAX_VALUE;
        for (L.i iVar2 : iVarArr) {
            int abs = Math.abs(iVar2.f2037c - i7) * 2;
            if (iVar2.f2038d == z5) {
                i8 = 0;
            } else {
                i8 = 1;
            }
            int i10 = abs + i8;
            if (iVar == null || i9 > i10) {
                iVar = iVar2;
                i9 = i10;
            }
        }
        return iVar;
    }

    public abstract InputFilter[] H(InputFilter[] inputFilterArr);

    public abstract float I(Object obj);

    public abstract boolean N();

    public abstract void O(S0.h hVar, S0.h hVar2);

    public abstract void P(S0.h hVar, Thread thread);

    public abstract void Q(boolean z5);

    public abstract void R(boolean z5);

    public void S(View view, int i6, int i7, int i8, int i9) {
        if (!f6764b) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
                f6763a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f6764b = true;
        }
        Method method = f6763a;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    public void T(int i6, View view) {
        if (!f6766d) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f6765c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f6766d = true;
        }
        Field field = f6765c;
        if (field != null) {
            try {
                f6765c.setInt(view, i6 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public abstract void U(Object obj, float f6);

    public abstract TransformationMethod Y(TransformationMethod transformationMethod);

    public abstract boolean b(S0.i iVar, S0.d dVar, S0.d dVar2);

    public abstract boolean c(S0.i iVar, Object obj, Object obj2);

    public abstract boolean d(S0.i iVar, S0.h hVar, S0.h hVar2);

    public abstract List f(String str, List list);

    public abstract Typeface t(Context context, G.f fVar, Resources resources, int i6);

    public abstract Typeface u(Context context, L.i[] iVarArr, int i6);

    public Typeface v(Context context, List list, int i6) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface w(Context context, InputStream inputStream) {
        File w5 = e2.e.w(context);
        if (w5 == null) {
            return null;
        }
        try {
            if (!e2.e.j(w5, inputStream)) {
                return null;
            }
            return Typeface.createFromFile(w5.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            w5.delete();
        }
    }

    public Typeface x(Context context, Resources resources, int i6, String str, int i7) {
        File w5 = e2.e.w(context);
        if (w5 == null) {
            return null;
        }
        try {
            if (!e2.e.i(w5, resources, i6)) {
                return null;
            }
            return Typeface.createFromFile(w5.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            w5.delete();
        }
    }
}
