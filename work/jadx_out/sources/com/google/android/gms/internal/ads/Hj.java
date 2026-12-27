package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Hj extends Ij {

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f8620b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8621c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8622d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8623f;
    public final String g;

    /* renamed from: h, reason: collision with root package name */
    public final JSONObject f8624h;

    public Hj(C1539zq c1539zq, JSONObject jSONObject) {
        super(c1539zq);
        JSONObject optJSONObject;
        boolean optBoolean;
        boolean optBoolean2;
        boolean optBoolean3;
        String[] strArr = {"tracking_urls_and_actions", "active_view"};
        JSONObject n02 = android.support.v4.media.session.i.n0(jSONObject, strArr);
        if (n02 == null) {
            optJSONObject = null;
        } else {
            optJSONObject = n02.optJSONObject(strArr[1]);
        }
        this.f8620b = optJSONObject;
        String[] strArr2 = {"allow_pub_owned_ad_view"};
        JSONObject n03 = android.support.v4.media.session.i.n0(jSONObject, strArr2);
        if (n03 == null) {
            optBoolean = false;
        } else {
            optBoolean = n03.optBoolean(strArr2[0], false);
        }
        this.f8621c = optBoolean;
        String[] strArr3 = {"attribution", "allow_pub_rendering"};
        JSONObject n04 = android.support.v4.media.session.i.n0(jSONObject, strArr3);
        if (n04 == null) {
            optBoolean2 = false;
        } else {
            optBoolean2 = n04.optBoolean(strArr3[1], false);
        }
        this.f8622d = optBoolean2;
        String[] strArr4 = {"enable_omid"};
        JSONObject n05 = android.support.v4.media.session.i.n0(jSONObject, strArr4);
        if (n05 == null) {
            optBoolean3 = false;
        } else {
            optBoolean3 = n05.optBoolean(strArr4[0], false);
        }
        this.e = optBoolean3;
        String[] strArr5 = {"watermark_overlay_png_base64"};
        JSONObject n06 = android.support.v4.media.session.i.n0(jSONObject, strArr5);
        this.g = n06 != null ? n06.optString(strArr5[0], "") : "";
        this.f8623f = jSONObject.optJSONObject("overlay") != null;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.F4)).booleanValue()) {
            this.f8624h = jSONObject.optJSONObject("omid_settings");
        } else {
            this.f8624h = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.Ij
    public final Cl a() {
        JSONObject jSONObject = this.f8624h;
        if (jSONObject != null) {
            return new Cl(14, jSONObject);
        }
        return this.f8742a.f15938V;
    }

    @Override // com.google.android.gms.internal.ads.Ij
    public final String b() {
        return this.g;
    }

    @Override // com.google.android.gms.internal.ads.Ij
    public final boolean c() {
        return this.e;
    }

    @Override // com.google.android.gms.internal.ads.Ij
    public final boolean d() {
        return this.f8621c;
    }

    @Override // com.google.android.gms.internal.ads.Ij
    public final boolean e() {
        return this.f8622d;
    }

    @Override // com.google.android.gms.internal.ads.Ij
    public final boolean f() {
        return this.f8623f;
    }
}
