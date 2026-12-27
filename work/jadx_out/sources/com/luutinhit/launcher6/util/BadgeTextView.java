package com.luutinhit.launcher6.util;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.animation.PathInterpolator;
import com.luutinhit.launcher6.S1;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.g;
import w3.C2188j;

/* loaded from: classes.dex */
public class BadgeTextView extends TextViewCustomFont {

    /* renamed from: q */
    public final Paint f19200q;

    /* renamed from: r */
    public final int f19201r;

    /* renamed from: s */
    public final int f19202s;

    /* renamed from: t */
    public float f19203t;

    /* renamed from: u */
    public float f19204u;

    /* renamed from: v */
    public final RectF f19205v;

    public BadgeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h(attributeSet);
        this.f19205v = new RectF();
        setGravity(17);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20305b);
        this.f19201r = obtainStyledAttributes.getColor(1, -65536);
        this.f19202s = obtainStyledAttributes.getColor(0, -1);
        obtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f19200q = paint;
        paint.setAntiAlias(true);
        this.f19200q.setStyle(Paint.Style.FILL);
        this.f19200q.setTextAlign(Paint.Align.CENTER);
        this.f19200q.setTypeface(getTypeface());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int length;
        CharSequence text = getText();
        if (text == null || (length = text.length()) == 0) {
            return;
        }
        if (length == 1) {
            this.f19200q.setColor(this.f19201r);
            float f6 = this.f19203t / 2.0f;
            float f7 = this.f19204u;
            canvas.drawCircle(f6, f7 / 2.0f, f7 / 2.0f, this.f19200q);
            this.f19200q.setColor(this.f19202s);
            this.f19200q.setTextSize((this.f19204u * 2.0f) / 3.0f);
            canvas.drawText(text, 0, length, this.f19203t / 2.0f, (float) (this.f19204u * 0.73d), this.f19200q);
            return;
        }
        this.f19200q.setColor(this.f19201r);
        RectF rectF = this.f19205v;
        rectF.set(0.0f, 0.0f, this.f19203t, this.f19204u);
        float f8 = this.f19204u;
        canvas.drawRoundRect(rectF, f8, f8, this.f19200q);
        this.f19200q.setColor(this.f19202s);
        this.f19200q.setTextSize((this.f19204u * 2.0f) / 3.0f);
        canvas.drawText(text, 0, length, this.f19203t / 2.0f, (float) (this.f19204u * 0.73d), this.f19200q);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        this.f19203t = i6;
        this.f19204u = i7;
    }

    public final void r(int i6, boolean z5) {
        if (i6 > 0 && i6 <= 99) {
            setText(String.valueOf(i6));
            setVisibility(0);
        } else if (i6 > 99) {
            setText("99+");
            setVisibility(0);
        } else {
            setText("0");
            if (z5) {
                setVisibility(8);
            } else {
                setVisibility(0);
            }
        }
        invalidate();
    }

    public void setBadgeCount(String str) {
        int i6;
        try {
            i6 = Integer.parseInt(str);
        } catch (Exception e) {
            e.getMessage();
            i6 = -1;
        }
        if (i6 != -1) {
            r(i6, false);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        if (getVisibility() != i6) {
            if (i6 == 0) {
                setEnabled(true);
                ObjectAnimator c6 = S1.c(this, PropertyValuesHolder.ofFloat("scaleX", 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f));
                c6.setDuration(300L);
                c6.addListener(new C2188j(this, 0));
                if (f3.f18258k) {
                    c6.setInterpolator(new PathInterpolator(0.02f, 0.11f, 0.13f, 1.0f));
                }
                c6.start();
                return;
            }
            if (i6 == 4 || i6 == 8) {
                ObjectAnimator c7 = S1.c(this, PropertyValuesHolder.ofFloat("scaleX", 0.0f), PropertyValuesHolder.ofFloat("scaleY", 0.0f));
                c7.setDuration(300L);
                c7.addListener(new C2188j(this, 1));
                if (f3.f18258k) {
                    c7.setInterpolator(new PathInterpolator(0.02f, 0.11f, 0.13f, 1.0f));
                }
                c7.start();
            }
        }
    }

    public void setBadgeCount(int i6) {
        r(i6, true);
    }
}
