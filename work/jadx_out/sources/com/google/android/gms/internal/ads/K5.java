package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class K5 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: k, reason: collision with root package name */
    public Activity f9031k;

    /* renamed from: l, reason: collision with root package name */
    public Application f9032l;

    /* renamed from: r, reason: collision with root package name */
    public G4 f9038r;

    /* renamed from: t, reason: collision with root package name */
    public long f9040t;

    /* renamed from: m, reason: collision with root package name */
    public final Object f9033m = new Object();

    /* renamed from: n, reason: collision with root package name */
    public boolean f9034n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f9035o = false;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f9036p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f9037q = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public boolean f9039s = false;

    public final void a(L5 l5) {
        synchronized (this.f9033m) {
            this.f9036p.add(l5);
        }
    }

    public final void b(L5 l5) {
        synchronized (this.f9033m) {
            this.f9036p.remove(l5);
        }
    }

    public final void c(Activity activity) {
        synchronized (this.f9033m) {
            try {
                if (!activity.getClass().getName().startsWith("com.google.android.gms.ads")) {
                    this.f9031k = activity;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        synchronized (this.f9033m) {
            try {
                Activity activity2 = this.f9031k;
                if (activity2 == null) {
                    return;
                }
                if (activity2.equals(activity)) {
                    this.f9031k = null;
                }
                ArrayList arrayList = this.f9037q;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    if (obj == null) {
                        try {
                            throw null;
                            break;
                        } catch (Exception e) {
                            A1.r.f67A.g.i("AppActivityTracker.ActivityListener.onActivityDestroyed", e);
                            E1.k.f();
                        }
                    } else {
                        throw new ClassCastException();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        c(activity);
        synchronized (this.f9033m) {
            ArrayList arrayList = this.f9037q;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                if (obj == null) {
                    try {
                        throw null;
                        break;
                    } catch (Exception e) {
                        A1.r.f67A.g.i("AppActivityTracker.ActivityListener.onActivityPaused", e);
                        E1.k.f();
                    }
                } else {
                    throw new ClassCastException();
                }
            }
        }
        this.f9035o = true;
        G4 g42 = this.f9038r;
        if (g42 != null) {
            com.google.android.gms.ads.internal.util.J.f6997l.removeCallbacks(g42);
        }
        com.google.android.gms.ads.internal.util.F f6 = com.google.android.gms.ads.internal.util.J.f6997l;
        G4 g43 = new G4(5, this);
        this.f9038r = g43;
        f6.postDelayed(g43, this.f9040t);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        c(activity);
        int i6 = 0;
        this.f9035o = false;
        boolean z5 = this.f9034n;
        this.f9034n = true;
        G4 g42 = this.f9038r;
        if (g42 != null) {
            com.google.android.gms.ads.internal.util.J.f6997l.removeCallbacks(g42);
        }
        synchronized (this.f9033m) {
            ArrayList arrayList = this.f9037q;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                if (obj == null) {
                    try {
                        throw null;
                        break;
                    } catch (Exception e) {
                        A1.r.f67A.g.i("AppActivityTracker.ActivityListener.onActivityResumed", e);
                        E1.k.f();
                    }
                } else {
                    throw new ClassCastException();
                }
            }
            if (!z5) {
                ArrayList arrayList2 = this.f9036p;
                int size2 = arrayList2.size();
                while (i6 < size2) {
                    Object obj2 = arrayList2.get(i6);
                    i6++;
                    try {
                        ((L5) obj2).w(true);
                    } catch (Exception unused) {
                        E1.k.f();
                    }
                }
            } else {
                E1.k.d("App is still foreground.");
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        c(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
