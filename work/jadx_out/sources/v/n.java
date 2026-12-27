package v;

/* loaded from: classes.dex */
public final class n implements m {

    /* renamed from: a, reason: collision with root package name */
    public float f24336a;

    /* renamed from: b, reason: collision with root package name */
    public float f24337b;

    /* renamed from: c, reason: collision with root package name */
    public float f24338c;

    /* renamed from: d, reason: collision with root package name */
    public float f24339d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f24340f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f24341h;

    /* renamed from: i, reason: collision with root package name */
    public float f24342i;

    /* renamed from: j, reason: collision with root package name */
    public int f24343j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f24344k;

    /* renamed from: l, reason: collision with root package name */
    public float f24345l;

    /* renamed from: m, reason: collision with root package name */
    public float f24346m;

    /* renamed from: n, reason: collision with root package name */
    public float f24347n;

    @Override // v.m
    public final boolean a() {
        if (b() < 1.0E-5f && Math.abs(this.f24342i - this.f24346m) < 1.0E-5f) {
            return true;
        }
        return false;
    }

    @Override // v.m
    public final float b() {
        if (this.f24344k) {
            return -c(this.f24347n);
        }
        return c(this.f24347n);
    }

    public final float c(float f6) {
        float f7;
        float f8;
        float f9 = this.f24339d;
        if (f6 <= f9) {
            f7 = this.f24336a;
            f8 = this.f24337b;
        } else {
            int i6 = this.f24343j;
            if (i6 != 1) {
                f6 -= f9;
                f9 = this.e;
                if (f6 < f9) {
                    f7 = this.f24337b;
                    f8 = this.f24338c;
                } else {
                    if (i6 != 2) {
                        float f10 = f6 - f9;
                        float f11 = this.f24340f;
                        if (f10 < f11) {
                            float f12 = this.f24338c;
                            return f12 - ((f10 * f12) / f11);
                        }
                        return 0.0f;
                    }
                    return 0.0f;
                }
            } else {
                return 0.0f;
            }
        }
        return (((f8 - f7) * f6) / f9) + f7;
    }

    public final void d(float f6, float f7, float f8, float f9, float f10) {
        this.f24342i = f7;
        if (f6 == 0.0f) {
            f6 = 1.0E-4f;
        }
        float f11 = f6 / f8;
        float f12 = (f11 * f6) / 2.0f;
        if (f6 < 0.0f) {
            float sqrt = (float) Math.sqrt((f7 - ((((-f6) / f8) * f6) / 2.0f)) * f8);
            if (sqrt < f9) {
                this.f24343j = 2;
                this.f24336a = f6;
                this.f24337b = sqrt;
                this.f24338c = 0.0f;
                float f13 = (sqrt - f6) / f8;
                this.f24339d = f13;
                this.e = sqrt / f8;
                this.g = ((f6 + sqrt) * f13) / 2.0f;
                this.f24341h = f7;
                this.f24342i = f7;
                return;
            }
            this.f24343j = 3;
            this.f24336a = f6;
            this.f24337b = f9;
            this.f24338c = f9;
            float f14 = (f9 - f6) / f8;
            this.f24339d = f14;
            float f15 = f9 / f8;
            this.f24340f = f15;
            float f16 = ((f6 + f9) * f14) / 2.0f;
            float f17 = (f15 * f9) / 2.0f;
            this.e = ((f7 - f16) - f17) / f9;
            this.g = f16;
            this.f24341h = f7 - f17;
            this.f24342i = f7;
            return;
        }
        if (f12 >= f7) {
            this.f24343j = 1;
            this.f24336a = f6;
            this.f24337b = 0.0f;
            this.g = f7;
            this.f24339d = (2.0f * f7) / f6;
            return;
        }
        float f18 = f7 - f12;
        float f19 = f18 / f6;
        if (f19 + f11 < f10) {
            this.f24343j = 2;
            this.f24336a = f6;
            this.f24337b = f6;
            this.f24338c = 0.0f;
            this.g = f18;
            this.f24341h = f7;
            this.f24339d = f19;
            this.e = f11;
            return;
        }
        float sqrt2 = (float) Math.sqrt(((f6 * f6) / 2.0f) + (f8 * f7));
        float f20 = (sqrt2 - f6) / f8;
        this.f24339d = f20;
        float f21 = sqrt2 / f8;
        this.e = f21;
        if (sqrt2 < f9) {
            this.f24343j = 2;
            this.f24336a = f6;
            this.f24337b = sqrt2;
            this.f24338c = 0.0f;
            this.f24339d = f20;
            this.e = f21;
            this.g = ((f6 + sqrt2) * f20) / 2.0f;
            this.f24341h = f7;
            return;
        }
        this.f24343j = 3;
        this.f24336a = f6;
        this.f24337b = f9;
        this.f24338c = f9;
        float f22 = (f9 - f6) / f8;
        this.f24339d = f22;
        float f23 = f9 / f8;
        this.f24340f = f23;
        float f24 = ((f6 + f9) * f22) / 2.0f;
        float f25 = (f23 * f9) / 2.0f;
        this.e = ((f7 - f24) - f25) / f9;
        this.g = f24;
        this.f24341h = f7 - f25;
        this.f24342i = f7;
    }

    @Override // v.m
    public final float getInterpolation(float f6) {
        float f7;
        float f8 = this.f24339d;
        if (f6 <= f8) {
            float f9 = this.f24336a;
            f7 = ((((this.f24337b - f9) * f6) * f6) / (f8 * 2.0f)) + (f9 * f6);
        } else {
            int i6 = this.f24343j;
            if (i6 == 1) {
                f7 = this.g;
            } else {
                float f10 = f6 - f8;
                float f11 = this.e;
                if (f10 < f11) {
                    float f12 = this.g;
                    float f13 = this.f24337b;
                    f7 = ((((this.f24338c - f13) * f10) * f10) / (f11 * 2.0f)) + (f13 * f10) + f12;
                } else if (i6 == 2) {
                    f7 = this.f24341h;
                } else {
                    float f14 = f10 - f11;
                    float f15 = this.f24340f;
                    if (f14 <= f15) {
                        float f16 = this.f24341h;
                        float f17 = this.f24338c * f14;
                        f7 = (f16 + f17) - ((f17 * f14) / (f15 * 2.0f));
                    } else {
                        f7 = this.f24342i;
                    }
                }
            }
        }
        this.f24346m = f7;
        this.f24347n = f6;
        if (this.f24344k) {
            return this.f24345l - f7;
        }
        return this.f24345l + f7;
    }
}
