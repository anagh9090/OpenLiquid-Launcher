package T4;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class z extends R0.c {

    /* renamed from: m, reason: collision with root package name */
    public final m2.h f3529m;

    /* renamed from: n, reason: collision with root package name */
    public volatile AtomicInteger f3530n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ A f3531o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(A a6, m2.h hVar) {
        super("OkHttp %s", new Object[]{a6.f3314m.f3316a.k()});
        this.f3531o = a6;
        this.f3530n = new AtomicInteger(0);
        this.f3529m = hVar;
    }

    @Override // R0.c
    public final void b() {
        m2.h hVar = this.f3529m;
        A a6 = this.f3531o;
        W4.k kVar = a6.f3313l;
        x xVar = a6.f3312k;
        kVar.e.i();
        boolean z5 = false;
        try {
            try {
                try {
                    hVar.Y(a6.d());
                    xVar.f3505k.g(this);
                } catch (IOException e) {
                    e = e;
                    z5 = true;
                    if (z5) {
                        a5.j.f4708a.m(4, "Callback failure for " + a6.e(), e);
                    } else {
                        hVar.o(e);
                    }
                    xVar.f3505k.g(this);
                } catch (Throwable th) {
                    th = th;
                    z5 = true;
                    a6.f3313l.a();
                    if (!z5) {
                        IOException iOException = new IOException("canceled due to " + th);
                        iOException.addSuppressed(th);
                        hVar.o(iOException);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                xVar.f3505k.g(this);
                throw th2;
            }
        } catch (IOException e4) {
            e = e4;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
