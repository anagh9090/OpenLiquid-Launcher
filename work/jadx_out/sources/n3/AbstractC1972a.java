package n3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.core.LiquidGlassView;

/* renamed from: n3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1972a extends LiquidGlassView {

    /* renamed from: P0, reason: collision with root package name */
    public float f23126P0;

    /* renamed from: Q0, reason: collision with root package name */
    public float f23127Q0;

    /* renamed from: R0, reason: collision with root package name */
    public float f23128R0;

    /* renamed from: S0, reason: collision with root package name */
    public final Paint f23129S0;

    /* renamed from: T0, reason: collision with root package name */
    public final Path f23130T0;
    public boolean U0;

    public AbstractC1972a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f23126P0 = 80.0f;
        this.f23127Q0 = 0.0f;
        this.f23128R0 = 0.0f;
        Paint paint = new Paint(1);
        this.f23129S0 = paint;
        this.f23130T0 = new Path();
        this.U0 = true;
        setWillNotDraw(false);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-2565928);
        setCornerRadiusFraction(0.5f);
        setHighlightBlendMode(m3.o.f22912l);
        setHighlightStyle(m3.p.f22916k);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final void d0() {
        if (B() && getBackdropManager() == null && getBackdropBitmap() == null) {
            Context context = getContext();
            if (context instanceof Launcher) {
                Launcher launcher = (Launcher) context;
                if (launcher.getLiquidGlassBackdropManager() != null) {
                    setBackdropManager(launcher.getLiquidGlassBackdropManager());
                }
            }
        }
        super.d0();
        setWillNotDraw(false);
        if (!B()) {
            this.U0 = true;
            if (getWidth() > 0 && getHeight() > 0) {
                i0(getWidth(), getHeight());
                this.U0 = false;
            }
            invalidate();
        }
    }

    public float getRoundRadius() {
        return this.f23126P0;
    }

    public final void i0(int i6, int i7) {
        float f6;
        if (i6 > 0 && i7 > 0) {
            float f7 = this.f23126P0;
            Path path = this.f23130T0;
            path.reset();
            float f8 = (i6 - 2.0f) - 2.0f;
            float f9 = (i7 - 2.0f) - 2.0f;
            if (f8 > 0.0f && f9 > 0.0f) {
                if (f7 < 0.0f) {
                    f7 = 0.0f;
                }
                float f10 = f8 / 2.0f;
                float f11 = this.f23127Q0 - f10;
                float f12 = f9 / 2.0f;
                float f13 = this.f23128R0 - f12;
                float min = f7 / Math.min(f10, f12);
                float f14 = 1.0f;
                if (min > 0.5f) {
                    f6 = 1.0f - (Math.min(1.0f, (min - 0.5f) / 0.4f) * 0.13877845f);
                } else {
                    f6 = 1.0f;
                }
                if (min > 0.6f) {
                    f14 = 1.0f + (Math.min(1.0f, (min - 0.6f) / 0.3f) * 0.042454004f);
                }
                float f15 = f11 + f8;
                float f16 = f13 + f9;
                float f17 = f7 / 100.0f;
                float f18 = 128.19f * f17 * f6;
                float f19 = 83.62f * f17 * f14;
                float f20 = f17 * 67.45f;
                float f21 = f17 * 51.16f;
                float f22 = f17 * 34.86f;
                float f23 = f17 * 22.07f;
                float f24 = f17 * 13.36f;
                float f25 = f17 * 4.64f;
                float max = Math.max(f10, f8 - f18);
                float max2 = Math.max(f12, f9 - f18);
                float min2 = Math.min(f10, f18);
                float min3 = Math.min(f12, f18);
                path.moveTo(f10 + f11, f13);
                path.lineTo(f11 + max, f13);
                path.cubicTo(f15 - f19, f13, f15 - f20, f13 + f25, f15 - f21, f13 + f24);
                path.cubicTo(f15 - f22, f13 + f23, f15 - f23, f13 + f22, f15 - f24, f13 + f21);
                path.cubicTo(f15 - f25, f13 + f20, f15, f13 + f19, f15, f13 + min3);
                path.lineTo(f15, f13 + max2);
                path.cubicTo(f15, f16 - f19, f15 - f25, f16 - f20, f15 - f24, f16 - f21);
                path.cubicTo(f15 - f23, f16 - f22, f15 - f22, f16 - f23, f15 - f21, f16 - f24);
                path.cubicTo(f15 - f20, f16 - f25, f15 - f19, f16, f11 + max, f16);
                path.lineTo(f11 + min2, f16);
                path.cubicTo(f11 + f19, f16, f11 + f20, f16 - f25, f11 + f21, f16 - f24);
                path.cubicTo(f11 + f22, f16 - f23, f11 + f23, f16 - f22, f11 + f24, f16 - f21);
                path.cubicTo(f11 + f25, f16 - f20, f11, f16 - f19, f11, f13 + max2);
                path.lineTo(f11, f13 + min3);
                path.cubicTo(f11, f13 + f19, f11 + f25, f13 + f20, f11 + f24, f13 + f21);
                path.cubicTo(f11 + f23, f13 + f22, f11 + f22, f13 + f23, f11 + f21, f13 + f24);
                path.cubicTo(f11 + f20, f13 + f25, f11 + f19, f13, f11 + min2, f13);
                path.close();
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        if (B() && getBackdropManager() == null && getBackdropBitmap() == null) {
            Context context = getContext();
            if (context instanceof Launcher) {
                Launcher launcher = (Launcher) context;
                if (launcher.getLiquidGlassBackdropManager() != null) {
                    setBackdropManager(launcher.getLiquidGlassBackdropManager());
                }
            }
        }
        super.onAttachedToWindow();
        setWillNotDraw(false);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (!B()) {
            if (this.U0) {
                i0(getWidth(), getHeight());
                this.U0 = false;
            }
            canvas.drawPath(this.f23130T0, this.f23129S0);
        }
        super.onDraw(canvas);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        float f6 = i6 / 2.0f;
        this.f23127Q0 = f6;
        float f7 = i7 / 2.0f;
        this.f23128R0 = f7;
        this.f23126P0 = Math.min(f6, f7) - 2.0f;
        this.U0 = true;
        if (!B()) {
            i0(i6, i7);
            this.U0 = false;
        }
    }

    public void setDarkModeTransparentBackground(boolean z5) {
        int i6;
        Paint paint = this.f23129S0;
        if (z5) {
            i6 = -1726211044;
        } else {
            i6 = -1713447202;
        }
        paint.setColor(i6);
        invalidate();
    }

    public void setRoundRadius(float f6) {
        if (this.f23126P0 != f6) {
            this.f23126P0 = f6;
            setCornerRadius(f6);
            this.U0 = true;
            if (!B()) {
                i0(getWidth(), getHeight());
                this.U0 = false;
                invalidate();
            }
        }
    }
}
