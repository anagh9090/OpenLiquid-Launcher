package com.luutinhit.launcher6.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes.dex */
public class WidgetImageView extends View {

    /* renamed from: k, reason: collision with root package name */
    public final Paint f19401k;

    /* renamed from: l, reason: collision with root package name */
    public final RectF f19402l;

    /* renamed from: m, reason: collision with root package name */
    public Bitmap f19403m;

    public WidgetImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19401k = new Paint(3);
        this.f19402l = new RectF();
    }

    public final void a() {
        this.f19403m.getWidth();
        this.f19403m.getHeight();
        getWidth();
        getHeight();
        int width = this.f19403m.getWidth();
        int width2 = getWidth();
        RectF rectF = this.f19402l;
        if (width > width2) {
            rectF.set(0.0f, 0.0f, getWidth(), (getWidth() / this.f19403m.getWidth()) * this.f19403m.getHeight());
        } else {
            if (this.f19403m.getHeight() > getHeight()) {
                rectF.set(0.0f, 0.0f, (getHeight() / this.f19403m.getHeight()) * this.f19403m.getWidth(), getHeight());
                return;
            }
            float width3 = getWidth() / this.f19403m.getWidth();
            float height = getHeight() / this.f19403m.getHeight();
            rectF.set(0.0f, 0.0f, Math.min(width3, height) * this.f19403m.getWidth(), Math.min(width3, height) * this.f19403m.getHeight());
        }
    }

    public Bitmap getBitmap() {
        return this.f19403m;
    }

    public Rect getBitmapBounds() {
        a();
        Rect rect = new Rect(0, 0, this.f19403m.getWidth(), this.f19403m.getHeight());
        this.f19402l.round(rect);
        return rect;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f19403m != null) {
            a();
            canvas.drawBitmap(this.f19403m, (Rect) null, this.f19402l, this.f19401k);
        }
    }

    public void setBitmap(Bitmap bitmap) {
        this.f19403m = bitmap;
        invalidate();
    }
}
