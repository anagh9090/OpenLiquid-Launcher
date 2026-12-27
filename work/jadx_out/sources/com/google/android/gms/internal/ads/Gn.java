package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Gn implements InterfaceC0703gn {

    /* renamed from: a, reason: collision with root package name */
    public final Yk f8470a;

    public Gn(Yk yk) {
        this.f8470a = yk;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Th, com.google.android.gms.internal.ads.Ea] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0703gn
    public final C0747hn a(String str, JSONObject jSONObject) {
        return new C0747hn(this.f8470a.b(str, jSONObject), new AbstractBinderC0275Ea(), str);
    }
}
