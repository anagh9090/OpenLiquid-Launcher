package I2;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public abstract class w extends FrameLayout {

    /* renamed from: k, reason: collision with root package name */
    public Drawable f1662k;

    /* renamed from: l, reason: collision with root package name */
    public Rect f1663l;

    /* renamed from: m, reason: collision with root package name */
    public Rect f1664m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f1665n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f1666o;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f1663l != null && this.f1662k != null) {
            int save = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            boolean z5 = this.f1665n;
            Rect rect = this.f1664m;
            if (z5) {
                rect.set(0, 0, width, this.f1663l.top);
                this.f1662k.setBounds(rect);
                this.f1662k.draw(canvas);
            }
            if (this.f1666o) {
                rect.set(0, height - this.f1663l.bottom, width, height);
                this.f1662k.setBounds(rect);
                this.f1662k.draw(canvas);
            }
            Rect rect2 = this.f1663l;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f1662k.setBounds(rect);
            this.f1662k.draw(canvas);
            Rect rect3 = this.f1663l;
            rect.set(width - rect3.right, rect3.top, width, height - rect3.bottom);
            this.f1662k.setBounds(rect);
            this.f1662k.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f1662k;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f1662k;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z5) {
        this.f1666o = z5;
    }

    public void setDrawTopInsetForeground(boolean z5) {
        this.f1665n = z5;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f1662k = drawable;
    }
}
