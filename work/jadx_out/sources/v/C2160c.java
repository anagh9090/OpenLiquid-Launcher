package v;

/* renamed from: v.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2160c extends c2.a {

    /* renamed from: o, reason: collision with root package name */
    public double f24308o;

    /* renamed from: p, reason: collision with root package name */
    public double[] f24309p;

    @Override // c2.a
    public final void A(double d6, double[] dArr) {
        for (int i6 = 0; i6 < this.f24309p.length; i6++) {
            dArr[i6] = 0.0d;
        }
    }

    @Override // c2.a
    public final double[] B() {
        return new double[]{this.f24308o};
    }

    @Override // c2.a
    public final double w(double d6) {
        return this.f24309p[0];
    }

    @Override // c2.a
    public final void x(double d6, double[] dArr) {
        double[] dArr2 = this.f24309p;
        System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
    }

    @Override // c2.a
    public final void y(double d6, float[] fArr) {
        int i6 = 0;
        while (true) {
            double[] dArr = this.f24309p;
            if (i6 < dArr.length) {
                fArr[i6] = (float) dArr[i6];
                i6++;
            } else {
                return;
            }
        }
    }

    @Override // c2.a
    public final double z(double d6) {
        return 0.0d;
    }
}
