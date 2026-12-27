package com.luutinhit.launcher6;

import android.appwidget.AppWidgetHostView;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.internal.ads.Kp;
import com.google.android.renderscript.R;
import java.util.concurrent.ConcurrentHashMap;
import l3.C1893f;

/* renamed from: com.luutinhit.launcher6.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1555b0 {

    /* renamed from: n0, reason: collision with root package name */
    public static volatile float f17769n0 = -1.0f;

    /* renamed from: A, reason: collision with root package name */
    public int f17770A;

    /* renamed from: B, reason: collision with root package name */
    public int f17771B;

    /* renamed from: C, reason: collision with root package name */
    public int f17772C;

    /* renamed from: D, reason: collision with root package name */
    public int f17773D;

    /* renamed from: E, reason: collision with root package name */
    public int f17774E;

    /* renamed from: F, reason: collision with root package name */
    public int f17775F;

    /* renamed from: G, reason: collision with root package name */
    public int f17776G;

    /* renamed from: H, reason: collision with root package name */
    public int f17777H;

    /* renamed from: I, reason: collision with root package name */
    public int f17778I;

    /* renamed from: J, reason: collision with root package name */
    public int f17779J;

    /* renamed from: K, reason: collision with root package name */
    public int f17780K;

    /* renamed from: L, reason: collision with root package name */
    public int f17781L;

    /* renamed from: M, reason: collision with root package name */
    public int f17782M;

    /* renamed from: N, reason: collision with root package name */
    public int f17783N;

    /* renamed from: O, reason: collision with root package name */
    public int f17784O;

    /* renamed from: P, reason: collision with root package name */
    public int f17785P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f17786Q;

    /* renamed from: R, reason: collision with root package name */
    public int f17787R;

    /* renamed from: S, reason: collision with root package name */
    public int f17788S;

    /* renamed from: T, reason: collision with root package name */
    public int f17789T;

    /* renamed from: U, reason: collision with root package name */
    public int f17790U;

    /* renamed from: V, reason: collision with root package name */
    public int f17791V;

    /* renamed from: W, reason: collision with root package name */
    public int f17792W;

    /* renamed from: X, reason: collision with root package name */
    public int f17793X;

    /* renamed from: Y, reason: collision with root package name */
    public int f17794Y = 0;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f17795Z;

    /* renamed from: a, reason: collision with root package name */
    public final C1576g1 f17796a;

    /* renamed from: a0, reason: collision with root package name */
    public final int f17797a0;

    /* renamed from: b, reason: collision with root package name */
    public final int f17798b;

    /* renamed from: b0, reason: collision with root package name */
    public int f17799b0;

    /* renamed from: c, reason: collision with root package name */
    public final float f17800c;

    /* renamed from: c0, reason: collision with root package name */
    public int f17801c0;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f17802d;

    /* renamed from: d0, reason: collision with root package name */
    public int f17803d0;
    public final boolean e;

    /* renamed from: e0, reason: collision with root package name */
    public int f17804e0;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f17805f;
    public int f0;
    public final boolean g;

    /* renamed from: g0, reason: collision with root package name */
    public int f17806g0;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f17807h;

    /* renamed from: h0, reason: collision with root package name */
    public int f17808h0;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f17809i;

    /* renamed from: i0, reason: collision with root package name */
    public int f17810i0;

    /* renamed from: j, reason: collision with root package name */
    public final float f17811j;

    /* renamed from: j0, reason: collision with root package name */
    public int f17812j0;

    /* renamed from: k, reason: collision with root package name */
    public final int f17813k;

    /* renamed from: k0, reason: collision with root package name */
    public int f17814k0;

    /* renamed from: l, reason: collision with root package name */
    public final int f17815l;

    /* renamed from: l0, reason: collision with root package name */
    public int f17816l0;

    /* renamed from: m, reason: collision with root package name */
    public final int f17817m;

    /* renamed from: m0, reason: collision with root package name */
    public int f17818m0;

    /* renamed from: n, reason: collision with root package name */
    public final int f17819n;

    /* renamed from: o, reason: collision with root package name */
    public final int f17820o;

    /* renamed from: p, reason: collision with root package name */
    public final int f17821p;

    /* renamed from: q, reason: collision with root package name */
    public final int f17822q;

    /* renamed from: r, reason: collision with root package name */
    public final int f17823r;

    /* renamed from: s, reason: collision with root package name */
    public final int f17824s;

    /* renamed from: t, reason: collision with root package name */
    public final float f17825t;

    /* renamed from: u, reason: collision with root package name */
    public final int f17826u;

    /* renamed from: v, reason: collision with root package name */
    public final int f17827v;

    /* renamed from: w, reason: collision with root package name */
    public final Rect f17828w;

    /* renamed from: x, reason: collision with root package name */
    public int f17829x;

    /* renamed from: y, reason: collision with root package name */
    public final int f17830y;

    /* renamed from: z, reason: collision with root package name */
    public int f17831z;

    /* JADX WARN: Can't wrap try/catch for region: R(35:1|(1:3)(1:70)|4|5|(2:6|7)|(25:9|10|(1:66)(1:14)|15|(1:65)(1:19)|20|(1:64)(1:24)|25|(1:63)(1:28)|29|(2:32|(14:36|37|38|39|(2:41|(9:43|44|(1:46)(1:57)|47|(1:49)(1:56)|50|(1:52)|53|54))|59|44|(0)(0)|47|(0)(0)|50|(0)|53|54))|62|37|38|39|(0)|59|44|(0)(0)|47|(0)(0)|50|(0)|53|54)|68|10|(1:12)|66|15|(1:17)|65|20|(1:22)|64|25|(0)|63|29|(16:32|(1:34)|36|37|38|39|(0)|59|44|(0)(0)|47|(0)(0)|50|(0)|53|54)|62|37|38|39|(0)|59|44|(0)(0)|47|(0)(0)|50|(0)|53|54) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e2, code lost:
    
        r0.getMessage();
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7 A[Catch: all -> 0x00e1, TRY_LEAVE, TryCatch #0 {all -> 0x00e1, blocks: (B:39:0x00cd, B:41:0x00d7), top: B:38:0x00cd }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1555b0(Context context, C1576g1 c1576g1, Point point, Point point2, int i6, int i7, boolean z5) {
        float f6;
        float f7;
        int i8;
        boolean j6;
        int i9;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int identifier;
        int identifier2;
        float f8;
        float f9;
        Resources resources;
        int identifier3;
        this.f17809i = false;
        this.f17795Z = false;
        this.f17796a = c1576g1;
        this.g = z5;
        if (i6 > i7) {
            f6 = i6;
            f7 = i7;
        } else {
            f6 = i7;
            f7 = i6;
        }
        this.f17811j = f6 / f7;
        c1576g1.getClass();
        try {
            resources = c1576g1.f18296v.getResources();
            identifier3 = resources.getIdentifier("status_bar_height", "dimen", "android");
        } catch (Throwable unused) {
        }
        if (identifier3 > 0) {
            i8 = resources.getDimensionPixelSize(identifier3);
            this.f17813k = i8;
            Resources resources2 = context.getResources();
            DisplayMetrics displayMetrics = resources2.getDisplayMetrics();
            j6 = j(context);
            if (Build.VERSION.SDK_INT < 24 && Kp.a() > 0) {
                i9 = Kp.a();
            } else {
                i9 = displayMetrics.densityDpi;
            }
            float min = (Math.min(i6, i7) * 160.0f) / Math.max(1, i9);
            if (j6 && !resources2.getBoolean(R.bool.is_large_tablet)) {
                z6 = false;
            } else {
                z6 = true;
            }
            this.f17802d = z6;
            if (!j6 && min >= 720.0f) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.e = z7;
            if (z6 && !z7) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.f17805f = z8;
            if (!z5 && !z6) {
                f8 = i6;
                f9 = i7;
                if (f9 / f8 <= 1.85f || f8 / f9 > 1.85f) {
                    z9 = true;
                    this.f17807h = z9;
                    this.f17786Q = this.f17796a.f18276D.b("marginHotseat");
                    this.f17795Z = this.f17796a.f18276D.b("iphone_8_style");
                    identifier2 = resources2.getIdentifier("config_navBarInteractionMode", "integer", "android");
                    if (identifier2 > 0) {
                        if (resources2.getInteger(identifier2) == 2) {
                            z10 = true;
                            this.f17809i = z10;
                            identifier = context.getResources().getIdentifier("navigation_bar_gesture_height", "dimen", "android");
                            if (identifier != 0) {
                                context.getResources().getDimensionPixelSize(identifier);
                            } else {
                                float f10 = context.getResources().getDisplayMetrics().density;
                            }
                            resources2.getBoolean(R.bool.hotseat_transpose_layout_with_orientation);
                            this.f17828w = AppWidgetHostView.getDefaultPaddingForWidget(context, new ComponentName(context.getPackageName(), C1555b0.class.getName()), null);
                            int dimensionPixelSize = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_edge_margin);
                            this.f17827v = dimensionPixelSize;
                            this.f17826u = dimensionPixelSize * 2;
                            this.f17829x = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_margin) + resources2.getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_height);
                            this.f17830y = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_workspace_page_spacing);
                            this.f17821p = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_overview_min_icon_zone_height);
                            this.f17822q = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_overview_max_icon_zone_height);
                            this.f17823r = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_overview_bar_item_width);
                            this.f17824s = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_overview_bar_spacer_width);
                            this.f17825t = resources2.getInteger(R.integer.config_dynamic_grid_overview_icon_zone_percentage) / 100.0f;
                            int dimensionPixelSize2 = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_icon_drawable_padding);
                            float f11 = c1576g1.g;
                            Rect rect = f3.f18250a;
                            this.f17797a0 = Math.round(TypedValue.applyDimension(1, f11, displayMetrics));
                            this.f17815l = i6;
                            this.f17817m = i7;
                            int min2 = Math.min(i6, i7);
                            this.f17798b = min2;
                            float max = Math.max(resources2.getDimensionPixelSize(R.dimen.widget_round_corner), min2 * 0.063f);
                            this.f17800c = max;
                            f17769n0 = max;
                            if (z5) {
                                this.f17819n = point2.x;
                                this.f17820o = point.y;
                            } else {
                                this.f17819n = point.x;
                                this.f17820o = point2.y;
                            }
                            w3.P.e(context);
                            m(dimensionPixelSize2, resources2, displayMetrics);
                            float f12 = this.f17781L * this.f17796a.f18279c;
                            Rect i10 = i();
                            m(f12 <= ((float) ((this.f17820o - i10.top) - i10.bottom)) ? dimensionPixelSize2 : 0, resources2, displayMetrics);
                            context.getResources().getInteger(R.integer.config_allAppsButtonPaddingPercent);
                            context.getResources().getDimensionPixelSize(R.dimen.all_apps_button_scale_down);
                        }
                    }
                    z10 = false;
                    this.f17809i = z10;
                    identifier = context.getResources().getIdentifier("navigation_bar_gesture_height", "dimen", "android");
                    if (identifier != 0) {
                    }
                    resources2.getBoolean(R.bool.hotseat_transpose_layout_with_orientation);
                    this.f17828w = AppWidgetHostView.getDefaultPaddingForWidget(context, new ComponentName(context.getPackageName(), C1555b0.class.getName()), null);
                    int dimensionPixelSize3 = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_edge_margin);
                    this.f17827v = dimensionPixelSize3;
                    this.f17826u = dimensionPixelSize3 * 2;
                    this.f17829x = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_margin) + resources2.getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_height);
                    this.f17830y = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_workspace_page_spacing);
                    this.f17821p = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_overview_min_icon_zone_height);
                    this.f17822q = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_overview_max_icon_zone_height);
                    this.f17823r = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_overview_bar_item_width);
                    this.f17824s = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_overview_bar_spacer_width);
                    this.f17825t = resources2.getInteger(R.integer.config_dynamic_grid_overview_icon_zone_percentage) / 100.0f;
                    int dimensionPixelSize22 = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_icon_drawable_padding);
                    float f112 = c1576g1.g;
                    Rect rect2 = f3.f18250a;
                    this.f17797a0 = Math.round(TypedValue.applyDimension(1, f112, displayMetrics));
                    this.f17815l = i6;
                    this.f17817m = i7;
                    int min22 = Math.min(i6, i7);
                    this.f17798b = min22;
                    float max2 = Math.max(resources2.getDimensionPixelSize(R.dimen.widget_round_corner), min22 * 0.063f);
                    this.f17800c = max2;
                    f17769n0 = max2;
                    if (z5) {
                    }
                    w3.P.e(context);
                    m(dimensionPixelSize22, resources2, displayMetrics);
                    float f122 = this.f17781L * this.f17796a.f18279c;
                    Rect i102 = i();
                    m(f122 <= ((float) ((this.f17820o - i102.top) - i102.bottom)) ? dimensionPixelSize22 : 0, resources2, displayMetrics);
                    context.getResources().getInteger(R.integer.config_allAppsButtonPaddingPercent);
                    context.getResources().getDimensionPixelSize(R.dimen.all_apps_button_scale_down);
                }
            }
            z9 = false;
            this.f17807h = z9;
            this.f17786Q = this.f17796a.f18276D.b("marginHotseat");
            this.f17795Z = this.f17796a.f18276D.b("iphone_8_style");
            identifier2 = resources2.getIdentifier("config_navBarInteractionMode", "integer", "android");
            if (identifier2 > 0) {
            }
            z10 = false;
            this.f17809i = z10;
            identifier = context.getResources().getIdentifier("navigation_bar_gesture_height", "dimen", "android");
            if (identifier != 0) {
            }
            resources2.getBoolean(R.bool.hotseat_transpose_layout_with_orientation);
            this.f17828w = AppWidgetHostView.getDefaultPaddingForWidget(context, new ComponentName(context.getPackageName(), C1555b0.class.getName()), null);
            int dimensionPixelSize32 = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_edge_margin);
            this.f17827v = dimensionPixelSize32;
            this.f17826u = dimensionPixelSize32 * 2;
            this.f17829x = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_margin) + resources2.getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_height);
            this.f17830y = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_workspace_page_spacing);
            this.f17821p = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_overview_min_icon_zone_height);
            this.f17822q = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_overview_max_icon_zone_height);
            this.f17823r = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_overview_bar_item_width);
            this.f17824s = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_overview_bar_spacer_width);
            this.f17825t = resources2.getInteger(R.integer.config_dynamic_grid_overview_icon_zone_percentage) / 100.0f;
            int dimensionPixelSize222 = resources2.getDimensionPixelSize(R.dimen.dynamic_grid_icon_drawable_padding);
            float f1122 = c1576g1.g;
            Rect rect22 = f3.f18250a;
            this.f17797a0 = Math.round(TypedValue.applyDimension(1, f1122, displayMetrics));
            this.f17815l = i6;
            this.f17817m = i7;
            int min222 = Math.min(i6, i7);
            this.f17798b = min222;
            float max22 = Math.max(resources2.getDimensionPixelSize(R.dimen.widget_round_corner), min222 * 0.063f);
            this.f17800c = max22;
            f17769n0 = max22;
            if (z5) {
            }
            w3.P.e(context);
            m(dimensionPixelSize222, resources2, displayMetrics);
            float f1222 = this.f17781L * this.f17796a.f18279c;
            Rect i1022 = i();
            m(f1222 <= ((float) ((this.f17820o - i1022.top) - i1022.bottom)) ? dimensionPixelSize222 : 0, resources2, displayMetrics);
            context.getResources().getInteger(R.integer.config_allAppsButtonPaddingPercent);
            context.getResources().getDimensionPixelSize(R.dimen.all_apps_button_scale_down);
        }
        i8 = 0;
        this.f17813k = i8;
        Resources resources22 = context.getResources();
        DisplayMetrics displayMetrics2 = resources22.getDisplayMetrics();
        j6 = j(context);
        if (Build.VERSION.SDK_INT < 24) {
        }
        i9 = displayMetrics2.densityDpi;
        float min3 = (Math.min(i6, i7) * 160.0f) / Math.max(1, i9);
        if (j6) {
        }
        z6 = true;
        this.f17802d = z6;
        if (!j6) {
        }
        z7 = false;
        this.e = z7;
        if (z6) {
        }
        z8 = false;
        this.f17805f = z8;
        if (!z5) {
            f8 = i6;
            f9 = i7;
            if (f9 / f8 <= 1.85f) {
            }
            z9 = true;
            this.f17807h = z9;
            this.f17786Q = this.f17796a.f18276D.b("marginHotseat");
            this.f17795Z = this.f17796a.f18276D.b("iphone_8_style");
            identifier2 = resources22.getIdentifier("config_navBarInteractionMode", "integer", "android");
            if (identifier2 > 0) {
            }
            z10 = false;
            this.f17809i = z10;
            identifier = context.getResources().getIdentifier("navigation_bar_gesture_height", "dimen", "android");
            if (identifier != 0) {
            }
            resources22.getBoolean(R.bool.hotseat_transpose_layout_with_orientation);
            this.f17828w = AppWidgetHostView.getDefaultPaddingForWidget(context, new ComponentName(context.getPackageName(), C1555b0.class.getName()), null);
            int dimensionPixelSize322 = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_edge_margin);
            this.f17827v = dimensionPixelSize322;
            this.f17826u = dimensionPixelSize322 * 2;
            this.f17829x = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_margin) + resources22.getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_height);
            this.f17830y = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_workspace_page_spacing);
            this.f17821p = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_overview_min_icon_zone_height);
            this.f17822q = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_overview_max_icon_zone_height);
            this.f17823r = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_overview_bar_item_width);
            this.f17824s = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_overview_bar_spacer_width);
            this.f17825t = resources22.getInteger(R.integer.config_dynamic_grid_overview_icon_zone_percentage) / 100.0f;
            int dimensionPixelSize2222 = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_icon_drawable_padding);
            float f11222 = c1576g1.g;
            Rect rect222 = f3.f18250a;
            this.f17797a0 = Math.round(TypedValue.applyDimension(1, f11222, displayMetrics2));
            this.f17815l = i6;
            this.f17817m = i7;
            int min2222 = Math.min(i6, i7);
            this.f17798b = min2222;
            float max222 = Math.max(resources22.getDimensionPixelSize(R.dimen.widget_round_corner), min2222 * 0.063f);
            this.f17800c = max222;
            f17769n0 = max222;
            if (z5) {
            }
            w3.P.e(context);
            m(dimensionPixelSize2222, resources22, displayMetrics2);
            float f12222 = this.f17781L * this.f17796a.f18279c;
            Rect i10222 = i();
            m(f12222 <= ((float) ((this.f17820o - i10222.top) - i10222.bottom)) ? dimensionPixelSize2222 : 0, resources22, displayMetrics2);
            context.getResources().getInteger(R.integer.config_allAppsButtonPaddingPercent);
            context.getResources().getDimensionPixelSize(R.dimen.all_apps_button_scale_down);
        }
        z9 = false;
        this.f17807h = z9;
        this.f17786Q = this.f17796a.f18276D.b("marginHotseat");
        this.f17795Z = this.f17796a.f18276D.b("iphone_8_style");
        identifier2 = resources22.getIdentifier("config_navBarInteractionMode", "integer", "android");
        if (identifier2 > 0) {
        }
        z10 = false;
        this.f17809i = z10;
        identifier = context.getResources().getIdentifier("navigation_bar_gesture_height", "dimen", "android");
        if (identifier != 0) {
        }
        resources22.getBoolean(R.bool.hotseat_transpose_layout_with_orientation);
        this.f17828w = AppWidgetHostView.getDefaultPaddingForWidget(context, new ComponentName(context.getPackageName(), C1555b0.class.getName()), null);
        int dimensionPixelSize3222 = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_edge_margin);
        this.f17827v = dimensionPixelSize3222;
        this.f17826u = dimensionPixelSize3222 * 2;
        this.f17829x = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_margin) + resources22.getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_height);
        this.f17830y = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_workspace_page_spacing);
        this.f17821p = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_overview_min_icon_zone_height);
        this.f17822q = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_overview_max_icon_zone_height);
        this.f17823r = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_overview_bar_item_width);
        this.f17824s = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_overview_bar_spacer_width);
        this.f17825t = resources22.getInteger(R.integer.config_dynamic_grid_overview_icon_zone_percentage) / 100.0f;
        int dimensionPixelSize22222 = resources22.getDimensionPixelSize(R.dimen.dynamic_grid_icon_drawable_padding);
        float f112222 = c1576g1.g;
        Rect rect2222 = f3.f18250a;
        this.f17797a0 = Math.round(TypedValue.applyDimension(1, f112222, displayMetrics2));
        this.f17815l = i6;
        this.f17817m = i7;
        int min22222 = Math.min(i6, i7);
        this.f17798b = min22222;
        float max2222 = Math.max(resources22.getDimensionPixelSize(R.dimen.widget_round_corner), min22222 * 0.063f);
        this.f17800c = max2222;
        f17769n0 = max2222;
        if (z5) {
        }
        w3.P.e(context);
        m(dimensionPixelSize22222, resources22, displayMetrics2);
        float f122222 = this.f17781L * this.f17796a.f18279c;
        Rect i102222 = i();
        m(f122222 <= ((float) ((this.f17820o - i102222.top) - i102222.bottom)) ? dimensionPixelSize22222 : 0, resources22, displayMetrics2);
        context.getResources().getInteger(R.integer.config_allAppsButtonPaddingPercent);
        context.getResources().getDimensionPixelSize(R.dimen.all_apps_button_scale_down);
    }

    public static float a(Resources resources, float f6) {
        Paint paint = new Paint();
        ConcurrentHashMap concurrentHashMap = w3.m0.f24802a;
        paint.setTypeface(w3.m0.b(resources.getAssets(), "fonts/TextMedium.otf", Typeface.DEFAULT));
        paint.setTextSize(f6);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return (-fontMetrics.top) + fontMetrics.bottom;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float h(Context context) {
        float f6;
        if (f17769n0 > 0.0f) {
            return f17769n0;
        }
        if (context == null) {
            return 60.0f;
        }
        if (context instanceof Launcher) {
            Launcher launcher = (Launcher) context;
            if (launcher.getDeviceProfile() != null) {
                f6 = launcher.getDeviceProfile().f17800c;
                if (f6 > 0.0f) {
                    f17769n0 = f6;
                }
                if (f6 > 0.0f) {
                    return 60.0f;
                }
                return f6;
            }
        }
        Launcher l2 = w3.j0.l(context);
        if (l2 != null && l2.getDeviceProfile() != null) {
            f6 = l2.getDeviceProfile().f17800c;
        } else {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int min = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
            try {
                f6 = Math.max(context.getResources().getDimensionPixelSize(R.dimen.widget_round_corner), min * 0.063f);
            } catch (Exception unused) {
                f6 = min * 0.063f;
            }
        }
        if (f6 > 0.0f) {
        }
        if (f6 > 0.0f) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean j(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            int[] n2 = C1893f.n(context);
            int min = Math.min(n2[0], n2[1]);
            int a6 = Kp.a();
            if (a6 <= 0) {
                a6 = context.getResources().getDisplayMetrics().densityDpi;
            }
            if (a6 <= 0) {
                return context.getResources().getBoolean(R.bool.is_tablet);
            }
            if ((min * 160.0f) / a6 >= 600.0f) {
                return true;
            }
            return false;
        }
        if (context.getResources().getConfiguration().smallestScreenWidthDp >= 600 || context.getResources().getBoolean(R.bool.is_tablet)) {
        }
    }

    public final int b(int i6) {
        int max = Math.max(0, i6);
        C1576g1 c1576g1 = this.f17796a;
        if (c1576g1.f18297w && c1576g1.f18298x) {
            max = this.f17795Z ? 0 : this.f17787R;
        }
        if (this.f17786Q) {
            max += this.f17787R;
        }
        return Math.max(0, max);
    }

    public final void c(int i6, Resources resources) {
        float f6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        double d6;
        this.f17776G = Math.max(1, i6);
        int max = Math.max(1, Math.round((w3.P.f24692b.f24678c / 100.0f) * (this.f17776G / 5.0f)));
        this.f17777H = max;
        this.f17778I = (int) a(resources, max);
        int i13 = this.f17776G;
        this.f17790U = i13;
        this.f17788S = i13;
        this.f17789T = i13;
        int i14 = 0;
        if (!this.f17802d && !this.g) {
            int max2 = Math.max(1, (f() - (this.f17776G * 4)) / 10);
            this.f17774E = max2;
            this.f17775F = max2;
            int max3 = Math.max(1, this.f17798b / 15);
            this.f17771B = max3;
            this.f17772C = max3 / 3;
            int i15 = this.f17774E;
            int i16 = (int) (i15 / 3.9d);
            this.f17794Y = i16;
            double d7 = (max3 * 0.8d) + this.f17776G + this.f17778I;
            int i17 = (int) ((i16 * 2) + d7);
            this.f17791V = i17;
            this.f17792W = (int) d7;
            this.f17829x = (int) (i17 / 3.3f);
            this.f17787R = Math.max(0, i15 - i16);
            this.f17780K = (f() - (this.f17775F * 2)) / this.f17796a.f18280d;
            int e = e();
            int i18 = this.f17829x;
            int i19 = e - i18;
            boolean z5 = this.f17807h;
            if (z5 && this.f17809i) {
                i9 = this.f17787R;
            } else {
                i9 = 0;
            }
            int i20 = (i19 - i9) - this.f17793X;
            if (this.f17786Q) {
                i10 = this.f17787R;
            } else {
                i10 = 0;
            }
            int i21 = (i20 - i10) - this.f17813k;
            C1576g1 c1576g1 = this.f17796a;
            if (c1576g1.f18297w && !c1576g1.f18298x) {
                i11 = c1576g1.f18299y;
            } else {
                i11 = 0;
            }
            int i22 = i21 - i11;
            if (z5) {
                i12 = this.f17774E;
            } else {
                i12 = 0;
            }
            int i23 = i22 - i12;
            if (z5) {
                double d8 = this.f17774E;
                double d9 = this.f17811j;
                if (this.f17809i) {
                    d6 = 2.2d;
                } else {
                    d6 = 2.0d;
                }
                i14 = (int) ((d9 + d6) * d8);
            } else if (this.f17809i) {
                i14 = i18;
            }
            this.f17781L = (i23 - i14) / c1576g1.f18279c;
        } else {
            this.f17774E = Math.max(1, Math.min(Math.max(1, (this.f17798b - (i13 * 4)) / 10), (int) (this.f17776G * 0.45f)));
            int max4 = Math.max(1, Math.min(this.f17798b / 15, (int) (this.f17776G * 0.48f)));
            this.f17771B = max4;
            this.f17772C = max4 / 3;
            int i24 = this.f17774E;
            int i25 = (int) (i24 / 3.9d);
            this.f17794Y = i25;
            double d10 = (max4 * 0.8d) + this.f17776G + this.f17778I;
            int i26 = (int) ((i25 * 2) + d10);
            this.f17791V = i26;
            this.f17792W = (int) d10;
            this.f17829x = (int) (i26 / 3.3f);
            this.f17787R = Math.max(0, i24 - i25);
            float e4 = e();
            if (this.g) {
                f6 = 1.08f;
            } else {
                f6 = 0.78f;
            }
            this.f17775F = Math.max(this.f17774E, (f() - Math.min(f() - (this.f17774E * 2), Math.max((this.f17774E * 8) + (this.f17776G * 4), (int) (e4 * f6)))) / 2);
            this.f17780K = Math.max(this.f17776G, (f() - (this.f17775F * 2)) / this.f17796a.f18280d);
            int i27 = this.f17793X;
            if (i27 <= 0) {
                i27 = this.f17791V;
            }
            if (this.g) {
                i7 = this.f17774E;
            } else {
                i7 = (int) (this.f17774E * 1.2f);
            }
            int e6 = (e() - this.f17829x) - i27;
            if (this.f17786Q) {
                i8 = this.f17787R;
            } else {
                i8 = 0;
            }
            int i28 = (e6 - i8) - this.f17813k;
            C1576g1 c1576g12 = this.f17796a;
            if (c1576g12.f18297w && !c1576g12.f18298x) {
                i14 = c1576g12.f18299y;
            }
            this.f17781L = (((i28 - i14) - this.f17774E) - i7) / c1576g12.f18279c;
        }
        int i29 = (this.f17774E * 4) + (this.f17776G * 3);
        this.f17770A = i29;
        this.f17831z = i29;
    }

    public final int d(int i6) {
        double d6;
        double max = Math.max(0, i6) + this.f17793X;
        double d7 = this.f17829x;
        if (this.f17807h) {
            d6 = 0.75d;
        } else if (this.f17796a.f18279c >= 6) {
            d6 = 0.5d;
        } else {
            d6 = 0.6d;
        }
        return (int) ((d7 * d6) + max);
    }

    public final int e() {
        boolean z5 = this.g;
        int i6 = this.f17817m;
        int i7 = this.f17815l;
        if (z5) {
            return Math.min(i7, i6);
        }
        return Math.max(i7, i6);
    }

    public final int f() {
        boolean z5 = this.g;
        int i6 = this.f17817m;
        int i7 = this.f17815l;
        if (z5) {
            return Math.max(i7, i6);
        }
        return Math.min(i7, i6);
    }

    public final Rect g() {
        Rect rect = new Rect();
        int i6 = this.f17803d0 + this.f17806g0 + this.f17812j0 + this.f17818m0;
        boolean z5 = this.f17802d;
        int i7 = this.f17819n;
        if (z5) {
            int f6 = f();
            int i8 = this.f17827v;
            int i9 = this.f17796a.f18280d;
            int i10 = (((f6 - (i8 * 2)) - (this.f17780K * i9)) / ((i9 + 1) * 2)) + i8;
            rect.set(i10, 0, i7 - i10, i6);
            return rect;
        }
        Rect rect2 = this.f17828w;
        int i11 = rect2.left;
        int i12 = this.f17826u;
        rect.set(i12 - i11, 0, i7 - (i12 - rect2.right), i6);
        return rect;
    }

    public final Rect i() {
        int i6;
        int i7;
        double d6;
        int i8;
        int i9;
        g();
        Rect rect = new Rect();
        if (this.f17802d) {
            if (this.g) {
                i8 = this.f17774E;
            } else {
                i8 = (int) (this.f17774E * 1.2f);
            }
            int i10 = this.f17793X + this.f17829x;
            if (this.f17786Q) {
                i9 = this.f17787R;
            } else {
                i9 = 0;
            }
            i7 = i10 + i9 + i8;
        } else {
            int i11 = this.f17793X;
            int i12 = this.f17829x;
            int i13 = i11 + i12;
            if (this.f17786Q) {
                i6 = this.f17787R;
            } else {
                i6 = 0;
            }
            int i14 = i13 + i6;
            boolean z5 = this.f17809i;
            if (this.f17807h) {
                double d7 = this.f17774E;
                double d8 = this.f17811j;
                if (z5) {
                    d6 = 2.2d;
                } else {
                    d6 = 2.0d;
                }
                i12 = (int) ((d8 + d6) * d7);
            } else if (!z5) {
                i12 = 0;
            }
            i7 = i12 + i14;
        }
        rect.set(0, 0, 0, i7);
        return rect;
    }

    public final void k(Launcher launcher) {
        ViewGroup overviewPanel = launcher.getOverviewPanel();
        if (overviewPanel != null) {
            boolean z5 = f3.z(launcher.getResources());
            int min = Math.min(this.f17822q, Math.max(this.f17821p, (int) (this.f17825t * this.f17820o)));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) overviewPanel.getLayoutParams();
            layoutParams.gravity = 81;
            int i6 = 0;
            for (int i7 = 0; i7 < overviewPanel.getChildCount(); i7++) {
                if (overviewPanel.getChildAt(i7).getVisibility() != 8) {
                    i6++;
                }
            }
            int i8 = this.f17823r * i6;
            int i9 = i6 - 1;
            layoutParams.width = Math.min(this.f17819n, (this.f17824s * i9) + i8);
            layoutParams.height = min;
            overviewPanel.setLayoutParams(layoutParams);
            int i10 = layoutParams.width;
            if (i10 > i8 && i6 > 1) {
                int i11 = (i10 - i8) / i9;
                View view = null;
                for (int i12 = 0; i12 < i6; i12++) {
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        if (z5) {
                            marginLayoutParams.leftMargin = i11;
                        } else {
                            marginLayoutParams.rightMargin = i11;
                        }
                        view.setLayoutParams(marginLayoutParams);
                        view = null;
                    }
                    View childAt = overviewPanel.getChildAt(i12);
                    if (childAt.getVisibility() != 8) {
                        view = childAt;
                    }
                }
            }
        }
    }

    public final void l(int i6) {
        int i7;
        if (i6 == 1) {
            this.f17793X = this.f17792W;
            this.f17818m0 = this.f17816l0;
            this.f17812j0 = this.f17810i0;
            if (this.f17805f) {
                i7 = this.f17804e0;
            } else {
                i7 = this.f0;
            }
            this.f17806g0 = i7;
            return;
        }
        this.f17793X = this.f17791V;
        this.f17818m0 = this.f17814k0;
        this.f17812j0 = this.f17808h0;
        this.f17806g0 = this.f0;
    }

    public final void m(int i6, Resources resources, DisplayMetrics displayMetrics) {
        float f6;
        C1576g1 c1576g1 = this.f17796a;
        this.f17776G = c1576g1.f18282h;
        this.f17779J = i6;
        this.f17814k0 = resources.getDimensionPixelSize(R.dimen.dynamic_grid_search_bar_height);
        this.f17816l0 = resources.getDimensionPixelSize(R.dimen.dynamic_grid_search_bar_height_tall);
        this.f17799b0 = resources.getDimensionPixelSize(R.dimen.qsb_internal_padding_top);
        this.f17801c0 = resources.getDimensionPixelSize(R.dimen.qsb_internal_padding_bottom);
        this.f0 = resources.getDimensionPixelSize(R.dimen.dynamic_grid_search_bar_extra_top_padding);
        this.f17804e0 = resources.getDimensionPixelSize(R.dimen.dynamic_grid_search_bar_negative_top_padding_short);
        boolean z5 = this.f17802d;
        if (z5) {
            this.f17803d0 = this.f17799b0;
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.dynamic_grid_search_bar_bottom_padding_tablet) + this.f17801c0;
            this.f17808h0 = dimensionPixelSize;
            this.f17810i0 = dimensionPixelSize;
        } else {
            this.f17803d0 = this.f17799b0;
            this.f17808h0 = resources.getDimensionPixelSize(R.dimen.dynamic_grid_search_bar_bottom_padding) + this.f17801c0;
            this.f17810i0 = resources.getDimensionPixelSize(R.dimen.dynamic_grid_search_bar_bottom_negative_padding_short) + this.f17801c0;
        }
        c(this.f17776G, resources);
        boolean z6 = this.g;
        if (z5 || z6) {
            Rect rect = f3.f18250a;
            int round = Math.round(TypedValue.applyDimension(1, 36.0f, displayMetrics));
            for (int i7 = 0; i7 < 2; i7++) {
                int i8 = this.f17776G;
                int i9 = (int) ((this.f17778I + i8) * 1.08f);
                int i10 = this.f17781L;
                if (i10 >= i9 || i8 <= round) {
                    break;
                }
                int max = Math.max(round, (int) ((i10 / Math.max(1, i9)) * i8 * 0.96f));
                if (max >= this.f17776G) {
                    break;
                }
                c(max, resources);
            }
        }
        this.f17781L = Math.max(this.f17776G + this.f17778I, this.f17781L);
        resources.getDimensionPixelSize(R.dimen.dragViewScale);
        Math.max(1, this.f17776G);
        int i11 = this.f17776G;
        this.f17773D = (int) (i11 * 0.45d);
        if (!z5 && !z6) {
            this.f17783N = this.f17780K;
            this.f17784O = Math.max(this.f17781L, i11 + this.f17778I);
        } else {
            float f7 = f();
            if (z6) {
                f6 = 0.58f;
            } else {
                f6 = 0.76f;
            }
            int i12 = (int) (f7 * f6);
            int max2 = Math.max(1, c1576g1.f18281f);
            int max3 = Math.max(1, c1576g1.e);
            int i13 = this.f17780K;
            int i14 = this.f17776G;
            int min = Math.min(i13, Math.max(this.f17774E + i14, (int) (i14 * 1.75f)));
            this.f17783N = min;
            this.f17783N = Math.min(min, Math.max(this.f17776G + 8, (i12 - (this.f17774E * 2)) / max2));
            int i15 = this.f17781L;
            int i16 = this.f17776G;
            int min2 = Math.min(i15, Math.max(this.f17778I + i16 + ((int) (this.f17774E * 0.4f)), (int) (i16 * 1.75f)));
            this.f17784O = min2;
            this.f17784O = Math.min(min2, Math.max(this.f17776G + this.f17778I, (((int) (e() * 0.66f)) - (this.f17774E * 4)) / max3));
        }
        this.f17782M = this.f17776G;
        float f8 = this.f17777H;
        Rect rect2 = f3.f18250a;
        Paint paint = new Paint();
        paint.setTextSize(f8);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        this.f17785P = Math.max(0, (this.f17774E * 2) - Math.max(0, (this.f17784O - this.f17782M) - Math.max(0, Math.round((-fontMetrics.top) + fontMetrics.bottom))));
    }
}
