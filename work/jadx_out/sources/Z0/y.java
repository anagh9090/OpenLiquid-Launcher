package Z0;

import t1.AbstractC2125d;
import t1.C2123b;
import t1.C2126e;
import t1.InterfaceC2124c;

/* loaded from: classes.dex */
public final class y implements z, InterfaceC2124c {

    /* renamed from: o, reason: collision with root package name */
    public static final C2123b f4326o = AbstractC2125d.a(20, new P2.e(16));

    /* renamed from: k, reason: collision with root package name */
    public final C2126e f4327k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public z f4328l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4329m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f4330n;

    public final synchronized void a() {
        this.f4327k.a();
        if (this.f4329m) {
            this.f4329m = false;
            if (this.f4330n) {
                e();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // t1.InterfaceC2124c
    public final C2126e b() {
        return this.f4327k;
    }

    @Override // Z0.z
    public final int c() {
        return this.f4328l.c();
    }

    @Override // Z0.z
    public final Class d() {
        return this.f4328l.d();
    }

    @Override // Z0.z
    public final synchronized void e() {
        this.f4327k.a();
        this.f4330n = true;
        if (!this.f4329m) {
            this.f4328l.e();
            this.f4328l = null;
            f4326o.c(this);
        }
    }

    @Override // Z0.z
    public final Object get() {
        return this.f4328l.get();
    }
}
