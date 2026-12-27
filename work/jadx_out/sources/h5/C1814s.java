package h5;

import java.io.IOException;
import java.util.logging.Logger;

/* renamed from: h5.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1814s extends T4.J {

    /* renamed from: l, reason: collision with root package name */
    public final T4.J f21797l;

    /* renamed from: m, reason: collision with root package name */
    public final d5.q f21798m;

    /* renamed from: n, reason: collision with root package name */
    public IOException f21799n;

    public C1814s(T4.J j6) {
        this.f21797l = j6;
        r rVar = new r(this, j6.g());
        Logger logger = d5.n.f21236a;
        this.f21798m = new d5.q(rVar);
    }

    @Override // T4.J
    public final long a() {
        return this.f21797l.a();
    }

    @Override // T4.J
    public final T4.t c() {
        return this.f21797l.c();
    }

    @Override // T4.J, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f21797l.close();
    }

    @Override // T4.J
    public final d5.h g() {
        return this.f21798m;
    }
}
