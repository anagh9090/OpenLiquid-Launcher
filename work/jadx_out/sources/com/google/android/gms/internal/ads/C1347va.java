package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.va, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1347va implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14970a;

    /* renamed from: b, reason: collision with root package name */
    public final W2.a f14971b;

    public /* synthetic */ C1347va(W2.a aVar, int i6) {
        this.f14970a = i6;
        this.f14971b = aVar;
    }

    @Override // com.google.android.gms.internal.ads.Gv
    public final W2.a k(Object obj) {
        switch (this.f14970a) {
            case 0:
                return At.Z(this.f14971b, new C1215sa(1, this, obj), AbstractC0257Bd.f7313f);
            default:
                return this.f14971b;
        }
    }
}
