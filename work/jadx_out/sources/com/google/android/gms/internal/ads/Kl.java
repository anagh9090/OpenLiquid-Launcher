package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Kl {

    /* renamed from: a, reason: collision with root package name */
    public final String f9092a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9093b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9094c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9095d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9096f;
    public final boolean g;

    public Kl(String str, String str2, String str3, int i6, String str4, int i7, boolean z5) {
        this.f9092a = str;
        this.f9093b = str2;
        this.f9094c = str3;
        this.f9095d = i6;
        this.e = str4;
        this.f9096f = i7;
        this.g = z5;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adapterClassName", this.f9092a);
        jSONObject.put("version", this.f9094c);
        C1161r7 c1161r7 = AbstractC1293u7.u8;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            jSONObject.put("sdkVersion", this.f9093b);
        }
        jSONObject.put("status", this.f9095d);
        jSONObject.put("description", this.e);
        jSONObject.put("initializationLatencyMillis", this.f9096f);
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.v8)).booleanValue()) {
            jSONObject.put("supportsInitialization", this.g);
        }
        return jSONObject;
    }
}
