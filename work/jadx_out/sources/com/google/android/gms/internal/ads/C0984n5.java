package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.n5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0984n5 extends AbstractCallableC1159r5 {

    /* renamed from: r, reason: collision with root package name */
    public final boolean f13224r;

    public C0984n5(X4 x42, C0677g4 c0677g4, int i6) {
        super(x42, "vvYcBqgI4aoC3GZZ7n1bdLp71k52s6EJLh0/nA6ME39LmvOZf3TBZ+H4xg1YfQXg", "6jGSPrUM0+2YrTO2vsTOKq3+XL/IfUFs5oxZaSEvsQg=", c0677g4, i6, 61);
        this.f13224r = x42.f10913q.f16013a;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC1159r5
    public final void a() {
        long longValue = ((Long) this.f13927o.invoke(null, this.f13923k.f10899a, Boolean.valueOf(this.f13224r))).longValue();
        synchronized (this.f13926n) {
            C0677g4 c0677g4 = this.f13926n;
            c0677g4.e();
            C1115q4.T((C1115q4) c0677g4.f8546l, longValue);
        }
    }
}
