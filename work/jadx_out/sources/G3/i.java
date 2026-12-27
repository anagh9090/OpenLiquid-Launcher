package G3;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageView;
import com.luutinhit.launcherios.cropper.CropOverlayView;
import w3.a0;

/* loaded from: classes.dex */
public final class i extends Animation implements Animation.AnimationListener {

    /* renamed from: k, reason: collision with root package name */
    public final ImageView f1325k;

    /* renamed from: l, reason: collision with root package name */
    public final CropOverlayView f1326l;

    /* renamed from: m, reason: collision with root package name */
    public final float[] f1327m = new float[8];

    /* renamed from: n, reason: collision with root package name */
    public final float[] f1328n = new float[8];

    /* renamed from: o, reason: collision with root package name */
    public final RectF f1329o = new RectF();

    /* renamed from: p, reason: collision with root package name */
    public final RectF f1330p = new RectF();

    /* renamed from: q, reason: collision with root package name */
    public final float[] f1331q = new float[9];

    /* renamed from: r, reason: collision with root package name */
    public final float[] f1332r = new float[9];

    /* renamed from: s, reason: collision with root package name */
    public final RectF f1333s = new RectF();

    /* renamed from: t, reason: collision with root package name */
    public final float[] f1334t = new float[8];

    /* renamed from: u, reason: collision with root package name */
    public final float[] f1335u = new float[9];

    public i(ImageView imageView, CropOverlayView cropOverlayView) {
        this.f1325k = imageView;
        this.f1326l = cropOverlayView;
        setDuration(300L);
        setFillAfter(true);
        setInterpolator(new AccelerateDecelerateInterpolator());
        setAnimationListener(this);
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f6, Transformation transformation) {
        float[] fArr;
        RectF rectF = this.f1333s;
        RectF rectF2 = this.f1329o;
        float f7 = rectF2.left;
        RectF rectF3 = this.f1330p;
        rectF.left = a0.a(rectF3.left, f7, f6, f7);
        float f8 = rectF2.top;
        rectF.top = a0.a(rectF3.top, f8, f6, f8);
        float f9 = rectF2.right;
        rectF.right = a0.a(rectF3.right, f9, f6, f9);
        float f10 = rectF2.bottom;
        rectF.bottom = a0.a(rectF3.bottom, f10, f6, f10);
        CropOverlayView cropOverlayView = this.f1326l;
        cropOverlayView.setCropWindowRect(rectF);
        int i6 = 0;
        int i7 = 0;
        while (true) {
            fArr = this.f1334t;
            if (i7 >= fArr.length) {
                break;
            }
            float f11 = this.f1327m[i7];
            fArr[i7] = a0.a(this.f1328n[i7], f11, f6, f11);
            i7++;
        }
        ImageView imageView = this.f1325k;
        cropOverlayView.h(fArr, imageView.getWidth(), imageView.getHeight());
        while (true) {
            float[] fArr2 = this.f1335u;
            if (i6 < fArr2.length) {
                float f12 = this.f1331q[i6];
                fArr2[i6] = a0.a(this.f1332r[i6], f12, f6, f12);
                i6++;
            } else {
                Matrix imageMatrix = imageView.getImageMatrix();
                imageMatrix.setValues(fArr2);
                imageView.setImageMatrix(imageMatrix);
                imageView.invalidate();
                cropOverlayView.invalidate();
                return;
            }
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f1325k.clearAnimation();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
