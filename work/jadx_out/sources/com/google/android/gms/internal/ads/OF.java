package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import java.io.EOFException;

/* loaded from: classes.dex */
public final class OF implements InterfaceC0455b0 {

    /* renamed from: A, reason: collision with root package name */
    public Cl f9583A;

    /* renamed from: a, reason: collision with root package name */
    public final MF f9584a;

    /* renamed from: d, reason: collision with root package name */
    public final C1110q f9587d;
    public JF e;

    /* renamed from: f, reason: collision with root package name */
    public A0 f9588f;

    /* renamed from: n, reason: collision with root package name */
    public int f9595n;

    /* renamed from: o, reason: collision with root package name */
    public int f9596o;

    /* renamed from: p, reason: collision with root package name */
    public int f9597p;

    /* renamed from: q, reason: collision with root package name */
    public int f9598q;

    /* renamed from: u, reason: collision with root package name */
    public boolean f9602u;

    /* renamed from: x, reason: collision with root package name */
    public A0 f9605x;

    /* renamed from: z, reason: collision with root package name */
    public boolean f9607z;

    /* renamed from: b, reason: collision with root package name */
    public final C0413a2 f9585b = new C0413a2();
    public int g = 1000;

    /* renamed from: h, reason: collision with root package name */
    public long[] f9589h = new long[1000];

    /* renamed from: i, reason: collision with root package name */
    public long[] f9590i = new long[1000];

    /* renamed from: l, reason: collision with root package name */
    public long[] f9593l = new long[1000];

    /* renamed from: k, reason: collision with root package name */
    public int[] f9592k = new int[1000];

    /* renamed from: j, reason: collision with root package name */
    public int[] f9591j = new int[1000];

    /* renamed from: m, reason: collision with root package name */
    public C0411a0[] f9594m = new C0411a0[1000];

    /* renamed from: c, reason: collision with root package name */
    public final O3 f9586c = new O3((C0512cE) new Object());

    /* renamed from: r, reason: collision with root package name */
    public long f9599r = Long.MIN_VALUE;

    /* renamed from: s, reason: collision with root package name */
    public long f9600s = Long.MIN_VALUE;

    /* renamed from: t, reason: collision with root package name */
    public long f9601t = Long.MIN_VALUE;

    /* renamed from: w, reason: collision with root package name */
    public boolean f9604w = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f9603v = true;

    /* renamed from: y, reason: collision with root package name */
    public boolean f9606y = true;

    /* JADX WARN: Type inference failed for: r2v7, types: [com.google.android.gms.internal.ads.cE, java.lang.Object] */
    public OF(Im im, C1110q c1110q) {
        this.f9587d = c1110q;
        this.f9584a = new MF(im);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final void a(C0660fo c0660fo, int i6, int i7) {
        while (true) {
            MF mf = this.f9584a;
            if (i6 > 0) {
                int b2 = mf.b(i6);
                C1112q1 c1112q1 = mf.f9329d;
                C1083pG c1083pG = (C1083pG) c1112q1.f13743m;
                byte[] bArr = c1083pG.f13543a;
                long j6 = mf.e - c1112q1.f13741k;
                c1083pG.getClass();
                c0660fo.e(bArr, (int) j6, b2);
                i6 -= b2;
                long j7 = mf.e + b2;
                mf.e = j7;
                C1112q1 c1112q12 = mf.f9329d;
                if (j7 == c1112q12.f13742l) {
                    mf.f9329d = (C1112q1) c1112q12.f13744n;
                }
            } else {
                mf.getClass();
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final int b(InterfaceC0469bE interfaceC0469bE, int i6, boolean z5) {
        MF mf = this.f9584a;
        int b2 = mf.b(i6);
        C1112q1 c1112q1 = mf.f9329d;
        C1083pG c1083pG = (C1083pG) c1112q1.f13743m;
        byte[] bArr = c1083pG.f13543a;
        long j6 = mf.e - c1112q1.f13741k;
        c1083pG.getClass();
        int e = interfaceC0469bE.e(bArr, (int) j6, b2);
        if (e == -1) {
            if (z5) {
                return -1;
            }
            throw new EOFException();
        }
        long j7 = mf.e + e;
        mf.e = j7;
        C1112q1 c1112q12 = mf.f9329d;
        if (j7 == c1112q12.f13742l) {
            mf.f9329d = (C1112q1) c1112q12.f13744n;
        }
        return e;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final void c(A0 a02) {
        boolean z5;
        boolean z6;
        synchronized (this) {
            z5 = false;
            try {
                this.f9604w = false;
                if (!AbstractC1230sp.c(a02, this.f9605x)) {
                    if (((SparseArray) this.f9586c.f9555m).size() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!z6) {
                        if (((NF) ((SparseArray) this.f9586c.f9555m).valueAt(r1.size() - 1)).f9452a.equals(a02)) {
                            this.f9605x = ((NF) ((SparseArray) this.f9586c.f9555m).valueAt(r5.size() - 1)).f9452a;
                            boolean z7 = this.f9606y;
                            A0 a03 = this.f9605x;
                            this.f9606y = z7 & AbstractC0734ha.f(a03.f7130m, a03.f7127j);
                            this.f9607z = false;
                            z5 = true;
                        }
                    }
                    this.f9605x = a02;
                    boolean z72 = this.f9606y;
                    A0 a032 = this.f9605x;
                    this.f9606y = z72 & AbstractC0734ha.f(a032.f7130m, a032.f7127j);
                    this.f9607z = false;
                    z5 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        JF jf = this.e;
        if (jf != null && z5) {
            jf.f8898w.post(jf.f8896u);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final int d(InterfaceC0469bE interfaceC0469bE, int i6, boolean z5) {
        return b(interfaceC0469bE, i6, z5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00bb, code lost:
    
        if (((com.google.android.gms.internal.ads.NF) ((android.util.SparseArray) r9.f9586c.f9555m).valueAt(r10.size() - 1)).f9452a.equals(r9.f9605x) == false) goto L41;
     */
    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(long j6, int i6, int i7, int i8, C0411a0 c0411a0) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        if (this.f9603v) {
            if ((i6 & 1) != 0) {
                this.f9603v = false;
            } else {
                return;
            }
        }
        if (this.f9606y) {
            if (j6 >= this.f9599r) {
                if ((i6 & 1) == 0) {
                    if (!this.f9607z) {
                        AbstractC0821jb.x("Overriding unexpected non-sync sample for format: ".concat(String.valueOf(this.f9605x)));
                        this.f9607z = true;
                    }
                    i6 |= 1;
                }
            } else {
                return;
            }
        }
        long j7 = (this.f9584a.e - i7) - i8;
        synchronized (this) {
            try {
                int i9 = this.f9595n;
                if (i9 > 0) {
                    if (this.f9590i[h(i9 - 1)] + this.f9591j[r14] <= j7) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    K.M(z9);
                }
                if ((536870912 & i6) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.f9602u = z5;
                this.f9601t = Math.max(this.f9601t, j6);
                int h6 = h(this.f9595n);
                this.f9593l[h6] = j6;
                this.f9590i[h6] = j7;
                this.f9591j[h6] = i7;
                this.f9592k[h6] = i6;
                this.f9594m[h6] = c0411a0;
                this.f9589h[h6] = 0;
                if (((SparseArray) this.f9586c.f9555m).size() == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (!z6) {
                }
                A0 a02 = this.f9605x;
                if (a02 != null) {
                    O3 o32 = this.f9586c;
                    int i10 = this.f9596o + this.f9595n;
                    NF nf = new NF(a02);
                    int i11 = o32.f9554l;
                    SparseArray sparseArray = (SparseArray) o32.f9555m;
                    if (i11 == -1) {
                        if (sparseArray.size() == 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        K.W(z8);
                        o32.f9554l = 0;
                    }
                    if (sparseArray.size() > 0) {
                        int keyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i10 >= keyAt) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        K.M(z7);
                        if (keyAt == i10) {
                            ((C0512cE) o32.f9556n).e(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i10, nf);
                    int i12 = this.f9595n + 1;
                    this.f9595n = i12;
                    int i13 = this.g;
                    if (i12 == i13) {
                        int i14 = i13 + 1000;
                        long[] jArr = new long[i14];
                        long[] jArr2 = new long[i14];
                        long[] jArr3 = new long[i14];
                        int[] iArr = new int[i14];
                        int[] iArr2 = new int[i14];
                        C0411a0[] c0411a0Arr = new C0411a0[i14];
                        int i15 = this.f9597p;
                        int i16 = i13 - i15;
                        System.arraycopy(this.f9590i, i15, jArr2, 0, i16);
                        System.arraycopy(this.f9593l, this.f9597p, jArr3, 0, i16);
                        System.arraycopy(this.f9592k, this.f9597p, iArr, 0, i16);
                        System.arraycopy(this.f9591j, this.f9597p, iArr2, 0, i16);
                        System.arraycopy(this.f9594m, this.f9597p, c0411a0Arr, 0, i16);
                        System.arraycopy(this.f9589h, this.f9597p, jArr, 0, i16);
                        int i17 = this.f9597p;
                        System.arraycopy(this.f9590i, 0, jArr2, i16, i17);
                        System.arraycopy(this.f9593l, 0, jArr3, i16, i17);
                        System.arraycopy(this.f9592k, 0, iArr, i16, i17);
                        System.arraycopy(this.f9591j, 0, iArr2, i16, i17);
                        System.arraycopy(this.f9594m, 0, c0411a0Arr, i16, i17);
                        System.arraycopy(this.f9589h, 0, jArr, i16, i17);
                        this.f9590i = jArr2;
                        this.f9593l = jArr3;
                        this.f9592k = iArr;
                        this.f9591j = iArr2;
                        this.f9594m = c0411a0Arr;
                        this.f9589h = jArr;
                        this.f9597p = 0;
                        this.g = i14;
                        return;
                    }
                    return;
                }
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final void f(int i6, C0660fo c0660fo) {
        a(c0660fo, i6, 0);
    }

    public final int g(int i6, int i7, long j6, boolean z5) {
        int i8 = -1;
        for (int i9 = 0; i9 < i7; i9++) {
            long j7 = this.f9593l[i6];
            if (j7 > j6) {
                break;
            }
            if (!z5 || (this.f9592k[i6] & 1) != 0) {
                if (j7 == j6) {
                    return i9;
                }
                i8 = i9;
            }
            i6++;
            if (i6 == this.g) {
                i6 = 0;
            }
        }
        return i8;
    }

    public final int h(int i6) {
        int i7 = this.f9597p + i6;
        int i8 = this.g;
        return i7 < i8 ? i7 : i7 - i8;
    }

    public final long i(int i6) {
        long j6 = this.f9600s;
        long j7 = Long.MIN_VALUE;
        int i7 = 0;
        if (i6 != 0) {
            int h6 = h(i6 - 1);
            for (int i8 = 0; i8 < i6; i8++) {
                j7 = Math.max(j7, this.f9593l[h6]);
                if ((this.f9592k[h6] & 1) != 0) {
                    break;
                }
                h6--;
                if (h6 == -1) {
                    h6 = this.g - 1;
                }
            }
        }
        this.f9600s = Math.max(j6, j7);
        this.f9595n -= i6;
        int i9 = this.f9596o + i6;
        this.f9596o = i9;
        int i10 = this.f9597p + i6;
        this.f9597p = i10;
        int i11 = this.g;
        if (i10 >= i11) {
            this.f9597p = i10 - i11;
        }
        int i12 = this.f9598q - i6;
        this.f9598q = i12;
        if (i12 < 0) {
            this.f9598q = 0;
        }
        while (true) {
            O3 o32 = this.f9586c;
            SparseArray sparseArray = (SparseArray) o32.f9555m;
            if (i7 >= sparseArray.size() - 1) {
                break;
            }
            int i13 = i7 + 1;
            if (i9 < sparseArray.keyAt(i13)) {
                break;
            }
            ((C0512cE) o32.f9556n).e(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i14 = o32.f9554l;
            if (i14 > 0) {
                o32.f9554l = i14 - 1;
            }
            i7 = i13;
        }
        if (this.f9595n == 0) {
            int i15 = this.f9597p;
            if (i15 == 0) {
                i15 = this.g;
            }
            return this.f9590i[i15 - 1] + this.f9591j[r12];
        }
        return this.f9590i[this.f9597p];
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.EE, java.lang.Exception] */
    public final void j(A0 a02, C0620es c0620es) {
        C0995nG c0995nG;
        int i6;
        A0 a03 = this.f9588f;
        Cl cl = null;
        if (a03 == null) {
            c0995nG = null;
        } else {
            c0995nG = a03.f7133p;
        }
        this.f9588f = a02;
        C0995nG c0995nG2 = a02.f7133p;
        this.f9587d.getClass();
        C0995nG c0995nG3 = a02.f7133p;
        if (c0995nG3 != null) {
            i6 = 1;
        } else {
            i6 = 0;
        }
        S s4 = new S(a02);
        s4.f10042F = i6;
        c0620es.f12061k = new A0(s4);
        c0620es.f12062l = this.f9583A;
        if (a03 != null && AbstractC1230sp.c(c0995nG, c0995nG2)) {
            return;
        }
        if (c0995nG3 != null) {
            cl = new Cl(29, new AE(new Exception()));
        }
        this.f9583A = cl;
        c0620es.f12062l = cl;
    }

    public final synchronized void k() {
        this.f9598q = 0;
        MF mf = this.f9584a;
        mf.f9328c = mf.f9327b;
    }

    public final synchronized long l() {
        return this.f9601t;
    }

    public final synchronized A0 m() {
        if (this.f9604w) {
            return null;
        }
        return this.f9605x;
    }

    public final void n() {
        long i6;
        MF mf = this.f9584a;
        synchronized (this) {
            int i7 = this.f9595n;
            if (i7 == 0) {
                i6 = -1;
            } else {
                i6 = i(i7);
            }
        }
        mf.a(i6);
    }

    public final void o(boolean z5) {
        boolean z6;
        SparseArray sparseArray;
        MF mf = this.f9584a;
        C1112q1 c1112q1 = mf.f9327b;
        if (((C1083pG) c1112q1.f13743m) != null) {
            Im im = mf.f9330f;
            synchronized (im) {
                C1112q1 c1112q12 = c1112q1;
                while (c1112q12 != null) {
                    try {
                        C1083pG[] c1083pGArr = (C1083pG[]) im.f8765d;
                        int i6 = im.f8764c;
                        im.f8764c = i6 + 1;
                        C1083pG c1083pG = (C1083pG) c1112q12.f13743m;
                        c1083pG.getClass();
                        c1083pGArr[i6] = c1083pG;
                        im.f8763b--;
                        c1112q12 = (C1112q1) c1112q12.f13744n;
                        if (c1112q12 == null || ((C1083pG) c1112q12.f13743m) == null) {
                            c1112q12 = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                im.notifyAll();
            }
            c1112q1.f13743m = null;
            c1112q1.f13744n = null;
        }
        C1112q1 c1112q13 = mf.f9327b;
        int i7 = 0;
        if (((C1083pG) c1112q13.f13743m) == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        K.W(z6);
        c1112q13.f13741k = 0L;
        c1112q13.f13742l = 65536L;
        C1112q1 c1112q14 = mf.f9327b;
        mf.f9328c = c1112q14;
        mf.f9329d = c1112q14;
        mf.e = 0L;
        mf.f9330f.y();
        this.f9595n = 0;
        this.f9596o = 0;
        this.f9597p = 0;
        this.f9598q = 0;
        this.f9603v = true;
        this.f9599r = Long.MIN_VALUE;
        this.f9600s = Long.MIN_VALUE;
        this.f9601t = Long.MIN_VALUE;
        this.f9602u = false;
        O3 o32 = this.f9586c;
        while (true) {
            sparseArray = (SparseArray) o32.f9555m;
            if (i7 >= sparseArray.size()) {
                break;
            }
            ((C0512cE) o32.f9556n).e(sparseArray.valueAt(i7));
            i7++;
        }
        o32.f9554l = -1;
        sparseArray.clear();
        if (z5) {
            this.f9605x = null;
            this.f9604w = true;
            this.f9606y = true;
        }
    }

    public final synchronized void p(int i6) {
        boolean z5 = false;
        if (i6 >= 0) {
            try {
                if (this.f9598q + i6 <= this.f9595n) {
                    z5 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        K.M(z5);
        this.f9598q += i6;
    }

    public final synchronized boolean q(boolean z5) {
        boolean z6;
        int i6 = this.f9598q;
        boolean z7 = false;
        if (i6 != this.f9595n) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z6) {
            if (!z5 && !this.f9602u) {
                A0 a02 = this.f9605x;
                if (a02 != null) {
                    if (a02 == this.f9588f) {
                        return false;
                    }
                }
                return z7;
            }
            z7 = true;
            return z7;
        }
        if (((NF) this.f9586c.b(this.f9596o + i6)).f9452a != this.f9588f) {
            return true;
        }
        int h6 = h(this.f9598q);
        if (this.f9583A != null) {
            int i7 = this.f9592k[h6];
        } else {
            z7 = true;
        }
        return z7;
    }

    public final synchronized boolean r(long j6, boolean z5) {
        Throwable th;
        boolean z6;
        OF of;
        long j7;
        int g;
        try {
            try {
                k();
                int i6 = this.f9598q;
                int h6 = h(i6);
                int i7 = this.f9598q;
                int i8 = this.f9595n;
                if (i7 != i8) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6 && j6 >= this.f9593l[h6]) {
                    if (j6 > this.f9601t) {
                        if (z5) {
                            z5 = true;
                        }
                    }
                    if (this.f9606y) {
                        g = i8 - i6;
                        int i9 = 0;
                        while (true) {
                            if (i9 < g) {
                                try {
                                    if (this.f9593l[h6] < j6) {
                                        h6++;
                                        if (h6 == this.g) {
                                            h6 = 0;
                                        }
                                        i9++;
                                    } else {
                                        of = this;
                                        j7 = j6;
                                        g = i9;
                                        break;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            } else {
                                if (!z5) {
                                    g = -1;
                                }
                                of = this;
                                j7 = j6;
                            }
                        }
                    } else {
                        of = this;
                        j7 = j6;
                        g = of.g(h6, i8 - i6, j7, true);
                    }
                    if (g == -1) {
                        return false;
                    }
                    of.f9599r = j7;
                    of.f9598q += g;
                    return true;
                }
                return false;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }
}
