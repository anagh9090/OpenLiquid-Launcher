package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class F5 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {

    /* renamed from: y, reason: collision with root package name */
    public static final long f8134y = ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14579d1)).longValue();

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f8135z = 0;

    /* renamed from: k, reason: collision with root package name */
    public final Context f8136k;

    /* renamed from: l, reason: collision with root package name */
    public final Application f8137l;

    /* renamed from: m, reason: collision with root package name */
    public final PowerManager f8138m;

    /* renamed from: n, reason: collision with root package name */
    public final KeyguardManager f8139n;

    /* renamed from: o, reason: collision with root package name */
    public BroadcastReceiver f8140o;

    /* renamed from: p, reason: collision with root package name */
    public WeakReference f8141p;

    /* renamed from: q, reason: collision with root package name */
    public final WeakReference f8142q;

    /* renamed from: r, reason: collision with root package name */
    public final S4 f8143r;

    /* renamed from: s, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.x f8144s = new com.google.android.gms.ads.internal.util.x(0, f8134y);

    /* renamed from: t, reason: collision with root package name */
    public boolean f8145t = false;

    /* renamed from: u, reason: collision with root package name */
    public int f8146u = -1;

    /* renamed from: v, reason: collision with root package name */
    public final HashSet f8147v = new HashSet();

    /* renamed from: w, reason: collision with root package name */
    public final DisplayMetrics f8148w;

    /* renamed from: x, reason: collision with root package name */
    public final Rect f8149x;

    public F5(Context context, View view) {
        View view2;
        Context applicationContext = context.getApplicationContext();
        this.f8136k = applicationContext;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.f8138m = (PowerManager) applicationContext.getSystemService("power");
        this.f8139n = (KeyguardManager) context.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            Application application = (Application) applicationContext;
            this.f8137l = application;
            this.f8143r = new S4(application, this);
        }
        this.f8148w = context.getResources().getDisplayMetrics();
        Rect rect = new Rect();
        this.f8149x = rect;
        rect.right = windowManager.getDefaultDisplay().getWidth();
        rect.bottom = windowManager.getDefaultDisplay().getHeight();
        WeakReference weakReference = this.f8142q;
        if (weakReference != null) {
            view2 = (View) weakReference.get();
        } else {
            view2 = null;
        }
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            f(view2);
        }
        this.f8142q = new WeakReference(view);
        if (view != null) {
            if (view.isAttachedToWindow()) {
                e(view);
            }
            view.addOnAttachStateChangeListener(this);
        }
    }

    public final Rect a(Rect rect) {
        float f6 = rect.left;
        float f7 = this.f8148w.density;
        return new Rect((int) (f6 / f7), (int) (rect.top / f7), (int) (rect.right / f7), (int) (rect.bottom / f7));
    }

    public final void b(Activity activity, int i6) {
        Window window;
        WeakReference weakReference = this.f8142q;
        if (weakReference != null && (window = activity.getWindow()) != null) {
            View peekDecorView = window.peekDecorView();
            View view = (View) weakReference.get();
            if (view != null && peekDecorView != null && view.getRootView() == peekDecorView.getRootView()) {
                this.f8146u = i6;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0149, code lost:
    
        if (r11 == 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x012b, code lost:
    
        if (r11 == 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x012d, code lost:
    
        r4 = true;
        r11 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0211 A[LOOP:1: B:84:0x020b->B:86:0x0211, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019f  */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i6) {
        WeakReference weakReference;
        View view;
        boolean z5;
        boolean z6;
        ?? r02;
        int i7;
        ?? r42;
        PowerManager powerManager;
        boolean z7;
        int i8;
        Iterator it;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        HashSet hashSet = this.f8147v;
        if (!hashSet.isEmpty() && (weakReference = this.f8142q) != null) {
            View view2 = (View) weakReference.get();
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            Rect rect3 = new Rect();
            Rect rect4 = new Rect();
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            if (view2 != null) {
                z5 = view2.getGlobalVisibleRect(rect2);
                z6 = view2.getLocalVisibleRect(rect3);
                view2.getHitRect(rect4);
                try {
                    view2.getLocationOnScreen(iArr);
                    view2.getLocationInWindow(iArr2);
                } catch (Exception unused) {
                    E1.k.f();
                }
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14663r4)).booleanValue()) {
                    rect.left = iArr2[0];
                    rect.top = iArr2[1];
                } else {
                    rect.left = iArr[0];
                    rect.top = iArr[1];
                }
                rect.right = view2.getWidth() + rect.left;
                rect.bottom = view2.getHeight() + rect.top;
                view = view2;
            } else {
                view = null;
                z5 = false;
                z6 = false;
            }
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14596g1)).booleanValue() && view != null) {
                try {
                    r02 = new ArrayList();
                    ViewParent parent = view.getParent();
                    while (parent instanceof View) {
                        View view3 = (View) parent;
                        Rect rect5 = new Rect();
                        if (view3.isScrollContainer() && view3.getGlobalVisibleRect(rect5)) {
                            r02.add(a(rect5));
                        }
                        parent = parent.getParent();
                    }
                } catch (Exception e) {
                    A1.r.f67A.g.i("PositionWatcher.getParentScrollViewRects", e);
                    r02 = Collections.EMPTY_LIST;
                }
            } else {
                r02 = Collections.EMPTY_LIST;
            }
            List list = r02;
            if (view != null) {
                i7 = view.getWindowVisibility();
            } else {
                i7 = 8;
            }
            int i14 = this.f8146u;
            if (i14 != -1) {
                i7 = i14;
            }
            A1.r rVar = A1.r.f67A;
            com.google.android.gms.ads.internal.util.J j6 = rVar.f70c;
            long I5 = com.google.android.gms.ads.internal.util.J.I(view);
            C1161r7 c1161r7 = AbstractC1293u7.E9;
            B1.r rVar2 = B1.r.f441d;
            boolean booleanValue = ((Boolean) rVar2.f444c.a(c1161r7)).booleanValue();
            SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar2.f444c;
            KeyguardManager keyguardManager = this.f8139n;
            PowerManager powerManager2 = this.f8138m;
            if (booleanValue) {
                if (view2 != null && com.google.android.gms.ads.internal.util.J.o(view, powerManager2, keyguardManager)) {
                    if (z5) {
                        if (z6) {
                            if (I5 >= ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.H9)).intValue()) {
                            }
                            boolean z8 = false;
                            z5 = true;
                            z6 = true;
                            r42 = z8;
                            if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.J9)).booleanValue()) {
                                if (true != com.google.android.gms.ads.internal.util.J.o(view, powerManager2, keyguardManager)) {
                                    i9 = 0;
                                } else {
                                    i9 = 64;
                                }
                                if (true != z5) {
                                    i10 = 0;
                                } else {
                                    i10 = 8;
                                }
                                if (true != z6) {
                                    i11 = 0;
                                } else {
                                    i11 = 16;
                                }
                                if (i7 == 0) {
                                    i12 = 128;
                                } else {
                                    i12 = 0;
                                }
                                powerManager = powerManager2;
                                int i15 = i9;
                                int i16 = i12;
                                if (I5 >= ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.H9)).intValue()) {
                                    i13 = 32;
                                } else {
                                    i13 = 0;
                                }
                                com.google.android.gms.ads.internal.util.J.h(i13 | i15 | i10 | i11 | i16 | r42, view);
                            } else {
                                powerManager = powerManager2;
                            }
                            if (i6 == 1 || this.f8144s.i() || r42 != this.f8145t) {
                                if (r42 != 0 && !this.f8145t) {
                                    if (i6 == 1) {
                                        return;
                                    }
                                }
                                rVar.f75j.getClass();
                                SystemClock.elapsedRealtime();
                                powerManager.isScreenOn();
                                if (view == null && view.isAttachedToWindow()) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (view != null) {
                                    i8 = view.getWindowVisibility();
                                } else {
                                    i8 = 8;
                                }
                                Rect a6 = a(this.f8149x);
                                Rect a7 = a(rect);
                                Rect a8 = a(rect2);
                                Rect a9 = a(rect3);
                                Rect a10 = a(rect4);
                                float f6 = this.f8148w.density;
                                boolean z9 = r42;
                                D5 d52 = new D5(z7, i8, a6, a7, a8, z5, a9, z6, a10, z9, list);
                                it = hashSet.iterator();
                                while (it.hasNext()) {
                                    ((E5) it.next()).C0(d52);
                                }
                                this.f8145t = z9;
                            }
                            return;
                        }
                        r42 = 0;
                        z5 = true;
                        z6 = false;
                        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.J9)).booleanValue()) {
                        }
                        if (i6 == 1) {
                        }
                        if (r42 != 0) {
                        }
                        rVar.f75j.getClass();
                        SystemClock.elapsedRealtime();
                        powerManager.isScreenOn();
                        if (view == null) {
                        }
                        z7 = false;
                        if (view != null) {
                        }
                        Rect a62 = a(this.f8149x);
                        Rect a72 = a(rect);
                        Rect a82 = a(rect2);
                        Rect a92 = a(rect3);
                        Rect a102 = a(rect4);
                        float f62 = this.f8148w.density;
                        boolean z92 = r42;
                        D5 d522 = new D5(z7, i8, a62, a72, a82, z5, a92, z6, a102, z92, list);
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                        }
                        this.f8145t = z92;
                    }
                    r42 = 0;
                    z5 = false;
                    if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.J9)).booleanValue()) {
                    }
                    if (i6 == 1) {
                    }
                    if (r42 != 0) {
                    }
                    rVar.f75j.getClass();
                    SystemClock.elapsedRealtime();
                    powerManager.isScreenOn();
                    if (view == null) {
                    }
                    z7 = false;
                    if (view != null) {
                    }
                    Rect a622 = a(this.f8149x);
                    Rect a722 = a(rect);
                    Rect a822 = a(rect2);
                    Rect a922 = a(rect3);
                    Rect a1022 = a(rect4);
                    float f622 = this.f8148w.density;
                    boolean z922 = r42;
                    D5 d5222 = new D5(z7, i8, a622, a722, a822, z5, a922, z6, a1022, z922, list);
                    it = hashSet.iterator();
                    while (it.hasNext()) {
                    }
                    this.f8145t = z922;
                }
                r42 = 0;
                if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.J9)).booleanValue()) {
                }
                if (i6 == 1) {
                }
                if (r42 != 0) {
                }
                rVar.f75j.getClass();
                SystemClock.elapsedRealtime();
                powerManager.isScreenOn();
                if (view == null) {
                }
                z7 = false;
                if (view != null) {
                }
                Rect a6222 = a(this.f8149x);
                Rect a7222 = a(rect);
                Rect a8222 = a(rect2);
                Rect a9222 = a(rect3);
                Rect a10222 = a(rect4);
                float f6222 = this.f8148w.density;
                boolean z9222 = r42;
                D5 d52222 = new D5(z7, i8, a6222, a7222, a8222, z5, a9222, z6, a10222, z9222, list);
                it = hashSet.iterator();
                while (it.hasNext()) {
                }
                this.f8145t = z9222;
            }
            if (view2 != null && com.google.android.gms.ads.internal.util.J.o(view, powerManager2, keyguardManager)) {
                if (z5) {
                    if (z6) {
                    }
                    r42 = 0;
                    z5 = true;
                    z6 = false;
                    if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.J9)).booleanValue()) {
                    }
                    if (i6 == 1) {
                    }
                    if (r42 != 0) {
                    }
                    rVar.f75j.getClass();
                    SystemClock.elapsedRealtime();
                    powerManager.isScreenOn();
                    if (view == null) {
                    }
                    z7 = false;
                    if (view != null) {
                    }
                    Rect a62222 = a(this.f8149x);
                    Rect a72222 = a(rect);
                    Rect a82222 = a(rect2);
                    Rect a92222 = a(rect3);
                    Rect a102222 = a(rect4);
                    float f62222 = this.f8148w.density;
                    boolean z92222 = r42;
                    D5 d522222 = new D5(z7, i8, a62222, a72222, a82222, z5, a92222, z6, a102222, z92222, list);
                    it = hashSet.iterator();
                    while (it.hasNext()) {
                    }
                    this.f8145t = z92222;
                }
                r42 = 0;
                z5 = false;
                if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.J9)).booleanValue()) {
                }
                if (i6 == 1) {
                }
                if (r42 != 0) {
                }
                rVar.f75j.getClass();
                SystemClock.elapsedRealtime();
                powerManager.isScreenOn();
                if (view == null) {
                }
                z7 = false;
                if (view != null) {
                }
                Rect a622222 = a(this.f8149x);
                Rect a722222 = a(rect);
                Rect a822222 = a(rect2);
                Rect a922222 = a(rect3);
                Rect a1022222 = a(rect4);
                float f622222 = this.f8148w.density;
                boolean z922222 = r42;
                D5 d5222222 = new D5(z7, i8, a622222, a722222, a822222, z5, a922222, z6, a1022222, z922222, list);
                it = hashSet.iterator();
                while (it.hasNext()) {
                }
                this.f8145t = z922222;
            }
            r42 = 0;
            if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.J9)).booleanValue()) {
            }
            if (i6 == 1) {
            }
            if (r42 != 0) {
            }
            rVar.f75j.getClass();
            SystemClock.elapsedRealtime();
            powerManager.isScreenOn();
            if (view == null) {
            }
            z7 = false;
            if (view != null) {
            }
            Rect a6222222 = a(this.f8149x);
            Rect a7222222 = a(rect);
            Rect a8222222 = a(rect2);
            Rect a9222222 = a(rect3);
            Rect a10222222 = a(rect4);
            float f6222222 = this.f8148w.density;
            boolean z9222222 = r42;
            D5 d52222222 = new D5(z7, i8, a6222222, a7222222, a8222222, z5, a9222222, z6, a10222222, z9222222, list);
            it = hashSet.iterator();
            while (it.hasNext()) {
            }
            this.f8145t = z9222222;
        }
    }

    public final void d() {
        com.google.android.gms.ads.internal.util.J.f6997l.post(new G4(4, this));
    }

    public final void e(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.f8141p = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.f8140o == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            zzaxu zzaxuVar = new zzaxu(this);
            this.f8140o = zzaxuVar;
            Context context = this.f8136k;
            com.google.android.gms.ads.internal.util.B b2 = A1.r.f67A.f89x;
            synchronized (b2) {
                if (b2.f6955d) {
                    b2.f6953b.put(zzaxuVar, intentFilter);
                } else {
                    AbstractC1293u7.a(context);
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Y9)).booleanValue() && Build.VERSION.SDK_INT >= 33) {
                        androidx.appcompat.app.p.n(context, zzaxuVar, intentFilter);
                    } else {
                        context.registerReceiver(zzaxuVar, intentFilter);
                    }
                }
            }
        }
        Application application = this.f8137l;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.f8143r);
            } catch (Exception unused) {
                E1.k.f();
            }
        }
    }

    public final void f(View view) {
        try {
            WeakReference weakReference = this.f8141p;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.f8141p = null;
            }
        } catch (Exception unused) {
            E1.k.f();
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception unused2) {
            E1.k.f();
        }
        BroadcastReceiver broadcastReceiver = this.f8140o;
        if (broadcastReceiver != null) {
            try {
                A1.r.f67A.f89x.b(this.f8136k, broadcastReceiver);
            } catch (IllegalStateException unused3) {
                E1.k.f();
            } catch (Exception e) {
                A1.r.f67A.g.i("ActiveViewUnit.stopScreenStatusMonitoring", e);
            }
            this.f8140o = null;
        }
        Application application = this.f8137l;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.f8143r);
            } catch (Exception unused4) {
                E1.k.f();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        b(activity, 0);
        c(3);
        d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        c(3);
        d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        b(activity, 4);
        c(3);
        d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        b(activity, 0);
        c(3);
        d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        c(3);
        d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b(activity, 0);
        c(3);
        d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        c(3);
        d();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        c(2);
        d();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        c(1);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f8146u = -1;
        e(view);
        c(3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f8146u = -1;
        c(3);
        d();
        f(view);
    }
}
