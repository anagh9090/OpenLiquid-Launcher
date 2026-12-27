package Z0;

import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class r implements X0.f {

    /* renamed from: b, reason: collision with root package name */
    public final Object f4300b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4301c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4302d;
    public final Class e;

    /* renamed from: f, reason: collision with root package name */
    public final Class f4303f;
    public final X0.f g;

    /* renamed from: h, reason: collision with root package name */
    public final s1.c f4304h;

    /* renamed from: i, reason: collision with root package name */
    public final X0.i f4305i;

    /* renamed from: j, reason: collision with root package name */
    public int f4306j;

    public r(Object obj, X0.f fVar, int i6, int i7, s1.c cVar, Class cls, Class cls2, X0.i iVar) {
        s1.f.c(obj, "Argument must not be null");
        this.f4300b = obj;
        this.g = fVar;
        this.f4301c = i6;
        this.f4302d = i7;
        s1.f.c(cVar, "Argument must not be null");
        this.f4304h = cVar;
        s1.f.c(cls, "Resource class must not be null");
        this.e = cls;
        s1.f.c(cls2, "Transcode class must not be null");
        this.f4303f = cls2;
        s1.f.c(iVar, "Argument must not be null");
        this.f4305i = iVar;
    }

    @Override // X0.f
    public final void a(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // X0.f
    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f4300b.equals(rVar.f4300b) && this.g.equals(rVar.g) && this.f4302d == rVar.f4302d && this.f4301c == rVar.f4301c && this.f4304h.equals(rVar.f4304h) && this.e.equals(rVar.e) && this.f4303f.equals(rVar.f4303f) && this.f4305i.equals(rVar.f4305i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X0.f
    public final int hashCode() {
        if (this.f4306j == 0) {
            int hashCode = this.f4300b.hashCode();
            this.f4306j = hashCode;
            int hashCode2 = ((((this.g.hashCode() + (hashCode * 31)) * 31) + this.f4301c) * 31) + this.f4302d;
            this.f4306j = hashCode2;
            int hashCode3 = this.f4304h.hashCode() + (hashCode2 * 31);
            this.f4306j = hashCode3;
            int hashCode4 = this.e.hashCode() + (hashCode3 * 31);
            this.f4306j = hashCode4;
            int hashCode5 = this.f4303f.hashCode() + (hashCode4 * 31);
            this.f4306j = hashCode5;
            this.f4306j = this.f4305i.f4043b.hashCode() + (hashCode5 * 31);
        }
        return this.f4306j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f4300b + ", width=" + this.f4301c + ", height=" + this.f4302d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f4303f + ", signature=" + this.g + ", hashCode=" + this.f4306j + ", transformations=" + this.f4304h + ", options=" + this.f4305i + '}';
    }
}
