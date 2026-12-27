package com.google.android.gms.internal.ads;

import W1.InterfaceC0138c;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import d2.InterfaceC1722a;
import java.io.EOFException;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class O4 implements InterfaceC1417x, R3, Ds, InterfaceC0138c, Qv, InterfaceC0278Ed, G1.c, InterfaceC1531zi {

    /* renamed from: m, reason: collision with root package name */
    public static final Gy f9557m = new Gy(10);

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9558k;

    /* renamed from: l, reason: collision with root package name */
    public Object f9559l;

    public /* synthetic */ O4(int i6, Object obj) {
        this.f9558k = i6;
        this.f9559l = obj;
    }

    public static O4 m(Context context) {
        if (context == null) {
            return null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        O4 o42 = new O4(0);
        if (connectivityManager != null && Build.VERSION.SDK_INT >= 24) {
            try {
                connectivityManager.registerDefaultNetworkCallback(new androidx.work.impl.constraints.trackers.e(2, o42));
                return o42;
            } catch (RuntimeException unused) {
                synchronized (O4.class) {
                    o42.f9559l = null;
                }
            }
        }
        return o42;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1471y9 a(B b2, C1110q c1110q) {
        boolean z5;
        N0 n02;
        int i6;
        boolean z6;
        int i7 = 10;
        C0660fo c0660fo = (C0660fo) this.f9559l;
        C1471y9 c1471y9 = null;
        int i8 = 0;
        while (true) {
            try {
                b2.D(c0660fo.f12171a, 0, i7, false);
                c0660fo.i(0);
                if (c0660fo.w() != 4801587) {
                    break;
                }
                c0660fo.j(3);
                int t5 = c0660fo.t();
                int i9 = t5 + 10;
                if (c1471y9 == null) {
                    byte[] bArr = new byte[i9];
                    System.arraycopy(c0660fo.f12171a, 0, bArr, 0, i7);
                    b2.D(bArr, i7, t5, false);
                    ArrayList arrayList = new ArrayList();
                    C0660fo c0660fo2 = new C0660fo(i9, bArr);
                    if (c0660fo2.n() < i7) {
                        AbstractC0821jb.x("Data too short to be an ID3 tag");
                    } else {
                        int w5 = c0660fo2.w();
                        if (w5 != 4801587) {
                            AbstractC0821jb.x("Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(w5))));
                        } else {
                            int u4 = c0660fo2.u();
                            c0660fo2.j(1);
                            int u5 = c0660fo2.u();
                            int t6 = c0660fo2.t();
                            if (u4 == 2) {
                                if ((u5 & 64) != 0) {
                                    AbstractC0821jb.x("Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                                }
                                int i10 = t6;
                                if (u4 >= 4 && (u5 & 128) != 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                n02 = new N0(u4, i10, z5);
                            } else {
                                if (u4 == 3) {
                                    if ((u5 & 64) != 0) {
                                        int p5 = c0660fo2.p();
                                        c0660fo2.j(p5);
                                        t6 -= p5 + 4;
                                    }
                                } else if (u4 == 4) {
                                    if ((u5 & 64) != 0) {
                                        int t7 = c0660fo2.t();
                                        c0660fo2.j(t7 - 4);
                                        t6 -= t7;
                                    }
                                    if ((u5 & 16) != 0) {
                                        t6 -= 10;
                                    }
                                } else {
                                    AbstractC1854a.t("Skipped ID3 tag with unsupported majorVersion=", u4);
                                }
                                int i102 = t6;
                                if (u4 >= 4) {
                                }
                                z5 = false;
                                n02 = new N0(u4, i102, z5);
                            }
                            if (n02 != null) {
                                int i11 = c0660fo2.f12172b;
                                int i12 = n02.f9407a;
                                if (i12 == 2) {
                                    i6 = 6;
                                } else {
                                    i6 = 10;
                                }
                                boolean z7 = n02.f9408b;
                                int i13 = n02.f9409c;
                                if (z7) {
                                    i13 = AbstractC0821jb.t(i13, c0660fo2);
                                }
                                c0660fo2.h(i11 + i13);
                                if (!AbstractC0821jb.D(c0660fo2, i12, i6, false)) {
                                    if (i12 == 4 && AbstractC0821jb.D(c0660fo2, 4, i6, true)) {
                                        z6 = true;
                                    } else {
                                        AbstractC1854a.t("Failed to validate ID3 tag with majorVersion=", i12);
                                    }
                                } else {
                                    z6 = false;
                                }
                                while (c0660fo2.n() >= i6) {
                                    O0 E5 = AbstractC0821jb.E(i12, c0660fo2, z6, c1110q);
                                    if (E5 != null) {
                                        arrayList.add(E5);
                                    }
                                }
                                c1471y9 = new C1471y9(arrayList);
                            }
                            c1471y9 = null;
                        }
                    }
                    n02 = null;
                    if (n02 != null) {
                    }
                    c1471y9 = null;
                } else {
                    b2.g(t5, false);
                }
                i8 += i9;
                i7 = 10;
            } catch (EOFException unused) {
            }
        }
        b2.f7259p = 0;
        b2.g(i8, false);
        return c1471y9;
    }

    @Override // com.google.android.gms.internal.ads.R3
    public File b() {
        return (File) this.f9559l;
    }

    public AtomicReference c(String str) {
        synchronized (this) {
            try {
                if (!((HashMap) this.f9559l).containsKey(str)) {
                    ((HashMap) this.f9559l).put(str, new AtomicReference());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (AtomicReference) ((HashMap) this.f9559l).get(str);
    }

    @Override // G1.c
    public void d(D1.g gVar) {
        switch (this.f9558k) {
            case 15:
                try {
                    ((InterfaceC0392Xa) this.f9559l).q(gVar.d());
                    return;
                } catch (RemoteException unused) {
                    E1.k.f();
                    return;
                }
            case 16:
                try {
                    ((InterfaceC0429ab) this.f9559l).q(gVar.d());
                    return;
                } catch (RemoteException unused2) {
                    E1.k.f();
                    return;
                }
            case 17:
                try {
                    ((InterfaceC0516cb) this.f9559l).q(gVar.d());
                    return;
                } catch (RemoteException unused3) {
                    E1.k.f();
                    return;
                }
            default:
                try {
                    ((InterfaceC0603eb) this.f9559l).q(gVar.d());
                    return;
                } catch (RemoteException unused4) {
                    E1.k.f();
                    return;
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.Ds
    public void e(int i6, long j6) {
        ((V0.b) this.f9559l).h(i6, System.currentTimeMillis() - j6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1417x
    public long f(long j6) {
        N n2 = (N) this.f9559l;
        return Math.max(0L, Math.min((j6 * n2.e) / 1000000, n2.f9404j - 1));
    }

    @Override // W1.InterfaceC0138c
    public void f0(T1.b bVar) {
        synchronized (((C0679g6) this.f9559l).f12240m) {
            C0679g6 c0679g6 = (C0679g6) this.f9559l;
            c0679g6.f12243p = null;
            if (((C0767i6) c0679g6.f12241n) != null) {
                c0679g6.f12241n = null;
            }
            c0679g6.f12240m.notifyAll();
        }
    }

    @Override // com.google.android.gms.internal.ads.Ds
    public void g(int i6, long j6, String str) {
        ((V0.b) this.f9559l).k(i6, System.currentTimeMillis() - j6, null, null, str);
    }

    public VE[] h(Handler handler, WC wc, WC wc2) {
        int i6 = 4;
        C0258Be c0258Be = (C0258Be) this.f9559l;
        Context context = c0258Be.f7320k;
        Ns ns = new Ns(context);
        K.W(!ns.f9508k);
        ns.f9508k = true;
        if (((Bt) ns.f9511n) == null) {
            ns.f9511n = new Bt(new InterfaceC0609eh[0]);
        }
        if (((C1064oy) ns.f9512o) == null) {
            ns.f9512o = new C1064oy(context);
        }
        C1388wE c1388wE = new C1388wE(context, new C0441an(context, i6), handler, wc2, new C1300uE(ns));
        Context context2 = c0258Be.f7320k;
        return new VE[]{c1388wE, new C0454b(context2, new C0441an(context2, i6), handler, wc)};
    }

    public void j(I3 i32, V0.b bVar, Rv rv) {
        synchronized (i32.f8695o) {
            i32.f8699s = true;
        }
        i32.d("post-response");
        ((A3) this.f9559l).f7152l.post(new RunnableC1022o(i32, bVar, rv, 1));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0278Ed
    public void k(Object obj) {
        switch (this.f9558k) {
            case 14:
                W4.h hVar = (W4.h) this.f9559l;
                hVar.getClass();
                if (((V9) obj).f10526k.f9850k.N()) {
                    hVar.f3980a = 1;
                    return;
                }
                return;
            case 24:
                ((Ih) obj).q0((C0743hj) this.f9559l);
                return;
            case 25:
                ((Xh) obj).t0((Sg) this.f9559l);
                return;
            case 26:
                ((InterfaceC0828ji) obj).k((Eq) this.f9559l);
                return;
            case 28:
                ((InterfaceC1399wi) obj).U((T6) this.f9559l);
                return;
            default:
                ((E5) obj).C0((D5) this.f9559l);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
        switch (this.f9558k) {
            case 12:
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f9559l;
                new com.google.android.gms.ads.internal.util.w(interfaceC0306Ie.getContext(), interfaceC0306Ie.m().f1050k, (String) obj).e();
                return;
            case 20:
                C0364Sc.f10138l.remove((W2.a) this.f9559l);
                return;
            default:
                String str = (String) obj;
                C0783ig c0783ig = (C0783ig) this.f9559l;
                Lq lq = c0783ig.f12519r;
                C1539zq c1539zq = c0783ig.f12517p;
                ArrayList b2 = c0783ig.f12518q.b(c0783ig.f12516o, c1539zq, false, "", str, c1539zq.f15947c);
                int i6 = 1;
                if (true == A1.r.f67A.g.a(c0783ig.f12512k)) {
                    i6 = 2;
                }
                lq.c(i6, b2);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6 */
    public List n(O3 o32) {
        boolean z5;
        String str;
        int i6;
        List list;
        byte[] bArr;
        C0660fo c0660fo = new C0660fo((byte[]) o32.f9556n);
        ArrayList arrayList = (Iu) this.f9559l;
        while (c0660fo.n() > 0) {
            int u4 = c0660fo.u();
            int u5 = c0660fo.f12172b + c0660fo.u();
            if (u4 == 134) {
                arrayList = new ArrayList();
                int u6 = c0660fo.u() & 31;
                for (int i7 = 0; i7 < u6; i7++) {
                    String a6 = c0660fo.a(3, AbstractC1498yt.f15670c);
                    int u7 = c0660fo.u();
                    if ((u7 & 128) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        i6 = u7 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i6 = 1;
                    }
                    byte u8 = (byte) c0660fo.u();
                    c0660fo.j(1);
                    if (z5) {
                        if ((u8 & 64) != 0) {
                            bArr = new byte[]{1};
                        } else {
                            bArr = new byte[]{0};
                        }
                        list = Collections.singletonList(bArr);
                    } else {
                        list = null;
                    }
                    S s4 = new S();
                    s4.b(str);
                    s4.f10046d = a6;
                    s4.f10040D = i6;
                    s4.f10054n = list;
                    arrayList.add(new A0(s4));
                }
            }
            c0660fo.i(u5);
            arrayList = arrayList;
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        switch (this.f9558k) {
            case 12:
                A1.r.f67A.g.i("DefaultGmsgHandlers.attributionReportingManager", th);
                return;
            case 20:
                C0364Sc.f10138l.remove((W2.a) this.f9559l);
                return;
            default:
                return;
        }
    }

    public O4(Handler handler) {
        this.f9558k = 6;
        this.f9559l = new A3(handler, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        ((java.util.ArrayList) r5.f9559l).add(new com.google.android.gms.internal.ads.C1514z8(r4));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public O4(InterfaceC1250t8 interfaceC1250t8) {
        IBinder iBinder;
        this.f9558k = 11;
        this.f9559l = new ArrayList();
        try {
            interfaceC1250t8.h();
        } catch (RemoteException unused) {
            E1.k.f();
        }
        try {
            ArrayList g = interfaceC1250t8.g();
            int size = g.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = g.get(i6);
                i6++;
                InterfaceC1470y8 interfaceC1470y8 = null;
                if ((obj instanceof IBinder) && (iBinder = (IBinder) obj) != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                    interfaceC1470y8 = queryLocalInterface instanceof InterfaceC1470y8 ? (InterfaceC1470y8) queryLocalInterface : new C1426x8(iBinder);
                }
            }
        } catch (RemoteException unused2) {
            E1.k.f();
        }
    }

    public O4(InterfaceC1470y8 interfaceC1470y8) {
        this.f9558k = 19;
        this.f9559l = interfaceC1470y8;
        try {
            InterfaceC1722a c6 = interfaceC1470y8.c();
            if (c6 != null) {
            }
        } catch (RemoteException unused) {
            E1.k.f();
        }
        try {
            ((InterfaceC1470y8) this.f9559l).a();
        } catch (RemoteException unused2) {
            E1.k.f();
        }
        try {
            ((InterfaceC1470y8) this.f9559l).e();
        } catch (RemoteException unused3) {
            E1.k.f();
        }
        try {
            ((InterfaceC1470y8) this.f9559l).j();
        } catch (RemoteException unused4) {
            E1.k.f();
        }
        try {
            ((InterfaceC1470y8) this.f9559l).f();
        } catch (RemoteException unused5) {
            E1.k.f();
        }
    }

    public O4(int i6) {
        this.f9558k = i6;
        switch (i6) {
            case 1:
                C0772iB c0772iB = C0772iB.f12463c;
                C1103pt c1103pt = new C1103pt(5, new InterfaceC0466bB[]{C1110q.f13735v, f9557m});
                Charset charset = RA.f9955a;
                this.f9559l = c1103pt;
                return;
            case 2:
                this.f9559l = new C0660fo(10);
                return;
            case 9:
                this.f9559l = new HashMap();
                return;
            default:
                return;
        }
    }

    private final void i(Throwable th) {
    }
}
