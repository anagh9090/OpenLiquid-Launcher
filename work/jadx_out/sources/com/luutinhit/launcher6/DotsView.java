package com.luutinhit.launcher6;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class DotsView extends View {

    /* renamed from: A, reason: collision with root package name */
    public boolean f16703A;

    /* renamed from: B, reason: collision with root package name */
    public long f16704B;

    /* renamed from: C, reason: collision with root package name */
    public int f16705C;

    /* renamed from: D, reason: collision with root package name */
    public int f16706D;

    /* renamed from: E, reason: collision with root package name */
    public int f16707E;

    /* renamed from: F, reason: collision with root package name */
    public int f16708F;

    /* renamed from: G, reason: collision with root package name */
    public float f16709G;

    /* renamed from: H, reason: collision with root package name */
    public float f16710H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f16711I;

    /* renamed from: k, reason: collision with root package name */
    public final Paint f16712k;

    /* renamed from: l, reason: collision with root package name */
    public final int f16713l;

    /* renamed from: m, reason: collision with root package name */
    public final int f16714m;

    /* renamed from: n, reason: collision with root package name */
    public final int[] f16715n;

    /* renamed from: o, reason: collision with root package name */
    public final float[] f16716o;

    /* renamed from: p, reason: collision with root package name */
    public final float[] f16717p;

    /* renamed from: q, reason: collision with root package name */
    public final float[] f16718q;

    /* renamed from: r, reason: collision with root package name */
    public final float[] f16719r;

    /* renamed from: s, reason: collision with root package name */
    public final float[] f16720s;

    /* renamed from: t, reason: collision with root package name */
    public final float[] f16721t;

    /* renamed from: u, reason: collision with root package name */
    public final float[] f16722u;

    /* renamed from: v, reason: collision with root package name */
    public final float[] f16723v;

    /* renamed from: w, reason: collision with root package name */
    public int f16724w;

    /* renamed from: x, reason: collision with root package name */
    public int f16725x;

    /* renamed from: y, reason: collision with root package name */
    public int f16726y;

    /* renamed from: z, reason: collision with root package name */
    public int f16727z;

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint(1);
        this.f16712k = paint;
        this.f16715n = new int[8];
        this.f16716o = new float[8];
        this.f16717p = new float[8];
        this.f16718q = new float[8];
        this.f16719r = new float[8];
        this.f16720s = new float[8];
        this.f16721t = new float[8];
        this.f16722u = new float[8];
        this.f16723v = new float[8];
        this.f16711I = false;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_size);
        this.f16713l = dimensionPixelSize;
        this.f16714m = dimensionPixelSize + (getResources().getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_margin) << 1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        setWillNotDraw(false);
        setImportantForAccessibility(2);
    }

    public static float b(float f6, float f7, float f8) {
        return w3.a0.a(f7, f6, f8, f6);
    }

    public static int g(int i6, int i7) {
        if (i7 > 0 && i6 >= 0 && i6 < i7) {
            return Math.min(5, i7 - i6);
        }
        return 0;
    }

    public final float a(long j6) {
        float min;
        if (!this.f16703A) {
            return 1.0f;
        }
        long j7 = j6 - this.f16704B;
        if (j7 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j7) / 2.0E8f);
        }
        if (min >= 1.0f) {
            for (int i6 = 0; i6 < this.f16727z; i6++) {
                this.f16716o[i6] = this.f16717p[i6];
                this.f16718q[i6] = this.f16719r[i6];
                this.f16720s[i6] = this.f16721t[i6];
                this.f16722u[i6] = this.f16723v[i6];
            }
            this.f16703A = false;
            this.f16704B = 0L;
            return 1.0f;
        }
        float f6 = 1.0f - min;
        return 1.0f - (f6 * f6);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        int min;
        int min2;
        int g;
        int i6;
        float f6;
        this.f16703A = false;
        this.f16704B = 0L;
        int i7 = this.f16724w;
        if (i7 == 0) {
            this.f16725x = 0;
            this.f16726y = 0;
            this.f16727z = 0;
            return;
        }
        int i8 = this.f16725x;
        int i9 = i7 - 1;
        if (i8 < 0) {
            min = 0;
        } else {
            min = Math.min(i8, i9);
        }
        this.f16725x = min;
        int i10 = this.f16724w;
        if (i10 > 5) {
            int i11 = this.f16726y;
            int i12 = i10 - 5;
            if (i11 >= 0) {
                min2 = Math.min(i11, i12);
                this.f16726y = min2;
                g = g(min2, this.f16724w);
                this.f16727z = g;
                for (i6 = 0; i6 < g; i6++) {
                    int i13 = this.f16726y + i6;
                    float h6 = h(i6, g);
                    float d6 = d(i13, i6, this.f16726y, this.f16725x, g);
                    if (i13 == this.f16725x) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.5019608f;
                    }
                    this.f16715n[i6] = i13;
                    this.f16717p[i6] = h6;
                    this.f16716o[i6] = h6;
                    this.f16719r[i6] = d6;
                    this.f16718q[i6] = d6;
                    this.f16721t[i6] = f6;
                    this.f16720s[i6] = f6;
                    this.f16723v[i6] = 1.0f;
                    this.f16722u[i6] = 1.0f;
                }
            }
        }
        min2 = 0;
        this.f16726y = min2;
        g = g(min2, this.f16724w);
        this.f16727z = g;
        while (i6 < g) {
        }
    }

    public final float d(int i6, int i7, int i8, int i9, int i10) {
        int i11;
        boolean z5;
        if (i6 != i9 && (i11 = this.f16724w) > 5) {
            boolean z6 = false;
            if (i7 == 0 && i8 > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (i7 == i10 - 1 && i8 + i10 < i11) {
                z6 = true;
            }
            if (z5 || z6) {
                return 0.5f;
            }
        }
        return 1.0f;
    }

    public final void e() {
        this.f16709G = (((getHeight() - this.f16707E) - this.f16708F) * 0.5f) + this.f16707E;
        this.f16710H = this.f16713l * 0.5f;
    }

    public final void f() {
        this.f16705C = getPaddingLeft();
        this.f16706D = getPaddingRight();
        this.f16707E = getPaddingTop();
        this.f16708F = getPaddingBottom();
    }

    public final float h(int i6, int i7) {
        float f6;
        float width = (((getWidth() - this.f16705C) - this.f16706D) * 0.5f) + this.f16705C;
        if (i7 <= 0) {
            return width;
        }
        int i8 = i7 - 1;
        int i9 = this.f16714m;
        float f7 = width - ((i8 * i9) * 0.5f);
        if (getLayoutDirection() == 1) {
            f6 = (i8 - i6) * i9;
        } else {
            f6 = i6 * i9;
        }
        return f7 + f6;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f16727z == 0) {
            return;
        }
        float a6 = a(System.nanoTime());
        if (this.f16703A) {
            postInvalidateOnAnimation();
        }
        int i6 = 0;
        while (true) {
            int i7 = this.f16727z;
            Paint paint = this.f16712k;
            if (i6 < i7) {
                float b2 = b(this.f16722u[i6], this.f16723v[i6], a6);
                if (b2 > 0.001f) {
                    float b6 = b(this.f16720s[i6], this.f16721t[i6], a6) * b2;
                    if (b6 > 0.001f) {
                        paint.setAlpha((int) ((b6 * 255.0f) + 0.5f));
                        canvas.drawCircle(b(this.f16716o[i6], this.f16717p[i6], a6), this.f16709G, this.f16710H * b(this.f16718q[i6], this.f16719r[i6], a6), paint);
                    }
                }
                i6++;
            } else {
                paint.setAlpha(255);
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (z5) {
            f();
            e();
        }
        if (z5 || this.f16711I) {
            this.f16711I = false;
            if (this.f16724w > 0) {
                c();
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        f();
        int g = g(this.f16726y, this.f16724w);
        int i9 = this.f16705C + this.f16706D;
        int i10 = this.f16713l;
        if (g == 0) {
            i8 = 0;
        } else {
            i8 = ((g - 1) * this.f16714m) + i10;
        }
        int i11 = i9 + i8;
        int i12 = this.f16707E + this.f16708F;
        if (g == 0) {
            i10 = 0;
        }
        setMeasuredDimension(View.resolveSizeAndState(i11, i6, 0), View.resolveSizeAndState(i12 + i10, i7, 0));
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        this.f16711I = true;
        requestLayout();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        f();
        e();
        if (this.f16724w > 0) {
            c();
            invalidate();
        }
    }
}
