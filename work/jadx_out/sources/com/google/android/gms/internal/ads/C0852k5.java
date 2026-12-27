package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.k5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0852k5 extends AbstractCallableC1159r5 {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f12754r = 3;

    /* renamed from: s, reason: collision with root package name */
    public final Object f12755s;

    public C0852k5(X4 x42, C0677g4 c0677g4, int i6, View view) {
        super(x42, "fHaUCxrr3fcbpdQPVJw6OSoHeHoizr6wmxmAsnLvDUhuNG2u8ebKX4VPxAoXSx4W", "K/sgHSTVeE1LLZ4HP+m5KF6ND+k7W4ID3M3VTul8bAI=", c0677g4, i6, 57);
        this.f12755s = view;
    }

    private final void c() {
        Method method = this.f13927o;
        C0922lo c0922lo = (C0922lo) this.f12755s;
        List list = (List) c0922lo.f13024l;
        c0922lo.f13024l = Collections.EMPTY_LIST;
        int intValue = ((Integer) method.invoke(null, list)).intValue();
        synchronized (this.f13926n) {
            C0677g4 c0677g4 = this.f13926n;
            int a6 = K.a(intValue);
            c0677g4.e();
            C1115q4.p0((C1115q4) c0677g4.f8546l, a6);
        }
    }

    private final void d() {
        int i6 = 1;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) this.f12755s;
        if (stackTraceElementArr != null) {
            N4 n42 = new N4((String) this.f13927o.invoke(null, stackTraceElementArr));
            synchronized (this.f13926n) {
                try {
                    C0677g4 c0677g4 = this.f13926n;
                    long longValue = n42.f9421d.longValue();
                    c0677g4.e();
                    C1115q4.H((C1115q4) c0677g4.f8546l, longValue);
                    if (((Boolean) n42.e).booleanValue()) {
                        C0677g4 c0677g42 = this.f13926n;
                        if (true != ((Boolean) n42.f9422f).booleanValue()) {
                            i6 = 2;
                        }
                        c0677g42.e();
                        C1115q4.m0((C1115q4) c0677g42.f8546l, i6);
                    } else {
                        C0677g4 c0677g43 = this.f13926n;
                        c0677g43.e();
                        C1115q4.m0((C1115q4) c0677g43.f8546l, 3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [com.google.android.gms.internal.ads.L, com.google.android.gms.internal.ads.a5] */
    @Override // com.google.android.gms.internal.ads.AbstractCallableC1159r5
    public final void a() {
        switch (this.f12754r) {
            case 0:
                long[] jArr = (long[]) this.f13927o.invoke(null, Long.valueOf(((C1373w) this.f12755s).f15087c), Long.valueOf(((C1373w) this.f12755s).f15088d), Long.valueOf(((C1373w) this.f12755s).e), Long.valueOf(((C1373w) this.f12755s).f15089f));
                synchronized (this.f13926n) {
                    C0677g4 c0677g4 = this.f13926n;
                    long j6 = jArr[0];
                    c0677g4.e();
                    C1115q4.a0((C1115q4) c0677g4.f8546l, j6);
                    C0677g4 c0677g42 = this.f13926n;
                    long j7 = jArr[1];
                    c0677g42.e();
                    C1115q4.b0((C1115q4) c0677g42.f8546l, j7);
                }
                return;
            case 1:
                c();
                return;
            case 2:
                d();
                return;
            default:
                View view = (View) this.f12755s;
                if (view != null) {
                    C1161r7 c1161r7 = AbstractC1293u7.f14561a3;
                    B1.r rVar = B1.r.f441d;
                    Boolean bool = (Boolean) rVar.f444c.a(c1161r7);
                    Boolean bool2 = (Boolean) rVar.f444c.a(AbstractC1293u7.W9);
                    String str = (String) this.f13927o.invoke(null, view, this.f13923k.f10899a.getResources().getDisplayMetrics(), bool, bool2);
                    ?? l2 = new L();
                    HashMap m5 = L.m(str);
                    if (m5 != null) {
                        l2.f11297c = (Long) m5.get(0);
                        l2.f11298d = (Long) m5.get(1);
                        l2.e = (Long) m5.get(2);
                        l2.f11299f = (Long) m5.get(3);
                        l2.g = (Long) m5.get(4);
                    }
                    C1027o4 x2 = C1071p4.x();
                    long longValue = l2.f11297c.longValue();
                    x2.e();
                    C1071p4.z((C1071p4) x2.f8546l, longValue);
                    long longValue2 = l2.f11298d.longValue();
                    x2.e();
                    C1071p4.A((C1071p4) x2.f8546l, longValue2);
                    long longValue3 = l2.e.longValue();
                    x2.e();
                    C1071p4.B((C1071p4) x2.f8546l, longValue3);
                    if (bool2.booleanValue()) {
                        long longValue4 = l2.g.longValue();
                        x2.e();
                        C1071p4.y((C1071p4) x2.f8546l, longValue4);
                    }
                    if (bool.booleanValue()) {
                        long longValue5 = l2.f11299f.longValue();
                        x2.e();
                        C1071p4.C((C1071p4) x2.f8546l, longValue5);
                    }
                    C1071p4 c1071p4 = (C1071p4) x2.b();
                    C0677g4 c0677g43 = this.f13926n;
                    c0677g43.e();
                    C1115q4.Q((C1115q4) c0677g43.f8546l, c1071p4);
                    return;
                }
                return;
        }
    }

    public C0852k5(X4 x42, C0677g4 c0677g4, int i6, C1373w c1373w) {
        super(x42, "ZdMwT5n8r4APV4u4GhQlb1VCwOIVHkTm7kF7LnArEpyZnsv+C3G3q6fVFgtTcqcc", "O+vmm8flr2e7ZrTWUx/T8ClWwcEwLlJlfjM8sMGjZbg=", c0677g4, i6, 85);
        this.f12755s = c1373w;
    }

    public C0852k5(X4 x42, C0677g4 c0677g4, int i6, C0922lo c0922lo) {
        super(x42, "QcEEfK1PwFv2Eb+NZQ+4kWKAUUVvycYqoBzmAjBexJV/sKEjaFlajeD5MAZYWXy5", "361aY1ErIwpwsXwpamiiDSCpkl/IcdBM93dd8sW9a/Y=", c0677g4, i6, 94);
        this.f12755s = c0922lo;
    }

    public C0852k5(X4 x42, C0677g4 c0677g4, int i6, StackTraceElement[] stackTraceElementArr) {
        super(x42, "9douHjmTTjq3N4YYUdzzHaKyxIqsB5K92p8t26vKQB1HahpVak+32YHan4LmgLPE", "q6oLc2ULDKRAR1VDdX5lO9/kb0NHjx7PMACMr/7cZL8=", c0677g4, i6, 45);
        this.f12755s = stackTraceElementArr;
    }
}
