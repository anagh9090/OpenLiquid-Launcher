package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.yj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1488yj implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f15618k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Cj f15619l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ AbstractBinderC1423x5 f15620m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RunnableC1488yj(Cj cj, Yj yj, int i6) {
        this.f15618k = i6;
        switch (i6) {
            case 1:
                this.f15619l = cj;
                this.f15620m = (AbstractBinderC1423x5) yj;
                return;
            default:
                this.f15619l = cj;
                this.f15620m = (AbstractBinderC1423x5) yj;
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15618k) {
            case 0:
                this.f15619l.v(this.f15620m);
                return;
            default:
                this.f15619l.w(this.f15620m);
                return;
        }
    }
}
