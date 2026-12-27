package com.google.android.gms.internal.ads;

import B1.C0016f0;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.nl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1007nl {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f13289a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f13290b;

    /* renamed from: c, reason: collision with root package name */
    public final Wv f13291c;

    /* renamed from: d, reason: collision with root package name */
    public final E1.m f13292d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final C0016f0 f13293f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f13294h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f13295i;

    /* renamed from: j, reason: collision with root package name */
    public final AtomicReference f13296j;

    public C1007nl(Wv wv, E1.m mVar, g2.e eVar, C0016f0 c0016f0, Context context) {
        Object obj;
        HashMap hashMap = new HashMap();
        this.f13289a = hashMap;
        this.f13295i = new AtomicBoolean();
        this.f13296j = new AtomicReference(new Bundle());
        this.f13291c = wv;
        this.f13292d = mVar;
        C1161r7 c1161r7 = AbstractC1293u7.f14485N1;
        B1.r rVar = B1.r.f441d;
        this.e = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
        this.f13293f = c0016f0;
        C1161r7 c1161r72 = AbstractC1293u7.f14502Q1;
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        this.g = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue();
        this.f13294h = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.p6)).booleanValue();
        this.f13290b = context;
        hashMap.put("s", "gmob_sdk");
        hashMap.put("v", "3");
        hashMap.put("os", Build.VERSION.RELEASE);
        hashMap.put("api_v", Build.VERSION.SDK);
        A1.r rVar2 = A1.r.f67A;
        com.google.android.gms.ads.internal.util.J j6 = rVar2.f70c;
        hashMap.put("device", com.google.android.gms.ads.internal.util.J.G());
        hashMap.put("app", (String) eVar.f21498m);
        Context context2 = (Context) eVar.f21497l;
        if (true == com.google.android.gms.ads.internal.util.J.d(context2)) {
            obj = "1";
        } else {
            obj = "0";
        }
        hashMap.put("is_lite_sdk", obj);
        ArrayList z5 = rVar.f442a.z();
        boolean booleanValue = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.j6)).booleanValue();
        C1394wd c1394wd = rVar2.g;
        if (booleanValue) {
            z5.addAll(c1394wd.d().y().f14102i);
        }
        hashMap.put("e", TextUtils.join(",", z5));
        hashMap.put("sdkVersion", (String) eVar.f21499n);
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.ra)).booleanValue()) {
            hashMap.put("is_bstar", true != com.google.android.gms.ads.internal.util.J.b(context2) ? "0" : "1");
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.y8)).booleanValue() && ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14553Z1)).booleanValue()) {
            String str = c1394wd.g;
            hashMap.put("plugin", str == null ? "" : str);
        }
    }

    public final void a(Map map, boolean z5) {
        Bundle V5;
        if (!map.isEmpty()) {
            if (map.isEmpty()) {
                E1.k.d("Empty or null paramMap.");
            } else {
                boolean andSet = this.f13295i.getAndSet(true);
                AtomicReference atomicReference = this.f13296j;
                if (!andSet) {
                    String str = (String) B1.r.f441d.f444c.a(AbstractC1293u7.C9);
                    SharedPreferencesOnSharedPreferenceChangeListenerC0649fd sharedPreferencesOnSharedPreferenceChangeListenerC0649fd = new SharedPreferencesOnSharedPreferenceChangeListenerC0649fd(1, this, str);
                    if (TextUtils.isEmpty(str)) {
                        V5 = Bundle.EMPTY;
                    } else {
                        Context context = this.f13290b;
                        PreferenceManager.getDefaultSharedPreferences(context).registerOnSharedPreferenceChangeListener(sharedPreferencesOnSharedPreferenceChangeListenerC0649fd);
                        V5 = e5.b.V(context, str);
                    }
                    atomicReference.set(V5);
                }
                Bundle bundle = (Bundle) atomicReference.get();
                for (String str2 : bundle.keySet()) {
                    map.put(str2, String.valueOf(bundle.get(str2)));
                }
            }
            String a6 = this.f13293f.a(map);
            com.google.android.gms.ads.internal.util.E.k(a6);
            boolean parseBoolean = Boolean.parseBoolean((String) map.get("scar"));
            if (this.e) {
                if (!z5 || this.g) {
                    if (!parseBoolean || this.f13294h) {
                        this.f13291c.execute(new Rv(25, this, a6));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        E1.k.d("Empty paramMap.");
    }
}
