package com.luutinhit.launcher6;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class R2 extends C1553a2 implements View.OnClickListener {

    /* renamed from: d0, reason: collision with root package name */
    public static Resources.Theme f17319d0;

    /* renamed from: M, reason: collision with root package name */
    public final Rect f17320M;

    /* renamed from: N, reason: collision with root package name */
    public View f17321N;

    /* renamed from: O, reason: collision with root package name */
    public View.OnClickListener f17322O;

    /* renamed from: P, reason: collision with root package name */
    public final C1557b2 f17323P;

    /* renamed from: Q, reason: collision with root package name */
    public final int f17324Q;

    /* renamed from: R, reason: collision with root package name */
    public final Intent f17325R;

    /* renamed from: S, reason: collision with root package name */
    public final boolean f17326S;

    /* renamed from: T, reason: collision with root package name */
    public final Launcher f17327T;

    /* renamed from: U, reason: collision with root package name */
    public Bitmap f17328U;

    /* renamed from: V, reason: collision with root package name */
    public Drawable f17329V;

    /* renamed from: W, reason: collision with root package name */
    public Drawable f17330W;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f17331a0;

    /* renamed from: b0, reason: collision with root package name */
    public final TextPaint f17332b0;

    /* renamed from: c0, reason: collision with root package name */
    public StaticLayout f17333c0;

    public R2(Launcher launcher, C1557b2 c1557b2, boolean z5) {
        super(launcher);
        this.f17320M = new Rect();
        this.f17327T = launcher;
        this.f17323P = c1557b2;
        this.f17324Q = c1557b2.f17835D;
        this.f17325R = new Intent().setComponent(c1557b2.f17834C);
        this.f17326S = z5;
        TextPaint textPaint = new TextPaint();
        this.f17332b0 = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(TypedValue.applyDimension(0, launcher.getDeviceProfile().f17777H, getResources().getDisplayMetrics()));
        setBackgroundResource(R.drawable.quantum_panel_dark);
        setWillNotDraw(false);
        if (f3.f18258k) {
            setElevation(getResources().getDimension(R.dimen.pending_widget_elevation));
        }
    }

    @Override // com.luutinhit.launcher6.C1553a2
    public final boolean e() {
        if (this.f17324Q != this.f17323P.f17835D) {
            return true;
        }
        return false;
    }

    @Override // android.appwidget.AppWidgetHostView
    public View getDefaultView() {
        if (this.f17321N == null) {
            View inflate = this.f17562k.inflate(R.layout.appwidget_not_ready, (ViewGroup) this, false);
            this.f17321N = inflate;
            inflate.setOnClickListener(this);
            r();
        }
        return this.f17321N;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f17322O;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i6;
        if (this.f17329V != null) {
            boolean z5 = this.f17331a0;
            Rect rect = this.f17320M;
            if (z5) {
                C1555b0 deviceProfile = this.f17327T.getDeviceProfile();
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.pending_widget_min_padding);
                int width = (getWidth() - paddingLeft) - paddingRight;
                int i7 = dimensionPixelSize * 2;
                int i8 = width - i7;
                int height = ((getHeight() - paddingTop) - paddingBottom) - i7;
                if (this.f17330W == null) {
                    Drawable drawable = this.f17329V;
                    if (drawable instanceof PreloadIconDrawable) {
                        i6 = ((PreloadIconDrawable) drawable).f17298f;
                    } else {
                        i6 = 0;
                    }
                    int min = Math.min((i6 * 2) + deviceProfile.f17776G, Math.min(i8, height));
                    rect.set(0, 0, min, min);
                    rect.inset(i6, i6);
                    rect.offsetTo((getWidth() - rect.width()) / 2, (getHeight() - rect.height()) / 2);
                    this.f17329V.setBounds(rect);
                } else {
                    float max = Math.max(0, Math.min(i8, height));
                    float f6 = max * 1.8f;
                    float max2 = Math.max(i8, height);
                    if (f6 > max2) {
                        max = max2 / 1.8f;
                    }
                    int min2 = (int) Math.min(max, deviceProfile.f17776G);
                    int height2 = (getHeight() - min2) / 2;
                    this.f17333c0 = null;
                    if (i8 > 0) {
                        StaticLayout staticLayout = new StaticLayout(getResources().getText(R.string.gadget_setup_text), this.f17332b0, i8, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
                        this.f17333c0 = staticLayout;
                        int height3 = staticLayout.getHeight();
                        if ((min2 * 1.8f) + height3 + deviceProfile.f17779J < height) {
                            height2 = (((getHeight() - height3) - deviceProfile.f17779J) - min2) / 2;
                        } else {
                            this.f17333c0 = null;
                        }
                    }
                    int i9 = height2;
                    rect.set(0, 0, min2, min2);
                    rect.offset((getWidth() - min2) / 2, i9);
                    this.f17329V.setBounds(rect);
                    int i10 = paddingLeft + dimensionPixelSize;
                    rect.left = i10;
                    int i11 = (int) (min2 * 0.4f);
                    rect.right = i10 + i11;
                    int i12 = paddingTop + dimensionPixelSize;
                    rect.top = i12;
                    rect.bottom = i12 + i11;
                    this.f17330W.setBounds(rect);
                    if (this.f17333c0 != null) {
                        rect.left = i10;
                        rect.top = this.f17329V.getBounds().bottom + deviceProfile.f17779J;
                    }
                }
                this.f17331a0 = false;
            }
            this.f17329V.draw(canvas);
            Drawable drawable2 = this.f17330W;
            if (drawable2 != null) {
                drawable2.draw(canvas);
            }
            if (this.f17333c0 != null) {
                canvas.save();
                canvas.translate(rect.left, rect.top);
                this.f17333c0.draw(canvas);
                canvas.restore();
            }
        }
    }

    @Override // com.luutinhit.launcher6.C1553a2, android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        this.f17331a0 = true;
    }

    public final void r() {
        Drawable drawable = this.f17329V;
        if (drawable != null) {
            drawable.setLevel(Math.max(this.f17323P.f17836E, 0));
        }
    }

    public final void s(X0 x02) {
        C1557b2 c1557b2 = this.f17323P;
        Bitmap t5 = x02.t(this.f17325R, c1557b2.f18356A);
        if (this.f17328U != t5) {
            this.f17328U = t5;
            Drawable drawable = this.f17329V;
            Drawable drawable2 = null;
            if (drawable != null) {
                drawable.setCallback(null);
                this.f17329V = null;
            }
            Bitmap bitmap = this.f17328U;
            if (bitmap != null) {
                boolean z5 = this.f17326S;
                Launcher launcher = this.f17327T;
                if (z5) {
                    FastBitmapDrawable createIconDrawable = launcher.createIconDrawable(bitmap);
                    createIconDrawable.i(EnumC1655u0.DISABLED);
                    this.f17329V = createIconDrawable;
                    this.f17330W = null;
                } else {
                    int i6 = c1557b2.f17835D;
                    if ((i6 & 2) == 0 && (i6 & 4) != 0) {
                        this.f17329V = new FastBitmapDrawable(launcher, this.f17328U);
                        Drawable drawable3 = getContext().getDrawable(R.drawable.ic_setting);
                        if (drawable3 != null) {
                            drawable2 = drawable3.mutate();
                        }
                        this.f17330W = drawable2;
                        if (drawable2 != null) {
                            Color.colorToHSV(f3.q(this.f17328U), r0);
                            float[] fArr = {0.0f, Math.min(fArr[1], 0.7f), 1.0f};
                            this.f17330W.setColorFilter(Color.HSVToColor(fArr), PorterDuff.Mode.SRC_IN);
                        }
                    } else {
                        if (f17319d0 == null) {
                            Resources.Theme newTheme = getResources().newTheme();
                            f17319d0 = newTheme;
                            newTheme.applyStyle(R.style.PreloadIcon, true);
                        }
                        PreloadIconDrawable preloadIconDrawable = new PreloadIconDrawable(launcher.createIconDrawable(this.f17328U), f17319d0);
                        this.f17329V = preloadIconDrawable;
                        preloadIconDrawable.setCallback(this);
                        this.f17330W = null;
                        r();
                    }
                }
                this.f17331a0 = true;
            }
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f17322O = onClickListener;
    }

    @Override // android.appwidget.AppWidgetHostView
    public final void updateAppWidgetSize(Bundle bundle, int i6, int i7, int i8, int i9) {
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.f17329V && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
