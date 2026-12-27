package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.dp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0573dp implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11900a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11901b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11902c;

    public /* synthetic */ C0573dp(String str, int i6, int i7) {
        this.f11900a = i7;
        this.f11901b = str;
        this.f11902c = i6;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        int i6;
        int i7;
        switch (this.f11900a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                String str = this.f11901b;
                if (!TextUtils.isEmpty(str) && (i6 = this.f11902c) != -1) {
                    Bundle g = K.g("pii", bundle);
                    bundle.putBundle("pii", g);
                    g.putString("pvid", str);
                    g.putInt("pvid_s", i6);
                    return;
                }
                return;
            case 1:
                Bundle bundle2 = (Bundle) obj;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.w9)).booleanValue()) {
                    String str2 = this.f11901b;
                    if (!TextUtils.isEmpty(str2)) {
                        bundle2.putString("topics", str2);
                    }
                    int i8 = this.f11902c;
                    if (i8 != -1) {
                        bundle2.putInt("atps", i8);
                        return;
                    }
                    return;
                }
                return;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                String str3 = this.f11901b;
                if (!TextUtils.isEmpty(str3) && (i7 = this.f11902c) != -1) {
                    try {
                        JSONObject i02 = android.support.v4.media.session.i.i0("pii", jSONObject);
                        i02.put("pvid", str3);
                        i02.put("pvid_s", i7);
                        return;
                    } catch (JSONException unused) {
                        com.google.android.gms.ads.internal.util.E.l();
                        return;
                    }
                }
                return;
        }
    }
}
