package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import z0.C2264a;
import z0.InterfaceC2265b;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC2265b {
    @Override // z0.InterfaceC2265b
    public final List a() {
        return w4.p.f24945k;
    }

    @Override // z0.InterfaceC2265b
    public final Object b(Context context) {
        I4.d.e(context, "context");
        C2264a c6 = C2264a.c(context);
        I4.d.d(c6, "getInstance(context)");
        if (c6.f25149b.contains(ProcessLifecycleInitializer.class)) {
            if (!o.f6288a.getAndSet(true)) {
                Context applicationContext = context.getApplicationContext();
                I4.d.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
                ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0211n());
            }
            B b2 = B.f6236s;
            b2.getClass();
            b2.f6241o = new Handler();
            b2.f6242p.d(EnumC0209l.ON_CREATE);
            Context applicationContext2 = context.getApplicationContext();
            I4.d.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(new A(b2));
            return b2;
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
    }
}
