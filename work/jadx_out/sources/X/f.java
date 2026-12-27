package X;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public double f4025a;

    /* renamed from: b, reason: collision with root package name */
    public double f4026b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4027c;

    /* renamed from: d, reason: collision with root package name */
    public double f4028d;
    public double e;

    /* renamed from: f, reason: collision with root package name */
    public double f4029f;
    public double g;

    /* renamed from: h, reason: collision with root package name */
    public double f4030h;

    /* renamed from: i, reason: collision with root package name */
    public double f4031i;

    /* renamed from: j, reason: collision with root package name */
    public final d f4032j;

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, X.d] */
    public f() {
        this.f4025a = Math.sqrt(1500.0d);
        this.f4026b = 0.5d;
        this.f4027c = false;
        this.f4031i = Double.MAX_VALUE;
        this.f4032j = new Object();
    }

    public final void a(float f6) {
        if (f6 >= 0.0f) {
            this.f4026b = f6;
            this.f4027c = false;
            return;
        }
        throw new IllegalArgumentException("Damping ratio must be non-negative");
    }

    public final void b(float f6) {
        if (f6 > 0.0f) {
            this.f4025a = Math.sqrt(f6);
            this.f4027c = false;
            return;
        }
        throw new IllegalArgumentException("Spring stiffness constant must be positive.");
    }

    public final d c(double d6, double d7, long j6) {
        double sin;
        double cos;
        if (!this.f4027c) {
            if (this.f4031i != Double.MAX_VALUE) {
                double d8 = this.f4026b;
                if (d8 > 1.0d) {
                    double d9 = this.f4025a;
                    this.f4029f = (Math.sqrt((d8 * d8) - 1.0d) * d9) + ((-d8) * d9);
                    double d10 = this.f4026b;
                    double d11 = this.f4025a;
                    this.g = ((-d10) * d11) - (Math.sqrt((d10 * d10) - 1.0d) * d11);
                } else if (d8 >= 0.0d && d8 < 1.0d) {
                    this.f4030h = Math.sqrt(1.0d - (d8 * d8)) * this.f4025a;
                }
                this.f4027c = true;
            } else {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
        }
        double d12 = j6 / 1000.0d;
        double d13 = d6 - this.f4031i;
        double d14 = this.f4026b;
        if (d14 > 1.0d) {
            double d15 = this.g;
            double d16 = ((d15 * d13) - d7) / (d15 - this.f4029f);
            double d17 = d13 - d16;
            sin = (Math.pow(2.718281828459045d, this.f4029f * d12) * d16) + (Math.pow(2.718281828459045d, d15 * d12) * d17);
            double d18 = this.g;
            double pow = Math.pow(2.718281828459045d, d18 * d12) * d17 * d18;
            double d19 = this.f4029f;
            cos = (Math.pow(2.718281828459045d, d19 * d12) * d16 * d19) + pow;
        } else if (d14 == 1.0d) {
            double d20 = this.f4025a;
            double d21 = (d20 * d13) + d7;
            double d22 = (d21 * d12) + d13;
            double pow2 = Math.pow(2.718281828459045d, (-d20) * d12) * d22;
            double pow3 = Math.pow(2.718281828459045d, (-this.f4025a) * d12) * d22;
            double d23 = -this.f4025a;
            cos = (Math.pow(2.718281828459045d, d23 * d12) * d21) + (pow3 * d23);
            sin = pow2;
        } else {
            double d24 = 1.0d / this.f4030h;
            double d25 = this.f4025a;
            double d26 = ((d14 * d25 * d13) + d7) * d24;
            sin = ((Math.sin(this.f4030h * d12) * d26) + (Math.cos(this.f4030h * d12) * d13)) * Math.pow(2.718281828459045d, (-d14) * d25 * d12);
            double d27 = this.f4025a;
            double d28 = this.f4026b;
            double d29 = (-d27) * sin * d28;
            double pow4 = Math.pow(2.718281828459045d, (-d28) * d27 * d12);
            double d30 = this.f4030h;
            double sin2 = Math.sin(d30 * d12) * (-d30) * d13;
            double d31 = this.f4030h;
            cos = (((Math.cos(d31 * d12) * d26 * d31) + sin2) * pow4) + d29;
        }
        float f6 = (float) (sin + this.f4031i);
        d dVar = this.f4032j;
        dVar.f4006a = f6;
        dVar.f4007b = (float) cos;
        return dVar;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, X.d] */
    public f(float f6) {
        this.f4025a = Math.sqrt(1500.0d);
        this.f4026b = 0.5d;
        this.f4027c = false;
        this.f4032j = new Object();
        this.f4031i = f6;
    }
}
