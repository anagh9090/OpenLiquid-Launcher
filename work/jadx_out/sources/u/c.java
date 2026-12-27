package u;

import java.util.ArrayList;
import java.util.Arrays;
import t1.C2123b;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: q, reason: collision with root package name */
    public static boolean f24208q = false;

    /* renamed from: d, reason: collision with root package name */
    public final e f24212d;

    /* renamed from: m, reason: collision with root package name */
    public final C2123b f24219m;

    /* renamed from: p, reason: collision with root package name */
    public C2144b f24222p;

    /* renamed from: a, reason: collision with root package name */
    public int f24209a = 1000;

    /* renamed from: b, reason: collision with root package name */
    public boolean f24210b = false;

    /* renamed from: c, reason: collision with root package name */
    public int f24211c = 0;
    public int e = 32;

    /* renamed from: f, reason: collision with root package name */
    public int f24213f = 32;

    /* renamed from: h, reason: collision with root package name */
    public boolean f24214h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean[] f24215i = new boolean[32];

    /* renamed from: j, reason: collision with root package name */
    public int f24216j = 1;

    /* renamed from: k, reason: collision with root package name */
    public int f24217k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f24218l = 32;

    /* renamed from: n, reason: collision with root package name */
    public g[] f24220n = new g[1000];

    /* renamed from: o, reason: collision with root package name */
    public int f24221o = 0;
    public C2144b[] g = new C2144b[32];

    /* JADX WARN: Type inference failed for: r0v3, types: [t1.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [u.b, u.e] */
    public c() {
        s();
        ?? obj = new Object();
        obj.f24102a = new N.b();
        obj.f24103b = new N.b();
        obj.f24104c = new g[32];
        this.f24219m = obj;
        ?? c2144b = new C2144b(obj);
        c2144b.f24223f = new g[128];
        c2144b.g = new g[128];
        c2144b.f24224h = 0;
        c2144b.f24225i = new g2.g((e) c2144b);
        this.f24212d = c2144b;
        this.f24222p = new C2144b(obj);
    }

    public static int n(Object obj) {
        g gVar = ((w.c) obj).f24426i;
        if (gVar != null) {
            return (int) (gVar.f24231o + 0.5f);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    public final g a(int i6) {
        N.b bVar = (N.b) this.f24219m.f24103b;
        int i7 = bVar.f2167b;
        g gVar = null;
        if (i7 > 0) {
            int i8 = i7 - 1;
            ?? r32 = bVar.f2166a;
            ?? r42 = r32[i8];
            r32[i8] = 0;
            bVar.f2167b = i8;
            gVar = r42;
        }
        g gVar2 = gVar;
        if (gVar2 == null) {
            gVar2 = new g(i6);
            gVar2.f24238v = i6;
        } else {
            gVar2.c();
            gVar2.f24238v = i6;
        }
        int i9 = this.f24221o;
        int i10 = this.f24209a;
        if (i9 >= i10) {
            int i11 = i10 * 2;
            this.f24209a = i11;
            this.f24220n = (g[]) Arrays.copyOf(this.f24220n, i11);
        }
        g[] gVarArr = this.f24220n;
        int i12 = this.f24221o;
        this.f24221o = i12 + 1;
        gVarArr[i12] = gVar2;
        return gVar2;
    }

    public final void b(g gVar, g gVar2, int i6, float f6, g gVar3, g gVar4, int i7, int i8) {
        C2144b l2 = l();
        if (gVar2 == gVar3) {
            l2.f24207d.g(gVar, 1.0f);
            l2.f24207d.g(gVar4, 1.0f);
            l2.f24207d.g(gVar2, -2.0f);
        } else if (f6 == 0.5f) {
            l2.f24207d.g(gVar, 1.0f);
            l2.f24207d.g(gVar2, -1.0f);
            l2.f24207d.g(gVar3, -1.0f);
            l2.f24207d.g(gVar4, 1.0f);
            if (i6 > 0 || i7 > 0) {
                l2.f24205b = (-i6) + i7;
            }
        } else if (f6 <= 0.0f) {
            l2.f24207d.g(gVar, -1.0f);
            l2.f24207d.g(gVar2, 1.0f);
            l2.f24205b = i6;
        } else if (f6 >= 1.0f) {
            l2.f24207d.g(gVar4, -1.0f);
            l2.f24207d.g(gVar3, 1.0f);
            l2.f24205b = -i7;
        } else {
            float f7 = 1.0f - f6;
            l2.f24207d.g(gVar, f7 * 1.0f);
            l2.f24207d.g(gVar2, f7 * (-1.0f));
            l2.f24207d.g(gVar3, (-1.0f) * f6);
            l2.f24207d.g(gVar4, 1.0f * f6);
            if (i6 > 0 || i7 > 0) {
                l2.f24205b = (i7 * f6) + ((-i6) * f7);
            }
        }
        if (i8 != 8) {
            l2.a(this, i8);
        }
        c(l2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d5, code lost:
    
        if (r4.f24237u <= 1) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d7, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00d9, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00e3, code lost:
    
        if (r4.f24237u <= 1) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00fa, code lost:
    
        if (r4.f24237u <= 1) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00fc, code lost:
    
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00fe, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0108, code lost:
    
        if (r4.f24237u <= 1) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C2144b c2144b) {
        boolean z5;
        boolean z6;
        g gVar;
        g f6;
        ArrayList arrayList;
        if (this.f24217k + 1 >= this.f24218l || this.f24216j + 1 >= this.f24213f) {
            o();
        }
        if (!c2144b.e) {
            if (this.g.length != 0) {
                boolean z7 = false;
                while (!z7) {
                    int d6 = c2144b.f24207d.d();
                    int i6 = 0;
                    while (true) {
                        arrayList = c2144b.f24206c;
                        if (i6 >= d6) {
                            break;
                        }
                        g e = c2144b.f24207d.e(i6);
                        if (e.f24229m != -1 || e.f24232p) {
                            arrayList.add(e);
                        }
                        i6++;
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i7 = 0; i7 < size; i7++) {
                            g gVar2 = (g) arrayList.get(i7);
                            if (gVar2.f24232p) {
                                c2144b.h(this, gVar2, true);
                            } else {
                                c2144b.i(this, this.g[gVar2.f24229m], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z7 = true;
                    }
                }
                if (c2144b.f24204a != null && c2144b.f24207d.d() == 0) {
                    c2144b.e = true;
                    this.f24210b = true;
                }
            }
            if (!c2144b.e()) {
                float f7 = c2144b.f24205b;
                if (f7 < 0.0f) {
                    c2144b.f24205b = f7 * (-1.0f);
                    C2143a c2143a = c2144b.f24207d;
                    int i8 = c2143a.f24201h;
                    for (int i9 = 0; i8 != -1 && i9 < c2143a.f24196a; i9++) {
                        float[] fArr = c2143a.g;
                        fArr[i8] = fArr[i8] * (-1.0f);
                        i8 = c2143a.f24200f[i8];
                    }
                }
                int d7 = c2144b.f24207d.d();
                g gVar3 = null;
                g gVar4 = null;
                float f8 = 0.0f;
                boolean z8 = false;
                float f9 = 0.0f;
                boolean z9 = false;
                for (int i10 = 0; i10 < d7; i10++) {
                    float f10 = c2144b.f24207d.f(i10);
                    g e4 = c2144b.f24207d.e(i10);
                    if (e4.f24238v == 1) {
                        if (gVar3 != null) {
                            if (f8 <= f10) {
                                if (!z8 && e4.f24237u <= 1) {
                                    gVar3 = e4;
                                    f8 = f10;
                                    z8 = true;
                                }
                            }
                        }
                        gVar3 = e4;
                        f8 = f10;
                    } else if (gVar3 == null && f10 < 0.0f) {
                        if (gVar4 != null) {
                            if (f9 <= f10) {
                                if (!z9 && e4.f24237u <= 1) {
                                    gVar4 = e4;
                                    f9 = f10;
                                    z9 = true;
                                }
                            }
                        }
                        gVar4 = e4;
                        f9 = f10;
                    }
                }
                if (gVar3 == null) {
                    gVar3 = gVar4;
                }
                if (gVar3 == null) {
                    z6 = true;
                } else {
                    c2144b.g(gVar3);
                    z6 = false;
                }
                if (c2144b.f24207d.d() == 0) {
                    c2144b.e = true;
                }
                if (z6) {
                    if (this.f24216j + 1 >= this.f24213f) {
                        o();
                    }
                    g a6 = a(3);
                    int i11 = this.f24211c + 1;
                    this.f24211c = i11;
                    this.f24216j++;
                    a6.f24228l = i11;
                    C2123b c2123b = this.f24219m;
                    ((g[]) c2123b.f24104c)[i11] = a6;
                    c2144b.f24204a = a6;
                    int i12 = this.f24217k;
                    h(c2144b);
                    if (this.f24217k == i12 + 1) {
                        C2144b c2144b2 = this.f24222p;
                        c2144b2.f24204a = null;
                        c2144b2.f24207d.b();
                        for (int i13 = 0; i13 < c2144b.f24207d.d(); i13++) {
                            c2144b2.f24207d.a(c2144b.f24207d.e(i13), c2144b.f24207d.f(i13), true);
                        }
                        r(this.f24222p);
                        if (a6.f24229m == -1) {
                            if (c2144b.f24204a == a6 && (f6 = c2144b.f(null, a6)) != null) {
                                c2144b.g(f6);
                            }
                            if (!c2144b.e) {
                                c2144b.f24204a.e(this, c2144b);
                            }
                            ((N.b) c2123b.f24102a).b(c2144b);
                            this.f24217k--;
                        }
                        z5 = true;
                        gVar = c2144b.f24204a;
                        if (gVar == null) {
                            if (gVar.f24238v != 1 && c2144b.f24205b < 0.0f) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
                z5 = false;
                gVar = c2144b.f24204a;
                if (gVar == null) {
                }
            } else {
                return;
            }
        } else {
            z5 = false;
        }
        if (!z5) {
            h(c2144b);
        }
    }

    public final void d(g gVar, int i6) {
        int i7 = gVar.f24229m;
        if (i7 == -1) {
            gVar.d(this, i6);
            for (int i8 = 0; i8 < this.f24211c + 1; i8++) {
                g gVar2 = ((g[]) this.f24219m.f24104c)[i8];
            }
            return;
        }
        if (i7 != -1) {
            C2144b c2144b = this.g[i7];
            if (c2144b.e) {
                c2144b.f24205b = i6;
                return;
            }
            if (c2144b.f24207d.d() == 0) {
                c2144b.e = true;
                c2144b.f24205b = i6;
                return;
            }
            C2144b l2 = l();
            if (i6 < 0) {
                l2.f24205b = i6 * (-1);
                l2.f24207d.g(gVar, 1.0f);
            } else {
                l2.f24205b = i6;
                l2.f24207d.g(gVar, -1.0f);
            }
            c(l2);
            return;
        }
        C2144b l5 = l();
        l5.f24204a = gVar;
        float f6 = i6;
        gVar.f24231o = f6;
        l5.f24205b = f6;
        l5.e = true;
        c(l5);
    }

    public final void e(g gVar, g gVar2, int i6, int i7) {
        if (i7 == 8 && gVar2.f24232p && gVar.f24229m == -1) {
            gVar.d(this, gVar2.f24231o + i6);
            return;
        }
        C2144b l2 = l();
        boolean z5 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z5 = true;
            }
            l2.f24205b = i6;
        }
        if (!z5) {
            l2.f24207d.g(gVar, -1.0f);
            l2.f24207d.g(gVar2, 1.0f);
        } else {
            l2.f24207d.g(gVar, 1.0f);
            l2.f24207d.g(gVar2, -1.0f);
        }
        if (i7 != 8) {
            l2.a(this, i7);
        }
        c(l2);
    }

    public final void f(g gVar, g gVar2, int i6, int i7) {
        C2144b l2 = l();
        g m5 = m();
        m5.f24230n = 0;
        l2.b(gVar, gVar2, m5, i6);
        if (i7 != 8) {
            l2.f24207d.g(j(i7), (int) (l2.f24207d.c(m5) * (-1.0f)));
        }
        c(l2);
    }

    public final void g(g gVar, g gVar2, int i6, int i7) {
        C2144b l2 = l();
        g m5 = m();
        m5.f24230n = 0;
        l2.c(gVar, gVar2, m5, i6);
        if (i7 != 8) {
            l2.f24207d.g(j(i7), (int) (l2.f24207d.c(m5) * (-1.0f)));
        }
        c(l2);
    }

    public final void h(C2144b c2144b) {
        int i6;
        if (c2144b.e) {
            c2144b.f24204a.d(this, c2144b.f24205b);
        } else {
            C2144b[] c2144bArr = this.g;
            int i7 = this.f24217k;
            c2144bArr[i7] = c2144b;
            g gVar = c2144b.f24204a;
            gVar.f24229m = i7;
            this.f24217k = i7 + 1;
            gVar.e(this, c2144b);
        }
        if (this.f24210b) {
            int i8 = 0;
            while (i8 < this.f24217k) {
                if (this.g[i8] == null) {
                    System.out.println("WTF");
                }
                C2144b c2144b2 = this.g[i8];
                if (c2144b2 != null && c2144b2.e) {
                    c2144b2.f24204a.d(this, c2144b2.f24205b);
                    ((N.b) this.f24219m.f24102a).b(c2144b2);
                    this.g[i8] = null;
                    int i9 = i8 + 1;
                    int i10 = i9;
                    while (true) {
                        i6 = this.f24217k;
                        if (i9 >= i6) {
                            break;
                        }
                        C2144b[] c2144bArr2 = this.g;
                        int i11 = i9 - 1;
                        C2144b c2144b3 = c2144bArr2[i9];
                        c2144bArr2[i11] = c2144b3;
                        g gVar2 = c2144b3.f24204a;
                        if (gVar2.f24229m == i9) {
                            gVar2.f24229m = i11;
                        }
                        i10 = i9;
                        i9++;
                    }
                    if (i10 < i6) {
                        this.g[i10] = null;
                    }
                    this.f24217k = i6 - 1;
                    i8--;
                }
                i8++;
            }
            this.f24210b = false;
        }
    }

    public final void i() {
        for (int i6 = 0; i6 < this.f24217k; i6++) {
            C2144b c2144b = this.g[i6];
            c2144b.f24204a.f24231o = c2144b.f24205b;
        }
    }

    public final g j(int i6) {
        if (this.f24216j + 1 >= this.f24213f) {
            o();
        }
        g a6 = a(4);
        int i7 = this.f24211c + 1;
        this.f24211c = i7;
        this.f24216j++;
        a6.f24228l = i7;
        a6.f24230n = i6;
        ((g[]) this.f24219m.f24104c)[i7] = a6;
        e eVar = this.f24212d;
        eVar.f24225i.f21504l = a6;
        float[] fArr = a6.f24234r;
        Arrays.fill(fArr, 0.0f);
        fArr[a6.f24230n] = 1.0f;
        eVar.j(a6);
        return a6;
    }

    public final g k(Object obj) {
        if (obj != null) {
            if (this.f24216j + 1 >= this.f24213f) {
                o();
            }
            if (obj instanceof w.c) {
                w.c cVar = (w.c) obj;
                g gVar = cVar.f24426i;
                if (gVar == null) {
                    cVar.k();
                    gVar = cVar.f24426i;
                }
                int i6 = gVar.f24228l;
                C2123b c2123b = this.f24219m;
                if (i6 != -1 && i6 <= this.f24211c && ((g[]) c2123b.f24104c)[i6] != null) {
                    return gVar;
                }
                if (i6 != -1) {
                    gVar.c();
                }
                int i7 = this.f24211c + 1;
                this.f24211c = i7;
                this.f24216j++;
                gVar.f24228l = i7;
                gVar.f24238v = 1;
                ((g[]) c2123b.f24104c)[i7] = gVar;
                return gVar;
            }
            return null;
        }
        return null;
    }

    public final C2144b l() {
        Object obj;
        C2123b c2123b = this.f24219m;
        N.b bVar = (N.b) c2123b.f24102a;
        int i6 = bVar.f2167b;
        if (i6 > 0) {
            int i7 = i6 - 1;
            Object[] objArr = bVar.f2166a;
            obj = objArr[i7];
            objArr[i7] = null;
            bVar.f2167b = i7;
        } else {
            obj = null;
        }
        C2144b c2144b = (C2144b) obj;
        if (c2144b == null) {
            return new C2144b(c2123b);
        }
        c2144b.f24204a = null;
        c2144b.f24207d.b();
        c2144b.f24205b = 0.0f;
        c2144b.e = false;
        return c2144b;
    }

    public final g m() {
        if (this.f24216j + 1 >= this.f24213f) {
            o();
        }
        g a6 = a(3);
        int i6 = this.f24211c + 1;
        this.f24211c = i6;
        this.f24216j++;
        a6.f24228l = i6;
        ((g[]) this.f24219m.f24104c)[i6] = a6;
        return a6;
    }

    public final void o() {
        int i6 = this.e * 2;
        this.e = i6;
        this.g = (C2144b[]) Arrays.copyOf(this.g, i6);
        C2123b c2123b = this.f24219m;
        c2123b.f24104c = (g[]) Arrays.copyOf((g[]) c2123b.f24104c, this.e);
        int i7 = this.e;
        this.f24215i = new boolean[i7];
        this.f24213f = i7;
        this.f24218l = i7;
    }

    public final void p() {
        e eVar = this.f24212d;
        if (eVar.e()) {
            i();
            return;
        }
        if (this.f24214h) {
            for (int i6 = 0; i6 < this.f24217k; i6++) {
                if (!this.g[i6].e) {
                    q(eVar);
                    return;
                }
            }
            i();
            return;
        }
        q(eVar);
    }

    public final void q(e eVar) {
        int i6 = 0;
        while (true) {
            if (i6 >= this.f24217k) {
                break;
            }
            C2144b c2144b = this.g[i6];
            int i7 = 1;
            if (c2144b.f24204a.f24238v != 1) {
                float f6 = 0.0f;
                if (c2144b.f24205b < 0.0f) {
                    boolean z5 = false;
                    int i8 = 0;
                    while (!z5) {
                        i8 += i7;
                        float f7 = Float.MAX_VALUE;
                        int i9 = 0;
                        int i10 = -1;
                        int i11 = -1;
                        int i12 = 0;
                        while (i9 < this.f24217k) {
                            C2144b c2144b2 = this.g[i9];
                            if (c2144b2.f24204a.f24238v != i7 && !c2144b2.e && c2144b2.f24205b < f6) {
                                int d6 = c2144b2.f24207d.d();
                                int i13 = 0;
                                while (i13 < d6) {
                                    g e = c2144b2.f24207d.e(i13);
                                    float c6 = c2144b2.f24207d.c(e);
                                    if (c6 > f6) {
                                        for (int i14 = 0; i14 < 9; i14++) {
                                            float f8 = e.f24233q[i14] / c6;
                                            if ((f8 < f7 && i14 == i12) || i14 > i12) {
                                                i12 = i14;
                                                i11 = e.f24228l;
                                                i10 = i9;
                                                f7 = f8;
                                            }
                                        }
                                    }
                                    i13++;
                                    f6 = 0.0f;
                                }
                            }
                            i9++;
                            f6 = 0.0f;
                            i7 = 1;
                        }
                        if (i10 != -1) {
                            C2144b c2144b3 = this.g[i10];
                            c2144b3.f24204a.f24229m = -1;
                            c2144b3.g(((g[]) this.f24219m.f24104c)[i11]);
                            g gVar = c2144b3.f24204a;
                            gVar.f24229m = i10;
                            gVar.e(this, c2144b3);
                        } else {
                            z5 = true;
                        }
                        if (i8 > this.f24216j / 2) {
                            z5 = true;
                        }
                        f6 = 0.0f;
                        i7 = 1;
                    }
                }
            }
            i6++;
        }
        r(eVar);
        i();
    }

    public final void r(C2144b c2144b) {
        boolean z5;
        for (int i6 = 0; i6 < this.f24216j; i6++) {
            this.f24215i[i6] = false;
        }
        boolean z6 = false;
        int i7 = 0;
        while (!z6) {
            int i8 = 1;
            i7++;
            if (i7 < this.f24216j * 2) {
                g gVar = c2144b.f24204a;
                if (gVar != null) {
                    this.f24215i[gVar.f24228l] = true;
                }
                g d6 = c2144b.d(this.f24215i);
                if (d6 != null) {
                    boolean[] zArr = this.f24215i;
                    int i9 = d6.f24228l;
                    if (!zArr[i9]) {
                        zArr[i9] = true;
                    } else {
                        return;
                    }
                }
                if (d6 != null) {
                    float f6 = Float.MAX_VALUE;
                    int i10 = 0;
                    int i11 = -1;
                    while (i10 < this.f24217k) {
                        C2144b c2144b2 = this.g[i10];
                        if (c2144b2.f24204a.f24238v != i8 && !c2144b2.e) {
                            C2143a c2143a = c2144b2.f24207d;
                            int i12 = c2143a.f24201h;
                            if (i12 != -1) {
                                for (int i13 = 0; i12 != -1 && i13 < c2143a.f24196a; i13++) {
                                    if (c2143a.e[i12] == d6.f24228l) {
                                        z5 = true;
                                        break;
                                    }
                                    i12 = c2143a.f24200f[i12];
                                }
                            }
                            z5 = false;
                            if (z5) {
                                float c6 = c2144b2.f24207d.c(d6);
                                if (c6 < 0.0f) {
                                    float f7 = (-c2144b2.f24205b) / c6;
                                    if (f7 < f6) {
                                        f6 = f7;
                                        i11 = i10;
                                    }
                                }
                            }
                        }
                        i10++;
                        i8 = 1;
                    }
                    if (i11 > -1) {
                        C2144b c2144b3 = this.g[i11];
                        c2144b3.f24204a.f24229m = -1;
                        c2144b3.g(d6);
                        g gVar2 = c2144b3.f24204a;
                        gVar2.f24229m = i11;
                        gVar2.e(this, c2144b3);
                    }
                } else {
                    z6 = true;
                }
            } else {
                return;
            }
        }
    }

    public final void s() {
        for (int i6 = 0; i6 < this.f24217k; i6++) {
            C2144b c2144b = this.g[i6];
            if (c2144b != null) {
                ((N.b) this.f24219m.f24102a).b(c2144b);
            }
            this.g[i6] = null;
        }
    }

    public final void t() {
        C2123b c2123b;
        int i6 = 0;
        while (true) {
            c2123b = this.f24219m;
            g[] gVarArr = (g[]) c2123b.f24104c;
            if (i6 >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i6];
            if (gVar != null) {
                gVar.c();
            }
            i6++;
        }
        N.b bVar = (N.b) c2123b.f24103b;
        g[] gVarArr2 = this.f24220n;
        int i7 = this.f24221o;
        bVar.getClass();
        if (i7 > gVarArr2.length) {
            i7 = gVarArr2.length;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            g gVar2 = gVarArr2[i8];
            int i9 = bVar.f2167b;
            Object[] objArr = bVar.f2166a;
            if (i9 < objArr.length) {
                objArr[i9] = gVar2;
                bVar.f2167b = i9 + 1;
            }
        }
        this.f24221o = 0;
        Arrays.fill((g[]) c2123b.f24104c, (Object) null);
        this.f24211c = 0;
        e eVar = this.f24212d;
        eVar.f24224h = 0;
        eVar.f24205b = 0.0f;
        this.f24216j = 1;
        for (int i10 = 0; i10 < this.f24217k; i10++) {
            C2144b c2144b = this.g[i10];
        }
        s();
        this.f24217k = 0;
        this.f24222p = new C2144b(c2123b);
    }
}
