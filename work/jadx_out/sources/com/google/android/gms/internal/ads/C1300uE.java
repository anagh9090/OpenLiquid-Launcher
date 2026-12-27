package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.uE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1300uE implements InterfaceC0687gE {

    /* renamed from: a0, reason: collision with root package name */
    public static final Object f14723a0 = new Object();

    /* renamed from: b0, reason: collision with root package name */
    public static ExecutorService f14724b0;

    /* renamed from: c0, reason: collision with root package name */
    public static int f14725c0;

    /* renamed from: A, reason: collision with root package name */
    public long f14726A;

    /* renamed from: B, reason: collision with root package name */
    public long f14727B;

    /* renamed from: C, reason: collision with root package name */
    public long f14728C;

    /* renamed from: D, reason: collision with root package name */
    public int f14729D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f14730E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f14731F;

    /* renamed from: G, reason: collision with root package name */
    public long f14732G;

    /* renamed from: H, reason: collision with root package name */
    public float f14733H;

    /* renamed from: I, reason: collision with root package name */
    public ByteBuffer f14734I;

    /* renamed from: J, reason: collision with root package name */
    public int f14735J;

    /* renamed from: K, reason: collision with root package name */
    public ByteBuffer f14736K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f14737L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f14738M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f14739N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f14740O;

    /* renamed from: P, reason: collision with root package name */
    public int f14741P;

    /* renamed from: Q, reason: collision with root package name */
    public QC f14742Q;

    /* renamed from: R, reason: collision with root package name */
    public YD f14743R;

    /* renamed from: S, reason: collision with root package name */
    public long f14744S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f14745T;

    /* renamed from: U, reason: collision with root package name */
    public Looper f14746U;

    /* renamed from: V, reason: collision with root package name */
    public long f14747V;

    /* renamed from: W, reason: collision with root package name */
    public long f14748W;

    /* renamed from: X, reason: collision with root package name */
    public Handler f14749X;

    /* renamed from: Y, reason: collision with root package name */
    public final Bt f14750Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C1064oy f14751Z;

    /* renamed from: a, reason: collision with root package name */
    public final Context f14752a;

    /* renamed from: b, reason: collision with root package name */
    public final C0817jE f14753b;

    /* renamed from: c, reason: collision with root package name */
    public final C1520zE f14754c;

    /* renamed from: d, reason: collision with root package name */
    public final Iu f14755d;
    public final Iu e;

    /* renamed from: f, reason: collision with root package name */
    public final C0585e0 f14756f;
    public final C0775iE g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayDeque f14757h;

    /* renamed from: i, reason: collision with root package name */
    public C1256tE f14758i;

    /* renamed from: j, reason: collision with root package name */
    public final A1.e f14759j;

    /* renamed from: k, reason: collision with root package name */
    public final A1.e f14760k;

    /* renamed from: l, reason: collision with root package name */
    public OD f14761l;

    /* renamed from: m, reason: collision with root package name */
    public C1103pt f14762m;

    /* renamed from: n, reason: collision with root package name */
    public C1037oE f14763n;

    /* renamed from: o, reason: collision with root package name */
    public C1037oE f14764o;

    /* renamed from: p, reason: collision with root package name */
    public C0274Dg f14765p;

    /* renamed from: q, reason: collision with root package name */
    public AudioTrack f14766q;

    /* renamed from: r, reason: collision with root package name */
    public UD f14767r;

    /* renamed from: s, reason: collision with root package name */
    public C0363Sb f14768s;

    /* renamed from: t, reason: collision with root package name */
    public C1168rE f14769t;

    /* renamed from: u, reason: collision with root package name */
    public C0946mB f14770u;

    /* renamed from: v, reason: collision with root package name */
    public C1081pE f14771v;

    /* renamed from: w, reason: collision with root package name */
    public C1081pE f14772w;

    /* renamed from: x, reason: collision with root package name */
    public C0398Ya f14773x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f14774y;

    /* renamed from: z, reason: collision with root package name */
    public long f14775z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [com.google.android.gms.internal.ads.QC, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5, types: [com.google.android.gms.internal.ads.jE, com.google.android.gms.internal.ads.lh] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.google.android.gms.internal.ads.zE, com.google.android.gms.internal.ads.lh] */
    public C1300uE(Ns ns) {
        UD ud;
        Context context = (Context) ns.f9509l;
        this.f14752a = context;
        C0946mB c0946mB = C0946mB.f13096b;
        this.f14770u = c0946mB;
        if (context != null) {
            UD ud2 = UD.f10401c;
            int i6 = AbstractC1230sp.f14158a;
            ud = UD.b(context, c0946mB, null);
        } else {
            ud = (UD) ns.f9510m;
        }
        this.f14767r = ud;
        this.f14750Y = (Bt) ns.f9511n;
        int i7 = AbstractC1230sp.f14158a;
        C1064oy c1064oy = (C1064oy) ns.f9512o;
        c1064oy.getClass();
        this.f14751Z = c1064oy;
        C0585e0 c0585e0 = new C0585e0(3);
        this.f14756f = c0585e0;
        c0585e0.c();
        this.g = new C0775iE(new Cl(28, this));
        ?? abstractC0915lh = new AbstractC0915lh();
        this.f14753b = abstractC0915lh;
        ?? abstractC0915lh2 = new AbstractC0915lh();
        abstractC0915lh2.f15766m = AbstractC1230sp.f14162f;
        this.f14754c = abstractC0915lh2;
        AbstractC0915lh abstractC0915lh3 = new AbstractC0915lh();
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        Object[] objArr = {abstractC0915lh3, abstractC0915lh, abstractC0915lh2};
        Ct.A(3, objArr);
        this.f14755d = AbstractC1191ru.l(3, objArr);
        this.e = AbstractC1191ru.o(new AbstractC0915lh());
        this.f14733H = 1.0f;
        this.f14741P = 0;
        this.f14742Q = new Object();
        C0398Ya c0398Ya = C0398Ya.f11039d;
        this.f14772w = new C1081pE(c0398Ya, 0L, 0L);
        this.f14773x = c0398Ya;
        this.f14774y = false;
        this.f14757h = new ArrayDeque();
        this.f14759j = new A1.e(7, false);
        this.f14760k = new A1.e(7, false);
    }

    public static boolean j(AudioTrack audioTrack) {
        boolean isOffloadedPlayback;
        if (AbstractC1230sp.f14158a >= 29) {
            isOffloadedPlayback = audioTrack.isOffloadedPlayback();
            if (isOffloadedPlayback) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long a() {
        if (this.f14764o.f13361c == 0) {
            return this.f14775z / r0.f13360b;
        }
        return this.f14726A;
    }

    public final long b() {
        C1037oE c1037oE = this.f14764o;
        if (c1037oE.f13361c == 0) {
            long j6 = this.f14727B;
            long j7 = c1037oE.f13362d;
            int i6 = AbstractC1230sp.f14158a;
            return ((j6 + j7) - 1) / j7;
        }
        return this.f14728C;
    }

    public final void c(long j6) {
        boolean z5;
        C0398Ya c0398Ya;
        C1037oE c1037oE = this.f14764o;
        boolean z6 = false;
        if (c1037oE.f13361c == 0) {
            int i6 = c1037oE.f13359a.f7113B;
            z5 = true;
        } else {
            z5 = false;
        }
        Bt bt = this.f14750Y;
        if (z5) {
            c0398Ya = this.f14773x;
            bt.getClass();
            float f6 = c0398Ya.f11040a;
            C1486yh c1486yh = (C1486yh) bt.f7416d;
            if (c1486yh.f15606c != f6) {
                c1486yh.f15606c = f6;
                c1486yh.f15610i = true;
            }
            float f7 = c1486yh.f15607d;
            float f8 = c0398Ya.f11041b;
            if (f7 != f8) {
                c1486yh.f15607d = f8;
                c1486yh.f15610i = true;
            }
        } else {
            c0398Ya = C0398Ya.f11039d;
        }
        C0398Ya c0398Ya2 = c0398Ya;
        this.f14773x = c0398Ya2;
        C1037oE c1037oE2 = this.f14764o;
        if (c1037oE2.f13361c == 0) {
            int i7 = c1037oE2.f13359a.f7113B;
            z6 = this.f14774y;
            ((C1432xE) bt.f7415c).f15289j = z6;
        }
        this.f14774y = z6;
        ArrayDeque arrayDeque = this.f14757h;
        long max = Math.max(0L, j6);
        C1037oE c1037oE3 = this.f14764o;
        arrayDeque.add(new C1081pE(c0398Ya2, max, AbstractC1230sp.v(c1037oE3.e, b())));
        C0274Dg c0274Dg = this.f14764o.f13365i;
        this.f14765p = c0274Dg;
        c0274Dg.b();
        C1103pt c1103pt = this.f14762m;
        if (c1103pt != null) {
            boolean z7 = this.f14774y;
            C1066p c1066p = ((C1388wE) c1103pt.f13715l).f15132H0;
            Handler handler = c1066p.f13485a;
            if (handler != null) {
                handler.post(new A1.g(c1066p, z7, 6));
            }
        }
    }

    public final void d() {
        Context context;
        UD c6;
        WD wd;
        if (this.f14768s == null && (context = this.f14752a) != null) {
            this.f14746U = Looper.myLooper();
            C0363Sb c0363Sb = new C0363Sb(context, new C1103pt(15, this), this.f14770u, this.f14743R);
            this.f14768s = c0363Sb;
            if (c0363Sb.f10129l) {
                c6 = (UD) c0363Sb.f10134q;
                c6.getClass();
            } else {
                c0363Sb.f10129l = true;
                XD xd = (XD) c0363Sb.f10133p;
                if (xd != null) {
                    xd.f10922a.registerContentObserver(xd.f10923b, false, xd);
                }
                int i6 = AbstractC1230sp.f14158a;
                Handler handler = (Handler) c0363Sb.f10130m;
                Context context2 = c0363Sb.f10128k;
                if (i6 >= 23 && (wd = (WD) c0363Sb.f10131n) != null) {
                    VD.a(context2, wd, handler);
                }
                BroadcastReceiver broadcastReceiver = (BroadcastReceiver) c0363Sb.f10132o;
                Intent intent = null;
                if (broadcastReceiver != null) {
                    intent = context2.registerReceiver(broadcastReceiver, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler);
                }
                c6 = UD.c(context2, intent, (C0946mB) c0363Sb.f10136s, (YD) c0363Sb.f10135r);
                c0363Sb.f10134q = c6;
            }
            this.f14767r = c6;
        }
    }

    public final void e() {
        if (!this.f14738M) {
            this.f14738M = true;
            long b2 = b();
            C0775iE c0775iE = this.g;
            c0775iE.f12498z = c0775iE.d();
            c0775iE.f12496x = AbstractC1230sp.u(SystemClock.elapsedRealtime());
            c0775iE.f12469A = b2;
            if (j(this.f14766q)) {
                this.f14739N = false;
            }
            this.f14766q.stop();
        }
    }

    public final void f() {
        ByteBuffer byteBuffer;
        if (this.f14765p.d()) {
            while (!this.f14765p.c()) {
                do {
                    C0274Dg c0274Dg = this.f14765p;
                    if (!c0274Dg.d()) {
                        byteBuffer = InterfaceC0609eh.f12033a;
                    } else {
                        ByteBuffer byteBuffer2 = c0274Dg.f7773c[c0274Dg.e()];
                        if (byteBuffer2.hasRemaining()) {
                            byteBuffer = byteBuffer2;
                        } else {
                            c0274Dg.f(InterfaceC0609eh.f12033a);
                            byteBuffer = c0274Dg.f7773c[c0274Dg.e()];
                        }
                    }
                    if (byteBuffer.hasRemaining()) {
                        g(byteBuffer);
                    } else {
                        ByteBuffer byteBuffer3 = this.f14734I;
                        if (byteBuffer3 != null && byteBuffer3.hasRemaining()) {
                            C0274Dg c0274Dg2 = this.f14765p;
                            ByteBuffer byteBuffer4 = this.f14734I;
                            if (c0274Dg2.d() && !c0274Dg2.f7774d) {
                                c0274Dg2.f(byteBuffer4);
                            }
                        } else {
                            return;
                        }
                    }
                } while (!byteBuffer.hasRemaining());
                return;
            }
            return;
        }
        ByteBuffer byteBuffer5 = this.f14734I;
        if (byteBuffer5 == null) {
            byteBuffer5 = InterfaceC0609eh.f12033a;
        }
        g(byteBuffer5);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(ByteBuffer byteBuffer) {
        C0643fE c0643fE;
        C1103pt c1103pt;
        boolean z5;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.f14736K;
            boolean z6 = true;
            if (byteBuffer2 != null) {
                if (byteBuffer2 == byteBuffer) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                K.M(z5);
            } else {
                this.f14736K = byteBuffer;
                int i6 = AbstractC1230sp.f14158a;
            }
            int remaining = byteBuffer.remaining();
            int i7 = AbstractC1230sp.f14158a;
            int write = this.f14766q.write(byteBuffer, remaining, 1);
            this.f14744S = SystemClock.elapsedRealtime();
            A1.e eVar = this.f14760k;
            if (write < 0) {
                if ((AbstractC1230sp.f14158a >= 24 && write == -6) || write == -32) {
                    if (b() <= 0) {
                        if (j(this.f14766q)) {
                            if (this.f14764o.f13361c == 1) {
                                this.f14745T = true;
                            }
                        }
                    }
                    c0643fE = new C0643fE(write, this.f14764o.f13359a, z6);
                    c1103pt = this.f14762m;
                    if (c1103pt != null) {
                        c1103pt.r(c0643fE);
                    }
                    if (c0643fE.f12110l) {
                        eVar.v(c0643fE);
                        return;
                    } else {
                        this.f14767r = UD.f10401c;
                        throw c0643fE;
                    }
                }
                z6 = false;
                c0643fE = new C0643fE(write, this.f14764o.f13359a, z6);
                c1103pt = this.f14762m;
                if (c1103pt != null) {
                }
                if (c0643fE.f12110l) {
                }
            } else {
                eVar.f15m = null;
                j(this.f14766q);
                int i8 = this.f14764o.f13361c;
                if (i8 == 0) {
                    this.f14727B += write;
                }
                if (write == remaining) {
                    if (i8 != 0) {
                        if (byteBuffer != this.f14734I) {
                            z6 = false;
                        }
                        K.W(z6);
                        this.f14728C = (this.f14729D * this.f14735J) + this.f14728C;
                    }
                    this.f14736K = null;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0048 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h() {
        ByteBuffer byteBuffer;
        if (!this.f14765p.d()) {
            ByteBuffer byteBuffer2 = this.f14736K;
            if (byteBuffer2 != null) {
                g(byteBuffer2);
                if (this.f14736K != null) {
                    return false;
                }
            }
            return true;
        }
        C0274Dg c0274Dg = this.f14765p;
        if (c0274Dg.d() && !c0274Dg.f7774d) {
            c0274Dg.f7774d = true;
            ((InterfaceC0609eh) c0274Dg.f7772b.get(0)).j();
        }
        f();
        if (this.f14765p.c() && ((byteBuffer = this.f14736K) == null || !byteBuffer.hasRemaining())) {
            return true;
        }
    }

    public final boolean i() {
        return this.f14766q != null;
    }

    public final int k(A0 a02) {
        d();
        if ("audio/raw".equals(a02.f7130m)) {
            int i6 = a02.f7113B;
            if (!AbstractC1230sp.d(i6)) {
                AbstractC1854a.t("Invalid PCM encoding: ", i6);
                return 0;
            }
            if (i6 != 2) {
                return 1;
            }
        } else if (this.f14767r.a(a02, this.f14770u) == null) {
            return 0;
        }
        return 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0139, code lost:
    
        if (r0 > 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x013c, code lost:
    
        if (r14 > 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x013f, code lost:
    
        if (r14 < 0) goto L55;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x011f. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.google.android.gms.internal.ads.ou, com.google.android.gms.internal.ads.lu] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(A0 a02, int[] iArr) {
        int intValue;
        int i6;
        int i7;
        C0274Dg c0274Dg;
        int i8;
        boolean z5;
        int i9;
        int i10;
        int max;
        int o5;
        d();
        boolean equals = "audio/raw".equals(a02.f7130m);
        int i11 = 2;
        int i12 = a02.f7112A;
        if (equals) {
            int i13 = a02.f7113B;
            K.M(AbstractC1230sp.d(i13));
            int i14 = a02.f7143z;
            i7 = AbstractC1230sp.s(i13, i14);
            ?? abstractC0928lu = new AbstractC0928lu(4);
            abstractC0928lu.c(this.f14755d);
            InterfaceC0609eh[] interfaceC0609ehArr = (InterfaceC0609eh[]) this.f14750Y.f7414b;
            Ct.A(2, interfaceC0609ehArr);
            abstractC0928lu.e(abstractC0928lu.f13047b + 2);
            System.arraycopy(interfaceC0609ehArr, 0, abstractC0928lu.f13046a, abstractC0928lu.f13047b, 2);
            abstractC0928lu.f13047b += 2;
            C0274Dg c0274Dg2 = new C0274Dg(abstractC0928lu.f());
            if (c0274Dg2.equals(this.f14765p)) {
                c0274Dg2 = this.f14765p;
            }
            int i15 = a02.f7114C;
            C1520zE c1520zE = this.f14754c;
            c1520zE.f15762i = i15;
            c1520zE.f15763j = a02.f7115D;
            this.f14753b.f12615i = iArr;
            try {
                Ig a6 = c0274Dg2.a(new Ig(i12, i14, i13));
                int i16 = a6.f8739b;
                intValue = AbstractC1230sp.o(i16);
                int i17 = a6.f8740c;
                int s4 = AbstractC1230sp.s(i17, i16);
                i12 = a6.f8738a;
                i8 = s4;
                i6 = i17;
                c0274Dg = c0274Dg2;
                i11 = 0;
            } catch (Vg e) {
                throw new C0556dE(e, a02);
            }
        } else {
            C0274Dg c0274Dg3 = new C0274Dg(Iu.f8795o);
            ZD zd = ZD.f11186d;
            Pair a7 = this.f14767r.a(a02, this.f14770u);
            if (a7 != null) {
                int intValue2 = ((Integer) a7.first).intValue();
                intValue = ((Integer) a7.second).intValue();
                i6 = intValue2;
                i7 = -1;
                c0274Dg = c0274Dg3;
                i8 = -1;
            } else {
                throw new C0556dE("Unable to configure passthrough for: ".concat(String.valueOf(a02)), a02);
            }
        }
        if (i6 != 0) {
            if (intValue != 0) {
                boolean equals2 = "audio/vnd.dts.hd;profile=lbr".equals(a02.f7130m);
                int i18 = a02.f7126i;
                if (equals2 && i18 == -1) {
                    i18 = 768000;
                }
                int minBufferSize = AudioTrack.getMinBufferSize(i12, intValue, i6);
                if (minBufferSize != -2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                K.W(z5);
                if (i8 != -1) {
                    i9 = i8;
                } else {
                    i9 = 1;
                }
                int i19 = 250000;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i6 == 5) {
                            i19 = 500000;
                        } else if (i6 == 8) {
                            i19 = 1000000;
                            i6 = 8;
                        }
                        if (i18 != -1) {
                            RoundingMode roundingMode = RoundingMode.CEILING;
                            roundingMode.getClass();
                            o5 = i18 / 8;
                            int i20 = i18 - (o5 * 8);
                            if (i20 != 0) {
                                int i21 = ((i18 ^ 8) >> 31) | 1;
                                switch (AbstractC0579dv.f11920a[roundingMode.ordinal()]) {
                                    case 1:
                                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                                    case 2:
                                        break;
                                    case 3:
                                        break;
                                    case 4:
                                        o5 += i21;
                                        break;
                                    case 5:
                                        break;
                                    case 6:
                                    case 7:
                                    case 8:
                                        int abs = Math.abs(i20);
                                        int abs2 = abs - (Math.abs(8) - abs);
                                        if (abs2 == 0) {
                                            RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                                            RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                                            break;
                                        }
                                        break;
                                    default:
                                        throw new AssertionError();
                                }
                            }
                        } else {
                            o5 = At.o(i6);
                        }
                        i10 = i12;
                        max = At.q((i19 * o5) / 1000000);
                    } else {
                        i10 = i12;
                        max = At.q((At.o(i6) * 50000000) / 1000000);
                    }
                } else {
                    i10 = i12;
                    long j6 = i10;
                    long j7 = i9;
                    max = Math.max(At.q(((250000 * j6) * j7) / 1000000), Math.min(minBufferSize * 4, At.q(((750000 * j6) * j7) / 1000000)));
                }
                this.f14745T = false;
                C1037oE c1037oE = new C1037oE(a02, i7, i11, i8, i10, intValue, i6, (((Math.max(minBufferSize, max) + i9) - 1) / i9) * i9, c0274Dg);
                if (i()) {
                    this.f14763n = c1037oE;
                    return;
                } else {
                    this.f14764o = c1037oE;
                    return;
                }
            }
            throw new C0556dE("Invalid output channel config (mode=" + i11 + ") for: " + String.valueOf(a02), a02);
        }
        throw new C0556dE("Invalid output encoding (mode=" + i11 + ") for: " + String.valueOf(a02), a02);
    }

    public final void m() {
        C1168rE c1168rE;
        if (i()) {
            this.f14775z = 0L;
            this.f14726A = 0L;
            this.f14727B = 0L;
            this.f14728C = 0L;
            this.f14729D = 0;
            this.f14772w = new C1081pE(this.f14773x, 0L, 0L);
            this.f14732G = 0L;
            this.f14771v = null;
            this.f14757h.clear();
            this.f14734I = null;
            this.f14735J = 0;
            this.f14736K = null;
            this.f14738M = false;
            this.f14737L = false;
            this.f14739N = false;
            this.f14754c.f15768o = 0L;
            C0274Dg c0274Dg = this.f14764o.f13365i;
            this.f14765p = c0274Dg;
            c0274Dg.b();
            AudioTrack audioTrack = this.g.f12477c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.f14766q.pause();
            }
            if (j(this.f14766q)) {
                C1256tE c1256tE = this.f14758i;
                c1256tE.getClass();
                c1256tE.b(this.f14766q);
            }
            int i6 = AbstractC1230sp.f14158a;
            this.f14764o.getClass();
            Object obj = new Object();
            C1037oE c1037oE = this.f14763n;
            if (c1037oE != null) {
                this.f14764o = c1037oE;
                this.f14763n = null;
            }
            C0775iE c0775iE = this.g;
            c0775iE.f12483k = 0L;
            c0775iE.f12495w = 0;
            c0775iE.f12494v = 0;
            c0775iE.f12484l = 0L;
            c0775iE.f12471C = 0L;
            c0775iE.f12474F = 0L;
            c0775iE.f12482j = false;
            c0775iE.f12477c = null;
            c0775iE.e = null;
            if (AbstractC1230sp.f14158a >= 24 && (c1168rE = this.f14769t) != null) {
                c1168rE.b();
                this.f14769t = null;
            }
            AudioTrack audioTrack2 = this.f14766q;
            C0585e0 c0585e0 = this.f14756f;
            C1103pt c1103pt = this.f14762m;
            c0585e0.b();
            Handler handler = new Handler(Looper.myLooper());
            synchronized (f14723a0) {
                try {
                    if (f14724b0 == null) {
                        f14724b0 = Executors.newSingleThreadExecutor(new ThreadFactoryC0518cd("ExoPlayer:AudioTrackReleaseThread"));
                    }
                    f14725c0++;
                    f14724b0.execute(new R0.o(audioTrack2, c1103pt, handler, obj, c0585e0, 4));
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f14766q = null;
        }
        this.f14760k.f15m = null;
        this.f14759j.f15m = null;
        this.f14747V = 0L;
        this.f14748W = 0L;
        Handler handler2 = this.f14749X;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    public final void n() {
        this.f14740O = true;
        if (i()) {
            C0775iE c0775iE = this.g;
            if (c0775iE.f12496x != -9223372036854775807L) {
                c0775iE.f12496x = AbstractC1230sp.u(SystemClock.elapsedRealtime());
            }
            C0731hE c0731hE = c0775iE.e;
            c0731hE.getClass();
            c0731hE.a(0);
            this.f14766q.play();
        }
    }

    public final void o() {
        m();
        Iu iu = this.f14755d;
        int i6 = iu.f8797n;
        for (int i7 = 0; i7 < i6; i7++) {
            ((InterfaceC0609eh) iu.get(i7)).c();
        }
        Iu iu2 = this.e;
        int i8 = iu2.f8797n;
        for (int i9 = 0; i9 < i8; i9++) {
            ((InterfaceC0609eh) iu2.get(i9)).c();
        }
        C0274Dg c0274Dg = this.f14765p;
        if (c0274Dg != null) {
            int i10 = 0;
            while (true) {
                Iu iu3 = c0274Dg.f7771a;
                if (i10 >= iu3.f8797n) {
                    break;
                }
                InterfaceC0609eh interfaceC0609eh = (InterfaceC0609eh) iu3.get(i10);
                interfaceC0609eh.f();
                interfaceC0609eh.c();
                i10++;
            }
            c0274Dg.f7773c = new ByteBuffer[0];
            Ig ig = Ig.e;
            c0274Dg.f7774d = false;
        }
        this.f14740O = false;
        this.f14745T = false;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:78:0x0243. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:80:0x0248. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0579 A[Catch: eE -> 0x00ea, TryCatch #5 {eE -> 0x00ea, blocks: (B:227:0x0074, B:228:0x0076, B:231:0x0079, B:239:0x00d4, B:241:0x00dc, B:243:0x00e2, B:244:0x00ed, B:245:0x00f7, B:247:0x00fd, B:249:0x0101, B:250:0x0106, B:253:0x011c, B:256:0x0133, B:260:0x0140, B:262:0x0149, B:265:0x0154, B:267:0x0158, B:268:0x0161, B:270:0x0168, B:272:0x017c, B:274:0x012c, B:285:0x0099, B:287:0x00a2, B:293:0x056f, B:300:0x0572, B:302:0x0579, B:303:0x057b, B:309:0x057e, B:290:0x00d2, B:295:0x0566, B:298:0x056e, B:299:0x056b, B:289:0x00ca, B:234:0x007d, B:236:0x0096, B:278:0x008b, B:281:0x0093, B:282:0x0090, B:238:0x0081, B:230:0x0077), top: B:226:0x0074, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:304:? A[Catch: eE -> 0x00ea, SYNTHETIC, TRY_LEAVE, TryCatch #5 {eE -> 0x00ea, blocks: (B:227:0x0074, B:228:0x0076, B:231:0x0079, B:239:0x00d4, B:241:0x00dc, B:243:0x00e2, B:244:0x00ed, B:245:0x00f7, B:247:0x00fd, B:249:0x0101, B:250:0x0106, B:253:0x011c, B:256:0x0133, B:260:0x0140, B:262:0x0149, B:265:0x0154, B:267:0x0158, B:268:0x0161, B:270:0x0168, B:272:0x017c, B:274:0x012c, B:285:0x0099, B:287:0x00a2, B:293:0x056f, B:300:0x0572, B:302:0x0579, B:303:0x057b, B:309:0x057e, B:290:0x00d2, B:295:0x0566, B:298:0x056e, B:299:0x056b, B:289:0x00ca, B:234:0x007d, B:236:0x0096, B:278:0x008b, B:281:0x0093, B:282:0x0090, B:238:0x0081, B:230:0x0077), top: B:226:0x0074, inners: #0, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(ByteBuffer byteBuffer, long j6, int i6) {
        boolean z5;
        boolean z6;
        AudioTrack a6;
        boolean z7;
        Object obj;
        C0363Sb c0363Sb;
        OD od;
        C1037oE c1037oE;
        long j7;
        boolean z8;
        int i7;
        byte b2;
        int X5;
        int i8;
        int i9;
        byte b6;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        ByteBuffer byteBuffer2 = this.f14734I;
        if (byteBuffer2 == null || byteBuffer == byteBuffer2) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        if (this.f14763n != null) {
            if (!h()) {
                return false;
            }
            C1037oE c1037oE2 = this.f14763n;
            C1037oE c1037oE3 = this.f14764o;
            if (c1037oE3.f13361c == c1037oE2.f13361c && c1037oE3.g == c1037oE2.g && c1037oE3.e == c1037oE2.e && c1037oE3.f13363f == c1037oE2.f13363f && c1037oE3.f13362d == c1037oE2.f13362d) {
                this.f14764o = c1037oE2;
                this.f14763n = null;
                AudioTrack audioTrack = this.f14766q;
                if (audioTrack != null && j(audioTrack)) {
                    this.f14764o.getClass();
                }
            } else {
                e();
                if (q()) {
                    return false;
                }
                m();
            }
            c(j6);
        }
        boolean i15 = i();
        A1.e eVar = this.f14759j;
        if (i15) {
            obj = null;
        } else {
            try {
                C0585e0 c0585e0 = this.f14756f;
                synchronized (c0585e0) {
                    z6 = c0585e0.f11932l;
                }
                if (!z6) {
                    return false;
                }
                try {
                    c1037oE = this.f14764o;
                } catch (C0599eE e) {
                    C1037oE c1037oE4 = this.f14764o;
                    if (c1037oE4.f13364h > 1000000) {
                        C1037oE c1037oE5 = new C1037oE(c1037oE4.f13359a, c1037oE4.f13360b, c1037oE4.f13361c, c1037oE4.f13362d, c1037oE4.e, c1037oE4.f13363f, c1037oE4.g, 1000000, c1037oE4.f13365i);
                        try {
                            try {
                                a6 = c1037oE5.a(this.f14770u, this.f14741P);
                                this.f14764o = c1037oE5;
                            } catch (C0599eE e4) {
                                C1103pt c1103pt = this.f14762m;
                                if (c1103pt != null) {
                                    c1103pt.r(e4);
                                }
                                throw e4;
                            }
                        } catch (C0599eE e6) {
                            e.addSuppressed(e6);
                            if (this.f14764o.f13361c != 1) {
                                this.f14745T = true;
                                throw e;
                            }
                            throw e;
                        }
                    }
                    if (this.f14764o.f13361c != 1) {
                    }
                }
                if (c1037oE != null) {
                    try {
                        a6 = c1037oE.a(this.f14770u, this.f14741P);
                        this.f14766q = a6;
                        if (j(a6)) {
                            AudioTrack audioTrack2 = this.f14766q;
                            if (this.f14758i == null) {
                                this.f14758i = new C1256tE(this);
                            }
                            this.f14758i.a(audioTrack2);
                            this.f14764o.getClass();
                        }
                        int i16 = AbstractC1230sp.f14158a;
                        if (i16 >= 31 && (od = this.f14761l) != null) {
                            AbstractC0993nE.a(this.f14766q, od);
                        }
                        this.f14741P = this.f14766q.getAudioSessionId();
                        C0775iE c0775iE = this.g;
                        AudioTrack audioTrack3 = this.f14766q;
                        C1037oE c1037oE6 = this.f14764o;
                        if (c1037oE6.f13361c == 2) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        c0775iE.b(audioTrack3, z7, c1037oE6.g, c1037oE6.f13362d, c1037oE6.f13364h);
                        if (i()) {
                            this.f14766q.setVolume(this.f14733H);
                        }
                        this.f14742Q.getClass();
                        YD yd = this.f14743R;
                        if (yd != null && i16 >= 23) {
                            AbstractC0949mE.a(this.f14766q, yd);
                            C0363Sb c0363Sb2 = this.f14768s;
                            if (c0363Sb2 != null) {
                                c0363Sb2.i(this.f14743R.f11037a);
                            }
                        }
                        if (i16 >= 24 && (c0363Sb = this.f14768s) != null) {
                            this.f14769t = new C1168rE(this.f14766q, c0363Sb);
                        }
                        this.f14731F = true;
                        C1103pt c1103pt2 = this.f14762m;
                        if (c1103pt2 != null) {
                            this.f14764o.getClass();
                            Object obj2 = new Object();
                            C1066p c1066p = ((C1388wE) c1103pt2.f13715l).f15132H0;
                            Handler handler = c1066p.f13485a;
                            if (handler != null) {
                                handler.post(new RunnableC0425aE(c1066p, obj2, 3));
                            }
                        }
                        obj = null;
                    } catch (C0599eE e7) {
                        C1103pt c1103pt3 = this.f14762m;
                        if (c1103pt3 != null) {
                            c1103pt3.r(e7);
                        }
                        throw e7;
                    }
                } else {
                    throw null;
                }
            } catch (C0599eE e8) {
                if (!e8.f12001l) {
                    eVar.v(e8);
                    return false;
                }
                throw e8;
            }
        }
        eVar.f15m = obj;
        long j8 = 0;
        if (this.f14731F) {
            this.f14732G = Math.max(0L, j6);
            this.f14730E = false;
            this.f14731F = false;
            c(j6);
            if (this.f14740O) {
                n();
            }
        }
        long b7 = b();
        C0775iE c0775iE2 = this.g;
        AudioTrack audioTrack4 = c0775iE2.f12477c;
        audioTrack4.getClass();
        int playState = audioTrack4.getPlayState();
        if (c0775iE2.g) {
            if (playState == 2) {
                c0775iE2.f12487o = false;
                return false;
            }
            if (playState == 1) {
                if (c0775iE2.d() == 0) {
                    return false;
                }
                playState = 1;
            }
        }
        boolean z9 = c0775iE2.f12487o;
        boolean c6 = c0775iE2.c(b7);
        c0775iE2.f12487o = c6;
        if (z9 && !c6 && playState != 1) {
            int i17 = c0775iE2.f12478d;
            long x2 = AbstractC1230sp.x(c0775iE2.f12480h);
            Cl cl = c0775iE2.f12475a;
            C1300uE c1300uE = (C1300uE) cl.f7545l;
            if (c1300uE.f14762m != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - c1300uE.f14744S;
                C1066p c1066p2 = ((C1388wE) ((C1300uE) cl.f7545l).f14762m.f13715l).f15132H0;
                Handler handler2 = c1066p2.f13485a;
                if (handler2 != null) {
                    handler2.post(new RunnableC0425aE(c1066p2, i17, x2, elapsedRealtime));
                }
            }
        }
        if (this.f14734I == null) {
            if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                z8 = true;
            } else {
                z8 = false;
            }
            K.M(z8);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            C1037oE c1037oE7 = this.f14764o;
            if (c1037oE7.f13361c != 0 && this.f14729D == 0) {
                int i18 = c1037oE7.g;
                if (i18 != 20) {
                    if (i18 != 30) {
                        int i19 = 3;
                        switch (i18) {
                            case 5:
                            case 6:
                                j7 = 0;
                                if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                    if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
                                        i19 = (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4;
                                    }
                                    X5 = GA.f8288a[i19] * 256;
                                    break;
                                } else {
                                    X5 = 1536;
                                    break;
                                }
                            case 7:
                            case 8:
                                break;
                            case 9:
                                j7 = 0;
                                int i20 = byteBuffer.getInt(byteBuffer.position());
                                if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                    i20 = Integer.reverseBytes(i20);
                                }
                                if ((i20 & (-2097152)) == -2097152 && (i11 = (i20 >>> 19) & 3) != 1 && (i12 = (i20 >>> 17) & 3) != 0) {
                                    int i21 = i20 >>> 12;
                                    int i22 = (i20 >>> 10) & 3;
                                    int i23 = i21 & 15;
                                    if (i23 != 0 && i23 != 15 && i22 != 3) {
                                        X5 = 1152;
                                        if (i12 != 1) {
                                            if (i12 != 2) {
                                                X5 = 384;
                                            }
                                        } else if (i11 != 3) {
                                            X5 = 576;
                                        }
                                        if (X5 == -1) {
                                            throw new IllegalArgumentException();
                                        }
                                    }
                                }
                                X5 = -1;
                                if (X5 == -1) {
                                }
                                break;
                            case 10:
                                j7 = 0;
                                X5 = 1024;
                                break;
                            case 11:
                            case 12:
                                j7 = 0;
                                X5 = 2048;
                                break;
                            default:
                                switch (i18) {
                                    case 14:
                                        int position = byteBuffer.position();
                                        int limit = byteBuffer.limit() - 10;
                                        int i24 = position;
                                        while (true) {
                                            if (i24 <= limit) {
                                                int i25 = byteBuffer.getInt(i24 + 4);
                                                j7 = j8;
                                                if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                                    i25 = Integer.reverseBytes(i25);
                                                }
                                                if ((i25 & (-2)) == -126718022) {
                                                    i13 = i24 - position;
                                                } else {
                                                    i24++;
                                                    j8 = j7;
                                                }
                                            } else {
                                                j7 = j8;
                                                i13 = -1;
                                            }
                                        }
                                        if (i13 == -1) {
                                            X5 = 0;
                                            break;
                                        } else {
                                            int i26 = byteBuffer.get(byteBuffer.position() + i13 + 7) & 255;
                                            int position2 = byteBuffer.position() + i13;
                                            if (i26 == 187) {
                                                i14 = 9;
                                            } else {
                                                i14 = 8;
                                            }
                                            X5 = (40 << ((byteBuffer.get(position2 + i14) >> 4) & 7)) * 16;
                                            break;
                                        }
                                    case 15:
                                        j7 = 0;
                                        X5 = 512;
                                        break;
                                    case 16:
                                        break;
                                    case 17:
                                        byte[] bArr = new byte[16];
                                        int position3 = byteBuffer.position();
                                        byteBuffer.get(bArr);
                                        byteBuffer.position(position3);
                                        j7 = 0;
                                        X5 = AbstractC0821jb.b(new C0542d0(16, bArr)).f1555c;
                                        break;
                                    case 18:
                                        break;
                                    default:
                                        throw new IllegalStateException(Up.j(i18, "Unexpected audio encoding: "));
                                }
                        }
                    }
                    j7 = 0;
                    if (byteBuffer.getInt(0) != -233094848 && byteBuffer.getInt(0) != -398277519) {
                        if (byteBuffer.getInt(0) == 622876772) {
                            X5 = 4096;
                        } else {
                            int position4 = byteBuffer.position();
                            byte b8 = byteBuffer.get(position4);
                            if (b8 != -2) {
                                if (b8 != -1) {
                                    if (b8 != 31) {
                                        i9 = (byteBuffer.get(position4 + 4) & 1) << 6;
                                        i10 = byteBuffer.get(position4 + 5) & 252;
                                        i8 = (i10 >> 2) | i9;
                                    } else {
                                        i9 = (byteBuffer.get(position4 + 5) & 7) << 4;
                                        b6 = byteBuffer.get(position4 + 6);
                                    }
                                } else {
                                    i9 = (byteBuffer.get(position4 + 4) & 7) << 4;
                                    b6 = byteBuffer.get(position4 + 7);
                                }
                                i10 = b6 & 60;
                                i8 = (i10 >> 2) | i9;
                            } else {
                                i8 = ((byteBuffer.get(position4 + 5) & 1) << 6) | ((byteBuffer.get(position4 + 4) & 252) >> 2);
                            }
                            X5 = (i8 + 1) * 32;
                        }
                    }
                    X5 = 1024;
                } else {
                    j7 = 0;
                    if ((byteBuffer.get(5) & 2) == 0) {
                        i7 = 0;
                    } else {
                        byte b9 = byteBuffer.get(26);
                        int i27 = 28;
                        int i28 = 28;
                        for (int i29 = 0; i29 < b9; i29++) {
                            i28 += byteBuffer.get(i29 + 27);
                        }
                        byte b10 = byteBuffer.get(i28 + 26);
                        for (int i30 = 0; i30 < b10; i30++) {
                            i27 += byteBuffer.get(i28 + 27 + i30);
                        }
                        i7 = i28 + i27;
                    }
                    int i31 = byteBuffer.get(i7 + 26) + 27 + i7;
                    byte b11 = byteBuffer.get(i31);
                    if (byteBuffer.limit() - i31 > 1) {
                        b2 = byteBuffer.get(i31 + 1);
                    } else {
                        b2 = 0;
                    }
                    X5 = (int) ((K.X(b11, b2) * 48000) / 1000000);
                }
                this.f14729D = X5;
                if (X5 == 0) {
                    return true;
                }
            } else {
                j7 = 0;
            }
            if (this.f14771v != null) {
                if (!h()) {
                    return false;
                }
                c(j6);
                this.f14771v = null;
            }
            long v5 = AbstractC1230sp.v(this.f14764o.f13359a.f7112A, a() - this.f14754c.f15768o) + this.f14732G;
            if (!this.f14730E && Math.abs(v5 - j6) > 200000) {
                C1103pt c1103pt4 = this.f14762m;
                if (c1103pt4 != null) {
                    c1103pt4.r(new Exception("Unexpected audio track timestamp discontinuity: expected " + v5 + ", got " + j6));
                }
                this.f14730E = true;
            }
            if (this.f14730E) {
                if (!h()) {
                    return false;
                }
                long j9 = j6 - v5;
                this.f14732G += j9;
                this.f14730E = false;
                c(j6);
                C1103pt c1103pt5 = this.f14762m;
                if (c1103pt5 != null && j9 != j7) {
                    ((C1388wE) c1103pt5.f13715l).f15140P0 = true;
                }
            }
            if (this.f14764o.f13361c == 0) {
                this.f14775z += byteBuffer.remaining();
            } else {
                this.f14726A = (this.f14729D * i6) + this.f14726A;
            }
            this.f14734I = byteBuffer;
            this.f14735J = i6;
        } else {
            j7 = 0;
        }
        f();
        if (!this.f14734I.hasRemaining()) {
            this.f14734I = null;
            this.f14735J = 0;
            return true;
        }
        long b12 = b();
        if (c0775iE2.f12497y == -9223372036854775807L || b12 <= j7 || SystemClock.elapsedRealtime() - c0775iE2.f12497y < 200) {
            return false;
        }
        AbstractC0821jb.x("Resetting stalled audio track");
        m();
        return true;
    }

    public final boolean q() {
        boolean isOffloadedPlayback;
        if (i()) {
            if (AbstractC1230sp.f14158a >= 29) {
                isOffloadedPlayback = this.f14766q.isOffloadedPlayback();
                if (isOffloadedPlayback && this.f14739N) {
                    return false;
                }
            }
            if (this.g.c(b())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
