package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Gd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0292Gd {

    /* renamed from: a, reason: collision with root package name */
    public Integer f8331a;

    /* renamed from: b, reason: collision with root package name */
    public Object f8332b;

    /* renamed from: c, reason: collision with root package name */
    public int f8333c;

    /* renamed from: d, reason: collision with root package name */
    public long f8334d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public C0591e6 f8335f = C0591e6.f11984b;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public final long a(int i6, int i7) {
        C0410a a6 = this.f8335f.a(i6);
        if (a6.f11278a != -1) {
            return a6.e[i7];
        }
        return -9223372036854775807L;
    }

    public final void b(Integer num, Object obj, int i6, long j6, boolean z5) {
        C0591e6 c0591e6 = C0591e6.f11984b;
        this.f8331a = num;
        this.f8332b = obj;
        this.f8333c = i6;
        this.f8334d = j6;
        this.f8335f = c0591e6;
        this.e = z5;
    }

    public final void c(int i6) {
        this.f8335f.a(i6).getClass();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C0292Gd.class.equals(obj.getClass())) {
                C0292Gd c0292Gd = (C0292Gd) obj;
                if (AbstractC1230sp.c(this.f8331a, c0292Gd.f8331a) && AbstractC1230sp.c(this.f8332b, c0292Gd.f8332b) && this.f8333c == c0292Gd.f8333c && this.f8334d == c0292Gd.f8334d && this.e == c0292Gd.e && AbstractC1230sp.c(this.f8335f, c0292Gd.f8335f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        Integer num = this.f8331a;
        int i6 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        Object obj = this.f8332b;
        if (obj != null) {
            i6 = obj.hashCode();
        }
        int i7 = ((((hashCode + 217) * 31) + i6) * 31) + this.f8333c;
        long j6 = this.f8334d;
        int i8 = (((i7 * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 961) + (this.e ? 1 : 0);
        return this.f8335f.hashCode() + (i8 * 31);
    }
}
