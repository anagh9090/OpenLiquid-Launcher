package com.luutinhit.launcher6.util;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.luutinhit.launcher6.Launcher;
import t3.RunnableC2132b;

/* loaded from: classes.dex */
public class DeleteCircleView extends View {

    /* renamed from: r, reason: collision with root package name */
    public static Paint f19236r;

    /* renamed from: s, reason: collision with root package name */
    public static Paint f19237s;

    /* renamed from: t, reason: collision with root package name */
    public static Paint f19238t;

    /* renamed from: k, reason: collision with root package name */
    public final int[] f19239k;

    /* renamed from: l, reason: collision with root package name */
    public final float[] f19240l;

    /* renamed from: m, reason: collision with root package name */
    public float f19241m;

    /* renamed from: n, reason: collision with root package name */
    public float f19242n;

    /* renamed from: o, reason: collision with root package name */
    public float f19243o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f19244p;

    /* renamed from: q, reason: collision with root package name */
    public final int f19245q;

    public DeleteCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int i6;
        int i7;
        this.f19239k = new int[]{0, -1, 0, -1, 0};
        this.f19240l = new float[]{0.0f, 0.125f, 0.5f, 0.625f, 1.0f};
        this.f19245q = ((Launcher) context).mDeviceProfile.f17771B;
        setClipToOutline(false);
        setScaleX(0.0f);
        setScaleY(0.0f);
        if (f19236r == null) {
            this.f19244p = Launcher.isUseLiquidGlass;
            Paint paint = new Paint(1);
            f19236r = paint;
            paint.setStyle(Paint.Style.FILL);
            Paint paint2 = f19236r;
            if (this.f19244p) {
                i6 = -2134061876;
            } else {
                i6 = -288568116;
            }
            paint2.setColor(i6);
            Paint paint3 = new Paint(1);
            f19237s = paint3;
            paint3.setStyle(Paint.Style.FILL_AND_STROKE);
            f19237s.setStrokeCap(Paint.Cap.ROUND);
            Paint paint4 = f19237s;
            if (this.f19244p) {
                i7 = -285212673;
            } else {
                i7 = -301989888;
            }
            paint4.setColor(i7);
            Paint paint5 = new Paint(1);
            f19238t = paint5;
            paint5.setStyle(Paint.Style.STROKE);
            return;
        }
        this.f19244p = Launcher.isUseLiquidGlass;
    }

    public final void b(int i6, boolean z5) {
        float f6;
        float f7 = 0.0f;
        if (z5) {
            if (getVisibility() != i6) {
                if (i6 == 0) {
                    setEnabled(true);
                    super.setVisibility(0);
                    animate().cancel();
                    animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L).setInterpolator(new PathInterpolator(0.02f, 0.11f, 0.13f, 1.0f)).start();
                    return;
                }
                if (i6 == 4 || i6 == 8) {
                    animate().cancel();
                    animate().scaleX(0.0f).scaleY(0.0f).setDuration(300L).setInterpolator(new PathInterpolator(0.02f, 0.11f, 0.13f, 1.0f)).withEndAction(new RunnableC2132b(1, this)).start();
                    return;
                }
                return;
            }
            return;
        }
        animate().cancel();
        if (i6 == 0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        setScaleX(f6);
        if (i6 == 0) {
            f7 = 1.0f;
        }
        setScaleY(f7);
        setVisibility(i6);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f19241m, this.f19242n, this.f19243o, f19236r);
        if (this.f19244p) {
            canvas.drawCircle(this.f19241m, this.f19242n, this.f19243o - (f19238t.getStrokeWidth() / 2.0f), f19238t);
        }
        float f6 = this.f19243o * 0.4f;
        float f7 = this.f19241m;
        float f8 = this.f19242n;
        canvas.drawLine(f7 - f6, f8, f7 + f6, f8, f19237s);
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8 = this.f19245q;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
        setMeasuredDimension(i8, i8);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        this.f19241m = i6 / 2.0f;
        this.f19242n = i7 / 2.0f;
        this.f19243o = Math.min(i6, i7) * 0.45f;
        f19238t.setStrokeWidth(2.0f);
        f19237s.setStrokeWidth(this.f19243o / 5.0f);
        f19238t.setShader(new SweepGradient(this.f19241m, this.f19242n, this.f19239k, this.f19240l));
    }
}
