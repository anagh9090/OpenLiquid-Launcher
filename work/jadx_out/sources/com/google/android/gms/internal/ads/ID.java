package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class ID {

    /* renamed from: a, reason: collision with root package name */
    public final String f8715a;

    /* renamed from: b, reason: collision with root package name */
    public int f8716b;

    /* renamed from: c, reason: collision with root package name */
    public long f8717c;

    /* renamed from: d, reason: collision with root package name */
    public final C1389wF f8718d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8719f;
    public final /* synthetic */ JD g;

    public ID(JD jd, String str, int i6, C1389wF c1389wF) {
        this.g = jd;
        this.f8715a = str;
        this.f8716b = i6;
        this.f8717c = c1389wF == null ? -1L : c1389wF.f15147d;
        if (c1389wF == null || !c1389wF.b()) {
            return;
        }
        this.f8718d = c1389wF;
    }

    public final boolean a(DD dd) {
        C1389wF c1389wF = dd.f7616d;
        if (c1389wF == null) {
            if (this.f8716b != dd.f7615c) {
                return true;
            }
            return false;
        }
        long j6 = this.f8717c;
        if (j6 != -1) {
            if (c1389wF.f15147d <= j6) {
                C1389wF c1389wF2 = this.f8718d;
                if (c1389wF2 != null) {
                    AbstractC0519ce abstractC0519ce = dd.f7614b;
                    int a6 = abstractC0519ce.a(c1389wF.f15144a);
                    int a7 = abstractC0519ce.a(c1389wF2.f15144a);
                    if (c1389wF.f15147d >= c1389wF2.f15147d && a6 >= a7) {
                        if (a6 <= a7) {
                            boolean b2 = c1389wF.b();
                            int i6 = c1389wF2.f15145b;
                            if (b2) {
                                int i7 = c1389wF.f15145b;
                                if (i7 <= i6) {
                                    if (i7 == i6) {
                                        if (c1389wF.f15146c > c1389wF2.f15146c) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            int i8 = c1389wF.e;
                            if (i8 == -1 || i8 > i6) {
                                return true;
                            }
                            return false;
                        }
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r9.c()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(AbstractC0519ce abstractC0519ce, AbstractC0519ce abstractC0519ce2) {
        C1389wF c1389wF;
        int i6 = this.f8716b;
        if (i6 < abstractC0519ce.c()) {
            JD jd = this.g;
            abstractC0519ce.e(i6, jd.f8855a, 0L);
            C0353Qd c0353Qd = jd.f8855a;
            for (int i7 = c0353Qd.f9848k; i7 <= c0353Qd.f9849l; i7++) {
                int a6 = abstractC0519ce2.a(abstractC0519ce.f(i7));
                if (a6 != -1) {
                    i6 = abstractC0519ce2.d(a6, jd.f8856b, false).f8333c;
                    break;
                }
            }
            i6 = -1;
        }
        this.f8716b = i6;
        if (i6 == -1 || ((c1389wF = this.f8718d) != null && abstractC0519ce2.a(c1389wF.f15144a) == -1)) {
            return false;
        }
        return true;
    }
}
