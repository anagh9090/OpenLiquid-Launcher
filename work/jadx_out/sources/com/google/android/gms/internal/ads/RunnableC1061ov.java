package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ov, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1061ov implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC1368vv f13476k;

    /* renamed from: l, reason: collision with root package name */
    public final W2.a f13477l;

    public RunnableC1061ov(AbstractC1368vv abstractC1368vv, W2.a aVar) {
        this.f13476k = abstractC1368vv;
        this.f13477l = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f13476k.f15080k == this) {
            W2.a aVar = this.f13477l;
            if (AbstractC1368vv.f15078p.R(this.f13476k, this, AbstractC1368vv.h(aVar))) {
                AbstractC1368vv.o(this.f13476k, false);
            }
        }
    }
}
