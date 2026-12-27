package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1218sd;
import com.google.android.gms.internal.ads.M7;
import com.google.android.gms.internal.ads.N5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: b, reason: collision with root package name */
    public boolean f6971b;

    /* renamed from: d, reason: collision with root package name */
    public W2.a f6973d;

    /* renamed from: f, reason: collision with root package name */
    public SharedPreferences f6974f;
    public SharedPreferences.Editor g;

    /* renamed from: i, reason: collision with root package name */
    public String f6976i;

    /* renamed from: j, reason: collision with root package name */
    public String f6977j;

    /* renamed from: a, reason: collision with root package name */
    public final Object f6970a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f6972c = new ArrayList();
    public N5 e = null;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6975h = true;

    /* renamed from: k, reason: collision with root package name */
    public boolean f6978k = true;

    /* renamed from: l, reason: collision with root package name */
    public String f6979l = "-1";

    /* renamed from: m, reason: collision with root package name */
    public int f6980m = -1;

    /* renamed from: n, reason: collision with root package name */
    public C1218sd f6981n = new C1218sd("", 0);

    /* renamed from: o, reason: collision with root package name */
    public long f6982o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f6983p = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f6984q = -1;

    /* renamed from: r, reason: collision with root package name */
    public int f6985r = 0;

    /* renamed from: s, reason: collision with root package name */
    public Set f6986s = Collections.EMPTY_SET;

    /* renamed from: t, reason: collision with root package name */
    public JSONObject f6987t = new JSONObject();

    /* renamed from: u, reason: collision with root package name */
    public boolean f6988u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f6989v = true;

    /* renamed from: w, reason: collision with root package name */
    public String f6990w = null;

    /* renamed from: x, reason: collision with root package name */
    public String f6991x = "";

    /* renamed from: y, reason: collision with root package name */
    public boolean f6992y = false;

    /* renamed from: z, reason: collision with root package name */
    public String f6993z = "";

    /* renamed from: A, reason: collision with root package name */
    public String f6966A = "{}";

    /* renamed from: B, reason: collision with root package name */
    public int f6967B = -1;

    /* renamed from: C, reason: collision with root package name */
    public int f6968C = -1;

    /* renamed from: D, reason: collision with root package name */
    public long f6969D = 0;

    public final String A() {
        String str;
        s();
        synchronized (this.f6970a) {
            str = this.f6977j;
        }
        return str;
    }

    public final String B() {
        String str;
        s();
        synchronized (this.f6970a) {
            str = this.f6990w;
        }
        return str;
    }

    public final String C() {
        String str;
        s();
        synchronized (this.f6970a) {
            str = this.f6991x;
        }
        return str;
    }

    public final String D() {
        String str;
        s();
        synchronized (this.f6970a) {
            str = this.f6966A;
        }
        return str;
    }

    public final JSONObject E() {
        JSONObject jSONObject;
        s();
        synchronized (this.f6970a) {
            jSONObject = this.f6987t;
        }
        return jSONObject;
    }

    public final void F(Context context) {
        synchronized (this.f6970a) {
            try {
                if (this.f6974f != null) {
                    return;
                }
                this.f6973d = AbstractC0257Bd.f7309a.a(new A1.d(26, this, context));
                this.f6971b = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void G() {
        s();
        synchronized (this.f6970a) {
            try {
                this.f6987t = new JSONObject();
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.remove("native_advanced_settings");
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void H(int i6) {
        s();
        synchronized (this.f6970a) {
            try {
                if (this.f6985r == i6) {
                    return;
                }
                this.f6985r = i6;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putInt("version_code", i6);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void I(String str) {
        s();
        synchronized (this.f6970a) {
            try {
                if (str.equals(this.f6976i)) {
                    return;
                }
                this.f6976i = str;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putString("content_url_hashes", str);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void J(String str) {
        s();
        synchronized (this.f6970a) {
            try {
                if (str.equals(this.f6977j)) {
                    return;
                }
                this.f6977j = str;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putString("content_vertical_hashes", str);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(String str) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.n8)).booleanValue()) {
            return;
        }
        s();
        synchronized (this.f6970a) {
            try {
                if (this.f6993z.equals(str)) {
                    return;
                }
                this.f6993z = str;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putString("linked_ad_unit", str);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(boolean z5) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.n8)).booleanValue()) {
            return;
        }
        s();
        synchronized (this.f6970a) {
            try {
                if (this.f6992y == z5) {
                    return;
                }
                this.f6992y = z5;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putBoolean("linked_device", z5);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(String str) {
        s();
        synchronized (this.f6970a) {
            try {
                if (TextUtils.equals(this.f6990w, str)) {
                    return;
                }
                this.f6990w = str;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putString("display_cutout", str);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(long j6) {
        s();
        synchronized (this.f6970a) {
            try {
                if (this.f6983p == j6) {
                    return;
                }
                this.f6983p = j6;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putLong("first_ad_req_time_ms", j6);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i6) {
        s();
        synchronized (this.f6970a) {
            try {
                this.f6980m = i6;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    if (i6 == -1) {
                        editor.remove("gad_has_consent_for_cookies");
                    } else {
                        editor.putInt("gad_has_consent_for_cookies", i6);
                    }
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(String str) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Y7)).booleanValue()) {
            return;
        }
        s();
        synchronized (this.f6970a) {
            try {
                if (this.f6991x.equals(str)) {
                    return;
                }
                this.f6991x = str;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putString("inspector_info", str);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(String str) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.A8)).booleanValue()) {
            return;
        }
        s();
        synchronized (this.f6970a) {
            try {
                if (this.f6966A.equals(str)) {
                    return;
                }
                this.f6966A = str;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putString("inspector_ui_storage", str);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(boolean z5) {
        s();
        synchronized (this.f6970a) {
            try {
                if (z5 == this.f6978k) {
                    return;
                }
                this.f6978k = z5;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putBoolean("gad_idless", z5);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(boolean z5) {
        s();
        synchronized (this.f6970a) {
            try {
                long currentTimeMillis = System.currentTimeMillis() + ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.z9)).longValue();
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putBoolean("is_topics_ad_personalization_allowed", z5);
                    this.g.putLong("topics_consent_expiry_time_ms", currentTimeMillis);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(String str, String str2, boolean z5) {
        s();
        synchronized (this.f6970a) {
            try {
                JSONArray optJSONArray = this.f6987t.optJSONArray(str);
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                int length = optJSONArray.length();
                for (int i6 = 0; i6 < optJSONArray.length(); i6++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i6);
                    if (optJSONObject == null) {
                        return;
                    }
                    if (str2.equals(optJSONObject.optString("template_id"))) {
                        if (z5 && optJSONObject.optBoolean("uses_media_view", false)) {
                            return;
                        } else {
                            length = i6;
                        }
                    }
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("template_id", str2);
                    jSONObject.put("uses_media_view", z5);
                    A1.r.f67A.f75j.getClass();
                    jSONObject.put("timestamp_ms", System.currentTimeMillis());
                    optJSONArray.put(length, jSONObject);
                    this.f6987t.put(str, optJSONArray);
                } catch (JSONException unused) {
                    E1.k.j(5);
                }
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putString("native_advanced_settings", this.f6987t.toString());
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(int i6) {
        s();
        synchronized (this.f6970a) {
            try {
                if (this.f6984q == i6) {
                    return;
                }
                this.f6984q = i6;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putInt("request_in_session_count", i6);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(int i6) {
        s();
        synchronized (this.f6970a) {
            try {
                if (this.f6968C == i6) {
                    return;
                }
                this.f6968C = i6;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putInt("sd_app_measure_npa", i6);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(long j6) {
        s();
        synchronized (this.f6970a) {
            try {
                if (this.f6969D == j6) {
                    return;
                }
                this.f6969D = j6;
                SharedPreferences.Editor editor = this.g;
                if (editor != null) {
                    editor.putLong("sd_app_measure_npa_ts", j6);
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(String str) {
        s();
        synchronized (this.f6970a) {
            try {
                this.f6979l = str;
                if (this.g != null) {
                    if (str.equals("-1")) {
                        this.g.remove("IABTCF_TCString");
                    } else {
                        this.g.putString("IABTCF_TCString", str);
                    }
                    this.g.apply();
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean o() {
        boolean z5;
        s();
        synchronized (this.f6970a) {
            z5 = this.f6988u;
        }
        return z5;
    }

    public final boolean p() {
        boolean z5;
        s();
        synchronized (this.f6970a) {
            z5 = this.f6989v;
        }
        return z5;
    }

    public final boolean q() {
        boolean z5;
        s();
        synchronized (this.f6970a) {
            z5 = this.f6992y;
        }
        return z5;
    }

    public final boolean r() {
        boolean z5;
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14641o0)).booleanValue()) {
            return false;
        }
        s();
        synchronized (this.f6970a) {
            z5 = this.f6978k;
        }
        return z5;
    }

    public final void s() {
        W2.a aVar = this.f6973d;
        if (aVar != null && !aVar.isDone()) {
            try {
                this.f6973d.get(1L, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                E1.k.j(5);
            } catch (CancellationException | ExecutionException | TimeoutException unused2) {
                E1.k.f();
            }
        }
    }

    public final void t() {
        AbstractC0257Bd.f7309a.execute(new G(0, this));
    }

    public final int u() {
        int i6;
        s();
        synchronized (this.f6970a) {
            i6 = this.f6984q;
        }
        return i6;
    }

    public final long v() {
        long j6;
        s();
        synchronized (this.f6970a) {
            j6 = this.f6982o;
        }
        return j6;
    }

    public final long w() {
        long j6;
        s();
        synchronized (this.f6970a) {
            j6 = this.f6983p;
        }
        return j6;
    }

    public final N5 x() {
        if (!this.f6971b || ((o() && p()) || !((Boolean) M7.f9286b.t()).booleanValue())) {
            return null;
        }
        synchronized (this.f6970a) {
            try {
                if (Looper.getMainLooper() == null) {
                    return null;
                }
                if (this.e == null) {
                    this.e = new N5();
                }
                this.e.c();
                E1.k.g("start fetching content...");
                return this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C1218sd y() {
        C1218sd c1218sd;
        s();
        synchronized (this.f6970a) {
            try {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ka)).booleanValue() && this.f6981n.a()) {
                    ArrayList arrayList = this.f6972c;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        ((Runnable) obj).run();
                    }
                }
                c1218sd = this.f6981n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1218sd;
    }

    public final String z() {
        String str;
        s();
        synchronized (this.f6970a) {
            str = this.f6976i;
        }
        return str;
    }
}
