package Z0;

import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class d implements X0.f {

    /* renamed from: b, reason: collision with root package name */
    public final X0.f f4203b;

    /* renamed from: c, reason: collision with root package name */
    public final X0.f f4204c;

    public d(X0.f fVar, X0.f fVar2) {
        this.f4203b = fVar;
        this.f4204c = fVar2;
    }

    @Override // X0.f
    public final void a(MessageDigest messageDigest) {
        this.f4203b.a(messageDigest);
        this.f4204c.a(messageDigest);
    }

    @Override // X0.f
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f4203b.equals(dVar.f4203b) && this.f4204c.equals(dVar.f4204c)) {
                return true;
            }
        }
        return false;
    }

    @Override // X0.f
    public final int hashCode() {
        return this.f4204c.hashCode() + (this.f4203b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f4203b + ", signature=" + this.f4204c + '}';
    }
}
