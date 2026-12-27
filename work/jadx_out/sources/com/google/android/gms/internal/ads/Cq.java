package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Cq {

    /* renamed from: a, reason: collision with root package name */
    public final String f7559a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7560b;

    /* renamed from: c, reason: collision with root package name */
    public final JSONObject f7561c;

    /* renamed from: d, reason: collision with root package name */
    public final JSONObject f7562d;

    public Cq(JsonReader jsonReader) {
        JSONObject j02 = android.support.v4.media.session.i.j0(jsonReader);
        this.f7562d = j02;
        this.f7559a = j02.optString("ad_html", null);
        this.f7560b = j02.optString("ad_base_url", null);
        this.f7561c = j02.optJSONObject("ad_json");
    }
}
