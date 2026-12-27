package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.u9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1295u9 implements InterfaceC1339v9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14708a;

    /* renamed from: b, reason: collision with root package name */
    public final C0264Cd f14709b;

    public /* synthetic */ C1295u9(C0264Cd c0264Cd, int i6) {
        this.f14708a = i6;
        this.f14709b = c0264Cd;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1339v9
    public final void a(JSONObject jSONObject) {
        switch (this.f14708a) {
            case 0:
                this.f14709b.b(jSONObject);
                return;
            default:
                C0264Cd c0264Cd = this.f14709b;
                try {
                    c0264Cd.b(jSONObject);
                    return;
                } catch (IllegalStateException unused) {
                    return;
                } catch (JSONException e) {
                    c0264Cd.c(e);
                    return;
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1339v9
    public final void e(String str) {
        switch (this.f14708a) {
            case 0:
                this.f14709b.c(new Exception(str));
                return;
            default:
                C0264Cd c0264Cd = this.f14709b;
                try {
                    if (str == null) {
                        c0264Cd.c(new Exception());
                    } else {
                        c0264Cd.c(new Exception(str));
                    }
                    return;
                } catch (IllegalStateException unused) {
                    return;
                }
        }
    }
}
