package S0;

/* loaded from: classes.dex */
public final class g extends com.bumptech.glide.e {
    @Override // com.bumptech.glide.e
    public final void O(h hVar, h hVar2) {
        hVar.f3035b = hVar2;
    }

    @Override // com.bumptech.glide.e
    public final void P(h hVar, Thread thread) {
        hVar.f3034a = thread;
    }

    @Override // com.bumptech.glide.e
    public final boolean b(i iVar, d dVar, d dVar2) {
        synchronized (iVar) {
            try {
                if (iVar.f3041l == dVar) {
                    iVar.f3041l = dVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.e
    public final boolean c(i iVar, Object obj, Object obj2) {
        synchronized (iVar) {
            try {
                if (iVar.f3040k == obj) {
                    iVar.f3040k = obj2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.e
    public final boolean d(i iVar, h hVar, h hVar2) {
        synchronized (iVar) {
            try {
                if (iVar.f3042m == hVar) {
                    iVar.f3042m = hVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
