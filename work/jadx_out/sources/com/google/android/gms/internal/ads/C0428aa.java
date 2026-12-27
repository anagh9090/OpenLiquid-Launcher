package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.aa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0428aa implements InterfaceC0944m9 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11326k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final Object f11327l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f11328m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f11329n;

    public C0428aa(W4.h hVar, V9 v9, androidx.media.j jVar) {
        this.f11327l = v9;
        this.f11328m = jVar;
        this.f11329n = hVar;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    public final void f(Object obj, Map map) {
        switch (this.f11326k) {
            case 0:
                com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > /requestReload handler: Trying to acquire lock");
                synchronized (((W4.h) this.f11329n).f3981b) {
                    try {
                        com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > /requestReload handler: Lock acquired");
                        E1.k.g("JS Engine is requesting an update");
                        if (((W4.h) this.f11329n).f3980a == 0) {
                            E1.k.g("Starting reload.");
                            W4.h hVar = (W4.h) this.f11329n;
                            hVar.f3980a = 2;
                            hVar.c();
                        }
                        ((V9) this.f11327l).f("/requestReload", (C0428aa) ((androidx.media.j) this.f11328m).f6352l);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > /requestReload handler: Lock released");
                return;
            default:
                try {
                    ((N8) this.f11327l).z1((J8) ((InterfaceC1342vC) this.f11329n).e(), (String) map.get("asset"));
                    return;
                } catch (RemoteException unused) {
                    E1.k.j(5);
                    return;
                }
        }
    }

    public C0428aa(Kj kj, Gj gj, Dk dk, InterfaceC1342vC interfaceC1342vC) {
        this.f11327l = (N8) kj.g.get(gj.a());
        this.f11328m = dk;
        this.f11329n = interfaceC1342vC;
    }
}
