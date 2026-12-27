package com.luutinhit.launcherios.customui;

import I3.s;
import I3.t;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.renderscript.R;
import w3.a0;

/* loaded from: classes.dex */
public class SmoothRatingBar extends View {

    /* renamed from: k, reason: collision with root package name */
    public final Paint f20257k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f20258l;

    /* renamed from: m, reason: collision with root package name */
    public final Path f20259m;

    /* renamed from: n, reason: collision with root package name */
    public int f20260n;

    /* renamed from: o, reason: collision with root package name */
    public int f20261o;

    /* renamed from: p, reason: collision with root package name */
    public final float f20262p;

    /* renamed from: q, reason: collision with root package name */
    public final float f20263q;

    /* renamed from: r, reason: collision with root package name */
    public float f20264r;

    /* renamed from: s, reason: collision with root package name */
    public float f20265s;

    /* renamed from: t, reason: collision with root package name */
    public float f20266t;

    /* renamed from: u, reason: collision with root package name */
    public float f20267u;

    /* renamed from: v, reason: collision with root package name */
    public float f20268v;

    public SmoothRatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint(1);
        this.f20257k = paint;
        Paint paint2 = new Paint(1);
        this.f20258l = paint2;
        this.f20259m = new Path();
        this.f20260n = 5;
        this.f20261o = 0;
        this.f20268v = -1.0f;
        Resources resources = context.getResources();
        this.f20262p = resources.getDimension(R.dimen.smooth_rating_star_size);
        this.f20263q = resources.getDimension(R.dimen.smooth_rating_star_spacing);
        float dimension = resources.getDimension(R.dimen.smooth_rating_star_corner_radius);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setStyle(style);
        int l2 = i.l(context, R.color.yellow);
        int l5 = i.l(context, R.color.grey_200);
        paint.setColor(l2);
        paint2.setColor(l5);
        invalidate();
        if (dimension > 0.0f) {
            CornerPathEffect cornerPathEffect = new CornerPathEffect(dimension);
            paint.setPathEffect(cornerPathEffect);
            paint2.setPathEffect(cornerPathEffect);
        }
        setClickable(true);
        setFocusable(true);
        setImportantForAccessibility(1);
    }

    public final int a(float f6, boolean z5) {
        float max = (Math.max(0, r0 - 1) * this.f20265s) + (this.f20260n * this.f20264r);
        if (max <= 0.0f) {
            return this.f20261o;
        }
        float f7 = f6 - this.f20266t;
        if (getLayoutDirection() == 1) {
            f7 = max - f7;
        }
        if (z5 && f7 < (-this.f20264r) * 0.25f) {
            return 0;
        }
        if (f7 <= 0.0f) {
            return 1;
        }
        if (f7 >= max) {
            return this.f20260n;
        }
        return Math.max(1, Math.min(this.f20260n, ((int) Math.floor(f7 / (this.f20264r + this.f20265s))) + 1));
    }

    public final void b(int i6) {
        int max = Math.max(0, Math.min(this.f20260n, i6));
        if (this.f20261o != max) {
            this.f20261o = max;
            invalidate();
            try {
                sendAccessibilityEvent(4);
            } catch (Throwable unused) {
            }
        }
    }

    public int getNumStars() {
        return this.f20260n;
    }

    public float getRating() {
        return this.f20261o;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i6;
        Paint paint;
        if (this.f20260n > 0 && this.f20264r > 0.0f) {
            int i7 = 0;
            boolean z5 = true;
            if (getLayoutDirection() != 1) {
                z5 = false;
            }
            float f6 = this.f20264r + this.f20265s;
            while (true) {
                int i8 = this.f20260n;
                if (i7 < i8) {
                    if (z5) {
                        i6 = (i8 - 1) - i7;
                    } else {
                        i6 = i7;
                    }
                    if (i6 < this.f20261o) {
                        paint = this.f20257k;
                    } else {
                        paint = this.f20258l;
                    }
                    float f7 = (i7 * f6) + this.f20266t;
                    canvas.save();
                    canvas.translate(f7, this.f20267u);
                    canvas.drawPath(this.f20259m, paint);
                    canvas.restore();
                    i7++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        try {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(SmoothRatingBar.class.getName());
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30) {
                accessibilityNodeInfo.setRangeInfo(s.i(this.f20260n, this.f20261o));
            } else {
                accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, 0.0f, this.f20260n, this.f20261o));
            }
            String str = this.f20261o + " / " + this.f20260n;
            accessibilityNodeInfo.setContentDescription(str);
            if (i6 >= 30) {
                accessibilityNodeInfo.setStateDescription(str);
            }
            if (isEnabled()) {
                if (this.f20261o < this.f20260n) {
                    accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                }
                if (this.f20261o > 0) {
                    accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        boolean z5;
        if (!isEnabled()) {
            return super.onKeyDown(i6, keyEvent);
        }
        if (getLayoutDirection() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i7 = -1;
        if (i6 == 21) {
            int i8 = this.f20261o;
            if (z5) {
                i7 = 1;
            }
            b(i8 + i7);
            return true;
        }
        if (i6 == 22) {
            int i9 = this.f20261o;
            if (!z5) {
                i7 = 1;
            }
            b(i9 + i7);
            return true;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        setMeasuredDimension(View.resolveSize(Math.round((Math.max(0, r0 - 1) * this.f20263q) + (this.f20260n * this.f20262p) + paddingRight), i6), View.resolveSize(Math.round(this.f20262p + paddingBottom), i7));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        int i10;
        float f6;
        float f7;
        super.onSizeChanged(i6, i7, i8, i9);
        float max = Math.max(0.0f, (i6 - getPaddingLeft()) - getPaddingRight());
        float max2 = Math.max(0.0f, (i7 - getPaddingTop()) - getPaddingBottom());
        if (max > 0.0f && max2 > 0.0f && (i10 = this.f20260n) > 0) {
            float max3 = (Math.max(0, i10 - 1) * this.f20263q) + (i10 * this.f20262p);
            float f8 = 1.0f;
            if (max3 > max) {
                f6 = max / max3;
            } else {
                f6 = 1.0f;
            }
            float f9 = this.f20262p;
            if (f9 > max2) {
                f8 = max2 / f9;
            }
            float min = Math.min(f6, f8);
            float f10 = this.f20262p * min;
            this.f20264r = f10;
            this.f20265s = this.f20263q * min;
            this.f20266t = a0.a(max, (Math.max(0, r13 - 1) * this.f20265s) + (this.f20260n * f10), 0.5f, getPaddingLeft());
            float paddingTop = getPaddingTop();
            float f11 = this.f20264r;
            this.f20267u = a0.a(max2, f11, 0.5f, paddingTop);
            if (Math.abs(f11 - this.f20268v) > 0.25f) {
                float f12 = this.f20264r;
                Path path = this.f20259m;
                path.reset();
                if (f12 > 0.0f) {
                    float f13 = 0.5f * f12;
                    float f14 = 0.52f * f12;
                    float f15 = f12 * 0.48f;
                    float f16 = 0.45f * f15;
                    for (int i11 = 0; i11 < 10; i11++) {
                        double d6 = (i11 * 0.6283185307179586d) - 1.5707963267948966d;
                        if (i11 % 2 == 0) {
                            f7 = f15;
                        } else {
                            f7 = f16;
                        }
                        double d7 = f7;
                        float cos = ((float) (Math.cos(d6) * d7)) + f13;
                        float sin = ((float) (Math.sin(d6) * d7)) + f14;
                        if (i11 == 0) {
                            path.moveTo(cos, sin);
                        } else {
                            path.lineTo(cos, sin);
                        }
                    }
                    path.close();
                }
                this.f20268v = this.f20264r;
                return;
            }
            return;
        }
        this.f20264r = 0.0f;
        this.f20265s = 0.0f;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || this.f20260n <= 0 || this.f20264r <= 0.0f) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return super.onTouchEvent(motionEvent);
                    }
                    ViewParent parent = getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                    return true;
                }
                b(a(motionEvent.getX(), true));
                return true;
            }
            b(a(motionEvent.getX(), false));
            super.performClick();
            return true;
        }
        ViewParent parent2 = getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(true);
        }
        b(a(motionEvent.getX(), false));
        return true;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i6, Bundle bundle) {
        if (super.performAccessibilityAction(i6, bundle)) {
            return true;
        }
        if (isEnabled()) {
            if (i6 == 4096) {
                b(this.f20261o + 1);
                return true;
            }
            if (i6 == 8192) {
                b(this.f20261o - 1);
                return true;
            }
            return false;
        }
        return false;
    }

    public void setNumStars(int i6) {
        int max = Math.max(1, i6);
        if (this.f20260n != max) {
            this.f20260n = max;
            if (this.f20261o > max) {
                this.f20261o = max;
            }
            requestLayout();
            invalidate();
        }
    }

    public void setRating(float f6) {
        b(Math.round(f6));
    }

    public void setOnRatingChangeListener(t tVar) {
    }
}
