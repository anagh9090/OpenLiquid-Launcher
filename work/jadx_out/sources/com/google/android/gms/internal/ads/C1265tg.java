package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.tg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1265tg {

    /* renamed from: d, reason: collision with root package name */
    public static final C1265tg f14311d = new C1265tg(0, 1.0f, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f14312a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14313b;

    /* renamed from: c, reason: collision with root package name */
    public final float f14314c;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
    }

    public C1265tg(int i6, float f6, int i7) {
        this.f14312a = i6;
        this.f14313b = i7;
        this.f14314c = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1265tg) {
            C1265tg c1265tg = (C1265tg) obj;
            if (this.f14312a == c1265tg.f14312a && this.f14313b == c1265tg.f14313b && this.f14314c == c1265tg.f14314c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f14314c) + ((((this.f14312a + 217) * 31) + this.f14313b) * 961);
    }
}
