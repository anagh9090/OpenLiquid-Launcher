package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.Vc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC0382Vc implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final Context f10672k;

    /* renamed from: l, reason: collision with root package name */
    public final SharedPreferences f10673l;

    /* renamed from: m, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f10674m;

    /* renamed from: n, reason: collision with root package name */
    public String f10675n = "-1";

    /* renamed from: o, reason: collision with root package name */
    public int f10676o = -1;

    public SharedPreferencesOnSharedPreferenceChangeListenerC0382Vc(Context context, com.google.android.gms.ads.internal.util.H h6) {
        this.f10673l = PreferenceManager.getDefaultSharedPreferences(context);
        this.f10674m = h6;
        this.f10672k = context;
    }

    public final void a(int i6, String str) {
        Context context;
        C1161r7 c1161r7 = AbstractC1293u7.f14653q0;
        B1.r rVar = B1.r.f441d;
        boolean z5 = true;
        if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue() ? !(str.isEmpty() || str.charAt(0) != '1') : !(i6 == 0 || str.isEmpty() || (str.charAt(0) != '1' && !str.equals("-1")))) {
            z5 = false;
        }
        this.f10674m.h(z5);
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.B5)).booleanValue() && z5 && (context = this.f10672k) != null) {
            context.deleteDatabase("OfflineUpload.db");
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        char c6;
        try {
            C1161r7 c1161r7 = AbstractC1293u7.f14665s0;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                boolean equals = Objects.equals(str, "gad_has_consent_for_cookies");
                Context context = this.f10672k;
                com.google.android.gms.ads.internal.util.H h6 = this.f10674m;
                if (equals) {
                    int i6 = sharedPreferences.getInt("gad_has_consent_for_cookies", -1);
                    h6.s();
                    if (i6 != h6.f6980m) {
                        h6.h(true);
                        e5.b.X(context);
                    }
                    h6.e(i6);
                    return;
                }
                if (Objects.equals(str, "IABTCF_TCString")) {
                    String string = sharedPreferences.getString(str, "-1");
                    h6.s();
                    if (!Objects.equals(string, h6.f6979l)) {
                        h6.h(true);
                        e5.b.X(context);
                    }
                    h6.n(string);
                    return;
                }
                return;
            }
            String string2 = sharedPreferences.getString("IABTCF_PurposeConsents", "-1");
            int i7 = sharedPreferences.getInt("gad_has_consent_for_cookies", -1);
            String valueOf = String.valueOf(str);
            int hashCode = valueOf.hashCode();
            if (hashCode != -2004976699) {
                if (hashCode == -527267622 && valueOf.equals("gad_has_consent_for_cookies")) {
                    c6 = 1;
                }
                c6 = 65535;
            } else {
                if (valueOf.equals("IABTCF_PurposeConsents")) {
                    c6 = 0;
                }
                c6 = 65535;
            }
            if (c6 != 0) {
                if (c6 == 1) {
                    if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14653q0)).booleanValue() && i7 != -1 && this.f10676o != i7) {
                        this.f10676o = i7;
                        a(i7, string2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!string2.equals("-1") && !this.f10675n.equals(string2)) {
                this.f10675n = string2;
                a(i7, string2);
            }
        } catch (Throwable th) {
            A1.r.f67A.g.i("AdMobPlusIdlessListener.onSharedPreferenceChanged", th);
            com.google.android.gms.ads.internal.util.E.l();
        }
    }
}
