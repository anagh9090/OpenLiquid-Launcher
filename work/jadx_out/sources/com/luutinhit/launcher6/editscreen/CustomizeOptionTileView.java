package com.luutinhit.launcher6.editscreen;

import D3.k;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.ioslauncher.j;
import w3.m0;

/* loaded from: classes.dex */
public class CustomizeOptionTileView extends View {

    /* renamed from: G, reason: collision with root package name */
    public static final PathInterpolator f18082G = new PathInterpolator(0.22f, 1.0f, 0.36f, 1.0f);

    /* renamed from: A, reason: collision with root package name */
    public Path f18083A;

    /* renamed from: B, reason: collision with root package name */
    public float f18084B;

    /* renamed from: C, reason: collision with root package name */
    public Path f18085C;

    /* renamed from: D, reason: collision with root package name */
    public float f18086D;

    /* renamed from: E, reason: collision with root package name */
    public float f18087E;

    /* renamed from: F, reason: collision with root package name */
    public ValueAnimator f18088F;

    /* renamed from: k, reason: collision with root package name */
    public final Paint f18089k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f18090l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f18091m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint.FontMetrics f18092n;

    /* renamed from: o, reason: collision with root package name */
    public final RectF f18093o;

    /* renamed from: p, reason: collision with root package name */
    public int f18094p;

    /* renamed from: q, reason: collision with root package name */
    public final int f18095q;

    /* renamed from: r, reason: collision with root package name */
    public final int f18096r;

    /* renamed from: s, reason: collision with root package name */
    public Bitmap f18097s;

    /* renamed from: t, reason: collision with root package name */
    public String f18098t;

    /* renamed from: u, reason: collision with root package name */
    public float f18099u;

    /* renamed from: v, reason: collision with root package name */
    public final int f18100v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f18101w;

    /* renamed from: x, reason: collision with root package name */
    public int f18102x;

    /* renamed from: y, reason: collision with root package name */
    public int f18103y;

    /* renamed from: z, reason: collision with root package name */
    public float f18104z;

    public CustomizeOptionTileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f18089k = new Paint(1);
        this.f18090l = new Paint(3);
        Paint paint = new Paint(129);
        this.f18091m = paint;
        Paint.FontMetrics fontMetrics = new Paint.FontMetrics();
        this.f18092n = fontMetrics;
        this.f18093o = new RectF();
        this.f18098t = "";
        this.f18099u = 0.0f;
        this.f18100v = 0;
        this.f18101w = false;
        this.f18102x = -1;
        this.f18103y = 0;
        this.f18084B = -1.0f;
        this.f18086D = -1.0f;
        this.f18087E = 1.0f;
        setClickable(true);
        setFocusable(true);
        this.f18094p = getResources().getDimensionPixelSize(R.dimen.app_icon_size);
        this.f18095q = getResources().getDimensionPixelSize(R.dimen.customize_sheet_ring_padding);
        this.f18096r = getResources().getDimensionPixelSize(R.dimen.customize_sheet_label_margin_top);
        this.f18104z = Math.max(2.0f, getResources().getDimensionPixelSize(R.dimen.customize_sheet_ring_stroke));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(getResources().getDimension(R.dimen.customize_sheet_label_text_size));
        paint.setColor(-1);
        Typeface a6 = m0.a(context, "fonts/TextMedium.otf");
        if (a6 != null) {
            paint.setTypeface(a6);
        }
        paint.getFontMetrics(fontMetrics);
        this.f18100v = Math.max(1, (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent));
    }

    public final void a(boolean z5, int i6, int i7, float f6, int i8, boolean z6) {
        this.f18101w = z5;
        this.f18102x = i6;
        this.f18103y = i7;
        if (this.f18104z != f6) {
            this.f18104z = f6;
            this.f18083A = null;
            this.f18084B = -1.0f;
        }
        this.f18091m.setColor(i8);
        setSelected(z5);
        if (z6 && z5) {
            ValueAnimator valueAnimator = this.f18088F;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f18088F = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.92f, 1.0f);
            ofFloat.setDuration(236L);
            ofFloat.setInterpolator(f18082G);
            ofFloat.addUpdateListener(new k(9, this));
            this.f18088F = ofFloat;
            ofFloat.start();
        } else if (!z5) {
            ValueAnimator valueAnimator2 = this.f18088F;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.f18088F = null;
            }
            this.f18087E = 1.0f;
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.f18088F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f18088F = null;
        }
        this.f18087E = 1.0f;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z5;
        int width = getWidth();
        if (width > 0) {
            float f6 = width * 0.5f;
            float paddingTop = getPaddingTop();
            float f7 = this.f18094p;
            int i6 = this.f18095q;
            float f8 = (i6 * 2.0f) + f7;
            float f9 = f8 * 0.5f;
            float f10 = f6 - f9;
            float f11 = f9 + paddingTop;
            int i7 = 0;
            if (Math.abs(this.f18087E - 1.0f) > 0.001f) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                i7 = canvas.save();
                float f12 = this.f18087E;
                canvas.scale(f12, f12, f6, f11);
            }
            boolean z6 = this.f18101w;
            Paint paint = this.f18089k;
            if (z6) {
                float f13 = f8 - this.f18104z;
                if (f13 > 0.0f) {
                    if (this.f18083A == null || this.f18084B != f13) {
                        this.f18083A = j.e(f13, f13);
                        this.f18084B = f13;
                    }
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(this.f18104z);
                    paint.setColor(this.f18102x);
                    int save = canvas.save();
                    float f14 = this.f18104z;
                    canvas.translate((f14 * 0.5f) + f10, (f14 * 0.5f) + paddingTop);
                    canvas.drawPath(this.f18083A, paint);
                    canvas.restoreToCount(save);
                }
            } else if (Color.alpha(this.f18103y) > 0 && f8 > 0.0f) {
                if (this.f18085C == null || this.f18086D != f8) {
                    this.f18085C = j.e(f8, f8);
                    this.f18086D = f8;
                }
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(this.f18103y);
                int save2 = canvas.save();
                canvas.translate(f10, paddingTop);
                canvas.drawPath(this.f18085C, paint);
                canvas.restoreToCount(save2);
            }
            Bitmap bitmap = this.f18097s;
            if (bitmap != null && !bitmap.isRecycled()) {
                float f15 = f10 + i6;
                float f16 = i6 + paddingTop;
                RectF rectF = this.f18093o;
                int i8 = this.f18094p;
                rectF.set(f15, f16, i8 + f15, i8 + f16);
                canvas.drawBitmap(this.f18097s, (Rect) null, rectF, this.f18090l);
            }
            if (z5) {
                canvas.restoreToCount(i7);
            }
            if (!this.f18098t.isEmpty()) {
                canvas.drawText(this.f18098t, f6, ((paddingTop + f8) + this.f18096r) - this.f18092n.ascent, this.f18091m);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8 = (this.f18095q * 2) + this.f18094p;
        setMeasuredDimension(View.resolveSize(getPaddingRight() + getPaddingLeft() + Math.max(i8, (int) Math.ceil(this.f18099u)), i6), View.resolveSize(getPaddingBottom() + getPaddingTop() + i8 + this.f18096r + this.f18100v, i7));
    }

    public void setDemoBitmap(Bitmap bitmap) {
        this.f18097s = bitmap;
        invalidate();
    }

    public void setIconColorFilter(ColorFilter colorFilter) {
        this.f18090l.setColorFilter(colorFilter);
        invalidate();
    }

    public void setIconSizePx(int i6) {
        if (i6 > 0 && this.f18094p != i6) {
            this.f18094p = i6;
            this.f18083A = null;
            this.f18084B = -1.0f;
            this.f18085C = null;
            this.f18086D = -1.0f;
            requestLayout();
            invalidate();
        }
    }

    public void setLabel(CharSequence charSequence) {
        String str;
        float measureText;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = "";
        }
        if (this.f18098t.equals(str)) {
            return;
        }
        this.f18098t = str;
        setContentDescription(str);
        if (str.isEmpty()) {
            measureText = 0.0f;
        } else {
            measureText = this.f18091m.measureText(str);
        }
        this.f18099u = measureText;
        requestLayout();
        invalidate();
    }
}
