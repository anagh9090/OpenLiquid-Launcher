package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class S4 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: l, reason: collision with root package name */
    public final Application f10085l;

    /* renamed from: m, reason: collision with root package name */
    public final WeakReference f10086m;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10084k = 1;

    /* renamed from: n, reason: collision with root package name */
    public boolean f10087n = false;

    public S4(Application application, ViewOnAttachStateChangeListenerC0460b5 viewOnAttachStateChangeListenerC0460b5) {
        this.f10086m = new WeakReference(viewOnAttachStateChangeListenerC0460b5);
        this.f10085l = application;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f10084k) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityCreated(activity, bundle);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityCreated(activity, bundle);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused2) {
                    E1.k.f();
                    return;
                }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.f10084k) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityDestroyed(activity);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityDestroyed(activity);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused2) {
                    E1.k.f();
                    return;
                }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.f10084k) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityPaused(activity);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityPaused(activity);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused2) {
                    E1.k.f();
                    return;
                }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.f10084k) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityResumed(activity);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityResumed(activity);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused2) {
                    E1.k.f();
                    return;
                }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.f10084k) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivitySaveInstanceState(activity, bundle);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivitySaveInstanceState(activity, bundle);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused2) {
                    E1.k.f();
                    return;
                }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.f10084k) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityStarted(activity);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityStarted(activity);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused2) {
                    E1.k.f();
                    return;
                }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.f10084k) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityStopped(activity);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) this.f10086m.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityStopped(activity);
                    } else if (!this.f10087n) {
                        this.f10085l.unregisterActivityLifecycleCallbacks(this);
                        this.f10087n = true;
                    }
                    return;
                } catch (Exception unused2) {
                    E1.k.f();
                    return;
                }
        }
    }

    public S4(Application application, F5 f52) {
        this.f10086m = new WeakReference(f52);
        this.f10085l = application;
    }
}
