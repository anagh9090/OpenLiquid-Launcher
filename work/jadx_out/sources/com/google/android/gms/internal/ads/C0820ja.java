package com.google.android.gms.internal.ads;

import B1.C0035p;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ja, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0820ja implements S9, InterfaceC0778ia {

    /* renamed from: k, reason: collision with root package name */
    public final V9 f12633k;

    /* renamed from: l, reason: collision with root package name */
    public final HashSet f12634l = new HashSet();

    public C0820ja(V9 v9) {
        this.f12633k = v9;
    }

    @Override // com.google.android.gms.internal.ads.R9
    public final void a(String str, Map map) {
        try {
            b(str, C0035p.f435f.f436a.h((HashMap) map));
        } catch (JSONException unused) {
            E1.k.h("Could not convert parameters to JSON.");
        }
    }

    @Override // com.google.android.gms.internal.ads.R9
    public final /* synthetic */ void b(String str, JSONObject jSONObject) {
        L.J(this, str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.S9
    public final void e(String str) {
        this.f12633k.e(str);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0778ia
    public final void f(String str, InterfaceC0944m9 interfaceC0944m9) {
        this.f12633k.f(str, interfaceC0944m9);
        this.f12634l.remove(new AbstractMap.SimpleEntry(str, interfaceC0944m9));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0778ia
    public final void k(String str, InterfaceC0944m9 interfaceC0944m9) {
        this.f12633k.k(str, interfaceC0944m9);
        this.f12634l.add(new AbstractMap.SimpleEntry(str, interfaceC0944m9));
    }

    @Override // com.google.android.gms.internal.ads.W9
    public final void l(String str, JSONObject jSONObject) {
        e(str + "(" + jSONObject.toString() + ");");
    }
}
