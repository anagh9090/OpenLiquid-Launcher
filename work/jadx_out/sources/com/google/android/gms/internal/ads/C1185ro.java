package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ro, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1185ro {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f14009a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f14010b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f14011c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f14012d = new HashMap();
    public final HashMap e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final Wv f14013f;
    public JSONObject g;

    public C1185ro(Wv wv) {
        this.f14013f = wv;
    }

    public static final Bundle k(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                bundle.putString(next, jSONObject.optString(next, ""));
            }
        }
        return bundle;
    }

    public final synchronized HashMap a(String str, String str2) {
        HashMap hashMap;
        Bundle bundle;
        try {
            Nu b2 = b(str, str2);
            Nu e = e(str2);
            hashMap = new HashMap();
            Iterator it = ((Ku) b2.entrySet()).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                if (e.containsKey(str3)) {
                    C1317uo c1317uo = (C1317uo) e.get(str3);
                    List list = (List) entry.getValue();
                    boolean z5 = c1317uo.f14887b;
                    boolean z6 = c1317uo.f14888c;
                    boolean z7 = c1317uo.f14889d;
                    if (list != null && !list.isEmpty()) {
                        bundle = (Bundle) list.get(0);
                    } else {
                        bundle = new Bundle();
                    }
                    hashMap.put(str3, new C1317uo(str3, z5, z6, z7, bundle));
                }
            }
            Wu h6 = e.entrySet().h();
            while (h6.hasNext()) {
                Map.Entry entry2 = (Map.Entry) h6.next();
                String str4 = (String) entry2.getKey();
                if (!hashMap.containsKey(str4) && ((C1317uo) entry2.getValue()).f14889d) {
                    hashMap.put(str4, (C1317uo) entry2.getValue());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return hashMap;
    }

    public final synchronized Nu b(String str, String str2) {
        Map map;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(A1.r.f67A.g.d().y().e) && (map = (Map) this.f14011c.get(str)) != null) {
                List<C1229so> list = (List) map.get(str2);
                if (list == null) {
                    String k5 = L.k(this.g, str2, str);
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.T9)).booleanValue()) {
                        k5 = k5.toLowerCase(Locale.ROOT);
                    }
                    list = (List) map.get(k5);
                }
                if (list != null) {
                    HashMap hashMap = new HashMap();
                    for (C1229so c1229so : list) {
                        String str3 = c1229so.f14156a;
                        if (!hashMap.containsKey(str3)) {
                            hashMap.put(str3, new ArrayList());
                        }
                        ((List) hashMap.get(str3)).add(c1229so.f14157b);
                    }
                    return Nu.a(hashMap);
                }
            }
            return Nu.f9516q;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized Nu c() {
        if (TextUtils.isEmpty(A1.r.f67A.g.d().y().e)) {
            return Nu.f9516q;
        }
        return Nu.a(this.f14010b);
    }

    public final synchronized void d(String str) {
        if (!TextUtils.isEmpty(str) && !this.f14009a.containsKey(str)) {
            this.f14009a.put(str, new C1229so(str, new Bundle()));
        }
    }

    public final synchronized Nu e(String str) {
        HashMap hashMap;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(A1.r.f67A.g.d().y().e)) {
                C1161r7 c1161r7 = AbstractC1293u7.f14497P2;
                B1.r rVar = B1.r.f441d;
                boolean matches = Pattern.matches((String) rVar.f444c.a(c1161r7), str);
                boolean matches2 = Pattern.matches((String) rVar.f444c.a(AbstractC1293u7.f14503Q2), str);
                if (matches) {
                    hashMap = new HashMap(this.e);
                } else if (matches2) {
                    hashMap = new HashMap(this.f14012d);
                }
                return Nu.a(hashMap);
            }
            return Nu.f9516q;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ArrayList f(JSONObject jSONObject) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            if (jSONObject != null) {
                Bundle k5 = k(jSONObject.optJSONObject("data"));
                JSONArray optJSONArray = jSONObject.optJSONArray("rtb_adapters");
                if (optJSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < optJSONArray.length(); i6++) {
                        String optString = optJSONArray.optString(i6, "");
                        if (!TextUtils.isEmpty(optString)) {
                            arrayList2.add(optString);
                        }
                    }
                    int size = arrayList2.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        String str = (String) arrayList2.get(i7);
                        d(str);
                        if (((C1229so) this.f14009a.get(str)) != null) {
                            arrayList.add(new C1229so(str, k5));
                        }
                    }
                }
            }
        } finally {
        }
        return arrayList;
    }

    public final synchronized void g() {
        JSONObject jSONObject;
        try {
            if (!((Boolean) AbstractC0463b8.f11450b.t()).booleanValue()) {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14424C1)).booleanValue() && (jSONObject = A1.r.f67A.g.d().y().g) != null) {
                    try {
                        JSONArray jSONArray = jSONObject.getJSONArray("adapter_settings");
                        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i6);
                            String optString = jSONObject2.optString("adapter_class_name");
                            JSONArray optJSONArray = jSONObject2.optJSONArray("permission_set");
                            if (!TextUtils.isEmpty(optString)) {
                                for (int i7 = 0; i7 < optJSONArray.length(); i7++) {
                                    JSONObject jSONObject3 = optJSONArray.getJSONObject(i7);
                                    boolean optBoolean = jSONObject3.optBoolean("enable_rendering", false);
                                    boolean optBoolean2 = jSONObject3.optBoolean("collect_secure_signals", false);
                                    boolean optBoolean3 = jSONObject3.optBoolean("collect_secure_signals_on_full_app", false);
                                    String optString2 = jSONObject3.optString("platform");
                                    C1317uo c1317uo = new C1317uo(optString, optBoolean2, optBoolean, optBoolean3, new Bundle());
                                    if (optString2.equals("ADMOB")) {
                                        this.f14012d.put(optString, c1317uo);
                                    } else if (optString2.equals("AD_MANAGER")) {
                                        this.e.put(optString, c1317uo);
                                    }
                                }
                            }
                        }
                    } catch (JSONException unused) {
                        com.google.android.gms.ads.internal.util.E.l();
                    }
                }
            }
        } finally {
        }
    }

    public final synchronized void h(String str, String str2, ArrayList arrayList) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                Map map = (Map) this.f14011c.get(str);
                if (map == null) {
                    map = new HashMap();
                }
                this.f14011c.put(str, map);
                List list = (List) map.get(str2);
                if (list == null) {
                    list = new ArrayList();
                }
                list.addAll(arrayList);
                map.put(str2, list);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void i() {
        String optString;
        JSONArray optJSONArray;
        try {
            JSONObject jSONObject = A1.r.f67A.g.d().y().g;
            if (jSONObject != null) {
                try {
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("ad_unit_id_settings");
                    this.g = jSONObject.optJSONObject("ad_unit_patterns");
                    if (optJSONArray2 != null) {
                        for (int i6 = 0; i6 < optJSONArray2.length(); i6++) {
                            JSONObject jSONObject2 = optJSONArray2.getJSONObject(i6);
                            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.T9)).booleanValue()) {
                                optString = jSONObject2.optString("ad_unit_id", "").toLowerCase(Locale.ROOT);
                            } else {
                                optString = jSONObject2.optString("ad_unit_id", "");
                            }
                            String optString2 = jSONObject2.optString("format", "");
                            ArrayList arrayList = new ArrayList();
                            JSONObject optJSONObject = jSONObject2.optJSONObject("mediation_config");
                            if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("ad_networks")) != null) {
                                for (int i7 = 0; i7 < optJSONArray.length(); i7++) {
                                    arrayList.addAll(f(optJSONArray.getJSONObject(i7)));
                                }
                            }
                            h(optString2, optString, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                    com.google.android.gms.ads.internal.util.E.l();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void j() {
        JSONObject jSONObject;
        if (!((Boolean) AbstractC0463b8.f11453f.t()).booleanValue()) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14418B1)).booleanValue() && (jSONObject = A1.r.f67A.g.d().y().g) != null) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray("signal_adapters");
                    for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i6);
                        Bundle k5 = k(jSONObject2.optJSONObject("data"));
                        String optString = jSONObject2.optString("adapter_class_name");
                        boolean optBoolean = jSONObject2.optBoolean("render", false);
                        boolean optBoolean2 = jSONObject2.optBoolean("collect_signals", false);
                        if (!TextUtils.isEmpty(optString)) {
                            this.f14010b.put(optString, new C1317uo(optString, optBoolean2, optBoolean, true, k5));
                        }
                    }
                } catch (JSONException unused) {
                    com.google.android.gms.ads.internal.util.E.l();
                }
            }
        }
    }
}
