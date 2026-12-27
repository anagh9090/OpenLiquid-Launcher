package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.b5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0460b5 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {

    /* renamed from: w, reason: collision with root package name */
    public static final Handler f11423w = new Handler(Looper.getMainLooper());

    /* renamed from: k, reason: collision with root package name */
    public final Context f11424k;

    /* renamed from: l, reason: collision with root package name */
    public final Application f11425l;

    /* renamed from: m, reason: collision with root package name */
    public final PowerManager f11426m;

    /* renamed from: n, reason: collision with root package name */
    public final KeyguardManager f11427n;

    /* renamed from: o, reason: collision with root package name */
    public BroadcastReceiver f11428o;

    /* renamed from: p, reason: collision with root package name */
    public final zzavi f11429p;

    /* renamed from: q, reason: collision with root package name */
    public WeakReference f11430q;

    /* renamed from: r, reason: collision with root package name */
    public WeakReference f11431r;

    /* renamed from: s, reason: collision with root package name */
    public final S4 f11432s;

    /* renamed from: t, reason: collision with root package name */
    public byte f11433t = -1;

    /* renamed from: u, reason: collision with root package name */
    public int f11434u = -1;

    /* renamed from: v, reason: collision with root package name */
    public long f11435v = -3;

    public ViewOnAttachStateChangeListenerC0460b5(Context context, zzavi zzaviVar) {
        Context applicationContext = context.getApplicationContext();
        this.f11424k = applicationContext;
        this.f11429p = zzaviVar;
        this.f11426m = (PowerManager) applicationContext.getSystemService("power");
        this.f11427n = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            Application application = (Application) applicationContext;
            this.f11425l = application;
            this.f11432s = new S4(application, this);
        }
        a(null);
    }

    public final void a(View view) {
        View view2;
        long j6;
        WeakReference weakReference = this.f11431r;
        if (weakReference != null) {
            view2 = (View) weakReference.get();
        } else {
            view2 = null;
        }
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            e(view2);
        }
        this.f11431r = new WeakReference(view);
        if (view != null) {
            if (view.getWindowToken() != null || view.getWindowVisibility() != 8) {
                d(view);
            }
            view.addOnAttachStateChangeListener(this);
            j6 = -2;
        } else {
            j6 = -3;
        }
        this.f11435v = j6;
    }

    public final void b(Activity activity, int i6) {
        Window window;
        View view;
        if (this.f11431r != null && (window = activity.getWindow()) != null) {
            View peekDecorView = window.peekDecorView();
            WeakReference weakReference = this.f11431r;
            if (weakReference != null) {
                view = (View) weakReference.get();
            } else {
                view = null;
            }
            if (view != null && peekDecorView != null && view.getRootView() == peekDecorView.getRootView()) {
                this.f11434u = i6;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0084, code lost:
    
        if ((r2.flags & 524288) != 0) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        View view;
        int i6;
        long j6;
        Activity activity;
        WeakReference weakReference = this.f11431r;
        if (weakReference != null) {
            WindowManager.LayoutParams layoutParams = null;
            if (weakReference != null) {
                view = (View) weakReference.get();
            } else {
                view = null;
            }
            if (view == null) {
                this.f11435v = -3L;
                this.f11433t = (byte) -1;
                return;
            }
            if (view.getVisibility() != 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            if (!view.isShown()) {
                i6 |= 2;
            }
            PowerManager powerManager = this.f11426m;
            if (powerManager != null && !powerManager.isScreenOn()) {
                i6 |= 4;
            }
            if (!this.f11429p.f16013a) {
                KeyguardManager keyguardManager = this.f11427n;
                if (keyguardManager != null && keyguardManager.inKeyguardRestrictedInputMode()) {
                    char[] cArr = Z4.f11109a;
                    View rootView = view.getRootView();
                    if (rootView == null) {
                        rootView = view;
                    }
                    Context context = rootView.getContext();
                    for (int i7 = 0; (context instanceof ContextWrapper) && i7 < 10; i7++) {
                        if (context instanceof Activity) {
                            activity = (Activity) context;
                            break;
                        }
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                    activity = null;
                    if (activity != null) {
                        Window window = activity.getWindow();
                        if (window != null) {
                            layoutParams = window.getAttributes();
                        }
                        if (layoutParams != null) {
                        }
                    }
                }
                i6 |= 8;
            }
            if (!view.getGlobalVisibleRect(new Rect())) {
                i6 |= 16;
            }
            if (!view.getLocalVisibleRect(new Rect())) {
                i6 |= 32;
            }
            int windowVisibility = view.getWindowVisibility();
            int i8 = this.f11434u;
            if (i8 != -1) {
                windowVisibility = i8;
            }
            if (windowVisibility != 0) {
                i6 |= 64;
            }
            if (this.f11433t != i6) {
                this.f11433t = (byte) i6;
                if (i6 == 0) {
                    j6 = SystemClock.elapsedRealtime();
                } else {
                    j6 = (-3) - i6;
                }
                this.f11435v = j6;
            }
        }
    }

    public final void d(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.f11430q = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.f11428o == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            zzavv zzavvVar = new zzavv(this);
            this.f11428o = zzavvVar;
            this.f11424k.registerReceiver(zzavvVar, intentFilter);
        }
        Application application = this.f11425l;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.f11432s);
            } catch (Exception unused) {
            }
        }
    }

    public final void e(View view) {
        try {
            WeakReference weakReference = this.f11430q;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.f11430q = null;
            }
        } catch (Exception unused) {
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception unused2) {
        }
        BroadcastReceiver broadcastReceiver = this.f11428o;
        if (broadcastReceiver != null) {
            try {
                this.f11424k.unregisterReceiver(broadcastReceiver);
            } catch (Exception unused3) {
            }
            this.f11428o = null;
        }
        Application application = this.f11425l;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.f11432s);
            } catch (Exception unused4) {
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        b(activity, 0);
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        b(activity, 4);
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        b(activity, 0);
        c();
        f11423w.post(new G4(2, this));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b(activity, 0);
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        c();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        c();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        c();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f11434u = -1;
        d(view);
        c();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f11434u = -1;
        c();
        f11423w.post(new G4(2, this));
        e(view);
    }
}
