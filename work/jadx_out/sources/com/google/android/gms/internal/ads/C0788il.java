package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.ads.il, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0788il {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f12534a;

    /* renamed from: b, reason: collision with root package name */
    public final C1482yd f12535b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f12536c = new Bundle();

    public C0788il(Context context, C1007nl c1007nl, C1482yd c1482yd, Iq iq, String str, String str2, A1.h hVar) {
        String str3;
        c1007nl.getClass();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(c1007nl.f13289a);
        this.f12534a = concurrentHashMap;
        this.f12535b = c1482yd;
        concurrentHashMap.put("ad_format", str2.toUpperCase(Locale.ROOT));
        C1161r7 c1161r7 = AbstractC1293u7.D8;
        B1.r rVar = B1.r.f441d;
        ActivityManager.MemoryInfo memoryInfo = null;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            int i6 = hVar.f33y;
            int i7 = i6 - 1;
            if (i6 != 0) {
                if (i7 == 0) {
                    str3 = "1";
                } else if (i7 != 1) {
                    str3 = "na";
                } else {
                    str3 = "2";
                }
                concurrentHashMap.put("asv", str3);
            } else {
                throw null;
            }
        }
        C1161r7 c1161r72 = AbstractC1293u7.f14513S1;
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue()) {
            Runtime runtime = Runtime.getRuntime();
            a("rt_f", String.valueOf(runtime.freeMemory()));
            a("rt_m", String.valueOf(runtime.maxMemory()));
            a("rt_t", String.valueOf(runtime.totalMemory()));
            a("wv_c", String.valueOf(A1.r.f67A.g.f15161j.get()));
            if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14524U1)).booleanValue()) {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                if (activityManager != null) {
                    memoryInfo = new ActivityManager.MemoryInfo();
                    try {
                        activityManager.getMemoryInfo(memoryInfo);
                    } catch (NullPointerException unused) {
                        E1.k.h("Error retrieving the memory information.");
                    }
                }
                if (memoryInfo != null) {
                    a("mem_avl", String.valueOf(memoryInfo.availMem));
                    a("mem_tt", String.valueOf(memoryInfo.totalMem));
                    a("low_m", true != memoryInfo.lowMemory ? "0" : "1");
                }
            }
        }
        if (!((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.o6)).booleanValue()) {
            return;
        }
        int p02 = com.bumptech.glide.d.p0(iq) - 1;
        if (p02 != 0) {
            if (p02 != 1) {
                if (p02 != 2) {
                    if (p02 != 3) {
                        concurrentHashMap.put("se", "r_both");
                    } else {
                        concurrentHashMap.put("se", "r_adstring");
                    }
                } else {
                    concurrentHashMap.put("se", "r_adinfo");
                }
            } else {
                concurrentHashMap.put("request_id", str);
                concurrentHashMap.put("se", "query_g");
            }
            concurrentHashMap.put("scar", "true");
            B1.V0 v02 = iq.f8777d;
            a("ragent", v02.f361z);
            a("rtype", com.bumptech.glide.d.m0(com.bumptech.glide.d.n0(v02)));
            return;
        }
        concurrentHashMap.put("request_id", str);
        concurrentHashMap.put("scar", "false");
    }

    public final void a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f12534a.put(str, str2);
        }
    }

    public final void b(Bundle bundle) {
        if (bundle != null) {
            if (bundle.containsKey("cnt")) {
                a("network_coarse", Integer.toString(bundle.getInt("cnt")));
            }
            if (bundle.containsKey("gnt")) {
                a("network_fine", Integer.toString(bundle.getInt("gnt")));
            }
        }
    }
}
