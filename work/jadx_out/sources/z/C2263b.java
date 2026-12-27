package z;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import androidx.constraintlayout.utils.widget.ImageFilterView;

/* renamed from: z.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2263b {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f25142a = new float[20];

    /* renamed from: b, reason: collision with root package name */
    public final ColorMatrix f25143b = new ColorMatrix();

    /* renamed from: c, reason: collision with root package name */
    public final ColorMatrix f25144c = new ColorMatrix();

    /* renamed from: d, reason: collision with root package name */
    public float f25145d = 1.0f;
    public float e = 1.0f;

    /* renamed from: f, reason: collision with root package name */
    public float f25146f = 1.0f;
    public float g = 1.0f;

    public final void a(ImageFilterView imageFilterView) {
        boolean z5;
        char c6;
        char c7;
        float f6;
        char c8;
        char c9;
        char c10;
        char c11;
        float f7;
        float log;
        float f8;
        float f9;
        float f10;
        ColorMatrix colorMatrix = this.f25143b;
        colorMatrix.reset();
        float f11 = this.e;
        float[] fArr = this.f25142a;
        boolean z6 = true;
        if (f11 != 1.0f) {
            float f12 = 1.0f - f11;
            float f13 = 0.2999f * f12;
            float f14 = 0.587f * f12;
            float f15 = f12 * 0.114f;
            fArr[0] = f13 + f11;
            fArr[1] = f14;
            fArr[2] = f15;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f13;
            fArr[6] = f14 + f11;
            fArr[7] = f15;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f13;
            fArr[11] = f14;
            fArr[12] = f15 + f11;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
            colorMatrix.set(fArr);
            z5 = true;
        } else {
            z5 = false;
        }
        float f16 = this.f25146f;
        ColorMatrix colorMatrix2 = this.f25144c;
        if (f16 != 1.0f) {
            colorMatrix2.setScale(f16, f16, f16, 1.0f);
            colorMatrix.postConcat(colorMatrix2);
            z5 = true;
        }
        float f17 = this.g;
        if (f17 != 1.0f) {
            if (f17 <= 0.0f) {
                f17 = 0.01f;
            }
            float f18 = (5000.0f / f17) / 100.0f;
            f6 = 1.0f;
            if (f18 > 66.0f) {
                f7 = 161.11957f;
                c8 = 15;
                c9 = 14;
                double d6 = f18 - 60.0f;
                c6 = '\r';
                c10 = '\f';
                f8 = ((float) Math.pow(d6, -0.13320475816726685d)) * 329.69873f;
                c11 = '\n';
                log = ((float) Math.pow(d6, 0.07551485300064087d)) * 288.12216f;
            } else {
                c6 = '\r';
                c8 = 15;
                f7 = 161.11957f;
                c9 = 14;
                c10 = '\f';
                c11 = '\n';
                log = (((float) Math.log(f18)) * 99.4708f) - 161.11957f;
                f8 = 255.0f;
            }
            if (f18 < 66.0f) {
                if (f18 > 19.0f) {
                    c7 = 11;
                    f9 = 138.51773f;
                    f10 = (((float) Math.log(f18 - 10.0f)) * 138.51773f) - 305.0448f;
                } else {
                    c7 = 11;
                    f9 = 138.51773f;
                    f10 = 0.0f;
                }
            } else {
                c7 = 11;
                f9 = 138.51773f;
                f10 = 255.0f;
            }
            float min = Math.min(255.0f, Math.max(f8, 0.0f));
            float min2 = Math.min(255.0f, Math.max(log, 0.0f));
            float min3 = Math.min(255.0f, Math.max(f10, 0.0f));
            float log2 = (((float) Math.log(50.0f)) * 99.4708f) - f7;
            float log3 = (((float) Math.log(40.0f)) * f9) - 305.0448f;
            float min4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float min5 = Math.min(255.0f, Math.max(log2, 0.0f));
            float min6 = min3 / Math.min(255.0f, Math.max(log3, 0.0f));
            fArr[0] = min / min4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = min2 / min5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[c11] = 0.0f;
            fArr[c7] = 0.0f;
            fArr[c10] = min6;
            fArr[c6] = 0.0f;
            fArr[c9] = 0.0f;
            fArr[c8] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
            colorMatrix2.set(fArr);
            colorMatrix.postConcat(colorMatrix2);
            z5 = true;
        } else {
            c6 = '\r';
            c7 = 11;
            f6 = 1.0f;
            c8 = 15;
            c9 = 14;
            c10 = '\f';
            c11 = '\n';
        }
        float f19 = this.f25145d;
        if (f19 != f6) {
            fArr[0] = f19;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f19;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[c11] = 0.0f;
            fArr[c7] = 0.0f;
            fArr[c10] = f19;
            fArr[c6] = 0.0f;
            fArr[c9] = 0.0f;
            fArr[c8] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = f6;
            fArr[19] = 0.0f;
            colorMatrix2.set(fArr);
            colorMatrix.postConcat(colorMatrix2);
        } else {
            z6 = z5;
        }
        if (z6) {
            imageFilterView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        } else {
            imageFilterView.clearColorFilter();
        }
    }
}
