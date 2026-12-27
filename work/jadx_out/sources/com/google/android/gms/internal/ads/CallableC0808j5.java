package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.j5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC0808j5 implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12591k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f12592l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f12593m;

    public /* synthetic */ CallableC0808j5(int i6, Object obj, Object obj2) {
        this.f12591k = i6;
        this.f12592l = obj;
        this.f12593m = obj2;
    }

    private final Object a() {
        C0264Cd c0264Cd;
        C0431ad c0431ad = (C0431ad) this.f12592l;
        C0910lc c0910lc = (C0910lc) this.f12593m;
        C0571dm c0571dm = (C0571dm) c0431ad.f11334n;
        synchronized (c0571dm.f12281l) {
            try {
                if (c0571dm.f12282m) {
                    c0264Cd = c0571dm.f12280k;
                } else {
                    c0571dm.f12282m = true;
                    c0571dm.f12284o = c0910lc;
                    c0571dm.f12285p.n();
                    c0571dm.f12280k.f7474k.a(new G4(29, c0571dm), AbstractC0257Bd.f7313f);
                    AbstractC0702gm.b(c0571dm.f11896r, c0571dm.f12280k, c0571dm.f11897s);
                    c0264Cd = c0571dm.f12280k;
                }
            } finally {
            }
        }
        return (C1052om) c0264Cd.f7474k.get(((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.f14527U4)).intValue(), TimeUnit.SECONDS);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C1042oc a6;
        switch (this.f12591k) {
            case 0:
                Future future = ((X4) this.f12592l).f10907k;
                if (future != null) {
                    future.get();
                }
                C1115q4 c1115q4 = ((X4) this.f12592l).f10906j;
                if (c1115q4 != null) {
                    try {
                        synchronized (((C0677g4) this.f12593m)) {
                            C0677g4 c0677g4 = (C0677g4) this.f12593m;
                            byte[] d6 = c1115q4.d();
                            CA ca = CA.f7448a;
                            C0772iB c0772iB = C0772iB.f12463c;
                            c0677g4.a(d6, CA.f7449b);
                        }
                    } catch (TA | NullPointerException unused) {
                    }
                }
                return null;
            case 1:
                C0922lo c0922lo = (C0922lo) this.f12593m;
                WeakHashMap weakHashMap = (WeakHashMap) c0922lo.f13024l;
                Context context = (Context) this.f12592l;
                C1086pc c1086pc = (C1086pc) weakHashMap.get(context);
                if (c1086pc != null) {
                    long longValue = c1086pc.f13548a + ((Long) L7.f9147a.t()).longValue();
                    A1.r.f67A.f75j.getClass();
                    if (longValue >= System.currentTimeMillis()) {
                        a6 = new C0998nc(context, c1086pc.f13549b).a();
                        ((WeakHashMap) c0922lo.f13024l).put(context, new C1086pc(a6));
                        return a6;
                    }
                }
                a6 = new C0998nc(context).a();
                ((WeakHashMap) c0922lo.f13024l).put(context, new C1086pc(a6));
                return a6;
            case 2:
                return (String) ((C0562dd) this.f12592l).i((Context) this.f12593m, "getAppInstanceId");
            case 3:
                El el = (El) this.f12592l;
                el.e.b(Boolean.TRUE);
                InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f12593m;
                interfaceC1320ur.g(true);
                el.f7921p.b(interfaceC1320ur.o());
                return null;
            case 4:
                return a();
            case 5:
                return ((L4) this.f12592l).f9146b.e((Context) this.f12593m);
            case 6:
                return (C1052om) ((C0264Cd) ((C0571dm) ((C0031n) this.f12592l).f432o).d((C0910lc) this.f12593m)).f7474k.get(((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.f14527U4)).intValue(), TimeUnit.SECONDS);
            case 7:
                Dm dm = (Dm) ((C0925lr) this.f12592l).f13031m.get();
                Object obj = ((Tv) this.f12593m).f10355k;
                return new C1535zm(dm, ((C1491ym) obj).f15628b, ((C1491ym) obj).f15627a);
            default:
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayList = (ArrayList) this.f12592l;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    W2.a aVar = (W2.a) obj2;
                    if (((JSONObject) aVar.get()) != null) {
                        jSONArray.put(aVar.get());
                    }
                }
                if (jSONArray.length() == 0) {
                    return null;
                }
                return new C0617ep(3, jSONArray.toString(), (Bundle) this.f12593m);
        }
    }

    public CallableC0808j5(C0922lo c0922lo, Context context) {
        this.f12591k = 1;
        this.f12592l = context;
        this.f12593m = c0922lo;
    }
}
