package t;

/* loaded from: classes.dex */
public final class e extends c2.a {
    @Override // c2.a
    public final void W(f fVar, f fVar2) {
        fVar.f24085b = fVar2;
    }

    @Override // c2.a
    public final void X(f fVar, Thread thread) {
        fVar.f24084a = thread;
    }

    @Override // c2.a
    public final boolean e(g gVar, c cVar, c cVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f24091l == cVar) {
                    gVar.f24091l = cVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // c2.a
    public final boolean f(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f24090k == obj) {
                    gVar.f24090k = obj2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // c2.a
    public final boolean g(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f24092m == fVar) {
                    gVar.f24092m = fVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
