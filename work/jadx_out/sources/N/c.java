package N;

import I4.d;

/* loaded from: classes.dex */
public final class c extends b {

    /* renamed from: c, reason: collision with root package name */
    public final Object f2168c;

    public c(int i6) {
        super(i6);
        this.f2168c = new Object();
    }

    @Override // N.b
    public final Object a() {
        Object a6;
        synchronized (this.f2168c) {
            a6 = super.a();
        }
        return a6;
    }

    @Override // N.b
    public final boolean c(Object obj) {
        boolean c6;
        d.e(obj, "instance");
        synchronized (this.f2168c) {
            c6 = super.c(obj);
        }
        return c6;
    }
}
