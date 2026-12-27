package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.ap, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0443ap implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11357a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11358b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f11359c;

    public /* synthetic */ C0443ap(int i6, String str, boolean z5) {
        this.f11357a = i6;
        this.f11358b = str;
        this.f11359c = z5;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        switch (this.f11357a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                String str = this.f11358b;
                if (str != null) {
                    Bundle g = K.g("pii", bundle);
                    g.putString("afai", str);
                    g.putBoolean("is_afai_lat", this.f11359c);
                    return;
                }
                return;
            default:
                Bundle bundle2 = (Bundle) obj;
                bundle2.putString("gct", this.f11358b);
                if (this.f11359c) {
                    bundle2.putString("de", "1");
                    return;
                }
                return;
        }
    }
}
