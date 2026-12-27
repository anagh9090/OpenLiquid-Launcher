package com.luutinhit.launcher6.leftpage.widgets;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.LauncherApps;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.util.DeleteCircleView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import o4.CallableC1990a;
import o4.RunnableC1991b;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public class AppSuggestionsWidget extends D3.d {

    /* renamed from: l1, reason: collision with root package name */
    public static final Handler f18478l1 = new Handler(Looper.getMainLooper());
    public static final WeakHashMap m1 = new WeakHashMap();

    /* renamed from: n1, reason: collision with root package name */
    public static volatile List f18479n1 = null;

    /* renamed from: o1, reason: collision with root package name */
    public static volatile long f18480o1 = 0;

    /* renamed from: p1, reason: collision with root package name */
    public static volatile long f18481p1 = 0;

    /* renamed from: q1, reason: collision with root package name */
    public static volatile long f18482q1 = -1;

    /* renamed from: r1, reason: collision with root package name */
    public static volatile boolean f18483r1 = false;

    /* renamed from: s1, reason: collision with root package name */
    public static boolean f18484s1 = false;

    /* renamed from: t1, reason: collision with root package name */
    public static RunnableC1600c f18485t1 = null;

    /* renamed from: u1, reason: collision with root package name */
    public static AtomicReference f18486u1 = null;

    /* renamed from: v1, reason: collision with root package name */
    public static LauncherApps f18487v1 = null;
    public static C1602e w1 = null;

    /* renamed from: x1, reason: collision with root package name */
    public static BroadcastReceiver f18488x1 = null;

    /* renamed from: y1, reason: collision with root package name */
    public static Context f18489y1 = null;

    /* renamed from: b1, reason: collision with root package name */
    public final Context f18490b1;

    /* renamed from: c1, reason: collision with root package name */
    public final C1606i f18491c1;

    /* renamed from: d1, reason: collision with root package name */
    public List f18492d1;

    /* renamed from: e1, reason: collision with root package name */
    public long f18493e1;

    /* renamed from: f1, reason: collision with root package name */
    public final int f18494f1;

    /* renamed from: g1, reason: collision with root package name */
    public final int f18495g1;
    public int h1;

    /* renamed from: i1, reason: collision with root package name */
    public boolean f18496i1;
    public boolean j1;

    /* renamed from: k1, reason: collision with root package name */
    public int f18497k1;

    /* renamed from: com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget$2, reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass2 extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            AppSuggestionsWidget.O0();
        }
    }

    public AppSuggestionsWidget(Context context) {
        this(context, null);
    }

    public static void K0() {
        RunnableC1600c runnableC1600c = f18485t1;
        if (runnableC1600c != null) {
            f18478l1.removeCallbacks(runnableC1600c);
            f18485t1 = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v4, types: [h4.b, java.util.concurrent.atomic.AtomicReference] */
    public static void M0() {
        ?? r02 = f18486u1;
        if (r02 != 0 && !r02.e()) {
            f18486u1.b();
        }
        f18486u1 = null;
        f18484s1 = false;
    }

    public static void N0() {
        f18481p1++;
        f18480o1 = 0L;
        f18483r1 = true;
        K0();
        if (P0()) {
            W0(180L, true);
        }
    }

    public static void O0() {
        f18481p1++;
        f18479n1 = null;
        f18482q1 = -1L;
        f18480o1 = 0L;
        f18483r1 = true;
        K0();
        M0();
        if (P0()) {
            W0(250L, true);
        }
    }

    public static boolean P0() {
        for (AppSuggestionsWidget appSuggestionsWidget : m1.keySet()) {
            if (appSuggestionsWidget != null && appSuggestionsWidget.isAttachedToWindow() && appSuggestionsWidget.getWindowVisibility() == 0 && appSuggestionsWidget.isShown()) {
                return true;
            }
        }
        return false;
    }

    public static void Q0() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            O0();
        } else {
            f18478l1.post(new D3.j(5));
        }
    }

    public static void R0() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            N0();
        } else {
            f18478l1.post(new D3.j(4));
        }
    }

    public static void S0(Context context) {
        if (f18484s1) {
            return;
        }
        M0();
        f18484s1 = true;
        f18483r1 = false;
        long j6 = f18481p1;
        try {
            new CallableC1990a(new CallableC1601d(context, 0)).T(AbstractC2142f.f24195b).R(new RunnableC1991b(new com.google.android.gms.internal.ads.J(j6), g4.b.a(), 0));
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            throw Up.h(th, "subscribeActual failed", th);
        }
    }

    public static void T0() {
        for (AppSuggestionsWidget appSuggestionsWidget : m1.keySet()) {
            if (appSuggestionsWidget != null && appSuggestionsWidget.isAttachedToWindow()) {
                appSuggestionsWidget.U0();
            }
        }
    }

    public static void W0(long j6, boolean z5) {
        Context activeAppContext;
        if (!f18484s1 || z5) {
            if ((f18485t1 != null && j6 > 0 && !z5) || (activeAppContext = getActiveAppContext()) == null) {
                return;
            }
            K0();
            if (z5 && f18484s1) {
                M0();
            }
            if (j6 <= 0) {
                S0(activeAppContext);
                return;
            }
            RunnableC1600c runnableC1600c = new RunnableC1600c(activeAppContext, 0);
            f18485t1 = runnableC1600c;
            f18478l1.postDelayed(runnableC1600c, j6);
        }
    }

    private static Context getActiveAppContext() {
        for (AppSuggestionsWidget appSuggestionsWidget : m1.keySet()) {
            if (appSuggestionsWidget != null && appSuggestionsWidget.getContext() != null) {
                return appSuggestionsWidget.getContext().getApplicationContext();
            }
        }
        return null;
    }

    @Override // D3.d
    public final void C0() {
        if (!q0()) {
            J0();
            L();
            X0();
            U0();
            if (B()) {
                G();
            }
        }
    }

    @Override // D3.d
    public final void E0(float f6) {
        if (B()) {
            b0();
        }
        if (this.f18491c1 != null && !q0() && w3.M.K()) {
            this.f18491c1.b(f6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0081, code lost:
    
        if (r14.f1126d == r11) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0(List list, long j6) {
        C1606i c1606i;
        boolean z5;
        E3.h hVar;
        boolean z6;
        if (list != null && (c1606i = this.f18491c1) != null) {
            if (this.f18493e1 != j6) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 || this.f18492d1 != list) {
                this.f18492d1 = list;
                this.f18493e1 = j6;
                c1606i.f18883s = !q0();
                C1606i c1606i2 = this.f18491c1;
                boolean o02 = o0();
                c1606i2.getClass();
                int size = list.size();
                int i6 = c1606i2.f18877m;
                int min = Math.min(size, i6);
                for (int i7 = 0; i7 < i6; i7++) {
                    C1603f c1603f = c1606i2.f18879o[i7];
                    if (i7 < min) {
                        hVar = (E3.h) list.get(i7);
                    } else {
                        hVar = null;
                    }
                    E3.h[] hVarArr = c1606i2.f18880p;
                    E3.h hVar2 = hVarArr[i7];
                    if (hVar == null) {
                        if (hVar2 != null || c1603f.getVisibility() != 4) {
                            hVarArr[i7] = null;
                            c1603f.j0();
                            c1603f.setVisibility(4);
                        }
                    } else {
                        Bitmap bitmap = hVar.f1126d;
                        if (!z5 && hVar2 != null) {
                            z6 = true;
                            if (Objects.equals(hVar2.f1125c, hVar.f1125c)) {
                            }
                        } else {
                            z6 = true;
                        }
                        hVarArr[i7] = hVar;
                        c1603f.i0(bitmap, c1606i2.f18883s, o02);
                        if (c1603f.getVisibility() != 0) {
                            c1603f.setVisibility(0);
                            boolean[] zArr = c1606i2.f18881q;
                            if (!zArr[i7]) {
                                zArr[i7] = z6;
                                c1603f.animate().cancel();
                                c1603f.setAlpha(0.0f);
                                c1603f.animate().alpha(1.0f).setDuration(180L).start();
                            }
                        }
                    }
                }
            }
        }
    }

    public final void J0() {
        Launcher l2;
        if (Launcher.isUseLiquidGlass && !q0()) {
            setGlassEnabled(true);
            if (getBackdropManager() == null && (l2 = w3.j0.l(getContext())) != null && l2.getLiquidGlassBackdropManager() != null) {
                setBackdropManager(l2.getLiquidGlassBackdropManager());
                return;
            }
            return;
        }
        setGlassEnabled(false);
    }

    public final void L0(ArrayList arrayList) {
        Bitmap bitmap;
        C1606i c1606i = this.f18491c1;
        if (c1606i != null) {
            for (int i6 = 0; i6 < c1606i.f18877m; i6++) {
                E3.h hVar = c1606i.f18880p[i6];
                if (hVar != null && (bitmap = hVar.f1126d) != null && !bitmap.isRecycled()) {
                    arrayList.add(bitmap);
                }
            }
        }
    }

    public final void U0() {
        C1606i c1606i = this.f18491c1;
        if (c1606i != null) {
            c1606i.f18883s = !q0();
            C1606i c1606i2 = this.f18491c1;
            boolean o02 = o0();
            for (int i6 = 0; i6 < c1606i2.f18877m; i6++) {
                E3.h hVar = c1606i2.f18880p[i6];
                if (hVar != null) {
                    c1606i2.f18879o[i6].i0(hVar.f1126d, c1606i2.f18883s, o02);
                }
            }
        }
    }

    public final int V0() {
        int i6 = this.h1;
        if (i6 > 0) {
            return i6;
        }
        Launcher launcher = this.f897P0;
        if (launcher == null) {
            launcher = w3.j0.l(getContext());
        }
        if (launcher != null && launcher.getDeviceProfile() != null) {
            this.h1 = launcher.getDeviceProfile().f17776G;
        } else {
            Context context = this.f18490b1;
            if ((context instanceof Launcher) && ((Launcher) context).getDeviceProfile() != null) {
                this.h1 = ((Launcher) this.f18490b1).getDeviceProfile().f17776G;
            }
        }
        return this.h1;
    }

    public final void X0() {
        int i6;
        if (this.f18491c1 != null) {
            boolean B5 = B();
            if (B5) {
                if (this.f18497k1 != 0) {
                    this.f18497k1 = 0;
                    this.f18491c1.setBackgroundResource(0);
                }
            } else {
                if (o0()) {
                    i6 = R.drawable.round_rect_qsb_dark;
                } else {
                    i6 = R.drawable.round_rect_widget_white;
                }
                if (this.f18497k1 != i6) {
                    this.f18497k1 = i6;
                    this.f18491c1.setBackgroundResource(i6);
                }
            }
            float x02 = x0(this.f18494f1, this.f18491c1, false, (int) (this.f18495g1 * 0.68f));
            if (B5) {
                x02 = 0.0f;
            }
            if (this.f18491c1.getElevation() != x02) {
                this.f18491c1.setElevation(x02);
            }
        }
    }

    public final void Y0() {
        List list;
        List list2 = f18479n1;
        if (list2 != null && !list2.isEmpty()) {
            if (!f18483r1 || (list = this.f18492d1) == null || list.isEmpty()) {
                I0(list2, f18482q1);
            }
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassHeight() {
        C1606i c1606i = this.f18491c1;
        if (c1606i != null && c1606i.getHeight() > 0) {
            return this.f18491c1.getHeight();
        }
        return super.getGlassHeight();
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassLeft() {
        if (this.f18491c1 != null) {
            return r0.getLeft();
        }
        return 0.0f;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassTop() {
        if (this.f18491c1 != null) {
            return r0.getTop();
        }
        return 0.0f;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassWidth() {
        C1606i c1606i = this.f18491c1;
        if (c1606i != null && c1606i.getWidth() > 0) {
            return this.f18491c1.getWidth();
        }
        return super.getGlassWidth();
    }

    @Override // D3.y
    public final void i0() {
        if (!P0()) {
            K0();
        }
    }

    @Override // D3.y
    public final void j0(boolean z5) {
        boolean z6;
        long j6;
        Y0();
        boolean z7 = f18483r1;
        List list = this.f18492d1;
        boolean z8 = true;
        if (list != null && !list.isEmpty()) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (System.currentTimeMillis() - f18480o1 >= 1500) {
            z8 = false;
        }
        if (z7 || z6 || (z5 && !z8)) {
            if (!z7 && !z6) {
                j6 = 180;
            } else {
                j6 = 0;
            }
            W0(j6, z7);
        }
        if (z5 && this.f18496i1 != o0()) {
            this.f18496i1 = o0();
            X0();
            U0();
        }
        if (B()) {
            b0();
        }
        if (this.f18491c1 != null && !q0() && w3.M.K()) {
            this.f18491c1.b(0.0f);
        }
    }

    @Override // D3.y
    public final void k0() {
        if (B()) {
            a0();
        }
        if (this.f18491c1 != null && !q0() && w3.M.K()) {
            C1606i c1606i = this.f18491c1;
            for (int i6 = 0; i6 < c1606i.f18877m; i6++) {
                C1603f[] c1603fArr = c1606i.f18879o;
                if (c1603fArr[i6].getVisibility() == 0) {
                    c1603fArr[i6].a0();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.luutinhit.launcher6.leftpage.widgets.e, android.content.pm.LauncherApps$Callback] */
    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m1.put(this, Boolean.TRUE);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null) {
            f18489y1 = applicationContext;
            if (w1 == null) {
                try {
                    LauncherApps launcherApps = (LauncherApps) applicationContext.getSystemService("launcherapps");
                    if (launcherApps != null) {
                        f18487v1 = launcherApps;
                        ?? callback = new LauncherApps.Callback();
                        w1 = callback;
                        f18487v1.registerCallback(callback, f18478l1);
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            if (f18488x1 == null) {
                try {
                    f18488x1 = new BroadcastReceiver();
                    android.support.v4.media.session.i.D(applicationContext, f18488x1, new IntentFilter("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE"), null, 4);
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
        }
        J0();
        F0();
        X0();
        C1606i c1606i = this.f18491c1;
        if (c1606i != null) {
            int V02 = V0();
            if (V02 > 0) {
                c1606i.f18882r = V02;
            }
            this.f18491c1.f18883s = !q0();
        }
        Y0();
        U0();
        if (f18479n1 == null || f18483r1) {
            W0(0L, f18483r1);
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Context context;
        C1602e c1602e;
        m1.remove(this);
        this.j1 = false;
        C1606i c1606i = this.f18491c1;
        if (c1606i != null) {
            for (int i6 = 0; i6 < c1606i.f18877m; i6++) {
                C1603f[] c1603fArr = c1606i.f18879o;
                c1603fArr[i6].animate().cancel();
                c1603fArr[i6].setAlpha(1.0f);
            }
            C1606i c1606i2 = this.f18491c1;
            for (int i7 = 0; i7 < c1606i2.f18877m; i7++) {
                c1606i2.f18879o[i7].setBackdropManager(null);
            }
        }
        setBackdropManager(null);
        if (m1.isEmpty()) {
            K0();
            M0();
            LauncherApps launcherApps = f18487v1;
            if (launcherApps != null && (c1602e = w1) != null) {
                try {
                    launcherApps.unregisterCallback(c1602e);
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            w1 = null;
            f18487v1 = null;
            BroadcastReceiver broadcastReceiver = f18488x1;
            if (broadcastReceiver != null && (context = f18489y1) != null) {
                try {
                    context.unregisterReceiver(broadcastReceiver);
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
            f18488x1 = null;
            f18489y1 = null;
            f18479n1 = null;
            f18480o1 = 0L;
            f18482q1 = -1L;
        }
        super.onDetachedFromWindow();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (B()) {
            if (z5 || !this.j1) {
                this.j1 = true;
                b0();
            }
        } else if (Launcher.isUseLiquidGlass && !q0()) {
            J0();
            if (B()) {
                this.j1 = true;
                b0();
            }
        }
        if (this.f18491c1 != null && !q0() && w3.M.K()) {
            this.f18491c1.b(0.0f);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int V02;
        C1606i c1606i = this.f18491c1;
        if (c1606i != null && (V02 = V0()) > 0) {
            c1606i.f18882r = V02;
        }
        if (this.f18494f1 == 1) {
            t0(i6, i7);
        } else {
            u0(i6, i7);
        }
    }

    public AppSuggestionsWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppSuggestionsWidget(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AppSuggestionsWidget(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6);
        int i8;
        Launcher launcher;
        this.f18492d1 = null;
        this.f18493e1 = -1L;
        this.h1 = 0;
        this.j1 = false;
        this.f18497k1 = 0;
        this.f18494f1 = i7;
        this.f18490b1 = context;
        this.f18496i1 = o0();
        if (context instanceof Launcher) {
            Launcher launcher2 = (Launcher) context;
            if (launcher2.getDeviceProfile() != null) {
                this.f18495g1 = launcher2.getDeviceProfile().f17774E;
                this.h1 = launcher2.getDeviceProfile().f17776G;
                setClipChildren(false);
                setClipToPadding(false);
                C1606i c1606i = new C1606i(context, this, i7 != 1 ? 2 : 4);
                this.f18491c1 = c1606i;
                i8 = this.h1;
                if (i8 > 0) {
                    c1606i.f18882r = i8;
                }
                addView(this.f18491c1, 0, new FrameLayout.LayoutParams(-1, -1));
                launcher = this.f897P0;
                launcher = launcher == null ? w3.j0.l(context) : launcher;
                if (launcher != null) {
                    DeleteCircleView deleteCircleView = new DeleteCircleView(launcher, null);
                    deleteCircleView.setId(R.id.icon_delete_widget);
                    deleteCircleView.setClickable(true);
                    deleteCircleView.setFocusable(true);
                    deleteCircleView.setVisibility(8);
                    int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.icon_delete_size);
                    addView(deleteCircleView, new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 8388659));
                }
                X0();
            }
        }
        this.f18495g1 = getResources().getDimensionPixelSize(R.dimen.default_widget_padding);
        setClipChildren(false);
        setClipToPadding(false);
        C1606i c1606i2 = new C1606i(context, this, i7 != 1 ? 2 : 4);
        this.f18491c1 = c1606i2;
        i8 = this.h1;
        if (i8 > 0) {
        }
        addView(this.f18491c1, 0, new FrameLayout.LayoutParams(-1, -1));
        launcher = this.f897P0;
        if (launcher == null) {
        }
        if (launcher != null) {
        }
        X0();
    }
}
