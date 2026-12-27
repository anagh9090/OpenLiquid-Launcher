package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: classes.dex */
public class LifecycleService extends Service implements r {

    /* renamed from: k, reason: collision with root package name */
    public final g2.e f6267k = new g2.e(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        I4.d.e(intent, "intent");
        this.f6267k.F(EnumC0209l.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f6267k.F(EnumC0209l.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        EnumC0209l enumC0209l = EnumC0209l.ON_STOP;
        g2.e eVar = this.f6267k;
        eVar.F(enumC0209l);
        eVar.F(EnumC0209l.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i6) {
        this.f6267k.F(EnumC0209l.ON_START);
        super.onStart(intent, i6);
    }

    @Override // androidx.lifecycle.r
    public final t u() {
        return (t) this.f6267k.f21497l;
    }
}
