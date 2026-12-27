package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.util.SparseBooleanArray;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.internal.ads.Be, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0258Be implements Vz, ED {

    /* renamed from: E, reason: collision with root package name */
    public static final AtomicInteger f7314E = new AtomicInteger(0);

    /* renamed from: F, reason: collision with root package name */
    public static final AtomicInteger f7315F = new AtomicInteger(0);

    /* renamed from: A, reason: collision with root package name */
    public Integer f7316A;

    /* renamed from: B, reason: collision with root package name */
    public final ArrayList f7317B;

    /* renamed from: C, reason: collision with root package name */
    public volatile C1483ye f7318C;

    /* renamed from: k, reason: collision with root package name */
    public final Context f7320k;

    /* renamed from: l, reason: collision with root package name */
    public final C1439xe f7321l;

    /* renamed from: m, reason: collision with root package name */
    public final C0863kG f7322m;

    /* renamed from: n, reason: collision with root package name */
    public final C0383Vd f7323n;

    /* renamed from: o, reason: collision with root package name */
    public final WeakReference f7324o;

    /* renamed from: p, reason: collision with root package name */
    public final Mn f7325p;

    /* renamed from: q, reason: collision with root package name */
    public BD f7326q;

    /* renamed from: r, reason: collision with root package name */
    public ByteBuffer f7327r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f7328s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC0359Rd f7329t;

    /* renamed from: u, reason: collision with root package name */
    public int f7330u;

    /* renamed from: v, reason: collision with root package name */
    public int f7331v;

    /* renamed from: w, reason: collision with root package name */
    public long f7332w;

    /* renamed from: x, reason: collision with root package name */
    public final String f7333x;

    /* renamed from: y, reason: collision with root package name */
    public final int f7334y;

    /* renamed from: z, reason: collision with root package name */
    public final Object f7335z = new Object();

    /* renamed from: D, reason: collision with root package name */
    public final HashSet f7319D = new HashSet();

    /* JADX WARN: Code restructure failed: missing block: B:27:0x010f, code lost:
    
        if (((java.lang.Boolean) r1.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14446G1)).booleanValue() == false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0258Be(Context context, C0383Vd c0383Vd, InterfaceC0306Ie interfaceC0306Ie, Integer num) {
        Dt gt;
        int i6;
        Vs vs;
        Vs vs2;
        C0515ca c0515ca;
        this.f7320k = context;
        this.f7323n = c0383Vd;
        this.f7316A = num;
        this.f7324o = new WeakReference(interfaceC0306Ie);
        C1439xe c1439xe = new C1439xe();
        this.f7321l = c1439xe;
        C0863kG c0863kG = new C0863kG(context);
        this.f7322m = c0863kG;
        if (com.google.android.gms.ads.internal.util.E.l()) {
            com.google.android.gms.ads.internal.util.E.k("SimpleExoPlayerAdapter initialize ".concat(toString()));
        }
        f7314E.incrementAndGet();
        RC rc = new RC(context, new O4(21, this));
        final boolean z5 = true;
        K.W(!rc.f9972q);
        rc.e = new C1103pt(8, c0863kG);
        K.W(!rc.f9972q);
        rc.f9962f = new Cl(22, c1439xe);
        K.W(!rc.f9972q);
        rc.f9972q = true;
        BD bd = new BD(rc);
        this.f7326q = bd;
        bd.f7297n.a();
        bd.f7296m.B1(this);
        this.f7330u = 0;
        this.f7332w = 0L;
        this.f7331v = 0;
        this.f7317B = new ArrayList();
        this.f7318C = null;
        String s4 = interfaceC0306Ie != null ? interfaceC0306Ie.s() : null;
        if (s4 == null) {
            gt = C1410wt.f15240k;
        } else {
            gt = new Gt(s4);
        }
        this.f7333x = (String) gt.b();
        if (interfaceC0306Ie != null) {
            i6 = interfaceC0306Ie.c();
        } else {
            i6 = 0;
        }
        this.f7334y = i6;
        final String w5 = A1.r.f67A.f70c.w(context, interfaceC0306Ie.m().f1050k);
        if (this.f7328s && this.f7327r.limit() > 0) {
            byte[] bArr = new byte[this.f7327r.limit()];
            this.f7327r.get(bArr);
            vs2 = new C1466y4(1, bArr);
        } else {
            C1161r7 c1161r7 = AbstractC1293u7.O1;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            }
            if (c0383Vd.f10683i) {
                z5 = false;
            }
            if (c0383Vd.f10686l) {
                final int i7 = 0;
                vs = new Vs(this) { // from class: com.google.android.gms.internal.ads.Ae

                    /* renamed from: l, reason: collision with root package name */
                    public final /* synthetic */ C0258Be f7178l;

                    {
                        this.f7178l = this;
                    }

                    @Override // com.google.android.gms.internal.ads.Vs
                    /* renamed from: b */
                    public final InterfaceC0447at mo2b() {
                        C0258Be c0258Be;
                        C0258Be c0258Be2;
                        C0258Be c0258Be3;
                        switch (i7) {
                            case 0:
                                C0258Be c0258Be4 = this.f7178l;
                                c0258Be4.getClass();
                                if (true != z5) {
                                    c0258Be = null;
                                } else {
                                    c0258Be = c0258Be4;
                                }
                                C0383Vd c0383Vd2 = c0258Be4.f7323n;
                                return new C0272De(w5, c0258Be, c0383Vd2.f10680d, c0383Vd2.e, c0383Vd2.f10687m, c0383Vd2.f10688n);
                            case 1:
                                C0258Be c0258Be5 = this.f7178l;
                                c0258Be5.getClass();
                                if (true != z5) {
                                    c0258Be2 = null;
                                } else {
                                    c0258Be2 = c0258Be5;
                                }
                                C0383Vd c0383Vd3 = c0258Be5.f7323n;
                                C1395we c1395we = new C1395we(w5, c0258Be2, c0383Vd3.f10680d, c0383Vd3.e, c0383Vd3.f10682h);
                                c0258Be5.f7319D.add(new WeakReference(c1395we));
                                return c1395we;
                            default:
                                C0258Be c0258Be6 = this.f7178l;
                                c0258Be6.getClass();
                                C1064oy c1064oy = new C1064oy();
                                if (true != z5) {
                                    c0258Be3 = null;
                                } else {
                                    c0258Be3 = c0258Be6;
                                }
                                C0383Vd c0383Vd4 = c0258Be6.f7323n;
                                Kw kw = new Kw(w5, c0383Vd4.f10680d, c0383Vd4.e, true, c1064oy);
                                if (c0258Be3 != null) {
                                    kw.b(c0258Be3);
                                }
                                return kw;
                        }
                    }
                };
            } else if (c0383Vd.f10682h > 0) {
                final int i8 = 1;
                vs = new Vs(this) { // from class: com.google.android.gms.internal.ads.Ae

                    /* renamed from: l, reason: collision with root package name */
                    public final /* synthetic */ C0258Be f7178l;

                    {
                        this.f7178l = this;
                    }

                    @Override // com.google.android.gms.internal.ads.Vs
                    /* renamed from: b */
                    public final InterfaceC0447at mo2b() {
                        C0258Be c0258Be;
                        C0258Be c0258Be2;
                        C0258Be c0258Be3;
                        switch (i8) {
                            case 0:
                                C0258Be c0258Be4 = this.f7178l;
                                c0258Be4.getClass();
                                if (true != z5) {
                                    c0258Be = null;
                                } else {
                                    c0258Be = c0258Be4;
                                }
                                C0383Vd c0383Vd2 = c0258Be4.f7323n;
                                return new C0272De(w5, c0258Be, c0383Vd2.f10680d, c0383Vd2.e, c0383Vd2.f10687m, c0383Vd2.f10688n);
                            case 1:
                                C0258Be c0258Be5 = this.f7178l;
                                c0258Be5.getClass();
                                if (true != z5) {
                                    c0258Be2 = null;
                                } else {
                                    c0258Be2 = c0258Be5;
                                }
                                C0383Vd c0383Vd3 = c0258Be5.f7323n;
                                C1395we c1395we = new C1395we(w5, c0258Be2, c0383Vd3.f10680d, c0383Vd3.e, c0383Vd3.f10682h);
                                c0258Be5.f7319D.add(new WeakReference(c1395we));
                                return c1395we;
                            default:
                                C0258Be c0258Be6 = this.f7178l;
                                c0258Be6.getClass();
                                C1064oy c1064oy = new C1064oy();
                                if (true != z5) {
                                    c0258Be3 = null;
                                } else {
                                    c0258Be3 = c0258Be6;
                                }
                                C0383Vd c0383Vd4 = c0258Be6.f7323n;
                                Kw kw = new Kw(w5, c0383Vd4.f10680d, c0383Vd4.e, true, c1064oy);
                                if (c0258Be3 != null) {
                                    kw.b(c0258Be3);
                                }
                                return kw;
                        }
                    }
                };
            } else {
                final int i9 = 2;
                vs = new Vs(this) { // from class: com.google.android.gms.internal.ads.Ae

                    /* renamed from: l, reason: collision with root package name */
                    public final /* synthetic */ C0258Be f7178l;

                    {
                        this.f7178l = this;
                    }

                    @Override // com.google.android.gms.internal.ads.Vs
                    /* renamed from: b */
                    public final InterfaceC0447at mo2b() {
                        C0258Be c0258Be;
                        C0258Be c0258Be2;
                        C0258Be c0258Be3;
                        switch (i9) {
                            case 0:
                                C0258Be c0258Be4 = this.f7178l;
                                c0258Be4.getClass();
                                if (true != z5) {
                                    c0258Be = null;
                                } else {
                                    c0258Be = c0258Be4;
                                }
                                C0383Vd c0383Vd2 = c0258Be4.f7323n;
                                return new C0272De(w5, c0258Be, c0383Vd2.f10680d, c0383Vd2.e, c0383Vd2.f10687m, c0383Vd2.f10688n);
                            case 1:
                                C0258Be c0258Be5 = this.f7178l;
                                c0258Be5.getClass();
                                if (true != z5) {
                                    c0258Be2 = null;
                                } else {
                                    c0258Be2 = c0258Be5;
                                }
                                C0383Vd c0383Vd3 = c0258Be5.f7323n;
                                C1395we c1395we = new C1395we(w5, c0258Be2, c0383Vd3.f10680d, c0383Vd3.e, c0383Vd3.f10682h);
                                c0258Be5.f7319D.add(new WeakReference(c1395we));
                                return c1395we;
                            default:
                                C0258Be c0258Be6 = this.f7178l;
                                c0258Be6.getClass();
                                C1064oy c1064oy = new C1064oy();
                                if (true != z5) {
                                    c0258Be3 = null;
                                } else {
                                    c0258Be3 = c0258Be6;
                                }
                                C0383Vd c0383Vd4 = c0258Be6.f7323n;
                                Kw kw = new Kw(w5, c0383Vd4.f10680d, c0383Vd4.e, true, c1064oy);
                                if (c0258Be3 != null) {
                                    kw.b(c0258Be3);
                                }
                                return kw;
                        }
                    }
                };
            }
            if (c0383Vd.f10683i) {
                vs2 = new C0339Ob(10, this, vs);
            } else {
                vs2 = vs;
            }
            ByteBuffer byteBuffer = this.f7327r;
            if (byteBuffer != null && byteBuffer.limit() > 0) {
                byte[] bArr2 = new byte[this.f7327r.limit()];
                this.f7327r.get(bArr2);
                vs2 = new C1049oj(10, vs2, bArr2);
            }
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14625l)).booleanValue()) {
            c0515ca = new C0515ca(20);
        } else {
            c0515ca = new C0515ca(19);
        }
        this.f7325p = new Mn(vs2, new C1103pt(18, c0515ca));
    }

    @Override // com.google.android.gms.internal.ads.Vz
    public final void a(C1455xu c1455xu, boolean z5, int i6) {
        this.f7330u += i6;
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final /* synthetic */ void c(DD dd, C1257tF c1257tF) {
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void d(A0 a02) {
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f7324o.get();
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14446G1)).booleanValue() && interfaceC0306Ie != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("frameRate", String.valueOf(a02.f7137t));
            hashMap.put("bitRate", String.valueOf(a02.f7126i));
            hashMap.put("resolution", a02.f7135r + "x" + a02.f7136s);
            String str = a02.f7129l;
            if (str != null) {
                hashMap.put("videoMime", str);
            }
            String str2 = a02.f7130m;
            if (str2 != null) {
                hashMap.put("videoSampleMime", str2);
            }
            String str3 = a02.f7127j;
            if (str3 != null) {
                hashMap.put("videoCodec", str3);
            }
            interfaceC0306Ie.a("onMetadataEvent", hashMap);
        }
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void e(AbstractC0320La abstractC0320La) {
        InterfaceC0359Rd interfaceC0359Rd = this.f7329t;
        if (interfaceC0359Rd != null) {
            interfaceC0359Rd.f("onPlayerError", abstractC0320La);
        }
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void f(IOException iOException) {
        InterfaceC0359Rd interfaceC0359Rd = this.f7329t;
        if (interfaceC0359Rd != null) {
            if (this.f7323n.f10684j) {
                interfaceC0359Rd.e(iOException);
            } else {
                interfaceC0359Rd.f("onLoadError", iOException);
            }
        }
    }

    public final void finalize() {
        f7314E.decrementAndGet();
        if (com.google.android.gms.ads.internal.util.E.l()) {
            com.google.android.gms.ads.internal.util.E.k("SimpleExoPlayerAdapter finalize ".concat(toString()));
        }
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void g(A0 a02) {
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f7324o.get();
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14446G1)).booleanValue() && interfaceC0306Ie != null) {
            HashMap hashMap = new HashMap();
            String str = a02.f7129l;
            if (str != null) {
                hashMap.put("audioMime", str);
            }
            String str2 = a02.f7130m;
            if (str2 != null) {
                hashMap.put("audioSampleMime", str2);
            }
            String str3 = a02.f7127j;
            if (str3 != null) {
                hashMap.put("audioCodec", str3);
            }
            interfaceC0306Ie.a("onMetadataEvent", hashMap);
        }
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void j(C1265tg c1265tg) {
        InterfaceC0359Rd interfaceC0359Rd = this.f7329t;
        if (interfaceC0359Rd != null) {
            interfaceC0359Rd.c(c1265tg.f14312a, c1265tg.f14313b);
        }
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void j0(int i6) {
        this.f7331v += i6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.Vz
    public final void k(Jr jr, C1455xu c1455xu, boolean z5) {
        if (jr instanceof InterfaceC1371vy) {
            synchronized (this.f7335z) {
                this.f7317B.add((InterfaceC1371vy) jr);
            }
        } else if (jr instanceof C1483ye) {
            this.f7318C = (C1483ye) jr;
            InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f7324o.get();
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14446G1)).booleanValue() && interfaceC0306Ie != null && this.f7318C.f15559x) {
                HashMap hashMap = new HashMap();
                hashMap.put("gcacheHit", String.valueOf(this.f7318C.f15561z));
                hashMap.put("gcacheDownloaded", String.valueOf(this.f7318C.f15545A));
                com.google.android.gms.ads.internal.util.J.f6997l.post(new Rv(14, interfaceC0306Ie, hashMap));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void n() {
        InterfaceC0359Rd interfaceC0359Rd = this.f7329t;
        if (interfaceC0359Rd != null) {
            interfaceC0359Rd.A();
        }
    }

    public final long o() {
        if (this.f7318C != null && this.f7318C.f15560y) {
            return this.f7318C.l();
        }
        synchronized (this.f7335z) {
            while (!this.f7317B.isEmpty()) {
                long j6 = this.f7332w;
                Map a6 = ((InterfaceC1371vy) this.f7317B.remove(0)).a();
                long j7 = 0;
                if (a6 != null) {
                    Iterator it = a6.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry != null) {
                            try {
                                if (entry.getKey() != null && L.Q("content-length", (CharSequence) entry.getKey()) && entry.getValue() != null && ((List) entry.getValue()).get(0) != null) {
                                    j7 = Long.parseLong((String) ((List) entry.getValue()).get(0));
                                    break;
                                }
                            } catch (NumberFormatException unused) {
                                continue;
                            }
                        }
                    }
                }
                this.f7332w = j6 + j7;
            }
        }
        return this.f7332w;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.google.android.gms.internal.ads.cE, java.lang.Object] */
    public final void p(Uri[] uriArr, ByteBuffer byteBuffer, boolean z5) {
        Object df;
        boolean z6;
        int i6;
        int i7;
        if (this.f7326q != null) {
            this.f7327r = byteBuffer;
            this.f7328s = z5;
            int length = uriArr.length;
            if (length == 1) {
                df = r(uriArr[0]);
            } else {
                AbstractC0557dF[] abstractC0557dFArr = new AbstractC0557dF[length];
                for (int i8 = 0; i8 < uriArr.length; i8++) {
                    abstractC0557dFArr[i8] = r(uriArr[i8]);
                }
                df = new DF(new Object(), abstractC0557dFArr);
            }
            BD bd = this.f7326q;
            bd.f7297n.a();
            ZC zc = bd.f7296m;
            zc.v1();
            List singletonList = Collections.singletonList(df);
            zc.v1();
            zc.v1();
            zc.j1(zc.f11168b0);
            zc.w1();
            zc.f11149I++;
            ArrayList arrayList = zc.f11184y;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                for (int i9 = size - 1; i9 >= 0; i9--) {
                    arrayList.remove(i9);
                }
                RF rf = zc.f0;
                int[] iArr = rf.f9976b;
                int[] iArr2 = new int[iArr.length - size];
                int i10 = 0;
                for (int i11 = 0; i11 < iArr.length; i11++) {
                    int i12 = iArr[i11];
                    if (i12 >= 0 && i12 < size) {
                        i10++;
                    } else {
                        int i13 = i11 - i10;
                        if (i12 >= 0) {
                            i12 -= size;
                        }
                        iArr2[i13] = i12;
                    }
                }
                zc.f0 = new RF(iArr2, new Random(rf.f9975a.nextLong()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i14 = 0; i14 < singletonList.size(); i14++) {
                C1211sD c1211sD = new C1211sD((AbstractC0557dF) singletonList.get(i14), zc.f11185z);
                arrayList2.add(c1211sD);
                arrayList.add(i14, new YC(c1211sD.f14078b, c1211sD.f14077a));
            }
            zc.f0 = zc.f0.a(arrayList2.size());
            C1475yD c1475yD = new C1475yD(arrayList, zc.f0);
            boolean o5 = c1475yD.o();
            int i15 = c1475yD.f15526d;
            if (!o5 && i15 < 0) {
                throw new IllegalStateException();
            }
            int g = c1475yD.g(false);
            C1255tD o12 = zc.o1(zc.f11168b0, c1475yD, zc.n1(c1475yD, g, -9223372036854775807L));
            int i16 = o12.e;
            if (g != -1 && i16 != 1) {
                i16 = 4;
                if (!c1475yD.o() && g < i15) {
                    i16 = 2;
                }
            }
            C1255tD e = o12.e(i16);
            long u4 = AbstractC1230sp.u(-9223372036854775807L);
            RF rf2 = zc.f0;
            C0555dD c0555dD = zc.f11180u;
            c0555dD.getClass();
            c0555dD.f11813r.a(17, new C0468bD(arrayList2, rf2, g, u4)).a();
            if (!zc.f11168b0.f14241b.f15144a.equals(e.f14241b.f15144a) && !zc.f11168b0.f14240a.o()) {
                z6 = true;
            } else {
                z6 = false;
            }
            zc.u1(e, 0, 1, z6, 4, zc.l1(e), -1);
            BD bd2 = this.f7326q;
            bd2.f7297n.a();
            ZC zc2 = bd2.f7296m;
            zc2.v1();
            boolean z12 = zc2.z1();
            zc2.f11147G.a();
            if (z12) {
                i6 = 1;
            } else {
                i6 = -1;
            }
            int i17 = 2;
            if (z12 && i6 != 1) {
                i7 = 2;
            } else {
                i7 = 1;
            }
            zc2.t1(i6, i7, z12);
            C1255tD c1255tD = zc2.f11168b0;
            if (c1255tD.e == 1) {
                C1255tD d6 = c1255tD.d(null);
                if (true == d6.f14240a.o()) {
                    i17 = 4;
                }
                C1255tD e4 = d6.e(i17);
                zc2.f11149I++;
                C0530cp c0530cp = zc2.f11180u.f11813r;
                c0530cp.getClass();
                Ro e6 = C0530cp.e();
                e6.f10020a = c0530cp.f11659a.obtainMessage(0);
                e6.a();
                zc2.u1(e4, 1, 1, false, 5, -9223372036854775807L, -1);
            }
            f7315F.incrementAndGet();
        }
    }

    public final void q(boolean z5) {
        C0601eG c0601eG;
        if (this.f7326q != null) {
            int i6 = 0;
            while (true) {
                BD bd = this.f7326q;
                bd.f7297n.a();
                ZC zc = bd.f7296m;
                zc.v1();
                int length = zc.f11177r.length;
                if (i6 < 2) {
                    C0863kG c0863kG = this.f7322m;
                    synchronized (c0863kG.f12784c) {
                        c0601eG = c0863kG.f12786f;
                    }
                    c0601eG.getClass();
                    C0558dG c0558dG = new C0558dG(c0601eG);
                    boolean z6 = !z5;
                    SparseBooleanArray sparseBooleanArray = c0558dG.f11836s;
                    if (sparseBooleanArray.get(i6) != z6) {
                        if (!z5) {
                            sparseBooleanArray.put(i6, true);
                        } else {
                            sparseBooleanArray.delete(i6);
                        }
                    }
                    c0863kG.e(c0558dG);
                    i6++;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.android.gms.internal.ads.a4, com.google.android.gms.internal.ads.C3] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.google.android.gms.internal.ads.R4, java.lang.Object] */
    public final LF r(Uri uri) {
        C1072p5 c1072p5;
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        Iu iu = Iu.f8795o;
        List list = Collections.EMPTY_LIST;
        Iu iu2 = Iu.f8795o;
        P5 p5 = P5.f9694a;
        if (uri != null) {
            c1072p5 = new C1072p5(uri, iu2);
        } else {
            c1072p5 = null;
        }
        C1337v7 c1337v7 = new C1337v7("", new C3(), c1072p5, new Object(), Z8.f11111y);
        int i6 = this.f7323n.f10681f;
        Mn mn = this.f7325p;
        mn.f9361k = i6;
        c1337v7.f14941b.getClass();
        int i7 = mn.f9361k;
        return new LF(c1337v7, (Vs) mn.f9362l, (C1103pt) mn.f9363m, (C0512cE) mn.f9364n, i7);
    }

    public final long s() {
        if (this.f7318C != null && this.f7318C.f15560y && this.f7318C.f15561z) {
            return Math.min(this.f7330u, this.f7318C.f15546B);
        }
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final void z(int i6) {
        InterfaceC0359Rd interfaceC0359Rd = this.f7329t;
        if (interfaceC0359Rd != null) {
            interfaceC0359Rd.b(i6);
        }
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final /* synthetic */ void h(KC kc) {
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final /* synthetic */ void l(int i6) {
    }

    @Override // com.google.android.gms.internal.ads.Vz
    public final void i(C1455xu c1455xu, boolean z5) {
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final /* synthetic */ void m(BD bd, C0620es c0620es) {
    }

    @Override // com.google.android.gms.internal.ads.ED
    public final /* synthetic */ void b(DD dd, int i6, long j6) {
    }
}
