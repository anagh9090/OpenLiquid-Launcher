package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.al, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0439al {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f11350a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public JSONObject f11351b;

    /* renamed from: c, reason: collision with root package name */
    public final Wv f11352c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11353d;
    public JSONObject e;

    public C0439al(Wv wv) {
        this.f11352c = wv;
    }

    public final synchronized void a() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Map map;
        try {
            this.f11353d = true;
            C1218sd y5 = A1.r.f67A.g.d().y();
            if (y5 != null && (jSONObject = y5.g) != null) {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14443F3)).booleanValue()) {
                    jSONObject2 = jSONObject.optJSONObject("common_settings");
                } else {
                    jSONObject2 = null;
                }
                this.f11351b = jSONObject2;
                this.e = jSONObject.optJSONObject("ad_unit_patterns");
                JSONArray optJSONArray = jSONObject.optJSONArray("ad_unit_id_settings");
                if (optJSONArray != null) {
                    for (int i6 = 0; i6 < optJSONArray.length(); i6++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i6);
                        if (optJSONObject != null) {
                            String optString = optJSONObject.optString("ad_unit_id");
                            String optString2 = optJSONObject.optString("format");
                            JSONObject optJSONObject2 = optJSONObject.optJSONObject("request_signals");
                            if (optString != null && optJSONObject2 != null && optString2 != null) {
                                if (this.f11350a.containsKey(optString2)) {
                                    map = (Map) this.f11350a.get(optString2);
                                } else {
                                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                    this.f11350a.put(optString2, concurrentHashMap);
                                    map = concurrentHashMap;
                                }
                                map.put(optString, optJSONObject2);
                            }
                        }
                    }
                }
            }
        } finally {
        }
    }
}
