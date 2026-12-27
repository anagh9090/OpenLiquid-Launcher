package G3;

import android.graphics.RectF;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: c, reason: collision with root package name */
    public float f1397c;

    /* renamed from: d, reason: collision with root package name */
    public float f1398d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f1399f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f1400h;

    /* renamed from: i, reason: collision with root package name */
    public float f1401i;

    /* renamed from: j, reason: collision with root package name */
    public float f1402j;

    /* renamed from: a, reason: collision with root package name */
    public final RectF f1395a = new RectF();

    /* renamed from: b, reason: collision with root package name */
    public final RectF f1396b = new RectF();

    /* renamed from: k, reason: collision with root package name */
    public float f1403k = 1.0f;

    /* renamed from: l, reason: collision with root package name */
    public float f1404l = 1.0f;

    public static boolean b(float f6, float f7, float f8, float f9, float f10) {
        if (Math.abs(f6 - f8) <= f10 && Math.abs(f7 - f9) <= f10) {
            return true;
        }
        return false;
    }

    public final RectF a() {
        RectF rectF = this.f1396b;
        rectF.set(this.f1395a);
        return rectF;
    }
}
