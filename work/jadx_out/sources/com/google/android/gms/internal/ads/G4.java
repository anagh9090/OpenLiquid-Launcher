package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import dalvik.system.DexClassLoader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class G4 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8267k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f8268l;

    public /* synthetic */ G4(int i6, Object obj) {
        this.f8267k = i6;
        this.f8268l = obj;
    }

    private final void a() {
        boolean z5;
        if (((I4) this.f8268l).f8706b == null) {
            synchronized (I4.f8703c) {
                if (((I4) this.f8268l).f8706b != null) {
                    return;
                }
                boolean z6 = false;
                try {
                    z5 = ((Boolean) AbstractC1293u7.l2.t()).booleanValue();
                } catch (IllegalStateException unused) {
                    z5 = false;
                }
                if (z5) {
                    try {
                        I4.f8704d = Qs.a(((I4) this.f8268l).f8705a.f10899a, "ADSHIELD");
                    } catch (Throwable unused2) {
                    }
                }
                z6 = z5;
                ((I4) this.f8268l).f8706b = Boolean.valueOf(z6);
                I4.f8703c.open();
            }
        }
    }

    private final void b() {
        synchronized (((K5) this.f8268l).f9033m) {
            K5 k5 = (K5) this.f8268l;
            if (k5.f9034n && k5.f9035o) {
                k5.f9034n = false;
                E1.k.d("App went background");
                ArrayList arrayList = ((K5) this.f8268l).f9036p;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    try {
                        ((L5) obj).w(false);
                    } catch (Exception unused) {
                        E1.k.f();
                    }
                }
            } else {
                E1.k.d("App is still foreground");
            }
        }
    }

    private final void c() {
        O3 o32 = (O3) this.f8268l;
        synchronized (o32) {
            try {
                com.bumptech.glide.manager.w wVar = (com.bumptech.glide.manager.w) o32.f9556n;
                if (wVar.f6887m) {
                    B5 b52 = (B5) wVar.f6888n;
                    byte[] bArr = (byte[]) o32.f9555m;
                    C1511z5 c1511z5 = (C1511z5) b52;
                    Parcel Q5 = c1511z5.Q();
                    Q5.writeByteArray(bArr);
                    c1511z5.s2(Q5, 5);
                    C1511z5 c1511z52 = (C1511z5) ((B5) ((com.bumptech.glide.manager.w) o32.f9556n).f6888n);
                    Parcel Q6 = c1511z52.Q();
                    Q6.writeInt(0);
                    c1511z52.s2(Q6, 6);
                    B5 b53 = (B5) ((com.bumptech.glide.manager.w) o32.f9556n).f6888n;
                    int i6 = o32.f9554l;
                    C1511z5 c1511z53 = (C1511z5) b53;
                    Parcel Q7 = c1511z53.Q();
                    Q7.writeInt(i6);
                    c1511z53.s2(Q7, 7);
                    C1511z5 c1511z54 = (C1511z5) ((B5) ((com.bumptech.glide.manager.w) o32.f9556n).f6888n);
                    Parcel Q8 = c1511z54.Q();
                    Q8.writeIntArray(null);
                    c1511z54.s2(Q8, 4);
                    C1511z5 c1511z55 = (C1511z5) ((B5) ((com.bumptech.glide.manager.w) o32.f9556n).f6888n);
                    c1511z55.s2(c1511z55.Q(), 3);
                }
            } catch (RemoteException unused) {
                E1.k.j(3);
            }
        }
    }

    private final void d() {
        LinkedHashMap linkedHashMap;
        Q0.j jVar = (Q0.j) this.f8268l;
        while (true) {
            try {
                C1513z7 c1513z7 = (C1513z7) ((ArrayBlockingQueue) jVar.f2692a).take();
                C1469y7 a6 = c1513z7.a();
                if (!TextUtils.isEmpty(a6.f15510k)) {
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) jVar.f2693b;
                    synchronized (c1513z7.f15746c) {
                        A1.r.f67A.g.c();
                        linkedHashMap = c1513z7.f15745b;
                    }
                    jVar.t(jVar.n(linkedHashMap2, linkedHashMap), a6);
                }
            } catch (InterruptedException unused) {
                E1.k.j(5);
                return;
            }
        }
    }

    private final void e() {
        B1.r rVar;
        long longValue;
        long intValue;
        boolean booleanValue;
        boolean z5;
        B1.r rVar2;
        long j6;
        long j7;
        long j8;
        boolean z6;
        long j9;
        long j10;
        long j11;
        C1307ue c1307ue = (C1307ue) this.f8268l;
        String t5 = C1307ue.t(c1307ue.f14792o);
        try {
            C1161r7 c1161r7 = AbstractC1293u7.f14658r;
            rVar = B1.r.f441d;
            longValue = ((Long) rVar.f444c.a(c1161r7)).longValue() * 1000;
            intValue = ((Integer) rVar.f444c.a(AbstractC1293u7.f14652q)).intValue();
            booleanValue = ((Boolean) rVar.f444c.a(AbstractC1293u7.f14446G1)).booleanValue();
        } catch (Exception e) {
            E1.k.h("Failed to preload url " + c1307ue.f14792o + " Exception: " + e.getMessage());
            A1.r.f67A.g.h("VideoStreamExoPlayerCache.preload", e);
            c1307ue.g();
            c1307ue.l(c1307ue.f14792o, t5, "error", C1307ue.u("error", e));
        }
        synchronized (c1307ue) {
            try {
                A1.r.f67A.f75j.getClass();
                if (System.currentTimeMillis() - c1307ue.f14796s <= longValue) {
                    if (!c1307ue.f14793p) {
                        if (!c1307ue.f14794q) {
                            BD bd = c1307ue.f14791n.f7326q;
                            if (bd != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                long m1 = bd.m1();
                                if (m1 > 0) {
                                    long k12 = c1307ue.f14791n.f7326q.k1();
                                    if (k12 != c1307ue.f14797t) {
                                        if (k12 > 0) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        String str = c1307ue.f14792o;
                                        if (booleanValue) {
                                            C0258Be c0258Be = c1307ue.f14791n;
                                            if (c0258Be.f7318C != null && c0258Be.f7318C.f15560y) {
                                                j9 = 0;
                                            } else {
                                                j9 = c0258Be.f7330u;
                                            }
                                        } else {
                                            j9 = -1;
                                        }
                                        if (booleanValue) {
                                            j10 = c1307ue.f14791n.s();
                                        } else {
                                            j10 = -1;
                                        }
                                        if (booleanValue) {
                                            j11 = c1307ue.f14791n.o();
                                        } else {
                                            j11 = -1;
                                        }
                                        j6 = intValue;
                                        j7 = m1;
                                        long j12 = j10;
                                        j8 = k12;
                                        rVar2 = rVar;
                                        E1.f.f1061b.post(new RunnableC0912le(c1307ue, str, t5, j8, j7, j9, j12, j11, z6, C0258Be.f7314E.get(), C0258Be.f7315F.get()));
                                        c1307ue.f14797t = j8;
                                    } else {
                                        rVar2 = rVar;
                                        j6 = intValue;
                                        j7 = m1;
                                        j8 = k12;
                                    }
                                    if (j8 >= j7) {
                                        E1.f.f1061b.post(new RunnableC1044oe(c1307ue, c1307ue.f14792o, t5, j7));
                                    } else if (c1307ue.f14791n.f7330u >= j6 && j8 > 0) {
                                    }
                                } else {
                                    rVar2 = rVar;
                                }
                                com.google.android.gms.ads.internal.util.J.f6997l.postDelayed(new G4(13, c1307ue), ((Long) rVar2.f444c.a(AbstractC1293u7.f14664s)).longValue());
                                return;
                            }
                            throw new IOException("ExoPlayer was released during preloading.");
                        }
                        A1.r.f67A.f90y.f12676k.remove(c1307ue.f14795r);
                        return;
                    }
                    throw new IOException("Abort requested before buffering finished. ");
                }
                throw new IOException("Timeout reached. Limit: " + longValue + " ms");
            } finally {
            }
        }
    }

    private final void f() {
        C1266th c1266th = (C1266th) this.f8268l;
        synchronized (c1266th) {
            try {
                if (c1266th.f14319o.isDone()) {
                    return;
                }
                c1266th.f14319o.f(Boolean.TRUE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.hj, java.lang.Exception] */
    private final void g() {
        Lh lh = (Lh) this.f8268l;
        synchronized (lh) {
            E1.k.e("Timeout waiting for show call succeed to be called.");
            lh.q0(new Exception("Timeout for show call succeed."));
            lh.f9216o = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6 = 1;
        switch (this.f8267k) {
            case 0:
                synchronized (((H4) this.f8268l).f8537x) {
                    if (!((H4) this.f8268l).f8538y) {
                        ((H4) this.f8268l).f8538y = true;
                        try {
                            H4.k((H4) this.f8268l);
                        } catch (Exception e) {
                            ((H4) this.f8268l).f8529p.g(2023, -1L, e);
                        }
                        synchronized (((H4) this.f8268l).f8537x) {
                            ((H4) this.f8268l).f8538y = false;
                        }
                        return;
                    }
                    return;
                }
            case 1:
                a();
                return;
            case 2:
                ((ViewOnAttachStateChangeListenerC0460b5) this.f8268l).c();
                return;
            case 3:
                C1116q5 c1116q5 = (C1116q5) this.f8268l;
                try {
                    X4 x42 = c1116q5.f13752a;
                    DexClassLoader dexClassLoader = x42.f10901c;
                    byte[] bArr = x42.e;
                    String str = c1116q5.f13753b;
                    x42.f10902d.getClass();
                    Class<?> loadClass = dexClassLoader.loadClass(new String(C1110q.p(str, bArr), "UTF-8"));
                    if (loadClass != null) {
                        X4 x43 = c1116q5.f13752a;
                        byte[] bArr2 = x43.e;
                        String str2 = c1116q5.f13754c;
                        x43.f10902d.getClass();
                        c1116q5.f13755d = loadClass.getMethod(new String(C1110q.p(str2, bArr2), "UTF-8"), c1116q5.e);
                    }
                } catch (P4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException unused) {
                } catch (Throwable th) {
                    c1116q5.f13756f.countDown();
                    throw th;
                }
                c1116q5.f13756f.countDown();
                return;
            case 4:
                ((F5) this.f8268l).c(3);
                return;
            case 5:
                b();
                return;
            case 6:
                C0679g6.t((C0679g6) this.f8268l);
                return;
            case 7:
                c();
                return;
            case 8:
                d();
                return;
            case 9:
                ((C0846k) this.f8268l).k();
                return;
            case 10:
                Z0.l lVar = (Z0.l) this.f8268l;
                if (((C0767i6) lVar.f4263k) != null) {
                    ((C0767i6) lVar.f4263k).k();
                    Binder.flushPendingCommands();
                    return;
                }
                return;
            case 11:
                ((AbstractC0329Md) this.f8268l).x();
                return;
            case 12:
                A1.r.f67A.f90y.f12676k.remove((C0782ie) this.f8268l);
                return;
            case 13:
                e();
                return;
            case 14:
                C0354Qe c0354Qe = ((C0390We) this.f8268l).f10820k;
                com.google.android.gms.ads.internal.util.D d6 = c0354Qe.f9850k.f10177c0;
                d6.f6961c = true;
                if (d6.f6960b) {
                    d6.f();
                }
                D1.b Z5 = c0354Qe.f9850k.Z();
                if (Z5 != null) {
                    Z5.f842v.removeView(Z5.f836p);
                    Z5.L3(true);
                    return;
                }
                return;
            case 15:
                int i7 = C0390We.f10804P;
                Q0.j c6 = A1.r.f67A.g.c();
                HashSet hashSet = (HashSet) c6.g;
                String str3 = (String) this.f8268l;
                if (!hashSet.contains(str3)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("sdkVersion", (String) c6.f2696f);
                    linkedHashMap.put("ue", str3);
                    c6.t(c6.n((LinkedHashMap) c6.f2693b, linkedHashMap), null);
                    return;
                }
                return;
            case 16:
                Si si = A1.r.f67A.f87v;
                Pr pr = ((C0528cn) this.f8268l).f11653a;
                si.getClass();
                Si.o(new Xm(pr, i6));
                return;
            case 17:
                ((C0870kg) this.f8268l).f12808l.f12965d.a();
                return;
            case 18:
                ((C0870kg) this.f8268l).f12808l.f12965d.b();
                return;
            case 19:
                C1441xg c1441xg = (C1441xg) this.f8268l;
                R8 r8 = c1441xg.f15433o.f9089d;
                if (r8 != null) {
                    try {
                        B1.J j6 = (B1.J) c1441xg.f15435q.e();
                        d2.b bVar = new d2.b(c1441xg.f15428j);
                        Parcel Q5 = r8.Q();
                        AbstractC1467y5.e(Q5, j6);
                        AbstractC1467y5.e(Q5, bVar);
                        r8.s2(Q5, 1);
                        return;
                    } catch (RemoteException unused2) {
                        E1.k.f();
                        return;
                    }
                }
                return;
            case 20:
                Runnable runnable = (Runnable) ((AtomicReference) this.f8268l).getAndSet(null);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case C0898l7.zzm /* 21 */:
                ((Zg) this.f8268l).f11212c = false;
                return;
            case 22:
                C1047oh c1047oh = (C1047oh) this.f8268l;
                K.Q(c1047oh.f13412m);
                c1047oh.f13417r = true;
                return;
            case 23:
                f();
                return;
            case 24:
                g();
                return;
            case 25:
                ((Jj) this.f8268l).p();
                return;
            case 26:
                Nj nj = (Nj) this.f8268l;
                if (nj.f9475q == null) {
                    View view = new View(nj.f9472n.getContext());
                    nj.f9475q = view;
                    view.setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
                }
                if (nj.f9472n != nj.f9475q.getParent()) {
                    nj.f9472n.addView(nj.f9475q);
                    return;
                }
                return;
            case 27:
                ViewTreeObserverOnGlobalLayoutListenerC1225sk viewTreeObserverOnGlobalLayoutListenerC1225sk = (ViewTreeObserverOnGlobalLayoutListenerC1225sk) this.f8268l;
                try {
                    viewTreeObserverOnGlobalLayoutListenerC1225sk.getClass();
                    W1.w.b("#008 Must be called on the main UI thread.");
                    viewTreeObserverOnGlobalLayoutListenerC1225sk.I3();
                    Cj cj = viewTreeObserverOnGlobalLayoutListenerC1225sk.f14147m;
                    if (cj != null) {
                        cj.x();
                    }
                    viewTreeObserverOnGlobalLayoutListenerC1225sk.f14147m = null;
                    viewTreeObserverOnGlobalLayoutListenerC1225sk.f14145k = null;
                    viewTreeObserverOnGlobalLayoutListenerC1225sk.f14146l = null;
                    viewTreeObserverOnGlobalLayoutListenerC1225sk.f14148n = true;
                    return;
                } catch (RemoteException e4) {
                    E1.k.i("#007 Could not call remote method.", e4);
                    return;
                }
            case 28:
                String str4 = A1.r.f67A.g.d().y().e;
                boolean isEmpty = TextUtils.isEmpty(str4);
                C0264Cd c0264Cd = (C0264Cd) this.f8268l;
                if (!isEmpty) {
                    c0264Cd.b(str4);
                    return;
                } else {
                    c0264Cd.c(new Exception());
                    return;
                }
            default:
                ((C0571dm) this.f8268l).a();
                return;
        }
    }
}
