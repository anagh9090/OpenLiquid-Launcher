package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Collections;

/* loaded from: classes.dex */
public final /* synthetic */ class Rh implements InterfaceC1531zi {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9991k;

    public /* synthetic */ Rh(int i6) {
        this.f9991k = i6;
    }

    private final void a(Object obj) {
        BinderC1493yo binderC1493yo = (BinderC1493yo) ((InterfaceC0654fi) obj);
        synchronized (binderC1493yo) {
            if (binderC1493yo.f15634l.e()) {
                binderC1493yo.f15634l.d();
            } else {
                binderC1493yo.f15634l.c();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1531zi, com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public final void mo1k(Object obj) {
        switch (this.f9991k) {
            case 0:
                ((Eh) obj).f();
                return;
            case 1:
                ((Eh) obj).b();
                return;
            case 2:
                ((Eh) obj).r();
                return;
            case 3:
                ((Eh) obj).c();
                return;
            case 4:
                ((Eh) obj).a();
                return;
            case 5:
                ((Vh) obj).a0();
                return;
            case 6:
                ((N1.a) obj).e();
                return;
            case 7:
                ((InterfaceC0436ai) obj).h();
                return;
            case 8:
                ((D1.j) obj).f0();
                return;
            case 9:
                ((D1.j) obj).w3();
                return;
            case 10:
                ((D1.j) obj).O();
                return;
            case 11:
                ((D1.j) obj).v2();
                return;
            case 12:
                ((D1.j) obj).d3();
                return;
            case 13:
                BinderC1493yo binderC1493yo = (BinderC1493yo) ((InterfaceC0654fi) obj);
                synchronized (binderC1493yo) {
                    try {
                        if (binderC1493yo.f15634l.e()) {
                            B1.Y0 y02 = binderC1493yo.f15638p.f8646b;
                            AbstractC1397wg abstractC1397wg = binderC1493yo.f15641s;
                            if (abstractC1397wg != null && abstractC1397wg.g() != null && binderC1493yo.f15638p.f8659q) {
                                y02 = L.f(binderC1493yo.f15633k, Collections.singletonList(binderC1493yo.f15641s.g()));
                            }
                            binderC1493yo.G3(y02);
                            Hq hq = binderC1493yo.f15638p;
                            hq.f8658p = true;
                            try {
                                binderC1493yo.H3(hq.f8645a);
                            } catch (RemoteException unused) {
                                E1.k.h("Failed to refresh the banner ad.");
                            }
                            binderC1493yo.f15638p.f8658p = false;
                            return;
                        }
                        C0488bq c0488bq = binderC1493yo.f15634l;
                        c0488bq.f11517h.i1(c0488bq.f11519j.a());
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 14:
                a(obj);
                return;
            case 15:
                ((InterfaceC1048oi) obj).f();
                return;
            case 16:
                ((InterfaceC1136qi) obj).d();
                return;
            case 17:
                ((InterfaceC1136qi) obj).i();
                return;
            case 18:
                ((InterfaceC1399wi) obj).g();
                return;
            case 19:
                ((InterfaceC1487yi) obj).f();
                return;
            case 20:
                ((Gi) obj).e("MalformedJson");
                return;
            case C0898l7.zzm /* 21 */:
                ((Gi) obj).c();
                return;
            case 22:
                ((Gi) obj).a();
                return;
            case 23:
                ((Hi) obj).l();
                return;
            case 24:
                ((Hi) obj).k();
                return;
            case 25:
                ((Ji) obj).f();
                return;
            case 26:
                ((Ji) obj).b();
                return;
            case 27:
                ((Ni) obj).w();
                return;
            case 28:
                ((Ri) obj).v0();
                return;
            default:
                ((Ri) obj).j0();
                return;
        }
    }
}
