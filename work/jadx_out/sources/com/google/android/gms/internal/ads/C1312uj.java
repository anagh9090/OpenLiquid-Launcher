package com.google.android.gms.internal.ads;

import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.uj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1312uj implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14874a;

    /* renamed from: b, reason: collision with root package name */
    public final C0957mf f14875b;

    public /* synthetic */ C1312uj(C0957mf c0957mf, int i6) {
        this.f14874a = i6;
        this.f14875b = c0957mf;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f14874a) {
            case 0:
                E1.a a6 = this.f14875b.a();
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                return new C5(UUID.randomUUID().toString(), a6, "native", new JSONObject(), true);
            default:
                E1.a a7 = this.f14875b.a();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new No(a7, c0250Ad);
        }
    }
}
