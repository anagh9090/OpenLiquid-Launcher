package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class Dp implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7838a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f7839b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7840c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7841d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f7842f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final String f7843h;

    public Dp(boolean z5, boolean z6, String str, boolean z7, int i6, int i7, int i8, String str2) {
        this.f7838a = z5;
        this.f7839b = z6;
        this.f7840c = str;
        this.f7841d = z7;
        this.e = i6;
        this.f7842f = i7;
        this.g = i8;
        this.f7843h = str2;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putString("js", this.f7840c);
        bundle.putBoolean("is_nonagon", true);
        C1161r7 c1161r7 = AbstractC1293u7.f14656q3;
        B1.r rVar = B1.r.f441d;
        bundle.putString("extra_caps", (String) rVar.f444c.a(c1161r7));
        bundle.putInt("target_api", this.e);
        bundle.putInt("dv", this.f7842f);
        bundle.putInt("lv", this.g);
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.n5)).booleanValue()) {
            String str = this.f7843h;
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("ev", str);
            }
        }
        Bundle g = K.g("sdk_env", bundle);
        g.putBoolean("mf", ((Boolean) V7.f10517c.t()).booleanValue());
        g.putBoolean("instant_app", this.f7838a);
        g.putBoolean("lite", this.f7839b);
        g.putBoolean("is_privileged_process", this.f7841d);
        bundle.putBundle("sdk_env", g);
        Bundle g5 = K.g("build_meta", g);
        g5.putString("cl", "661295874");
        g5.putString("rapid_rc", "dev");
        g5.putString("rapid_rollup", "HEAD");
        g.putBundle("build_meta", g5);
    }
}
