package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class VE implements InterfaceC1343vD {

    /* renamed from: F0, reason: collision with root package name */
    public static final byte[] f10538F0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* renamed from: A, reason: collision with root package name */
    public C0863kG f10539A;

    /* renamed from: A0, reason: collision with root package name */
    public UE f10540A0;

    /* renamed from: B, reason: collision with root package name */
    public final C0441an f10541B;

    /* renamed from: B0, reason: collision with root package name */
    public long f10542B0;

    /* renamed from: C, reason: collision with root package name */
    public final C1110q f10543C;

    /* renamed from: C0, reason: collision with root package name */
    public boolean f10544C0;

    /* renamed from: D, reason: collision with root package name */
    public final float f10545D;

    /* renamed from: D0, reason: collision with root package name */
    public Cl f10546D0;

    /* renamed from: E, reason: collision with root package name */
    public final YB f10547E;

    /* renamed from: E0, reason: collision with root package name */
    public Cl f10548E0;

    /* renamed from: F, reason: collision with root package name */
    public final YB f10549F;

    /* renamed from: G, reason: collision with root package name */
    public final YB f10550G;

    /* renamed from: H, reason: collision with root package name */
    public final JE f10551H;

    /* renamed from: I, reason: collision with root package name */
    public final MediaCodec.BufferInfo f10552I;

    /* renamed from: J, reason: collision with root package name */
    public final ArrayDeque f10553J;

    /* renamed from: K, reason: collision with root package name */
    public final C0586e1 f10554K;

    /* renamed from: L, reason: collision with root package name */
    public A0 f10555L;

    /* renamed from: M, reason: collision with root package name */
    public A0 f10556M;

    /* renamed from: N, reason: collision with root package name */
    public C0424aD f10557N;

    /* renamed from: O, reason: collision with root package name */
    public float f10558O;

    /* renamed from: P, reason: collision with root package name */
    public LE f10559P;

    /* renamed from: Q, reason: collision with root package name */
    public A0 f10560Q;

    /* renamed from: R, reason: collision with root package name */
    public MediaFormat f10561R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f10562S;

    /* renamed from: T, reason: collision with root package name */
    public float f10563T;

    /* renamed from: U, reason: collision with root package name */
    public ArrayDeque f10564U;

    /* renamed from: V, reason: collision with root package name */
    public SE f10565V;

    /* renamed from: W, reason: collision with root package name */
    public OE f10566W;

    /* renamed from: X, reason: collision with root package name */
    public int f10567X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f10568Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f10569Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f10570a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f10571b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f10572c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f10573d0;

    /* renamed from: e0, reason: collision with root package name */
    public long f10574e0;
    public int f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f10575g0;

    /* renamed from: h0, reason: collision with root package name */
    public ByteBuffer f10576h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f10577i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f10578j0;

    /* renamed from: k, reason: collision with root package name */
    public final Object f10579k;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f10580k0;

    /* renamed from: l, reason: collision with root package name */
    public final int f10581l;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f10582l0;

    /* renamed from: m, reason: collision with root package name */
    public final C0620es f10583m;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f10584m0;

    /* renamed from: n, reason: collision with root package name */
    public C1519zD f10585n;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f10586n0;

    /* renamed from: o, reason: collision with root package name */
    public int f10587o;

    /* renamed from: o0, reason: collision with root package name */
    public int f10588o0;

    /* renamed from: p, reason: collision with root package name */
    public OD f10589p;

    /* renamed from: p0, reason: collision with root package name */
    public int f10590p0;

    /* renamed from: q, reason: collision with root package name */
    public C1537zo f10591q;

    /* renamed from: q0, reason: collision with root package name */
    public int f10592q0;

    /* renamed from: r, reason: collision with root package name */
    public int f10593r;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f10594r0;

    /* renamed from: s, reason: collision with root package name */
    public PF f10595s;

    /* renamed from: s0, reason: collision with root package name */
    public boolean f10596s0;

    /* renamed from: t, reason: collision with root package name */
    public A0[] f10597t;

    /* renamed from: t0, reason: collision with root package name */
    public boolean f10598t0;

    /* renamed from: u, reason: collision with root package name */
    public long f10599u;

    /* renamed from: u0, reason: collision with root package name */
    public long f10600u0;

    /* renamed from: v, reason: collision with root package name */
    public long f10601v;

    /* renamed from: v0, reason: collision with root package name */
    public long f10602v0;

    /* renamed from: w, reason: collision with root package name */
    public long f10603w;

    /* renamed from: w0, reason: collision with root package name */
    public boolean f10604w0;

    /* renamed from: x, reason: collision with root package name */
    public boolean f10605x;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f10606x0;

    /* renamed from: y, reason: collision with root package name */
    public boolean f10607y;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f10608y0;

    /* renamed from: z, reason: collision with root package name */
    public AbstractC0519ce f10609z;

    /* renamed from: z0, reason: collision with root package name */
    public KC f10610z0;

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, com.google.android.gms.internal.ads.es] */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.google.android.gms.internal.ads.KC, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.google.android.gms.internal.ads.JE, com.google.android.gms.internal.ads.YB] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object, com.google.android.gms.internal.ads.e1] */
    public VE(int i6, C0441an c0441an, float f6) {
        C1110q c1110q = C1110q.f13737x;
        this.f10579k = new Object();
        this.f10581l = i6;
        this.f10583m = new Object();
        this.f10603w = Long.MIN_VALUE;
        this.f10609z = AbstractC0519ce.f11622a;
        this.f10541B = c0441an;
        this.f10543C = c1110q;
        this.f10545D = f6;
        this.f10547E = new YB(0);
        this.f10549F = new YB(0);
        this.f10550G = new YB(2);
        ?? yb = new YB(2);
        yb.f8862l = 32;
        this.f10551H = yb;
        this.f10552I = new MediaCodec.BufferInfo();
        this.f10558O = 1.0f;
        this.f10553J = new ArrayDeque();
        this.f10540A0 = UE.e;
        yb.k(0);
        yb.e.order(ByteOrder.nativeOrder());
        ?? obj = new Object();
        obj.f11938m = InterfaceC0609eh.f12033a;
        obj.f11937l = 0;
        obj.f11936k = 2;
        this.f10554K = obj;
        this.f10563T = -1.0f;
        this.f10567X = 0;
        this.f10588o0 = 0;
        this.f0 = -1;
        this.f10575g0 = -1;
        this.f10574e0 = -9223372036854775807L;
        this.f10600u0 = -9223372036854775807L;
        this.f10602v0 = -9223372036854775807L;
        this.f10542B0 = -9223372036854775807L;
        this.f10590p0 = 0;
        this.f10592q0 = 0;
        this.f10610z0 = new Object();
    }

    public final void A() {
        z();
        this.f10564U = null;
        this.f10566W = null;
        this.f10560Q = null;
        this.f10561R = null;
        this.f10562S = false;
        this.f10598t0 = false;
        this.f10563T = -1.0f;
        this.f10567X = 0;
        this.f10568Y = false;
        this.f10569Z = false;
        this.f10570a0 = false;
        this.f10573d0 = false;
        this.f10586n0 = false;
        this.f10588o0 = 0;
    }

    public final boolean B() {
        boolean z5;
        if (this.f10559P == null) {
            return false;
        }
        int i6 = this.f10592q0;
        if (i6 != 3 && ((!this.f10568Y || this.f10598t0) && (!this.f10569Z || !this.f10596s0))) {
            if (i6 == 2) {
                int i7 = AbstractC1230sp.f14158a;
                if (i7 >= 23) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                K.W(z5);
                if (i7 >= 23) {
                    try {
                        Cl cl = this.f10548E0;
                        cl.getClass();
                        this.f10546D0 = cl;
                        this.f10590p0 = 0;
                        this.f10592q0 = 0;
                    } catch (PC e) {
                        AbstractC0821jb.A("Failed to update the DRM session, releasing the codec instead.", e);
                        y();
                        return true;
                    }
                }
            }
            Q();
            return false;
        }
        y();
        return true;
    }

    public boolean C(OE oe) {
        return true;
    }

    public final void D(UE ue) {
        this.f10540A0 = ue;
        if (ue.f10407c != -9223372036854775807L) {
            this.f10544C0 = true;
        }
    }

    public final boolean E() {
        if (this.f10594r0) {
            this.f10590p0 = 1;
            if (this.f10569Z) {
                this.f10592q0 = 3;
                return false;
            }
            this.f10592q0 = 2;
            return true;
        }
        Cl cl = this.f10548E0;
        cl.getClass();
        this.f10546D0 = cl;
        this.f10590p0 = 0;
        this.f10592q0 = 0;
        return true;
    }

    public final boolean F() {
        LE le = this.f10559P;
        if (le != null && this.f10590p0 != 2 && !this.f10604w0) {
            int i6 = this.f0;
            YB yb = this.f10549F;
            if (i6 < 0) {
                int b2 = le.b();
                this.f0 = b2;
                if (b2 >= 0) {
                    yb.e = le.a(b2);
                    yb.j();
                }
            }
            if (this.f10590p0 == 1) {
                if (!this.f10573d0) {
                    this.f10596s0 = true;
                    le.h(this.f0, 0, 0L, 4);
                    this.f0 = -1;
                    yb.e = null;
                }
                this.f10590p0 = 2;
                return false;
            }
            if (this.f10571b0) {
                this.f10571b0 = false;
                ByteBuffer byteBuffer = yb.e;
                byteBuffer.getClass();
                byteBuffer.put(f10538F0);
                le.h(this.f0, 38, 0L, 0);
                this.f0 = -1;
                yb.e = null;
                this.f10594r0 = true;
                return true;
            }
            if (this.f10588o0 == 1) {
                int i7 = 0;
                while (true) {
                    A0 a02 = this.f10560Q;
                    a02.getClass();
                    if (i7 >= a02.f7132o.size()) {
                        break;
                    }
                    byte[] bArr = (byte[]) this.f10560Q.f7132o.get(i7);
                    ByteBuffer byteBuffer2 = yb.e;
                    byteBuffer2.getClass();
                    byteBuffer2.put(bArr);
                    i7++;
                }
                this.f10588o0 = 2;
            }
            ByteBuffer byteBuffer3 = yb.e;
            byteBuffer3.getClass();
            int position = byteBuffer3.position();
            C0620es c0620es = this.f10583m;
            c0620es.f12062l = null;
            c0620es.f12061k = null;
            try {
                int e02 = e0(c0620es, yb, 0);
                if (e02 == -3) {
                    if (n()) {
                        this.f10602v0 = this.f10600u0;
                        return false;
                    }
                } else {
                    if (e02 == -5) {
                        if (this.f10588o0 == 2) {
                            yb.j();
                            this.f10588o0 = 1;
                        }
                        L(c0620es);
                        return true;
                    }
                    if (yb.g(4)) {
                        this.f10602v0 = this.f10600u0;
                        if (this.f10588o0 == 2) {
                            yb.j();
                            this.f10588o0 = 1;
                        }
                        this.f10604w0 = true;
                        if (!this.f10594r0) {
                            X();
                            return false;
                        }
                        try {
                            if (!this.f10573d0) {
                                this.f10596s0 = true;
                                le.h(this.f0, 0, 0L, 4);
                                this.f0 = -1;
                                yb.e = null;
                                return false;
                            }
                        } catch (MediaCodec.CryptoException e) {
                            throw g0(e, this.f10555L, false, AbstractC1230sp.p(e.getErrorCode()));
                        }
                    } else {
                        if (!this.f10594r0 && !yb.g(1)) {
                            yb.j();
                            if (this.f10588o0 == 2) {
                                this.f10588o0 = 1;
                            }
                            return true;
                        }
                        boolean g = yb.g(1073741824);
                        C0990nB c0990nB = yb.f11031d;
                        if (g) {
                            if (position == 0) {
                                c0990nB.getClass();
                            } else {
                                if (c0990nB.f13237d == null) {
                                    int[] iArr = new int[1];
                                    c0990nB.f13237d = iArr;
                                    c0990nB.f13240i.numBytesOfClearData = iArr;
                                }
                                int[] iArr2 = c0990nB.f13237d;
                                iArr2[0] = iArr2[0] + position;
                            }
                        }
                        long j6 = yb.g;
                        if (this.f10608y0) {
                            ArrayDeque arrayDeque = this.f10553J;
                            if (!arrayDeque.isEmpty()) {
                                C1199s1 c1199s1 = ((UE) arrayDeque.peekLast()).f10408d;
                                A0 a03 = this.f10555L;
                                a03.getClass();
                                c1199s1.e(j6, a03);
                            } else {
                                C1199s1 c1199s12 = this.f10540A0.f10408d;
                                A0 a04 = this.f10555L;
                                a04.getClass();
                                c1199s12.e(j6, a04);
                            }
                            this.f10608y0 = false;
                        }
                        long max = Math.max(this.f10600u0, j6);
                        this.f10600u0 = max;
                        if (n() || yb.g(536870912)) {
                            this.f10602v0 = max;
                        }
                        yb.l();
                        if (yb.g(268435456)) {
                            S(yb);
                        }
                        w();
                        c0();
                        try {
                            if (g) {
                                le.n(this.f0, c0990nB, j6);
                            } else {
                                int i8 = this.f0;
                                ByteBuffer byteBuffer4 = yb.e;
                                if (byteBuffer4 != null) {
                                    le.h(i8, byteBuffer4.limit(), j6, 0);
                                } else {
                                    throw null;
                                }
                            }
                            this.f0 = -1;
                            yb.e = null;
                            this.f10594r0 = true;
                            this.f10588o0 = 0;
                            this.f10610z0.f9049c++;
                            return true;
                        } catch (MediaCodec.CryptoException e4) {
                            throw g0(e4, this.f10555L, false, AbstractC1230sp.p(e4.getErrorCode()));
                        }
                    }
                }
            } catch (JB e6) {
                T(e6);
                H(0);
                Q();
                return true;
            }
        }
        return false;
    }

    public final boolean G(long j6, long j7) {
        if (j7 >= j6) {
            return false;
        }
        A0 a02 = this.f10556M;
        if (a02 != null && Objects.equals(a02.f7130m, "audio/opus") && j6 - j7 <= 80000) {
            return false;
        }
        return true;
    }

    public final boolean H(int i6) {
        YB yb = this.f10547E;
        C0620es c0620es = this.f10583m;
        c0620es.f12062l = null;
        c0620es.f12061k = null;
        yb.j();
        int e02 = e0(c0620es, yb, i6 | 4);
        if (e02 == -5) {
            L(c0620es);
            return true;
        }
        if (e02 == -4 && yb.g(4)) {
            this.f10604w0 = true;
            X();
            return false;
        }
        return false;
    }

    public final boolean I(A0 a02) {
        if (AbstractC1230sp.f14158a >= 23 && this.f10559P != null && this.f10592q0 != 3 && this.f10593r != 0) {
            float f6 = this.f10558O;
            a02.getClass();
            A0[] a0Arr = this.f10597t;
            a0Arr.getClass();
            float t5 = t(f6, a0Arr);
            float f7 = this.f10563T;
            if (f7 != t5) {
                if (t5 == -1.0f) {
                    N();
                    return false;
                }
                if (f7 != -1.0f || t5 > this.f10545D) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", t5);
                    LE le = this.f10559P;
                    le.getClass();
                    le.i(bundle);
                    this.f10563T = t5;
                }
            }
        }
        return true;
    }

    public abstract int J(C1110q c1110q, A0 a02);

    public abstract LC K(OE oe, A0 a02, A0 a03);

    /* JADX WARN: Code restructure failed: missing block: B:44:0x008b, code lost:
    
        if (E() == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b9, code lost:
    
        if (E() == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00cb, code lost:
    
        if (E() == false) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LC L(C0620es c0620es) {
        boolean z5;
        boolean z6;
        int i6;
        boolean z7 = true;
        this.f10608y0 = true;
        A0 a02 = (A0) c0620es.f12061k;
        a02.getClass();
        String str = a02.f7130m;
        if (str != null) {
            if (str.equals("video/av01") && !a02.f7132o.isEmpty()) {
                S s4 = new S(a02);
                s4.f10054n = null;
                a02 = new A0(s4);
            }
            A0 a03 = a02;
            this.f10548E0 = (Cl) c0620es.f12062l;
            this.f10555L = a03;
            if (this.f10580k0) {
                this.f10584m0 = true;
                return null;
            }
            LE le = this.f10559P;
            if (le == null) {
                this.f10564U = null;
                u();
                return null;
            }
            OE oe = this.f10566W;
            oe.getClass();
            A0 a04 = this.f10560Q;
            a04.getClass();
            Cl cl = this.f10546D0;
            Cl cl2 = this.f10548E0;
            if (cl == cl2) {
                if (cl2 != cl) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5 || AbstractC1230sp.f14158a >= 23) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                K.W(z6);
                LC K5 = K(oe, a04, a03);
                int i7 = K5.f9155d;
                if (i7 != 0) {
                    i6 = 2;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (I(a03)) {
                                this.f10560Q = a03;
                                if (z5) {
                                }
                            }
                            i6 = 16;
                        } else {
                            if (I(a03)) {
                                this.f10586n0 = true;
                                this.f10588o0 = 1;
                                int i8 = this.f10567X;
                                if (i8 != 2 && (i8 != 1 || a03.f7135r != a04.f7135r || a03.f7136s != a04.f7136s)) {
                                    z7 = false;
                                }
                                this.f10571b0 = z7;
                                this.f10560Q = a03;
                                if (z5) {
                                }
                            }
                            i6 = 16;
                        }
                    } else {
                        if (I(a03)) {
                            this.f10560Q = a03;
                            if (!z5) {
                                if (this.f10594r0) {
                                    this.f10590p0 = 1;
                                    if (this.f10569Z) {
                                        this.f10592q0 = 3;
                                    } else {
                                        this.f10592q0 = 1;
                                    }
                                }
                            }
                        }
                        i6 = 16;
                    }
                    if (i7 == 0 && (this.f10559P != le || this.f10592q0 == 3)) {
                        return new LC(oe.f9577a, a04, a03, 0, i6);
                    }
                    return K5;
                }
                N();
                i6 = 0;
                if (i7 == 0) {
                }
                return K5;
            }
            N();
            return new LC(oe.f9577a, a04, a03, 0, 128);
        }
        throw g0(new IllegalArgumentException("Sample MIME type is null."), a02, false, 4005);
    }

    public final void M() {
        this.f10584m0 = false;
        this.f10551H.j();
        this.f10550G.j();
        this.f10582l0 = false;
        this.f10580k0 = false;
        C0586e1 c0586e1 = this.f10554K;
        c0586e1.getClass();
        c0586e1.f11938m = InterfaceC0609eh.f12033a;
        c0586e1.f11937l = 0;
        c0586e1.f11936k = 2;
    }

    public final void N() {
        if (this.f10594r0) {
            this.f10590p0 = 1;
            this.f10592q0 = 3;
        } else {
            y();
            u();
        }
    }

    public abstract KE O(OE oe, A0 a02, float f6);

    public abstract ArrayList P(C1110q c1110q, A0 a02);

    public final void Q() {
        try {
            LE le = this.f10559P;
            K.w(le);
            le.d();
        } finally {
            z();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0260  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R(OE oe) {
        float t5;
        long j6;
        boolean z5;
        int i6;
        boolean z6;
        boolean z7;
        boolean z8;
        float f6;
        int i7;
        int i8;
        String str;
        AbstractC1191ru abstractC1191ru;
        int i9;
        int i10;
        String str2;
        String str3;
        int i11;
        int i12;
        A0 a02 = this.f10555L;
        a02.getClass();
        String str4 = oe.f9577a;
        int i13 = AbstractC1230sp.f14158a;
        if (i13 < 23) {
            t5 = -1.0f;
        } else {
            float f7 = this.f10558O;
            A0[] a0Arr = this.f10597t;
            a0Arr.getClass();
            t5 = t(f7, a0Arr);
        }
        if (t5 <= this.f10545D) {
            t5 = -1.0f;
        }
        x(a02);
        f0();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        KE O5 = O(oe, a02, t5);
        if (i13 >= 31) {
            OD od = this.f10589p;
            od.getClass();
            RE.a(O5, od);
        }
        try {
            Trace.beginSection("createCodec:" + str4);
            LE a6 = this.f10541B.a(O5);
            this.f10559P = a6;
            QE.a(a6, new TE(this));
            Trace.endSection();
            f0();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!oe.c(a02)) {
                StringBuilder sb = new StringBuilder();
                sb.append("id=");
                sb.append(a02.f7120a);
                sb.append(", mimeType=");
                sb.append(a02.f7130m);
                String str5 = a02.f7129l;
                if (str5 != null) {
                    sb.append(", container=");
                    sb.append(str5);
                }
                int i14 = a02.f7126i;
                if (i14 != -1) {
                    sb.append(", bitrate=");
                    sb.append(i14);
                }
                String str6 = a02.f7127j;
                if (str6 != null) {
                    sb.append(", codecs=");
                    sb.append(str6);
                }
                C0995nG c0995nG = a02.f7133p;
                if (c0995nG != null) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int i15 = 0;
                    while (i15 < c0995nG.f13246n) {
                        UUID uuid = c0995nG.f13243k[i15].f11191l;
                        if (uuid.equals(AbstractC0598eD.f11997b)) {
                            linkedHashSet.add("cenc");
                        } else if (uuid.equals(AbstractC0598eD.f11998c)) {
                            linkedHashSet.add("clearkey");
                        } else if (uuid.equals(AbstractC0598eD.e)) {
                            linkedHashSet.add("playready");
                        } else if (uuid.equals(AbstractC0598eD.f11999d)) {
                            linkedHashSet.add("widevine");
                        } else if (uuid.equals(AbstractC0598eD.f11996a)) {
                            linkedHashSet.add("universal");
                        } else {
                            i12 = i15;
                            linkedHashSet.add("unknown (" + uuid.toString() + ")");
                            i15 = i12 + 1;
                        }
                        i12 = i15;
                        i15 = i12 + 1;
                    }
                    sb.append(", drm=[");
                    At.B(sb, linkedHashSet.iterator(), ",");
                    sb.append(']');
                }
                int i16 = a02.f7135r;
                if (i16 != -1 && (i11 = a02.f7136s) != -1) {
                    sb.append(", res=");
                    sb.append(i16);
                    sb.append("x");
                    sb.append(i11);
                }
                PD pd = a02.f7142y;
                if (pd != null) {
                    int i17 = pd.f9708f;
                    int i18 = pd.e;
                    if ((i18 != -1 && i17 != -1) || pd.c()) {
                        sb.append(", color=");
                        if (pd.c()) {
                            String f8 = PD.f(pd.f9704a);
                            j6 = elapsedRealtime;
                            String e = PD.e(pd.f9705b);
                            String g = PD.g(pd.f9706c);
                            Locale locale = Locale.US;
                            str2 = f8 + "/" + e + "/" + g;
                        } else {
                            j6 = elapsedRealtime;
                            str2 = "NA/NA/NA";
                        }
                        if (i18 != -1 && i17 != -1) {
                            str3 = i18 + "/" + i17;
                        } else {
                            str3 = "NA/NA";
                        }
                        sb.append(str2 + "/" + str3);
                        f6 = a02.f7137t;
                        if (f6 != -1.0f) {
                            sb.append(", fps=");
                            sb.append(f6);
                        }
                        i7 = a02.f7143z;
                        if (i7 != -1) {
                            sb.append(", channels=");
                            sb.append(i7);
                        }
                        i8 = a02.f7112A;
                        if (i8 != -1) {
                            sb.append(", sample_rate=");
                            sb.append(i8);
                        }
                        str = a02.f7123d;
                        if (str != null) {
                            sb.append(", language=");
                            sb.append(str);
                        }
                        abstractC1191ru = a02.f7122c;
                        if (abstractC1191ru.isEmpty()) {
                            sb.append(", labels=[");
                            z5 = false;
                            At.B(sb, abstractC1191ru.listIterator(0), ",");
                            sb.append("]");
                        } else {
                            z5 = false;
                        }
                        i9 = a02.e;
                        if (i9 != 0) {
                            sb.append(", selectionFlags=[");
                            ArrayList arrayList = new ArrayList();
                            if ((i9 & 1) != 0) {
                                arrayList.add("default");
                            }
                            if ((i9 & 2) != 0) {
                                arrayList.add("forced");
                            }
                            At.B(sb, arrayList.iterator(), ",");
                            sb.append("]");
                        }
                        i10 = a02.f7124f;
                        if (i10 != 0) {
                            sb.append(", roleFlags=[");
                            ArrayList arrayList2 = new ArrayList();
                            if ((i10 & 1) != 0) {
                                arrayList2.add("main");
                            }
                            if ((i10 & 2) != 0) {
                                arrayList2.add("alt");
                            }
                            if ((i10 & 4) != 0) {
                                arrayList2.add("supplementary");
                            }
                            if ((i10 & 8) != 0) {
                                arrayList2.add("commentary");
                            }
                            if ((i10 & 16) != 0) {
                                arrayList2.add("dub");
                            }
                            if ((i10 & 32) != 0) {
                                arrayList2.add("emergency");
                            }
                            if ((i10 & 64) != 0) {
                                arrayList2.add("caption");
                            }
                            if ((i10 & 128) != 0) {
                                arrayList2.add("subtitle");
                            }
                            if ((i10 & 256) != 0) {
                                arrayList2.add("sign");
                            }
                            if ((i10 & 512) != 0) {
                                arrayList2.add("describes-video");
                            }
                            if ((i10 & 1024) != 0) {
                                arrayList2.add("describes-music");
                            }
                            if ((i10 & 2048) != 0) {
                                arrayList2.add("enhanced-intelligibility");
                            }
                            if ((i10 & 4096) != 0) {
                                arrayList2.add("transcribes-dialog");
                            }
                            if ((i10 & 8192) != 0) {
                                arrayList2.add("easy-read");
                            }
                            if ((i10 & 16384) != 0) {
                                arrayList2.add("trick-play");
                            }
                            At.B(sb, arrayList2.iterator(), ",");
                            sb.append("]");
                        }
                        String sb2 = sb.toString();
                        Locale locale2 = Locale.US;
                        AbstractC0821jb.x("Format exceeds selected codec's capabilities [" + sb2 + ", " + str4 + "]");
                    }
                }
                j6 = elapsedRealtime;
                f6 = a02.f7137t;
                if (f6 != -1.0f) {
                }
                i7 = a02.f7143z;
                if (i7 != -1) {
                }
                i8 = a02.f7112A;
                if (i8 != -1) {
                }
                str = a02.f7123d;
                if (str != null) {
                }
                abstractC1191ru = a02.f7122c;
                if (abstractC1191ru.isEmpty()) {
                }
                i9 = a02.e;
                if (i9 != 0) {
                }
                i10 = a02.f7124f;
                if (i10 != 0) {
                }
                String sb22 = sb.toString();
                Locale locale22 = Locale.US;
                AbstractC0821jb.x("Format exceeds selected codec's capabilities [" + sb22 + ", " + str4 + "]");
            } else {
                j6 = elapsedRealtime;
                z5 = false;
            }
            this.f10566W = oe;
            this.f10563T = t5;
            this.f10560Q = a02;
            int i19 = AbstractC1230sp.f14158a;
            if (i19 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str4)) {
                String str7 = AbstractC1230sp.f14161d;
                if (str7.startsWith("SM-T585") || str7.startsWith("SM-A510") || str7.startsWith("SM-A520") || str7.startsWith("SM-J700")) {
                    i6 = 2;
                    this.f10567X = i6;
                    this.f10560Q.getClass();
                    if (i19 != 29 && "c2.android.aac.decoder".equals(str4)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    this.f10568Y = z6;
                    if (i19 <= 23 || !"OMX.google.vorbis.decoder".equals(str4)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    this.f10569Z = z7;
                    if (i19 != 21 && "OMX.google.aac.decoder".equals(str4)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    this.f10570a0 = z8;
                    String str8 = oe.f9577a;
                    if ((i19 <= 25 && "OMX.rk.video_decoder.avc".equals(str8)) || ((i19 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str8) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str8) || "OMX.bcm.vdec.avc.tunnel".equals(str8) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str8) || "OMX.bcm.vdec.hevc.tunnel".equals(str8) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str8))) || ("Amazon".equals(AbstractC1230sp.f14160c) && "AFTS".equals(AbstractC1230sp.f14161d) && oe.f9581f))) {
                        z5 = true;
                    }
                    this.f10573d0 = z5;
                    this.f10559P.getClass();
                    if (this.f10593r == 2) {
                        f0();
                        this.f10574e0 = SystemClock.elapsedRealtime() + 1000;
                    }
                    this.f10610z0.f9047a++;
                    U(elapsedRealtime2, elapsedRealtime2 - j6, str4);
                }
            }
            if (i19 < 24 && ("OMX.Nvidia.h264.decode".equals(str4) || "OMX.Nvidia.h264.decode.secure".equals(str4))) {
                String str9 = AbstractC1230sp.f14159b;
                if ("flounder".equals(str9) || "flounder_lte".equals(str9) || "grouper".equals(str9) || "tilapia".equals(str9)) {
                    i6 = 1;
                    this.f10567X = i6;
                    this.f10560Q.getClass();
                    if (i19 != 29) {
                    }
                    z6 = false;
                    this.f10568Y = z6;
                    if (i19 <= 23) {
                    }
                    z7 = false;
                    this.f10569Z = z7;
                    if (i19 != 21) {
                    }
                    z8 = false;
                    this.f10570a0 = z8;
                    String str82 = oe.f9577a;
                    if (i19 <= 25) {
                        z5 = true;
                        this.f10573d0 = z5;
                        this.f10559P.getClass();
                        if (this.f10593r == 2) {
                        }
                        this.f10610z0.f9047a++;
                        U(elapsedRealtime2, elapsedRealtime2 - j6, str4);
                    }
                    z5 = true;
                    this.f10573d0 = z5;
                    this.f10559P.getClass();
                    if (this.f10593r == 2) {
                    }
                    this.f10610z0.f9047a++;
                    U(elapsedRealtime2, elapsedRealtime2 - j6, str4);
                }
            }
            i6 = 0;
            this.f10567X = i6;
            this.f10560Q.getClass();
            if (i19 != 29) {
            }
            z6 = false;
            this.f10568Y = z6;
            if (i19 <= 23) {
            }
            z7 = false;
            this.f10569Z = z7;
            if (i19 != 21) {
            }
            z8 = false;
            this.f10570a0 = z8;
            String str822 = oe.f9577a;
            if (i19 <= 25) {
            }
            z5 = true;
            this.f10573d0 = z5;
            this.f10559P.getClass();
            if (this.f10593r == 2) {
            }
            this.f10610z0.f9047a++;
            U(elapsedRealtime2, elapsedRealtime2 - j6, str4);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public abstract void S(YB yb);

    public abstract void T(Exception exc);

    public abstract void U(long j6, long j7, String str);

    public abstract void V(String str);

    public abstract void W(A0 a02, MediaFormat mediaFormat);

    public final void X() {
        int i6 = this.f10592q0;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    this.f10606x0 = true;
                    Z();
                    return;
                } else {
                    y();
                    u();
                    return;
                }
            }
            Q();
            Cl cl = this.f10548E0;
            cl.getClass();
            this.f10546D0 = cl;
            this.f10590p0 = 0;
            this.f10592q0 = 0;
            return;
        }
        Q();
    }

    public abstract void Y();

    public void Z() {
    }

    public abstract boolean a0(long j6, long j7, LE le, ByteBuffer byteBuffer, int i6, int i7, int i8, long j8, boolean z5, boolean z6, A0 a02);

    public boolean b0(A0 a02) {
        return false;
    }

    public abstract void d();

    public NE d0(IllegalStateException illegalStateException, OE oe) {
        return new NE(illegalStateException, oe);
    }

    public abstract void e();

    public final int e0(C0620es c0620es, YB yb, int i6) {
        PF pf = this.f10595s;
        pf.getClass();
        int c6 = pf.c(c0620es, yb, i6);
        if (c6 == -4) {
            if (yb.g(4)) {
                this.f10603w = Long.MIN_VALUE;
                if (this.f10605x) {
                    return -4;
                }
                return -3;
            }
            long j6 = yb.g + this.f10599u;
            yb.g = j6;
            this.f10603w = Math.max(this.f10603w, j6);
            return c6;
        }
        if (c6 == -5) {
            A0 a02 = (A0) c0620es.f12061k;
            a02.getClass();
            long j7 = a02.f7134q;
            if (j7 != Long.MAX_VALUE) {
                S s4 = new S(a02);
                s4.f10056p = j7 + this.f10599u;
                c0620es.f12061k = new A0(s4);
                return -5;
            }
        }
        return c6;
    }

    public final void f0() {
        this.f10591q.getClass();
    }

    public abstract void g();

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PC g0(Exception exc, A0 a02, boolean z5, int i6) {
        int i7;
        int i8;
        if (a02 != null && !this.f10607y) {
            this.f10607y = true;
            try {
                i7 = s(a02) & 7;
            } catch (PC unused) {
            } finally {
                this.f10607y = false;
            }
            String o5 = o();
            int i9 = this.f10587o;
            if (a02 != null) {
                i8 = 4;
            } else {
                i8 = i7;
            }
            return new PC(1, exc, i6, o5, i9, a02, i8, z5);
        }
        i7 = 4;
        String o52 = o();
        int i92 = this.f10587o;
        if (a02 != null) {
        }
        return new PC(1, exc, i6, o52, i92, a02, i8, z5);
    }

    public abstract void h();

    public InterfaceC0816jD h0() {
        return null;
    }

    public final void i0() {
        this.f10585n.getClass();
    }

    public final void j() {
        boolean z5;
        if (this.f10593r == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        d();
    }

    public final PF j0() {
        return this.f10595s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        if (r2 >= r0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(A0[] a0Arr, PF pf, long j6, long j7) {
        K.W(!this.f10605x);
        this.f10595s = pf;
        if (this.f10603w == Long.MIN_VALUE) {
            this.f10603w = j6;
        }
        this.f10597t = a0Arr;
        this.f10599u = j7;
        if (this.f10540A0.f10407c == -9223372036854775807L) {
            D(new UE(-9223372036854775807L, j6, j7));
            return;
        }
        ArrayDeque arrayDeque = this.f10553J;
        if (arrayDeque.isEmpty()) {
            long j8 = this.f10600u0;
            if (j8 != -9223372036854775807L) {
                long j9 = this.f10542B0;
                if (j9 != -9223372036854775807L) {
                }
            }
            D(new UE(-9223372036854775807L, j6, j7));
            if (this.f10540A0.f10407c != -9223372036854775807L) {
                Y();
                return;
            }
            return;
        }
        arrayDeque.add(new UE(this.f10600u0, j6, j7));
    }

    public final void k0() {
        synchronized (this.f10579k) {
            this.f10539A = null;
        }
    }

    public final void l() {
        boolean z5;
        if (this.f10593r == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        C0620es c0620es = this.f10583m;
        c0620es.f12062l = null;
        c0620es.f12061k = null;
        e();
    }

    public void m(float f6, float f7) {
        this.f10558O = f7;
        I(this.f10560Q);
    }

    public void m0() {
        this.f10555L = null;
        D(UE.e);
        this.f10553J.clear();
        B();
    }

    public final boolean n() {
        if (this.f10603w == Long.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public abstract void n0(boolean z5, boolean z6);

    public abstract String o();

    /* JADX WARN: Code restructure failed: missing block: B:129:0x0340, code lost:
    
        r16 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0342, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0307, code lost:
    
        if (r19.f10556M != null) goto L200;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x03c3 A[Catch: IllegalStateException -> 0x03c5, DONT_GENERATE, TRY_LEAVE, TryCatch #6 {IllegalStateException -> 0x03c5, blocks: (B:24:0x03c0, B:25:0x03c2, B:26:0x03c3, B:23:0x03bd), top: B:22:0x03bd }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0406  */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Throwable, android.media.MediaFormat, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void p(long j6, long j7) {
        boolean z5;
        char c6;
        boolean z6;
        NE d02;
        int i6;
        ?? r02;
        ?? r32;
        boolean z7;
        boolean z8;
        boolean a02;
        int p5;
        boolean z9;
        boolean z10;
        boolean z11 = true;
        try {
            if (this.f10606x0) {
                Z();
                return;
            }
            int i7 = 2;
            if (this.f10555L != null || H(2)) {
                u();
                Throwable th = null;
                int i8 = 4;
                try {
                    if (this.f10580k0) {
                        try {
                            Trace.beginSection("bypassRender");
                            while (true) {
                                K.W(this.f10606x0 ^ z11);
                                JE je = this.f10551H;
                                if (je.o()) {
                                    ByteBuffer byteBuffer = je.e;
                                    int i9 = this.f10575g0;
                                    int i10 = je.f8861k;
                                    long j8 = je.g;
                                    boolean G4 = G(this.f10601v, je.f8860j);
                                    boolean g = this.f10551H.g(i8);
                                    A0 a03 = this.f10556M;
                                    if (a03 != null) {
                                        r02 = th;
                                        if (a0(j6, j7, null, byteBuffer, i9, 0, i10, j8, G4, g, a03)) {
                                            v(this.f10551H.f8860j);
                                            this.f10551H.j();
                                        } else {
                                            z5 = true;
                                            break;
                                        }
                                    } else {
                                        throw th;
                                    }
                                } else {
                                    r02 = th;
                                }
                                if (this.f10604w0) {
                                    z5 = true;
                                    this.f10606x0 = true;
                                    break;
                                }
                                z5 = true;
                                try {
                                    if (this.f10582l0) {
                                        K.W(this.f10551H.n(this.f10550G));
                                        r32 = 0;
                                        this.f10582l0 = false;
                                    } else {
                                        r32 = 0;
                                    }
                                    if (this.f10584m0) {
                                        if (!this.f10551H.o()) {
                                            M();
                                            this.f10584m0 = r32;
                                            u();
                                            if (!this.f10580k0) {
                                                break;
                                            }
                                        } else {
                                            th = r02;
                                            z11 = true;
                                            i8 = 4;
                                        }
                                    }
                                    K.W(!this.f10604w0);
                                    C0620es c0620es = this.f10583m;
                                    c0620es.f12062l = r02;
                                    c0620es.f12061k = r02;
                                    this.f10550G.j();
                                    do {
                                        this.f10550G.j();
                                        int e02 = e0(c0620es, this.f10550G, r32);
                                        if (e02 != -5) {
                                            if (e02 != -4) {
                                                if (n()) {
                                                    this.f10602v0 = this.f10600u0;
                                                }
                                                i8 = 4;
                                            } else {
                                                YB yb = this.f10550G;
                                                i8 = 4;
                                                if (yb.g(4)) {
                                                    this.f10604w0 = true;
                                                    this.f10602v0 = this.f10600u0;
                                                    break;
                                                }
                                                long max = Math.max(this.f10600u0, yb.g);
                                                this.f10600u0 = max;
                                                if (n() || this.f10549F.g(536870912)) {
                                                    this.f10602v0 = max;
                                                }
                                                if (this.f10608y0) {
                                                    A0 a04 = this.f10555L;
                                                    if (a04 != null) {
                                                        this.f10556M = a04;
                                                        if (Objects.equals(a04.f7130m, "audio/opus") && !this.f10556M.f7132o.isEmpty()) {
                                                            byte[] bArr = (byte[]) this.f10556M.f7132o.get(r32);
                                                            int i11 = (bArr[10] & 255) | ((bArr[11] & 255) << 8);
                                                            A0 a05 = this.f10556M;
                                                            if (a05 != null) {
                                                                S s4 = new S(a05);
                                                                s4.f10038B = i11;
                                                                this.f10556M = new A0(s4);
                                                            } else {
                                                                throw r02;
                                                            }
                                                        }
                                                        W(this.f10556M, r02);
                                                        this.f10608y0 = r32;
                                                    } else {
                                                        throw r02;
                                                    }
                                                }
                                                this.f10550G.l();
                                                A0 a06 = this.f10556M;
                                                if (a06 != null && Objects.equals(a06.f7130m, "audio/opus")) {
                                                    YB yb2 = this.f10550G;
                                                    if (yb2.g(268435456)) {
                                                        yb2.f11030c = this.f10556M;
                                                        S(yb2);
                                                    }
                                                    long j9 = this.f10601v;
                                                    YB yb3 = this.f10550G;
                                                    if (j9 - yb3.g <= 80000) {
                                                        z7 = true;
                                                    } else {
                                                        z7 = false;
                                                    }
                                                    if (z7) {
                                                        C0586e1 c0586e1 = this.f10554K;
                                                        A0 a07 = this.f10556M;
                                                        if (a07 != null) {
                                                            c0586e1.c(yb3, a07.f7132o);
                                                        } else {
                                                            throw r02;
                                                        }
                                                    }
                                                }
                                                JE je2 = this.f10551H;
                                                if (je2.o()) {
                                                    long j10 = this.f10601v;
                                                    if (G(j10, je2.f8860j) != G(j10, this.f10550G.g)) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            i8 = 4;
                                            L(c0620es);
                                            break;
                                        }
                                    } while (this.f10551H.n(this.f10550G));
                                    this.f10582l0 = true;
                                    JE je3 = this.f10551H;
                                    if (je3.o()) {
                                        je3.l();
                                    }
                                    if (!this.f10551H.o() && !this.f10604w0 && !this.f10584m0) {
                                        break;
                                    }
                                    th = r02;
                                    z11 = true;
                                } catch (IllegalStateException e) {
                                    e = e;
                                    c6 = 0;
                                    int i12 = AbstractC1230sp.f14158a;
                                    z6 = e instanceof MediaCodec.CodecException;
                                    if (!z6) {
                                        StackTraceElement[] stackTrace = e.getStackTrace();
                                        if (stackTrace.length <= 0 || !stackTrace[c6].getClassName().equals("android.media.MediaCodec")) {
                                            throw e;
                                        }
                                    }
                                    T(e);
                                    if (z6 || !((MediaCodec.CodecException) e).isRecoverable()) {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        y();
                                    }
                                    d02 = d0(e, this.f10566W);
                                    if (d02.f9451k == 1101) {
                                        i6 = 4006;
                                    } else {
                                        i6 = 4003;
                                    }
                                    throw g0(d02, this.f10555L, z5, i6);
                                }
                            }
                            Trace.endSection();
                            c6 = 0;
                        } catch (IllegalStateException e4) {
                            e = e4;
                            z5 = true;
                        }
                    } else {
                        z5 = true;
                        boolean z12 = false;
                        try {
                            if (this.f10559P != null) {
                                try {
                                    f0();
                                    SystemClock.elapsedRealtime();
                                    Trace.beginSection("drainAndFeed");
                                    while (true) {
                                        LE le = this.f10559P;
                                        if (le != null) {
                                            if (this.f10575g0 >= 0) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            if (!z8) {
                                                if (this.f10570a0 && this.f10596s0) {
                                                    try {
                                                        p5 = le.p(this.f10552I);
                                                    } catch (IllegalStateException unused) {
                                                        X();
                                                        if (this.f10606x0) {
                                                            y();
                                                        }
                                                        c6 = 0;
                                                        do {
                                                        } while (F());
                                                        Trace.endSection();
                                                        z5 = true;
                                                        synchronized (this.f10610z0) {
                                                        }
                                                    }
                                                } else {
                                                    p5 = le.p(this.f10552I);
                                                }
                                                if (p5 < 0) {
                                                    if (p5 == -2) {
                                                        this.f10598t0 = z5;
                                                        LE le2 = this.f10559P;
                                                        if (le2 != null) {
                                                            MediaFormat f6 = le2.f();
                                                            if (this.f10567X != 0 && f6.getInteger("width") == 32 && f6.getInteger("height") == 32) {
                                                                this.f10572c0 = z5;
                                                            } else {
                                                                this.f10561R = f6;
                                                                this.f10562S = z5;
                                                            }
                                                        } else {
                                                            throw null;
                                                        }
                                                    } else if (this.f10573d0 && (this.f10604w0 || this.f10590p0 == i7)) {
                                                        X();
                                                    }
                                                } else if (this.f10572c0) {
                                                    this.f10572c0 = z12;
                                                    le.c(p5);
                                                } else {
                                                    MediaCodec.BufferInfo bufferInfo = this.f10552I;
                                                    if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                                                        X();
                                                        break;
                                                    }
                                                    this.f10575g0 = p5;
                                                    ByteBuffer y5 = le.y(p5);
                                                    this.f10576h0 = y5;
                                                    if (y5 != null) {
                                                        y5.position(this.f10552I.offset);
                                                        ByteBuffer byteBuffer2 = this.f10576h0;
                                                        MediaCodec.BufferInfo bufferInfo2 = this.f10552I;
                                                        byteBuffer2.limit(bufferInfo2.offset + bufferInfo2.size);
                                                    }
                                                    long j11 = this.f10552I.presentationTimeUs;
                                                    if (j11 < this.f10601v) {
                                                        z9 = true;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                    this.f10577i0 = z9;
                                                    long j12 = this.f10602v0;
                                                    if (j12 != -9223372036854775807L && j12 <= j11) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    this.f10578j0 = z10;
                                                    A0 a08 = (A0) this.f10540A0.f10408d.c(j11);
                                                    if (a08 == null && this.f10544C0 && this.f10561R != null) {
                                                        a08 = (A0) this.f10540A0.f10408d.b();
                                                    }
                                                    if (a08 != null) {
                                                        this.f10556M = a08;
                                                    } else if (this.f10562S) {
                                                    }
                                                    A0 a09 = this.f10556M;
                                                    if (a09 != null) {
                                                        W(a09, this.f10561R);
                                                        this.f10562S = z12;
                                                        this.f10544C0 = z12;
                                                    } else {
                                                        throw null;
                                                    }
                                                }
                                            }
                                            if (this.f10570a0 && this.f10596s0) {
                                                try {
                                                    ByteBuffer byteBuffer3 = this.f10576h0;
                                                    int i13 = this.f10575g0;
                                                    MediaCodec.BufferInfo bufferInfo3 = this.f10552I;
                                                    int i14 = bufferInfo3.flags;
                                                    long j13 = bufferInfo3.presentationTimeUs;
                                                    boolean z13 = this.f10577i0;
                                                    boolean z14 = this.f10578j0;
                                                    A0 a010 = this.f10556M;
                                                    if (a010 == null) {
                                                        break;
                                                    }
                                                    c6 = 0;
                                                    try {
                                                        a02 = a0(j6, j7, le, byteBuffer3, i13, i14, 1, j13, z13, z14, a010);
                                                    } catch (IllegalStateException unused2) {
                                                    }
                                                } catch (IllegalStateException unused3) {
                                                    c6 = 0;
                                                }
                                                X();
                                                if (this.f10606x0) {
                                                    y();
                                                }
                                            } else {
                                                c6 = 0;
                                                ByteBuffer byteBuffer4 = this.f10576h0;
                                                int i15 = this.f10575g0;
                                                MediaCodec.BufferInfo bufferInfo4 = this.f10552I;
                                                int i16 = bufferInfo4.flags;
                                                long j14 = bufferInfo4.presentationTimeUs;
                                                boolean z15 = this.f10577i0;
                                                boolean z16 = this.f10578j0;
                                                A0 a011 = this.f10556M;
                                                if (a011 != null) {
                                                    a02 = a0(j6, j7, le, byteBuffer4, i15, i16, 1, j14, z15, z16, a011);
                                                } else {
                                                    throw null;
                                                }
                                            }
                                            if (!a02) {
                                                break;
                                            }
                                            v(this.f10552I.presentationTimeUs);
                                            int i17 = this.f10552I.flags & 4;
                                            this.f10575g0 = -1;
                                            this.f10576h0 = null;
                                            if (i17 != 0) {
                                                X();
                                                break;
                                            } else {
                                                z5 = true;
                                                z12 = false;
                                                i7 = 2;
                                            }
                                        } else {
                                            throw null;
                                        }
                                    }
                                    do {
                                    } while (F());
                                    Trace.endSection();
                                    z5 = true;
                                } catch (IllegalStateException e6) {
                                    e = e6;
                                    c6 = 0;
                                    z5 = true;
                                    int i122 = AbstractC1230sp.f14158a;
                                    z6 = e instanceof MediaCodec.CodecException;
                                    if (!z6) {
                                    }
                                    T(e);
                                    if (z6) {
                                    }
                                    z5 = false;
                                    if (z5) {
                                    }
                                    d02 = d0(e, this.f10566W);
                                    if (d02.f9451k == 1101) {
                                    }
                                    throw g0(d02, this.f10555L, z5, i6);
                                }
                            } else {
                                c6 = 0;
                                KC kc = this.f10610z0;
                                int i18 = kc.f9050d;
                                PF pf = this.f10595s;
                                pf.getClass();
                                kc.f9050d = i18 + pf.b(j6 - this.f10599u);
                                z5 = true;
                                try {
                                    H(1);
                                } catch (IllegalStateException e7) {
                                    e = e7;
                                    int i1222 = AbstractC1230sp.f14158a;
                                    z6 = e instanceof MediaCodec.CodecException;
                                    if (!z6) {
                                    }
                                    T(e);
                                    if (z6) {
                                    }
                                    z5 = false;
                                    if (z5) {
                                    }
                                    d02 = d0(e, this.f10566W);
                                    if (d02.f9451k == 1101) {
                                    }
                                    throw g0(d02, this.f10555L, z5, i6);
                                }
                            }
                        } catch (IllegalStateException e8) {
                            e = e8;
                        }
                    }
                    synchronized (this.f10610z0) {
                    }
                } catch (IllegalStateException e9) {
                    e = e9;
                }
            }
        } catch (IllegalStateException e10) {
            e = e10;
            z5 = true;
        }
    }

    public void p0(long j6, boolean z5) {
        this.f10604w0 = false;
        this.f10606x0 = false;
        if (this.f10580k0) {
            this.f10551H.j();
            this.f10550G.j();
            this.f10582l0 = false;
            C0586e1 c0586e1 = this.f10554K;
            c0586e1.getClass();
            c0586e1.f11938m = InterfaceC0609eh.f12033a;
            c0586e1.f11937l = 0;
            c0586e1.f11936k = 2;
        } else if (B()) {
            u();
        }
        C1199s1 c1199s1 = this.f10540A0.f10408d;
        if (c1199s1.a() > 0) {
            this.f10608y0 = true;
        }
        c1199s1.f();
        this.f10553J.clear();
    }

    public abstract boolean q();

    public boolean r() {
        boolean a6;
        if (this.f10555L != null) {
            if (n()) {
                a6 = this.f10605x;
            } else {
                PF pf = this.f10595s;
                pf.getClass();
                a6 = pf.a();
            }
            if (a6 || this.f10575g0 >= 0) {
                return true;
            }
            if (this.f10574e0 != -9223372036854775807L) {
                f0();
                if (SystemClock.elapsedRealtime() < this.f10574e0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int s(A0 a02) {
        try {
            return J(this.f10543C, a02);
        } catch (YE e) {
            throw g0(e, a02, false, 4002);
        }
    }

    public abstract float t(float f6, A0[] a0Arr);

    /* JADX WARN: Removed duplicated region for block: B:58:0x00ea A[Catch: SE -> 0x0056, TryCatch #3 {SE -> 0x0056, blocks: (B:97:0x0052, B:29:0x0059, B:31:0x005e, B:86:0x0062, B:88:0x0078, B:89:0x0086, B:33:0x0092, B:35:0x009a, B:37:0x009e, B:38:0x00a5, B:40:0x00a9, B:42:0x00b2, B:56:0x00d0, B:58:0x00ea, B:59:0x0102, B:64:0x0109, B:65:0x010b, B:66:0x00ed, B:78:0x010c, B:80:0x010d, B:82:0x0110, B:83:0x0111, B:84:0x0119, B:93:0x0089, B:94:0x0091, B:95:0x011a, B:52:0x00bf, B:68:0x00cf, B:45:0x00b8), top: B:96:0x0052, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ed A[Catch: SE -> 0x0056, TryCatch #3 {SE -> 0x0056, blocks: (B:97:0x0052, B:29:0x0059, B:31:0x005e, B:86:0x0062, B:88:0x0078, B:89:0x0086, B:33:0x0092, B:35:0x009a, B:37:0x009e, B:38:0x00a5, B:40:0x00a9, B:42:0x00b2, B:56:0x00d0, B:58:0x00ea, B:59:0x0102, B:64:0x0109, B:65:0x010b, B:66:0x00ed, B:78:0x010c, B:80:0x010d, B:82:0x0110, B:83:0x0111, B:84:0x0119, B:93:0x0089, B:94:0x0091, B:95:0x011a, B:52:0x00bf, B:68:0x00cf, B:45:0x00b8), top: B:96:0x0052, inners: #0, #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u() {
        A0 a02;
        boolean z5;
        SE se;
        if (this.f10559P == null && !this.f10580k0 && (a02 = this.f10555L) != null) {
            if (this.f10548E0 == null && b0(a02)) {
                z5 = true;
            } else {
                z5 = false;
            }
            String str = a02.f7130m;
            if (z5) {
                M();
                boolean equals = "audio/mp4a-latm".equals(str);
                JE je = this.f10551H;
                if (!equals && !"audio/mpeg".equals(str) && !"audio/opus".equals(str)) {
                    je.f8862l = 1;
                } else {
                    je.f8862l = 32;
                }
                this.f10580k0 = true;
                return;
            }
            Cl cl = this.f10548E0;
            this.f10546D0 = cl;
            if (cl != null) {
                int i6 = DE.f7621a;
            }
            if (cl != null) {
                try {
                    K.w(str);
                } catch (SE e) {
                    throw g0(e, a02, false, 4001);
                }
            }
            A0 a03 = this.f10555L;
            if (a03 != null) {
                if (this.f10564U == null) {
                    try {
                        ArrayList P5 = P(this.f10543C, a03);
                        P5.isEmpty();
                        this.f10564U = new ArrayDeque();
                        if (!P5.isEmpty()) {
                            this.f10564U.add((OE) P5.get(0));
                        }
                        this.f10565V = null;
                    } catch (YE e4) {
                        throw new SE(a03, e4, -49998);
                    }
                }
                if (!this.f10564U.isEmpty()) {
                    ArrayDeque arrayDeque = this.f10564U;
                    if (arrayDeque != null) {
                        OE oe = (OE) arrayDeque.peekFirst();
                        while (this.f10559P == null) {
                            OE oe2 = (OE) arrayDeque.peekFirst();
                            if (oe2 != null) {
                                if (C(oe2)) {
                                    try {
                                        R(oe2);
                                    } catch (Exception e6) {
                                        if (oe2 == oe) {
                                            try {
                                                AbstractC0821jb.x("Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                                                Thread.sleep(50L);
                                                R(oe2);
                                            } catch (Exception e7) {
                                                AbstractC0821jb.A("Failed to initialize decoder: ".concat(oe2.f9577a), e7);
                                                arrayDeque.removeFirst();
                                                SE se2 = new SE(a03, e7, oe2);
                                                T(se2);
                                                se = this.f10565V;
                                                if (se != null) {
                                                    this.f10565V = se2;
                                                } else {
                                                    this.f10565V = new SE(se.getMessage(), se.getCause(), se.f10111k, se.f10112l, se.f10113m);
                                                }
                                                if (!arrayDeque.isEmpty()) {
                                                    throw this.f10565V;
                                                }
                                            }
                                        } else {
                                            throw e6;
                                            break;
                                        }
                                        AbstractC0821jb.A("Failed to initialize decoder: ".concat(oe2.f9577a), e7);
                                        arrayDeque.removeFirst();
                                        SE se22 = new SE(a03, e7, oe2);
                                        T(se22);
                                        se = this.f10565V;
                                        if (se != null) {
                                        }
                                        if (!arrayDeque.isEmpty()) {
                                        }
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                throw null;
                            }
                        }
                        this.f10564U = null;
                        return;
                    }
                    throw null;
                }
                throw new SE(a03, (YE) null, -49999);
            }
            throw null;
        }
    }

    public void v(long j6) {
        this.f10542B0 = j6;
        while (true) {
            ArrayDeque arrayDeque = this.f10553J;
            if (!arrayDeque.isEmpty() && j6 >= ((UE) arrayDeque.peek()).f10405a) {
                UE ue = (UE) arrayDeque.poll();
                ue.getClass();
                D(ue);
                Y();
            } else {
                return;
            }
        }
    }

    public void x(A0 a02) {
    }

    public final void y() {
        try {
            LE le = this.f10559P;
            if (le != null) {
                le.l();
                this.f10610z0.f9048b++;
                OE oe = this.f10566W;
                if (oe != null) {
                    V(oe.f9577a);
                } else {
                    throw null;
                }
            }
            this.f10559P = null;
            this.f10546D0 = null;
            A();
        } catch (Throwable th) {
            this.f10559P = null;
            this.f10546D0 = null;
            A();
            throw th;
        }
    }

    public void z() {
        this.f0 = -1;
        this.f10549F.e = null;
        this.f10575g0 = -1;
        this.f10576h0 = null;
        this.f10574e0 = -9223372036854775807L;
        this.f10596s0 = false;
        this.f10594r0 = false;
        this.f10571b0 = false;
        this.f10572c0 = false;
        this.f10577i0 = false;
        this.f10578j0 = false;
        this.f10600u0 = -9223372036854775807L;
        this.f10602v0 = -9223372036854775807L;
        this.f10542B0 = -9223372036854775807L;
        this.f10590p0 = 0;
        this.f10592q0 = 0;
        this.f10588o0 = this.f10586n0 ? 1 : 0;
    }

    public void c0() {
    }

    public void l0() {
    }

    public void o0() {
    }

    public void w() {
    }
}
