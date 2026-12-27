package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.tf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1264tf implements CC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14309a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14310b;

    public /* synthetic */ C1264tf(int i6, Object obj) {
        this.f14309a = i6;
        this.f14310b = obj;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f14309a) {
            case 0:
                return new C1176rf(((C1308uf) this.f14310b).f14827b);
            case 1:
                return new C1133qf(((C1308uf) this.f14310b).f14827b);
            default:
                return ((CC) this.f14310b).e();
        }
    }
}
