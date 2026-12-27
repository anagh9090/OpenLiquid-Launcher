package v;

/* loaded from: classes.dex */
public final class j extends C2162e {

    /* renamed from: d, reason: collision with root package name */
    public double f24327d;
    public double e;

    @Override // v.C2162e
    public final double a(double d6) {
        double d7 = this.f24327d;
        double d8 = this.e;
        if (d6 < d8) {
            return (d8 * d6) / (((d8 - d6) * d7) + d6);
        }
        return ((d6 - 1.0d) * (1.0d - d8)) / ((1.0d - d6) - ((d8 - d6) * d7));
    }

    @Override // v.C2162e
    public final double b(double d6) {
        double d7 = this.f24327d;
        double d8 = this.e;
        if (d6 < d8) {
            double d9 = d7 * d8 * d8;
            double d10 = ((d8 - d6) * d7) + d6;
            return d9 / (d10 * d10);
        }
        double d11 = d8 - 1.0d;
        double d12 = (((d8 - d6) * (-d7)) - d6) + 1.0d;
        return ((d11 * d7) * d11) / (d12 * d12);
    }
}
