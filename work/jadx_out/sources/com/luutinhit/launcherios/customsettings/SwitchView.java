package com.luutinhit.launcherios.customsettings;

import H.a;
import H3.g;
import H3.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Parcelable;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.bumptech.glide.d;
import com.google.android.renderscript.R;
import w3.a0;

/* loaded from: classes.dex */
public class SwitchView extends View {

    /* renamed from: A, reason: collision with root package name */
    public float f20178A;

    /* renamed from: B, reason: collision with root package name */
    public float f20179B;

    /* renamed from: C, reason: collision with root package name */
    public float f20180C;

    /* renamed from: D, reason: collision with root package name */
    public float f20181D;

    /* renamed from: E, reason: collision with root package name */
    public float f20182E;

    /* renamed from: F, reason: collision with root package name */
    public float f20183F;

    /* renamed from: G, reason: collision with root package name */
    public float f20184G;

    /* renamed from: H, reason: collision with root package name */
    public float f20185H;

    /* renamed from: I, reason: collision with root package name */
    public float f20186I;

    /* renamed from: J, reason: collision with root package name */
    public float f20187J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f20188K;

    /* renamed from: L, reason: collision with root package name */
    public int f20189L;

    /* renamed from: M, reason: collision with root package name */
    public int f20190M;

    /* renamed from: N, reason: collision with root package name */
    public int f20191N;

    /* renamed from: O, reason: collision with root package name */
    public int f20192O;

    /* renamed from: P, reason: collision with root package name */
    public int f20193P;

    /* renamed from: Q, reason: collision with root package name */
    public final float f20194Q;

    /* renamed from: R, reason: collision with root package name */
    public final float f20195R;

    /* renamed from: S, reason: collision with root package name */
    public g f20196S;

    /* renamed from: k, reason: collision with root package name */
    public final AccelerateInterpolator f20197k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f20198l;

    /* renamed from: m, reason: collision with root package name */
    public final Path f20199m;

    /* renamed from: n, reason: collision with root package name */
    public final Path f20200n;

    /* renamed from: o, reason: collision with root package name */
    public final RectF f20201o;

    /* renamed from: p, reason: collision with root package name */
    public final float f20202p;

    /* renamed from: q, reason: collision with root package name */
    public final float f20203q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f20204r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f20205s;

    /* renamed from: t, reason: collision with root package name */
    public float f20206t;

    /* renamed from: u, reason: collision with root package name */
    public float f20207u;

    /* renamed from: v, reason: collision with root package name */
    public int f20208v;

    /* renamed from: w, reason: collision with root package name */
    public int f20209w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f20210x;

    /* renamed from: y, reason: collision with root package name */
    public View.OnClickListener f20211y;

    /* renamed from: z, reason: collision with root package name */
    public float f20212z;

    public SwitchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i6;
        this.f20197k = new AccelerateInterpolator(2.0f);
        this.f20198l = new Paint();
        this.f20199m = new Path();
        this.f20200n = new Path();
        this.f20201o = new RectF();
        this.f20202p = 0.66f;
        this.f20203q = 0.08f;
        boolean z5 = false;
        this.f20210x = false;
        setLayerType(1, null);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20299F);
        this.f20202p = obtainStyledAttributes.getFloat(2, 0.66f);
        this.f20204r = obtainStyledAttributes.getBoolean(1, false);
        this.f20205s = obtainStyledAttributes.getBoolean(0, true);
        if (this.f20204r) {
            i6 = 4;
        } else {
            i6 = 1;
        }
        this.f20208v = i6;
        this.f20209w = i6;
        obtainStyledAttributes.recycle();
        if (!isInEditMode() && d.F(context)) {
            z5 = true;
        }
        this.f20188K = z5;
        float f6 = getResources().getDisplayMetrics().density;
        this.f20194Q = 2.5f * f6;
        this.f20195R = f6 * 1.2f;
        b();
    }

    public final void a(int i6) {
        boolean z5 = this.f20204r;
        if (!z5 && i6 == 4) {
            this.f20204r = true;
        } else if (z5 && i6 == 1) {
            this.f20204r = false;
        }
        this.f20209w = this.f20208v;
        this.f20208v = i6;
        postInvalidate();
    }

    public final void b() {
        int i6;
        int i7;
        int i8;
        Context context = getContext();
        if (this.f20188K) {
            i6 = R.color.switch_track_on_dark;
        } else {
            i6 = R.color.switch_track_on_light;
        }
        this.f20189L = i.l(context, i6);
        if (this.f20188K) {
            i7 = R.color.switch_track_off_dark;
        } else {
            i7 = R.color.switch_track_off_light;
        }
        this.f20190M = i.l(context, i7);
        if (this.f20188K) {
            i8 = R.color.switch_track_disabled_dark;
        } else {
            i8 = R.color.switch_track_disabled_light;
        }
        this.f20191N = i.l(context, i8);
        this.f20192O = i.l(context, R.color.switch_thumb_color);
        this.f20193P = i.l(context, R.color.switch_thumb_shadow);
    }

    public final void c(boolean z5) {
        int i6;
        g gVar = this.f20196S;
        if (gVar != null) {
            gVar.b(z5);
        }
        if (z5) {
            i6 = 4;
        } else {
            i6 = 1;
        }
        int i7 = this.f20208v;
        if (i6 == i7) {
            return;
        }
        if ((i6 == 4 && (i7 == 1 || i7 == 2)) || (i6 == 1 && (i7 == 4 || i7 == 3))) {
            this.f20206t = 1.0f;
        }
        this.f20207u = 1.0f;
        a(i6);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z5;
        float f6;
        float f7;
        float a6;
        float f8;
        float f9;
        super.onDraw(canvas);
        if (this.f20210x) {
            Paint paint = this.f20198l;
            paint.setAntiAlias(true);
            int i6 = this.f20208v;
            if (i6 != 4 && i6 != 3) {
                z5 = false;
            } else {
                z5 = true;
            }
            float f10 = this.f20206t;
            float f11 = this.f20203q;
            if (f10 - f11 > 0.0f) {
                f6 = f10 - f11;
            } else {
                f6 = 0.0f;
            }
            this.f20206t = f6;
            float f12 = this.f20207u;
            if (f12 - f11 > 0.0f) {
                f7 = f12 - f11;
            } else {
                f7 = 0.0f;
            }
            this.f20207u = f7;
            AccelerateInterpolator accelerateInterpolator = this.f20197k;
            float interpolation = accelerateInterpolator.getInterpolation(f6);
            float interpolation2 = accelerateInterpolator.getInterpolation(this.f20207u);
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            if (this.f20205s) {
                if (z5) {
                    interpolation = 1.0f - interpolation;
                }
                paint.setColor(a.c(this.f20190M, interpolation, this.f20189L));
            } else {
                paint.setColor(this.f20191N);
            }
            canvas.drawPath(this.f20199m, paint);
            canvas.save();
            int i7 = this.f20208v;
            int i8 = i7 - this.f20209w;
            if (i8 != -3) {
                if (i8 != -2) {
                    if (i8 != -1) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3) {
                                    if (i7 == 1) {
                                        a6 = this.f20186I;
                                    } else {
                                        if (i7 == 4) {
                                            a6 = this.f20183F;
                                        }
                                        a6 = 0.0f;
                                    }
                                } else {
                                    f8 = this.f20183F;
                                    f9 = this.f20186I;
                                    a6 = f8 - ((f8 - f9) * interpolation2);
                                }
                            } else {
                                if (i7 == 4) {
                                    f8 = this.f20183F;
                                    f9 = this.f20186I;
                                } else {
                                    if (i7 == 3) {
                                        f8 = this.f20184G;
                                        f9 = this.f20186I;
                                    }
                                    a6 = 0.0f;
                                }
                                a6 = f8 - ((f8 - f9) * interpolation2);
                            }
                        } else if (i7 == 2) {
                            a6 = this.f20186I;
                        } else {
                            if (i7 == 4) {
                                f8 = this.f20183F;
                                f9 = this.f20184G;
                                a6 = f8 - ((f8 - f9) * interpolation2);
                            }
                            a6 = 0.0f;
                        }
                    } else if (i7 == 3) {
                        float f13 = this.f20184G;
                        a6 = a0.a(this.f20183F, f13, interpolation2, f13);
                    } else {
                        if (i7 == 1) {
                            a6 = this.f20186I;
                        }
                        a6 = 0.0f;
                    }
                } else if (i7 == 1) {
                    float f14 = this.f20186I;
                    a6 = a0.a(this.f20184G, f14, interpolation2, f14);
                } else {
                    if (i7 == 2) {
                        float f15 = this.f20185H;
                        a6 = a0.a(this.f20183F, f15, interpolation2, f15);
                    }
                    a6 = 0.0f;
                }
            } else {
                float f16 = this.f20186I;
                a6 = a0.a(this.f20183F, f16, interpolation2, f16);
            }
            canvas.translate(a6 - this.f20186I, this.f20187J);
            int i9 = this.f20208v;
            if (i9 == 3 || i9 == 2) {
                interpolation2 = 1.0f - interpolation2;
            }
            Path path = this.f20200n;
            path.reset();
            RectF rectF = this.f20201o;
            float f17 = this.f20181D;
            float f18 = this.f20179B / 2.0f;
            rectF.left = f17 + f18;
            rectF.right = this.f20182E - f18;
            path.arcTo(rectF, 90.0f, 180.0f);
            float f19 = this.f20181D;
            float f20 = interpolation2 * this.f20178A;
            float f21 = this.f20179B / 2.0f;
            rectF.left = f19 + f20 + f21;
            rectF.right = (f20 + this.f20182E) - f21;
            path.arcTo(rectF, 270.0f, 180.0f);
            path.close();
            canvas.translate(0.0f, -this.f20187J);
            float f22 = this.f20180C;
            canvas.scale(0.9f, 0.9f, f22 / 2.0f, f22 / 2.0f);
            paint.setStyle(style);
            paint.setColor(this.f20192O);
            paint.setShadowLayer(this.f20194Q, 0.0f, this.f20195R, this.f20193P);
            canvas.drawPath(path, paint);
            paint.clearShadowLayer();
            canvas.restore();
            paint.reset();
            if (this.f20206t <= 0.0f && this.f20207u <= 0.0f) {
                return;
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int size = View.MeasureSpec.getSize(i6);
        int mode = View.MeasureSpec.getMode(i6);
        if (mode != 1073741824) {
            int paddingRight = getPaddingRight() + getPaddingLeft() + ((int) ((getResources().getDisplayMetrics().density * 56.0f) + 0.5f));
            if (mode == Integer.MIN_VALUE) {
                size = Math.min(paddingRight, size);
            } else {
                size = paddingRight;
            }
        }
        int size2 = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i7);
        if (mode2 != 1073741824) {
            int paddingBottom = getPaddingBottom() + getPaddingTop() + ((int) (size * this.f20202p));
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(paddingBottom, size2);
            } else {
                size2 = paddingBottom;
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i6;
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.getSuperState());
        boolean z5 = hVar.f1513k;
        this.f20204r = z5;
        if (z5) {
            i6 = 4;
        } else {
            i6 = 1;
        }
        this.f20208v = i6;
        invalidate();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, H3.h] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f1513k = this.f20204r;
        return baseSavedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        boolean z5;
        int paddingLeft;
        int width;
        int paddingTop;
        int height;
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 > getPaddingRight() + getPaddingLeft()) {
            if (i7 > getPaddingBottom() + getPaddingTop()) {
                z5 = true;
                this.f20210x = z5;
                if (!z5) {
                    int paddingLeft2 = (i6 - getPaddingLeft()) - getPaddingRight();
                    int paddingTop2 = (i7 - getPaddingTop()) - getPaddingBottom();
                    float f6 = paddingLeft2;
                    float f7 = this.f20202p;
                    float f8 = f6 * f7;
                    float f9 = paddingTop2;
                    if (f8 < f9) {
                        paddingLeft = getPaddingLeft();
                        width = i6 - getPaddingRight();
                        int i10 = ((int) (f9 - f8)) / 2;
                        paddingTop = getPaddingTop() + i10;
                        height = (getHeight() - getPaddingBottom()) - i10;
                    } else {
                        int i11 = ((int) (f6 - (f9 / f7))) / 2;
                        paddingLeft = getPaddingLeft() + i11;
                        width = (getWidth() - getPaddingRight()) - i11;
                        paddingTop = getPaddingTop();
                        height = getHeight() - getPaddingBottom();
                    }
                    float f10 = (int) ((height - paddingTop) * 0.07f);
                    this.f20187J = f10;
                    float f11 = paddingLeft;
                    float f12 = paddingTop + f10;
                    float f13 = width;
                    this.f20212z = f13;
                    float f14 = height - f10;
                    float f15 = f14 - f12;
                    this.f20181D = f11;
                    this.f20180C = f15;
                    float f16 = f11 + f15;
                    this.f20182E = f16;
                    float f17 = f15 / 2.0f;
                    float f18 = 0.95f * f17;
                    float f19 = 0.2f * f18;
                    this.f20178A = f19;
                    this.f20179B = (f17 - f18) * 2.0f;
                    float f20 = f13 - f15;
                    this.f20183F = f20;
                    this.f20184G = f20 - f19;
                    this.f20186I = f11;
                    this.f20185H = f19 + f11;
                    Path path = this.f20199m;
                    path.reset();
                    RectF rectF = new RectF();
                    rectF.top = f12;
                    rectF.bottom = f14;
                    rectF.left = f11;
                    rectF.right = f16;
                    path.arcTo(rectF, 90.0f, 180.0f);
                    float f21 = this.f20212z;
                    rectF.left = f21 - f15;
                    rectF.right = f21;
                    path.arcTo(rectF, 270.0f, 180.0f);
                    path.close();
                    RectF rectF2 = this.f20201o;
                    rectF2.left = this.f20181D;
                    rectF2.right = this.f20182E;
                    float f22 = this.f20179B / 2.0f;
                    rectF2.top = f12 + f22;
                    rectF2.bottom = f14 - f22;
                    return;
                }
                return;
            }
        }
        z5 = false;
        this.f20210x = z5;
        if (!z5) {
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f20205s) {
            return true;
        }
        int i6 = this.f20208v;
        if ((i6 == 4 || i6 == 1) && this.f20206t * this.f20207u == 0.0f) {
            int action = motionEvent.getAction();
            if (action == 0) {
                return true;
            }
            if (action == 1) {
                int i7 = this.f20208v;
                this.f20209w = i7;
                this.f20207u = 1.0f;
                if (i7 == 1) {
                    a(2);
                    c(true);
                } else if (i7 == 4) {
                    a(3);
                    c(false);
                }
                View.OnClickListener onClickListener = this.f20211y;
                if (onClickListener != null) {
                    onClickListener.onClick(this);
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setChecked(boolean z5) {
        int i6;
        if (z5) {
            i6 = 4;
        } else {
            i6 = 1;
        }
        if (i6 == this.f20208v) {
            return;
        }
        a(i6);
    }

    public void setDarkMode(boolean z5) {
        if (this.f20188K != z5) {
            this.f20188K = z5;
            b();
            invalidate();
        }
    }

    public void setEnable(boolean z5) {
        this.f20205s = z5;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.f20211y = onClickListener;
    }

    public void setOnSwitchChangeListener(g gVar) {
        this.f20196S = gVar;
    }
}
