package R;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f2828a;

    /* renamed from: b, reason: collision with root package name */
    public int f2829b;

    /* renamed from: c, reason: collision with root package name */
    public float f2830c;

    /* renamed from: d, reason: collision with root package name */
    public float f2831d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public long f2832f;
    public long g;

    /* renamed from: h, reason: collision with root package name */
    public float f2833h;

    /* renamed from: i, reason: collision with root package name */
    public int f2834i;

    public final float a(long j6) {
        long j7 = this.e;
        if (j6 < j7) {
            return 0.0f;
        }
        long j8 = this.g;
        if (j8 >= 0 && j6 >= j8) {
            float f6 = this.f2833h;
            return (e.b(((float) (j6 - j8)) / this.f2834i, 0.0f, 1.0f) * f6) + (1.0f - f6);
        }
        return e.b(((float) (j6 - j7)) / this.f2828a, 0.0f, 1.0f) * 0.5f;
    }
}
