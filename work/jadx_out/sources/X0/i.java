package X0;

import java.security.MessageDigest;
import r.C2044j;

/* loaded from: classes.dex */
public final class i implements f {

    /* renamed from: b, reason: collision with root package name */
    public final s1.c f4043b = new C2044j(0);

    @Override // X0.f
    public final void a(MessageDigest messageDigest) {
        int i6 = 0;
        while (true) {
            s1.c cVar = this.f4043b;
            if (i6 < cVar.f23575m) {
                h hVar = (h) cVar.f(i6);
                Object j6 = this.f4043b.j(i6);
                g gVar = hVar.f4040b;
                if (hVar.f4042d == null) {
                    hVar.f4042d = hVar.f4041c.getBytes(f.f4038a);
                }
                gVar.d(hVar.f4042d, j6, messageDigest);
                i6++;
            } else {
                return;
            }
        }
    }

    public final Object c(h hVar) {
        s1.c cVar = this.f4043b;
        if (cVar.containsKey(hVar)) {
            return cVar.get(hVar);
        }
        return hVar.f4039a;
    }

    @Override // X0.f
    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f4043b.equals(((i) obj).f4043b);
        }
        return false;
    }

    @Override // X0.f
    public final int hashCode() {
        return this.f4043b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f4043b + '}';
    }
}
