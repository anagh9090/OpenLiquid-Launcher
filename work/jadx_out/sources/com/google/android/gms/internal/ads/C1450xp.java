package com.google.android.gms.internal.ads;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.xp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1450xp implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15447a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15448b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15449c;

    public /* synthetic */ C1450xp(int i6, String str, String str2) {
        this.f15447a = i6;
        this.f15448b = str;
        this.f15449c = str2;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        switch (this.f15447a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.l6)).booleanValue()) {
                    bundle.putString("request_id", this.f15449c);
                    return;
                } else {
                    bundle.putString("request_id", this.f15448b);
                    return;
                }
            default:
                try {
                    JSONObject i02 = android.support.v4.media.session.i.i0("pii", (JSONObject) obj);
                    i02.put("doritos", this.f15448b);
                    i02.put("doritos_v2", this.f15449c);
                    return;
                } catch (JSONException unused) {
                    com.google.android.gms.ads.internal.util.E.k("Failed putting doritos string.");
                    return;
                }
        }
    }
}
