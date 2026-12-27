package com.luutinhit.launcherios.themestudio;

import B3.t;
import O.G;
import O.I;
import O.S;
import O.q0;
import android.animation.ValueAnimator;
import android.app.WallpaperManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.u;
import androidx.fragment.app.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.C0431ad;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1576g1;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.leftpage.widgets.B;
import com.luutinhit.launcherios.customui.ColorSeekBar;
import com.luutinhit.launcherios.themestudio.ui.FlexiblePhoneMockupView;
import com.luutinhit.launcherios.themestudio.ui.GlassSurfaceView;
import com.luutinhit.launcherios.themestudio.ui.LiquidTabPillBar;
import com.luutinhit.launcherios.themestudio.ui.RealTimePreviewCanvasView;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import l3.C1893f;
import m3.C1957e;
import w3.C;
import w3.M;
import w3.P;
import w3.j0;

/* loaded from: classes.dex */
public class ThemeStudioActivity extends AppCompatActivity implements P3.m {

    /* renamed from: L0, reason: collision with root package name */
    public static final /* synthetic */ int f20401L0 = 0;

    /* renamed from: A0, reason: collision with root package name */
    public C f20402A0;

    /* renamed from: I, reason: collision with root package name */
    public C1957e f20412I;

    /* renamed from: J, reason: collision with root package name */
    public P3.d f20414J;

    /* renamed from: K, reason: collision with root package name */
    public P3.n f20416K;

    /* renamed from: K0, reason: collision with root package name */
    public Bitmap f20417K0;

    /* renamed from: L, reason: collision with root package name */
    public P3.n f20418L;

    /* renamed from: M, reason: collision with root package name */
    public ArrayList f20419M;

    /* renamed from: R, reason: collision with root package name */
    public volatile P3.n f20424R;

    /* renamed from: T, reason: collision with root package name */
    public k f20426T;

    /* renamed from: Z, reason: collision with root package name */
    public Bitmap f20432Z;

    /* renamed from: a0, reason: collision with root package name */
    public Bitmap f20433a0;

    /* renamed from: b0, reason: collision with root package name */
    public Bitmap f20434b0;

    /* renamed from: c0, reason: collision with root package name */
    public Bitmap f20435c0;

    /* renamed from: d0, reason: collision with root package name */
    public Bitmap[] f20436d0;

    /* renamed from: e0, reason: collision with root package name */
    public ImageView f20437e0;
    public ImageView f0;

    /* renamed from: g0, reason: collision with root package name */
    public View f20438g0;

    /* renamed from: h0, reason: collision with root package name */
    public GlassSurfaceView f20439h0;

    /* renamed from: i0, reason: collision with root package name */
    public GlassSurfaceView f20440i0;

    /* renamed from: j0, reason: collision with root package name */
    public LiquidTabPillBar f20441j0;

    /* renamed from: k0, reason: collision with root package name */
    public ScrollView f20442k0;

    /* renamed from: l0, reason: collision with root package name */
    public FrameLayout f20443l0;

    /* renamed from: m0, reason: collision with root package name */
    public FlexiblePhoneMockupView f20444m0;

    /* renamed from: n0, reason: collision with root package name */
    public RealTimePreviewCanvasView f20445n0;

    /* renamed from: o0, reason: collision with root package name */
    public GlassSurfaceView f20446o0;

    /* renamed from: p0, reason: collision with root package name */
    public View f20447p0;

    /* renamed from: q0, reason: collision with root package name */
    public RecyclerView f20448q0;

    /* renamed from: r0, reason: collision with root package name */
    public GlassSurfaceView f20449r0;

    /* renamed from: s0, reason: collision with root package name */
    public TextView f20450s0;

    /* renamed from: t0, reason: collision with root package name */
    public Q3.n f20451t0;

    /* renamed from: u0, reason: collision with root package name */
    public Q3.g f20452u0;

    /* renamed from: v0, reason: collision with root package name */
    public Q3.e f20453v0;

    /* renamed from: w0, reason: collision with root package name */
    public Q3.k f20454w0;

    /* renamed from: x0, reason: collision with root package name */
    public O3.b f20455x0;

    /* renamed from: y0, reason: collision with root package name */
    public androidx.appcompat.app.h f20456y0;

    /* renamed from: z0, reason: collision with root package name */
    public Q3.j f20457z0;

    /* renamed from: G, reason: collision with root package name */
    public final ExecutorService f20408G = Executors.newSingleThreadExecutor(new com.luutinhit.launcher6.appslibrary.b(3));

    /* renamed from: H, reason: collision with root package name */
    public final Handler f20410H = new Handler(Looper.getMainLooper());

    /* renamed from: N, reason: collision with root package name */
    public volatile boolean f20420N = false;

    /* renamed from: O, reason: collision with root package name */
    public boolean f20421O = false;

    /* renamed from: P, reason: collision with root package name */
    public boolean f20422P = false;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f20423Q = false;

    /* renamed from: S, reason: collision with root package name */
    public final C0431ad f20425S = new C0431ad(2);

    /* renamed from: U, reason: collision with root package name */
    public final BroadcastReceiver f20427U = new BroadcastReceiver() { // from class: com.luutinhit.launcherios.themestudio.ThemeStudioActivity.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String str;
            if (intent != null) {
                str = intent.getAction();
            } else {
                str = null;
            }
            if ("com.luutinhit.launcherios.ACTION_THEME_STUDIO_APPLY_DONE".equals(str)) {
                int i6 = ThemeStudioActivity.f20401L0;
                ThemeStudioActivity.this.G();
            }
        }
    };

    /* renamed from: V, reason: collision with root package name */
    public boolean f20428V = false;

    /* renamed from: W, reason: collision with root package name */
    public int f20429W = 0;

    /* renamed from: X, reason: collision with root package name */
    public int f20430X = -1;

    /* renamed from: Y, reason: collision with root package name */
    public String f20431Y = "";

    /* renamed from: B0, reason: collision with root package name */
    public boolean f20403B0 = false;

    /* renamed from: C0, reason: collision with root package name */
    public boolean f20404C0 = false;

    /* renamed from: D0, reason: collision with root package name */
    public final androidx.activity.result.c f20405D0 = A(new x(2), new i(this, 3));

    /* renamed from: E0, reason: collision with root package name */
    public final androidx.activity.result.c f20406E0 = A(new x(2), new i(this, 4));

    /* renamed from: F0, reason: collision with root package name */
    public final androidx.activity.result.c f20407F0 = A(new x(2), new i(this, 5));

    /* renamed from: G0, reason: collision with root package name */
    public final androidx.activity.result.c f20409G0 = A(new x(2), new i(this, 6));

    /* renamed from: H0, reason: collision with root package name */
    public int f20411H0 = -1;

    /* renamed from: I0, reason: collision with root package name */
    public int f20413I0 = -1;

    /* renamed from: J0, reason: collision with root package name */
    public volatile int f20415J0 = 0;

    public static String F(P3.n nVar) {
        if (!nVar.e) {
            return "system_active";
        }
        if (nVar.f2567d != null) {
            return "uri:" + nVar.f2567d;
        }
        return "preset:" + nVar.f2566c;
    }

    public static void L(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public final void G() {
        if (!this.f20422P && !this.f20420N) {
            this.f20422P = true;
            k kVar = this.f20426T;
            if (kVar != null) {
                this.f20410H.removeCallbacks(kVar);
                this.f20426T = null;
            }
            if (this.f20423Q) {
                try {
                    unregisterReceiver(this.f20427U);
                } catch (Throwable unused) {
                }
                this.f20423Q = false;
            }
            C0431ad c0431ad = this.f20425S;
            AppCompatImageView appCompatImageView = (AppCompatImageView) c0431ad.f11333m;
            if (appCompatImageView != null) {
                appCompatImageView.clearAnimation();
            }
            FrameLayout frameLayout = (FrameLayout) c0431ad.f11332l;
            if (frameLayout != null) {
                frameLayout.animate().cancel();
                ((FrameLayout) c0431ad.f11332l).setVisibility(8);
            }
            if (this.f20424R != null) {
                this.f20418L = this.f20424R;
                this.f20424R = null;
            }
            Toast.makeText(getApplicationContext(), R.string.theme_studio_applied_toast, 0).show();
            j0.A(this);
            finish();
        }
    }

    public final LinearLayout H(int i6) {
        if (i6 == 0) {
            return this.f20451t0.f2806d;
        }
        if (i6 == 1) {
            return this.f20452u0.f2763c;
        }
        if (i6 == 2) {
            return this.f20453v0.f2737c;
        }
        return this.f20454w0.f2788b;
    }

    public final void I() {
        if (this.f20421O) {
            return;
        }
        P3.n nVar = this.f20416K;
        P3.n nVar2 = this.f20418L;
        if (nVar2 == null) {
            nVar.getClass();
        } else if (TextUtils.equals(nVar.f2565b, nVar2.f2565b) && TextUtils.equals(nVar.f2566c, nVar2.f2566c) && TextUtils.equals(nVar.f2567d, nVar2.f2567d) && nVar.e == nVar2.e && nVar.f2568f == nVar2.f2568f && nVar.g == nVar2.g && nVar.f2569h == nVar2.f2569h && nVar.f2570i == nVar2.f2570i && nVar.f2571j == nVar2.f2571j && nVar.f2572k == nVar2.f2572k && nVar.f2573l == nVar2.f2573l && nVar.f2574m == nVar2.f2574m && nVar.f2575n == nVar2.f2575n && nVar.f2576o == nVar2.f2576o && nVar.f2577p == nVar2.f2577p && nVar.f2578q == nVar2.f2578q && nVar.f2579r == nVar2.f2579r && nVar.f2580s == nVar2.f2580s && nVar.f2581t == nVar2.f2581t && nVar.f2582u == nVar2.f2582u && nVar.f2583v == nVar2.f2583v && nVar.f2584w == nVar2.f2584w && nVar.f2585x == nVar2.f2585x && nVar.f2586y == nVar2.f2586y && nVar.f2587z == nVar2.f2587z && nVar.f2560A == nVar2.f2560A && nVar.f2561B == nVar2.f2561B && nVar.f2562C == nVar2.f2562C && nVar.f2563D == nVar2.f2563D) {
            finish();
            return;
        }
        com.bumptech.glide.d.N(this.f20456y0);
        this.f20456y0 = com.bumptech.glide.d.T(this, R.string.theme_studio_discard_title, R.string.theme_studio_discard_message, R.string.theme_studio_keep_editing, R.string.theme_studio_discard, true, new k(this, 1), null);
    }

    public final void J(boolean z5, final boolean z6) {
        final boolean z7;
        String F4;
        final int i6 = this.f20429W + 1;
        this.f20429W = i6;
        this.f20415J0++;
        final Context applicationContext = getApplicationContext();
        final boolean z8 = false;
        if (z5 || !this.f20416K.e) {
            z8 = true;
        }
        P3.n nVar = this.f20416K;
        final String str = nVar.f2566c;
        final String str2 = nVar.f2567d;
        if (!z8 && (str2 != null || TextUtils.isEmpty(nVar.f2565b))) {
            z7 = true;
        } else {
            z7 = false;
        }
        P3.n nVar2 = this.f20416K;
        final int i7 = nVar2.f2572k;
        if (z8) {
            F4 = "system_active";
        } else {
            F4 = F(nVar2);
        }
        final String str3 = F4;
        float max = Math.max(1, this.f20444m0.getRealWidthPx()) / Math.max(1, this.f20444m0.getRealHeightPx());
        final int d6 = Up.d(240, max, 540.0f);
        final int d7 = Up.d(140, max, 360.0f);
        this.f20408G.execute(new Runnable() { // from class: com.luutinhit.launcherios.themestudio.l
            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmap;
                final int i8;
                final ThemeStudioActivity themeStudioActivity = ThemeStudioActivity.this;
                final int i9 = i6;
                boolean z9 = z8;
                Context context = applicationContext;
                String str4 = str2;
                String str5 = str;
                int i10 = d6;
                int i11 = d7;
                final int i12 = i7;
                boolean z10 = z7;
                final String str6 = str3;
                final boolean z11 = z6;
                if (!themeStudioActivity.f20420N && i9 == themeStudioActivity.f20429W) {
                    if (z9) {
                        bitmap = c2.a.I(context, 540);
                    } else if (str4 != null) {
                        bitmap = c2.a.J(context, Uri.parse(str4), 540);
                    } else {
                        bitmap = null;
                    }
                    if (bitmap == null || bitmap.isRecycled()) {
                        bitmap = c2.a.L(context, str5, i10, 540, Bitmap.Config.ARGB_8888);
                    }
                    final Bitmap bitmap2 = bitmap;
                    final Bitmap h6 = c2.a.h(bitmap2, i11, 360, Bitmap.Config.ARGB_8888);
                    final Bitmap c6 = c2.a.c(h6, Math.max(0, Math.min(25, Math.round(i12 * 0.24f))));
                    if (z10) {
                        i8 = j0.f(h6);
                    } else {
                        i8 = -1;
                    }
                    themeStudioActivity.f20410H.post(new Runnable() { // from class: com.luutinhit.launcherios.themestudio.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            P3.n nVar3;
                            ThemeStudioActivity themeStudioActivity2 = ThemeStudioActivity.this;
                            int i13 = i9;
                            Bitmap bitmap3 = c6;
                            Bitmap bitmap4 = h6;
                            Bitmap bitmap5 = bitmap2;
                            String str7 = str6;
                            int i14 = i12;
                            int i15 = i8;
                            boolean z12 = z11;
                            if (!themeStudioActivity2.f20420N && i13 == themeStudioActivity2.f20429W) {
                                themeStudioActivity2.f20431Y = str7;
                                themeStudioActivity2.f20430X = i14 / 5;
                                if (i15 >= 0 && (nVar3 = themeStudioActivity2.f20416K) != null && !nVar3.f2587z) {
                                    nVar3.g(i15);
                                    Q3.e eVar = themeStudioActivity2.f20453v0;
                                    if (eVar != null) {
                                        eVar.c(themeStudioActivity2.f20416K);
                                    }
                                }
                                Bitmap bitmap6 = themeStudioActivity2.f20432Z;
                                Bitmap bitmap7 = themeStudioActivity2.f20433a0;
                                themeStudioActivity2.f20432Z = bitmap5;
                                themeStudioActivity2.f20433a0 = bitmap4;
                                themeStudioActivity2.N(bitmap3, z12);
                                themeStudioActivity2.f20445n0.l(bitmap5, bitmap3, z12);
                                themeStudioActivity2.f20444m0.setDemoGlassBackdrop(bitmap3);
                                int i16 = themeStudioActivity2.f20416K.f2583v;
                                themeStudioActivity2.f20413I0 = i16 / 5;
                                themeStudioActivity2.K(i16);
                                if (bitmap7 != null && bitmap7 != bitmap4 && bitmap7 != bitmap6 && bitmap7 != themeStudioActivity2.f20434b0 && bitmap7 != themeStudioActivity2.f20435c0) {
                                    ThemeStudioActivity.L(bitmap7);
                                }
                                if (bitmap6 != null && bitmap6 != bitmap5 && bitmap6 != themeStudioActivity2.f20434b0 && bitmap6 != themeStudioActivity2.f20435c0) {
                                    ThemeStudioActivity.L(bitmap6);
                                    return;
                                }
                                return;
                            }
                            if (bitmap3 != bitmap4) {
                                ThemeStudioActivity.L(bitmap3);
                            }
                            if (bitmap4 != bitmap5) {
                                ThemeStudioActivity.L(bitmap4);
                            }
                            ThemeStudioActivity.L(bitmap5);
                        }
                    });
                }
            }
        });
    }

    public final void K(int i6) {
        Bitmap bitmap = this.f20433a0;
        if (bitmap != null && !bitmap.isRecycled()) {
            int i7 = this.f20415J0 + 1;
            this.f20415J0 = i7;
            try {
                Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                if (copy != null) {
                    this.f20408G.execute(new g(this, i7, copy, i6, 1));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void M(int i6) {
        float f6;
        float f7;
        int i7;
        int i8 = this.f20411H0;
        if (i6 == i8) {
            return;
        }
        this.f20411H0 = i6;
        if (i8 < 0) {
            for (int i9 = 0; i9 < 4; i9++) {
                LinearLayout H5 = H(i9);
                H5.animate().cancel();
                if (i9 == i6) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.0f;
                }
                H5.setAlpha(f7);
                H5.setTranslationX(0.0f);
                H5.setScaleX(1.0f);
                H5.setScaleY(1.0f);
                if (i9 == i6) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                H5.setVisibility(i7);
            }
            this.f20442k0.scrollTo(0, 0);
            this.f20442k0.post(new k(this, 2));
            return;
        }
        if (i6 > i8) {
            f6 = 1.0f;
        } else {
            f6 = -1.0f;
        }
        float f8 = getResources().getDisplayMetrics().density * 22.0f;
        LinearLayout H6 = H(i8);
        LinearLayout H7 = H(i6);
        for (int i10 = 0; i10 < 4; i10++) {
            if (i10 != i6 && i10 != i8) {
                LinearLayout H8 = H(i10);
                H8.animate().cancel();
                H8.setVisibility(8);
            }
        }
        H6.animate().cancel();
        H6.animate().alpha(0.0f).translationX((-f6) * f8 * 0.55f).setDuration(150L).setInterpolator(new DecelerateInterpolator(2.0f)).withEndAction(new B(this, i8, H6, 3)).start();
        H7.animate().cancel();
        H7.setVisibility(0);
        H7.setAlpha(0.0f);
        H7.setTranslationX(f6 * f8);
        H7.animate().alpha(1.0f).translationX(0.0f).setDuration(240L).setInterpolator(new DecelerateInterpolator(2.2f)).setUpdateListener(new D3.k(5, this)).withEndAction(new t(17, this, H7)).start();
        if (this.f20442k0.getScrollY() != 0) {
            this.f20442k0.smoothScrollTo(0, 0);
        }
        this.f20442k0.post(new k(this, 2));
    }

    public final void N(Bitmap bitmap, boolean z5) {
        int i6;
        int i7;
        int i8;
        int i9;
        Bitmap bitmap2 = this.f20435c0;
        Bitmap bitmap3 = this.f20434b0;
        if (z5 && bitmap3 != null && !bitmap3.isRecycled()) {
            this.f20435c0 = bitmap3;
            this.f20434b0 = bitmap;
            if (this.f20428V) {
                this.f20437e0.setImageBitmap(bitmap);
                this.f0.animate().cancel();
                this.f0.animate().alpha(0.0f).setDuration(260L).withEndAction(new k(this, 4)).start();
                this.f20428V = false;
            } else {
                this.f0.setImageBitmap(bitmap);
                this.f0.setAlpha(0.0f);
                this.f0.animate().cancel();
                this.f0.animate().alpha(1.0f).setDuration(260L).withEndAction(new k(this, 5)).start();
                this.f20428V = true;
            }
            if (bitmap2 != null && bitmap2 != bitmap3 && bitmap2 != bitmap) {
                L(bitmap2);
            }
        } else {
            this.f20434b0 = bitmap;
            this.f20435c0 = null;
            this.f0.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setImageDrawable(null);
            this.f20428V = false;
            this.f20437e0.setImageBitmap(bitmap);
            if (bitmap2 != null && bitmap2 != bitmap) {
                L(bitmap2);
            }
            if (bitmap3 != null && bitmap3 != bitmap && bitmap3 != bitmap2) {
                L(bitmap3);
            }
        }
        if (this.f20412I != null) {
            int realWidthPx = this.f20444m0.getRealWidthPx();
            int realHeightPx = this.f20444m0.getRealHeightPx();
            ImageView imageView = this.f20437e0;
            if (imageView != null && imageView.getWidth() > 0 && this.f20437e0.getHeight() > 0) {
                int[] iArr = new int[2];
                this.f20437e0.getLocationOnScreen(iArr);
                int i10 = iArr[0];
                int i11 = iArr[1];
                i9 = i11;
                i6 = this.f20437e0.getWidth();
                i7 = this.f20437e0.getHeight();
                i8 = i10;
            } else {
                i6 = realWidthPx;
                i7 = realHeightPx;
                i8 = 0;
                i9 = 0;
            }
            this.f20412I.f(bitmap, i8, i9, i6, i7);
        }
    }

    public final void O() {
        this.f20451t0.b(this.f20416K);
        this.f20452u0.b(this.f20416K);
        this.f20453v0.c(this.f20416K);
        this.f20454w0.b(this.f20416K);
    }

    public final void P() {
        P3.n nVar;
        if (this.f20402A0 != null) {
            if (this.f20403B0 && !this.f20420N && (nVar = this.f20416K) != null && nVar.f2582u == 0 && nVar.f2587z) {
                C c6 = this.f20402A0;
                if (!c6.f24554f) {
                    c6.f24555h = C.c(nVar.f2586y);
                    c6.g = true;
                    this.f20402A0.e();
                    return;
                }
                return;
            }
            this.f20402A0.f();
        }
    }

    public final void R() {
        Q3.k kVar;
        Q3.e eVar;
        Q3.g gVar;
        Q3.n nVar;
        int selectedTab = this.f20441j0.getSelectedTab();
        if (selectedTab == 0 && (nVar = this.f20451t0) != null) {
            com.bumptech.glide.e.W(nVar.e);
            return;
        }
        if (selectedTab == 1 && (gVar = this.f20452u0) != null) {
            com.bumptech.glide.e.W(gVar.f2764d);
            return;
        }
        if (selectedTab == 2 && (eVar = this.f20453v0) != null) {
            eVar.f();
        } else if (selectedTab == 3 && (kVar = this.f20454w0) != null) {
            com.bumptech.glide.e.W(kVar.f2789c);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        q0 q0Var;
        int i6;
        int i7;
        boolean L5;
        int i8;
        int i9 = 5;
        final int i10 = 2;
        final int i11 = 3;
        final int i12 = 1;
        super.onCreate(bundle);
        final int i13 = 0;
        android.support.v4.media.session.i.G(getWindow(), false);
        Window window = getWindow();
        f5.h hVar = new f5.h(getWindow().getDecorView());
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 35) {
            q0Var = new q0(window, hVar, 1);
        } else if (i14 >= 30) {
            q0Var = new q0(window, hVar, 1);
        } else if (i14 >= 26) {
            q0Var = new q0(window, hVar, 0);
        } else if (i14 >= 23) {
            q0Var = new q0(window, hVar, 0);
        } else {
            q0Var = new q0(window, hVar, 0);
        }
        q0Var.Z(false);
        q0Var.Y(false);
        setContentView(R.layout.activity_theme_studio);
        P3.k.d(this);
        Context applicationContext = getApplicationContext();
        P.h(applicationContext);
        SharedPreferences x2 = e5.b.x(applicationContext);
        M.l(applicationContext);
        com.luutinhit.launcher6.ioslauncher.j.d(applicationContext);
        P3.n nVar = new P3.n();
        String str = "";
        String string = x2.getString("ts_active_theme_id", "");
        String string2 = x2.getString("ts_wallpaper_preset_id", "sunset_liquid");
        if (string != null) {
            str = string;
        }
        nVar.f2565b = str;
        if (string2 == null) {
            string2 = "sunset_liquid";
        }
        nVar.f2566c = string2;
        nVar.f2567d = x2.getString("ts_custom_wallpaper_uri", null);
        nVar.e = false;
        nVar.f2568f = P3.n.b(M.f24655o, 0, 3);
        nVar.g = M.f24657p;
        nVar.f2569h = M.f24661r;
        nVar.f2570i = M.f24668v;
        nVar.f2571j = M.f24669w;
        nVar.f2572k = P3.n.b(x2.getInt("preference_blur_radius_percent", 70), 0, 100);
        if (x2.contains("preference_icon_corner_radius_percent")) {
            i6 = x2.getInt("preference_icon_corner_radius_percent", 45);
        } else {
            i6 = com.luutinhit.launcher6.ioslauncher.j.f18401d;
        }
        nVar.f2573l = P3.n.b(i6, 0, 100);
        nVar.f2574m = x2.getInt("preference_glass_overlay_color", -1) | (-16777216);
        nVar.f2575n = P3.n.b(x2.getInt("preference_glass_overlay_alpha", 0), 0, 100);
        nVar.f2576o = P3.n.b(x2.getInt("preference_icon_seasonal_overlay", 0), 0, 8);
        int i15 = x2.getInt("icon_padding_edge_progress", -1);
        if (i15 >= 0) {
            int e = j0.e(i15, 0, 20);
            if (e <= 10) {
                i7 = j0.e(Math.round((e / 10.0f) * 20.0f) + 80, 80, 100);
            } else {
                i7 = j0.e(Math.round(((e - 10) / 10.0f) * 30.0f) + 100, 100, 130);
            }
        } else {
            i7 = 100;
        }
        nVar.f2577p = i7;
        nVar.f2578q = x2.getBoolean("preference_show_icon_labels", true);
        nVar.f2579r = P3.n.b(x2.getInt("preference_label_size_percent", 100), 80, 120);
        nVar.f2580s = x2.getBoolean("preference_label_color_auto", true);
        nVar.f2581t = x2.getInt("preference_label_color", -1) | (-16777216);
        if (x2.contains("preference_liquid_glass")) {
            L5 = x2.getBoolean("preference_liquid_glass", false);
        } else {
            L5 = com.bumptech.glide.e.L(applicationContext);
        }
        int i16 = !L5;
        if (x2.contains("preference_glass_style")) {
            i16 = x2.getInt("preference_glass_style", i16);
        }
        int b2 = P3.n.b(i16, 0, 2);
        nVar.f2582u = b2;
        if (!L5 && b2 == 0) {
            nVar.f2582u = 1;
        }
        if (nVar.f2582u != 0 && nVar.f2568f == 3) {
            nVar.f2568f = 1;
        }
        nVar.f2583v = P3.n.b(x2.getInt("preference_liquid_glass_progress", 0), 0, 100);
        nVar.f2584w = P3.n.b(x2.getInt("preference_glass_refraction_height", 50), 0, 100);
        nVar.f2585x = P3.n.b(x2.getInt("preference_glass_refraction", 62), 0, 100);
        nVar.f2586y = P3.n.b(x2.getInt("preference_glass_highlight_angle", 45), 0, 360);
        nVar.f2587z = x2.getBoolean("preference_glass_highlight_auto_sensor", false);
        int i17 = x2.getInt("use_grid_size", 0);
        if (i17 != 6 && i17 != 5) {
            nVar.f2560A = C1576g1.c(applicationContext);
        } else {
            nVar.f2560A = i17;
        }
        boolean z5 = x2.getBoolean("preference_dock_hidden", false);
        boolean z6 = x2.getBoolean("iphone_8_style", false);
        if (z5) {
            i8 = 2;
        } else if (z6) {
            i8 = 1;
        } else {
            i8 = 0;
        }
        nVar.f2561B = i8;
        nVar.f2562C = x2.getBoolean("preference_apps_library_enabled", true);
        nVar.f2563D = x2.getBoolean("preference_widgets_page_enabled", true);
        nVar.d();
        this.f20416K = nVar;
        this.f20418L = nVar.c();
        this.f20419M = P3.g.e(this.f20416K.f2565b);
        this.f20412I = new C1957e(true);
        this.f20437e0 = (ImageView) findViewById(R.id.ts_bg_back);
        this.f0 = (ImageView) findViewById(R.id.ts_bg_front);
        this.f20438g0 = findViewById(R.id.ts_content_root);
        this.f20439h0 = (GlassSurfaceView) findViewById(R.id.ts_btn_back);
        this.f20440i0 = (GlassSurfaceView) findViewById(R.id.ts_btn_settings);
        this.f20441j0 = (LiquidTabPillBar) findViewById(R.id.ts_tab_bar);
        this.f20442k0 = (ScrollView) findViewById(R.id.ts_left_scroll);
        this.f20443l0 = (FrameLayout) findViewById(R.id.ts_tab_container);
        this.f20444m0 = (FlexiblePhoneMockupView) findViewById(R.id.ts_phone_mockup);
        this.f20445n0 = (RealTimePreviewCanvasView) findViewById(R.id.ts_preview_canvas);
        this.f20446o0 = (GlassSurfaceView) findViewById(R.id.ts_popular_card);
        this.f20447p0 = findViewById(R.id.ts_btn_see_all);
        this.f20448q0 = (RecyclerView) findViewById(R.id.ts_popular_recycler);
        this.f20449r0 = (GlassSurfaceView) findViewById(R.id.ts_btn_apply);
        this.f20450s0 = (TextView) findViewById(R.id.ts_btn_apply_text);
        FlexiblePhoneMockupView flexiblePhoneMockupView = this.f20444m0;
        ViewGroup.LayoutParams layoutParams = flexiblePhoneMockupView.getLayoutParams();
        if (layoutParams instanceof androidx.constraintlayout.widget.d) {
            androidx.constraintlayout.widget.d dVar = (androidx.constraintlayout.widget.d) layoutParams;
            String str2 = flexiblePhoneMockupView.f20528D + ":" + flexiblePhoneMockupView.f20529E;
            if (!str2.equals(dVar.f5623G)) {
                dVar.f5623G = str2;
                flexiblePhoneMockupView.setLayoutParams(dVar);
            }
        }
        FlexiblePhoneMockupView flexiblePhoneMockupView2 = this.f20444m0;
        RealTimePreviewCanvasView realTimePreviewCanvasView = this.f20445n0;
        flexiblePhoneMockupView2.f20540P = realTimePreviewCanvasView;
        realTimePreviewCanvasView.setExternalDockGlassEnabled(true);
        if (flexiblePhoneMockupView2.f20538N == null) {
            flexiblePhoneMockupView2.f20538N = new C1957e(true);
        }
        if (flexiblePhoneMockupView2.f20539O == null) {
            LiquidGlassView liquidGlassView = new LiquidGlassView(flexiblePhoneMockupView2.getContext(), null);
            flexiblePhoneMockupView2.f20539O = liquidGlassView;
            liquidGlassView.setIgnoreGlobalToggle(true);
            flexiblePhoneMockupView2.f20539O.setApplyThemeOverlay(false);
            flexiblePhoneMockupView2.f20539O.setBackdropManager(flexiblePhoneMockupView2.f20538N);
            flexiblePhoneMockupView2.f20539O.setDepthEffect(0.95f);
            flexiblePhoneMockupView2.f20539O.setChromaticAberration(0.32f);
            flexiblePhoneMockupView2.f20539O.setStrokeWidthPx(Math.max(1.0f, flexiblePhoneMockupView2.f20526B * 0.9f));
            flexiblePhoneMockupView2.f20539O.setHighlightBlendMode(m3.o.f22912l);
            flexiblePhoneMockupView2.f20539O.setHighlightStyle(m3.p.f22916k);
            flexiblePhoneMockupView2.f20539O.setGlassEnabled(true);
            flexiblePhoneMockupView2.addView(flexiblePhoneMockupView2.f20539O, new FrameLayout.LayoutParams(-2, -2));
        }
        flexiblePhoneMockupView2.e();
        this.f20439h0.setCircleMode(true);
        this.f20439h0.setTactilePressEnabled(true);
        this.f20439h0.setBackdropManager(this.f20412I);
        this.f20440i0.setCircleMode(true);
        this.f20440i0.setTactilePressEnabled(true);
        this.f20440i0.setBackdropManager(this.f20412I);
        this.f20441j0.setBackdropManager(this.f20412I);
        this.f20446o0.setCornerRadiusPx(getResources().getDimension(R.dimen.ts_card_radius));
        this.f20446o0.setBackdropManager(this.f20412I);
        this.f20449r0.setPillMode(true);
        this.f20449r0.setTactilePressEnabled(true);
        this.f20449r0.setStrokeWidthDp(0.8f);
        this.f20449r0.setBackdropManager(this.f20412I);
        int paddingLeft = this.f20438g0.getPaddingLeft();
        int paddingRight = this.f20438g0.getPaddingRight();
        View view = this.f20438g0;
        j jVar = new j(paddingLeft, paddingRight);
        WeakHashMap weakHashMap = S.f2213a;
        I.m(view, jVar);
        G.c(this.f20438g0);
        this.f20451t0 = new Q3.n(this, this.f20416K, this.f20412I, new k(this, 7));
        this.f20452u0 = new Q3.g(this, this.f20416K, this.f20412I);
        this.f20453v0 = new Q3.e(this, this.f20416K, this.f20412I);
        this.f20454w0 = new Q3.k(this, this.f20416K, this.f20412I);
        this.f20443l0.addView(this.f20451t0.f2806d, new FrameLayout.LayoutParams(-1, -2, 16));
        this.f20443l0.addView(this.f20452u0.f2763c, new FrameLayout.LayoutParams(-1, -2, 16));
        this.f20443l0.addView(this.f20453v0.f2737c, new FrameLayout.LayoutParams(-1, -2, 16));
        this.f20443l0.addView(this.f20454w0.f2788b, new FrameLayout.LayoutParams(-1, -2, 16));
        this.f20441j0.setOnTabSelectedListener(new i(this, 7));
        M(0);
        this.f20457z0 = new Q3.j(i10, this);
        this.f20442k0.getViewTreeObserver().addOnScrollChangedListener(this.f20457z0);
        this.f20455x0 = new O3.b(this, this.f20419M, this.f20416K.f2565b, this.f20408G, new i(this, i13));
        this.f20448q0.setLayoutManager(new LinearLayoutManager(0));
        this.f20448q0.setHasFixedSize(true);
        this.f20448q0.setItemAnimator(null);
        this.f20448q0.setAdapter(this.f20455x0);
        this.f20439h0.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.themestudio.h

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ ThemeStudioActivity f20481l;

            {
                this.f20481l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                final boolean z7;
                final boolean z8;
                ViewGroup viewGroup;
                androidx.appcompat.app.h hVar2 = null;
                int i18 = 2;
                switch (i13) {
                    case 0:
                        int i19 = ThemeStudioActivity.f20401L0;
                        this.f20481l.I();
                        return;
                    case 1:
                        ThemeStudioActivity themeStudioActivity = this.f20481l;
                        com.bumptech.glide.d.N(themeStudioActivity.f20456y0);
                        CharSequence[] charSequenceArr = {themeStudioActivity.getString(R.string.theme_studio_backup_theme), themeStudioActivity.getString(R.string.theme_studio_restore_theme), themeStudioActivity.getString(R.string.theme_studio_reset_default), themeStudioActivity.getString(R.string.theme_studio_open_settings)};
                        i iVar = new i(themeStudioActivity, i18);
                        if (!com.bumptech.glide.d.E(themeStudioActivity)) {
                            hVar2 = com.bumptech.glide.d.d(themeStudioActivity, R.string.theme_studio_settings_desc, charSequenceArr, -1, iVar);
                        }
                        themeStudioActivity.f20456y0 = hVar2;
                        return;
                    case 2:
                        ThemeStudioActivity themeStudioActivity2 = this.f20481l;
                        String str3 = themeStudioActivity2.f20416K.f2565b;
                        Intent intent = new Intent(themeStudioActivity2, (Class<?>) PopularThemesActivity.class);
                        if (str3 != null) {
                            intent.putExtra("extra_active_theme_id", str3);
                        }
                        themeStudioActivity2.f20406E0.Y(intent);
                        themeStudioActivity2.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                        return;
                    default:
                        final ThemeStudioActivity themeStudioActivity3 = this.f20481l;
                        if (!themeStudioActivity3.f20421O) {
                            themeStudioActivity3.f20421O = true;
                            themeStudioActivity3.f20422P = false;
                            themeStudioActivity3.f20449r0.setEnabled(false);
                            themeStudioActivity3.f20450s0.setText(R.string.theme_studio_applying);
                            C0431ad c0431ad = themeStudioActivity3.f20425S;
                            String string3 = themeStudioActivity3.getString(R.string.theme_studio_applying);
                            c0431ad.getClass();
                            if (!themeStudioActivity3.isFinishing() && !themeStudioActivity3.isDestroyed()) {
                                if (((FrameLayout) c0431ad.f11332l) == null && (viewGroup = (ViewGroup) themeStudioActivity3.findViewById(android.R.id.content)) != null) {
                                    Context context = viewGroup.getContext();
                                    Resources resources = context.getResources();
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    frameLayout.setBackgroundColor(android.support.v4.media.session.i.l(context, R.color.wallpaper_preview_spinner_scrim));
                                    frameLayout.setClickable(true);
                                    frameLayout.setFocusable(true);
                                    frameLayout.setElevation(resources.getDimension(R.dimen.loading_spinner_overlay_elevation));
                                    frameLayout.setVisibility(8);
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.setGravity(17);
                                    int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.wallpaper_preview_spinner_size);
                                    AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
                                    appCompatImageView.setImageResource(R.drawable.ic_ios_spinner);
                                    appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                    appCompatImageView.setImportantForAccessibility(2);
                                    linearLayout.addView(appCompatImageView, new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
                                    TextView textView = new TextView(context);
                                    textView.setTextColor(android.support.v4.media.session.i.l(context, android.R.color.white));
                                    textView.setTextSize(0, resources.getDimension(R.dimen.loading_spinner_label_text_size));
                                    textView.setGravity(17);
                                    textView.setVisibility(8);
                                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                                    layoutParams2.topMargin = resources.getDimensionPixelSize(R.dimen.loading_spinner_label_margin_top);
                                    linearLayout.addView(textView, layoutParams2);
                                    frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 17));
                                    viewGroup.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                                    c0431ad.f11335o = AnimationUtils.loadAnimation(context, R.anim.ios_spinner_rotate);
                                    c0431ad.f11333m = appCompatImageView;
                                    c0431ad.f11334n = textView;
                                    c0431ad.f11332l = frameLayout;
                                }
                                if (((FrameLayout) c0431ad.f11332l) != null && ((AppCompatImageView) c0431ad.f11333m) != null) {
                                    if (((TextView) c0431ad.f11334n) != null) {
                                        if (!TextUtils.isEmpty(string3)) {
                                            ((TextView) c0431ad.f11334n).setText(string3);
                                            ((TextView) c0431ad.f11334n).setVisibility(0);
                                        } else {
                                            ((TextView) c0431ad.f11334n).setVisibility(8);
                                        }
                                    }
                                    ((FrameLayout) c0431ad.f11332l).animate().cancel();
                                    ((FrameLayout) c0431ad.f11332l).setVisibility(0);
                                    ((FrameLayout) c0431ad.f11332l).setAlpha(1.0f);
                                    if (((Animation) c0431ad.f11335o) != null && ((AppCompatImageView) c0431ad.f11333m).getAnimation() == null) {
                                        ((AppCompatImageView) c0431ad.f11333m).startAnimation((Animation) c0431ad.f11335o);
                                    }
                                }
                            }
                            P3.n nVar2 = themeStudioActivity3.f20416K;
                            P3.n nVar3 = themeStudioActivity3.f20418L;
                            if (nVar2.f2560A == nVar3.f2560A && nVar2.f2577p == nVar3.f2577p) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (!z7 && !themeStudioActivity3.f20423Q && !themeStudioActivity3.f20420N) {
                                try {
                                    android.support.v4.media.session.i.D(themeStudioActivity3, themeStudioActivity3.f20427U, new IntentFilter("com.luutinhit.launcherios.ACTION_THEME_STUDIO_APPLY_DONE"), null, 4);
                                    themeStudioActivity3.f20423Q = true;
                                } catch (Throwable unused) {
                                }
                            }
                            final P3.n c6 = themeStudioActivity3.f20416K.c();
                            if (c6.f2573l != themeStudioActivity3.f20418L.f2573l) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            final Context applicationContext2 = themeStudioActivity3.getApplicationContext();
                            final int max = Math.max(720, themeStudioActivity3.f20444m0.getRealWidthPx());
                            final int max2 = Math.max(1280, themeStudioActivity3.f20444m0.getRealHeightPx());
                            themeStudioActivity3.f20408G.execute(new Runnable() { // from class: com.luutinhit.launcherios.themestudio.p
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z9;
                                    boolean z10;
                                    boolean z11;
                                    int i20;
                                    int i21;
                                    int round;
                                    boolean z12;
                                    int i22;
                                    boolean z13;
                                    boolean z14;
                                    Bitmap bitmap;
                                    Bitmap K5;
                                    int wallpaperId;
                                    ThemeStudioActivity themeStudioActivity4 = ThemeStudioActivity.this;
                                    P3.n nVar4 = c6;
                                    Context context2 = applicationContext2;
                                    boolean z15 = z7;
                                    boolean z16 = z8;
                                    int i23 = max;
                                    int i24 = max2;
                                    int i25 = ThemeStudioActivity.f20401L0;
                                    if (!nVar4.f2587z) {
                                        C1893f.f22309A = SystemClock.uptimeMillis();
                                    }
                                    Context applicationContext3 = context2.getApplicationContext();
                                    SharedPreferences x5 = e5.b.x(applicationContext3);
                                    SharedPreferences.Editor edit = x5.edit();
                                    edit.putString("ts_active_theme_id", nVar4.f2565b);
                                    edit.putString("ts_wallpaper_preset_id", nVar4.f2566c);
                                    String str4 = nVar4.f2567d;
                                    if (str4 != null) {
                                        edit.putString("ts_custom_wallpaper_uri", str4);
                                    } else {
                                        edit.remove("ts_custom_wallpaper_uri");
                                    }
                                    int i26 = nVar4.f2582u;
                                    boolean z17 = false;
                                    if (i26 == 0) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    if (i26 != 2) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    edit.putInt("preference_blur_radius_percent", P3.n.b(nVar4.f2572k, 0, 100));
                                    edit.putBoolean("preference_liquid_glass", z9);
                                    edit.putBoolean("preference_weather_widget_liquid_glass", z9);
                                    edit.putInt("preference_liquid_glass_progress", P3.n.b(nVar4.f2583v, 0, 100));
                                    edit.putInt("preference_glass_style", i26);
                                    edit.putInt("preference_glass_refraction_height", nVar4.f2584w);
                                    edit.putInt("preference_glass_refraction", nVar4.f2585x);
                                    edit.putInt("preference_glass_highlight_angle", nVar4.f2586y);
                                    edit.putBoolean("preference_glass_highlight_auto_sensor", nVar4.f2587z);
                                    if ((nVar4.f2582u == 0 || nVar4.f2568f == 3) && nVar4.f2575n > 0) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11) {
                                        i20 = nVar4.f2574m | (-16777216);
                                    } else {
                                        i20 = -1;
                                    }
                                    edit.putInt("preference_glass_overlay_color", i20);
                                    if (z11) {
                                        i21 = nVar4.f2575n;
                                    } else {
                                        i21 = 0;
                                    }
                                    edit.putInt("preference_glass_overlay_alpha", i21);
                                    edit.putInt("preference_icon_seasonal_overlay", nVar4.f2576o);
                                    edit.putInt("preference_icon_corner_radius_percent", nVar4.f2573l);
                                    float max3 = Math.max(0.0f, Math.min(1.0f, com.luutinhit.launcher6.ioslauncher.j.f(nVar4.f2573l)));
                                    if (Math.abs(max3 - 0.45f) < 0.01f) {
                                        round = 13;
                                    } else {
                                        round = Math.round(max3 * 28.0f);
                                    }
                                    edit.putInt("preference_icon_corner_radius_dp", round);
                                    edit.putBoolean("preference_blur_dock", z10);
                                    edit.putBoolean("preference_blur_folder", z10);
                                    edit.putBoolean("preference_blur_widget", z10);
                                    edit.putBoolean("preference_blur_search", z10);
                                    M.R(applicationContext3, nVar4.g);
                                    M.O(applicationContext3, nVar4.f2568f, nVar4.f2569h, nVar4.f2570i, nVar4.f2571j);
                                    if (nVar4.f2568f == 0 && M.T()) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    edit.putBoolean("dark_mode", z12);
                                    edit.putBoolean("preference_show_icon_labels", nVar4.f2578q);
                                    edit.putInt("preference_label_size_percent", nVar4.f2579r);
                                    edit.putBoolean("preference_label_color_auto", nVar4.f2580s);
                                    edit.putInt("preference_label_color", nVar4.f2581t | (-16777216));
                                    int i27 = x5.getInt("use_grid_size", 0);
                                    int c7 = C1576g1.c(applicationContext3);
                                    if (i27 == 0 && nVar4.f2560A == c7) {
                                        i22 = 0;
                                    } else {
                                        i22 = nVar4.f2560A;
                                    }
                                    edit.putInt("use_grid_size", i22);
                                    if (nVar4.f2561B == 1) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    edit.putBoolean("iphone_8_style", z13);
                                    if (nVar4.f2561B == 2) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    edit.putBoolean("preference_dock_hidden", z14);
                                    edit.putBoolean("preference_apps_library_enabled", nVar4.f2562C);
                                    edit.putBoolean("preference_widgets_page_enabled", nVar4.f2563D);
                                    j0.F(applicationContext3, edit, nVar4.f2577p);
                                    edit.apply();
                                    P.i(applicationContext3);
                                    if (!z15) {
                                        try {
                                            e5.b.x(context2).edit().commit();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    if (z16) {
                                        com.luutinhit.launcher6.ioslauncher.j.h(nVar4.f2573l);
                                        M.N();
                                    }
                                    if (nVar4.e) {
                                        Bitmap bitmap2 = null;
                                        try {
                                            String str5 = nVar4.f2567d;
                                            if (str5 != null) {
                                                K5 = c2.a.J(context2, Uri.parse(str5), Math.max(i23, i24));
                                            } else {
                                                K5 = c2.a.K(context2, nVar4.f2566c);
                                            }
                                            Bitmap bitmap3 = K5;
                                            if (bitmap3 != null) {
                                                try {
                                                    if (!bitmap3.isRecycled() && (bitmap2 = C1893f.r(bitmap3, i23, i24)) != null && !bitmap2.isRecycled()) {
                                                        C1893f.w(context2, "wallpaper", bitmap2, 100);
                                                        WallpaperManager wallpaperManager = WallpaperManager.getInstance(context2);
                                                        if (wallpaperManager != null) {
                                                            C1893f.q(context2, wallpaperManager, bitmap2.getWidth(), bitmap2.getHeight());
                                                            if (Build.VERSION.SDK_INT >= 24) {
                                                                wallpaperManager.setBitmap(bitmap2, new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), true, 1);
                                                            } else {
                                                                wallpaperManager.setBitmap(bitmap2);
                                                            }
                                                            if (f3.f18254f) {
                                                                wallpaperId = wallpaperManager.getWallpaperId(1);
                                                                e5.b.x(context2).edit().putInt("wallpaper_id", wallpaperId).apply();
                                                                Intent intent2 = new Intent("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
                                                                intent2.setPackage(context2.getPackageName());
                                                                intent2.putExtra("extra_sync_prefs_only", true);
                                                                intent2.putExtra("extra_wallpaper_id", wallpaperId);
                                                                context2.sendBroadcast(intent2);
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    bitmap = bitmap2;
                                                    bitmap2 = bitmap3;
                                                    try {
                                                        th.getMessage();
                                                        if (nVar4.f2568f == 0) {
                                                            z17 = true;
                                                        }
                                                        Intent intent3 = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                                                        intent3.setPackage(context2.getPackageName());
                                                        intent3.putExtra("dark_mode", z17);
                                                        context2.sendBroadcast(intent3);
                                                        themeStudioActivity4.f20424R = nVar4.c();
                                                        j0.d(context2, !nVar4.f2587z, z15);
                                                        themeStudioActivity4.f20410H.post(new com.luutinhit.launcher6.ioslauncher.h(themeStudioActivity4, z15, 1));
                                                    } finally {
                                                        ThemeStudioActivity.L(bitmap);
                                                        if (bitmap2 != bitmap) {
                                                            ThemeStudioActivity.L(bitmap2);
                                                        }
                                                    }
                                                }
                                            }
                                            ThemeStudioActivity.L(bitmap2);
                                            if (bitmap3 != bitmap2) {
                                                ThemeStudioActivity.L(bitmap3);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bitmap = null;
                                        }
                                    }
                                    if (nVar4.f2568f == 0 && M.T()) {
                                        z17 = true;
                                    }
                                    Intent intent32 = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                                    intent32.setPackage(context2.getPackageName());
                                    intent32.putExtra("dark_mode", z17);
                                    context2.sendBroadcast(intent32);
                                    themeStudioActivity4.f20424R = nVar4.c();
                                    j0.d(context2, !nVar4.f2587z, z15);
                                    themeStudioActivity4.f20410H.post(new com.luutinhit.launcher6.ioslauncher.h(themeStudioActivity4, z15, 1));
                                }
                            });
                            return;
                        }
                        return;
                }
            }
        });
        this.f20440i0.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.themestudio.h

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ ThemeStudioActivity f20481l;

            {
                this.f20481l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                final boolean z7;
                final boolean z8;
                ViewGroup viewGroup;
                androidx.appcompat.app.h hVar2 = null;
                int i18 = 2;
                switch (i12) {
                    case 0:
                        int i19 = ThemeStudioActivity.f20401L0;
                        this.f20481l.I();
                        return;
                    case 1:
                        ThemeStudioActivity themeStudioActivity = this.f20481l;
                        com.bumptech.glide.d.N(themeStudioActivity.f20456y0);
                        CharSequence[] charSequenceArr = {themeStudioActivity.getString(R.string.theme_studio_backup_theme), themeStudioActivity.getString(R.string.theme_studio_restore_theme), themeStudioActivity.getString(R.string.theme_studio_reset_default), themeStudioActivity.getString(R.string.theme_studio_open_settings)};
                        i iVar = new i(themeStudioActivity, i18);
                        if (!com.bumptech.glide.d.E(themeStudioActivity)) {
                            hVar2 = com.bumptech.glide.d.d(themeStudioActivity, R.string.theme_studio_settings_desc, charSequenceArr, -1, iVar);
                        }
                        themeStudioActivity.f20456y0 = hVar2;
                        return;
                    case 2:
                        ThemeStudioActivity themeStudioActivity2 = this.f20481l;
                        String str3 = themeStudioActivity2.f20416K.f2565b;
                        Intent intent = new Intent(themeStudioActivity2, (Class<?>) PopularThemesActivity.class);
                        if (str3 != null) {
                            intent.putExtra("extra_active_theme_id", str3);
                        }
                        themeStudioActivity2.f20406E0.Y(intent);
                        themeStudioActivity2.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                        return;
                    default:
                        final ThemeStudioActivity themeStudioActivity3 = this.f20481l;
                        if (!themeStudioActivity3.f20421O) {
                            themeStudioActivity3.f20421O = true;
                            themeStudioActivity3.f20422P = false;
                            themeStudioActivity3.f20449r0.setEnabled(false);
                            themeStudioActivity3.f20450s0.setText(R.string.theme_studio_applying);
                            C0431ad c0431ad = themeStudioActivity3.f20425S;
                            String string3 = themeStudioActivity3.getString(R.string.theme_studio_applying);
                            c0431ad.getClass();
                            if (!themeStudioActivity3.isFinishing() && !themeStudioActivity3.isDestroyed()) {
                                if (((FrameLayout) c0431ad.f11332l) == null && (viewGroup = (ViewGroup) themeStudioActivity3.findViewById(android.R.id.content)) != null) {
                                    Context context = viewGroup.getContext();
                                    Resources resources = context.getResources();
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    frameLayout.setBackgroundColor(android.support.v4.media.session.i.l(context, R.color.wallpaper_preview_spinner_scrim));
                                    frameLayout.setClickable(true);
                                    frameLayout.setFocusable(true);
                                    frameLayout.setElevation(resources.getDimension(R.dimen.loading_spinner_overlay_elevation));
                                    frameLayout.setVisibility(8);
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.setGravity(17);
                                    int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.wallpaper_preview_spinner_size);
                                    AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
                                    appCompatImageView.setImageResource(R.drawable.ic_ios_spinner);
                                    appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                    appCompatImageView.setImportantForAccessibility(2);
                                    linearLayout.addView(appCompatImageView, new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
                                    TextView textView = new TextView(context);
                                    textView.setTextColor(android.support.v4.media.session.i.l(context, android.R.color.white));
                                    textView.setTextSize(0, resources.getDimension(R.dimen.loading_spinner_label_text_size));
                                    textView.setGravity(17);
                                    textView.setVisibility(8);
                                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                                    layoutParams2.topMargin = resources.getDimensionPixelSize(R.dimen.loading_spinner_label_margin_top);
                                    linearLayout.addView(textView, layoutParams2);
                                    frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 17));
                                    viewGroup.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                                    c0431ad.f11335o = AnimationUtils.loadAnimation(context, R.anim.ios_spinner_rotate);
                                    c0431ad.f11333m = appCompatImageView;
                                    c0431ad.f11334n = textView;
                                    c0431ad.f11332l = frameLayout;
                                }
                                if (((FrameLayout) c0431ad.f11332l) != null && ((AppCompatImageView) c0431ad.f11333m) != null) {
                                    if (((TextView) c0431ad.f11334n) != null) {
                                        if (!TextUtils.isEmpty(string3)) {
                                            ((TextView) c0431ad.f11334n).setText(string3);
                                            ((TextView) c0431ad.f11334n).setVisibility(0);
                                        } else {
                                            ((TextView) c0431ad.f11334n).setVisibility(8);
                                        }
                                    }
                                    ((FrameLayout) c0431ad.f11332l).animate().cancel();
                                    ((FrameLayout) c0431ad.f11332l).setVisibility(0);
                                    ((FrameLayout) c0431ad.f11332l).setAlpha(1.0f);
                                    if (((Animation) c0431ad.f11335o) != null && ((AppCompatImageView) c0431ad.f11333m).getAnimation() == null) {
                                        ((AppCompatImageView) c0431ad.f11333m).startAnimation((Animation) c0431ad.f11335o);
                                    }
                                }
                            }
                            P3.n nVar2 = themeStudioActivity3.f20416K;
                            P3.n nVar3 = themeStudioActivity3.f20418L;
                            if (nVar2.f2560A == nVar3.f2560A && nVar2.f2577p == nVar3.f2577p) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (!z7 && !themeStudioActivity3.f20423Q && !themeStudioActivity3.f20420N) {
                                try {
                                    android.support.v4.media.session.i.D(themeStudioActivity3, themeStudioActivity3.f20427U, new IntentFilter("com.luutinhit.launcherios.ACTION_THEME_STUDIO_APPLY_DONE"), null, 4);
                                    themeStudioActivity3.f20423Q = true;
                                } catch (Throwable unused) {
                                }
                            }
                            final P3.n c6 = themeStudioActivity3.f20416K.c();
                            if (c6.f2573l != themeStudioActivity3.f20418L.f2573l) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            final Context applicationContext2 = themeStudioActivity3.getApplicationContext();
                            final int max = Math.max(720, themeStudioActivity3.f20444m0.getRealWidthPx());
                            final int max2 = Math.max(1280, themeStudioActivity3.f20444m0.getRealHeightPx());
                            themeStudioActivity3.f20408G.execute(new Runnable() { // from class: com.luutinhit.launcherios.themestudio.p
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z9;
                                    boolean z10;
                                    boolean z11;
                                    int i20;
                                    int i21;
                                    int round;
                                    boolean z12;
                                    int i22;
                                    boolean z13;
                                    boolean z14;
                                    Bitmap bitmap;
                                    Bitmap K5;
                                    int wallpaperId;
                                    ThemeStudioActivity themeStudioActivity4 = ThemeStudioActivity.this;
                                    P3.n nVar4 = c6;
                                    Context context2 = applicationContext2;
                                    boolean z15 = z7;
                                    boolean z16 = z8;
                                    int i23 = max;
                                    int i24 = max2;
                                    int i25 = ThemeStudioActivity.f20401L0;
                                    if (!nVar4.f2587z) {
                                        C1893f.f22309A = SystemClock.uptimeMillis();
                                    }
                                    Context applicationContext3 = context2.getApplicationContext();
                                    SharedPreferences x5 = e5.b.x(applicationContext3);
                                    SharedPreferences.Editor edit = x5.edit();
                                    edit.putString("ts_active_theme_id", nVar4.f2565b);
                                    edit.putString("ts_wallpaper_preset_id", nVar4.f2566c);
                                    String str4 = nVar4.f2567d;
                                    if (str4 != null) {
                                        edit.putString("ts_custom_wallpaper_uri", str4);
                                    } else {
                                        edit.remove("ts_custom_wallpaper_uri");
                                    }
                                    int i26 = nVar4.f2582u;
                                    boolean z17 = false;
                                    if (i26 == 0) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    if (i26 != 2) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    edit.putInt("preference_blur_radius_percent", P3.n.b(nVar4.f2572k, 0, 100));
                                    edit.putBoolean("preference_liquid_glass", z9);
                                    edit.putBoolean("preference_weather_widget_liquid_glass", z9);
                                    edit.putInt("preference_liquid_glass_progress", P3.n.b(nVar4.f2583v, 0, 100));
                                    edit.putInt("preference_glass_style", i26);
                                    edit.putInt("preference_glass_refraction_height", nVar4.f2584w);
                                    edit.putInt("preference_glass_refraction", nVar4.f2585x);
                                    edit.putInt("preference_glass_highlight_angle", nVar4.f2586y);
                                    edit.putBoolean("preference_glass_highlight_auto_sensor", nVar4.f2587z);
                                    if ((nVar4.f2582u == 0 || nVar4.f2568f == 3) && nVar4.f2575n > 0) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11) {
                                        i20 = nVar4.f2574m | (-16777216);
                                    } else {
                                        i20 = -1;
                                    }
                                    edit.putInt("preference_glass_overlay_color", i20);
                                    if (z11) {
                                        i21 = nVar4.f2575n;
                                    } else {
                                        i21 = 0;
                                    }
                                    edit.putInt("preference_glass_overlay_alpha", i21);
                                    edit.putInt("preference_icon_seasonal_overlay", nVar4.f2576o);
                                    edit.putInt("preference_icon_corner_radius_percent", nVar4.f2573l);
                                    float max3 = Math.max(0.0f, Math.min(1.0f, com.luutinhit.launcher6.ioslauncher.j.f(nVar4.f2573l)));
                                    if (Math.abs(max3 - 0.45f) < 0.01f) {
                                        round = 13;
                                    } else {
                                        round = Math.round(max3 * 28.0f);
                                    }
                                    edit.putInt("preference_icon_corner_radius_dp", round);
                                    edit.putBoolean("preference_blur_dock", z10);
                                    edit.putBoolean("preference_blur_folder", z10);
                                    edit.putBoolean("preference_blur_widget", z10);
                                    edit.putBoolean("preference_blur_search", z10);
                                    M.R(applicationContext3, nVar4.g);
                                    M.O(applicationContext3, nVar4.f2568f, nVar4.f2569h, nVar4.f2570i, nVar4.f2571j);
                                    if (nVar4.f2568f == 0 && M.T()) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    edit.putBoolean("dark_mode", z12);
                                    edit.putBoolean("preference_show_icon_labels", nVar4.f2578q);
                                    edit.putInt("preference_label_size_percent", nVar4.f2579r);
                                    edit.putBoolean("preference_label_color_auto", nVar4.f2580s);
                                    edit.putInt("preference_label_color", nVar4.f2581t | (-16777216));
                                    int i27 = x5.getInt("use_grid_size", 0);
                                    int c7 = C1576g1.c(applicationContext3);
                                    if (i27 == 0 && nVar4.f2560A == c7) {
                                        i22 = 0;
                                    } else {
                                        i22 = nVar4.f2560A;
                                    }
                                    edit.putInt("use_grid_size", i22);
                                    if (nVar4.f2561B == 1) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    edit.putBoolean("iphone_8_style", z13);
                                    if (nVar4.f2561B == 2) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    edit.putBoolean("preference_dock_hidden", z14);
                                    edit.putBoolean("preference_apps_library_enabled", nVar4.f2562C);
                                    edit.putBoolean("preference_widgets_page_enabled", nVar4.f2563D);
                                    j0.F(applicationContext3, edit, nVar4.f2577p);
                                    edit.apply();
                                    P.i(applicationContext3);
                                    if (!z15) {
                                        try {
                                            e5.b.x(context2).edit().commit();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    if (z16) {
                                        com.luutinhit.launcher6.ioslauncher.j.h(nVar4.f2573l);
                                        M.N();
                                    }
                                    if (nVar4.e) {
                                        Bitmap bitmap2 = null;
                                        try {
                                            String str5 = nVar4.f2567d;
                                            if (str5 != null) {
                                                K5 = c2.a.J(context2, Uri.parse(str5), Math.max(i23, i24));
                                            } else {
                                                K5 = c2.a.K(context2, nVar4.f2566c);
                                            }
                                            Bitmap bitmap3 = K5;
                                            if (bitmap3 != null) {
                                                try {
                                                    if (!bitmap3.isRecycled() && (bitmap2 = C1893f.r(bitmap3, i23, i24)) != null && !bitmap2.isRecycled()) {
                                                        C1893f.w(context2, "wallpaper", bitmap2, 100);
                                                        WallpaperManager wallpaperManager = WallpaperManager.getInstance(context2);
                                                        if (wallpaperManager != null) {
                                                            C1893f.q(context2, wallpaperManager, bitmap2.getWidth(), bitmap2.getHeight());
                                                            if (Build.VERSION.SDK_INT >= 24) {
                                                                wallpaperManager.setBitmap(bitmap2, new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), true, 1);
                                                            } else {
                                                                wallpaperManager.setBitmap(bitmap2);
                                                            }
                                                            if (f3.f18254f) {
                                                                wallpaperId = wallpaperManager.getWallpaperId(1);
                                                                e5.b.x(context2).edit().putInt("wallpaper_id", wallpaperId).apply();
                                                                Intent intent2 = new Intent("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
                                                                intent2.setPackage(context2.getPackageName());
                                                                intent2.putExtra("extra_sync_prefs_only", true);
                                                                intent2.putExtra("extra_wallpaper_id", wallpaperId);
                                                                context2.sendBroadcast(intent2);
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    bitmap = bitmap2;
                                                    bitmap2 = bitmap3;
                                                    try {
                                                        th.getMessage();
                                                        if (nVar4.f2568f == 0) {
                                                            z17 = true;
                                                        }
                                                        Intent intent32 = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                                                        intent32.setPackage(context2.getPackageName());
                                                        intent32.putExtra("dark_mode", z17);
                                                        context2.sendBroadcast(intent32);
                                                        themeStudioActivity4.f20424R = nVar4.c();
                                                        j0.d(context2, !nVar4.f2587z, z15);
                                                        themeStudioActivity4.f20410H.post(new com.luutinhit.launcher6.ioslauncher.h(themeStudioActivity4, z15, 1));
                                                    } finally {
                                                        ThemeStudioActivity.L(bitmap);
                                                        if (bitmap2 != bitmap) {
                                                            ThemeStudioActivity.L(bitmap2);
                                                        }
                                                    }
                                                }
                                            }
                                            ThemeStudioActivity.L(bitmap2);
                                            if (bitmap3 != bitmap2) {
                                                ThemeStudioActivity.L(bitmap3);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bitmap = null;
                                        }
                                    }
                                    if (nVar4.f2568f == 0 && M.T()) {
                                        z17 = true;
                                    }
                                    Intent intent322 = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                                    intent322.setPackage(context2.getPackageName());
                                    intent322.putExtra("dark_mode", z17);
                                    context2.sendBroadcast(intent322);
                                    themeStudioActivity4.f20424R = nVar4.c();
                                    j0.d(context2, !nVar4.f2587z, z15);
                                    themeStudioActivity4.f20410H.post(new com.luutinhit.launcher6.ioslauncher.h(themeStudioActivity4, z15, 1));
                                }
                            });
                            return;
                        }
                        return;
                }
            }
        });
        this.f20447p0.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.themestudio.h

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ ThemeStudioActivity f20481l;

            {
                this.f20481l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                final boolean z7;
                final boolean z8;
                ViewGroup viewGroup;
                androidx.appcompat.app.h hVar2 = null;
                int i18 = 2;
                switch (i10) {
                    case 0:
                        int i19 = ThemeStudioActivity.f20401L0;
                        this.f20481l.I();
                        return;
                    case 1:
                        ThemeStudioActivity themeStudioActivity = this.f20481l;
                        com.bumptech.glide.d.N(themeStudioActivity.f20456y0);
                        CharSequence[] charSequenceArr = {themeStudioActivity.getString(R.string.theme_studio_backup_theme), themeStudioActivity.getString(R.string.theme_studio_restore_theme), themeStudioActivity.getString(R.string.theme_studio_reset_default), themeStudioActivity.getString(R.string.theme_studio_open_settings)};
                        i iVar = new i(themeStudioActivity, i18);
                        if (!com.bumptech.glide.d.E(themeStudioActivity)) {
                            hVar2 = com.bumptech.glide.d.d(themeStudioActivity, R.string.theme_studio_settings_desc, charSequenceArr, -1, iVar);
                        }
                        themeStudioActivity.f20456y0 = hVar2;
                        return;
                    case 2:
                        ThemeStudioActivity themeStudioActivity2 = this.f20481l;
                        String str3 = themeStudioActivity2.f20416K.f2565b;
                        Intent intent = new Intent(themeStudioActivity2, (Class<?>) PopularThemesActivity.class);
                        if (str3 != null) {
                            intent.putExtra("extra_active_theme_id", str3);
                        }
                        themeStudioActivity2.f20406E0.Y(intent);
                        themeStudioActivity2.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                        return;
                    default:
                        final ThemeStudioActivity themeStudioActivity3 = this.f20481l;
                        if (!themeStudioActivity3.f20421O) {
                            themeStudioActivity3.f20421O = true;
                            themeStudioActivity3.f20422P = false;
                            themeStudioActivity3.f20449r0.setEnabled(false);
                            themeStudioActivity3.f20450s0.setText(R.string.theme_studio_applying);
                            C0431ad c0431ad = themeStudioActivity3.f20425S;
                            String string3 = themeStudioActivity3.getString(R.string.theme_studio_applying);
                            c0431ad.getClass();
                            if (!themeStudioActivity3.isFinishing() && !themeStudioActivity3.isDestroyed()) {
                                if (((FrameLayout) c0431ad.f11332l) == null && (viewGroup = (ViewGroup) themeStudioActivity3.findViewById(android.R.id.content)) != null) {
                                    Context context = viewGroup.getContext();
                                    Resources resources = context.getResources();
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    frameLayout.setBackgroundColor(android.support.v4.media.session.i.l(context, R.color.wallpaper_preview_spinner_scrim));
                                    frameLayout.setClickable(true);
                                    frameLayout.setFocusable(true);
                                    frameLayout.setElevation(resources.getDimension(R.dimen.loading_spinner_overlay_elevation));
                                    frameLayout.setVisibility(8);
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.setGravity(17);
                                    int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.wallpaper_preview_spinner_size);
                                    AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
                                    appCompatImageView.setImageResource(R.drawable.ic_ios_spinner);
                                    appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                    appCompatImageView.setImportantForAccessibility(2);
                                    linearLayout.addView(appCompatImageView, new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
                                    TextView textView = new TextView(context);
                                    textView.setTextColor(android.support.v4.media.session.i.l(context, android.R.color.white));
                                    textView.setTextSize(0, resources.getDimension(R.dimen.loading_spinner_label_text_size));
                                    textView.setGravity(17);
                                    textView.setVisibility(8);
                                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                                    layoutParams2.topMargin = resources.getDimensionPixelSize(R.dimen.loading_spinner_label_margin_top);
                                    linearLayout.addView(textView, layoutParams2);
                                    frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 17));
                                    viewGroup.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                                    c0431ad.f11335o = AnimationUtils.loadAnimation(context, R.anim.ios_spinner_rotate);
                                    c0431ad.f11333m = appCompatImageView;
                                    c0431ad.f11334n = textView;
                                    c0431ad.f11332l = frameLayout;
                                }
                                if (((FrameLayout) c0431ad.f11332l) != null && ((AppCompatImageView) c0431ad.f11333m) != null) {
                                    if (((TextView) c0431ad.f11334n) != null) {
                                        if (!TextUtils.isEmpty(string3)) {
                                            ((TextView) c0431ad.f11334n).setText(string3);
                                            ((TextView) c0431ad.f11334n).setVisibility(0);
                                        } else {
                                            ((TextView) c0431ad.f11334n).setVisibility(8);
                                        }
                                    }
                                    ((FrameLayout) c0431ad.f11332l).animate().cancel();
                                    ((FrameLayout) c0431ad.f11332l).setVisibility(0);
                                    ((FrameLayout) c0431ad.f11332l).setAlpha(1.0f);
                                    if (((Animation) c0431ad.f11335o) != null && ((AppCompatImageView) c0431ad.f11333m).getAnimation() == null) {
                                        ((AppCompatImageView) c0431ad.f11333m).startAnimation((Animation) c0431ad.f11335o);
                                    }
                                }
                            }
                            P3.n nVar2 = themeStudioActivity3.f20416K;
                            P3.n nVar3 = themeStudioActivity3.f20418L;
                            if (nVar2.f2560A == nVar3.f2560A && nVar2.f2577p == nVar3.f2577p) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (!z7 && !themeStudioActivity3.f20423Q && !themeStudioActivity3.f20420N) {
                                try {
                                    android.support.v4.media.session.i.D(themeStudioActivity3, themeStudioActivity3.f20427U, new IntentFilter("com.luutinhit.launcherios.ACTION_THEME_STUDIO_APPLY_DONE"), null, 4);
                                    themeStudioActivity3.f20423Q = true;
                                } catch (Throwable unused) {
                                }
                            }
                            final P3.n c6 = themeStudioActivity3.f20416K.c();
                            if (c6.f2573l != themeStudioActivity3.f20418L.f2573l) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            final Context applicationContext2 = themeStudioActivity3.getApplicationContext();
                            final int max = Math.max(720, themeStudioActivity3.f20444m0.getRealWidthPx());
                            final int max2 = Math.max(1280, themeStudioActivity3.f20444m0.getRealHeightPx());
                            themeStudioActivity3.f20408G.execute(new Runnable() { // from class: com.luutinhit.launcherios.themestudio.p
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z9;
                                    boolean z10;
                                    boolean z11;
                                    int i20;
                                    int i21;
                                    int round;
                                    boolean z12;
                                    int i22;
                                    boolean z13;
                                    boolean z14;
                                    Bitmap bitmap;
                                    Bitmap K5;
                                    int wallpaperId;
                                    ThemeStudioActivity themeStudioActivity4 = ThemeStudioActivity.this;
                                    P3.n nVar4 = c6;
                                    Context context2 = applicationContext2;
                                    boolean z15 = z7;
                                    boolean z16 = z8;
                                    int i23 = max;
                                    int i24 = max2;
                                    int i25 = ThemeStudioActivity.f20401L0;
                                    if (!nVar4.f2587z) {
                                        C1893f.f22309A = SystemClock.uptimeMillis();
                                    }
                                    Context applicationContext3 = context2.getApplicationContext();
                                    SharedPreferences x5 = e5.b.x(applicationContext3);
                                    SharedPreferences.Editor edit = x5.edit();
                                    edit.putString("ts_active_theme_id", nVar4.f2565b);
                                    edit.putString("ts_wallpaper_preset_id", nVar4.f2566c);
                                    String str4 = nVar4.f2567d;
                                    if (str4 != null) {
                                        edit.putString("ts_custom_wallpaper_uri", str4);
                                    } else {
                                        edit.remove("ts_custom_wallpaper_uri");
                                    }
                                    int i26 = nVar4.f2582u;
                                    boolean z17 = false;
                                    if (i26 == 0) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    if (i26 != 2) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    edit.putInt("preference_blur_radius_percent", P3.n.b(nVar4.f2572k, 0, 100));
                                    edit.putBoolean("preference_liquid_glass", z9);
                                    edit.putBoolean("preference_weather_widget_liquid_glass", z9);
                                    edit.putInt("preference_liquid_glass_progress", P3.n.b(nVar4.f2583v, 0, 100));
                                    edit.putInt("preference_glass_style", i26);
                                    edit.putInt("preference_glass_refraction_height", nVar4.f2584w);
                                    edit.putInt("preference_glass_refraction", nVar4.f2585x);
                                    edit.putInt("preference_glass_highlight_angle", nVar4.f2586y);
                                    edit.putBoolean("preference_glass_highlight_auto_sensor", nVar4.f2587z);
                                    if ((nVar4.f2582u == 0 || nVar4.f2568f == 3) && nVar4.f2575n > 0) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11) {
                                        i20 = nVar4.f2574m | (-16777216);
                                    } else {
                                        i20 = -1;
                                    }
                                    edit.putInt("preference_glass_overlay_color", i20);
                                    if (z11) {
                                        i21 = nVar4.f2575n;
                                    } else {
                                        i21 = 0;
                                    }
                                    edit.putInt("preference_glass_overlay_alpha", i21);
                                    edit.putInt("preference_icon_seasonal_overlay", nVar4.f2576o);
                                    edit.putInt("preference_icon_corner_radius_percent", nVar4.f2573l);
                                    float max3 = Math.max(0.0f, Math.min(1.0f, com.luutinhit.launcher6.ioslauncher.j.f(nVar4.f2573l)));
                                    if (Math.abs(max3 - 0.45f) < 0.01f) {
                                        round = 13;
                                    } else {
                                        round = Math.round(max3 * 28.0f);
                                    }
                                    edit.putInt("preference_icon_corner_radius_dp", round);
                                    edit.putBoolean("preference_blur_dock", z10);
                                    edit.putBoolean("preference_blur_folder", z10);
                                    edit.putBoolean("preference_blur_widget", z10);
                                    edit.putBoolean("preference_blur_search", z10);
                                    M.R(applicationContext3, nVar4.g);
                                    M.O(applicationContext3, nVar4.f2568f, nVar4.f2569h, nVar4.f2570i, nVar4.f2571j);
                                    if (nVar4.f2568f == 0 && M.T()) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    edit.putBoolean("dark_mode", z12);
                                    edit.putBoolean("preference_show_icon_labels", nVar4.f2578q);
                                    edit.putInt("preference_label_size_percent", nVar4.f2579r);
                                    edit.putBoolean("preference_label_color_auto", nVar4.f2580s);
                                    edit.putInt("preference_label_color", nVar4.f2581t | (-16777216));
                                    int i27 = x5.getInt("use_grid_size", 0);
                                    int c7 = C1576g1.c(applicationContext3);
                                    if (i27 == 0 && nVar4.f2560A == c7) {
                                        i22 = 0;
                                    } else {
                                        i22 = nVar4.f2560A;
                                    }
                                    edit.putInt("use_grid_size", i22);
                                    if (nVar4.f2561B == 1) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    edit.putBoolean("iphone_8_style", z13);
                                    if (nVar4.f2561B == 2) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    edit.putBoolean("preference_dock_hidden", z14);
                                    edit.putBoolean("preference_apps_library_enabled", nVar4.f2562C);
                                    edit.putBoolean("preference_widgets_page_enabled", nVar4.f2563D);
                                    j0.F(applicationContext3, edit, nVar4.f2577p);
                                    edit.apply();
                                    P.i(applicationContext3);
                                    if (!z15) {
                                        try {
                                            e5.b.x(context2).edit().commit();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    if (z16) {
                                        com.luutinhit.launcher6.ioslauncher.j.h(nVar4.f2573l);
                                        M.N();
                                    }
                                    if (nVar4.e) {
                                        Bitmap bitmap2 = null;
                                        try {
                                            String str5 = nVar4.f2567d;
                                            if (str5 != null) {
                                                K5 = c2.a.J(context2, Uri.parse(str5), Math.max(i23, i24));
                                            } else {
                                                K5 = c2.a.K(context2, nVar4.f2566c);
                                            }
                                            Bitmap bitmap3 = K5;
                                            if (bitmap3 != null) {
                                                try {
                                                    if (!bitmap3.isRecycled() && (bitmap2 = C1893f.r(bitmap3, i23, i24)) != null && !bitmap2.isRecycled()) {
                                                        C1893f.w(context2, "wallpaper", bitmap2, 100);
                                                        WallpaperManager wallpaperManager = WallpaperManager.getInstance(context2);
                                                        if (wallpaperManager != null) {
                                                            C1893f.q(context2, wallpaperManager, bitmap2.getWidth(), bitmap2.getHeight());
                                                            if (Build.VERSION.SDK_INT >= 24) {
                                                                wallpaperManager.setBitmap(bitmap2, new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), true, 1);
                                                            } else {
                                                                wallpaperManager.setBitmap(bitmap2);
                                                            }
                                                            if (f3.f18254f) {
                                                                wallpaperId = wallpaperManager.getWallpaperId(1);
                                                                e5.b.x(context2).edit().putInt("wallpaper_id", wallpaperId).apply();
                                                                Intent intent2 = new Intent("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
                                                                intent2.setPackage(context2.getPackageName());
                                                                intent2.putExtra("extra_sync_prefs_only", true);
                                                                intent2.putExtra("extra_wallpaper_id", wallpaperId);
                                                                context2.sendBroadcast(intent2);
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    bitmap = bitmap2;
                                                    bitmap2 = bitmap3;
                                                    try {
                                                        th.getMessage();
                                                        if (nVar4.f2568f == 0) {
                                                            z17 = true;
                                                        }
                                                        Intent intent322 = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                                                        intent322.setPackage(context2.getPackageName());
                                                        intent322.putExtra("dark_mode", z17);
                                                        context2.sendBroadcast(intent322);
                                                        themeStudioActivity4.f20424R = nVar4.c();
                                                        j0.d(context2, !nVar4.f2587z, z15);
                                                        themeStudioActivity4.f20410H.post(new com.luutinhit.launcher6.ioslauncher.h(themeStudioActivity4, z15, 1));
                                                    } finally {
                                                        ThemeStudioActivity.L(bitmap);
                                                        if (bitmap2 != bitmap) {
                                                            ThemeStudioActivity.L(bitmap2);
                                                        }
                                                    }
                                                }
                                            }
                                            ThemeStudioActivity.L(bitmap2);
                                            if (bitmap3 != bitmap2) {
                                                ThemeStudioActivity.L(bitmap3);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bitmap = null;
                                        }
                                    }
                                    if (nVar4.f2568f == 0 && M.T()) {
                                        z17 = true;
                                    }
                                    Intent intent3222 = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                                    intent3222.setPackage(context2.getPackageName());
                                    intent3222.putExtra("dark_mode", z17);
                                    context2.sendBroadcast(intent3222);
                                    themeStudioActivity4.f20424R = nVar4.c();
                                    j0.d(context2, !nVar4.f2587z, z15);
                                    themeStudioActivity4.f20410H.post(new com.luutinhit.launcher6.ioslauncher.h(themeStudioActivity4, z15, 1));
                                }
                            });
                            return;
                        }
                        return;
                }
            }
        });
        this.f20449r0.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.themestudio.h

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ ThemeStudioActivity f20481l;

            {
                this.f20481l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                final boolean z7;
                final boolean z8;
                ViewGroup viewGroup;
                androidx.appcompat.app.h hVar2 = null;
                int i18 = 2;
                switch (i11) {
                    case 0:
                        int i19 = ThemeStudioActivity.f20401L0;
                        this.f20481l.I();
                        return;
                    case 1:
                        ThemeStudioActivity themeStudioActivity = this.f20481l;
                        com.bumptech.glide.d.N(themeStudioActivity.f20456y0);
                        CharSequence[] charSequenceArr = {themeStudioActivity.getString(R.string.theme_studio_backup_theme), themeStudioActivity.getString(R.string.theme_studio_restore_theme), themeStudioActivity.getString(R.string.theme_studio_reset_default), themeStudioActivity.getString(R.string.theme_studio_open_settings)};
                        i iVar = new i(themeStudioActivity, i18);
                        if (!com.bumptech.glide.d.E(themeStudioActivity)) {
                            hVar2 = com.bumptech.glide.d.d(themeStudioActivity, R.string.theme_studio_settings_desc, charSequenceArr, -1, iVar);
                        }
                        themeStudioActivity.f20456y0 = hVar2;
                        return;
                    case 2:
                        ThemeStudioActivity themeStudioActivity2 = this.f20481l;
                        String str3 = themeStudioActivity2.f20416K.f2565b;
                        Intent intent = new Intent(themeStudioActivity2, (Class<?>) PopularThemesActivity.class);
                        if (str3 != null) {
                            intent.putExtra("extra_active_theme_id", str3);
                        }
                        themeStudioActivity2.f20406E0.Y(intent);
                        themeStudioActivity2.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                        return;
                    default:
                        final ThemeStudioActivity themeStudioActivity3 = this.f20481l;
                        if (!themeStudioActivity3.f20421O) {
                            themeStudioActivity3.f20421O = true;
                            themeStudioActivity3.f20422P = false;
                            themeStudioActivity3.f20449r0.setEnabled(false);
                            themeStudioActivity3.f20450s0.setText(R.string.theme_studio_applying);
                            C0431ad c0431ad = themeStudioActivity3.f20425S;
                            String string3 = themeStudioActivity3.getString(R.string.theme_studio_applying);
                            c0431ad.getClass();
                            if (!themeStudioActivity3.isFinishing() && !themeStudioActivity3.isDestroyed()) {
                                if (((FrameLayout) c0431ad.f11332l) == null && (viewGroup = (ViewGroup) themeStudioActivity3.findViewById(android.R.id.content)) != null) {
                                    Context context = viewGroup.getContext();
                                    Resources resources = context.getResources();
                                    FrameLayout frameLayout = new FrameLayout(context);
                                    frameLayout.setBackgroundColor(android.support.v4.media.session.i.l(context, R.color.wallpaper_preview_spinner_scrim));
                                    frameLayout.setClickable(true);
                                    frameLayout.setFocusable(true);
                                    frameLayout.setElevation(resources.getDimension(R.dimen.loading_spinner_overlay_elevation));
                                    frameLayout.setVisibility(8);
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.setGravity(17);
                                    int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.wallpaper_preview_spinner_size);
                                    AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
                                    appCompatImageView.setImageResource(R.drawable.ic_ios_spinner);
                                    appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                    appCompatImageView.setImportantForAccessibility(2);
                                    linearLayout.addView(appCompatImageView, new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
                                    TextView textView = new TextView(context);
                                    textView.setTextColor(android.support.v4.media.session.i.l(context, android.R.color.white));
                                    textView.setTextSize(0, resources.getDimension(R.dimen.loading_spinner_label_text_size));
                                    textView.setGravity(17);
                                    textView.setVisibility(8);
                                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                                    layoutParams2.topMargin = resources.getDimensionPixelSize(R.dimen.loading_spinner_label_margin_top);
                                    linearLayout.addView(textView, layoutParams2);
                                    frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 17));
                                    viewGroup.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                                    c0431ad.f11335o = AnimationUtils.loadAnimation(context, R.anim.ios_spinner_rotate);
                                    c0431ad.f11333m = appCompatImageView;
                                    c0431ad.f11334n = textView;
                                    c0431ad.f11332l = frameLayout;
                                }
                                if (((FrameLayout) c0431ad.f11332l) != null && ((AppCompatImageView) c0431ad.f11333m) != null) {
                                    if (((TextView) c0431ad.f11334n) != null) {
                                        if (!TextUtils.isEmpty(string3)) {
                                            ((TextView) c0431ad.f11334n).setText(string3);
                                            ((TextView) c0431ad.f11334n).setVisibility(0);
                                        } else {
                                            ((TextView) c0431ad.f11334n).setVisibility(8);
                                        }
                                    }
                                    ((FrameLayout) c0431ad.f11332l).animate().cancel();
                                    ((FrameLayout) c0431ad.f11332l).setVisibility(0);
                                    ((FrameLayout) c0431ad.f11332l).setAlpha(1.0f);
                                    if (((Animation) c0431ad.f11335o) != null && ((AppCompatImageView) c0431ad.f11333m).getAnimation() == null) {
                                        ((AppCompatImageView) c0431ad.f11333m).startAnimation((Animation) c0431ad.f11335o);
                                    }
                                }
                            }
                            P3.n nVar2 = themeStudioActivity3.f20416K;
                            P3.n nVar3 = themeStudioActivity3.f20418L;
                            if (nVar2.f2560A == nVar3.f2560A && nVar2.f2577p == nVar3.f2577p) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (!z7 && !themeStudioActivity3.f20423Q && !themeStudioActivity3.f20420N) {
                                try {
                                    android.support.v4.media.session.i.D(themeStudioActivity3, themeStudioActivity3.f20427U, new IntentFilter("com.luutinhit.launcherios.ACTION_THEME_STUDIO_APPLY_DONE"), null, 4);
                                    themeStudioActivity3.f20423Q = true;
                                } catch (Throwable unused) {
                                }
                            }
                            final P3.n c6 = themeStudioActivity3.f20416K.c();
                            if (c6.f2573l != themeStudioActivity3.f20418L.f2573l) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            final Context applicationContext2 = themeStudioActivity3.getApplicationContext();
                            final int max = Math.max(720, themeStudioActivity3.f20444m0.getRealWidthPx());
                            final int max2 = Math.max(1280, themeStudioActivity3.f20444m0.getRealHeightPx());
                            themeStudioActivity3.f20408G.execute(new Runnable() { // from class: com.luutinhit.launcherios.themestudio.p
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z9;
                                    boolean z10;
                                    boolean z11;
                                    int i20;
                                    int i21;
                                    int round;
                                    boolean z12;
                                    int i22;
                                    boolean z13;
                                    boolean z14;
                                    Bitmap bitmap;
                                    Bitmap K5;
                                    int wallpaperId;
                                    ThemeStudioActivity themeStudioActivity4 = ThemeStudioActivity.this;
                                    P3.n nVar4 = c6;
                                    Context context2 = applicationContext2;
                                    boolean z15 = z7;
                                    boolean z16 = z8;
                                    int i23 = max;
                                    int i24 = max2;
                                    int i25 = ThemeStudioActivity.f20401L0;
                                    if (!nVar4.f2587z) {
                                        C1893f.f22309A = SystemClock.uptimeMillis();
                                    }
                                    Context applicationContext3 = context2.getApplicationContext();
                                    SharedPreferences x5 = e5.b.x(applicationContext3);
                                    SharedPreferences.Editor edit = x5.edit();
                                    edit.putString("ts_active_theme_id", nVar4.f2565b);
                                    edit.putString("ts_wallpaper_preset_id", nVar4.f2566c);
                                    String str4 = nVar4.f2567d;
                                    if (str4 != null) {
                                        edit.putString("ts_custom_wallpaper_uri", str4);
                                    } else {
                                        edit.remove("ts_custom_wallpaper_uri");
                                    }
                                    int i26 = nVar4.f2582u;
                                    boolean z17 = false;
                                    if (i26 == 0) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    if (i26 != 2) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    edit.putInt("preference_blur_radius_percent", P3.n.b(nVar4.f2572k, 0, 100));
                                    edit.putBoolean("preference_liquid_glass", z9);
                                    edit.putBoolean("preference_weather_widget_liquid_glass", z9);
                                    edit.putInt("preference_liquid_glass_progress", P3.n.b(nVar4.f2583v, 0, 100));
                                    edit.putInt("preference_glass_style", i26);
                                    edit.putInt("preference_glass_refraction_height", nVar4.f2584w);
                                    edit.putInt("preference_glass_refraction", nVar4.f2585x);
                                    edit.putInt("preference_glass_highlight_angle", nVar4.f2586y);
                                    edit.putBoolean("preference_glass_highlight_auto_sensor", nVar4.f2587z);
                                    if ((nVar4.f2582u == 0 || nVar4.f2568f == 3) && nVar4.f2575n > 0) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11) {
                                        i20 = nVar4.f2574m | (-16777216);
                                    } else {
                                        i20 = -1;
                                    }
                                    edit.putInt("preference_glass_overlay_color", i20);
                                    if (z11) {
                                        i21 = nVar4.f2575n;
                                    } else {
                                        i21 = 0;
                                    }
                                    edit.putInt("preference_glass_overlay_alpha", i21);
                                    edit.putInt("preference_icon_seasonal_overlay", nVar4.f2576o);
                                    edit.putInt("preference_icon_corner_radius_percent", nVar4.f2573l);
                                    float max3 = Math.max(0.0f, Math.min(1.0f, com.luutinhit.launcher6.ioslauncher.j.f(nVar4.f2573l)));
                                    if (Math.abs(max3 - 0.45f) < 0.01f) {
                                        round = 13;
                                    } else {
                                        round = Math.round(max3 * 28.0f);
                                    }
                                    edit.putInt("preference_icon_corner_radius_dp", round);
                                    edit.putBoolean("preference_blur_dock", z10);
                                    edit.putBoolean("preference_blur_folder", z10);
                                    edit.putBoolean("preference_blur_widget", z10);
                                    edit.putBoolean("preference_blur_search", z10);
                                    M.R(applicationContext3, nVar4.g);
                                    M.O(applicationContext3, nVar4.f2568f, nVar4.f2569h, nVar4.f2570i, nVar4.f2571j);
                                    if (nVar4.f2568f == 0 && M.T()) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    edit.putBoolean("dark_mode", z12);
                                    edit.putBoolean("preference_show_icon_labels", nVar4.f2578q);
                                    edit.putInt("preference_label_size_percent", nVar4.f2579r);
                                    edit.putBoolean("preference_label_color_auto", nVar4.f2580s);
                                    edit.putInt("preference_label_color", nVar4.f2581t | (-16777216));
                                    int i27 = x5.getInt("use_grid_size", 0);
                                    int c7 = C1576g1.c(applicationContext3);
                                    if (i27 == 0 && nVar4.f2560A == c7) {
                                        i22 = 0;
                                    } else {
                                        i22 = nVar4.f2560A;
                                    }
                                    edit.putInt("use_grid_size", i22);
                                    if (nVar4.f2561B == 1) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    edit.putBoolean("iphone_8_style", z13);
                                    if (nVar4.f2561B == 2) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    edit.putBoolean("preference_dock_hidden", z14);
                                    edit.putBoolean("preference_apps_library_enabled", nVar4.f2562C);
                                    edit.putBoolean("preference_widgets_page_enabled", nVar4.f2563D);
                                    j0.F(applicationContext3, edit, nVar4.f2577p);
                                    edit.apply();
                                    P.i(applicationContext3);
                                    if (!z15) {
                                        try {
                                            e5.b.x(context2).edit().commit();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    if (z16) {
                                        com.luutinhit.launcher6.ioslauncher.j.h(nVar4.f2573l);
                                        M.N();
                                    }
                                    if (nVar4.e) {
                                        Bitmap bitmap2 = null;
                                        try {
                                            String str5 = nVar4.f2567d;
                                            if (str5 != null) {
                                                K5 = c2.a.J(context2, Uri.parse(str5), Math.max(i23, i24));
                                            } else {
                                                K5 = c2.a.K(context2, nVar4.f2566c);
                                            }
                                            Bitmap bitmap3 = K5;
                                            if (bitmap3 != null) {
                                                try {
                                                    if (!bitmap3.isRecycled() && (bitmap2 = C1893f.r(bitmap3, i23, i24)) != null && !bitmap2.isRecycled()) {
                                                        C1893f.w(context2, "wallpaper", bitmap2, 100);
                                                        WallpaperManager wallpaperManager = WallpaperManager.getInstance(context2);
                                                        if (wallpaperManager != null) {
                                                            C1893f.q(context2, wallpaperManager, bitmap2.getWidth(), bitmap2.getHeight());
                                                            if (Build.VERSION.SDK_INT >= 24) {
                                                                wallpaperManager.setBitmap(bitmap2, new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), true, 1);
                                                            } else {
                                                                wallpaperManager.setBitmap(bitmap2);
                                                            }
                                                            if (f3.f18254f) {
                                                                wallpaperId = wallpaperManager.getWallpaperId(1);
                                                                e5.b.x(context2).edit().putInt("wallpaper_id", wallpaperId).apply();
                                                                Intent intent2 = new Intent("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
                                                                intent2.setPackage(context2.getPackageName());
                                                                intent2.putExtra("extra_sync_prefs_only", true);
                                                                intent2.putExtra("extra_wallpaper_id", wallpaperId);
                                                                context2.sendBroadcast(intent2);
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    bitmap = bitmap2;
                                                    bitmap2 = bitmap3;
                                                    try {
                                                        th.getMessage();
                                                        if (nVar4.f2568f == 0) {
                                                            z17 = true;
                                                        }
                                                        Intent intent3222 = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                                                        intent3222.setPackage(context2.getPackageName());
                                                        intent3222.putExtra("dark_mode", z17);
                                                        context2.sendBroadcast(intent3222);
                                                        themeStudioActivity4.f20424R = nVar4.c();
                                                        j0.d(context2, !nVar4.f2587z, z15);
                                                        themeStudioActivity4.f20410H.post(new com.luutinhit.launcher6.ioslauncher.h(themeStudioActivity4, z15, 1));
                                                    } finally {
                                                        ThemeStudioActivity.L(bitmap);
                                                        if (bitmap2 != bitmap) {
                                                            ThemeStudioActivity.L(bitmap2);
                                                        }
                                                    }
                                                }
                                            }
                                            ThemeStudioActivity.L(bitmap2);
                                            if (bitmap3 != bitmap2) {
                                                ThemeStudioActivity.L(bitmap3);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bitmap = null;
                                        }
                                    }
                                    if (nVar4.f2568f == 0 && M.T()) {
                                        z17 = true;
                                    }
                                    Intent intent32222 = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                                    intent32222.setPackage(context2.getPackageName());
                                    intent32222.putExtra("dark_mode", z17);
                                    context2.sendBroadcast(intent32222);
                                    themeStudioActivity4.f20424R = nVar4.c();
                                    j0.d(context2, !nVar4.f2587z, z15);
                                    themeStudioActivity4.f20410H.post(new com.luutinhit.launcher6.ioslauncher.h(themeStudioActivity4, z15, 1));
                                }
                            });
                            return;
                        }
                        return;
                }
            }
        });
        this.f4782q.a(this, new u(this, 3));
        this.f20408G.execute(new t(16, this, getApplicationContext()));
        ArrayList arrayList = this.f20416K.f2564a;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.f20445n0.a(this.f20416K, 15);
        this.f20444m0.a(this.f20416K);
        if (C.b(this)) {
            C c6 = new C(this, new i(this, i12));
            this.f20402A0 = c6;
            c6.f24555h = C.c(this.f20416K.f2586y);
            c6.g = true;
        }
        this.f20408G.execute(new D3.n(this, new String[]{"sunset_liquid", "ocean_deep", "pastel_aurora"}, getApplicationContext(), i9));
        J(true, false);
        P3.k.k(getApplicationContext(), new k(this, i11));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f20420N = true;
        this.f20403B0 = false;
        C c6 = this.f20402A0;
        if (c6 != null) {
            c6.f();
            this.f20402A0 = null;
        }
        this.f20410H.removeCallbacksAndMessages(null);
        if (this.f20423Q) {
            try {
                unregisterReceiver(this.f20427U);
            } catch (Throwable unused) {
            }
            this.f20423Q = false;
        }
        this.f20426T = null;
        this.f20424R = null;
        C0431ad c0431ad = this.f20425S;
        AppCompatImageView appCompatImageView = (AppCompatImageView) c0431ad.f11333m;
        if (appCompatImageView != null) {
            appCompatImageView.clearAnimation();
        }
        FrameLayout frameLayout = (FrameLayout) c0431ad.f11332l;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
            ((FrameLayout) c0431ad.f11332l).setVisibility(8);
        }
        c0431ad.f11333m = null;
        c0431ad.f11334n = null;
        c0431ad.f11335o = null;
        c0431ad.f11332l = null;
        com.bumptech.glide.d.N(this.f20456y0);
        this.f20456y0 = null;
        ScrollView scrollView = this.f20442k0;
        if (scrollView != null && this.f20457z0 != null) {
            if (scrollView.getViewTreeObserver().isAlive()) {
                this.f20442k0.getViewTreeObserver().removeOnScrollChangedListener(this.f20457z0);
            }
            this.f20457z0 = null;
        }
        P3.n nVar = this.f20416K;
        if (nVar != null) {
            nVar.f2564a.remove(this);
            this.f20416K.f2564a.clear();
        }
        ImageView imageView = this.f0;
        if (imageView != null) {
            imageView.animate().cancel();
            this.f0.setImageDrawable(null);
        }
        ImageView imageView2 = this.f20437e0;
        if (imageView2 != null) {
            imageView2.setImageDrawable(null);
        }
        RealTimePreviewCanvasView realTimePreviewCanvasView = this.f20445n0;
        if (realTimePreviewCanvasView != null) {
            ValueAnimator valueAnimator = realTimePreviewCanvasView.f20635m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                realTimePreviewCanvasView.f20635m0 = null;
            }
            realTimePreviewCanvasView.f20628i0 = null;
            realTimePreviewCanvasView.f20629j0 = null;
            realTimePreviewCanvasView.f20631k0 = null;
            realTimePreviewCanvasView.f20595A0 = null;
            realTimePreviewCanvasView.f20661z0 = null;
            realTimePreviewCanvasView.f20657x0 = null;
            realTimePreviewCanvasView.f20659y0 = null;
            realTimePreviewCanvasView.f20627h0 = null;
            IdentityHashMap identityHashMap = realTimePreviewCanvasView.f20601D0;
            for (Map.Entry entry : identityHashMap.entrySet()) {
                Bitmap bitmap = (Bitmap) entry.getKey();
                Bitmap bitmap2 = (Bitmap) entry.getValue();
                if (bitmap2 != null && bitmap2 != bitmap && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
            }
            identityHashMap.clear();
        }
        FlexiblePhoneMockupView flexiblePhoneMockupView = this.f20444m0;
        if (flexiblePhoneMockupView != null) {
            LiquidGlassView liquidGlassView = flexiblePhoneMockupView.f20539O;
            if (liquidGlassView != null) {
                liquidGlassView.setBackdropManager(null);
                flexiblePhoneMockupView.f20539O.M();
            }
            C1957e c1957e = flexiblePhoneMockupView.f20538N;
            if (c1957e != null) {
                c1957e.e(true);
                flexiblePhoneMockupView.f20538N = null;
            }
            flexiblePhoneMockupView.f20550c0 = null;
        }
        L(this.f20417K0);
        this.f20417K0 = null;
        LiquidTabPillBar liquidTabPillBar = this.f20441j0;
        if (liquidTabPillBar != null) {
            liquidTabPillBar.M();
        }
        GlassSurfaceView glassSurfaceView = this.f20439h0;
        if (glassSurfaceView != null) {
            glassSurfaceView.M();
        }
        GlassSurfaceView glassSurfaceView2 = this.f20440i0;
        if (glassSurfaceView2 != null) {
            glassSurfaceView2.M();
        }
        GlassSurfaceView glassSurfaceView3 = this.f20446o0;
        if (glassSurfaceView3 != null) {
            glassSurfaceView3.M();
        }
        GlassSurfaceView glassSurfaceView4 = this.f20449r0;
        if (glassSurfaceView4 != null) {
            glassSurfaceView4.M();
        }
        Q3.n nVar2 = this.f20451t0;
        if (nVar2 != null) {
            ColorSeekBar colorSeekBar = nVar2.f2817q;
            if (colorSeekBar != null) {
                colorSeekBar.setOnColorChangeListener(null);
            }
            int i6 = 0;
            while (true) {
                ArrayList arrayList = nVar2.e;
                if (i6 >= arrayList.size()) {
                    break;
                }
                ((GlassSurfaceView) arrayList.get(i6)).M();
                i6++;
            }
            for (int i7 = 0; i7 < 3; i7++) {
                ImageView imageView3 = nVar2.g[i7];
                if (imageView3 != null) {
                    imageView3.setImageDrawable(null);
                }
            }
        }
        Q3.g gVar = this.f20452u0;
        if (gVar != null) {
            int i8 = 0;
            while (true) {
                ArrayList arrayList2 = gVar.f2764d;
                if (i8 >= arrayList2.size()) {
                    break;
                }
                ((GlassSurfaceView) arrayList2.get(i8)).M();
                i8++;
            }
        }
        Q3.e eVar = this.f20453v0;
        if (eVar != null) {
            ValueAnimator valueAnimator2 = eVar.f2756x;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                eVar.f2756x = null;
            }
            ValueAnimator valueAnimator3 = eVar.f2758z;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                eVar.f2758z = null;
            }
            int i9 = 0;
            while (true) {
                ImageView[] imageViewArr = eVar.f2741i;
                if (i9 >= imageViewArr.length) {
                    break;
                }
                ImageView imageView4 = imageViewArr[i9];
                if (imageView4 != null) {
                    imageView4.setImageDrawable(null);
                }
                Bitmap[] bitmapArr = eVar.f2742j;
                Bitmap bitmap3 = bitmapArr[i9];
                bitmapArr[i9] = null;
                if (bitmap3 != null && !bitmap3.isRecycled()) {
                    bitmap3.recycle();
                }
                i9++;
            }
            int i10 = 0;
            while (true) {
                ArrayList arrayList3 = eVar.f2738d;
                if (i10 >= arrayList3.size()) {
                    break;
                }
                ((GlassSurfaceView) arrayList3.get(i10)).M();
                i10++;
            }
        }
        Q3.k kVar = this.f20454w0;
        if (kVar != null) {
            HorizontalScrollView horizontalScrollView = kVar.f2794j;
            if (horizontalScrollView != null && kVar.f2795k != null) {
                if (horizontalScrollView.getViewTreeObserver().isAlive()) {
                    kVar.f2794j.getViewTreeObserver().removeOnScrollChangedListener(kVar.f2795k);
                }
                kVar.f2795k = null;
                kVar.f2794j = null;
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = kVar.f2789c;
                if (i11 >= arrayList4.size()) {
                    break;
                }
                ((GlassSurfaceView) arrayList4.get(i11)).M();
                i11++;
            }
        }
        RecyclerView recyclerView = this.f20448q0;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
        O3.b bVar = this.f20455x0;
        if (bVar != null) {
            bVar.f2328w = true;
            bVar.f2326u++;
            bVar.f2325t.clear();
            bVar.f2322q.removeCallbacksAndMessages(null);
            bVar.f2324s.evictAll();
        }
        C1957e c1957e2 = this.f20412I;
        if (c1957e2 != null) {
            c1957e2.e(true);
            this.f20412I = null;
        }
        P3.d dVar = this.f20414J;
        if (dVar != null) {
            dVar.e();
            this.f20414J = null;
        }
        this.f20408G.shutdownNow();
        L(this.f20435c0);
        Bitmap bitmap4 = this.f20434b0;
        if (bitmap4 != this.f20435c0) {
            L(bitmap4);
        }
        Bitmap bitmap5 = this.f20433a0;
        if (bitmap5 != this.f20432Z && bitmap5 != this.f20434b0 && bitmap5 != this.f20435c0) {
            L(bitmap5);
        }
        L(this.f20432Z);
        Bitmap[] bitmapArr2 = this.f20436d0;
        if (bitmapArr2 != null) {
            for (Bitmap bitmap6 : bitmapArr2) {
                L(bitmap6);
            }
            this.f20436d0 = null;
        }
        this.f20432Z = null;
        this.f20433a0 = null;
        this.f20434b0 = null;
        this.f20435c0 = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        this.f20403B0 = false;
        C c6 = this.f20402A0;
        if (c6 != null) {
            c6.f();
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f20403B0 = true;
        P();
    }
}
