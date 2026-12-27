package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Qo implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9893a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9894b;

    public /* synthetic */ Qo(String str, int i6) {
        this.f9893a = i6;
        this.f9894b = str;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        switch (this.f9893a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                String str = this.f9894b;
                if (str != null) {
                    bundle.putString("arek", str);
                    return;
                }
                return;
            case 1:
                ((Bundle) obj).putString("ms", this.f9894b);
                return;
            case 2:
                K.D("omid_v", this.f9894b, (Bundle) obj);
                return;
            case 3:
                Bundle bundle2 = (Bundle) obj;
                String str2 = this.f9894b;
                if (!TextUtils.isEmpty(str2)) {
                    bundle2.putString("query_info", str2);
                    return;
                }
                return;
            case 4:
                try {
                    ((JSONObject) obj).put("ms", this.f9894b);
                    return;
                } catch (JSONException unused) {
                    com.google.android.gms.ads.internal.util.E.l();
                    return;
                }
            case 5:
                String str3 = this.f9894b;
                try {
                    JSONObject i02 = android.support.v4.media.session.i.i0("pii", (JSONObject) obj);
                    if (!TextUtils.isEmpty(str3)) {
                        i02.put("attok", str3);
                        return;
                    }
                    return;
                } catch (JSONException unused2) {
                    com.google.android.gms.ads.internal.util.E.l();
                    return;
                }
            default:
                String str4 = this.f9894b;
                JSONObject jSONObject = (JSONObject) obj;
                try {
                    if (!TextUtils.isEmpty(str4)) {
                        android.support.v4.media.session.i.i0("pii", jSONObject).put("adsid", str4);
                        return;
                    }
                    return;
                } catch (JSONException unused3) {
                    E1.k.j(5);
                    return;
                }
        }
    }
}
