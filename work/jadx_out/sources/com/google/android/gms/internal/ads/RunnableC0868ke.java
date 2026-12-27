package com.google.android.gms.internal.ads;

import com.luutinhit.launcher6.InterfaceC1597l2;
import com.luutinhit.launcher6.RunnableC1645r2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.ke, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0868ke implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12799k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f12800l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f12801m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f12802n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Serializable f12803o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f12804p;

    public /* synthetic */ RunnableC0868ke(Object obj, Object obj2, Serializable serializable, int i6, int i7, int i8) {
        this.f12799k = i8;
        this.f12802n = obj2;
        this.f12803o = serializable;
        this.f12800l = i6;
        this.f12801m = i7;
        this.f12804p = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12799k) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put("event", "precacheProgress");
                hashMap.put("src", (String) this.f12802n);
                hashMap.put("cachedSrc", (String) this.f12803o);
                hashMap.put("bytesLoaded", Integer.toString(this.f12800l));
                hashMap.put("totalBytes", Integer.toString(this.f12801m));
                hashMap.put("cacheReady", "0");
                AbstractC1088pe.h((C1132qe) this.f12804p, hashMap);
                return;
            default:
                InterfaceC1597l2 n2 = ((RunnableC1645r2) this.f12804p).n((InterfaceC1597l2) this.f12802n);
                if (n2 != null) {
                    int i6 = this.f12801m;
                    int i7 = this.f12800l;
                    n2.bindItems((ArrayList) this.f12803o, i7, i6 + i7, false);
                    return;
                }
                return;
        }
    }
}
