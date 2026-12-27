package D;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class f implements Application.ActivityLifecycleCallbacks {

    /* renamed from: k, reason: collision with root package name */
    public Object f765k;

    /* renamed from: l, reason: collision with root package name */
    public Activity f766l;

    /* renamed from: m, reason: collision with root package name */
    public final int f767m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f768n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f769o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f770p = false;

    public f(Activity activity) {
        this.f766l = activity;
        this.f767m = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f766l == activity) {
            this.f766l = null;
            this.f769o = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (this.f769o && !this.f770p && !this.f768n) {
            Object obj = this.f765k;
            try {
                Object obj2 = g.f773c.get(activity);
                if (obj2 == obj && activity.hashCode() == this.f767m) {
                    g.g.postAtFrontOfQueue(new A1.d(4, g.f772b.get(activity), obj2));
                    this.f770p = true;
                    this.f765k = null;
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f766l == activity) {
            this.f768n = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
