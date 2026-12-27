package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Xo implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10963a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f10964b;

    public /* synthetic */ Xo(int i6, Bundle bundle) {
        this.f10963a = i6;
        this.f10964b = bundle;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        switch (this.f10963a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                Bundle bundle2 = this.f10964b;
                if (!bundle2.isEmpty()) {
                    bundle.putBundle("installed_adapter_data", bundle2);
                    return;
                }
                return;
            case 1:
                ((Bundle) obj).putBundle("content_info", this.f10964b);
                return;
            case 2:
                Bundle bundle3 = (Bundle) obj;
                Bundle g = K.g("device", bundle3);
                g.putBundle("android_mem_info", this.f10964b);
                bundle3.putBundle("device", g);
                return;
            case 3:
                Bundle bundle4 = (Bundle) obj;
                Bundle bundle5 = this.f10964b;
                if (bundle5 != null) {
                    bundle4.putAll(bundle5);
                    return;
                }
                return;
            case 4:
                ((Bundle) obj).putBundle("shared_pref", this.f10964b);
                return;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                Bundle bundle6 = this.f10964b;
                if (bundle6 != null) {
                    try {
                        android.support.v4.media.session.i.i0("play_store", android.support.v4.media.session.i.i0("device", jSONObject)).put("parental_controls", C0035p.f435f.f436a.g(bundle6));
                        return;
                    } catch (JSONException unused) {
                        com.google.android.gms.ads.internal.util.E.k("Failed putting parental controls bundle.");
                        return;
                    }
                }
                return;
        }
    }
}
