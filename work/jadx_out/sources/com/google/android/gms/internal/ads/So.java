package com.google.android.gms.internal.ads;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class So implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10241a;

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        switch (this.f10241a) {
            case 0:
                ((Bundle) obj).putString("ms", Integer.toString(17));
                return;
            case 1:
                ((Bundle) obj).putString("ms", null);
                return;
            case 2:
                return;
            case 3:
                ((Bundle) obj).putInt("native_version", 0);
                return;
            case 4:
                return;
            case 5:
                ((Bundle) obj).putBoolean("sdk_prefetch", true);
                return;
            case 6:
                return;
            default:
                try {
                    ((JSONObject) obj).getJSONObject("sdk_env").put("container_version", 12451000);
                    return;
                } catch (JSONException unused) {
                    return;
                }
        }
    }
}
