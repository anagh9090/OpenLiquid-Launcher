package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.StrictMode;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.t7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: q, reason: collision with root package name */
    public Context f14213q;

    /* renamed from: k, reason: collision with root package name */
    public final Object f14207k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public final ConditionVariable f14208l = new ConditionVariable();

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f14209m = false;

    /* renamed from: n, reason: collision with root package name */
    public volatile boolean f14210n = false;

    /* renamed from: o, reason: collision with root package name */
    public SharedPreferences f14211o = null;

    /* renamed from: p, reason: collision with root package name */
    public Bundle f14212p = new Bundle();

    /* renamed from: r, reason: collision with root package name */
    public JSONObject f14214r = new JSONObject();

    /* renamed from: s, reason: collision with root package name */
    public boolean f14215s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f14216t = false;

    public final Object a(C1161r7 c1161r7) {
        if (!this.f14208l.block(5000L)) {
            synchronized (this.f14207k) {
                try {
                    if (!this.f14210n) {
                        throw new IllegalStateException("Flags.initialize() was not called!");
                    }
                } finally {
                }
            }
        }
        if (!this.f14209m || this.f14211o == null || this.f14216t) {
            synchronized (this.f14207k) {
                if (this.f14209m && this.f14211o != null && !this.f14216t) {
                }
                return c1161r7.h();
            }
        }
        int i6 = c1161r7.f13930a;
        if (i6 == 2) {
            Bundle bundle = this.f14212p;
            if (bundle == null) {
                return c1161r7.h();
            }
            switch (c1161r7.e) {
                case 0:
                    String str = c1161r7.f13931b;
                    if (bundle.containsKey("com.google.android.gms.ads.flag.".concat(str))) {
                        return Boolean.valueOf(bundle.getBoolean("com.google.android.gms.ads.flag.".concat(str)));
                    }
                    return (Boolean) c1161r7.h();
                case 1:
                    String str2 = c1161r7.f13931b;
                    if (bundle.containsKey("com.google.android.gms.ads.flag.".concat(str2))) {
                        return Integer.valueOf(bundle.getInt("com.google.android.gms.ads.flag.".concat(str2)));
                    }
                    return (Integer) c1161r7.h();
                case 2:
                    String str3 = c1161r7.f13931b;
                    if (bundle.containsKey("com.google.android.gms.ads.flag.".concat(str3))) {
                        return Long.valueOf(bundle.getLong("com.google.android.gms.ads.flag.".concat(str3)));
                    }
                    return (Long) c1161r7.h();
                case 3:
                    String str4 = c1161r7.f13931b;
                    if (bundle.containsKey("com.google.android.gms.ads.flag.".concat(str4))) {
                        return Float.valueOf(bundle.getFloat("com.google.android.gms.ads.flag.".concat(str4)));
                    }
                    return (Float) c1161r7.h();
                default:
                    String str5 = c1161r7.f13931b;
                    if (bundle.containsKey("com.google.android.gms.ads.flag.".concat(str5))) {
                        return bundle.getString("com.google.android.gms.ads.flag.".concat(str5));
                    }
                    return (String) c1161r7.h();
            }
        }
        if (i6 == 1 && this.f14214r.has(c1161r7.f13931b)) {
            return c1161r7.a(this.f14214r);
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
            return c1161r7.b(this.f14211o);
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final Object b(C1161r7 c1161r7) {
        if (!this.f14209m && !this.f14210n) {
            return c1161r7.h();
        }
        return a(c1161r7);
    }

    public final void c(SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            try {
                StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                try {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                    String string = sharedPreferences.getString("flag_configuration", "{}");
                    StrictMode.setThreadPolicy(threadPolicy);
                    this.f14214r = new JSONObject(string);
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicy);
                    throw th;
                }
            } catch (JSONException unused) {
            }
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            c(sharedPreferences);
        }
    }
}
