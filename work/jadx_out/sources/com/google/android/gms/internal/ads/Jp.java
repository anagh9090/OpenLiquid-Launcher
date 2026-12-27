package com.google.android.gms.internal.ads;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class Jp implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8936a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8937b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8938c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8939d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8940f;
    public final String g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f8941h;

    /* renamed from: i, reason: collision with root package name */
    public final String f8942i;

    /* renamed from: j, reason: collision with root package name */
    public final String f8943j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f8944k;

    /* renamed from: l, reason: collision with root package name */
    public final long f8945l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f8946m;

    /* renamed from: n, reason: collision with root package name */
    public final String f8947n;

    /* renamed from: o, reason: collision with root package name */
    public final int f8948o;

    public Jp(boolean z5, boolean z6, String str, boolean z7, boolean z8, boolean z9, String str2, ArrayList arrayList, String str3, String str4, boolean z10, long j6, boolean z11, String str5, int i6) {
        String str6 = Build.FINGERPRINT;
        String str7 = Build.MODEL;
        this.f8936a = z5;
        this.f8937b = z6;
        this.f8938c = str;
        this.f8939d = z7;
        this.e = z8;
        this.f8940f = z9;
        this.g = str2;
        this.f8941h = arrayList;
        this.f8942i = str3;
        this.f8943j = str4;
        this.f8944k = z10;
        this.f8945l = j6;
        this.f8946m = z11;
        this.f8947n = str5;
        this.f8948o = i6;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putBoolean("cog", this.f8936a);
        bundle.putBoolean("coh", this.f8937b);
        bundle.putString("gl", this.f8938c);
        bundle.putBoolean("simulator", this.f8939d);
        bundle.putBoolean("is_latchsky", this.e);
        bundle.putInt("build_api_level", this.f8948o);
        C1161r7 c1161r7 = AbstractC1293u7.aa;
        B1.r rVar = B1.r.f441d;
        if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            bundle.putBoolean("is_sidewinder", this.f8940f);
        }
        bundle.putString("hl", this.g);
        ArrayList<String> arrayList = this.f8941h;
        if (!arrayList.isEmpty()) {
            bundle.putStringArrayList("hl_list", arrayList);
        }
        bundle.putString("mv", this.f8942i);
        bundle.putString("submodel", Build.MODEL);
        Bundle g = K.g("device", bundle);
        bundle.putBundle("device", g);
        g.putString("build", Build.FINGERPRINT);
        g.putLong("remaining_data_partition_space", this.f8945l);
        Bundle g5 = K.g("browser", g);
        g.putBundle("browser", g5);
        g5.putBoolean("is_browser_custom_tabs_capable", this.f8944k);
        String str = this.f8943j;
        if (!TextUtils.isEmpty(str)) {
            Bundle g6 = K.g("play_store", g);
            g.putBundle("play_store", g6);
            g6.putString("package_version", str);
        }
        C1161r7 c1161r72 = AbstractC1293u7.sa;
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue()) {
            bundle.putBoolean("is_bstar", this.f8946m);
        }
        String str2 = this.f8947n;
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("v_unity", str2);
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.la)).booleanValue()) {
            K.Z(bundle, "gotmt_l", true, ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.ia)).booleanValue());
            K.Z(bundle, "gotmt_i", true, ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.ha)).booleanValue());
        }
    }
}
