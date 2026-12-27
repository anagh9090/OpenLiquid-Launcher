package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class Wo implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10858a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f10859b;

    public /* synthetic */ Wo(int i6, ArrayList arrayList) {
        this.f10858a = i6;
        this.f10859b = arrayList;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        switch (this.f10858a) {
            case 0:
                ((Bundle) obj).putStringArrayList("ad_types", this.f10859b);
                return;
            case 1:
                ((Bundle) obj).putStringArrayList("android_permissions", this.f10859b);
                return;
            default:
                try {
                    ((JSONObject) obj).put("eid", TextUtils.join(",", this.f10859b));
                    return;
                } catch (JSONException unused) {
                    com.google.android.gms.ads.internal.util.E.k("Failed putting experiment ids.");
                    return;
                }
        }
    }
}
