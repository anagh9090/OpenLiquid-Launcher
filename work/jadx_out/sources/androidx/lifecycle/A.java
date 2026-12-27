package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* loaded from: classes.dex */
public final class A extends AbstractC0203f {
    final /* synthetic */ B this$0;

    /* loaded from: classes.dex */
    public static final class a extends AbstractC0203f {
        final /* synthetic */ B this$0;

        public a(B b2) {
            this.this$0 = b2;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            I4.d.e(activity, "activity");
            this.this$0.b();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            I4.d.e(activity, "activity");
            B b2 = this.this$0;
            int i6 = b2.f6237k + 1;
            b2.f6237k = i6;
            if (i6 == 1 && b2.f6240n) {
                b2.f6242p.d(EnumC0209l.ON_START);
                b2.f6240n = false;
            }
        }
    }

    public A(B b2) {
        this.this$0 = b2;
    }

    @Override // androidx.lifecycle.AbstractC0203f, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        I4.d.e(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i6 = E.f6248l;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            I4.d.c(findFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((E) findFragmentByTag).f6249k = this.this$0.f6244r;
        }
    }

    @Override // androidx.lifecycle.AbstractC0203f, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        I4.d.e(activity, "activity");
        B b2 = this.this$0;
        int i6 = b2.f6238l - 1;
        b2.f6238l = i6;
        if (i6 == 0) {
            Handler handler = b2.f6241o;
            I4.d.b(handler);
            handler.postDelayed(b2.f6243q, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        I4.d.e(activity, "activity");
        z.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0203f, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        I4.d.e(activity, "activity");
        B b2 = this.this$0;
        int i6 = b2.f6237k - 1;
        b2.f6237k = i6;
        if (i6 == 0 && b2.f6239m) {
            b2.f6242p.d(EnumC0209l.ON_STOP);
            b2.f6240n = true;
        }
    }
}
