package com.luutinhit.launcherios.activity;

import android.app.WallpaperManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.RunnableC1670y;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import com.luutinhit.launcher6.util.overscroll.OverScrollLayout;
import com.luutinhit.launcherios.wallpaper.CircularIconButton;
import com.luutinhit.launcherios.wallpaper.LiquidGlassCircleButton;
import com.luutinhit.launcherios.wallpaper.SmoothFrameLayout;
import com.luutinhit.launcherios.wallpaper.WallpaperCropView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import k0.AbstractC1854a;
import l3.C1893f;
import w3.k0;
import x3.InterfaceC2233a;

/* loaded from: classes.dex */
public class WallpaperActivity extends BaseActivity implements InterfaceC2233a {

    /* renamed from: E0 */
    public static final /* synthetic */ int f19971E0 = 0;

    /* renamed from: B0 */
    public androidx.work.impl.constraints.trackers.e f19973B0;

    /* renamed from: C0 */
    public BroadcastReceiver f19974C0;

    /* renamed from: K */
    public Context f19976K;

    /* renamed from: L */
    public k0 f19977L;

    /* renamed from: M */
    public WallpaperManager f19978M;

    /* renamed from: N */
    public S3.j f19979N;

    /* renamed from: O */
    public int f19980O;

    /* renamed from: P */
    public int f19981P;

    /* renamed from: Q */
    public boolean f19982Q;

    /* renamed from: R */
    public RecyclerView f19983R;

    /* renamed from: S */
    public E3.t f19984S;

    /* renamed from: T */
    public RealTimeBlurView f19985T;

    /* renamed from: U */
    public CircularIconButton f19986U;

    /* renamed from: V */
    public CircularIconButton f19987V;

    /* renamed from: W */
    public View f19988W;

    /* renamed from: X */
    public SmoothFrameLayout f19989X;

    /* renamed from: Y */
    public EditText f19990Y;

    /* renamed from: Z */
    public HorizontalScrollView f19991Z;

    /* renamed from: a0 */
    public LinearLayout f19992a0;

    /* renamed from: b0 */
    public TextView f19993b0;

    /* renamed from: g0 */
    public ConstraintLayout f19997g0;

    /* renamed from: h0 */
    public WallpaperCropView f19998h0;

    /* renamed from: i0 */
    public LiquidGlassCircleButton f19999i0;

    /* renamed from: j0 */
    public LiquidGlassCircleButton f20000j0;

    /* renamed from: k0 */
    public FrameLayout f20001k0;

    /* renamed from: l0 */
    public AppCompatImageView f20002l0;

    /* renamed from: m0 */
    public Animation f20003m0;

    /* renamed from: u0 */
    public S f20011u0;

    /* renamed from: v0 */
    public S f20012v0;

    /* renamed from: z0 */
    public O f20016z0;

    /* renamed from: c0 */
    public final ArrayList f19994c0 = new ArrayList();

    /* renamed from: d0 */
    public final ArrayList f19995d0 = new ArrayList();

    /* renamed from: e0 */
    public final ArrayList f19996e0 = new ArrayList();
    public boolean f0 = false;

    /* renamed from: n0 */
    public final Handler f20004n0 = new Handler(Looper.getMainLooper());

    /* renamed from: o0 */
    public final AtomicBoolean f20005o0 = new AtomicBoolean(false);

    /* renamed from: p0 */
    public final AtomicBoolean f20006p0 = new AtomicBoolean(false);

    /* renamed from: q0 */
    public final AtomicInteger f20007q0 = new AtomicInteger(0);

    /* renamed from: r0 */
    public final AtomicInteger f20008r0 = new AtomicInteger(0);

    /* renamed from: s0 */
    public final RectF f20009s0 = new RectF();

    /* renamed from: t0 */
    public final int[] f20010t0 = new int[2];

    /* renamed from: w0 */
    public boolean f20013w0 = false;

    /* renamed from: x0 */
    public volatile boolean f20014x0 = false;

    /* renamed from: y0 */
    public final J f20015y0 = new J(this, 0);

    /* renamed from: A0 */
    public boolean f19972A0 = false;

    /* renamed from: D0 */
    public final androidx.activity.result.c f19975D0 = A(new androidx.fragment.app.x(2), new I(this));

    /* renamed from: com.luutinhit.launcherios.activity.WallpaperActivity$8 */
    /* loaded from: classes.dex */
    class AnonymousClass8 extends BroadcastReceiver {

        /* renamed from: b */
        public static final /* synthetic */ int f20017b = 0;

        public AnonymousClass8() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (!WallpaperActivity.this.f20014x0) {
                WallpaperActivity wallpaperActivity = WallpaperActivity.this;
                if (!wallpaperActivity.f20013w0) {
                    wallpaperActivity.f20004n0.postDelayed(new T(0, this), 800L);
                }
            }
        }
    }

    public static /* synthetic */ void L(WallpaperActivity wallpaperActivity, boolean z5) {
        wallpaperActivity.f20006p0.set(false);
        if (wallpaperActivity.f20012v0 != null) {
            wallpaperActivity.P();
            com.bumptech.glide.c.g(wallpaperActivity.f19976K).o(wallpaperActivity.f20012v0);
            wallpaperActivity.f20012v0 = null;
        }
        if (!wallpaperActivity.f20014x0 && !wallpaperActivity.isFinishing()) {
            wallpaperActivity.W();
            if (z5) {
                wallpaperActivity.setResult(-1);
                Toast.makeText(wallpaperActivity, R.string.wallpaper_applied_toast, 0).show();
                wallpaperActivity.X();
                return;
            }
            Toast.makeText(wallpaperActivity, R.string.wallpaper_apply_failed_toast, 0).show();
        }
    }

    public final void M(final boolean z5) {
        int i6;
        int i7;
        if (!this.f20014x0 && this.f20006p0.compareAndSet(false, true)) {
            final Bitmap imageBitmap = this.f19998h0.getImageBitmap();
            if (imageBitmap != null && !imageBitmap.isRecycled()) {
                WallpaperCropView wallpaperCropView = this.f19998h0;
                RectF rectF = this.f20009s0;
                int width = wallpaperCropView.getWidth();
                int height = wallpaperCropView.getHeight();
                Bitmap bitmap = wallpaperCropView.f20736r;
                if (bitmap != null && !bitmap.isRecycled() && width > 0 && height > 0 && wallpaperCropView.f20737s > 0 && wallpaperCropView.f20738t > 0) {
                    if (!wallpaperCropView.f20740v) {
                        wallpaperCropView.e(width, height);
                    }
                    Matrix matrix = wallpaperCropView.f20729k;
                    float[] fArr = wallpaperCropView.f20730l;
                    matrix.getValues(fArr);
                    float max = Math.max(1.0E-4f, fArr[0]);
                    float f6 = fArr[2];
                    float f7 = fArr[5];
                    float max2 = Math.max(0.0f, Math.min(wallpaperCropView.f20737s - 1.0f, (-f6) / max));
                    float max3 = Math.max(0.0f, Math.min(wallpaperCropView.f20738t - 1.0f, (-f7) / max));
                    rectF.set(max2, max3, Math.max(max2 + 1.0f, Math.min(wallpaperCropView.f20737s, (width - f6) / max)), Math.max(1.0f + max3, Math.min(wallpaperCropView.f20738t, (height - f7) / max)));
                    float f8 = rectF.left;
                    float f9 = wallpaperCropView.f20737s;
                    float f10 = rectF.top;
                    float f11 = wallpaperCropView.f20738t;
                    rectF.set(f8 / f9, f10 / f11, rectF.right / f9, rectF.bottom / f11);
                    final RectF rectF2 = new RectF(this.f20009s0);
                    int[] f12 = C1893f.f(this.f19980O, this.f19981P);
                    boolean i8 = S3.j.i(this);
                    if (i8) {
                        i6 = Math.max(f12[0], f12[1]);
                    } else {
                        i6 = f12[0];
                    }
                    if (i8) {
                        i7 = Math.min(f12[0], f12[1]);
                    } else {
                        i7 = f12[1];
                    }
                    final int i9 = i7;
                    a0();
                    final int i10 = i6;
                    f3.f18262o.execute(new Runnable() { // from class: com.luutinhit.launcherios.activity.M
                        @Override // java.lang.Runnable
                        public final void run() {
                            Bitmap bitmap2;
                            int wallpaperId;
                            int i11;
                            Bitmap bitmap3 = imageBitmap;
                            RectF rectF3 = rectF2;
                            int i12 = i10;
                            int i13 = i9;
                            WallpaperActivity wallpaperActivity = WallpaperActivity.this;
                            Handler handler = wallpaperActivity.f20004n0;
                            try {
                                bitmap2 = WallpaperCropView.f(bitmap3, rectF3, i12, i13);
                                if (bitmap2 != null) {
                                    try {
                                        if (!bitmap2.isRecycled()) {
                                            C1893f.w(wallpaperActivity.f19976K, "wallpaper", bitmap2, 100);
                                            C1893f.q(wallpaperActivity.f19976K, wallpaperActivity.f19978M, bitmap2.getWidth(), bitmap2.getHeight());
                                            boolean z6 = f3.f18254f;
                                            if (z6) {
                                                if (z5) {
                                                    i11 = 3;
                                                } else {
                                                    i11 = 1;
                                                }
                                                wallpaperActivity.f19978M.setBitmap(bitmap2, new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), true, i11);
                                            } else {
                                                wallpaperActivity.f19978M.setBitmap(bitmap2);
                                            }
                                            if (z6) {
                                                wallpaperId = wallpaperActivity.f19978M.getWallpaperId(1);
                                                wallpaperActivity.f19977L.h(wallpaperId, "wallpaper_id");
                                                Intent intent = new Intent("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
                                                intent.setPackage(wallpaperActivity.f19976K.getPackageName());
                                                intent.putExtra("extra_sync_prefs_only", true);
                                                intent.putExtra("extra_wallpaper_id", wallpaperId);
                                                wallpaperActivity.f19976K.sendBroadcast(intent);
                                            }
                                            if (!bitmap2.isRecycled()) {
                                                bitmap2.recycle();
                                            }
                                            handler.post(new J(wallpaperActivity, 1));
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        try {
                                            th.getMessage();
                                            return;
                                        } finally {
                                            if (bitmap2 != null && !bitmap2.isRecycled()) {
                                                bitmap2.recycle();
                                            }
                                            handler.post(new J(wallpaperActivity, 2));
                                        }
                                    }
                                }
                                throw new IllegalStateException("Cropped wallpaper bitmap is null");
                            } catch (Throwable th2) {
                                th = th2;
                                bitmap2 = null;
                            }
                        }
                    });
                    return;
                }
                this.f20006p0.set(false);
                Toast.makeText(this, R.string.wallpaper_apply_failed_toast, 0).show();
                return;
            }
            this.f20006p0.set(false);
            Toast.makeText(this, R.string.wallpaper_apply_failed_toast, 0).show();
        }
    }

    public final void N() {
        boolean z5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        this.f19982Q = com.bumptech.glide.d.F(this);
        H(findViewById(R.id.root_layout), !this.f19982Q);
        I(this.f19982Q);
        CircularIconButton circularIconButton = this.f19986U;
        if (circularIconButton != null) {
            circularIconButton.setDarkMode(this.f19982Q);
        }
        CircularIconButton circularIconButton2 = this.f19987V;
        if (circularIconButton2 != null) {
            circularIconButton2.setDarkMode(this.f19982Q);
        }
        View findViewById = findViewById(R.id.blur_source);
        if (findViewById != null) {
            if (this.f19982Q) {
                i10 = R.color.activity_background_dark;
            } else {
                i10 = R.color.activity_background;
            }
            findViewById.setBackgroundColor(android.support.v4.media.session.i.l(this, i10));
        }
        SmoothFrameLayout smoothFrameLayout = this.f19989X;
        if (smoothFrameLayout != null) {
            if (this.f19982Q) {
                i8 = R.color.wallpaper_search_bg_dark;
            } else {
                i8 = R.color.wallpaper_search_bg_light;
            }
            smoothFrameLayout.setFillColor(android.support.v4.media.session.i.l(this, i8));
            SmoothFrameLayout smoothFrameLayout2 = this.f19989X;
            if (this.f19982Q) {
                i9 = R.color.wallpaper_tag_inactive_stroke_dark;
            } else {
                i9 = R.color.wallpaper_tag_inactive_stroke_light;
            }
            smoothFrameLayout2.setStrokeColor(android.support.v4.media.session.i.l(this, i9));
        }
        EditText editText = this.f19990Y;
        int i11 = R.color.wallpaper_search_hint_light;
        if (editText != null) {
            if (this.f19982Q) {
                i6 = R.color.wallpaper_tag_inactive_text_dark;
            } else {
                i6 = R.color.wallpaper_tag_inactive_text_light;
            }
            editText.setTextColor(android.support.v4.media.session.i.l(this, i6));
            EditText editText2 = this.f19990Y;
            if (this.f19982Q) {
                i7 = R.color.wallpaper_search_hint_dark;
            } else {
                i7 = R.color.wallpaper_search_hint_light;
            }
            editText2.setHintTextColor(android.support.v4.media.session.i.l(this, i7));
        }
        TextView textView = this.f19993b0;
        if (textView != null) {
            if (this.f19982Q) {
                i11 = R.color.wallpaper_search_hint_dark;
            }
            textView.setTextColor(android.support.v4.media.session.i.l(this, i11));
        }
        f0();
        E3.t tVar = this.f19984S;
        if (tVar != null && tVar.f1187t != (z5 = this.f19982Q)) {
            tVar.f1187t = z5;
            tVar.f23586k.d(0, tVar.c(), null);
        }
    }

    public final void O() {
        if (this.f20011u0 != null) {
            if (this.f20006p0.get()) {
                this.f20012v0 = this.f20011u0;
            } else {
                com.bumptech.glide.c.g(this.f19976K).o(this.f20011u0);
            }
            this.f20011u0 = null;
        }
    }

    public final void P() {
        LiquidGlassCircleButton liquidGlassCircleButton = this.f19999i0;
        if (liquidGlassCircleButton != null) {
            liquidGlassCircleButton.R(null, 0, 0, false, 0, 0);
        }
        LiquidGlassCircleButton liquidGlassCircleButton2 = this.f20000j0;
        if (liquidGlassCircleButton2 != null) {
            liquidGlassCircleButton2.R(null, 0, 0, false, 0, 0);
        }
    }

    public final void R(boolean z5) {
        this.f0 = false;
        this.f20004n0.removeCallbacks(this.f20015y0);
        V();
        this.f19990Y.setText("");
        this.f19989X.setVisibility(8);
        this.f19988W.setVisibility(0);
        this.f19987V.setIconResource(R.drawable.ic_wallpaper_search);
        c0();
        if (z5 && !this.f19979N.n().isEmpty()) {
            int incrementAndGet = this.f20008r0.incrementAndGet();
            this.f20005o0.set(false);
            S3.j jVar = this.f19979N;
            ArrayList A5 = jVar.A(this, jVar.o());
            f0();
            this.f19984S.t(A5);
            this.f19983R.p0(0);
            e0(false);
            F();
            U(incrementAndGet, false);
        }
    }

    public final void S(String str) {
        String str2;
        boolean z5;
        ArrayList arrayList;
        List list;
        if (str != null) {
            str2 = str.trim();
        } else {
            str2 = "";
        }
        if (str2.isEmpty()) {
            if (!this.f19979N.n().isEmpty()) {
                int incrementAndGet = this.f20008r0.incrementAndGet();
                this.f20005o0.set(false);
                S3.j jVar = this.f19979N;
                ArrayList A5 = jVar.A(this, jVar.o());
                f0();
                this.f19984S.t(A5);
                e0(false);
                F();
                U(incrementAndGet, false);
                return;
            }
            return;
        }
        int incrementAndGet2 = this.f20008r0.incrementAndGet();
        this.f20005o0.set(false);
        S3.j jVar2 = this.f19979N;
        synchronized (jVar2) {
            try {
                boolean i6 = S3.j.i(this);
                if (i6 != jVar2.f3120k) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                jVar2.f3120k = i6;
                if (z5) {
                    jVar2.f3119j.clear();
                }
                String replaceAll = str2.trim().replaceAll("\\s+", " ");
                if (replaceAll.isEmpty()) {
                    arrayList = jVar2.A(this, jVar2.f3121l);
                } else {
                    jVar2.f3122m = replaceAll;
                    jVar2.e.clear();
                    jVar2.y();
                    ArrayList arrayList2 = new ArrayList();
                    jVar2.f("all", replaceAll, arrayList2);
                    String u4 = S3.j.u(replaceAll);
                    if (u4 != null && (list = (List) jVar2.f3119j.get(u4)) != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            jVar2.b(arrayList2, (S3.c) it.next());
                        }
                    }
                    arrayList = arrayList2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        f0();
        this.f19984S.t(arrayList);
        this.f19983R.p0(0);
        e0(false);
        F();
        U(incrementAndGet2, false);
    }

    public final void T(boolean z5) {
        int i6;
        AtomicInteger atomicInteger = this.f20008r0;
        if (z5) {
            i6 = atomicInteger.incrementAndGet();
        } else {
            i6 = atomicInteger.get();
        }
        U(i6, z5);
    }

    public final void U(int i6, boolean z5) {
        if (!this.f20014x0 && i6 == this.f20008r0.get() && this.f20005o0.compareAndSet(false, true)) {
            this.f20004n0.post(new G(this, i6, 1));
            f3.f18262o.execute(new RunnableC1670y(this, i6, z5, 1));
        }
    }

    public final void V() {
        EditText editText;
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null && (editText = this.f19990Y) != null) {
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }

    public final void W() {
        FrameLayout frameLayout = this.f20001k0;
        AppCompatImageView appCompatImageView = this.f20002l0;
        if (frameLayout != null && appCompatImageView != null) {
            appCompatImageView.clearAnimation();
            frameLayout.setVisibility(8);
        }
    }

    public final void X() {
        ConstraintLayout constraintLayout = this.f19997g0;
        if (constraintLayout != null && constraintLayout.getVisibility() == 0) {
            this.f20007q0.incrementAndGet();
            P();
            O();
            W();
            this.f19997g0.animate().cancel();
            this.f19997g0.animate().alpha(0.0f).setDuration(220L).setInterpolator(new DecelerateInterpolator()).setListener(new B0.l(14, this)).start();
        }
    }

    public final boolean Y() {
        ConstraintLayout constraintLayout = this.f19997g0;
        if (constraintLayout != null && constraintLayout.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void Z() {
        int[] n2 = C1893f.n(this);
        if (S3.j.i(this)) {
            this.f19980O = Math.max(n2[0], n2[1]);
            this.f19981P = Math.min(n2[0], n2[1]);
        } else {
            this.f19980O = n2[0];
            this.f19981P = n2[1];
        }
        S3.j jVar = this.f19979N;
        if (jVar != null) {
            synchronized (jVar) {
            }
        }
    }

    public final void a0() {
        FrameLayout frameLayout = this.f20001k0;
        AppCompatImageView appCompatImageView = this.f20002l0;
        Animation animation = this.f20003m0;
        if (frameLayout != null && appCompatImageView != null) {
            frameLayout.setVisibility(0);
            if (animation != null && appCompatImageView.getAnimation() == null) {
                appCompatImageView.startAnimation(animation);
            }
        }
    }

    public final void b0() {
        this.f19997g0.animate().cancel();
        this.f19997g0.setAlpha(0.0f);
        this.f19997g0.setVisibility(0);
        c0();
        this.f19997g0.animate().alpha(1.0f).setDuration(220L).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
    }

    public final void c0() {
        boolean v5;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            if (!Y() && !this.f0) {
                d0();
                return;
            }
            if (!this.f19972A0) {
                O o5 = this.f20016z0;
                v5 = AbstractC1854a.v(o5);
                if (v5) {
                    try {
                        onBackInvokedDispatcher = getOnBackInvokedDispatcher();
                        onBackInvokedDispatcher.registerOnBackInvokedCallback(0, o5);
                        this.f19972A0 = true;
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
            }
        }
    }

    public final void d0() {
        boolean v5;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (this.f19972A0) {
            O o5 = this.f20016z0;
            v5 = AbstractC1854a.v(o5);
            if (v5) {
                try {
                    onBackInvokedDispatcher = getOnBackInvokedDispatcher();
                    onBackInvokedDispatcher.unregisterOnBackInvokedCallback(o5);
                } catch (Throwable th) {
                    try {
                        th.getMessage();
                    } finally {
                        this.f19972A0 = false;
                    }
                }
            }
        }
    }

    public final void e0(boolean z5) {
        E3.t tVar;
        boolean z6;
        if (this.f19993b0 != null && (tVar = this.f19984S) != null) {
            int i6 = 0;
            if (z5 && tVar.f1183p.size() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            TextView textView = this.f19993b0;
            if (!z6) {
                i6 = 8;
            }
            textView.setVisibility(i6);
        }
    }

    public final void f0() {
        String str;
        boolean z5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z6;
        int i10;
        int i11;
        int i12;
        S3.j jVar = this.f19979N;
        if (jVar != null) {
            str = jVar.o();
        } else {
            str = "all";
        }
        S3.j jVar2 = this.f19979N;
        if (jVar2 != null && !jVar2.n().isEmpty()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f19982Q) {
            i6 = R.color.wallpaper_tag_active_bg_dark;
        } else {
            i6 = R.color.wallpaper_tag_active_bg_light;
        }
        int l2 = android.support.v4.media.session.i.l(this, i6);
        int l5 = android.support.v4.media.session.i.l(this, R.color.wallpaper_tag_active_text);
        if (this.f19982Q) {
            i7 = R.color.wallpaper_tag_inactive_bg_dark;
        } else {
            i7 = R.color.wallpaper_tag_inactive_bg_light;
        }
        int l6 = android.support.v4.media.session.i.l(this, i7);
        if (this.f19982Q) {
            i8 = R.color.wallpaper_tag_inactive_stroke_dark;
        } else {
            i8 = R.color.wallpaper_tag_inactive_stroke_light;
        }
        int l7 = android.support.v4.media.session.i.l(this, i8);
        if (this.f19982Q) {
            i9 = R.color.wallpaper_tag_inactive_text_dark;
        } else {
            i9 = R.color.wallpaper_tag_inactive_text_light;
        }
        int l8 = android.support.v4.media.session.i.l(this, i9);
        int i13 = 0;
        while (true) {
            ArrayList arrayList = this.f19994c0;
            if (i13 < arrayList.size()) {
                ArrayList arrayList2 = this.f19995d0;
                if (i13 < arrayList2.size()) {
                    if (!z5 && ((S3.g) arrayList.get(i13)).f3103a.equals(str)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    SmoothFrameLayout smoothFrameLayout = (SmoothFrameLayout) arrayList2.get(i13);
                    TextView textView = (TextView) this.f19996e0.get(i13);
                    if (z6) {
                        i10 = l2;
                    } else {
                        i10 = l6;
                    }
                    smoothFrameLayout.setFillColor(i10);
                    if (z6) {
                        i11 = 0;
                    } else {
                        i11 = l7;
                    }
                    smoothFrameLayout.setStrokeColor(i11);
                    if (z6) {
                        i12 = l5;
                    } else {
                        i12 = l8;
                    }
                    textView.setTextColor(i12);
                    i13++;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        boolean z5;
        super.onConfigurationChanged(configuration);
        Z();
        N();
        boolean i6 = S3.j.i(this);
        S3.j jVar = this.f19979N;
        if (jVar != null) {
            synchronized (jVar) {
                z5 = jVar.f3120k;
            }
            if (z5 != i6) {
                T(true);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v27, types: [com.luutinhit.launcherios.activity.O] */
    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i6;
        float f6;
        final int i7 = 2;
        super.onCreate(bundle);
        setContentView(R.layout.wallpaper_activity);
        Context applicationContext = getApplicationContext();
        this.f19976K = applicationContext;
        this.f19977L = new k0(applicationContext);
        this.f19978M = WallpaperManager.getInstance(this.f19976K);
        this.f19979N = new S3.j(this);
        Z();
        K(R.string.wallpaper_button_text);
        this.f19985T = (RealTimeBlurView) findViewById(R.id.blurring_view);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.wallpaper_header_container);
        this.f19986U = (CircularIconButton) findViewById(R.id.action_back);
        this.f19987V = (CircularIconButton) findViewById(R.id.action_search);
        this.f19988W = findViewById(R.id.action_bar_label);
        this.f19989X = (SmoothFrameLayout) findViewById(R.id.wallpaper_search_container);
        this.f19990Y = (EditText) findViewById(R.id.et_wallpaper_search);
        this.f19991Z = (HorizontalScrollView) findViewById(R.id.wallpaper_tags_scroll);
        this.f19992a0 = (LinearLayout) findViewById(R.id.wallpaper_tags_row);
        this.f19993b0 = (TextView) findViewById(R.id.tv_wallpaper_empty);
        this.f19987V.setIconResource(R.drawable.ic_wallpaper_search);
        this.f19987V.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.activity.H

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ WallpaperActivity f19755l;

            {
                this.f19755l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WallpaperActivity wallpaperActivity = this.f19755l;
                switch (i7) {
                    case 0:
                        int i8 = WallpaperActivity.f19971E0;
                        wallpaperActivity.M(false);
                        return;
                    case 1:
                        int i9 = WallpaperActivity.f19971E0;
                        wallpaperActivity.M(true);
                        return;
                    default:
                        if (wallpaperActivity.f0) {
                            wallpaperActivity.R(true);
                            return;
                        }
                        wallpaperActivity.f0 = true;
                        wallpaperActivity.c0();
                        wallpaperActivity.f19988W.setVisibility(4);
                        wallpaperActivity.f19989X.setVisibility(0);
                        wallpaperActivity.f19987V.setIconResource(R.drawable.ic_wallpaper_close);
                        wallpaperActivity.f19990Y.requestFocus();
                        EditText editText = wallpaperActivity.f19990Y;
                        InputMethodManager inputMethodManager = (InputMethodManager) wallpaperActivity.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            editText.post(new B3.t(13, inputMethodManager, editText));
                            return;
                        }
                        return;
                }
            }
        });
        this.f19990Y.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.luutinhit.launcherios.activity.N
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i8, KeyEvent keyEvent) {
                WallpaperActivity wallpaperActivity = WallpaperActivity.this;
                if (i8 == 3) {
                    wallpaperActivity.f20004n0.removeCallbacks(wallpaperActivity.f20015y0);
                    wallpaperActivity.V();
                    wallpaperActivity.S(textView.getText().toString());
                    return true;
                }
                int i9 = WallpaperActivity.f19971E0;
                return false;
            }
        });
        this.f19990Y.addTextChangedListener(new B3.s(5, this));
        ArrayList arrayList = this.f19994c0;
        arrayList.clear();
        Calendar calendar = Calendar.getInstance();
        int i8 = calendar.get(2);
        int i9 = calendar.get(5);
        String z5 = S3.j.z(calendar);
        ArrayList arrayList2 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        S3.j.a(arrayList2, linkedHashSet, "all", R.string.wallpaper_tag_all);
        S3.j.a(arrayList2, linkedHashSet, "featured", R.string.wallpaper_tag_featured);
        if (i8 != 11 && (i8 != 10 || i9 < 15)) {
            if (i8 == 0 || (i8 == 1 && i9 <= 20)) {
                S3.j.a(arrayList2, linkedHashSet, "lunar_new_year", R.string.wallpaper_tag_lunar_new_year);
            }
        } else {
            S3.j.a(arrayList2, linkedHashSet, "christmas", R.string.wallpaper_tag_christmas);
        }
        char c6 = 65535;
        switch (z5.hashCode()) {
            case -895679987:
                if (z5.equals("spring")) {
                    c6 = 0;
                    break;
                }
                break;
            case -891207761:
                if (z5.equals("summer")) {
                    c6 = 1;
                    break;
                }
                break;
            case -787736891:
                if (z5.equals("winter")) {
                    c6 = 2;
                    break;
                }
                break;
        }
        switch (c6) {
            case 0:
                i6 = R.string.wallpaper_tag_spring;
                break;
            case 1:
                i6 = R.string.wallpaper_tag_summer;
                break;
            case 2:
                i6 = R.string.wallpaper_tag_winter;
                break;
            default:
                i6 = R.string.wallpaper_tag_autumn;
                break;
        }
        S3.j.a(arrayList2, linkedHashSet, z5, i6);
        S3.j.a(arrayList2, linkedHashSet, "nature", R.string.wallpaper_tag_nature);
        S3.j.a(arrayList2, linkedHashSet, "mountains", R.string.wallpaper_tag_mountains);
        S3.j.a(arrayList2, linkedHashSet, "ocean", R.string.wallpaper_tag_ocean);
        S3.j.a(arrayList2, linkedHashSet, "forest", R.string.wallpaper_tag_forest);
        S3.j.a(arrayList2, linkedHashSet, "flowers", R.string.wallpaper_tag_flowers);
        S3.j.a(arrayList2, linkedHashSet, "sky", R.string.wallpaper_tag_sky);
        S3.j.a(arrayList2, linkedHashSet, "waterfalls", R.string.wallpaper_tag_waterfalls);
        S3.j.a(arrayList2, linkedHashSet, "desert", R.string.wallpaper_tag_desert);
        S3.j.a(arrayList2, linkedHashSet, "christmas", R.string.wallpaper_tag_christmas);
        S3.j.a(arrayList2, linkedHashSet, "lunar_new_year", R.string.wallpaper_tag_lunar_new_year);
        S3.j.a(arrayList2, linkedHashSet, "winter", R.string.wallpaper_tag_winter);
        S3.j.a(arrayList2, linkedHashSet, "spring", R.string.wallpaper_tag_spring);
        S3.j.a(arrayList2, linkedHashSet, "summer", R.string.wallpaper_tag_summer);
        S3.j.a(arrayList2, linkedHashSet, "autumn", R.string.wallpaper_tag_autumn);
        arrayList.addAll(arrayList2);
        ArrayList arrayList3 = this.f19995d0;
        arrayList3.clear();
        ArrayList arrayList4 = this.f19996e0;
        arrayList4.clear();
        this.f19992a0.removeAllViews();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.wallpaper_tag_chip_height);
        float dimension = getResources().getDimension(R.dimen.wallpaper_tag_chip_radius);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.wallpaper_tag_chip_padding_h);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.wallpaper_tag_chip_gap);
        float dimension2 = getResources().getDimension(R.dimen.wallpaper_tag_chip_stroke_width);
        float dimension3 = getResources().getDimension(R.dimen.wallpaper_tag_chip_text_size);
        int i10 = 0;
        while (i10 < arrayList.size()) {
            S3.g gVar = (S3.g) arrayList.get(i10);
            SmoothFrameLayout smoothFrameLayout = new SmoothFrameLayout(this, null);
            smoothFrameLayout.setCornerRadiusPx(dimension);
            float max = Math.max(0.0f, dimension2);
            if (Math.abs(smoothFrameLayout.f20716p - max) <= 0.1f && smoothFrameLayout.f20717q == 0) {
                f6 = dimension;
            } else {
                smoothFrameLayout.f20716p = max;
                smoothFrameLayout.f20717q = 0;
                f6 = dimension;
                Paint paint = smoothFrameLayout.f20714n;
                paint.setStrokeWidth(max);
                paint.setColor(0);
                smoothFrameLayout.a(smoothFrameLayout.getWidth(), smoothFrameLayout.getHeight());
                smoothFrameLayout.invalidate();
            }
            smoothFrameLayout.setClickable(true);
            smoothFrameLayout.setFocusable(true);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, dimensionPixelSize);
            if (i10 < arrayList.size() - 1) {
                layoutParams.setMarginEnd(dimensionPixelSize3);
            }
            smoothFrameLayout.setLayoutParams(layoutParams);
            smoothFrameLayout.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
            TextView textView = new TextView(this);
            textView.setText(gVar.f3104b);
            textView.setGravity(17);
            textView.setSingleLine(true);
            textView.setIncludeFontPadding(false);
            textView.setTextSize(0, dimension3);
            textView.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
            smoothFrameLayout.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
            smoothFrameLayout.setOnClickListener(new D3.g(i10, 5, this));
            this.f19992a0.addView(smoothFrameLayout);
            arrayList3.add(smoothFrameLayout);
            arrayList4.add(textView);
            i10++;
            dimension = f6;
        }
        View findViewById = findViewById(R.id.blur_source);
        OverScrollLayout overScrollLayout = (OverScrollLayout) findViewById(R.id.overscroll_layout);
        this.f19983R = (RecyclerView) findViewById(R.id.grid_wallpaper);
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.column_spacing);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(3);
        E3.t tVar = new E3.t(this, this.f19980O, dimensionPixelSize4);
        this.f19984S = tVar;
        tVar.f1189v = this;
        gridLayoutManager.f6374K = new P(this);
        this.f19983R.setLayoutManager(gridLayoutManager);
        this.f19983R.setNestedScrollingEnabled(false);
        this.f19983R.setItemViewCacheSize(12);
        this.f19983R.l(new E3.c(dimensionPixelSize4));
        this.f19983R.setAdapter(this.f19984S);
        overScrollLayout.setOnOverScrollFinishListener(this);
        J(this.f19985T, findViewById, this.f19983R);
        linearLayout.addOnLayoutChangeListener(new w(this, 1));
        this.f19983R.m(new Q(this, gridLayoutManager));
        this.f19997g0 = (ConstraintLayout) findViewById(R.id.lock_screen_preview_layout);
        this.f19998h0 = (WallpaperCropView) findViewById(R.id.wallpaper_crop_view);
        this.f19999i0 = (LiquidGlassCircleButton) findViewById(R.id.btn_set_home_screen);
        this.f20000j0 = (LiquidGlassCircleButton) findViewById(R.id.btn_set_both);
        this.f20001k0 = (FrameLayout) findViewById(R.id.preview_loading_layout);
        this.f20002l0 = (AppCompatImageView) findViewById(R.id.preview_spinner);
        this.f20003m0 = AnimationUtils.loadAnimation(this, R.anim.ios_spinner_rotate);
        this.f19999i0.setButtonLabel(getString(R.string.set_home_screen));
        this.f20000j0.setButtonLabel(getString(R.string.set_both));
        this.f20000j0.setGlassTintColor(android.support.v4.media.session.i.l(this, R.color.wallpaper_preview_glass_ok_tint));
        final int i11 = 0;
        this.f19999i0.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.activity.H

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ WallpaperActivity f19755l;

            {
                this.f19755l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WallpaperActivity wallpaperActivity = this.f19755l;
                switch (i11) {
                    case 0:
                        int i82 = WallpaperActivity.f19971E0;
                        wallpaperActivity.M(false);
                        return;
                    case 1:
                        int i92 = WallpaperActivity.f19971E0;
                        wallpaperActivity.M(true);
                        return;
                    default:
                        if (wallpaperActivity.f0) {
                            wallpaperActivity.R(true);
                            return;
                        }
                        wallpaperActivity.f0 = true;
                        wallpaperActivity.c0();
                        wallpaperActivity.f19988W.setVisibility(4);
                        wallpaperActivity.f19989X.setVisibility(0);
                        wallpaperActivity.f19987V.setIconResource(R.drawable.ic_wallpaper_close);
                        wallpaperActivity.f19990Y.requestFocus();
                        EditText editText = wallpaperActivity.f19990Y;
                        InputMethodManager inputMethodManager = (InputMethodManager) wallpaperActivity.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            editText.post(new B3.t(13, inputMethodManager, editText));
                            return;
                        }
                        return;
                }
            }
        });
        final int i12 = 1;
        this.f20000j0.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.activity.H

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ WallpaperActivity f19755l;

            {
                this.f19755l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WallpaperActivity wallpaperActivity = this.f19755l;
                switch (i12) {
                    case 0:
                        int i82 = WallpaperActivity.f19971E0;
                        wallpaperActivity.M(false);
                        return;
                    case 1:
                        int i92 = WallpaperActivity.f19971E0;
                        wallpaperActivity.M(true);
                        return;
                    default:
                        if (wallpaperActivity.f0) {
                            wallpaperActivity.R(true);
                            return;
                        }
                        wallpaperActivity.f0 = true;
                        wallpaperActivity.c0();
                        wallpaperActivity.f19988W.setVisibility(4);
                        wallpaperActivity.f19989X.setVisibility(0);
                        wallpaperActivity.f19987V.setIconResource(R.drawable.ic_wallpaper_close);
                        wallpaperActivity.f19990Y.requestFocus();
                        EditText editText = wallpaperActivity.f19990Y;
                        InputMethodManager inputMethodManager = (InputMethodManager) wallpaperActivity.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            editText.post(new B3.t(13, inputMethodManager, editText));
                            return;
                        }
                        return;
                }
            }
        });
        this.f19998h0.setOnViewportChangedListener(new I(this));
        N();
        this.f4782q.a(this, new androidx.fragment.app.u(this, 1));
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 33) {
            this.f20016z0 = new OnBackInvokedCallback() { // from class: com.luutinhit.launcherios.activity.O
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    WallpaperActivity wallpaperActivity = WallpaperActivity.this;
                    int i14 = WallpaperActivity.f19971E0;
                    if (wallpaperActivity.f20006p0.get()) {
                        return;
                    }
                    if (wallpaperActivity.Y()) {
                        wallpaperActivity.X();
                    } else if (wallpaperActivity.f0) {
                        wallpaperActivity.R(true);
                    }
                }
            };
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
        if (connectivityManager != null) {
            if (i13 >= 24) {
                androidx.work.impl.constraints.trackers.e eVar = new androidx.work.impl.constraints.trackers.e(4, this);
                this.f19973B0 = eVar;
                try {
                    connectivityManager.registerDefaultNetworkCallback(eVar);
                } catch (Throwable th) {
                    th.getMessage();
                }
            } else {
                AnonymousClass8 anonymousClass8 = new AnonymousClass8();
                this.f19974C0 = anonymousClass8;
                android.support.v4.media.session.i.D(this, anonymousClass8, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), null, 4);
            }
        }
        int incrementAndGet = this.f20008r0.incrementAndGet();
        this.f19984S.t(this.f19979N.p());
        this.f19984S.u(true);
        F();
        f3.f18262o.execute(new G(this, incrementAndGet, 0));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f20014x0 = true;
        this.f20007q0.incrementAndGet();
        this.f20008r0.incrementAndGet();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33) {
            d0();
        }
        if (i6 >= 24 && this.f19973B0 != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
            if (connectivityManager != null) {
                try {
                    connectivityManager.unregisterNetworkCallback(this.f19973B0);
                } catch (Throwable unused) {
                }
            }
            this.f19973B0 = null;
        } else {
            BroadcastReceiver broadcastReceiver = this.f19974C0;
            if (broadcastReceiver != null) {
                try {
                    unregisterReceiver(broadcastReceiver);
                } catch (Throwable unused2) {
                }
                this.f19974C0 = null;
            }
        }
        this.f20004n0.removeCallbacksAndMessages(null);
        P();
        O();
        AppCompatImageView appCompatImageView = this.f20002l0;
        if (appCompatImageView != null) {
            appCompatImageView.clearAnimation();
        }
        ConstraintLayout constraintLayout = this.f19997g0;
        if (constraintLayout != null) {
            constraintLayout.animate().cancel();
        }
        WallpaperCropView wallpaperCropView = this.f19998h0;
        if (wallpaperCropView != null) {
            wallpaperCropView.h();
            wallpaperCropView.c();
            wallpaperCropView.f20727F = null;
            wallpaperCropView.f20736r = null;
            wallpaperCropView.f20737s = 0;
            wallpaperCropView.f20738t = 0;
            wallpaperCropView.f20740v = false;
        }
        LiquidGlassCircleButton liquidGlassCircleButton = this.f19999i0;
        if (liquidGlassCircleButton != null) {
            liquidGlassCircleButton.M();
        }
        LiquidGlassCircleButton liquidGlassCircleButton2 = this.f20000j0;
        if (liquidGlassCircleButton2 != null) {
            liquidGlassCircleButton2.M();
        }
        RecyclerView recyclerView = this.f19983R;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
        super.onDestroy();
    }

    @Override // x3.InterfaceC2233a
    public final void q(int i6) {
        if (!this.f20014x0) {
            if (i6 == 1) {
                T(true);
            } else if (i6 == 2 && this.f19979N.s()) {
                T(false);
            }
        }
    }
}
