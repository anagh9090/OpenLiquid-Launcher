package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.os.Bundle;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.jp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0835jp implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12711a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12712b;

    public /* synthetic */ C0835jp(int i6, Object obj) {
        this.f12711a = i6;
        this.f12712b = obj;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        boolean z5;
        switch (this.f12711a) {
            case 0:
                ((Bundle) obj).putString("key_schema", ((C0618eq) ((Io) this.f12712b).f8771b).f12057a);
                return;
            case 1:
                Bundle bundle = (Bundle) obj;
                if (((C1495yq) this.f12712b) != null) {
                    if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ta)).booleanValue()) {
                        C1495yq c1495yq = (C1495yq) this.f12712b;
                        synchronized (c1495yq.f15649b) {
                            c1495yq.b();
                            if (c1495yq.f15651d == 2) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                        }
                        bundle.putBoolean("render_in_browser", z5);
                        bundle.putBoolean("disable_ml", ((C1495yq) this.f12712b).a());
                        return;
                    }
                    return;
                }
                return;
            case 2:
                try {
                    ((JSONObject) obj).put("cache_state", (JSONObject) this.f12712b);
                    return;
                } catch (JSONException unused) {
                    com.google.android.gms.ads.internal.util.E.k("Unable to get cache_state");
                    return;
                }
            case 3:
                JSONObject jSONObject = (JSONObject) obj;
                Qp qp = (Qp) this.f12712b;
                qp.getClass();
                try {
                    jSONObject.put("gms_sdk_env", qp.f9895a);
                    return;
                } catch (JSONException unused2) {
                    com.google.android.gms.ads.internal.util.E.k("Failed putting version constants.");
                    return;
                }
            default:
                try {
                    ((JSONObject) obj).put("video_decoders", C0035p.f435f.f436a.h((HashMap) this.f12712b));
                    return;
                } catch (JSONException e) {
                    com.google.android.gms.ads.internal.util.E.k("Could not encode video decoder properties: ".concat(String.valueOf(e.getMessage())));
                    return;
                }
        }
    }
}
