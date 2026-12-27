package com.google.android.gms.internal.ads;

import java.io.StringReader;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: com.google.android.gms.internal.ads.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1462y0 implements F {

    /* renamed from: b, reason: collision with root package name */
    public H f15480b;

    /* renamed from: c, reason: collision with root package name */
    public int f15481c;

    /* renamed from: d, reason: collision with root package name */
    public int f15482d;
    public int e;
    public V0 g;

    /* renamed from: h, reason: collision with root package name */
    public B f15484h;

    /* renamed from: i, reason: collision with root package name */
    public A1.e f15485i;

    /* renamed from: j, reason: collision with root package name */
    public B1 f15486j;

    /* renamed from: a, reason: collision with root package name */
    public final C0660fo f15479a = new C0660fo(6);

    /* renamed from: f, reason: collision with root package name */
    public long f15483f = -1;

    public final int a(B b2) {
        C0660fo c0660fo = this.f15479a;
        c0660fo.f(2);
        b2.D(c0660fo.f12171a, 0, 2, false);
        return c0660fo.y();
    }

    public final void b() {
        H h6 = this.f15480b;
        h6.getClass();
        h6.q();
        this.f15480b.t(new M(-9223372036854775807L, 0L));
        this.f15481c = 6;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        if (j6 == 0) {
            this.f15481c = 0;
            this.f15486j = null;
        } else if (this.f15481c == 5) {
            B1 b12 = this.f15486j;
            b12.getClass();
            b12.e(j6, j7);
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x0198, code lost:
    
        if (r2 == r17) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:152:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0235  */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(G g, J j6) {
        String F4;
        long j7;
        A1.e eVar;
        Iu iu;
        int i6;
        int i7;
        long j8;
        long j9;
        long j10;
        long j11;
        long j12;
        XmlPullParser newPullParser;
        long j13;
        Iu iu2;
        long j14;
        int i8 = this.f15481c;
        C0660fo c0660fo = this.f15479a;
        long j15 = -1;
        if (i8 != 0) {
            if (i8 != 1) {
                long j16 = -9223372036854775807L;
                if (i8 != 2) {
                    if (i8 != 4) {
                        if (i8 != 5) {
                            if (i8 == 6) {
                                return -1;
                            }
                            throw new IllegalStateException();
                        }
                        if (this.f15485i == null || g != this.f15484h) {
                            B b2 = (B) g;
                            this.f15484h = b2;
                            this.f15485i = new A1.e(b2, this.f15483f);
                        }
                        B1 b12 = this.f15486j;
                        b12.getClass();
                        int h6 = b12.h(this.f15485i, j6);
                        if (h6 == 1) {
                            j6.f8804k += this.f15483f;
                        }
                        return h6;
                    }
                    long j17 = ((B) g).f7257n;
                    long j18 = this.f15483f;
                    if (j17 == j18) {
                        B b6 = (B) g;
                        if (!b6.D(c0660fo.f12171a, 0, 1, true)) {
                            b();
                            return 0;
                        }
                        b6.f7259p = 0;
                        if (this.f15486j == null) {
                            this.f15486j = new B1(W1.f10754h, 8);
                        }
                        A1.e eVar2 = new A1.e(b6, this.f15483f);
                        this.f15485i = eVar2;
                        if (this.f15486j.k(eVar2)) {
                            B1 b13 = this.f15486j;
                            long j19 = this.f15483f;
                            H h7 = this.f15480b;
                            h7.getClass();
                            b13.i(new A1.e(j19, h7, 3));
                            V0 v02 = this.g;
                            v02.getClass();
                            H h8 = this.f15480b;
                            h8.getClass();
                            InterfaceC0455b0 r5 = h8.r(1024, 4);
                            S s4 = new S();
                            s4.f10051k = AbstractC0734ha.e("image/jpeg");
                            s4.f10050j = new C1471y9(-9223372036854775807L, v02);
                            r5.c(new A0(s4));
                            this.f15481c = 5;
                            return 0;
                        }
                        b();
                        return 0;
                    }
                    j6.f8804k = j18;
                    return 1;
                }
                if (this.f15482d == 65505) {
                    C0660fo c0660fo2 = new C0660fo(this.e);
                    ((B) g).C(c0660fo2.f12171a, 0, this.e, false);
                    if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(c0660fo2.F()) && (F4 = c0660fo2.F()) != null) {
                        long j20 = ((B) g).f7256m;
                        V0 v03 = null;
                        if (j20 != -1) {
                            try {
                                newPullParser = XmlPullParserFactory.newInstance().newPullParser();
                                try {
                                    newPullParser.setInput(new StringReader(F4));
                                    newPullParser.next();
                                } catch (C1303ua | NumberFormatException | XmlPullParserException unused) {
                                    j7 = j15;
                                }
                            } catch (C1303ua | NumberFormatException | XmlPullParserException unused2) {
                                j7 = -1;
                            }
                            try {
                            } catch (C1303ua | NumberFormatException | XmlPullParserException unused3) {
                                AbstractC0821jb.x("Ignoring unexpected XMP metadata");
                                eVar = null;
                                if (eVar != null) {
                                    j8 = j7;
                                    j9 = j8;
                                    j10 = j9;
                                    j11 = j10;
                                    boolean z5 = false;
                                    while (i7 >= 0) {
                                    }
                                    if (j10 != j7) {
                                        v03 = new V0(j8, j9, eVar.f14l, j10, j11);
                                    }
                                }
                                this.g = v03;
                                if (v03 != null) {
                                }
                                this.f15481c = 0;
                                return 0;
                            }
                            if (L.R(newPullParser, "x:xmpmeta")) {
                                C1104pu c1104pu = AbstractC1191ru.f14031l;
                                Iu iu3 = Iu.f8795o;
                                long j21 = -9223372036854775807L;
                                loop0: while (true) {
                                    newPullParser.next();
                                    if (!L.R(newPullParser, "rdf:Description")) {
                                        if (L.R(newPullParser, "Container:Directory")) {
                                            iu3 = GA.a(newPullParser, "Container", "Item");
                                        } else if (L.R(newPullParser, "GContainer:Directory")) {
                                            iu3 = GA.a(newPullParser, "GContainer", "GContainerItem");
                                        }
                                        j14 = j21;
                                        j7 = j15;
                                    } else {
                                        String[] strArr = GA.f8301p;
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 < 4) {
                                                j7 = j15;
                                                String l2 = L.l(newPullParser, strArr[i9]);
                                                if (l2 != null) {
                                                    if (Integer.parseInt(l2) != 1) {
                                                        break;
                                                    }
                                                    String[] strArr2 = GA.f8302q;
                                                    int i10 = 0;
                                                    while (true) {
                                                        if (i10 >= 4) {
                                                            break;
                                                        }
                                                        String l5 = L.l(newPullParser, strArr2[i10]);
                                                        if (l5 != null) {
                                                            j13 = Long.parseLong(l5);
                                                        } else {
                                                            i10++;
                                                        }
                                                    }
                                                    j13 = j16;
                                                    String[] strArr3 = GA.f8303r;
                                                    int i11 = 0;
                                                    while (true) {
                                                        if (i11 < 2) {
                                                            String l6 = L.l(newPullParser, strArr3[i11]);
                                                            if (l6 != null) {
                                                                iu2 = AbstractC1191ru.p(new C1506z0(0L, 0L, "image/jpeg"), new C1506z0(Long.parseLong(l6), 0L, "video/mp4"));
                                                                break;
                                                            }
                                                            i11++;
                                                        } else {
                                                            iu2 = Iu.f8795o;
                                                            break;
                                                        }
                                                    }
                                                    j14 = j13;
                                                    iu3 = iu2;
                                                } else {
                                                    i9++;
                                                    j15 = j7;
                                                    j16 = -9223372036854775807L;
                                                }
                                            } else {
                                                j7 = j15;
                                                break loop0;
                                            }
                                        }
                                    }
                                    long j22 = j14;
                                    if (L.L(newPullParser, "x:xmpmeta")) {
                                        if (!iu3.isEmpty()) {
                                            eVar = new A1.e(j22, iu3, 1);
                                        }
                                    } else {
                                        long j23 = j7;
                                        j21 = j22;
                                        j15 = j23;
                                        j16 = -9223372036854775807L;
                                    }
                                }
                                eVar = null;
                                if (eVar != null && (i6 = (iu = (Iu) eVar.f15m).f8797n) >= 2) {
                                    j8 = j7;
                                    j9 = j8;
                                    j10 = j9;
                                    j11 = j10;
                                    boolean z52 = false;
                                    for (i7 = i6 - 1; i7 >= 0; i7--) {
                                        C1506z0 c1506z0 = (C1506z0) iu.get(i7);
                                        z52 |= "video/mp4".equals(c1506z0.f15683a);
                                        if (i7 == 0) {
                                            j20 -= c1506z0.f15685c;
                                            j12 = 0;
                                        } else {
                                            j12 = j20 - c1506z0.f15684b;
                                        }
                                        long j24 = j20;
                                        j20 = j12;
                                        if (z52 && j20 != j24) {
                                            j11 = j24 - j20;
                                            j10 = j20;
                                            z52 = false;
                                        }
                                        if (i7 == 0) {
                                            j9 = j24;
                                        }
                                        if (i7 == 0) {
                                            j8 = j20;
                                        }
                                    }
                                    if (j10 != j7 && j11 != j7 && j8 != j7 && j9 != j7) {
                                        v03 = new V0(j8, j9, eVar.f14l, j10, j11);
                                    }
                                }
                            } else {
                                throw C1303ua.a(null, "Couldn't find xmp metadata");
                            }
                        }
                        this.g = v03;
                        if (v03 != null) {
                            this.f15483f = v03.f10496n;
                        }
                    }
                } else {
                    ((B) g).h(this.e);
                }
                this.f15481c = 0;
                return 0;
            }
            c0660fo.f(2);
            ((B) g).C(c0660fo.f12171a, 0, 2, false);
            this.e = c0660fo.y() - 2;
            this.f15481c = 2;
            return 0;
        }
        c0660fo.f(2);
        ((B) g).C(c0660fo.f12171a, 0, 2, false);
        int y5 = c0660fo.y();
        this.f15482d = y5;
        if (y5 == 65498) {
            if (this.f15483f != -1) {
                this.f15481c = 4;
                return 0;
            }
            b();
            return 0;
        }
        if ((y5 < 65488 || y5 > 65497) && y5 != 65281) {
            this.f15481c = 1;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        this.f15480b = h6;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return Iu.f8795o;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        B b2 = (B) g;
        if (a(b2) == 65496) {
            int a6 = a(b2);
            this.f15482d = a6;
            C0660fo c0660fo = this.f15479a;
            if (a6 == 65504) {
                c0660fo.f(2);
                B b6 = (B) g;
                b6.D(c0660fo.f12171a, 0, 2, false);
                b6.g(c0660fo.y() - 2, false);
                a6 = a(b2);
                this.f15482d = a6;
            }
            if (a6 == 65505) {
                B b7 = (B) g;
                b7.g(2, false);
                c0660fo.f(6);
                b7.D(c0660fo.f12171a, 0, 6, false);
                if (c0660fo.C() == 1165519206 && c0660fo.y() == 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
