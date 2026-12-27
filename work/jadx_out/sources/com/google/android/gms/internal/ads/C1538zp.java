package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.zp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1538zp implements Fv, InterfaceC0816jD {

    /* renamed from: k, reason: collision with root package name */
    public boolean f15911k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f15912l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f15913m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f15914n;

    /* renamed from: o, reason: collision with root package name */
    public Object f15915o;

    /* renamed from: p, reason: collision with root package name */
    public Object f15916p;

    public /* synthetic */ C1538zp(Ap ap, String str, List list, Bundle bundle, boolean z5, boolean z6) {
        this.f15913m = ap;
        this.f15914n = str;
        this.f15915o = list;
        this.f15916p = bundle;
        this.f15911k = z5;
        this.f15912l = z6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0816jD
    public long b() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0816jD
    public void c(C0398Ya c0398Ya) {
        InterfaceC0816jD interfaceC0816jD = (InterfaceC0816jD) this.f15916p;
        if (interfaceC0816jD != null) {
            interfaceC0816jD.c(c0398Ya);
            c0398Ya = ((InterfaceC0816jD) this.f15916p).f();
        }
        ((CD) this.f15913m).c(c0398Ya);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0816jD
    public C0398Ya f() {
        InterfaceC0816jD interfaceC0816jD = (InterfaceC0816jD) this.f15916p;
        if (interfaceC0816jD != null) {
            return interfaceC0816jD.f();
        }
        return ((CD) this.f15913m).f7453n;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0816jD
    public boolean i() {
        if (this.f15911k) {
            return false;
        }
        InterfaceC0816jD interfaceC0816jD = (InterfaceC0816jD) this.f15916p;
        interfaceC0816jD.getClass();
        return interfaceC0816jD.i();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.CD, java.lang.Object] */
    public C1538zp(C0555dD c0555dD) {
        this.f15914n = c0555dD;
        ?? obj = new Object();
        obj.f7453n = C0398Ya.f11039d;
        this.f15913m = obj;
        this.f15911k = true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:1|(2:3|(7:5|6|7|8|(2:10|(2:12|(4:14|7b|24|25)(1:33))(3:34|(1:36)|(2:38|(2:40|41)(2:42|43))(2:44|45)))|46|(0)(0)))|49|50|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x005f, code lost:
    
        com.google.android.gms.ads.internal.util.E.l();
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    @Override // com.google.android.gms.internal.ads.Fv, com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public W2.a mo5b() {
        InterfaceC0691gb a6;
        final Ap ap = (Ap) this.f15913m;
        String str = (String) this.f15914n;
        final List list = (List) this.f15915o;
        final Bundle bundle = (Bundle) this.f15916p;
        boolean z5 = this.f15911k;
        boolean z6 = this.f15912l;
        ap.getClass();
        final C0264Cd c0264Cd = new C0264Cd();
        if (z6) {
            if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14677u1)).booleanValue()) {
                C1098po c1098po = ap.f7238f;
                c1098po.getClass();
                try {
                    c1098po.f13701a.put(str, c1098po.f13702b.a(str));
                } catch (RemoteException unused) {
                    com.google.android.gms.ads.internal.util.E.l();
                }
                ConcurrentHashMap concurrentHashMap = ap.f7238f.f13701a;
                if (concurrentHashMap.containsKey(str)) {
                    a6 = (InterfaceC0691gb) concurrentHashMap.get(str);
                    if (a6 == null) {
                        C1161r7 c1161r7 = AbstractC1293u7.f14621k1;
                        B1.r rVar = B1.r.f441d;
                        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                            int i6 = BinderC1273to.f14343o;
                            synchronized (BinderC1273to.class) {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("name", str);
                                        jSONObject.put("signal_error", "Adapter failed to instantiate");
                                        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14654q1)).booleanValue()) {
                                            jSONObject.put("signal_error_code", 1);
                                        }
                                        c0264Cd.b(jSONObject);
                                    } catch (JSONException unused2) {
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return c0264Cd;
                        }
                        throw null;
                    }
                    A1.r.f67A.f75j.getClass();
                    final InterfaceC0691gb interfaceC0691gb = a6;
                    final BinderC1273to binderC1273to = new BinderC1273to(str, interfaceC0691gb, c0264Cd, SystemClock.elapsedRealtime());
                    C1161r7 c1161r72 = AbstractC1293u7.f14648p1;
                    B1.r rVar2 = B1.r.f441d;
                    if (((Boolean) rVar2.f444c.a(c1161r72)).booleanValue()) {
                        ap.f7235b.schedule(new RunnableC0746hm(4, binderC1273to), ((Long) rVar2.f444c.a(AbstractC1293u7.f14608i1)).longValue(), TimeUnit.MILLISECONDS);
                    }
                    if (z5) {
                        if (((Boolean) rVar2.f444c.a(AbstractC1293u7.w1)).booleanValue()) {
                            ap.f7234a.a(new Runnable() { // from class: com.google.android.gms.internal.ads.yp
                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC0691gb interfaceC0691gb2 = interfaceC0691gb;
                                    Bundle bundle2 = bundle;
                                    List list2 = list;
                                    BinderC1273to binderC1273to2 = binderC1273to;
                                    Ap ap2 = Ap.this;
                                    ap2.getClass();
                                    try {
                                        interfaceC0691gb2.m0(new d2.b(ap2.f7237d), ap2.f7240i, bundle2, (Bundle) list2.get(0), ap2.e.e, binderC1273to2);
                                    } catch (RemoteException e) {
                                        c0264Cd.c(e);
                                    }
                                }
                            });
                            return c0264Cd;
                        }
                        interfaceC0691gb.m0(new d2.b(ap.f7237d), ap.f7240i, bundle, (Bundle) list.get(0), ap.e.e, binderC1273to);
                        return c0264Cd;
                    }
                    binderC1273to.j();
                    return c0264Cd;
                }
                a6 = null;
                if (a6 == null) {
                }
            }
        }
        a6 = ap.g.a(str);
        if (a6 == null) {
        }
    }
}
