package com.luutinhit.launcher6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class D extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f16668a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f16669b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f16670c;

    public D(Drawable drawable) {
        this.f16668a = drawable;
        Rect rect = new Rect();
        this.f16669b = rect;
        Rect rect2 = new Rect();
        this.f16670c = rect2;
        drawable.getPadding(rect2);
        rect.left = -rect2.left;
        rect2.left = 0;
        rect.top = -rect2.top;
        rect2.top = 0;
        rect.right = rect2.right;
        rect2.right = 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f16668a.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f16668a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        rect.set(this.f16670c);
        if ((rect.bottom | rect.left | rect.top | rect.right) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int i6 = rect.left;
        Rect rect2 = this.f16669b;
        this.f16668a.setBounds(i6 + rect2.left, rect.top + rect2.top, rect.right + rect2.right, rect.bottom + rect2.bottom);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        this.f16668a.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f16668a.setColorFilter(colorFilter);
    }
}
