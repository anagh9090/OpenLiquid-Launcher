package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.bn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0485bn {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11504a;

    /* renamed from: b, reason: collision with root package name */
    public final E1.a f11505b;

    /* renamed from: c, reason: collision with root package name */
    public final C1539zq f11506c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0306Ie f11507d;
    public C0431ad e;

    public C0485bn(Context context, E1.a aVar, C1539zq c1539zq, InterfaceC0306Ie interfaceC0306Ie) {
        this.f11504a = context;
        this.f11505b = aVar;
        this.f11506c = c1539zq;
        this.f11507d = interfaceC0306Ie;
    }

    public final synchronized void a() {
        InterfaceC0306Ie interfaceC0306Ie;
        if (this.e != null && (interfaceC0306Ie = this.f11507d) != null) {
            interfaceC0306Ie.a("onSdkImpression", Nu.f9516q);
        }
    }

    public final synchronized void b() {
        InterfaceC0306Ie interfaceC0306Ie;
        try {
            C0431ad c0431ad = this.e;
            if (c0431ad != null && (interfaceC0306Ie = this.f11507d) != null) {
                ArrayList M02 = interfaceC0306Ie.M0();
                int size = M02.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = M02.get(i6);
                    i6++;
                    A1.r.f67A.f87v.getClass();
                    Si.o(new Ym(1, c0431ad, (View) obj));
                }
                this.f11507d.a("onSdkLoaded", Nu.f9516q);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean c() {
        if (this.f11506c.f15936T) {
            C1161r7 c1161r7 = AbstractC1293u7.f14707z4;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14426C4)).booleanValue() && this.f11507d != null) {
                    if (this.e != null) {
                        E1.k.h("Omid javascript session service already started for ad.");
                        return false;
                    }
                    Context context = this.f11504a;
                    A1.r rVar2 = A1.r.f67A;
                    rVar2.f87v.getClass();
                    if (!Si.i(context)) {
                        E1.k.h("Unable to initialize omid.");
                        return false;
                    }
                    Cl cl = this.f11506c.f15938V;
                    cl.getClass();
                    if (((JSONObject) cl.f7545l).optBoolean((String) rVar.f444c.a(AbstractC1293u7.f14432D4), true)) {
                        E1.a aVar = this.f11505b;
                        InterfaceC0306Ie interfaceC0306Ie = this.f11507d;
                        Si si = rVar2.f87v;
                        WebView m02 = interfaceC0306Ie.m0();
                        si.getClass();
                        C0431ad f6 = Si.f(aVar, m02);
                        if (f6 == null) {
                            E1.k.h("Unable to create javascript session service.");
                            return false;
                        }
                        E1.k.g("Created omid javascript session service.");
                        this.e = f6;
                        this.f11507d.M(this);
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
