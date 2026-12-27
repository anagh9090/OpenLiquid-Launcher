package com.luutinhit.launcher6.editscreen;

import D3.k;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import m3.w;
import n3.b;
import n3.m;
import w3.M;
import w3.m0;

/* loaded from: classes.dex */
public class CustomizeDarkModeSwitchView extends View {

    /* renamed from: I, reason: collision with root package name */
    public static final PathInterpolator f18038I = new PathInterpolator(0.22f, 1.0f, 0.36f, 1.0f);

    /* renamed from: A, reason: collision with root package name */
    public int f18039A;

    /* renamed from: B, reason: collision with root package name */
    public int f18040B;

    /* renamed from: C, reason: collision with root package name */
    public ValueAnimator f18041C;

    /* renamed from: D, reason: collision with root package name */
    public b f18042D;

    /* renamed from: E, reason: collision with root package name */
    public float f18043E;

    /* renamed from: F, reason: collision with root package name */
    public float f18044F;

    /* renamed from: G, reason: collision with root package name */
    public float f18045G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f18046H;

    /* renamed from: k, reason: collision with root package name */
    public final Paint f18047k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f18048l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f18049m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f18050n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f18051o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint.FontMetrics f18052p;

    /* renamed from: q, reason: collision with root package name */
    public final Path f18053q;

    /* renamed from: r, reason: collision with root package name */
    public final Path f18054r;

    /* renamed from: s, reason: collision with root package name */
    public final int f18055s;

    /* renamed from: t, reason: collision with root package name */
    public final float f18056t;

    /* renamed from: u, reason: collision with root package name */
    public final int f18057u;

    /* renamed from: v, reason: collision with root package name */
    public final String f18058v;

    /* renamed from: w, reason: collision with root package name */
    public final String f18059w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f18060x;

    /* renamed from: y, reason: collision with root package name */
    public float f18061y;

    /* renamed from: z, reason: collision with root package name */
    public float f18062z;

    public CustomizeDarkModeSwitchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint(1);
        this.f18047k = paint;
        Paint paint2 = new Paint(1);
        this.f18048l = paint2;
        Paint paint3 = new Paint(1);
        this.f18049m = paint3;
        Paint paint4 = new Paint(1);
        this.f18050n = paint4;
        Paint paint5 = new Paint(129);
        this.f18051o = paint5;
        Paint.FontMetrics fontMetrics = new Paint.FontMetrics();
        this.f18052p = fontMetrics;
        this.f18053q = new Path();
        this.f18054r = new Path();
        this.f18060x = false;
        this.f18061y = 0.0f;
        this.f18062z = 0.0f;
        this.f18039A = -1;
        this.f18040B = -922746881;
        this.f18046H = false;
        setClickable(true);
        setFocusable(true);
        float f6 = getResources().getDisplayMetrics().density;
        this.f18055s = getResources().getDimensionPixelSize(R.dimen.customize_sheet_switch_height);
        this.f18056t = getResources().getDimensionPixelSize(R.dimen.customize_sheet_switch_thumb_inset);
        this.f18057u = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f18058v = context.getString(R.string.customize_dark_mode_always);
        this.f18059w = context.getString(R.string.customize_dark_mode_auto);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint.Style style2 = Paint.Style.STROKE;
        paint2.setStyle(style2);
        float f7 = f6 * 0.75f;
        paint2.setStrokeWidth(Math.max(1.0f, f7));
        paint3.setStyle(style);
        paint4.setStyle(style2);
        paint4.setStrokeWidth(Math.max(1.0f, f7));
        paint5.setTextAlign(Paint.Align.CENTER);
        paint5.setTextSize(getResources().getDimension(R.dimen.customize_sheet_switch_text_size));
        paint5.setTypeface(m0.a(context, "fonts/TextMedium.otf"));
        paint5.getFontMetrics(fontMetrics);
        b(true, false);
    }

    public static int c(int i6, float f6, int i7) {
        if (f6 <= 0.0f) {
            return i6;
        }
        if (f6 >= 1.0f) {
            return i7;
        }
        float f7 = 1.0f - f6;
        return ((int) (((i7 & 255) * f6) + ((i6 & 255) * f7) + 0.5f)) | (((int) (((((i7 >>> 24) & 255) * f6) + (((i6 >>> 24) & 255) * f7)) + 0.5f)) << 24) | (((int) (((((i7 >>> 16) & 255) * f6) + (((i6 >>> 16) & 255) * f7)) + 0.5f)) << 16) | (((int) (((((i7 >>> 8) & 255) * f6) + (((i6 >>> 8) & 255) * f7)) + 0.5f)) << 8);
    }

    public final void a(float f6) {
        ValueAnimator valueAnimator = this.f18041C;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f18041C = null;
        }
        if (Math.abs(this.f18061y - f6) < 0.001f) {
            this.f18061y = f6;
            invalidate();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f18061y, f6);
        ofFloat.setDuration(240L);
        ofFloat.setInterpolator(f18038I);
        ofFloat.addUpdateListener(new k(8, this));
        this.f18041C = ofFloat;
        ofFloat.start();
    }

    public final void b(boolean z5, boolean z6) {
        Paint paint = this.f18050n;
        Paint paint2 = this.f18049m;
        Paint paint3 = this.f18048l;
        Paint paint4 = this.f18047k;
        if (z5) {
            paint4.setColor(905969664);
            paint3.setColor(687865855);
            paint2.setColor(1308622847);
            paint.setColor(1392508927);
            this.f18039A = -1;
            this.f18040B = -855638017;
        } else if (z6) {
            paint4.setColor(-13882322);
            paint3.setColor(520093695);
            paint2.setColor(-12040118);
            paint.setColor(721420287);
            this.f18039A = -1;
            this.f18040B = -1276384267;
        } else {
            paint4.setColor(402653184);
            paint3.setColor(301989888);
            paint2.setColor(-1);
            paint.setColor(335544320);
            this.f18039A = -14935010;
            this.f18040B = -1726211042;
        }
        invalidate();
    }

    public final void d(boolean z5, boolean z6) {
        boolean z7;
        float f6;
        String str;
        if (this.f18060x != z5) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.f18060x = z5;
        if (z5) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        if (z6 && isAttachedToWindow() && getWidth() > 0) {
            a(f6);
        } else {
            ValueAnimator valueAnimator = this.f18041C;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f18041C = null;
            }
            this.f18061y = f6;
            if (z7 || isAttachedToWindow()) {
                invalidate();
            }
        }
        if (z5) {
            str = this.f18059w;
        } else {
            str = this.f18058v;
        }
        setContentDescription(str);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.f18041C;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f18041C = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            Path path = this.f18053q;
            canvas.drawPath(path, this.f18047k);
            canvas.drawPath(path, this.f18048l);
            float f6 = this.f18062z * this.f18061y;
            int save = canvas.save();
            canvas.translate(f6, 0.0f);
            Path path2 = this.f18054r;
            canvas.drawPath(path2, this.f18049m);
            canvas.drawPath(path2, this.f18050n);
            canvas.restoreToCount(save);
            Paint.FontMetrics fontMetrics = this.f18052p;
            float f7 = (height * 0.5f) - ((fontMetrics.ascent + fontMetrics.descent) * 0.5f);
            float f8 = this.f18062z;
            float f9 = this.f18056t;
            float f10 = (0.5f * f8) + f9;
            float f11 = (f8 * 1.5f) + f9;
            Paint paint = this.f18051o;
            paint.setColor(c(this.f18039A, this.f18061y, this.f18040B));
            canvas.drawText(this.f18058v, f10, f7, paint);
            paint.setColor(c(this.f18040B, this.f18061y, this.f18039A));
            canvas.drawText(this.f18059w, f11, f7, paint);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        setMeasuredDimension(View.resolveSize(getSuggestedMinimumWidth(), i6), View.resolveSize(getPaddingBottom() + getPaddingTop() + this.f18055s, i7));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        Path path = this.f18054r;
        Path path2 = this.f18053q;
        if (i6 > 0 && i7 > 0) {
            float strokeWidth = this.f18048l.getStrokeWidth() * 0.5f;
            float f6 = i7;
            float f7 = f6 * 0.5f;
            float f8 = i6;
            w.b(path2, strokeWidth, strokeWidth, f8 - strokeWidth, f6 - strokeWidth, f7, f7);
            float f9 = this.f18056t;
            float f10 = 2.0f * f9;
            float max = Math.max(0.0f, f8 - f10) * 0.5f;
            float max2 = Math.max(0.0f, f6 - f10);
            float max3 = Math.max(0.0f, f7 - (f9 * 0.85f));
            this.f18062z = max;
            float f11 = this.f18056t;
            w.b(path, f11, f11, f11 + max, f11 + max2, max3, max3);
            return;
        }
        path2.reset();
        path.reset();
        this.f18062z = 0.0f;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        b bVar;
        CustomizeGlassCardView customizeGlassCardView;
        boolean z6 = false;
        if (!isEnabled() || getVisibility() != 0 || getAlpha() < 0.05f) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                float f6 = 1.0f;
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return super.onTouchEvent(motionEvent);
                    }
                    this.f18046H = false;
                    if (!this.f18060x) {
                        f6 = 0.0f;
                    }
                    a(f6);
                    return true;
                }
                float x2 = motionEvent.getX() - this.f18043E;
                float y5 = motionEvent.getY() - this.f18044F;
                if (!this.f18046H && Math.abs(x2) > this.f18057u && Math.abs(x2) >= Math.abs(y5)) {
                    this.f18046H = true;
                    ViewParent parent = getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
                if (this.f18046H) {
                    float f7 = this.f18062z;
                    if (f7 > 0.0f) {
                        this.f18061y = Math.max(0.0f, Math.min(1.0f, (x2 / f7) + this.f18045G));
                        invalidate();
                        return true;
                    }
                }
            } else {
                if (this.f18046H) {
                    if (this.f18061y >= 0.5f) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    if (motionEvent.getX() >= getWidth() * 0.5f) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    super.performClick();
                }
                this.f18046H = false;
                if (this.f18060x != z5) {
                    z6 = true;
                }
                d(z5, true);
                if (z6 && (bVar = this.f18042D) != null) {
                    SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = ((m) bVar).f23210k;
                    slidingUpCustomizeColorIconStyle.f18186v0 = z5;
                    Launcher launcher = slidingUpCustomizeColorIconStyle.f18164V;
                    M.R(launcher, z5);
                    if (slidingUpCustomizeColorIconStyle.f18185u0 == 0) {
                        boolean T5 = M.T();
                        if (launcher != null) {
                            if (launcher.isDarkMode != T5) {
                                slidingUpCustomizeColorIconStyle.f18190z0 = T5;
                                slidingUpCustomizeColorIconStyle.w(true);
                                launcher.applyDarkModeSmooth(T5, true);
                            }
                            launcher.applyIconStyleToVisibleScreen();
                            launcher.applyIconStyleToAllSurfacesSmooth();
                        }
                        if (slidingUpCustomizeColorIconStyle.f18162F0 != null && (customizeGlassCardView = slidingUpCustomizeColorIconStyle.f18167b0) != null && customizeGlassCardView.B()) {
                            slidingUpCustomizeColorIconStyle.f18162F0.c();
                            return true;
                        }
                    }
                }
            }
        } else {
            this.f18043E = motionEvent.getX();
            this.f18044F = motionEvent.getY();
            this.f18045G = this.f18061y;
            this.f18046H = false;
            ValueAnimator valueAnimator = this.f18041C;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f18041C = null;
            }
        }
        return true;
    }

    public void setOnModeChangedListener(b bVar) {
        this.f18042D = bVar;
    }
}
