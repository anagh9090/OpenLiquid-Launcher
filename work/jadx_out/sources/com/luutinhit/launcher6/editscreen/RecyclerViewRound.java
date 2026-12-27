package com.luutinhit.launcher6.editscreen;

import B2.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcherios.g;
import w3.f0;

/* loaded from: classes.dex */
public class RecyclerViewRound extends RecyclerView {
    public float U0;

    /* renamed from: V0, reason: collision with root package name */
    public float f18142V0;

    /* renamed from: W0, reason: collision with root package name */
    public float f18143W0;

    /* renamed from: X0, reason: collision with root package name */
    public float f18144X0;

    /* renamed from: Y0, reason: collision with root package name */
    public float f18145Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public final Paint f18146Z0;

    /* renamed from: a1, reason: collision with root package name */
    public final RectF f18147a1;

    /* renamed from: b1, reason: collision with root package name */
    public float f18148b1;

    /* renamed from: c1, reason: collision with root package name */
    public float f18149c1;

    /* renamed from: d1, reason: collision with root package name */
    public final boolean f18150d1;

    /* renamed from: e1, reason: collision with root package name */
    public final boolean f18151e1;

    /* renamed from: f1, reason: collision with root package name */
    public final boolean f18152f1;

    /* renamed from: g1, reason: collision with root package name */
    public final boolean f18153g1;
    public final boolean h1;

    /* renamed from: i1, reason: collision with root package name */
    public final Path f18154i1;
    public boolean j1;

    /* renamed from: k1, reason: collision with root package name */
    public boolean f18155k1;

    public RecyclerViewRound(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.U0 = 400.0f;
        this.f18142V0 = 400.0f;
        this.f18143W0 = -1.0f;
        this.f18144X0 = 0.0f;
        this.f18145Y0 = 0.0f;
        this.f18147a1 = new RectF();
        this.f18148b1 = 0.0f;
        this.f18149c1 = 0.0f;
        this.f18150d1 = true;
        this.f18151e1 = true;
        this.f18152f1 = false;
        this.f18153g1 = false;
        this.h1 = true;
        this.f18154i1 = new Path();
        c cVar = new c(9, this);
        this.j1 = true;
        this.f18155k1 = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20324w);
            this.f18143W0 = obtainStyledAttributes.getDimensionPixelSize(5, -1);
            obtainStyledAttributes.getBoolean(2, false);
            this.h1 = obtainStyledAttributes.getBoolean(1, false);
            this.f18150d1 = obtainStyledAttributes.getBoolean(6, true);
            this.f18151e1 = obtainStyledAttributes.getBoolean(7, true);
            this.f18152f1 = obtainStyledAttributes.getBoolean(3, true);
            this.f18153g1 = obtainStyledAttributes.getBoolean(4, true);
            if (obtainStyledAttributes.hasValue(0)) {
                setBackgroundColor(obtainStyledAttributes.getColor(0, -2565928));
            }
            obtainStyledAttributes.recycle();
        }
        setWillNotDraw(false);
        setOutlineProvider(cVar);
        setClipToOutline(true);
        Paint paint = new Paint(1);
        this.f18146Z0 = paint;
        paint.setColor(1062228048);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        if (!this.f18155k1) {
            ViewParent parent = getParent();
            if ((parent instanceof LiquidGlassView) && ((LiquidGlassView) parent).B()) {
                this.j1 = false;
            } else {
                this.j1 = true;
            }
            this.f18155k1 = true;
        }
        if (this.j1) {
            canvas.clipPath(this.f18154i1);
        }
        super.draw(canvas);
    }

    public float getRectHeight() {
        return this.f18142V0;
    }

    public float getRectWidth() {
        return this.U0;
    }

    public float getRoundRadius() {
        return this.f18143W0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f18155k1 = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f18155k1 = false;
        super.onDetachedFromWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.h1) {
            canvas.save();
            canvas.translate(this.f18144X0 - (this.U0 / 2.0f), this.f18145Y0 - (this.f18142V0 / 2.0f));
            canvas.translate((this.U0 / 2.0f) - (this.f18148b1 / 2.0f), this.f18149c1 * 2.0f);
            RectF rectF = this.f18147a1;
            float f6 = this.f18149c1;
            canvas.drawRoundRect(rectF, f6, f6, this.f18146Z0);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        float f6 = i6;
        this.U0 = f6;
        float f7 = i7;
        this.f18142V0 = f7;
        this.f18144X0 = f6 / 2.0f;
        this.f18145Y0 = f7 / 2.0f;
        float f8 = f6 / 10.0f;
        this.f18148b1 = f8;
        float f9 = f8 / 8.0f;
        this.f18149c1 = f9;
        this.f18147a1.set(0.0f, 0.0f, f8, f9);
        x0();
    }

    public void setDarkModeBackgroundColor(int i6) {
        setBackgroundColor(i6);
    }

    public void setIsSquare(boolean z5) {
    }

    public void setRectHeight(float f6) {
        if (this.f18142V0 != f6) {
            this.f18142V0 = f6;
            x0();
            invalidate();
        }
    }

    public void setRectWidth(float f6) {
        if (this.U0 != f6) {
            this.U0 = f6;
            x0();
            invalidate();
        }
    }

    public void setRoundRadius(float f6) {
        if (this.f18143W0 != f6) {
            this.f18143W0 = f6;
            x0();
            invalidateOutline();
            invalidate();
        }
    }

    public final void x0() {
        float f6;
        float f7;
        float f8;
        float f9;
        Path path = this.f18154i1;
        path.reset();
        if (this.U0 > 0.0f && this.f18142V0 > 0.0f) {
            float f10 = this.f18143W0;
            if (f10 <= 0.0f) {
                f10 = C1555b0.h(getContext());
            }
            float f11 = this.U0;
            float f12 = this.f18142V0;
            if (this.f18150d1) {
                f6 = f10;
            } else {
                f6 = 0.0f;
            }
            if (this.f18151e1) {
                f7 = f10;
            } else {
                f7 = 0.0f;
            }
            if (this.f18153g1) {
                f8 = f10;
            } else {
                f8 = 0.0f;
            }
            if (this.f18152f1) {
                f9 = f10;
            } else {
                f9 = 0.0f;
            }
            path.set(f0.c(f11, f12, f6, f7, f8, f9));
        }
    }
}
