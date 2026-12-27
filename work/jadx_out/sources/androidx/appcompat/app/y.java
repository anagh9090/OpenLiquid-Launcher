package androidx.appcompat.app;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static y f5010d;

    /* renamed from: a, reason: collision with root package name */
    public long f5011a;

    /* renamed from: b, reason: collision with root package name */
    public long f5012b;

    /* renamed from: c, reason: collision with root package name */
    public int f5013c;

    public final void a(double d6, double d7, long j6) {
        double d8 = (0.01720197f * (((float) (j6 - 946728000000L)) / 8.64E7f)) + 6.24006f;
        double sin = (Math.sin(r3 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * r3) * 3.4906598739326E-4d) + (Math.sin(d8) * 0.03341960161924362d) + d8 + 1.796593063d + 3.141592653589793d;
        double sin2 = (Math.sin(2.0d * sin) * (-0.0069d)) + (Math.sin(d8) * 0.0053d) + ((float) Math.round((r2 - 9.0E-4f) - r6)) + 9.0E-4f + ((-d7) / 360.0d);
        double asin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(sin));
        double d9 = 0.01745329238474369d * d6;
        double sin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(asin) * Math.sin(d9))) / (Math.cos(asin) * Math.cos(d9));
        if (sin3 >= 1.0d) {
            this.f5013c = 1;
            this.f5011a = -1L;
            this.f5012b = -1L;
        } else {
            if (sin3 <= -1.0d) {
                this.f5013c = 0;
                this.f5011a = -1L;
                this.f5012b = -1L;
                return;
            }
            double acos = (float) (Math.acos(sin3) / 6.283185307179586d);
            this.f5011a = Math.round((sin2 + acos) * 8.64E7d) + 946728000000L;
            long round = Math.round((sin2 - acos) * 8.64E7d) + 946728000000L;
            this.f5012b = round;
            if (round < j6 && this.f5011a > j6) {
                this.f5013c = 0;
            } else {
                this.f5013c = 1;
            }
        }
    }
}
