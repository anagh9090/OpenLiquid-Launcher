package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import r.C2044j;

/* renamed from: com.google.android.gms.internal.ads.zj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1532zj implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f15895k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Cj f15896l;

    public /* synthetic */ RunnableC1532zj(Cj cj, int i6) {
        this.f15895k = i6;
        this.f15896l = cj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15895k) {
            case 0:
                Cj cj = this.f15896l;
                try {
                    Gj gj = cj.f7523k;
                    int D5 = gj.D();
                    Kj kj = cj.f7527o;
                    if (D5 != 1) {
                        if (D5 != 2) {
                            if (D5 != 3) {
                                if (D5 != 6) {
                                    if (D5 != 7) {
                                        E1.k.e("Wrong native template id!");
                                        return;
                                    }
                                    P9 p9 = kj.e;
                                    if (p9 != null) {
                                        M9 m9 = (M9) cj.f7531s.e();
                                        Parcel Q5 = p9.Q();
                                        AbstractC1467y5.e(Q5, m9);
                                        p9.s2(Q5, 1);
                                        return;
                                    }
                                    return;
                                }
                                T8 t8 = kj.f9088c;
                                if (t8 != null) {
                                    cj.r();
                                    t8.q2((InterfaceC0420a9) cj.f7530r.e());
                                    return;
                                }
                                return;
                            }
                            String a6 = gj.a();
                            C2044j c2044j = kj.f9090f;
                            if (((P8) c2044j.get(a6)) != null) {
                                if (gj.R() != null) {
                                    cj.y("Google", true);
                                }
                                ((P8) c2044j.get(gj.a())).n3((J8) cj.f7532t.e());
                                return;
                            }
                            return;
                        }
                        K8 k8 = kj.f9087b;
                        if (k8 != null) {
                            cj.r();
                            G8 g8 = (G8) cj.f7529q.e();
                            Parcel Q6 = k8.Q();
                            AbstractC1467y5.e(Q6, g8);
                            k8.s2(Q6, 1);
                            return;
                        }
                        return;
                    }
                    L8 l8 = kj.f9086a;
                    if (l8 != null) {
                        cj.r();
                        H8 h8 = (H8) cj.f7528p.e();
                        Parcel Q7 = l8.Q();
                        AbstractC1467y5.e(Q7, h8);
                        l8.s2(Q7, 1);
                        return;
                    }
                    return;
                } catch (RemoteException unused) {
                    E1.k.f();
                    return;
                }
            default:
                Cj cj2 = this.f15896l;
                cj2.f7524l.d();
                Gj gj2 = cj2.f7523k;
                synchronized (gj2) {
                    try {
                        InterfaceC0306Ie interfaceC0306Ie = gj2.f8444i;
                        if (interfaceC0306Ie != null) {
                            interfaceC0306Ie.destroy();
                            gj2.f8444i = null;
                        }
                        InterfaceC0306Ie interfaceC0306Ie2 = gj2.f8445j;
                        if (interfaceC0306Ie2 != null) {
                            interfaceC0306Ie2.destroy();
                            gj2.f8445j = null;
                        }
                        InterfaceC0306Ie interfaceC0306Ie3 = gj2.f8446k;
                        if (interfaceC0306Ie3 != null) {
                            interfaceC0306Ie3.destroy();
                            gj2.f8446k = null;
                        }
                        W2.a aVar = gj2.f8448m;
                        if (aVar != null) {
                            aVar.cancel(false);
                            gj2.f8448m = null;
                        }
                        C0264Cd c0264Cd = gj2.f8449n;
                        if (c0264Cd != null) {
                            c0264Cd.cancel(false);
                            gj2.f8449n = null;
                        }
                        gj2.f8447l = null;
                        gj2.f8457v.clear();
                        gj2.f8458w.clear();
                        gj2.f8439b = null;
                        gj2.f8440c = null;
                        gj2.f8441d = null;
                        gj2.e = null;
                        gj2.f8443h = null;
                        gj2.f8450o = null;
                        gj2.f8451p = null;
                        gj2.f8452q = null;
                        gj2.f8454s = null;
                        gj2.f8455t = null;
                        gj2.f8456u = null;
                    } finally {
                    }
                }
                return;
        }
    }
}
