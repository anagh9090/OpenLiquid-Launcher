package w3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.luutinhit.launcher6.core.LiquidGlassView;

/* renamed from: w3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2187i extends LiquidGlassView {

    /* renamed from: P0, reason: collision with root package name */
    public final Rect f24773P0;

    /* renamed from: Q0, reason: collision with root package name */
    public final Rect f24774Q0;

    /* renamed from: R0, reason: collision with root package name */
    public final Paint f24775R0;

    /* renamed from: S0, reason: collision with root package name */
    public Drawable f24776S0;

    /* renamed from: T0, reason: collision with root package name */
    public ColorFilter f24777T0;
    public Bitmap U0;

    /* renamed from: V0, reason: collision with root package name */
    public View f24778V0;

    /* renamed from: W0, reason: collision with root package name */
    public int f24779W0;

    /* renamed from: X0, reason: collision with root package name */
    public int f24780X0;

    /* renamed from: Y0, reason: collision with root package name */
    public boolean f24781Y0;

    public C2187i(Context context) {
        super(context, null);
        this.f24773P0 = new Rect();
        this.f24774Q0 = new Rect();
        this.f24775R0 = new Paint(3);
        this.f24779W0 = 0;
        this.f24780X0 = 0;
        this.f24781Y0 = false;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(false);
        setFocusable(false);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final boolean E() {
        return this.f24781Y0;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Bitmap bitmap;
        super.dispatchDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            Rect rect = this.f24773P0;
            rect.set(0, 0, width, height);
            if (this.f24779W0 != 0 && B()) {
                M.k(canvas, rect, this.f24779W0);
            }
            Drawable drawable = this.f24776S0;
            Paint paint = this.f24775R0;
            if (drawable != null) {
                if (drawable instanceof BitmapDrawable) {
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                    if (this.f24777T0 != null && (bitmap = bitmapDrawable.getBitmap()) != null && !bitmap.isRecycled()) {
                        paint.setColorFilter(this.f24777T0);
                        canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
                        paint.setColorFilter(null);
                        return;
                    }
                }
                Rect bounds = this.f24776S0.getBounds();
                Rect rect2 = this.f24774Q0;
                rect2.set(bounds);
                this.f24776S0.setBounds(0, 0, width, height);
                this.f24776S0.draw(canvas);
                this.f24776S0.setBounds(rect2);
                return;
            }
            Bitmap bitmap2 = this.U0;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                paint.setColorFilter(this.f24777T0);
                canvas.drawBitmap(this.U0, (Rect) null, rect, paint);
                paint.setColorFilter(null);
                G.k(canvas, rect, 255, this.f24780X0);
                return;
            }
            View view = this.f24778V0;
            if (view != null && view.getWidth() > 0 && this.f24778V0.getHeight() > 0) {
                float alpha = this.f24778V0.getAlpha();
                if (alpha != 1.0f) {
                    this.f24778V0.setAlpha(1.0f);
                }
                int save = canvas.save();
                try {
                    canvas.scale(width / this.f24778V0.getWidth(), height / this.f24778V0.getHeight());
                    this.f24778V0.draw(canvas);
                } finally {
                    canvas.restoreToCount(save);
                    if (alpha != 1.0f) {
                        this.f24778V0.setAlpha(alpha);
                    }
                }
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final boolean getDefaultGlassEnabled() {
        return false;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i0(Bitmap bitmap, ColorMatrixColorFilter colorMatrixColorFilter, int i6, int i7) {
        this.f24776S0 = null;
        this.f24777T0 = colorMatrixColorFilter;
        this.U0 = bitmap;
        this.f24778V0 = null;
        this.f24779W0 = i6;
        this.f24780X0 = i7;
        invalidate();
    }

    public final void j0(Drawable drawable, ColorFilter colorFilter, int i6) {
        boolean z5;
        if (this.f24776S0 == drawable && this.f24777T0 == colorFilter && this.f24779W0 == i6 && this.U0 == null && this.f24778V0 == null) {
            z5 = false;
        } else {
            z5 = true;
        }
        this.f24776S0 = drawable;
        this.f24777T0 = colorFilter;
        this.U0 = null;
        this.f24778V0 = null;
        this.f24779W0 = i6;
        this.f24780X0 = 0;
        if (z5) {
            invalidate();
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        this.f24773P0.set(0, 0, i6, i7);
    }
}
