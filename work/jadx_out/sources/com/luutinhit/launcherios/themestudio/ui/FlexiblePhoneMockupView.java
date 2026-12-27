package com.luutinhit.launcherios.themestudio.ui;

import B3.l;
import P3.c;
import P3.d;
import P3.n;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.core.LiquidGlassView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m3.C1957e;
import m3.w;

/* loaded from: classes.dex */
public class FlexiblePhoneMockupView extends FrameLayout {

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ int f20524d0 = 0;

    /* renamed from: A, reason: collision with root package name */
    public final int f20525A;

    /* renamed from: B, reason: collision with root package name */
    public final float f20526B;

    /* renamed from: C, reason: collision with root package name */
    public final float f20527C;

    /* renamed from: D, reason: collision with root package name */
    public final int f20528D;

    /* renamed from: E, reason: collision with root package name */
    public final int f20529E;

    /* renamed from: F, reason: collision with root package name */
    public float f20530F;

    /* renamed from: G, reason: collision with root package name */
    public float f20531G;

    /* renamed from: H, reason: collision with root package name */
    public float f20532H;

    /* renamed from: I, reason: collision with root package name */
    public float f20533I;

    /* renamed from: J, reason: collision with root package name */
    public float f20534J;

    /* renamed from: K, reason: collision with root package name */
    public float f20535K;

    /* renamed from: L, reason: collision with root package name */
    public float f20536L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f20537M;

    /* renamed from: N, reason: collision with root package name */
    public C1957e f20538N;

    /* renamed from: O, reason: collision with root package name */
    public LiquidGlassView f20539O;

    /* renamed from: P, reason: collision with root package name */
    public RealTimePreviewCanvasView f20540P;

    /* renamed from: Q, reason: collision with root package name */
    public final int[] f20541Q;

    /* renamed from: R, reason: collision with root package name */
    public final RectF f20542R;

    /* renamed from: S, reason: collision with root package name */
    public int f20543S;

    /* renamed from: T, reason: collision with root package name */
    public int f20544T;

    /* renamed from: U, reason: collision with root package name */
    public int f20545U;

    /* renamed from: V, reason: collision with root package name */
    public int f20546V;

    /* renamed from: W, reason: collision with root package name */
    public int f20547W;

    /* renamed from: a0, reason: collision with root package name */
    public int f20548a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f20549b0;

    /* renamed from: c0, reason: collision with root package name */
    public Bitmap f20550c0;

    /* renamed from: k, reason: collision with root package name */
    public final Paint f20551k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f20552l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f20553m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f20554n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f20555o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f20556p;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f20557q;

    /* renamed from: r, reason: collision with root package name */
    public final Path f20558r;

    /* renamed from: s, reason: collision with root package name */
    public final Path f20559s;

    /* renamed from: t, reason: collision with root package name */
    public final Path f20560t;

    /* renamed from: u, reason: collision with root package name */
    public final Path f20561u;

    /* renamed from: v, reason: collision with root package name */
    public final RectF f20562v;

    /* renamed from: w, reason: collision with root package name */
    public final RectF f20563w;

    /* renamed from: x, reason: collision with root package name */
    public final RectF f20564x;

    /* renamed from: y, reason: collision with root package name */
    public final RectF f20565y;

    /* renamed from: z, reason: collision with root package name */
    public final int f20566z;

    public FlexiblePhoneMockupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        WindowMetrics maximumWindowMetrics;
        Rect bounds;
        Paint paint = new Paint(1);
        this.f20551k = paint;
        Paint paint2 = new Paint(1);
        this.f20552l = paint2;
        Paint paint3 = new Paint(1);
        this.f20553m = paint3;
        Paint paint4 = new Paint(1);
        this.f20554n = paint4;
        Paint paint5 = new Paint(1);
        this.f20555o = paint5;
        Paint paint6 = new Paint(1);
        this.f20556p = paint6;
        Paint paint7 = new Paint(1);
        this.f20557q = paint7;
        this.f20558r = new Path();
        this.f20559s = new Path();
        this.f20560t = new Path();
        this.f20561u = new Path();
        this.f20562v = new RectF();
        this.f20563w = new RectF();
        this.f20564x = new RectF();
        this.f20565y = new RectF();
        this.f20527C = 0.45f;
        this.f20528D = 1080;
        this.f20529E = 2400;
        this.f20530F = 0.0f;
        this.f20531G = 0.0f;
        this.f20532H = 0.0f;
        this.f20533I = 0.0f;
        this.f20534J = 0.0f;
        this.f20535K = 0.0f;
        this.f20536L = 0.5f;
        this.f20537M = false;
        this.f20541Q = new int[2];
        this.f20542R = new RectF();
        this.f20543S = 0;
        this.f20544T = 0;
        this.f20545U = 50;
        this.f20546V = 62;
        this.f20547W = 45;
        this.f20548a0 = 0;
        this.f20549b0 = 0;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f20526B = context.getResources().getDisplayMetrics().density;
        this.f20566z = i.l(context, R.color.ts_phone_rim_light);
        int l2 = i.l(context, R.color.ts_phone_rim_dark);
        this.f20525A = l2;
        int l5 = i.l(context, R.color.ts_phone_bezel);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(1375731712);
        Paint.Style style2 = Paint.Style.STROKE;
        paint2.setStyle(style2);
        paint3.setStyle(style2);
        paint3.setColor(l5);
        paint4.setStyle(style2);
        paint4.setColor(1090519039);
        paint5.setStyle(style);
        paint5.setColor(-16382456);
        paint6.setStyle(style);
        paint6.setColor(-14931640);
        paint7.setStyle(style);
        paint7.setColor(l2);
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                if (Build.VERSION.SDK_INT >= 30) {
                    maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
                    bounds = maximumWindowMetrics.getBounds();
                    int width = bounds.width();
                    int height = bounds.height();
                    this.f20528D = Math.min(width, height);
                    this.f20529E = Math.max(width, height);
                } else {
                    Display defaultDisplay = windowManager.getDefaultDisplay();
                    if (defaultDisplay != null) {
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        defaultDisplay.getRealMetrics(displayMetrics);
                        this.f20528D = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
                        this.f20529E = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
                    }
                }
            }
        } catch (Throwable unused) {
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            this.f20528D = Math.max(1, Math.min(displayMetrics2.widthPixels, displayMetrics2.heightPixels));
            this.f20529E = Math.max(1, Math.max(displayMetrics2.widthPixels, displayMetrics2.heightPixels));
        }
        if (this.f20528D <= 0 || this.f20529E <= 0) {
            this.f20528D = 1080;
            this.f20529E = 2400;
        }
        this.f20527C = this.f20528D / this.f20529E;
    }

    public final void a(n nVar) {
        boolean z5;
        int i6 = this.f20543S;
        int i7 = nVar.f2561B;
        if (i6 != i7) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f20543S = i7;
        this.f20544T = nVar.f2582u;
        this.f20545U = nVar.f2584w;
        this.f20546V = nVar.f2585x;
        this.f20547W = nVar.f2586y;
        this.f20548a0 = nVar.e();
        this.f20549b0 = nVar.f2576o;
        e();
        if (z5) {
            requestLayout();
        }
        invalidate();
    }

    public final void b(int i6, int i7, RectF rectF) {
        float f6;
        boolean z5 = true;
        if (this.f20543S != 1) {
            z5 = false;
        }
        float f7 = i7;
        float f8 = 0.104f * f7;
        float f9 = 0.0f;
        if (z5) {
            f6 = 0.0f;
        } else {
            f6 = 0.022f * f7;
        }
        if (!z5) {
            f9 = 0.042f * i6;
        }
        float f10 = f7 - f6;
        rectF.set(f9, f10 - f8, i6 - f9, f10);
    }

    public final float c(int i6) {
        float f6 = this.f20526B;
        float f7 = i6;
        return Math.max(f6 * 2.6f, f7 * 0.022f) + Math.max(1.5f * f6, 0.012f * f7);
    }

    public final void d() {
        Bitmap bitmap;
        if (this.f20538N != null && (bitmap = this.f20550c0) != null && !bitmap.isRecycled()) {
            RectF rectF = this.f20562v;
            int round = Math.round(rectF.width());
            int round2 = Math.round(rectF.height());
            if (round > 0 && round2 > 0) {
                int[] iArr = this.f20541Q;
                getLocationOnScreen(iArr);
                this.f20538N.f(this.f20550c0, Math.round(rectF.left) + iArr[0], Math.round(rectF.top) + iArr[1], round, round2);
                LiquidGlassView liquidGlassView = this.f20539O;
                if (liquidGlassView != null && liquidGlassView.getVisibility() == 0) {
                    this.f20539O.b0();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f6;
        float f7;
        d dVar;
        boolean z5;
        float f8;
        float f9;
        int i6;
        float f10;
        Canvas canvas2 = canvas;
        if (getWidth() > 0 && getHeight() > 0) {
            canvas2.drawPath(this.f20558r, this.f20551k);
            float f11 = this.f20532H;
            RectF rectF = this.f20563w;
            Paint paint = this.f20557q;
            canvas2.drawRoundRect(rectF, f11, f11, paint);
            canvas2.drawRoundRect(this.f20564x, f11, f11, paint);
            canvas2.drawRoundRect(this.f20565y, f11, f11, paint);
            int save = canvas2.save();
            Path path = this.f20561u;
            canvas2.clipPath(path);
            super.dispatchDraw(canvas);
            if (this.f20540P != null && this.f20543S != 2) {
                int round = Math.round(c(getWidth()));
                int save2 = canvas2.save();
                float f12 = round;
                canvas2.translate(f12, f12);
                RealTimePreviewCanvasView realTimePreviewCanvasView = this.f20540P;
                int width = realTimePreviewCanvasView.getWidth();
                int height = realTimePreviewCanvasView.getHeight();
                if (width > 0 && height > 0 && realTimePreviewCanvasView.f20624d0 != 2 && (dVar = realTimePreviewCanvasView.f20627h0) != null) {
                    ArrayList arrayList = dVar.f2512b;
                    if (!arrayList.isEmpty()) {
                        if (realTimePreviewCanvasView.f20624d0 == 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        float f13 = height;
                        float f14 = 0.104f * f13;
                        if (z5) {
                            f8 = 0.0f;
                        } else {
                            f8 = 0.022f * f13;
                        }
                        if (z5) {
                            f9 = 0.0f;
                        } else {
                            f9 = width * 0.042f;
                        }
                        float f15 = (f13 - f8) - f14;
                        float f16 = (width - f9) - f9;
                        f6 = 0.12f;
                        int min = Math.min(4, arrayList.size());
                        f7 = 0.0f;
                        float min2 = Math.min(1.06f, realTimePreviewCanvasView.f20613P / 100.0f) * Math.min(0.72f * f14, (f16 / 4.0f) * 0.7f);
                        realTimePreviewCanvasView.i(realTimePreviewCanvasView.f20602E, min2, true);
                        realTimePreviewCanvasView.j(min2);
                        realTimePreviewCanvasView.h();
                        float f17 = (f16 - (0.24f * f14)) / min;
                        float f18 = (f14 * 0.12f) + f9;
                        float f19 = (f14 * 0.5f) + f15;
                        int i7 = 0;
                        while (i7 < min) {
                            float f20 = min2 * 0.5f;
                            float f21 = (((i7 + 0.5f) * f17) + f18) - f20;
                            float f22 = f19 - f20;
                            c cVar = (c) arrayList.get(i7);
                            if (cVar.f2506a == 1) {
                                i6 = i7;
                                f10 = min2;
                                realTimePreviewCanvasView.f(canvas2, f21, f22, f10, cVar.f2510f, true, i6 + 100);
                                canvas2 = canvas;
                            } else {
                                i6 = i7;
                                f10 = min2;
                                canvas2 = canvas;
                                realTimePreviewCanvasView.g(canvas2, f21, f22, f10, cVar.e, true, i6 + 100);
                            }
                            i7 = i6 + 1;
                            min2 = f10;
                        }
                        canvas2.restoreToCount(save2);
                    }
                }
                f6 = 0.12f;
                f7 = 0.0f;
                canvas2.restoreToCount(save2);
            } else {
                f6 = 0.12f;
                f7 = 0.0f;
            }
            canvas2.restoreToCount(save);
            canvas2.drawPath(this.f20560t, this.f20553m);
            canvas2.drawPath(this.f20559s, this.f20552l);
            canvas2.drawPath(path, this.f20554n);
            float f23 = this.f20535K;
            if (f23 > f7) {
                canvas2.drawCircle(this.f20533I, this.f20534J, f23, this.f20555o);
                float f24 = this.f20533I;
                float f25 = this.f20535K;
                canvas2.drawCircle((0.16f * f25) + f24, this.f20534J - (f25 * f6), f25 * 0.34f, this.f20556p);
                return;
            }
            return;
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        float f6;
        float f7;
        float min;
        LiquidGlassView liquidGlassView = this.f20539O;
        if (liquidGlassView == null) {
            return;
        }
        if (this.f20543S == 2) {
            liquidGlassView.setVisibility(8);
            return;
        }
        liquidGlassView.setVisibility(0);
        this.f20539O.setExplicitGlassStyle(this.f20544T);
        this.f20539O.setExplicitOverlayColor(this.f20548a0);
        this.f20539O.setExplicitSeasonalOverlay(this.f20549b0);
        this.f20539O.setHighlightAngle(this.f20547W);
        int i6 = this.f20545U;
        if (i6 <= 50) {
            f6 = ((i6 / 50.0f) * 0.65f) + 0.35f;
        } else {
            f6 = (((i6 - 50) / 50.0f) * 0.65f) + 1.0f;
        }
        int i7 = this.f20546V;
        if (i7 <= 62) {
            f7 = ((i7 / 62.0f) * 0.65f) + 0.35f;
        } else {
            f7 = 1.0f + (((i7 - 62) / 38.0f) * 0.55f);
        }
        this.f20539O.setRefractionHeightFraction(Math.max(0.03f, Math.min(0.65f, f6 * 0.28f)));
        this.f20539O.setRefractionAmountFraction(Math.max(0.03f, Math.min(0.75f, f7 * 0.34f)));
        float height = this.f20542R.height();
        if (this.f20543S == 1) {
            min = 0.0f;
        } else {
            min = Math.min(height * 0.36f, this.f20526B * 22.0f);
        }
        this.f20539O.setCornerRadius(Math.max(0.0f, min));
        this.f20539O.b0();
        this.f20539O.invalidate();
    }

    public final void f() {
        float f6;
        float width = getWidth();
        if (width <= 0.0f) {
            return;
        }
        if (this.f20537M) {
            f6 = this.f20536L;
        } else {
            f6 = 0.5f;
        }
        RectF rectF = this.f20562v;
        this.f20533I = (rectF.width() * f6) + rectF.left;
        float max = Math.max(this.f20526B * 3.2f, width * 0.023f);
        this.f20535K = max;
        this.f20534J = (max * 2.15f) + rectF.top;
    }

    public int getRealHeightPx() {
        return this.f20529E;
    }

    public int getRealWidthPx() {
        return this.f20528D;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
    
        r0 = r5.getDisplayCutout();
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        DisplayCutout displayCutout;
        List boundingRects;
        Rect rect;
        if (Build.VERSION.SDK_INT >= 28 && windowInsets != null && displayCutout != null && this.f20528D > 0) {
            boundingRects = displayCutout.getBoundingRects();
            Iterator it = boundingRects.iterator();
            while (true) {
                if (it.hasNext()) {
                    rect = (Rect) it.next();
                    if (rect.top <= 40 && rect.width() > 0 && rect.height() > 0) {
                        break;
                    }
                } else {
                    rect = null;
                    break;
                }
            }
            if (rect != null) {
                float exactCenterX = rect.exactCenterX() / this.f20528D;
                if (exactCenterX > 0.1f && exactCenterX < 0.9f) {
                    this.f20536L = exactCenterX;
                    this.f20537M = true;
                    f();
                    invalidate();
                }
            }
        }
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10 = i8 - i6;
        int i11 = i9 - i7;
        if (i10 > 0 && i11 > 0) {
            int round = Math.round(c(i10));
            int i12 = round * 2;
            int max = Math.max(1, i10 - i12);
            int max2 = Math.max(1, i11 - i12);
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                if (childAt.getVisibility() != 8) {
                    if (childAt == this.f20539O) {
                        RectF rectF = this.f20542R;
                        b(max, max2, rectF);
                        int round2 = Math.round(rectF.left) + round;
                        int round3 = Math.round(rectF.top) + round;
                        childAt.layout(round2, round3, Math.max(round2, Math.round(rectF.right) + round), Math.max(round3, Math.round(rectF.bottom) + round));
                    } else {
                        childAt.layout(round, round, Math.max(round, i10 - round), Math.max(round, i11 - round));
                    }
                }
            }
            if (this.f20539O != null) {
                post(new l(2, this));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mode != 0 && mode2 != 0 && size > 0 && size2 > 0) {
            float f6 = this.f20527C;
            float f7 = size / f6;
            float f8 = size2;
            if (f7 <= f8) {
                size2 = Math.round(f7);
            } else {
                size = Math.round(f8 * f6);
            }
        } else if (mode != 0 && size > 0) {
            size2 = Math.round(size / this.f20527C);
        } else if (mode2 != 0 && size2 > 0) {
            size = Math.round(size2 * this.f20527C);
        }
        int round = Math.round(c(size)) * 2;
        int max = Math.max(1, size - round);
        int max2 = Math.max(1, size2 - round);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max2, 1073741824);
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                if (childAt == this.f20539O) {
                    RectF rectF = this.f20542R;
                    b(max, max2, rectF);
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round(rectF.width())), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round(rectF.height())), 1073741824));
                } else {
                    childAt.measure(makeMeasureSpec, makeMeasureSpec2);
                }
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 > 0 && i7 > 0) {
            float f6 = this.f20526B;
            float f7 = i6;
            this.f20531G = Math.max(1.5f * f6, 0.012f * f7);
            this.f20530F = Math.max(2.6f * f6, 0.022f * f7);
            this.f20532H = Math.max(1.2f * f6, 0.01f * f7);
            float f8 = this.f20531G + this.f20530F;
            float min = Math.min(0.145f * f7, 32.0f * f6);
            float max = Math.max(6.0f * f6, min - (0.85f * f8));
            float f9 = this.f20531G;
            float f10 = (this.f20530F * 0.5f) + f9;
            float max2 = Math.max(4.0f, min - f9);
            float f11 = this.f20531G * 0.5f;
            RectF rectF = this.f20562v;
            float f12 = i7;
            rectF.set(f8, f8, Math.max(f8, f7 - f8), Math.max(f8, f12 - f8));
            Path path = this.f20558r;
            float f13 = this.f20531G;
            w.b(path, f13, f13 * 2.2f, f7 - f13, (1.4f * f13) + f12, min, min);
            float max3 = Math.max(4.0f, min - f11);
            w.b(this.f20559s, f11, f11, f7 - f11, f12 - f11, max3, max3);
            w.b(this.f20560t, f10, f10, f7 - f10, f12 - f10, max2, max2);
            w.b(this.f20561u, rectF.left, rectF.top, rectF.right, rectF.bottom, max, max);
            Paint paint = this.f20552l;
            paint.setStrokeWidth(this.f20531G);
            int i10 = this.f20525A;
            int i11 = this.f20566z;
            paint.setShader(new LinearGradient(0.0f, 0.0f, f7, f12, new int[]{i11, i10, i11, -14671320, i11}, new float[]{0.0f, 0.25f, 0.5f, 0.78f, 1.0f}, Shader.TileMode.CLAMP));
            this.f20553m.setStrokeWidth(this.f20530F + 0.6f);
            this.f20554n.setStrokeWidth(Math.max(0.75f, f6 * 0.6f));
            float f14 = 0.37f * f12;
            this.f20563w.set(f7 - 0.5f, 0.27f * f12, f7 + this.f20532H, f14);
            this.f20564x.set(-this.f20532H, 0.21f * f12, 0.5f, 0.28f * f12);
            this.f20565y.set(-this.f20532H, 0.3f * f12, 0.5f, f14);
            f();
        }
    }

    public void setDemoGlassBackdrop(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f20550c0 = bitmap;
            d();
            invalidate();
        }
    }
}
