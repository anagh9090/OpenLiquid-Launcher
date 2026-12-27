package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import m3.C1956d;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.dh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC0566dh implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11869k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f11870l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f11871m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f11872n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f11873o;

    public /* synthetic */ CallableC0566dh(C0910lc c0910lc, C0925lr c0925lr, C0925lr c0925lr2, C0925lr c0925lr3) {
        this.f11869k = 1;
        this.f11871m = c0910lc;
        this.f11870l = c0925lr;
        this.f11872n = c0925lr2;
        this.f11873o = c0925lr3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle;
        Bundle bundle2;
        switch (this.f11869k) {
            case 0:
                C0653fh c0653fh = (C0653fh) this.f11871m;
                c0653fh.getClass();
                C0910lc c0910lc = (C0910lc) ((W2.a) this.f11872n).get();
                JSONObject jSONObject = (JSONObject) ((C1500yv) this.f11873o).get();
                C0954mc c0954mc = (C0954mc) ((C0925lr) this.f11870l).f13031m.get();
                Q0.j jVar = c0653fh.f12144n;
                ((C0785ii) jVar.f2692a).k0(c0910lc);
                Context context = (Context) jVar.f2697h;
                Fm fm = new Fm(c0910lc.f12936q, (RunnableC1496yr) jVar.g, K.j(context, 9));
                EnumC1057or enumC1057or = EnumC1057or.f13462r;
                Tv Q5 = At.Q(new Em(jSONObject, c0954mc));
                C1188rr c1188rr = (C1188rr) jVar.f2694c;
                C0925lr a6 = c1188rr.b(Q5, enumC1057or).m(fm).a();
                C1128qa c1128qa = new C1128qa(2, jVar, c0910lc);
                C0250Ad c0250Ad = (C0250Ad) jVar.f2698i;
                C1500yv Z5 = At.Z(c1188rr.b(c1188rr.b(At.X(a6, c1128qa, c0250Ad), EnumC1057or.f13464t).o(new D9(13, (C1956d) jVar.f2693b)).a(), EnumC1057or.f13465u).m(new C0339Ob(22, jSONObject, c0954mc)).o(A1.r.f67A.f81p.p(context, (E1.a) jVar.e, (RunnableC1540zr) jVar.f2696f).a("google.afma.response.normalize", C1535zm.f15902d, AbstractC0996na.f13249c)).a(), new C1215sa(9, jVar, c0910lc), c0250Ad);
                Z5.a(new Rv(0, Z5, new Cl(3, jVar)), c0250Ad);
                return Z5;
            case 1:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14513S1)).booleanValue() && (bundle = ((C0910lc) this.f11871m).f12942w) != null) {
                    A1.r.f67A.f75j.getClass();
                    bundle.putLong("http-response-ready", System.currentTimeMillis());
                }
                return new C1535zm((Dm) ((C0925lr) this.f11870l).f13031m.get(), (JSONObject) ((C0925lr) this.f11872n).f13031m.get(), (C0954mc) ((C0925lr) this.f11873o).f13031m.get());
            default:
                Iterator it = ((ArrayList) this.f11871m).iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    Object obj = this.f11872n;
                    if (hasNext) {
                        Fp fp = (Fp) ((W2.a) it.next()).get();
                        if (fp != null) {
                            fp.a(obj);
                        }
                    } else {
                        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14513S1)).booleanValue() && (bundle2 = (Bundle) this.f11873o) != null) {
                            A1.r.f67A.f75j.getClass();
                            long currentTimeMillis = System.currentTimeMillis();
                            boolean z5 = obj instanceof Bundle;
                            Bundle bundle3 = (Bundle) this.f11870l;
                            if (z5) {
                                bundle2.putLong("client-signals-end", currentTimeMillis);
                                bundle2.putBundle("client_sig_latency_key", bundle3);
                            } else {
                                bundle2.putLong("gms-signals-end", currentTimeMillis);
                                bundle2.putBundle("gms_sig_latency_key", bundle3);
                            }
                        }
                        return obj;
                    }
                }
                break;
        }
    }

    public /* synthetic */ CallableC0566dh(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f11869k = i6;
        this.f11871m = obj;
        this.f11872n = obj2;
        this.f11873o = obj3;
        this.f11870l = obj4;
    }
}
