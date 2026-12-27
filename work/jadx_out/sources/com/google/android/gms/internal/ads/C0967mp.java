package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.mp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0967mp implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13166a;

    /* renamed from: b, reason: collision with root package name */
    public final C0250Ad f13167b;

    public /* synthetic */ C0967mp(C0250Ad c0250Ad, int i6) {
        this.f13166a = i6;
        this.f13167b = c0250Ad;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        switch (this.f13166a) {
            case 0:
                return 55;
            case 1:
                return 19;
            case 2:
                return 20;
            case 3:
                return 24;
            case 4:
                return 45;
            default:
                return 51;
        }
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        switch (this.f13166a) {
            case 0:
                return this.f13167b.c(new CallableC1118q7(1));
            case 1:
                return this.f13167b.c(new CallableC1118q7(2));
            case 2:
                return this.f13167b.c(new CallableC1118q7(3));
            case 3:
                return this.f13167b.c(new CallableC1118q7(4));
            case 4:
                return this.f13167b.c(new CallableC1118q7(5));
            default:
                return this.f13167b.c(new CallableC1118q7(6));
        }
    }
}
