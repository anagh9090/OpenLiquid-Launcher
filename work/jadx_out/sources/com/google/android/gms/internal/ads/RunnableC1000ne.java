package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.ne, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1000ne implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13265k = 1;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f13266l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f13267m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f13268n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f13269o;

    public RunnableC1000ne(AbstractC1088pe abstractC1088pe, String str, String str2, int i6) {
        this.f13267m = str;
        this.f13268n = str2;
        this.f13266l = i6;
        this.f13269o = abstractC1088pe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f13267m;
        Object obj2 = this.f13269o;
        int i6 = this.f13266l;
        Object obj3 = this.f13268n;
        switch (this.f13265k) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put("event", "precacheComplete");
                hashMap.put("src", (String) obj);
                hashMap.put("cachedSrc", (String) obj3);
                hashMap.put("totalBytes", Integer.toString(i6));
                AbstractC1088pe.h((AbstractC1088pe) obj2, hashMap);
                return;
            case 1:
                ((C0390We) obj).K((View) obj3, (InterfaceC0376Uc) obj2, i6 - 1);
                return;
            default:
                C1015nt c1015nt = (C1015nt) obj3;
                I0.j jVar = (I0.j) obj2;
                C1190rt c1190rt = (C1190rt) obj;
                String str = c1190rt.f14030b;
                try {
                    C0363Sb c0363Sb = c1190rt.f14029a;
                    if (c0363Sb != null) {
                        InterfaceC0753ht interfaceC0753ht = (InterfaceC0753ht) c0363Sb.f10137t;
                        if (interfaceC0753ht != null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("sessionToken", c1015nt.f13304a);
                            bundle.putInt("displayMode", i6);
                            bundle.putString("callerPackage", str);
                            bundle.putString("appId", c1015nt.f13305b);
                            interfaceC0753ht.a1(bundle, new BinderC1147qt(c1190rt, jVar));
                            return;
                        }
                        return;
                    }
                    throw null;
                } catch (RemoteException e) {
                    C1190rt.f14027c.c(e, "switchDisplayMode overlay display to %d from: %s", Integer.valueOf(i6), str);
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC1000ne(C0390We c0390We, View view, InterfaceC0376Uc interfaceC0376Uc, int i6) {
        this.f13267m = c0390We;
        this.f13268n = view;
        this.f13269o = interfaceC0376Uc;
        this.f13266l = i6;
    }

    public /* synthetic */ RunnableC1000ne(C1190rt c1190rt, C1015nt c1015nt, int i6, I0.j jVar) {
        this.f13267m = c1190rt;
        this.f13268n = c1015nt;
        this.f13266l = i6;
        this.f13269o = jVar;
    }
}
