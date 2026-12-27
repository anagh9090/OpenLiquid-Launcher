package s0;

import androidx.lifecycle.G;
import java.util.concurrent.atomic.AtomicBoolean;
import x0.C2230j;

/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public final m f23972a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f23973b;

    /* renamed from: c, reason: collision with root package name */
    public final v4.e f23974c;

    public p(m mVar) {
        I4.d.e(mVar, "database");
        this.f23972a = mVar;
        this.f23973b = new AtomicBoolean(false);
        this.f23974c = new v4.e(new G(1, this));
    }

    public final C2230j a() {
        m mVar = this.f23972a;
        mVar.a();
        if (this.f23973b.compareAndSet(false, true)) {
            return (C2230j) this.f23974c.a();
        }
        String b2 = b();
        mVar.getClass();
        mVar.a();
        mVar.b();
        return mVar.g().v().g(b2);
    }

    public abstract String b();

    public final void c(C2230j c2230j) {
        I4.d.e(c2230j, "statement");
        if (c2230j == ((C2230j) this.f23974c.a())) {
            this.f23973b.set(false);
        }
    }
}
