package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class BF implements InterfaceC0951mG {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0951mG f7299a;

    /* renamed from: b, reason: collision with root package name */
    public final C1219se f7300b;

    public BF(InterfaceC0951mG interfaceC0951mG, C1219se c1219se) {
        this.f7299a = interfaceC0951mG;
        this.f7300b = c1219se;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0951mG
    public final C1219se a() {
        return this.f7300b;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0951mG
    public final int b(int i6) {
        return this.f7299a.b(i6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0951mG
    public final A0 c(int i6) {
        return this.f7300b.f14107d[this.f7299a.b(i6)];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BF)) {
            return false;
        }
        BF bf = (BF) obj;
        if (this.f7299a.equals(bf.f7299a) && this.f7300b.equals(bf.f7300b)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0951mG
    public final int f() {
        return this.f7299a.f();
    }

    public final int hashCode() {
        return this.f7299a.hashCode() + ((this.f7300b.hashCode() + 527) * 31);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0951mG
    public final int v(int i6) {
        return this.f7299a.v(i6);
    }
}
