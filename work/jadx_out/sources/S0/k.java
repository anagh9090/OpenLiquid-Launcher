package S0;

/* loaded from: classes.dex */
public final class k extends i {
    public final boolean j(Object obj) {
        if (obj == null) {
            obj = i.f3039q;
        }
        if (i.f3038p.c(this, null, obj)) {
            i.c(this);
            return true;
        }
        return false;
    }

    public final boolean k(Throwable th) {
        if (i.f3038p.c(this, null, new c(th))) {
            i.c(this);
            return true;
        }
        return false;
    }

    public final boolean l(W2.a aVar) {
        c cVar;
        aVar.getClass();
        Object obj = this.f3040k;
        if (obj == null) {
            if (aVar.isDone()) {
                if (i.f3038p.c(this, null, i.f(aVar))) {
                    i.c(this);
                    return true;
                }
                return false;
            }
            f fVar = new f(this, aVar);
            if (i.f3038p.c(this, null, fVar)) {
                try {
                    aVar.a(fVar, j.f3043k);
                    return true;
                } catch (Throwable th) {
                    try {
                        cVar = new c(th);
                    } catch (Throwable unused) {
                        cVar = c.f3022b;
                    }
                    i.f3038p.c(this, fVar, cVar);
                    return true;
                }
            }
            obj = this.f3040k;
        }
        if (obj instanceof a) {
            aVar.cancel(((a) obj).f3019a);
        }
        return false;
    }
}
