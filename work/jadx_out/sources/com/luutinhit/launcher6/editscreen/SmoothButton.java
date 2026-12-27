package com.luutinhit.launcher6.editscreen;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.view.ViewPropertyAnimator;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.g;
import m.P;
import w3.f0;

/* loaded from: classes.dex */
public class SmoothButton extends P {

    /* renamed from: q, reason: collision with root package name */
    public float f18191q;

    /* renamed from: r, reason: collision with root package name */
    public int f18192r;

    /* renamed from: s, reason: collision with root package name */
    public final Paint f18193s;

    /* renamed from: t, reason: collision with root package name */
    public Path f18194t;

    /* renamed from: u, reason: collision with root package name */
    public float f18195u;

    /* renamed from: v, reason: collision with root package name */
    public float f18196v;

    public SmoothButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f18191q = 0.0f;
        this.f18192r = -16745729;
        Paint paint = new Paint(1);
        this.f18193s = paint;
        this.f18194t = new Path();
        this.f18195u = 0.0f;
        this.f18196v = 0.0f;
        paint.setStyle(Paint.Style.FILL);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20295B);
            this.f18192r = obtainStyledAttributes.getColor(0, i.l(context, R.color.white_transparent));
            this.f18191q = obtainStyledAttributes.getDimension(1, 0.0f);
            obtainStyledAttributes.recycle();
        }
        paint.setColor(this.f18192r);
        setGravity(17);
        setClickable(true);
        setFocusable(true);
    }

    public final void h() {
        float f6 = this.f18195u;
        if (f6 > 0.0f) {
            float f7 = this.f18196v;
            if (f7 > 0.0f) {
                float f8 = this.f18191q;
                if (f8 <= 0.0f) {
                    f8 = Math.min(f6, f7) / 2.0f;
                }
                float f9 = f8;
                this.f18194t = f0.c(this.f18195u, this.f18196v, f9, f9, f9, f9);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Path path;
        if (this.f18195u > 0.0f && this.f18196v > 0.0f && (path = this.f18194t) != null) {
            canvas.drawPath(path, this.f18193s);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        this.f18195u = i6;
        this.f18196v = i7;
        h();
    }

    public void setButtonBackgroundColor(int i6) {
        if (this.f18192r != i6) {
            this.f18192r = i6;
            this.f18193s.setColor(i6);
            invalidate();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z5) {
        float f6;
        super.setEnabled(z5);
        if (z5) {
            f6 = 1.0f;
        } else {
            f6 = 0.5f;
        }
        setAlpha(f6);
    }

    @Override // android.view.View
    public void setPressed(boolean z5) {
        float f6;
        long j6;
        super.setPressed(z5);
        if (isEnabled()) {
            ViewPropertyAnimator animate = animate();
            if (z5) {
                f6 = 0.5f;
            } else {
                f6 = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f6);
            if (z5) {
                j6 = 100;
            } else {
                j6 = 200;
            }
            alpha.setDuration(j6).start();
        }
    }

    public void setRoundRadius(float f6) {
        if (this.f18191q != f6) {
            this.f18191q = f6;
            h();
            invalidate();
        }
    }
}
