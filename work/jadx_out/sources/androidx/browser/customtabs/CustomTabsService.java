package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import p.BinderC1997e;
import r.C2044j;

/* loaded from: classes.dex */
public abstract class CustomTabsService extends Service {

    /* renamed from: k, reason: collision with root package name */
    public final C2044j f5297k = new C2044j(0);

    /* renamed from: l, reason: collision with root package name */
    public final BinderC1997e f5298l = new BinderC1997e(this);

    public abstract Bundle a();

    public abstract boolean b();

    public abstract boolean c();

    public abstract int d();

    public abstract boolean e();

    public abstract boolean f();

    public abstract boolean g();

    public abstract boolean h();

    public abstract boolean i();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f5298l;
    }
}
