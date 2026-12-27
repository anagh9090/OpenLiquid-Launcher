package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.co, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0529co implements InterfaceC0703gn {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11655a;

    /* renamed from: b, reason: collision with root package name */
    public final Yk f11656b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11657c;

    public C0529co(C1098po c1098po, Yk yk) {
        this.f11655a = 1;
        this.f11657c = c1098po;
        this.f11656b = yk;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [com.google.android.gms.internal.ads.Th, com.google.android.gms.internal.ads.Ea] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.Th, com.google.android.gms.internal.ads.wc] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0703gn
    public final C0747hn a(String str, JSONObject jSONObject) {
        C0747hn c0747hn;
        InterfaceC0691gb a6;
        switch (this.f11655a) {
            case 0:
                synchronized (this) {
                    try {
                        c0747hn = (C0747hn) ((HashMap) this.f11657c).get(str);
                        if (c0747hn == null) {
                            c0747hn = new C0747hn(this.f11656b.b(str, jSONObject), new AbstractBinderC1393wc(), str);
                            ((HashMap) this.f11657c).put(str, c0747hn);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return c0747hn;
            default:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14677u1)).booleanValue()) {
                    try {
                        a6 = this.f11656b.a(str);
                    } catch (RemoteException unused) {
                        E1.k.f();
                    }
                } else {
                    ConcurrentHashMap concurrentHashMap = ((C1098po) this.f11657c).f13701a;
                    if (concurrentHashMap.containsKey(str)) {
                        a6 = (InterfaceC0691gb) concurrentHashMap.get(str);
                    }
                    a6 = null;
                }
                if (a6 == null) {
                    return null;
                }
                return new C0747hn(a6, new AbstractBinderC0275Ea(), str);
        }
    }

    public C0529co(Yk yk) {
        this.f11655a = 0;
        this.f11657c = new HashMap();
        this.f11656b = yk;
    }
}
