package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.i5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0766i5 extends AbstractCallableC1159r5 {

    /* renamed from: r, reason: collision with root package name */
    public final long f12457r;

    public C0766i5(X4 x42, C0677g4 c0677g4, long j6, int i6) {
        super(x42, "Rx5KxmHu63h8QT7T4cYR2mu7F4LQnYkocG/Azb9HP8ZHyjUHnRxxCuB99BIp3kbl", "3fysZeGzwX+hqd2f4+qtlSho+oF+DeFl9kzKrTFOSWo=", c0677g4, i6, 25);
        this.f12457r = j6;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC1159r5
    public final void a() {
        long longValue = ((Long) this.f13927o.invoke(null, null)).longValue();
        synchronized (this.f13926n) {
            try {
                C0677g4 c0677g4 = this.f13926n;
                c0677g4.e();
                C1115q4.f0((C1115q4) c0677g4.f8546l, longValue);
                long j6 = this.f12457r;
                if (j6 != 0) {
                    C0677g4 c0677g42 = this.f13926n;
                    c0677g42.e();
                    C1115q4.G0((C1115q4) c0677g42.f8546l, longValue - j6);
                    C0677g4 c0677g43 = this.f13926n;
                    long j7 = this.f12457r;
                    c0677g43.e();
                    C1115q4.J0((C1115q4) c0677g43.f8546l, j7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
