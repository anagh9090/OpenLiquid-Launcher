package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.pv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1105pv extends Ct {
    @Override // com.google.android.gms.internal.ads.Ct
    public final void I(C1324uv c1324uv, C1324uv c1324uv2) {
        c1324uv.f14912b = c1324uv2;
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final void M(C1324uv c1324uv, Thread thread) {
        c1324uv.f14911a = thread;
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final boolean P(AbstractC1368vv abstractC1368vv, C0973mv c0973mv, C0973mv c0973mv2) {
        synchronized (abstractC1368vv) {
            try {
                if (abstractC1368vv.f15081l == c0973mv) {
                    abstractC1368vv.f15081l = c0973mv2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final boolean R(AbstractC1368vv abstractC1368vv, Object obj, Object obj2) {
        synchronized (abstractC1368vv) {
            try {
                if (abstractC1368vv.f15080k == obj) {
                    abstractC1368vv.f15080k = obj2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final boolean U(AbstractC1368vv abstractC1368vv, C1324uv c1324uv, C1324uv c1324uv2) {
        synchronized (abstractC1368vv) {
            try {
                if (abstractC1368vv.f15082m == c1324uv) {
                    abstractC1368vv.f15082m = c1324uv2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final C0973mv e(AbstractC1368vv abstractC1368vv) {
        C0973mv c0973mv;
        C0973mv c0973mv2 = C0973mv.f13176d;
        synchronized (abstractC1368vv) {
            c0973mv = abstractC1368vv.f15081l;
            if (c0973mv != c0973mv2) {
                abstractC1368vv.f15081l = c0973mv2;
            }
        }
        return c0973mv;
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final C1324uv x(AbstractC1368vv abstractC1368vv) {
        C1324uv c1324uv;
        C1324uv c1324uv2 = C1324uv.f14910c;
        synchronized (abstractC1368vv) {
            c1324uv = abstractC1368vv.f15082m;
            if (c1324uv != c1324uv2) {
                abstractC1368vv.f15082m = c1324uv2;
            }
        }
        return c1324uv;
    }
}
