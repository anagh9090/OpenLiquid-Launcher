package h;

import android.animation.TimeInterpolator;

/* renamed from: h.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1777d implements TimeInterpolator {

    /* renamed from: a, reason: collision with root package name */
    public int[] f21565a;

    /* renamed from: b, reason: collision with root package name */
    public int f21566b;

    /* renamed from: c, reason: collision with root package name */
    public int f21567c;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        float f7;
        int i6 = (int) ((f6 * this.f21567c) + 0.5f);
        int i7 = this.f21566b;
        int[] iArr = this.f21565a;
        int i8 = 0;
        while (i8 < i7) {
            int i9 = iArr[i8];
            if (i6 < i9) {
                break;
            }
            i6 -= i9;
            i8++;
        }
        if (i8 < i7) {
            f7 = i6 / this.f21567c;
        } else {
            f7 = 0.0f;
        }
        return (i8 / i7) + f7;
    }
}
