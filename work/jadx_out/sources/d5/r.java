package d5;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f21246a;

    /* renamed from: b, reason: collision with root package name */
    public int f21247b;

    /* renamed from: c, reason: collision with root package name */
    public int f21248c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f21249d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public r f21250f;
    public r g;

    public r() {
        this.f21246a = new byte[8192];
        this.e = true;
        this.f21249d = false;
    }

    public final r a() {
        r rVar;
        r rVar2 = this.f21250f;
        if (rVar2 != this) {
            rVar = rVar2;
        } else {
            rVar = null;
        }
        r rVar3 = this.g;
        rVar3.f21250f = rVar2;
        this.f21250f.g = rVar3;
        this.f21250f = null;
        this.g = null;
        return rVar;
    }

    public final void b(r rVar) {
        rVar.g = this;
        rVar.f21250f = this.f21250f;
        this.f21250f.g = rVar;
        this.f21250f = rVar;
    }

    public final r c() {
        this.f21249d = true;
        return new r(this.f21246a, this.f21247b, this.f21248c);
    }

    public final void d(r rVar, int i6) {
        if (rVar.e) {
            int i7 = rVar.f21248c;
            int i8 = i7 + i6;
            byte[] bArr = rVar.f21246a;
            if (i8 > 8192) {
                if (!rVar.f21249d) {
                    int i9 = rVar.f21247b;
                    if (i8 - i9 <= 8192) {
                        System.arraycopy(bArr, i9, bArr, 0, i7 - i9);
                        rVar.f21248c -= rVar.f21247b;
                        rVar.f21247b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f21246a, this.f21247b, bArr, rVar.f21248c, i6);
            rVar.f21248c += i6;
            this.f21247b += i6;
            return;
        }
        throw new IllegalArgumentException();
    }

    public r(byte[] bArr, int i6, int i7) {
        this.f21246a = bArr;
        this.f21247b = i6;
        this.f21248c = i7;
        this.f21249d = true;
        this.e = false;
    }
}
