package com.luutinhit.launcher6;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.Collections;
import l3.C1893f;

/* renamed from: com.luutinhit.launcher6.g1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1576g1 {

    /* renamed from: A, reason: collision with root package name */
    public final int f18273A;

    /* renamed from: B, reason: collision with root package name */
    public final int f18274B;

    /* renamed from: C, reason: collision with root package name */
    public final boolean f18275C;

    /* renamed from: D, reason: collision with root package name */
    public final w3.k0 f18276D;

    /* renamed from: a, reason: collision with root package name */
    public final float f18277a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f18278b;

    /* renamed from: c, reason: collision with root package name */
    public final int f18279c;

    /* renamed from: d, reason: collision with root package name */
    public final int f18280d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f18281f;
    public final float g;

    /* renamed from: h, reason: collision with root package name */
    public final int f18282h;

    /* renamed from: i, reason: collision with root package name */
    public final int f18283i;

    /* renamed from: j, reason: collision with root package name */
    public final float f18284j;

    /* renamed from: k, reason: collision with root package name */
    public final int f18285k;

    /* renamed from: l, reason: collision with root package name */
    public final int f18286l;

    /* renamed from: m, reason: collision with root package name */
    public final String f18287m;

    /* renamed from: n, reason: collision with root package name */
    public final int f18288n;

    /* renamed from: o, reason: collision with root package name */
    public final float f18289o;

    /* renamed from: p, reason: collision with root package name */
    public final int f18290p;

    /* renamed from: q, reason: collision with root package name */
    public final C1555b0 f18291q;

    /* renamed from: r, reason: collision with root package name */
    public final C1555b0 f18292r;

    /* renamed from: s, reason: collision with root package name */
    public final float f18293s;

    /* renamed from: t, reason: collision with root package name */
    public final float f18294t;

    /* renamed from: u, reason: collision with root package name */
    public final WindowManager f18295u;

    /* renamed from: v, reason: collision with root package name */
    public final Context f18296v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f18297w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f18298x;

    /* renamed from: y, reason: collision with root package name */
    public final int f18299y;

    /* renamed from: z, reason: collision with root package name */
    public final int f18300z;

    public C1576g1() {
        this.f18277a = 0.6f;
        this.f18278b = A2.f16481b;
        this.f18297w = false;
        this.f18298x = true;
        this.f18299y = 0;
        this.f18300z = 0;
        this.f18273A = 0;
        this.f18274B = 0;
        this.f18275C = false;
    }

    public static boolean a() {
        try {
            return Build.MANUFACTURER.toLowerCase().contains("samsung");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a3 A[Catch: all -> 0x00bb, TryCatch #1 {all -> 0x00bb, blocks: (B:3:0x0003, B:8:0x000f, B:11:0x0017, B:27:0x0082, B:32:0x0094, B:34:0x00a3, B:38:0x00b6, B:41:0x00b8), top: B:2:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(Context context) {
        Display defaultDisplay;
        boolean z5;
        boolean z6;
        int i6;
        Resources resources;
        int identifier;
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                defaultDisplay.getMetrics(new DisplayMetrics());
                Point point = new Point();
                defaultDisplay.getCurrentSizeRange(point, new Point());
                int min = Math.min(point.x, point.y);
                Rect rect = f3.f18250a;
                float f6 = min / (r4.densityDpi / 160.0f);
                float min2 = Math.min(r6.x, r6.y) / (r4.densityDpi / 160.0f);
                if (f6 > 0.0f && min2 > 0.0f) {
                    if (min2 / f6 <= 1.85f && f6 / min2 <= 1.85f) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    try {
                        resources = context.getResources();
                        identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
                    } catch (Throwable unused) {
                    }
                    if (identifier > 0) {
                        if (resources.getBoolean(identifier)) {
                            z6 = true;
                            float[] fArr = {296.0f, 359.0f, 335.0f, 406.0f, 450.0f, 575.0f};
                            float[] fArr2 = {491.33f, 567.0f, 567.0f, 694.0f, 950.0f, 904.0f};
                            if (!z6 && !z5) {
                                i6 = 6;
                                int[] iArr = {5, 5, i6, 6, 6, 5};
                                float f7 = Float.MAX_VALUE;
                                int i7 = 0;
                                for (int i8 = 0; i8 < 6; i8++) {
                                    float hypot = (float) Math.hypot(fArr[i8] - f6, fArr2[i8] - min2);
                                    if (hypot < f7) {
                                        i7 = i8;
                                        f7 = hypot;
                                    }
                                }
                                return iArr[i7];
                            }
                            i6 = 5;
                            int[] iArr2 = {5, 5, i6, 6, 6, 5};
                            float f72 = Float.MAX_VALUE;
                            int i72 = 0;
                            while (i8 < 6) {
                            }
                            return iArr2[i72];
                        }
                    }
                    z6 = false;
                    float[] fArr3 = {296.0f, 359.0f, 335.0f, 406.0f, 450.0f, 575.0f};
                    float[] fArr22 = {491.33f, 567.0f, 567.0f, 694.0f, 950.0f, 904.0f};
                    if (!z6) {
                        i6 = 6;
                        int[] iArr22 = {5, 5, i6, 6, 6, 5};
                        float f722 = Float.MAX_VALUE;
                        int i722 = 0;
                        while (i8 < 6) {
                        }
                        return iArr22[i722];
                    }
                    i6 = 5;
                    int[] iArr222 = {5, 5, i6, 6, 6, 5};
                    float f7222 = Float.MAX_VALUE;
                    int i7222 = 0;
                    while (i8 < 6) {
                    }
                    return iArr222[i7222];
                }
            }
        } catch (Throwable unused2) {
        }
        return 5;
    }

    public final boolean b(Launcher launcher) {
        int[] n2 = C1893f.n(launcher);
        int min = Math.min(n2[0], n2[1]);
        int max = Math.max(n2[0], n2[1]);
        int i6 = launcher.getResources().getDisplayMetrics().densityDpi;
        boolean j6 = C1555b0.j(launcher);
        if (Math.abs(min - this.f18300z) <= 4 && Math.abs(max - this.f18273A) <= 4 && i6 == this.f18274B && j6 == this.f18275C) {
            return false;
        }
        return true;
    }

    public C1576g1(String str, float f6, float f7, int i6, int i7, int i8, int i9, int i10, float f8, float f9, int i11, float f10, int i12) {
        this.f18277a = 0.6f;
        boolean z5 = A2.f16481b;
        this.f18278b = z5;
        this.f18297w = false;
        this.f18298x = true;
        this.f18299y = 0;
        if (!z5 && i11 % 2 == 0) {
            throw new RuntimeException("All Device Profiles must have an odd number of hotseat spaces");
        }
        this.f18287m = str;
        this.f18293s = f6;
        this.f18294t = f7;
        this.f18279c = i6;
        this.f18280d = i7;
        this.e = i8;
        this.f18281f = i9;
        this.f18288n = i10;
        this.g = f8;
        this.f18284j = f9;
        this.f18285k = i11;
        this.f18289o = f10;
        this.f18290p = i12;
        this.f18300z = 0;
        this.f18273A = 0;
        this.f18274B = 0;
        this.f18275C = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:170:0x0085, code lost:
    
        if (r54.getResources().getBoolean(r7) != false) goto L5;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x04c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1576g1(Context context) {
        boolean z5;
        int i6;
        int i7;
        float f6;
        float f7;
        C1576g1 c1576g1;
        Point point;
        Point point2;
        int i8;
        float f8;
        float pow;
        int i9;
        Point point3;
        Point point4;
        this.f18277a = 0.6f;
        this.f18278b = A2.f16481b;
        this.f18297w = false;
        this.f18298x = true;
        this.f18299y = 0;
        this.f18296v = context;
        this.f18276D = new w3.k0(context);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.f18295u = windowManager;
        try {
            point3 = new Point();
            point4 = new Point();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            point3.x = displayMetrics.widthPixels;
            point3.y = displayMetrics.heightPixels;
            windowManager.getDefaultDisplay().getSize(point4);
        } catch (Throwable unused) {
        }
        if (point3.y <= point4.y && point3.x <= point4.x) {
            int identifier = context.getResources().getIdentifier("config_showNavigationBar", "bool", "android");
            if (identifier > 0) {
                context.getResources().getBoolean(identifier);
            }
            if (identifier > 0) {
            }
            z5 = false;
            this.f18297w = z5;
            if (z5) {
                boolean z6 = f3.f18259l;
            }
            this.f18298x = this.f18276D.f24797a.getBoolean("hide_navigation", true);
            if (z5) {
                i6 = 0;
            } else {
                Context context2 = this.f18296v;
                Resources resources = context2.getResources();
                int identifier2 = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                if (identifier2 > 0) {
                    i6 = resources.getDimensionPixelSize(identifier2);
                } else {
                    i6 = context2.getResources().getDimensionPixelSize(R.dimen.navigation_bar_height);
                }
            }
            this.f18299y = i6;
            ActivityManager activityManager = (ActivityManager) this.f18296v.getSystemService("activity");
            if ((f3.f18259l || (activityManager != null && activityManager.isLowRamDevice())) && !this.f18276D.b("notFirstRunning")) {
                this.f18276D.g("notFirstRunning", true);
                this.f18276D.g("preference_blur_widget", false);
            }
            int i10 = this.f18276D.f24797a.getInt("use_grid_size", 0);
            Resources resources2 = context.getResources();
            TypedValue typedValue = new TypedValue();
            resources2.getValue(R.dimen.icon_padding_percent, typedValue, true);
            float f9 = typedValue.getFloat();
            boolean j6 = C1555b0.j(context);
            i7 = this.f18276D.f24797a.getInt("icon_padding_edge_progress", -1);
            if (i7 < 0) {
                float f10 = f9 / 100.0f;
                this.f18277a = Math.max(0, Math.min(20, i7)) < 10 ? f9 - ((10 - r10) * f10) : f9 + ((r10 - 10) * f10);
            } else {
                float f11 = this.f18276D.f24797a.getFloat("icon_padding_edge", 0.0f);
                if (f11 > 0.0f) {
                    this.f18277a = j6 ? Math.min(f11, f9 * 1.15f) : f11;
                } else {
                    this.f18277a = f9;
                }
            }
            Display defaultDisplay = this.f18295u.getDefaultDisplay();
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics2);
            Point point5 = new Point();
            Point point6 = new Point();
            defaultDisplay.getCurrentSizeRange(point5, point6);
            float min = Math.min(point5.x, point5.y) / (displayMetrics2.densityDpi / 160.0f);
            this.f18293s = min;
            float min2 = Math.min(point6.x, point6.y) / (displayMetrics2.densityDpi / 160.0f);
            this.f18294t = min2;
            boolean z7 = min2 / min <= 1.85f || min / min2 > 1.85f;
            ArrayList arrayList = new ArrayList();
            int i11 = i10 == 0 ? i10 : 5;
            boolean z8 = this.f18278b;
            arrayList.add(new C1576g1("Nexus 4 296", 296.0f, 491.33f, i11, 4, 3, 3, 4, 58.0f, 11.0f, !z8 ? 4 : 5, !z8 ? 58.0f : 56.0f, !a() ? R.xml.default_workspace_5x4_samsung : R.xml.default_workspace_5x4));
            arrayList.add(new C1576g1("Nexus 4 359", 359.0f, 567.0f, i10 == 0 ? i10 : 5, 4, 3, 3, 4, 58.0f, 11.0f, !z8 ? 4 : 5, !z8 ? 58.0f : 56.0f, !a() ? R.xml.default_workspace_5x4_samsung : R.xml.default_workspace_5x4));
            arrayList.add(new C1576g1("Nexus 5", 335.0f, 567.0f, i10 == 0 ? i10 : (z5 || !z7) ? 5 : 6, 4, 3, 3, 4, 58.0f, 11.0f, !z8 ? 4 : 5, !z8 ? 58.0f : 56.0f, !a() ? (z5 || !z7) ? R.xml.default_workspace_5x4_samsung : R.xml.default_workspace_6x4_samsung : (z5 || !z7) ? R.xml.default_workspace_5x4 : R.xml.default_workspace_6x4));
            arrayList.add(new C1576g1("Large Phone", 406.0f, 694.0f, i10 == 0 ? i10 : 6, 4, 3, 3, 4, 60.0f, 10.0f, !z8 ? 4 : 5, 60.0f, !a() ? R.xml.default_workspace_6x4_samsung : R.xml.default_workspace_6x4));
            arrayList.add(new C1576g1("New Large Phone", 450.0f, 950.0f, i10 == 0 ? i10 : 6, 4, 3, 3, 4, 60.0f, 10.0f, !z8 ? 4 : 5, 60.0f, !a() ? R.xml.default_workspace_6x4_samsung : R.xml.default_workspace_6x4));
            arrayList.add(new C1576g1("Tablet", 575.0f, 904.0f, i10 == 0 ? i10 : 5, 4, 3, 3, 4, 60.0f, 10.0f, !z8 ? 4 : 5, 60.0f, !a() ? R.xml.default_workspace_5x4_samsung : R.xml.default_workspace_5x4));
            Collections.sort(arrayList, new C1572f1(this, min, min2));
            f6 = this.f18293s;
            f7 = this.f18294t;
            c1576g1 = (C1576g1) arrayList.get(0);
            if (((float) Math.hypot(c1576g1.f18293s - f6, c1576g1.f18294t - f7)) != 0.0f) {
                point = point5;
                point2 = point6;
            } else {
                c1576g1 = new C1576g1();
                int i12 = 0;
                float f12 = 0.0f;
                while (i12 < arrayList.size() && i12 < 3.0f) {
                    C1576g1 c1576g12 = (C1576g1) arrayList.get(i12);
                    float f13 = f6;
                    C1576g1 c1576g13 = new C1576g1(c1576g12.f18287m, c1576g12.f18293s, c1576g12.f18294t, c1576g12.f18279c, c1576g12.f18280d, c1576g12.e, c1576g12.f18281f, c1576g12.f18288n, c1576g12.g, c1576g12.f18284j, c1576g12.f18285k, c1576g12.f18289o, c1576g12.f18290p);
                    Point point7 = point5;
                    Point point8 = point6;
                    float hypot = (float) Math.hypot(c1576g13.f18293s - f13, c1576g13.f18294t - f7);
                    if (Float.compare(hypot, 0.0f) == 0) {
                        pow = Float.POSITIVE_INFINITY;
                        i8 = i12;
                        f8 = f12;
                    } else {
                        i8 = i12;
                        f8 = f12;
                        pow = (float) (100000.0f / Math.pow(hypot, 5.0f));
                    }
                    f12 = f8 + pow;
                    float f14 = c1576g13.g * pow;
                    c1576g13.g = f14;
                    float f15 = c1576g13.f18284j * pow;
                    c1576g13.f18284j = f15;
                    float f16 = c1576g13.f18289o * pow;
                    c1576g13.f18289o = f16;
                    c1576g1.g += f14;
                    c1576g1.f18284j += f15;
                    c1576g1.f18289o += f16;
                    i12 = i8 + 1;
                    point5 = point7;
                    f6 = f13;
                    point6 = point8;
                }
                point = point5;
                point2 = point6;
                float f17 = 1.0f / f12;
                c1576g1.g *= f17;
                c1576g1.f18284j *= f17;
                c1576g1.f18289o *= f17;
            }
            C1576g1 c1576g14 = (C1576g1) arrayList.get(0);
            String str = c1576g14.f18287m;
            this.f18279c = c1576g14.f18279c;
            this.f18280d = c1576g14.f18280d;
            int i13 = c1576g14.f18285k;
            this.f18285k = i13;
            this.f18286l = i13 / 2;
            this.f18290p = c1576g14.f18290p;
            this.e = c1576g14.e;
            this.f18281f = c1576g14.f18281f;
            this.f18288n = c1576g14.f18288n;
            int[] n2 = C1893f.n(context);
            int min3 = Math.min(n2[0], n2[1]);
            int max = Math.max(n2[0], n2[1]);
            this.f18300z = min3;
            this.f18273A = max;
            this.f18274B = displayMetrics2.densityDpi;
            this.f18275C = j6;
            this.g = c1576g1.g;
            int min4 = (int) ((Math.min(min3, max) / 4.0f) * this.f18277a);
            this.f18282h = min4;
            this.f18284j = c1576g1.f18284j;
            this.f18289o = c1576g1.f18289o;
            int[] iArr = {120, 160, 213, 240, 320, 480, 640};
            int i14 = 640;
            for (i9 = 6; i9 >= 0; i9--) {
                int i15 = iArr[i9];
                if ((i15 * 48.0f) / 160.0f >= min4) {
                    i14 = i15;
                }
            }
            this.f18283i = i14;
            Point point9 = point;
            Point point10 = point2;
            this.f18291q = new C1555b0(context, this, point9, point10, max, min3, true);
            this.f18292r = new C1555b0(context, this, point9, point10, min3, max, false);
        }
        z5 = true;
        this.f18297w = z5;
        if (z5) {
        }
        this.f18298x = this.f18276D.f24797a.getBoolean("hide_navigation", true);
        if (z5) {
        }
        this.f18299y = i6;
        ActivityManager activityManager2 = (ActivityManager) this.f18296v.getSystemService("activity");
        if (f3.f18259l) {
        }
        this.f18276D.g("notFirstRunning", true);
        this.f18276D.g("preference_blur_widget", false);
        int i102 = this.f18276D.f24797a.getInt("use_grid_size", 0);
        Resources resources22 = context.getResources();
        TypedValue typedValue2 = new TypedValue();
        resources22.getValue(R.dimen.icon_padding_percent, typedValue2, true);
        float f92 = typedValue2.getFloat();
        boolean j62 = C1555b0.j(context);
        i7 = this.f18276D.f24797a.getInt("icon_padding_edge_progress", -1);
        if (i7 < 0) {
        }
        Display defaultDisplay2 = this.f18295u.getDefaultDisplay();
        DisplayMetrics displayMetrics22 = new DisplayMetrics();
        defaultDisplay2.getMetrics(displayMetrics22);
        Point point52 = new Point();
        Point point62 = new Point();
        defaultDisplay2.getCurrentSizeRange(point52, point62);
        float min5 = Math.min(point52.x, point52.y) / (displayMetrics22.densityDpi / 160.0f);
        this.f18293s = min5;
        float min22 = Math.min(point62.x, point62.y) / (displayMetrics22.densityDpi / 160.0f);
        this.f18294t = min22;
        if (min22 / min5 <= 1.85f) {
        }
        ArrayList arrayList2 = new ArrayList();
        if (i102 == 0) {
        }
        boolean z82 = this.f18278b;
        arrayList2.add(new C1576g1("Nexus 4 296", 296.0f, 491.33f, i11, 4, 3, 3, 4, 58.0f, 11.0f, !z82 ? 4 : 5, !z82 ? 58.0f : 56.0f, !a() ? R.xml.default_workspace_5x4_samsung : R.xml.default_workspace_5x4));
        arrayList2.add(new C1576g1("Nexus 4 359", 359.0f, 567.0f, i102 == 0 ? i102 : 5, 4, 3, 3, 4, 58.0f, 11.0f, !z82 ? 4 : 5, !z82 ? 58.0f : 56.0f, !a() ? R.xml.default_workspace_5x4_samsung : R.xml.default_workspace_5x4));
        arrayList2.add(new C1576g1("Nexus 5", 335.0f, 567.0f, i102 == 0 ? i102 : (z5 || !z7) ? 5 : 6, 4, 3, 3, 4, 58.0f, 11.0f, !z82 ? 4 : 5, !z82 ? 58.0f : 56.0f, !a() ? (z5 || !z7) ? R.xml.default_workspace_5x4_samsung : R.xml.default_workspace_6x4_samsung : (z5 || !z7) ? R.xml.default_workspace_5x4 : R.xml.default_workspace_6x4));
        arrayList2.add(new C1576g1("Large Phone", 406.0f, 694.0f, i102 == 0 ? i102 : 6, 4, 3, 3, 4, 60.0f, 10.0f, !z82 ? 4 : 5, 60.0f, !a() ? R.xml.default_workspace_6x4_samsung : R.xml.default_workspace_6x4));
        arrayList2.add(new C1576g1("New Large Phone", 450.0f, 950.0f, i102 == 0 ? i102 : 6, 4, 3, 3, 4, 60.0f, 10.0f, !z82 ? 4 : 5, 60.0f, !a() ? R.xml.default_workspace_6x4_samsung : R.xml.default_workspace_6x4));
        arrayList2.add(new C1576g1("Tablet", 575.0f, 904.0f, i102 == 0 ? i102 : 5, 4, 3, 3, 4, 60.0f, 10.0f, !z82 ? 4 : 5, 60.0f, !a() ? R.xml.default_workspace_5x4_samsung : R.xml.default_workspace_5x4));
        Collections.sort(arrayList2, new C1572f1(this, min5, min22));
        f6 = this.f18293s;
        f7 = this.f18294t;
        c1576g1 = (C1576g1) arrayList2.get(0);
        if (((float) Math.hypot(c1576g1.f18293s - f6, c1576g1.f18294t - f7)) != 0.0f) {
        }
        C1576g1 c1576g142 = (C1576g1) arrayList2.get(0);
        String str2 = c1576g142.f18287m;
        this.f18279c = c1576g142.f18279c;
        this.f18280d = c1576g142.f18280d;
        int i132 = c1576g142.f18285k;
        this.f18285k = i132;
        this.f18286l = i132 / 2;
        this.f18290p = c1576g142.f18290p;
        this.e = c1576g142.e;
        this.f18281f = c1576g142.f18281f;
        this.f18288n = c1576g142.f18288n;
        int[] n22 = C1893f.n(context);
        int min32 = Math.min(n22[0], n22[1]);
        int max2 = Math.max(n22[0], n22[1]);
        this.f18300z = min32;
        this.f18273A = max2;
        this.f18274B = displayMetrics22.densityDpi;
        this.f18275C = j62;
        this.g = c1576g1.g;
        int min42 = (int) ((Math.min(min32, max2) / 4.0f) * this.f18277a);
        this.f18282h = min42;
        this.f18284j = c1576g1.f18284j;
        this.f18289o = c1576g1.f18289o;
        int[] iArr2 = {120, 160, 213, 240, 320, 480, 640};
        int i142 = 640;
        while (i9 >= 0) {
        }
        this.f18283i = i142;
        Point point92 = point;
        Point point102 = point2;
        this.f18291q = new C1555b0(context, this, point92, point102, max2, min32, true);
        this.f18292r = new C1555b0(context, this, point92, point102, min32, max2, false);
    }
}
