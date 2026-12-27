package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Jf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0313Jf implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8907k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ BinderC0319Kf f8908l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Runnable f8909m;

    public /* synthetic */ RunnableC0313Jf(BinderC0319Kf binderC0319Kf, Runnable runnable, int i6) {
        this.f8907k = i6;
        this.f8908l = binderC0319Kf;
        this.f8909m = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Exception exc;
        switch (this.f8907k) {
            case 0:
                AbstractC0257Bd.e.execute(new RunnableC0313Jf(this.f8908l, this.f8909m, 1));
                return;
            default:
                BinderC0319Kf binderC0319Kf = this.f8908l;
                binderC0319Kf.getClass();
                W1.w.b("Adapters must be initialized on the main thread.");
                HashMap hashMap = A1.r.f67A.g.d().y().f14098c;
                if (!hashMap.isEmpty()) {
                    Runnable runnable = this.f8909m;
                    if (runnable != null) {
                        try {
                            runnable.run();
                        } catch (Throwable unused) {
                            E1.k.j(5);
                            return;
                        }
                    }
                    if (((InterfaceC0247Aa) ((AtomicReference) binderC0319Kf.f9069m.f11063a.f9902n).get()) != null) {
                        HashMap hashMap2 = new HashMap();
                        Iterator it = hashMap.values().iterator();
                        while (it.hasNext()) {
                            for (C1391wa c1391wa : ((C1435xa) it.next()).f15303a) {
                                String str = c1391wa.f15152b;
                                for (String str2 : c1391wa.f15151a) {
                                    if (!hashMap2.containsKey(str2)) {
                                        hashMap2.put(str2, new ArrayList());
                                    }
                                    if (str != null) {
                                        ((List) hashMap2.get(str2)).add(str);
                                    }
                                }
                            }
                        }
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry entry : hashMap2.entrySet()) {
                            String str3 = (String) entry.getKey();
                            try {
                                C0747hn a6 = binderC0319Kf.f9070n.a(str3, jSONObject);
                                if (a6 != null) {
                                    Rq rq = (Rq) a6.f12393b;
                                    boolean a7 = rq.a();
                                    InterfaceC0261Ca interfaceC0261Ca = rq.f10023a;
                                    if (!a7) {
                                        try {
                                            if (interfaceC0261Ca.G()) {
                                                try {
                                                    interfaceC0261Ca.C3(new d2.b(binderC0319Kf.f9067k), (Cn) a6.f12394c, (List) entry.getValue());
                                                    E1.k.d("Initialized rewarded video mediation adapter " + str3);
                                                } finally {
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                }
                            } catch (Kq unused2) {
                                E1.k.j(5);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
