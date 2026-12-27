package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* loaded from: classes.dex */
public class E extends Fragment {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f6248l = 0;

    /* renamed from: k, reason: collision with root package name */
    public R0.f f6249k;

    /* loaded from: classes.dex */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final D Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            I4.d.e(activity, "activity");
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            I4.d.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            I4.d.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            I4.d.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            I4.d.e(activity, "activity");
            int i6 = E.f6248l;
            C.a(activity, EnumC0209l.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            I4.d.e(activity, "activity");
            int i6 = E.f6248l;
            C.a(activity, EnumC0209l.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            I4.d.e(activity, "activity");
            int i6 = E.f6248l;
            C.a(activity, EnumC0209l.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            I4.d.e(activity, "activity");
            int i6 = E.f6248l;
            C.a(activity, EnumC0209l.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            I4.d.e(activity, "activity");
            int i6 = E.f6248l;
            C.a(activity, EnumC0209l.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            I4.d.e(activity, "activity");
            int i6 = E.f6248l;
            C.a(activity, EnumC0209l.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            I4.d.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            I4.d.e(activity, "activity");
            I4.d.e(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            I4.d.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            I4.d.e(activity, "activity");
        }
    }

    public final void a(EnumC0209l enumC0209l) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            I4.d.d(activity, "activity");
            C.a(activity, enumC0209l);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(EnumC0209l.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(EnumC0209l.ON_DESTROY);
        this.f6249k = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(EnumC0209l.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        R0.f fVar = this.f6249k;
        if (fVar != null) {
            ((B) fVar.f2873l).b();
        }
        a(EnumC0209l.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        R0.f fVar = this.f6249k;
        if (fVar != null) {
            B b2 = (B) fVar.f2873l;
            int i6 = b2.f6237k + 1;
            b2.f6237k = i6;
            if (i6 == 1 && b2.f6240n) {
                b2.f6242p.d(EnumC0209l.ON_START);
                b2.f6240n = false;
            }
        }
        a(EnumC0209l.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(EnumC0209l.ON_STOP);
    }
}
