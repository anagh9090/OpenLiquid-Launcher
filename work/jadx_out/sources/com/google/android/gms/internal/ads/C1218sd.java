package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.sd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1218sd {

    /* renamed from: d, reason: collision with root package name */
    public String f14099d;
    public String e;

    /* renamed from: f, reason: collision with root package name */
    public long f14100f;
    public JSONObject g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f14101h;

    /* renamed from: j, reason: collision with root package name */
    public boolean f14103j;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f14096a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f14097b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f14098c = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f14102i = new ArrayList();

    public C1218sd(String str, long j6) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONArray optJSONArray;
        JSONObject optJSONObject3;
        this.f14099d = "";
        this.f14101h = false;
        this.f14103j = false;
        this.e = str;
        this.f14100f = j6;
        if (!TextUtils.isEmpty(str)) {
            try {
                this.g = new JSONObject(str);
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ja)).booleanValue() && a()) {
                    return;
                }
                if (this.g.optInt("status", -1) != 1) {
                    this.f14101h = false;
                    E1.k.h("App settings could not be fetched successfully.");
                    return;
                }
                this.f14101h = true;
                this.f14099d = this.g.optString("app_id");
                JSONArray optJSONArray2 = this.g.optJSONArray("ad_unit_id_settings");
                if (optJSONArray2 != null) {
                    for (int i6 = 0; i6 < optJSONArray2.length(); i6++) {
                        JSONObject jSONObject = optJSONArray2.getJSONObject(i6);
                        String optString = jSONObject.optString("format");
                        String optString2 = jSONObject.optString("ad_unit_id");
                        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                            if ("interstitial".equalsIgnoreCase(optString)) {
                                this.f14097b.add(optString2);
                            } else if (("rewarded".equalsIgnoreCase(optString) || "rewarded_interstitial".equals(optString)) && (optJSONObject3 = jSONObject.optJSONObject("mediation_config")) != null) {
                                this.f14098c.put(optString2, new C1435xa(optJSONObject3));
                            }
                        }
                    }
                }
                JSONArray optJSONArray3 = this.g.optJSONArray("persistable_banner_ad_unit_ids");
                if (optJSONArray3 != null) {
                    for (int i7 = 0; i7 < optJSONArray3.length(); i7++) {
                        this.f14096a.add(optJSONArray3.optString(i7));
                    }
                }
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.j6)).booleanValue() && (optJSONObject2 = this.g.optJSONObject("common_settings")) != null && (optJSONArray = optJSONObject2.optJSONArray("loeid")) != null) {
                    for (int i8 = 0; i8 < optJSONArray.length(); i8++) {
                        this.f14102i.add(optJSONArray.get(i8).toString());
                    }
                }
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.E5)).booleanValue() && (optJSONObject = this.g.optJSONObject("common_settings")) != null) {
                    this.f14103j = optJSONObject.optBoolean("is_prefetching_enabled", false);
                }
            } catch (JSONException e) {
                E1.k.j(5);
                A1.r.f67A.g.i("AppSettings.parseAppSettingsJson", e);
            }
        }
    }

    public final boolean a() {
        if (!TextUtils.isEmpty(this.e) && this.g != null) {
            C1161r7 c1161r7 = AbstractC1293u7.Ma;
            B1.r rVar = B1.r.f441d;
            long longValue = ((Long) rVar.f444c.a(c1161r7)).longValue();
            C1161r7 c1161r72 = AbstractC1293u7.La;
            SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
            if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue() && !TextUtils.isEmpty(this.e)) {
                longValue = this.g.optLong("cache_ttl_sec", ((Long) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r7)).longValue());
            }
            A1.r.f67A.f75j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (longValue >= 0) {
                long j6 = this.f14100f;
                if (j6 > currentTimeMillis || TimeUnit.MILLISECONDS.toSeconds(currentTimeMillis - j6) > longValue) {
                    this.f14096a.clear();
                    this.f14097b.clear();
                    this.f14098c.clear();
                    this.f14099d = "";
                    this.e = "";
                    this.g = null;
                    this.f14101h = false;
                    this.f14102i.clear();
                    this.f14103j = false;
                    return true;
                }
            }
        }
        return false;
    }
}
