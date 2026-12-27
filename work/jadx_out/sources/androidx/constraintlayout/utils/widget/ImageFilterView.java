package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.t;
import c2.a;
import z.C2262a;
import z.C2263b;

/* loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* renamed from: A, reason: collision with root package name */
    public float f5583A;

    /* renamed from: B, reason: collision with root package name */
    public float f5584B;

    /* renamed from: C, reason: collision with root package name */
    public float f5585C;

    /* renamed from: n, reason: collision with root package name */
    public final C2263b f5586n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5587o;

    /* renamed from: p, reason: collision with root package name */
    public Drawable f5588p;

    /* renamed from: q, reason: collision with root package name */
    public Drawable f5589q;

    /* renamed from: r, reason: collision with root package name */
    public float f5590r;

    /* renamed from: s, reason: collision with root package name */
    public float f5591s;

    /* renamed from: t, reason: collision with root package name */
    public float f5592t;

    /* renamed from: u, reason: collision with root package name */
    public Path f5593u;

    /* renamed from: v, reason: collision with root package name */
    public ViewOutlineProvider f5594v;

    /* renamed from: w, reason: collision with root package name */
    public RectF f5595w;

    /* renamed from: x, reason: collision with root package name */
    public final Drawable[] f5596x;

    /* renamed from: y, reason: collision with root package name */
    public LayerDrawable f5597y;

    /* renamed from: z, reason: collision with root package name */
    public float f5598z;

    public ImageFilterView(Context context) {
        super(context, null);
        this.f5586n = new C2263b();
        this.f5587o = true;
        this.f5588p = null;
        this.f5589q = null;
        this.f5590r = 0.0f;
        this.f5591s = 0.0f;
        this.f5592t = Float.NaN;
        this.f5596x = new Drawable[2];
        this.f5598z = Float.NaN;
        this.f5583A = Float.NaN;
        this.f5584B = Float.NaN;
        this.f5585C = Float.NaN;
    }

    private void setOverlay(boolean z5) {
        this.f5587o = z5;
    }

    public final void c() {
        float f6;
        float f7;
        float f8;
        float f9;
        if (Float.isNaN(this.f5598z) && Float.isNaN(this.f5583A) && Float.isNaN(this.f5584B) && Float.isNaN(this.f5585C)) {
            return;
        }
        float f10 = 0.0f;
        if (Float.isNaN(this.f5598z)) {
            f6 = 0.0f;
        } else {
            f6 = this.f5598z;
        }
        if (Float.isNaN(this.f5583A)) {
            f7 = 0.0f;
        } else {
            f7 = this.f5583A;
        }
        if (Float.isNaN(this.f5584B)) {
            f8 = 1.0f;
        } else {
            f8 = this.f5584B;
        }
        if (!Float.isNaN(this.f5585C)) {
            f10 = this.f5585C;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        if (intrinsicWidth * height < intrinsicHeight * width) {
            f9 = width / intrinsicWidth;
        } else {
            f9 = height / intrinsicHeight;
        }
        float f11 = f8 * f9;
        matrix.postScale(f11, f11);
        float f12 = intrinsicWidth * f11;
        float f13 = f11 * intrinsicHeight;
        matrix.postTranslate(((((width - f12) * f6) + width) - f12) * 0.5f, ((((height - f13) * f7) + height) - f13) * 0.5f);
        matrix.postRotate(f10, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final void d() {
        if (Float.isNaN(this.f5598z) && Float.isNaN(this.f5583A) && Float.isNaN(this.f5584B) && Float.isNaN(this.f5585C)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            c();
        }
    }

    public float getBrightness() {
        return this.f5586n.f25145d;
    }

    public float getContrast() {
        return this.f5586n.f25146f;
    }

    public float getCrossfade() {
        return this.f5590r;
    }

    public float getImagePanX() {
        return this.f5598z;
    }

    public float getImagePanY() {
        return this.f5583A;
    }

    public float getImageRotate() {
        return this.f5585C;
    }

    public float getImageZoom() {
        return this.f5584B;
    }

    public float getRound() {
        return this.f5592t;
    }

    public float getRoundPercent() {
        return this.f5591s;
    }

    public float getSaturation() {
        return this.f5586n.e;
    }

    public float getWarmth() {
        return this.f5586n.g;
    }

    @Override // android.view.View
    public final void layout(int i6, int i7, int i8, int i9) {
        super.layout(i6, i7, i8, i9);
        c();
    }

    public void setAltImageDrawable(Drawable drawable) {
        Drawable mutate = drawable.mutate();
        this.f5588p = mutate;
        Drawable drawable2 = this.f5589q;
        Drawable[] drawableArr = this.f5596x;
        drawableArr[0] = drawable2;
        drawableArr[1] = mutate;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f5597y = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f5590r);
    }

    public void setAltImageResource(int i6) {
        Drawable q5 = a.q(getContext(), i6);
        this.f5588p = q5;
        setAltImageDrawable(q5);
    }

    public void setBrightness(float f6) {
        C2263b c2263b = this.f5586n;
        c2263b.f25145d = f6;
        c2263b.a(this);
    }

    public void setContrast(float f6) {
        C2263b c2263b = this.f5586n;
        c2263b.f25146f = f6;
        c2263b.a(this);
    }

    public void setCrossfade(float f6) {
        this.f5590r = f6;
        if (this.f5596x != null) {
            if (!this.f5587o) {
                this.f5597y.getDrawable(0).setAlpha((int) ((1.0f - this.f5590r) * 255.0f));
            }
            this.f5597y.getDrawable(1).setAlpha((int) (this.f5590r * 255.0f));
            super.setImageDrawable(this.f5597y);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f5588p != null && drawable != null) {
            Drawable mutate = drawable.mutate();
            this.f5589q = mutate;
            Drawable[] drawableArr = this.f5596x;
            drawableArr[0] = mutate;
            drawableArr[1] = this.f5588p;
            LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
            this.f5597y = layerDrawable;
            super.setImageDrawable(layerDrawable);
            setCrossfade(this.f5590r);
            return;
        }
        super.setImageDrawable(drawable);
    }

    public void setImagePanX(float f6) {
        this.f5598z = f6;
        d();
    }

    public void setImagePanY(float f6) {
        this.f5583A = f6;
        d();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i6) {
        if (this.f5588p != null) {
            Drawable mutate = a.q(getContext(), i6).mutate();
            this.f5589q = mutate;
            Drawable[] drawableArr = this.f5596x;
            drawableArr[0] = mutate;
            drawableArr[1] = this.f5588p;
            LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
            this.f5597y = layerDrawable;
            super.setImageDrawable(layerDrawable);
            setCrossfade(this.f5590r);
            return;
        }
        super.setImageResource(i6);
    }

    public void setImageRotate(float f6) {
        this.f5585C = f6;
        d();
    }

    public void setImageZoom(float f6) {
        this.f5584B = f6;
        d();
    }

    public void setRound(float f6) {
        boolean z5;
        if (Float.isNaN(f6)) {
            this.f5592t = f6;
            float f7 = this.f5591s;
            this.f5591s = -1.0f;
            setRoundPercent(f7);
            return;
        }
        if (this.f5592t != f6) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f5592t = f6;
        if (f6 != 0.0f) {
            if (this.f5593u == null) {
                this.f5593u = new Path();
            }
            if (this.f5595w == null) {
                this.f5595w = new RectF();
            }
            if (this.f5594v == null) {
                C2262a c2262a = new C2262a(this, 1);
                this.f5594v = c2262a;
                setOutlineProvider(c2262a);
            }
            setClipToOutline(true);
            this.f5595w.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f5593u.reset();
            Path path = this.f5593u;
            RectF rectF = this.f5595w;
            float f8 = this.f5592t;
            path.addRoundRect(rectF, f8, f8, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z5) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f6) {
        boolean z5;
        if (this.f5591s != f6) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f5591s = f6;
        if (f6 != 0.0f) {
            if (this.f5593u == null) {
                this.f5593u = new Path();
            }
            if (this.f5595w == null) {
                this.f5595w = new RectF();
            }
            if (this.f5594v == null) {
                C2262a c2262a = new C2262a(this, 0);
                this.f5594v = c2262a;
                setOutlineProvider(c2262a);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f5591s) / 2.0f;
            this.f5595w.set(0.0f, 0.0f, width, height);
            this.f5593u.reset();
            this.f5593u.addRoundRect(this.f5595w, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z5) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f6) {
        C2263b c2263b = this.f5586n;
        c2263b.e = f6;
        c2263b.a(this);
    }

    public void setWarmth(float f6) {
        C2263b c2263b = this.f5586n;
        c2263b.g = f6;
        c2263b.a(this);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5586n = new C2263b();
        this.f5587o = true;
        this.f5588p = null;
        this.f5589q = null;
        this.f5590r = 0.0f;
        this.f5591s = 0.0f;
        this.f5592t = Float.NaN;
        this.f5596x = new Drawable[2];
        this.f5598z = Float.NaN;
        this.f5583A = Float.NaN;
        this.f5584B = Float.NaN;
        this.f5585C = Float.NaN;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.e);
            int indexCount = obtainStyledAttributes.getIndexCount();
            this.f5588p = obtainStyledAttributes.getDrawable(0);
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == 4) {
                    this.f5590r = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == 13) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 12) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 3) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 2) {
                    setBrightness(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 10) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 11) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 9) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f5587o));
                } else if (index == 5) {
                    setImagePanX(obtainStyledAttributes.getFloat(index, this.f5598z));
                } else if (index == 6) {
                    setImagePanY(obtainStyledAttributes.getFloat(index, this.f5583A));
                } else if (index == 7) {
                    setImageRotate(obtainStyledAttributes.getFloat(index, this.f5585C));
                } else if (index == 8) {
                    setImageZoom(obtainStyledAttributes.getFloat(index, this.f5584B));
                }
            }
            obtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f5589q = drawable;
            Drawable drawable2 = this.f5588p;
            Drawable[] drawableArr = this.f5596x;
            if (drawable2 != null && drawable != null) {
                Drawable mutate = getDrawable().mutate();
                this.f5589q = mutate;
                drawableArr[0] = mutate;
                drawableArr[1] = this.f5588p.mutate();
                LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
                this.f5597y = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.f5590r * 255.0f));
                if (!this.f5587o) {
                    this.f5597y.getDrawable(0).setAlpha((int) ((1.0f - this.f5590r) * 255.0f));
                }
                super.setImageDrawable(this.f5597y);
                return;
            }
            Drawable drawable3 = getDrawable();
            this.f5589q = drawable3;
            if (drawable3 != null) {
                Drawable mutate2 = drawable3.mutate();
                this.f5589q = mutate2;
                drawableArr[0] = mutate2;
            }
        }
    }
}
