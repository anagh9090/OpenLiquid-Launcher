package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.gG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0689gG extends AbstractC0777iG implements Comparable {

    /* renamed from: o, reason: collision with root package name */
    public final int f12247o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f12248p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f12249q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f12250r;

    /* renamed from: s, reason: collision with root package name */
    public final int f12251s;

    /* renamed from: t, reason: collision with root package name */
    public final int f12252t;

    /* renamed from: u, reason: collision with root package name */
    public final int f12253u;

    /* renamed from: v, reason: collision with root package name */
    public final int f12254v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f12255w;

    public C0689gG(int i6, C1219se c1219se, int i7, C0601eG c0601eG, int i8, String str) {
        super(i6, c1219se, i7);
        boolean z5;
        boolean z6;
        Iu iu;
        int i9;
        boolean z7;
        boolean z8;
        boolean z9;
        int i10 = 0;
        this.f12248p = Ct.t(i8, false);
        int i11 = this.f12505n.e;
        c0601eG.getClass();
        if (1 != (i11 & 1)) {
            z5 = false;
        } else {
            z5 = true;
        }
        this.f12249q = z5;
        if ((i11 & 2) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f12250r = z6;
        Iu iu2 = c0601eG.g;
        if (iu2.isEmpty()) {
            iu = AbstractC1191ru.o("");
        } else {
            iu = iu2;
        }
        int i12 = 0;
        while (true) {
            if (i12 < iu.f8797n) {
                i9 = C0863kG.b(this.f12505n, (String) iu.get(i12), false);
                if (i9 > 0) {
                    break;
                } else {
                    i12++;
                }
            } else {
                i12 = Integer.MAX_VALUE;
                i9 = 0;
                break;
            }
        }
        this.f12251s = i12;
        this.f12252t = i9;
        int i13 = this.f12505n.f7124f;
        int i14 = c0601eG.f14113h;
        int bitCount = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.f12253u = bitCount;
        if ((this.f12505n.f7124f & 1088) != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.f12255w = z7;
        if (C0863kG.c(str) == null) {
            z8 = true;
        } else {
            z8 = false;
        }
        int b2 = C0863kG.b(this.f12505n, str, z8);
        this.f12254v = b2;
        if (i9 > 0 || ((iu2.isEmpty() && bitCount > 0) || this.f12249q || (this.f12250r && b2 > 0))) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (Ct.t(i8, c0601eG.f12011p) && z9) {
            i10 = 1;
        }
        this.f12247o = i10;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0777iG
    public final int a() {
        return this.f12247o;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0777iG
    public final /* bridge */ /* synthetic */ boolean b(AbstractC0777iG abstractC0777iG) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C0689gG c0689gG) {
        AbstractC0884ku d6 = AbstractC0884ku.f12852a.d(this.f12248p, c0689gG.f12248p);
        Integer valueOf = Integer.valueOf(this.f12251s);
        Integer valueOf2 = Integer.valueOf(c0689gG.f12251s);
        Gu gu = Gu.f8476m;
        AbstractC0884ku c6 = d6.c(valueOf, valueOf2, gu);
        int i6 = this.f12252t;
        AbstractC0884ku b2 = c6.b(i6, c0689gG.f12252t);
        int i7 = this.f12253u;
        AbstractC0884ku d7 = b2.b(i7, c0689gG.f12253u).d(this.f12249q, c0689gG.f12249q);
        Boolean valueOf3 = Boolean.valueOf(this.f12250r);
        Boolean valueOf4 = Boolean.valueOf(c0689gG.f12250r);
        if (i6 == 0) {
            gu = Gu.f8475l;
        }
        AbstractC0884ku b6 = d7.c(valueOf3, valueOf4, gu).b(this.f12254v, c0689gG.f12254v);
        if (i7 == 0) {
            b6 = b6.e(this.f12255w, c0689gG.f12255w);
        }
        return b6.a();
    }
}
