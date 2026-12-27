package d5;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class k extends x {
    public x e;

    public k(x xVar) {
        if (xVar != null) {
            this.e = xVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // d5.x
    public final x a() {
        return this.e.a();
    }

    @Override // d5.x
    public final x b() {
        return this.e.b();
    }

    @Override // d5.x
    public final long c() {
        return this.e.c();
    }

    @Override // d5.x
    public final x d(long j6) {
        return this.e.d(j6);
    }

    @Override // d5.x
    public final boolean e() {
        return this.e.e();
    }

    @Override // d5.x
    public final void f() {
        this.e.f();
    }

    @Override // d5.x
    public final x g(long j6) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return this.e.g(j6);
    }
}
