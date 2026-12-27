package androidx.constraintlayout.motion.widget;

import java.util.LinkedHashMap;
import v.C2162e;

/* loaded from: classes.dex */
public final class A implements Comparable {

    /* renamed from: B, reason: collision with root package name */
    public static final String[] f5303B = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: k, reason: collision with root package name */
    public C2162e f5305k;

    /* renamed from: m, reason: collision with root package name */
    public float f5307m;

    /* renamed from: n, reason: collision with root package name */
    public float f5308n;

    /* renamed from: o, reason: collision with root package name */
    public float f5309o;

    /* renamed from: p, reason: collision with root package name */
    public float f5310p;

    /* renamed from: q, reason: collision with root package name */
    public float f5311q;

    /* renamed from: r, reason: collision with root package name */
    public float f5312r;

    /* renamed from: l, reason: collision with root package name */
    public int f5306l = 0;

    /* renamed from: s, reason: collision with root package name */
    public float f5313s = Float.NaN;

    /* renamed from: t, reason: collision with root package name */
    public int f5314t = -1;

    /* renamed from: u, reason: collision with root package name */
    public int f5315u = -1;

    /* renamed from: v, reason: collision with root package name */
    public float f5316v = Float.NaN;

    /* renamed from: w, reason: collision with root package name */
    public p f5317w = null;

    /* renamed from: x, reason: collision with root package name */
    public LinkedHashMap f5318x = new LinkedHashMap();

    /* renamed from: y, reason: collision with root package name */
    public int f5319y = 0;

    /* renamed from: z, reason: collision with root package name */
    public double[] f5320z = new double[18];

    /* renamed from: A, reason: collision with root package name */
    public double[] f5304A = new double[18];

    public static boolean b(float f6, float f7) {
        if (!Float.isNaN(f6) && !Float.isNaN(f7)) {
            if (Math.abs(f6 - f7) > 1.0E-6f) {
                return true;
            }
            return false;
        }
        if (Float.isNaN(f6) != Float.isNaN(f7)) {
            return true;
        }
        return false;
    }

    public static void e(float f6, float f7, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            float f12 = (float) dArr[i6];
            double d6 = dArr2[i6];
            int i7 = iArr[i6];
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            f11 = f12;
                        }
                    } else {
                        f9 = f12;
                    }
                } else {
                    f10 = f12;
                }
            } else {
                f8 = f12;
            }
        }
        float f13 = f8 - ((0.0f * f9) / 2.0f);
        float f14 = f10 - ((0.0f * f11) / 2.0f);
        fArr[0] = (((f9 * 1.0f) + f13) * f6) + ((1.0f - f6) * f13) + 0.0f;
        fArr[1] = (((f11 * 1.0f) + f14) * f7) + ((1.0f - f7) * f14) + 0.0f;
    }

    public final void a(androidx.constraintlayout.widget.k kVar) {
        int a6;
        this.f5305k = C2162e.c(kVar.f5714d.f5787d);
        androidx.constraintlayout.widget.m mVar = kVar.f5714d;
        this.f5314t = mVar.e;
        this.f5315u = mVar.f5785b;
        this.f5313s = mVar.f5789h;
        this.f5306l = mVar.f5788f;
        this.f5316v = kVar.e.f5720C;
        for (String str : kVar.g.keySet()) {
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) kVar.g.get(str);
            if (aVar != null && (a6 = u.f.a(aVar.f5605c)) != 4 && a6 != 5 && a6 != 7) {
                this.f5318x.put(str, aVar);
            }
        }
    }

    public final void c(double d6, int[] iArr, double[] dArr, float[] fArr, int i6) {
        float f6 = this.f5309o;
        float f7 = this.f5310p;
        float f8 = this.f5311q;
        float f9 = this.f5312r;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            float f10 = (float) dArr[i7];
            int i8 = iArr[i7];
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 == 4) {
                            f9 = f10;
                        }
                    } else {
                        f8 = f10;
                    }
                } else {
                    f7 = f10;
                }
            } else {
                f6 = f10;
            }
        }
        p pVar = this.f5317w;
        if (pVar != null) {
            float[] fArr2 = new float[2];
            pVar.b(d6, fArr2, new float[2]);
            float f11 = fArr2[0];
            float f12 = fArr2[1];
            double d7 = f11;
            double d8 = f6;
            double d9 = f7;
            f6 = (float) (((Math.sin(d9) * d8) + d7) - (f8 / 2.0f));
            f7 = (float) ((f12 - (Math.cos(d9) * d8)) - (f9 / 2.0f));
        }
        fArr[i6] = (f8 / 2.0f) + f6 + 0.0f;
        fArr[i6 + 1] = (f9 / 2.0f) + f7 + 0.0f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f5308n, ((A) obj).f5308n);
    }

    public final void d(float f6, float f7, float f8, float f9) {
        this.f5309o = f6;
        this.f5310p = f7;
        this.f5311q = f8;
        this.f5312r = f9;
    }

    public final void f(p pVar, A a6) {
        double d6 = (((this.f5311q / 2.0f) + this.f5309o) - a6.f5309o) - (a6.f5311q / 2.0f);
        double d7 = (((this.f5312r / 2.0f) + this.f5310p) - a6.f5310p) - (a6.f5312r / 2.0f);
        this.f5317w = pVar;
        this.f5309o = (float) Math.hypot(d7, d6);
        if (Float.isNaN(this.f5316v)) {
            this.f5310p = (float) (Math.atan2(d7, d6) + 1.5707963267948966d);
        } else {
            this.f5310p = (float) Math.toRadians(this.f5316v);
        }
    }
}
