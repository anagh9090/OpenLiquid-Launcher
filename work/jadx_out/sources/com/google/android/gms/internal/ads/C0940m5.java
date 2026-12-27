package com.google.android.gms.internal.ads;

import android.net.NetworkCapabilities;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.m5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0940m5 extends AbstractCallableC1159r5 {

    /* renamed from: r, reason: collision with root package name */
    public final O4 f13081r;

    /* renamed from: s, reason: collision with root package name */
    public final long f13082s;

    /* renamed from: t, reason: collision with root package name */
    public final long f13083t;

    public C0940m5(X4 x42, C0677g4 c0677g4, int i6, O4 o42, long j6, long j7) {
        super(x42, "gAg/p/cQzJRjYz9LhE8cRk72DVV1Cpozf/TbzvACqLcTgM3sRjMEb3DCmwYhMmhP", "avDZD6/xoSbFYvWCy23XLncB75oD5DxKdrTKFY2O0hY=", c0677g4, i6, 11);
        this.f13081r = o42;
        this.f13082s = j6;
        this.f13083t = j7;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC1159r5
    public final void a() {
        O4 o42 = this.f13081r;
        if (o42 != null) {
            String str = (String) this.f13927o.invoke(null, (NetworkCapabilities) o42.f9559l, Long.valueOf(this.f13082s), Long.valueOf(this.f13083t));
            N4 n42 = new N4();
            HashMap m5 = L.m(str);
            if (m5 != null) {
                n42.f9421d = (Long) m5.get(0);
                n42.e = (Long) m5.get(1);
                n42.f9422f = (Long) m5.get(2);
            }
            synchronized (this.f13926n) {
                try {
                    C0677g4 c0677g4 = this.f13926n;
                    long longValue = n42.f9421d.longValue();
                    c0677g4.e();
                    C1115q4.B0((C1115q4) c0677g4.f8546l, longValue);
                    if (((Long) n42.e).longValue() >= 0) {
                        C0677g4 c0677g42 = this.f13926n;
                        long longValue2 = ((Long) n42.e).longValue();
                        c0677g42.e();
                        C1115q4.Y((C1115q4) c0677g42.f8546l, longValue2);
                    }
                    if (((Long) n42.f9422f).longValue() >= 0) {
                        C0677g4 c0677g43 = this.f13926n;
                        long longValue3 = ((Long) n42.f9422f).longValue();
                        c0677g43.e();
                        C1115q4.Z((C1115q4) c0677g43.f8546l, longValue3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
