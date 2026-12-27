package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.mc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0954mc {

    /* renamed from: a, reason: collision with root package name */
    public final List f13117a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13118b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13119c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13120d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13121f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final JSONObject f13122h;

    /* renamed from: i, reason: collision with root package name */
    public final String f13123i;

    /* renamed from: j, reason: collision with root package name */
    public final long f13124j;

    /* renamed from: k, reason: collision with root package name */
    public final long f13125k;

    public C0954mc(JSONObject jSONObject) {
        boolean z5;
        boolean z6;
        List asList;
        this.f13121f = jSONObject.optString("url");
        this.f13118b = jSONObject.optString("base_uri");
        this.f13119c = jSONObject.optString("post_parameters");
        String optString = jSONObject.optString("drt_include");
        if (optString == null || (!optString.equals("1") && !optString.equals("true"))) {
            z5 = false;
        } else {
            z5 = true;
        }
        this.f13120d = z5;
        String optString2 = jSONObject.optString("cookies_include", "true");
        if (optString2 == null || (!optString2.equals("1") && !optString2.equals("true"))) {
            z6 = false;
        } else {
            z6 = true;
        }
        this.e = z6;
        jSONObject.optString("request_id");
        jSONObject.optString("type");
        String optString3 = jSONObject.optString("errors");
        if (optString3 == null) {
            asList = null;
        } else {
            asList = Arrays.asList(optString3.split(","));
        }
        this.f13117a = asList;
        this.g = jSONObject.optInt("valid", 0) == 1 ? -2 : 1;
        jSONObject.optString("fetched_ad");
        jSONObject.optBoolean("render_test_ad_label");
        JSONObject optJSONObject = jSONObject.optJSONObject("preprocessor_flags");
        this.f13122h = optJSONObject == null ? new JSONObject() : optJSONObject;
        jSONObject.optString("analytics_query_ad_event_id");
        jSONObject.optBoolean("is_analytics_logging_enabled");
        this.f13123i = jSONObject.optString("pool_key");
        String optString4 = jSONObject.optString("start_time");
        Long l2 = -1L;
        if (!TextUtils.isEmpty(optString4)) {
            try {
                l2 = Long.valueOf(optString4);
            } catch (NumberFormatException unused) {
            }
        }
        this.f13124j = l2.longValue();
        String optString5 = jSONObject.optString("end_time");
        Long l5 = -1L;
        if (!TextUtils.isEmpty(optString5)) {
            try {
                l5 = Long.valueOf(optString5);
            } catch (NumberFormatException unused2) {
            }
        }
        this.f13125k = l5.longValue();
    }
}
