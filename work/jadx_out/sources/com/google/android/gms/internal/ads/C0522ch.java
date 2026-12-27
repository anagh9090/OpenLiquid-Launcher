package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ch, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0522ch implements InterfaceC0837jr, Qv {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0653fh f11630k;

    public /* synthetic */ C0522ch(C0653fh c0653fh) {
        this.f11630k = c0653fh;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.google.android.gms.internal.ads.Xc] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0837jr
    public Object k(Object obj) {
        ?? r42;
        Eq eq = (Eq) obj;
        C0337Nf c0337Nf = this.f11630k.f12136d;
        ArrayList arrayList = (ArrayList) eq.f7933b.f23489m;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj2 = arrayList.get(i6);
            i6++;
            Dq dq = (Dq) obj2;
            String str = dq.f7844a;
            Map map = c0337Nf.f9461a;
            boolean containsKey = map.containsKey(str);
            String str2 = dq.f7844a;
            JSONObject jSONObject = dq.f7845b;
            if (containsKey) {
                C0391Wf c0391Wf = (C0391Wf) map.get(str2);
                switch (c0391Wf.f10836a) {
                    case 0:
                        if (jSONObject != null) {
                            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.o8)).booleanValue()) {
                                Pl pl = (Pl) c0391Wf.f10837b;
                                synchronized (pl) {
                                    pl.f9761p = jSONObject;
                                }
                                break;
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    default:
                        long optLong = jSONObject.optLong("timestamp");
                        if (jSONObject.optBoolean("npa_reset")) {
                            r42 = -1;
                        } else {
                            r42 = jSONObject.optBoolean("npa");
                        }
                        ((C0394Xc) ((C1049oj) c0391Wf.f10837b).f13420m).a(r42, optLong);
                        break;
                }
            } else {
                Map map2 = c0337Nf.f9462b;
                if (map2.containsKey(str2)) {
                    InterfaceC0343Of interfaceC0343Of = (InterfaceC0343Of) map2.get(str2);
                    HashMap hashMap = new HashMap();
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String optString = jSONObject.optString(next);
                        if (optString != null) {
                            hashMap.put(next, optString);
                        }
                    }
                    interfaceC0343Of.a(hashMap);
                }
            }
        }
        return eq;
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo6l(Object obj) {
        this.f11630k.f12137f.l(true);
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        this.f11630k.f12137f.l(false);
    }
}
