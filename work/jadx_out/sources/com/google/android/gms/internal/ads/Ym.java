package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.view.View;
import android.webkit.WebView;
import java.io.IOException;
import java.io.InputStream;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class Ym implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11067k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f11068l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f11069m;

    public /* synthetic */ Ym(int i6, Object obj, Object obj2) {
        this.f11067k = i6;
        this.f11068l = obj;
        this.f11069m = obj2;
    }

    private final void a() {
        IInterface abstractC1379w5;
        InterfaceC0753ht interfaceC0753ht;
        int i6 = 0;
        ServiceConnectionC1322ut serviceConnectionC1322ut = (ServiceConnectionC1322ut) this.f11068l;
        C0363Sb c0363Sb = serviceConnectionC1322ut.f14907a;
        IBinder iBinder = (IBinder) this.f11069m;
        int i7 = AbstractBinderC0709gt.f12299k;
        if (iBinder == null) {
            abstractC1379w5 = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.lmd.protocol.ILmdOverlayService");
            if (queryLocalInterface instanceof InterfaceC0753ht) {
                abstractC1379w5 = (InterfaceC0753ht) queryLocalInterface;
            } else {
                abstractC1379w5 = new AbstractC1379w5(iBinder, "com.google.android.play.core.lmd.protocol.ILmdOverlayService", 0);
            }
        }
        c0363Sb.f10137t = (InterfaceC0753ht) abstractC1379w5;
        ((Gw) serviceConnectionC1322ut.f14907a.f10131n).d("linkToDeath", new Object[0]);
        try {
            interfaceC0753ht = (InterfaceC0753ht) serviceConnectionC1322ut.f14907a.f10137t;
        } catch (RemoteException e) {
            ((Gw) serviceConnectionC1322ut.f14907a.f10131n).c(e, "linkToDeath failed", new Object[0]);
        }
        if (interfaceC0753ht != null) {
            interfaceC0753ht.asBinder().linkToDeath((C1234st) serviceConnectionC1322ut.f14907a.f10134q, 0);
            C0363Sb c0363Sb2 = serviceConnectionC1322ut.f14907a;
            c0363Sb2.f10129l = false;
            synchronized (((ArrayList) c0363Sb2.f10132o)) {
                try {
                    ArrayList arrayList = (ArrayList) serviceConnectionC1322ut.f14907a.f10132o;
                    int size = arrayList.size();
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        ((Runnable) obj).run();
                    }
                    ((ArrayList) serviceConnectionC1322ut.f14907a.f10132o).clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        throw null;
    }

    private final void b() {
        C1066p c1066p = (C1066p) this.f11068l;
        KC kc = (KC) this.f11069m;
        c1066p.getClass();
        synchronized (kc) {
        }
        int i6 = AbstractC1230sp.f14158a;
        HD hd = c1066p.f13486b.f10780k.f11141A;
        hd.i(hd.j((C1389wF) hd.f8550n.f12242o), 1013, new FD(18));
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x036a A[Catch: all -> 0x0236, TryCatch #3 {all -> 0x0236, blocks: (B:92:0x0217, B:94:0x0233, B:97:0x0239, B:99:0x02fc, B:102:0x0301, B:103:0x0308, B:105:0x036a, B:106:0x0376, B:107:0x039c), top: B:91:0x0217 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        C0909lb c0909lb;
        long j6;
        boolean z5;
        V m5;
        switch (this.f11067k) {
            case 0:
                C1258tG.c(((C1214sG) this.f11069m).f14091a, ((Mn) this.f11068l).c());
                return;
            case 1:
                Rr rr = Rr.f10024k;
                C0431ad c0431ad = (C0431ad) this.f11068l;
                Iterator it = ((HashMap) c0431ad.f11334n).values().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    View view = (View) this.f11069m;
                    if (hasNext) {
                        Pr pr = (Pr) it.next();
                        if (!pr.f9790f) {
                            pr.f9787b.a(view, rr);
                        }
                    } else {
                        ((C0490bs) c0431ad.f11335o).a(view, rr);
                        return;
                    }
                }
            case 2:
                C0431ad c0431ad2 = (C0431ad) this.f11068l;
                Iterator it2 = ((HashMap) c0431ad2.f11334n).values().iterator();
                while (it2.hasNext()) {
                    ((Pr) it2.next()).a();
                }
                Timer timer = new Timer();
                timer.schedule(new Um(c0431ad2, (C0348Pe) this.f11069m, timer), 1000L);
                return;
            case 3:
                C1360vn c1360vn = (C1360vn) this.f11068l;
                c1360vn.getClass();
                C0354Qe c0354Qe = (C0354Qe) this.f11069m;
                c0354Qe.r();
                BinderC0378Ue u4 = c0354Qe.f9850k.u();
                B1.S0 s02 = ((Iq) c1360vn.e).f8774a;
                if (s02 != null && u4 != null) {
                    u4.I3(s02);
                }
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14552Z0)).booleanValue() && !c0354Qe.isAttachedToWindow()) {
                    c0354Qe.onPause();
                    c0354Qe.f9850k.f10185k0 = true;
                    return;
                }
                return;
            case 4:
                ((Eo) ((Qq) ((C0679g6) ((C0031n) this.f11068l).f433p).f12240m).f9902n).z0((B1.A0) this.f11069m);
                return;
            case 5:
                ((Wp) ((C0031n) this.f11068l).f433p).f10863d.z0((B1.A0) this.f11069m);
                return;
            case 6:
                ((C1275tq) ((C0031n) this.f11068l).f433p).f14352d.z0((B1.A0) this.f11069m);
                return;
            case 7:
                InputStream inputStream = (InputStream) this.f11068l;
                try {
                    try {
                        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream((ParcelFileDescriptor) this.f11069m);
                        try {
                            a2.b.d(inputStream, autoCloseOutputStream, false);
                            autoCloseOutputStream.close();
                            inputStream.close();
                            return;
                        } finally {
                        }
                    } finally {
                    }
                } catch (IOException unused) {
                    return;
                }
            case 8:
                ((C1188rr) ((C0679g6) this.f11068l).f12243p).f14025c.g1(new C1101pr((C0925lr) this.f11069m, 1));
                return;
            case 9:
                RunnableC1540zr runnableC1540zr = (RunnableC1540zr) this.f11068l;
                C1408wr c1408wr = (C1408wr) this.f11069m;
                runnableC1540zr.getClass();
                synchronized (RunnableC1540zr.f15991u) {
                    try {
                        if (!runnableC1540zr.f16000r) {
                            runnableC1540zr.f16000r = true;
                            if (RunnableC1540zr.a()) {
                                try {
                                    com.google.android.gms.ads.internal.util.J j7 = A1.r.f67A.f70c;
                                    runnableC1540zr.f15996n = com.google.android.gms.ads.internal.util.J.E(runnableC1540zr.f15993k);
                                } catch (RemoteException | RuntimeException e) {
                                    A1.r.f67A.g.i("CuiMonitor.gettingAppIdFromManifest", e);
                                }
                                T1.f fVar = T1.f.f3189b;
                                Context context = runnableC1540zr.f15993k;
                                fVar.getClass();
                                runnableC1540zr.f15997o = T1.f.a(context);
                                C1161r7 c1161r7 = AbstractC1293u7.P7;
                                B1.r rVar = B1.r.f441d;
                                int intValue = ((Integer) rVar.f444c.a(c1161r7)).intValue();
                                if (((Boolean) rVar.f444c.a(AbstractC1293u7.Qa)).booleanValue()) {
                                    long j8 = intValue;
                                    AbstractC0257Bd.f7312d.scheduleWithFixedDelay(runnableC1540zr, j8, j8, TimeUnit.MILLISECONDS);
                                } else {
                                    long j9 = intValue;
                                    AbstractC0257Bd.f7312d.scheduleAtFixedRate(runnableC1540zr, j9, j9, TimeUnit.MILLISECONDS);
                                }
                            }
                        }
                    } finally {
                    }
                }
                if (RunnableC1540zr.a() && c1408wr != null) {
                    synchronized (RunnableC1540zr.f15990t) {
                        try {
                            int x2 = ((Fr) runnableC1540zr.f15995m.f8546l).x();
                            C1161r7 c1161r72 = AbstractC1293u7.Q7;
                            B1.r rVar2 = B1.r.f441d;
                            if (x2 < ((Integer) rVar2.f444c.a(c1161r72)).intValue()) {
                                Ar x5 = Br.x();
                                int i6 = c1408wr.f15236m;
                                x5.e();
                                Br.R((Br) x5.f8546l, i6);
                                boolean z6 = c1408wr.f15227b;
                                x5.e();
                                Br.F((Br) x5.f8546l, z6);
                                long j10 = c1408wr.f15226a;
                                x5.e();
                                Br.G((Br) x5.f8546l, j10);
                                x5.e();
                                Br.S((Br) x5.f8546l);
                                String str2 = runnableC1540zr.f15994l.f1050k;
                                x5.e();
                                Br.I((Br) x5.f8546l, str2);
                                String str3 = runnableC1540zr.f15996n;
                                x5.e();
                                Br.J((Br) x5.f8546l, str3);
                                String str4 = Build.VERSION.RELEASE;
                                x5.e();
                                Br.K((Br) x5.f8546l);
                                int i7 = Build.VERSION.SDK_INT;
                                x5.e();
                                Br.L((Br) x5.f8546l, i7);
                                int i8 = c1408wr.f15238o;
                                x5.e();
                                Br.T((Br) x5.f8546l, i8);
                                int i9 = c1408wr.f15228c;
                                x5.e();
                                Br.N((Br) x5.f8546l, i9);
                                long j11 = runnableC1540zr.f15997o;
                                x5.e();
                                Br.O((Br) x5.f8546l, j11);
                                int i10 = c1408wr.f15237n;
                                x5.e();
                                Br.U((Br) x5.f8546l, i10);
                                String str5 = c1408wr.f15229d;
                                x5.e();
                                Br.P((Br) x5.f8546l, str5);
                                String str6 = c1408wr.e;
                                x5.e();
                                Br.Q((Br) x5.f8546l, str6);
                                String str7 = c1408wr.f15230f;
                                x5.e();
                                Br.y((Br) x5.f8546l, str7);
                                Vk a6 = runnableC1540zr.f15998p.a(c1408wr.f15230f);
                                if (a6 != null && (c0909lb = a6.f10698b) != null) {
                                    str = c0909lb.toString();
                                    x5.e();
                                    Br.z((Br) x5.f8546l, str);
                                    String str8 = c1408wr.g;
                                    x5.e();
                                    Br.A((Br) x5.f8546l, str8);
                                    int i11 = c1408wr.f15231h;
                                    x5.e();
                                    Br.E((Br) x5.f8546l, i11);
                                    String str9 = c1408wr.f15234k;
                                    x5.e();
                                    Br.D((Br) x5.f8546l, str9);
                                    String str10 = c1408wr.f15232i;
                                    x5.e();
                                    Br.B((Br) x5.f8546l, str10);
                                    String str11 = c1408wr.f15233j;
                                    x5.e();
                                    Br.C((Br) x5.f8546l, str11);
                                    long j12 = c1408wr.f15235l;
                                    x5.e();
                                    Br.H((Br) x5.f8546l, j12);
                                    if (((Boolean) rVar2.f444c.a(AbstractC1293u7.U7)).booleanValue()) {
                                        AbstractCollection abstractCollection = runnableC1540zr.f15999q;
                                        x5.e();
                                        Br.M((Br) x5.f8546l, abstractCollection);
                                    }
                                    Cr cr = runnableC1540zr.f15995m;
                                    Dr x6 = Er.x();
                                    x6.e();
                                    Er.y((Er) x6.f8546l, (Br) x5.b());
                                    cr.e();
                                    Fr.A((Fr) cr.f8546l, (Er) x6.b());
                                    return;
                                }
                                str = "";
                                x5.e();
                                Br.z((Br) x5.f8546l, str);
                                String str82 = c1408wr.g;
                                x5.e();
                                Br.A((Br) x5.f8546l, str82);
                                int i112 = c1408wr.f15231h;
                                x5.e();
                                Br.E((Br) x5.f8546l, i112);
                                String str92 = c1408wr.f15234k;
                                x5.e();
                                Br.D((Br) x5.f8546l, str92);
                                String str102 = c1408wr.f15232i;
                                x5.e();
                                Br.B((Br) x5.f8546l, str102);
                                String str112 = c1408wr.f15233j;
                                x5.e();
                                Br.C((Br) x5.f8546l, str112);
                                long j122 = c1408wr.f15235l;
                                x5.e();
                                Br.H((Br) x5.f8546l, j122);
                                if (((Boolean) rVar2.f444c.a(AbstractC1293u7.U7)).booleanValue()) {
                                }
                                Cr cr2 = runnableC1540zr.f15995m;
                                Dr x62 = Er.x();
                                x62.e();
                                Er.y((Er) x62.f8546l, (Br) x5.b());
                                cr2.e();
                                Fr.A((Fr) cr2.f8546l, (Er) x62.b());
                                return;
                            }
                            return;
                        } finally {
                        }
                    }
                }
                return;
            case 10:
                K.e0((WebView) this.f11068l, (String) this.f11069m);
                return;
            case 11:
                ((r2.g) this.f11069m).b(Qs.a((Context) this.f11068l, "GLAS"));
                return;
            case 12:
                a();
                return;
            case 13:
                ((Bv) this.f11068l).r((AbstractC0972mu) this.f11069m);
                return;
            case 14:
                ZC zc = (ZC) this.f11068l;
                x1.c cVar = (x1.c) this.f11069m;
                int i12 = zc.f11149I - cVar.f25021b;
                zc.f11149I = i12;
                boolean z7 = true;
                if (cVar.f25023d) {
                    zc.f11150J = cVar.f25022c;
                    zc.f11151K = true;
                }
                if (cVar.g) {
                    zc.f11152L = cVar.e;
                }
                if (i12 == 0) {
                    AbstractC0519ce abstractC0519ce = ((C1255tD) cVar.f25024f).f14240a;
                    if (!zc.f11168b0.f14240a.o() && abstractC0519ce.o()) {
                        zc.f11169c0 = -1;
                        zc.f11170d0 = 0L;
                    }
                    if (!abstractC0519ce.o()) {
                        List asList = Arrays.asList(((C1475yD) abstractC0519ce).f15528h);
                        if (asList.size() == zc.f11184y.size()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        K.W(z5);
                        for (int i13 = 0; i13 < asList.size(); i13++) {
                            ((YC) zc.f11184y.get(i13)).f11036b = (AbstractC0519ce) asList.get(i13);
                        }
                    }
                    long j13 = -9223372036854775807L;
                    if (zc.f11151K) {
                        if (((C1255tD) cVar.f25024f).f14241b.equals(zc.f11168b0.f14241b) && ((C1255tD) cVar.f25024f).f14243d == zc.f11168b0.f14254q) {
                            z7 = false;
                        }
                        if (z7) {
                            if (!abstractC0519ce.o() && !((C1255tD) cVar.f25024f).f14241b.b()) {
                                C1255tD c1255tD = (C1255tD) cVar.f25024f;
                                C1389wF c1389wF = c1255tD.f14241b;
                                long j14 = c1255tD.f14243d;
                                abstractC0519ce.n(c1389wF.f15144a, zc.f11183x);
                                j13 = j14;
                            } else {
                                j13 = ((C1255tD) cVar.f25024f).f14243d;
                            }
                        }
                        j6 = j13;
                    } else {
                        j6 = -9223372036854775807L;
                        z7 = false;
                    }
                    zc.f11151K = false;
                    zc.u1((C1255tD) cVar.f25024f, 1, zc.f11152L, z7, zc.f11150J, j6, -1);
                    return;
                }
                return;
            case 15:
                b();
                return;
            case 16:
                C1066p c1066p = ((C1388wE) ((C1103pt) this.f11068l).f13715l).f15132H0;
                Handler handler = c1066p.f13485a;
                if (handler != null) {
                    handler.post(new RunnableC0425aE(c1066p, (C0512cE) this.f11069m, 4));
                    return;
                }
                return;
            default:
                JF jf = (JF) this.f11068l;
                G0 g02 = jf.f8900y;
                V v5 = (V) this.f11069m;
                if (g02 == null) {
                    m5 = v5;
                } else {
                    m5 = new M(-9223372036854775807L, 0L);
                }
                jf.f8871G = m5;
                jf.f8872H = v5.b();
                boolean z8 = false;
                int i14 = 1;
                if (!jf.f8878N && v5.b() == -9223372036854775807L) {
                    z8 = true;
                }
                jf.f8873I = z8;
                if (true == z8) {
                    i14 = 7;
                }
                jf.f8874J = i14;
                if (jf.f8867C) {
                    jf.f8890o.s(jf.f8872H, v5.g(), jf.f8873I);
                    return;
                } else {
                    jf.w();
                    return;
                }
        }
    }
}
