package com.google.android.gms.internal.ads;

import B1.InterfaceC0024j0;
import O.C0072e;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Pl {

    /* renamed from: a, reason: collision with root package name */
    public final Ql f9748a;

    /* renamed from: b, reason: collision with root package name */
    public final Wl f9749b;

    /* renamed from: c, reason: collision with root package name */
    public final Gl f9750c;

    /* renamed from: d, reason: collision with root package name */
    public final Ll f9751d;
    public final C0072e e;

    /* renamed from: f, reason: collision with root package name */
    public final Vl f9752f;
    public final SharedPreferencesOnSharedPreferenceChangeListenerC0649fd g;

    /* renamed from: h, reason: collision with root package name */
    public final SharedPreferencesOnSharedPreferenceChangeListenerC0649fd f9753h;

    /* renamed from: i, reason: collision with root package name */
    public final String f9754i;

    /* renamed from: j, reason: collision with root package name */
    public final Context f9755j;

    /* renamed from: k, reason: collision with root package name */
    public final String f9756k;

    /* renamed from: p, reason: collision with root package name */
    public JSONObject f9761p;

    /* renamed from: s, reason: collision with root package name */
    public boolean f9764s;

    /* renamed from: t, reason: collision with root package name */
    public int f9765t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f9766u;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f9757l = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f9758m = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f9759n = new HashMap();

    /* renamed from: o, reason: collision with root package name */
    public String f9760o = "{}";

    /* renamed from: q, reason: collision with root package name */
    public long f9762q = Long.MAX_VALUE;

    /* renamed from: r, reason: collision with root package name */
    public Ml f9763r = Ml.f9353k;

    /* renamed from: v, reason: collision with root package name */
    public Ol f9767v = Ol.f9634k;

    /* renamed from: w, reason: collision with root package name */
    public long f9768w = 0;

    /* renamed from: x, reason: collision with root package name */
    public String f9769x = "";

    public Pl(Ql ql, Wl wl, Gl gl, Context context, E1.a aVar, Ll ll, Vl vl, SharedPreferencesOnSharedPreferenceChangeListenerC0649fd sharedPreferencesOnSharedPreferenceChangeListenerC0649fd, SharedPreferencesOnSharedPreferenceChangeListenerC0649fd sharedPreferencesOnSharedPreferenceChangeListenerC0649fd2, String str) {
        this.f9748a = ql;
        this.f9749b = wl;
        this.f9750c = gl;
        this.e = new C0072e(context);
        this.f9754i = aVar.f1050k;
        this.f9756k = str;
        this.f9751d = ll;
        this.f9752f = vl;
        this.g = sharedPreferencesOnSharedPreferenceChangeListenerC0649fd;
        this.f9753h = sharedPreferencesOnSharedPreferenceChangeListenerC0649fd2;
        this.f9755j = context;
        A1.r.f67A.f78m.g = this;
    }

    public final synchronized C0264Cd a(String str) {
        C0264Cd c0264Cd;
        try {
            c0264Cd = new C0264Cd();
            if (this.f9758m.containsKey(str)) {
                c0264Cd.b((Il) this.f9758m.get(str));
            } else {
                if (!this.f9759n.containsKey(str)) {
                    this.f9759n.put(str, new ArrayList());
                }
                ((List) this.f9759n.get(str)).add(c0264Cd);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0264Cd;
    }

    public final synchronized void b(String str, Il il) {
        C1161r7 c1161r7 = AbstractC1293u7.Y7;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && f()) {
            if (this.f9765t >= ((Integer) rVar.f444c.a(AbstractC1293u7.a8)).intValue()) {
                E1.k.h("Maximum number of ad requests stored reached. Dropping the current request.");
                return;
            }
            if (!this.f9757l.containsKey(str)) {
                this.f9757l.put(str, new ArrayList());
            }
            this.f9765t++;
            ((List) this.f9757l.get(str)).add(il);
            if (((Boolean) rVar.f444c.a(AbstractC1293u7.w8)).booleanValue()) {
                String str2 = il.f8749m;
                this.f9758m.put(str2, il);
                if (this.f9759n.containsKey(str2)) {
                    List list = (List) this.f9759n.get(str2);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((C0264Cd) it.next()).b(il);
                    }
                    list.clear();
                }
            }
        }
    }

    public final void c() {
        C1161r7 c1161r7 = AbstractC1293u7.Y7;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            if (((Boolean) rVar.f444c.a(AbstractC1293u7.n8)).booleanValue() && A1.r.f67A.g.d().q()) {
                i();
                return;
            }
            String C2 = A1.r.f67A.g.d().C();
            if (!TextUtils.isEmpty(C2)) {
                try {
                    if (new JSONObject(C2).optBoolean("isTestMode", false)) {
                        i();
                    }
                } catch (JSONException unused) {
                }
            }
        }
    }

    public final synchronized void d(InterfaceC0024j0 interfaceC0024j0, Ol ol) {
        if (!f()) {
            try {
                interfaceC0024j0.c3(K.G(18, null, null));
                return;
            } catch (RemoteException unused) {
                E1.k.h("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
                return;
            }
        }
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Y7)).booleanValue()) {
            try {
                interfaceC0024j0.c3(K.G(1, null, null));
                return;
            } catch (RemoteException unused2) {
                E1.k.h("Ad inspector had an internal error.");
                return;
            }
        } else {
            this.f9767v = ol;
            this.f9748a.a(interfaceC0024j0, new C0988n9(this, 1), new C0594e9(3, this.f9752f), new C0988n9(this, 0));
            return;
        }
    }

    public final void e(boolean z5) {
        if (!this.f9766u && z5) {
            i();
        }
        l(z5, true);
    }

    public final synchronized boolean f() {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.n8)).booleanValue()) {
            if (!this.f9764s && !A1.r.f67A.f78m.j()) {
                return false;
            }
            return true;
        }
        return this.f9764s;
    }

    public final synchronized boolean g() {
        return this.f9764s;
    }

    public final synchronized JSONObject h() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            for (Map.Entry entry : this.f9757l.entrySet()) {
                JSONArray jSONArray = new JSONArray();
                for (Il il : (List) entry.getValue()) {
                    if (il.f8751o != Hl.f8626k) {
                        jSONArray.put(il.a());
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put((String) entry.getKey(), jSONArray);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    public final void i() {
        this.f9766u = true;
        Ll ll = this.f9751d;
        ll.getClass();
        B1.D0 d02 = new B1.D0(1, ll);
        El el = ll.f9225a;
        el.getClass();
        el.e.f7474k.a(new Rv(27, el, d02), el.f7915j);
        this.f9748a.f9876m = this;
        this.f9749b.f10854f = this;
        this.f9750c.f8468i = this;
        this.f9752f.f10706p = this;
        C1161r7 c1161r7 = AbstractC1293u7.B8;
        B1.r rVar = B1.r.f441d;
        if (!TextUtils.isEmpty((CharSequence) rVar.f444c.a(c1161r7))) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f9755j);
            List asList = Arrays.asList(((String) rVar.f444c.a(c1161r7)).split(","));
            SharedPreferencesOnSharedPreferenceChangeListenerC0649fd sharedPreferencesOnSharedPreferenceChangeListenerC0649fd = this.g;
            sharedPreferencesOnSharedPreferenceChangeListenerC0649fd.f12123m = asList;
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(sharedPreferencesOnSharedPreferenceChangeListenerC0649fd);
            Iterator it = asList.iterator();
            while (it.hasNext()) {
                sharedPreferencesOnSharedPreferenceChangeListenerC0649fd.onSharedPreferenceChanged(defaultSharedPreferences, (String) it.next());
            }
        }
        C1161r7 c1161r72 = AbstractC1293u7.C8;
        if (!TextUtils.isEmpty((CharSequence) rVar.f444c.a(c1161r72))) {
            SharedPreferences sharedPreferences = this.f9755j.getSharedPreferences("admob", 0);
            List asList2 = Arrays.asList(((String) rVar.f444c.a(c1161r72)).split(","));
            SharedPreferencesOnSharedPreferenceChangeListenerC0649fd sharedPreferencesOnSharedPreferenceChangeListenerC0649fd2 = this.f9753h;
            sharedPreferencesOnSharedPreferenceChangeListenerC0649fd2.f12123m = asList2;
            sharedPreferences.registerOnSharedPreferenceChangeListener(sharedPreferencesOnSharedPreferenceChangeListenerC0649fd2);
            Iterator it2 = asList2.iterator();
            while (it2.hasNext()) {
                sharedPreferencesOnSharedPreferenceChangeListenerC0649fd2.onSharedPreferenceChanged(sharedPreferences, (String) it2.next());
            }
        }
        String C2 = A1.r.f67A.g.d().C();
        synchronized (this) {
            if (!TextUtils.isEmpty(C2)) {
                try {
                    JSONObject jSONObject = new JSONObject(C2);
                    l(jSONObject.optBoolean("isTestMode", false), false);
                    k((Ml) Enum.valueOf(Ml.class, jSONObject.optString("gesture", "NONE")), false);
                    this.f9760o = jSONObject.optString("networkExtras", "{}");
                    this.f9762q = jSONObject.optLong("networkExtrasExpirationSecs", Long.MAX_VALUE);
                } catch (JSONException unused) {
                }
            }
        }
        this.f9769x = A1.r.f67A.g.d().D();
    }

    public final void j() {
        String jSONObject;
        A1.r rVar = A1.r.f67A;
        com.google.android.gms.ads.internal.util.H d6 = rVar.g.d();
        synchronized (this) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("isTestMode", this.f9764s);
                jSONObject2.put("gesture", this.f9763r);
                long j6 = this.f9762q;
                rVar.f75j.getClass();
                if (j6 > System.currentTimeMillis() / 1000) {
                    jSONObject2.put("networkExtras", this.f9760o);
                    jSONObject2.put("networkExtrasExpirationSecs", this.f9762q);
                }
            } catch (JSONException unused) {
            }
            jSONObject = jSONObject2.toString();
        }
        d6.f(jSONObject);
    }

    public final synchronized void k(Ml ml, boolean z5) {
        try {
            if (this.f9763r != ml) {
                if (f()) {
                    m();
                }
                this.f9763r = ml;
                if (f()) {
                    n();
                }
                if (z5) {
                    j();
                }
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0001, B:9:0x0006, B:11:0x000a, B:13:0x001c, B:16:0x0029, B:18:0x0038, B:22:0x002d, B:24:0x0033), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void l(boolean z5, boolean z6) {
        try {
            if (this.f9764s != z5) {
                this.f9764s = z5;
                if (z5) {
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.n8)).booleanValue()) {
                        if (!A1.r.f67A.f78m.j()) {
                        }
                    }
                    n();
                    if (z6) {
                        j();
                        return;
                    }
                }
                if (!f()) {
                    m();
                }
                if (z6) {
                }
            }
        } finally {
        }
    }

    public final synchronized void m() {
        int ordinal = this.f9763r.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                return;
            }
            this.f9750c.b();
            return;
        }
        this.f9749b.b();
    }

    public final synchronized void n() {
        int ordinal = this.f9763r.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                return;
            }
            this.f9750c.c();
            return;
        }
        this.f9749b.c();
    }
}
