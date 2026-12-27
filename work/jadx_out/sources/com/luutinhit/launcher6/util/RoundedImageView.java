package com.luutinhit.launcher6.util;

import B2.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatImageView;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcherios.g;
import w3.A;
import w3.f0;

/* loaded from: classes.dex */
public class RoundedImageView extends AppCompatImageView {

    /* renamed from: n, reason: collision with root package name */
    public float f19296n;

    /* renamed from: o, reason: collision with root package name */
    public final c f19297o;

    /* renamed from: p, reason: collision with root package name */
    public final Path f19298p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f19299q;

    /* renamed from: r, reason: collision with root package name */
    public A f19300r;

    public RoundedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f19296n = -1.0f;
        c cVar = new c(11, this);
        this.f19297o = cVar;
        this.f19298p = new Path();
        this.f19299q = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20325x, 0, 0);
            this.f19296n = obtainStyledAttributes.getDimensionPixelSize(0, -1);
            obtainStyledAttributes.recycle();
        }
        setOutlineProvider(cVar);
        setClipToOutline(true);
    }

    public final void c(int i6, int i7) {
        Path path = this.f19298p;
        path.reset();
        if (i6 > 0 && i7 > 0) {
            float f6 = this.f19296n;
            if (f6 <= 0.0f) {
                f6 = C1555b0.h(getContext());
            }
            float f7 = f6;
            path.set(f0.c(i6, i7, f7, f7, f7, f7));
            A a6 = this.f19300r;
            if (a6 != null) {
                a6.b(f7, f7, f7, f7, i6, i7);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        A a6;
        ViewParent parent = getParent();
        if ((parent instanceof LiquidGlassView) && ((LiquidGlassView) parent).B()) {
            try {
                super.draw(canvas);
                return;
            } catch (RuntimeException unused) {
                return;
            }
        }
        canvas.clipPath(this.f19298p);
        try {
            super.draw(canvas);
        } catch (RuntimeException unused2) {
        }
        if (this.f19299q && (a6 = this.f19300r) != null) {
            a6.a(canvas);
        }
    }

    public float getCornerRadius() {
        return this.f19296n;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        c(i6, i7);
        if (getClipToOutline()) {
            setOutlineProvider(this.f19297o);
        }
    }

    public void setCornerRadius(float f6) {
        if (this.f19296n != f6) {
            this.f19296n = f6;
            if (getWidth() > 0 && getHeight() > 0) {
                c(getWidth(), getHeight());
            }
            invalidateOutline();
            invalidate();
        }
    }

    public void setGlassEdgeEnabled(boolean z5) {
        if (this.f19299q == z5) {
            return;
        }
        this.f19299q = z5;
        if (z5) {
            if (this.f19300r == null) {
                this.f19300r = new A(getContext());
            }
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                float f6 = this.f19296n;
                if (f6 <= 0.0f) {
                    f6 = C1555b0.h(getContext());
                }
                float f7 = f6;
                this.f19300r.b(f7, f7, f7, f7, width, height);
            }
        }
        invalidate();
    }
}
