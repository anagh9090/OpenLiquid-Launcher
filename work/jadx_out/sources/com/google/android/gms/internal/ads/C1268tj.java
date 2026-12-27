package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.tj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1268tj implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14325a;

    /* renamed from: b, reason: collision with root package name */
    public final C1049oj f14326b;

    public /* synthetic */ C1268tj(C1049oj c1049oj, int i6) {
        this.f14325a = i6;
        this.f14326b = c1049oj;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f14325a) {
            case 0:
                JSONObject jSONObject = (JSONObject) this.f14326b.f13419l;
                Ct.C(jSONObject);
                return jSONObject;
            default:
                Dk dk = (Dk) this.f14326b.f13420m;
                Ct.C(dk);
                return dk;
        }
    }
}
