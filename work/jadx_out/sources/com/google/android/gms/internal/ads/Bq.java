package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Bq {

    /* renamed from: a, reason: collision with root package name */
    public final List f7397a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7398b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7399c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7400d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final int f7401f;
    public final long g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f7402h;

    /* renamed from: i, reason: collision with root package name */
    public final String f7403i;

    /* renamed from: j, reason: collision with root package name */
    public final Gw f7404j;

    /* renamed from: k, reason: collision with root package name */
    public final Bundle f7405k;

    /* renamed from: l, reason: collision with root package name */
    public final String f7406l;

    /* renamed from: m, reason: collision with root package name */
    public final String f7407m;

    /* renamed from: n, reason: collision with root package name */
    public final String f7408n;

    /* renamed from: o, reason: collision with root package name */
    public final JSONObject f7409o;

    /* renamed from: p, reason: collision with root package name */
    public final JSONObject f7410p;

    /* renamed from: q, reason: collision with root package name */
    public final String f7411q;

    /* renamed from: r, reason: collision with root package name */
    public final int f7412r;

    public Bq(JsonReader jsonReader) {
        String str;
        char c6;
        List list = Collections.EMPTY_LIST;
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jsonReader.beginObject();
        String str2 = "";
        Gw gw = null;
        String str3 = "";
        String str4 = str3;
        String str5 = str4;
        String str6 = str5;
        String str7 = str6;
        String str8 = str7;
        String str9 = str8;
        int i6 = 0;
        int i7 = 0;
        long j6 = 0;
        int i8 = -1;
        boolean z5 = false;
        int i9 = 1;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if (Objects.equals(nextName, "nofill_urls")) {
                list = android.support.v4.media.session.i.g0(jsonReader);
            } else if ("refresh_interval".equals(nextName)) {
                i7 = jsonReader.nextInt();
            } else if (Objects.equals(nextName, "refresh_load_delay_time_interval")) {
                i8 = jsonReader.nextInt();
            } else if ("gws_query_id".equals(nextName)) {
                str3 = jsonReader.nextString();
            } else if ("analytics_query_ad_event_id".equals(nextName)) {
                str4 = jsonReader.nextString();
            } else if ("is_idless".equals(nextName)) {
                z5 = jsonReader.nextBoolean();
            } else if ("response_code".equals(nextName)) {
                i6 = jsonReader.nextInt();
            } else if ("latency".equals(nextName)) {
                j6 = jsonReader.nextLong();
            } else {
                C1161r7 c1161r7 = AbstractC1293u7.u7;
                str = str2;
                B1.r rVar = B1.r.f441d;
                JSONObject jSONObject3 = jSONObject2;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && "public_error".equals(nextName) && jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                    Gw gw2 = new Gw();
                    jsonReader.beginObject();
                    String str10 = str;
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        int hashCode = nextName2.hashCode();
                        if (hashCode != -1724546052) {
                            if (hashCode == 3059181 && nextName2.equals("code")) {
                                c6 = 0;
                            }
                            c6 = 65535;
                        } else {
                            if (nextName2.equals("description")) {
                                c6 = 1;
                            }
                            c6 = 65535;
                        }
                        if (c6 != 0) {
                            if (c6 != 1) {
                                jsonReader.skipValue();
                            } else {
                                str10 = jsonReader.nextString();
                            }
                        } else {
                            jsonReader.nextInt();
                        }
                    }
                    jsonReader.endObject();
                    gw2.f8498l = str10;
                    gw = gw2;
                } else if ("bidding_data".equals(nextName)) {
                    str5 = jsonReader.nextString();
                } else {
                    C1161r7 c1161r72 = AbstractC1293u7.w9;
                    SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                    if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue() && Objects.equals(nextName, "topics_should_record_observation")) {
                        jsonReader.nextBoolean();
                    } else if ("adapter_response_replacement_key".equals(nextName)) {
                        str9 = jsonReader.nextString();
                    } else if ("response_info_extras".equals(nextName)) {
                        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f6)).booleanValue()) {
                            try {
                                Bundle c02 = android.support.v4.media.session.i.c0(android.support.v4.media.session.i.j0(jsonReader));
                                if (c02 != null) {
                                    bundle = c02;
                                }
                            } catch (IOException | JSONException unused) {
                            } catch (IllegalStateException unused2) {
                                jsonReader.skipValue();
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    } else if ("adRequestPostBody".equals(nextName)) {
                        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.r8)).booleanValue()) {
                            str7 = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    } else if ("adRequestUrl".equals(nextName)) {
                        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.r8)).booleanValue()) {
                            str6 = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    } else {
                        C1161r7 c1161r73 = AbstractC1293u7.s8;
                        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r73)).booleanValue() && Objects.equals(nextName, "adResponseBody")) {
                            str8 = jsonReader.nextString();
                        } else if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r73)).booleanValue() && Objects.equals(nextName, "adResponseHeaders")) {
                            jSONObject = android.support.v4.media.session.i.j0(jsonReader);
                        } else {
                            if (Objects.equals(nextName, "max_parallel_renderers")) {
                                i9 = Math.max(1, jsonReader.nextInt());
                            } else if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.z8)).booleanValue() && Objects.equals(nextName, "inspector_ad_transaction_extras")) {
                                jSONObject2 = android.support.v4.media.session.i.j0(jsonReader);
                                str2 = str;
                            } else {
                                jsonReader.skipValue();
                            }
                            jSONObject2 = jSONObject3;
                            str2 = str;
                        }
                    }
                    jSONObject2 = jSONObject3;
                    str2 = str;
                }
                jSONObject2 = jSONObject3;
                str2 = str;
            }
            str = str2;
            str2 = str;
        }
        JSONObject jSONObject4 = jSONObject2;
        jsonReader.endObject();
        this.f7397a = list;
        this.f7399c = i7;
        if (((Boolean) AbstractC0463b8.f11452d.t()).booleanValue()) {
            this.f7400d = -1;
        } else {
            O3 o32 = K7.f9041a;
            if (((Long) o32.t()).longValue() > -1) {
                this.f7400d = ((Long) o32.t()).intValue();
            } else {
                this.f7400d = i8;
            }
        }
        this.f7398b = str3;
        this.e = str4;
        this.f7401f = i6;
        this.g = j6;
        this.f7404j = gw;
        this.f7402h = z5;
        this.f7403i = str5;
        this.f7405k = bundle;
        this.f7406l = str6;
        this.f7407m = str7;
        this.f7408n = str8;
        this.f7409o = jSONObject;
        this.f7410p = jSONObject4;
        this.f7411q = str9;
        O3 o33 = Z7.f11110a;
        this.f7412r = ((Long) o33.t()).longValue() > 0 ? ((Long) o33.t()).intValue() : i9;
    }
}
