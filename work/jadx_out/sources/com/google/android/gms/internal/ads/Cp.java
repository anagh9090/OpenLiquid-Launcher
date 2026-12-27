package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class Cp implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final String f7555a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7556b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7557c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7558d;
    public final Long e;

    public Cp(String str, String str2, String str3, String str4, Long l2) {
        this.f7555a = str;
        this.f7556b = str2;
        this.f7557c = str3;
        this.f7558d = str4;
        this.e = l2;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        K.D("gmp_app_id", this.f7555a, bundle);
        K.D("fbs_aiid", this.f7556b, bundle);
        K.D("fbs_aeid", this.f7557c, bundle);
        K.D("apm_id_origin", this.f7558d, bundle);
        Long l2 = this.e;
        if (l2 != null) {
            bundle.putLong("sai_timeout", l2.longValue());
        }
    }
}
