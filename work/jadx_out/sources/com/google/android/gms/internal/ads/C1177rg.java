package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.rg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1177rg implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13969a;

    /* renamed from: b, reason: collision with root package name */
    public final C0435ah f13970b;

    public /* synthetic */ C1177rg(C0435ah c0435ah, int i6) {
        this.f13969a = i6;
        this.f13970b = c0435ah;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final /* bridge */ /* synthetic */ Object e() {
        switch (this.f13969a) {
            case 0:
                try {
                    return new JSONObject(this.f13970b.a().f15988z);
                } catch (JSONException unused) {
                    return null;
                }
            default:
                return new Ij(this.f13970b.a());
        }
    }
}
