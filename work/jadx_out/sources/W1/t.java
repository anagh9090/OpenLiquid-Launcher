package W1;

import android.os.Bundle;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f3921a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3922b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC0140e f3923c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3924d;
    public final Bundle e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC0140e f3925f;

    public t(AbstractC0140e abstractC0140e, int i6, Bundle bundle) {
        this.f3925f = abstractC0140e;
        Boolean bool = Boolean.TRUE;
        this.f3923c = abstractC0140e;
        this.f3921a = bool;
        this.f3922b = false;
        this.f3924d = i6;
        this.e = bundle;
    }

    public abstract void a(T1.b bVar);

    public abstract boolean b();

    public final void c() {
        synchronized (this) {
            this.f3921a = null;
        }
    }

    public final void d() {
        c();
        synchronized (this.f3923c.f3850l) {
            this.f3923c.f3850l.remove(this);
        }
    }
}
