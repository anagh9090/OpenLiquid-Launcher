package v;

/* loaded from: classes.dex */
public final class k implements m {

    /* renamed from: a, reason: collision with root package name */
    public double f24328a;

    /* renamed from: b, reason: collision with root package name */
    public double f24329b;

    /* renamed from: c, reason: collision with root package name */
    public double f24330c;

    /* renamed from: d, reason: collision with root package name */
    public float f24331d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f24332f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f24333h;

    /* renamed from: i, reason: collision with root package name */
    public int f24334i;

    @Override // v.m
    public final boolean a() {
        double d6 = this.e - this.f24330c;
        double d7 = this.f24329b;
        double d8 = this.f24332f;
        if (Math.sqrt((((d7 * d6) * d6) + ((d8 * d8) * this.g)) / d7) <= this.f24333h) {
            return true;
        }
        return false;
    }

    @Override // v.m
    public final float b() {
        return 0.0f;
    }

    @Override // v.m
    public final float getInterpolation(float f6) {
        double d6 = f6 - this.f24331d;
        if (d6 > 0.0d) {
            double d7 = this.f24329b;
            double d8 = this.f24328a;
            int sqrt = (int) ((9.0d / ((Math.sqrt(d7 / this.g) * d6) * 4.0d)) + 1.0d);
            double d9 = d6 / sqrt;
            int i6 = 0;
            while (i6 < sqrt) {
                float f7 = this.e;
                double d10 = f7;
                double d11 = this.f24330c;
                double d12 = d9;
                float f8 = this.f24332f;
                double d13 = f8;
                double d14 = ((-d7) * (d10 - d11)) - (d8 * d13);
                double d15 = this.g;
                double d16 = (((d14 / d15) * d12) / 2.0d) + d13;
                double d17 = ((((-((((d12 * d16) / 2.0d) + d10) - d11)) * d7) - (d16 * d8)) / d15) * d12;
                float f9 = f8 + ((float) d17);
                this.f24332f = f9;
                float f10 = f7 + ((float) (((d17 / 2.0d) + d13) * d12));
                this.e = f10;
                int i7 = this.f24334i;
                if (i7 > 0) {
                    if (f10 < 0.0f && (i7 & 1) == 1) {
                        this.e = -f10;
                        this.f24332f = -f9;
                    }
                    float f11 = this.e;
                    if (f11 > 1.0f && (i7 & 2) == 2) {
                        this.e = 2.0f - f11;
                        this.f24332f = -this.f24332f;
                    }
                }
                i6++;
                d9 = d12;
            }
        }
        this.f24331d = f6;
        if (a()) {
            this.e = (float) this.f24330c;
        }
        return this.e;
    }
}
