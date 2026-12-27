package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.dj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0568dj implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11887a;

    /* renamed from: b, reason: collision with root package name */
    public final C0339Ob f11888b;

    public /* synthetic */ C0568dj(C0339Ob c0339Ob, int i6) {
        this.f11887a = i6;
        this.f11888b = c0339Ob;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f11887a) {
            case 0:
                C0354Qe c0354Qe = (C0354Qe) this.f11888b.f9614m;
                if (c0354Qe == null) {
                    return null;
                }
                return c0354Qe.f9850k;
            case 1:
                C0354Qe c0354Qe2 = (C0354Qe) this.f11888b.f9614m;
                if (c0354Qe2 != null) {
                    return c0354Qe2.f9850k;
                }
                return null;
            default:
                return (C0354Qe) this.f11888b.f9614m;
        }
    }
}
