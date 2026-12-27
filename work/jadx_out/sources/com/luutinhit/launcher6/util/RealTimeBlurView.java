package com.luutinhit.launcher6.util;

import E3.c;
import P.d;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import com.google.android.renderscript.Toolkit;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.appslibrary.t;
import com.luutinhit.launcherios.g;
import k0.AbstractC1854a;
import l3.C1893f;
import m3.n;
import r0.AbstractC2055J;
import w3.C2189k;
import w3.InterfaceC2190l;
import w3.c0;

/* loaded from: classes.dex */
public class RealTimeBlurView extends View implements InterfaceC2190l {

    /* renamed from: h0, reason: collision with root package name */
    public static volatile Boolean f19249h0;

    /* renamed from: i0, reason: collision with root package name */
    public static volatile Boolean f19250i0;

    /* renamed from: A, reason: collision with root package name */
    public View[] f19251A;

    /* renamed from: B, reason: collision with root package name */
    public int f19252B;

    /* renamed from: C, reason: collision with root package name */
    public int f19253C;

    /* renamed from: D, reason: collision with root package name */
    public float f19254D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f19255E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f19256F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f19257G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f19258H;

    /* renamed from: I, reason: collision with root package name */
    public float f19259I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f19260J;

    /* renamed from: K, reason: collision with root package name */
    public Bitmap f19261K;

    /* renamed from: L, reason: collision with root package name */
    public c0 f19262L;

    /* renamed from: M, reason: collision with root package name */
    public Bitmap f19263M;

    /* renamed from: N, reason: collision with root package name */
    public Bitmap f19264N;

    /* renamed from: O, reason: collision with root package name */
    public Bitmap f19265O;

    /* renamed from: P, reason: collision with root package name */
    public Bitmap f19266P;

    /* renamed from: Q, reason: collision with root package name */
    public Bitmap f19267Q;

    /* renamed from: R, reason: collision with root package name */
    public Bitmap f19268R;

    /* renamed from: S, reason: collision with root package name */
    public Canvas f19269S;

    /* renamed from: T, reason: collision with root package name */
    public Canvas f19270T;

    /* renamed from: U, reason: collision with root package name */
    public Canvas f19271U;

    /* renamed from: V, reason: collision with root package name */
    public int f19272V;

    /* renamed from: W, reason: collision with root package name */
    public int f19273W;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f19274a0;

    /* renamed from: b0, reason: collision with root package name */
    public Bitmap f19275b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f19276c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f19277d0;

    /* renamed from: e0, reason: collision with root package name */
    public float f19278e0;
    public boolean f0;

    /* renamed from: g0, reason: collision with root package name */
    public final RectF f19279g0;

    /* renamed from: k, reason: collision with root package name */
    public final Paint f19280k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f19281l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f19282m;

    /* renamed from: n, reason: collision with root package name */
    public final Rect f19283n;

    /* renamed from: o, reason: collision with root package name */
    public final Rect f19284o;

    /* renamed from: p, reason: collision with root package name */
    public final RectF f19285p;

    /* renamed from: q, reason: collision with root package name */
    public final Matrix f19286q;

    /* renamed from: r, reason: collision with root package name */
    public final float[] f19287r;

    /* renamed from: s, reason: collision with root package name */
    public final float f19288s;

    /* renamed from: t, reason: collision with root package name */
    public int f19289t;

    /* renamed from: u, reason: collision with root package name */
    public int f19290u;

    /* renamed from: v, reason: collision with root package name */
    public float f19291v;

    /* renamed from: w, reason: collision with root package name */
    public float f19292w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f19293x;

    /* renamed from: y, reason: collision with root package name */
    public View f19294y;

    /* renamed from: z, reason: collision with root package name */
    public BlurSourceFrameLayout f19295z;

    public RealTimeBlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19280k = new Paint(2);
        this.f19281l = new Paint(2);
        Paint paint = new Paint(1);
        this.f19282m = paint;
        this.f19283n = new Rect();
        this.f19284o = new Rect();
        this.f19285p = new RectF();
        this.f19286q = new Matrix();
        this.f19287r = new float[2];
        this.f19291v = 0.8f;
        this.f19254D = 1.0f;
        this.f19255E = true;
        this.f19256F = true;
        this.f19257G = true;
        this.f19258H = true;
        this.f19274a0 = false;
        this.f19276c0 = 0;
        this.f19277d0 = 0;
        this.f19278e0 = 0.0f;
        this.f0 = false;
        this.f19279g0 = new RectF();
        Resources resources = getResources();
        this.f19288s = Math.max(1.0f, resources.getDisplayMetrics().density * 16.0f);
        int integer = resources.getInteger(R.integer.default_blur_radius);
        int integer2 = resources.getInteger(R.integer.default_downsample_factor);
        int color = resources.getColor(R.color.default_overlay_color);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20323v);
        try {
            setBlurRadius(obtainStyledAttributes.getInt(0, integer));
            setDownSampleFactor(obtainStyledAttributes.getInt(1, integer2));
            setOverlayColor(obtainStyledAttributes.getColor(2, color));
            setTransparentPercent(obtainStyledAttributes.getFloat(8, 0.8f));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static boolean b() {
        Boolean bool = f19250i0;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z5 = false;
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                String h6 = n.h();
                if (h6 != null && !h6.isEmpty()) {
                    d.u();
                    RuntimeShader c6 = d.c(h6);
                    c6.setFloatUniform("uFade", 100.0f, 0.05f, 100.0f, 0.12f);
                    RenderEffect.createRuntimeShaderEffect(c6, "content");
                    z5 = true;
                }
            } catch (Throwable unused) {
            }
        }
        f19250i0 = Boolean.valueOf(z5);
        return z5;
    }

    public static Bitmap c(int i6, float f6, int i7) {
        Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        float f7 = i7;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, f7, 0.0f, f7 * f6, 0, -16777216, tileMode));
        float f8 = i6;
        canvas.drawRect(0.0f, 0.0f, f8, f7, paint);
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint2.setShader(new LinearGradient(f8, 0.0f, (11.0f * f8) / 12.0f, 0.0f, 0, -16777216, tileMode));
        canvas.drawRect(0.0f, 0.0f, f8, f7, paint2);
        paint2.setShader(new LinearGradient(0.0f, 0.0f, f8 / 12.0f, 0.0f, 0, -16777216, tileMode));
        canvas.drawRect(0.0f, 0.0f, f8, f7, paint2);
        return createBitmap;
    }

    public static float d(ViewGroup viewGroup, float f6, int i6, int i7) {
        float d6;
        int i8 = 0;
        if (viewGroup instanceof RecyclerView) {
            int childCount = viewGroup.getChildCount();
            float f7 = 0.0f;
            while (i8 < childCount) {
                View childAt = viewGroup.getChildAt(i8);
                if (childAt != null && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.01f && !i(childAt)) {
                    float translationY = childAt.getTranslationY() + childAt.getTop() + f6;
                    float translationY2 = childAt.getTranslationY() + childAt.getBottom() + f6;
                    float f8 = i6;
                    if (translationY < f8 && translationY2 > 0.0f) {
                        float min = Math.min(f8, translationY2) - Math.max(0.0f, translationY);
                        if (min > f7) {
                            f7 = min;
                        }
                    }
                }
                i8++;
            }
            return f7;
        }
        float scrollY = f6 - viewGroup.getScrollY();
        int childCount2 = viewGroup.getChildCount();
        float f9 = 0.0f;
        while (i8 < childCount2) {
            View childAt2 = viewGroup.getChildAt(i8);
            if (childAt2 != null && childAt2.getVisibility() == 0 && childAt2.getAlpha() > 0.01f && !i(childAt2)) {
                float translationY3 = childAt2.getTranslationY() + childAt2.getTop() + scrollY;
                float translationY4 = childAt2.getTranslationY() + childAt2.getBottom() + scrollY;
                float f10 = i6;
                if ((translationY3 < f10 && translationY4 > 0.0f) || ((childAt2 instanceof ViewGroup) && !((ViewGroup) childAt2).getClipChildren())) {
                    if (!(childAt2 instanceof RecyclerView) && (i7 != 0 || childCount2 != 1 || !(childAt2 instanceof ViewGroup) || childAt2.getBackground() != null)) {
                        if (translationY3 < f10 && translationY4 > 0.0f) {
                            d6 = Math.min(f10, translationY4) - Math.max(0.0f, translationY3);
                            if (d6 <= f9) {
                            }
                            f9 = d6;
                        }
                    } else {
                        d6 = d((ViewGroup) childAt2, translationY3, i6, i7 + 1);
                        if (d6 <= f9) {
                        }
                        f9 = d6;
                    }
                }
            }
            i8++;
        }
        return f9;
    }

    public static boolean h(ViewGroup viewGroup, int i6) {
        if (viewGroup instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) viewGroup;
            for (int i7 = 0; i7 < recyclerView.getItemDecorationCount(); i7++) {
                AbstractC2055J V5 = recyclerView.V(i7);
                if (!(V5 instanceof t) && !(V5 instanceof c) && !(V5 instanceof o3.g)) {
                    return true;
                }
            }
            return false;
        }
        if (i6 >= 2) {
            return false;
        }
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = viewGroup.getChildAt(i8);
            if ((childAt instanceof ViewGroup) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.01f && (((childAt instanceof RecyclerView) || (i6 == 0 && childCount == 1 && childAt.getBackground() == null)) && h((ViewGroup) childAt, i6 + 1))) {
                return true;
            }
        }
        return false;
    }

    public static boolean i(View view) {
        if (view.getClass() == View.class && view.getBackground() == null) {
            return true;
        }
        return false;
    }

    @Override // w3.InterfaceC2190l
    public final void a() {
        if (this.f19254D > 0.0f && !this.f19255E) {
            this.f19255E = true;
            invalidate();
        }
    }

    public final boolean e(View view, float[] fArr) {
        if (this.f19294y != null) {
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (true) {
                View view2 = this.f19294y;
                if (view != view2) {
                    float translationX = view.getTranslationX() + view.getLeft() + f6;
                    float translationY = view.getTranslationY() + view.getTop() + f7;
                    Object parent = view.getParent();
                    if (!(parent instanceof View)) {
                        break;
                    }
                    view = (View) parent;
                    f6 = translationX - view.getScrollX();
                    f7 = translationY - view.getScrollY();
                } else if (view == view2) {
                    fArr[0] = f6;
                    fArr[1] = f7;
                    return true;
                }
            }
        }
        return false;
    }

    public final void f(ViewGroup viewGroup, float f6, float f7, float f8, int i6) {
        if (this.f19269S != null) {
            if (viewGroup instanceof RecyclerView) {
                int childCount = viewGroup.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = viewGroup.getChildAt(i7);
                    if (childAt != null && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.01f && !i(childAt)) {
                        float translationY = childAt.getTranslationY() + childAt.getTop() + f7;
                        float translationY2 = childAt.getTranslationY() + childAt.getBottom() + f7;
                        if (translationY < f8 && translationY2 > 0.0f) {
                            int save = this.f19269S.save();
                            this.f19269S.translate(childAt.getTranslationX() + childAt.getLeft() + f6, translationY);
                            childAt.draw(this.f19269S);
                            this.f19269S.restoreToCount(save);
                        }
                    }
                }
                return;
            }
            float scrollX = f6 - viewGroup.getScrollX();
            float scrollY = f7 - viewGroup.getScrollY();
            int childCount2 = viewGroup.getChildCount();
            for (int i8 = 0; i8 < childCount2; i8++) {
                View childAt2 = viewGroup.getChildAt(i8);
                if (childAt2 != null && childAt2.getVisibility() == 0 && childAt2.getAlpha() > 0.01f && !i(childAt2)) {
                    float translationY3 = childAt2.getTranslationY() + childAt2.getTop() + scrollY;
                    float translationY4 = childAt2.getTranslationY() + childAt2.getBottom() + scrollY;
                    if ((translationY3 < f8 && translationY4 > 0.0f) || ((childAt2 instanceof ViewGroup) && !((ViewGroup) childAt2).getClipChildren())) {
                        float left = childAt2.getLeft() + scrollX + childAt2.getTranslationX();
                        if (!(childAt2 instanceof RecyclerView) && (i6 != 0 || childCount2 != 1 || !(childAt2 instanceof ViewGroup) || childAt2.getBackground() != null)) {
                            int save2 = this.f19269S.save();
                            this.f19269S.translate(left, translationY3);
                            childAt2.draw(this.f19269S);
                            this.f19269S.restoreToCount(save2);
                        } else {
                            f((ViewGroup) childAt2, left, translationY3, f8, i6 + 1);
                        }
                    }
                }
            }
        }
    }

    public final void g(int i6) {
        int max;
        int i7;
        Bitmap bitmap = this.f19261K;
        C1893f c1893f = null;
        if (bitmap != null && !bitmap.isRecycled()) {
            Bitmap bitmap2 = this.f19267Q;
            if (bitmap2 != null && !bitmap2.isRecycled() && this.f19268R == this.f19261K && this.f19267Q.getWidth() == this.f19272V && this.f19267Q.getHeight() == this.f19273W) {
                return;
            }
            Bitmap bitmap3 = this.f19267Q;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            this.f19267Q = Bitmap.createBitmap(this.f19272V, this.f19273W, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f19267Q);
            int width = this.f19261K.getWidth();
            int height = this.f19261K.getHeight();
            Launcher k5 = C1893f.k();
            if (k5 != null) {
                c1893f = k5.getBlurWallpaperProvider();
            }
            if (c1893f != null && c1893f.m() > 0 && c1893f.l() > 0 && width > 0 && height > 0 && (i7 = this.f19252B) > 0 && i6 > 0) {
                float f6 = this.f19272V / i7;
                float f7 = this.f19273W / i6;
                this.f19286q.reset();
                this.f19286q.setScale((c1893f.m() / width) * f6, (c1893f.l() / height) * f7);
                this.f19286q.postTranslate(c1893f.f22320l * f6, c1893f.f22321m * f7);
                canvas.drawBitmap(this.f19261K, this.f19286q, this.f19281l);
            } else {
                View view = this.f19294y;
                if (view != null && view.getHeight() > i6) {
                    max = this.f19294y.getHeight();
                } else {
                    max = Math.max(i6, height);
                }
                this.f19283n.set(0, 0, width, Math.min(height, Math.max(1, Math.round((i6 / Math.max(1.0f, max)) * height))));
                this.f19284o.set(0, 0, this.f19272V, this.f19273W);
                canvas.drawBitmap(this.f19261K, this.f19283n, this.f19284o, this.f19281l);
            }
            this.f19268R = this.f19261K;
            return;
        }
        Bitmap bitmap4 = this.f19267Q;
        if (bitmap4 != null) {
            bitmap4.recycle();
            this.f19267Q = null;
        }
        this.f19268R = null;
    }

    public final void j() {
        float f6 = this.f19254D;
        if (o(false)) {
            this.f19255E = true;
            invalidate();
        } else if (f6 > 0.0f) {
            this.f19255E = false;
            invalidate();
        }
    }

    public final void k() {
        Bitmap bitmap = this.f19263M;
        if (bitmap != null) {
            bitmap.recycle();
            this.f19263M = null;
        }
        Bitmap bitmap2 = this.f19264N;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.f19264N = null;
        }
        Bitmap bitmap3 = this.f19265O;
        if (bitmap3 != null) {
            bitmap3.recycle();
            this.f19265O = null;
        }
        Bitmap bitmap4 = this.f19266P;
        if (bitmap4 != null) {
            bitmap4.recycle();
            this.f19266P = null;
        }
        Bitmap bitmap5 = this.f19267Q;
        if (bitmap5 != null) {
            bitmap5.recycle();
            this.f19267Q = null;
        }
        this.f19268R = null;
        this.f19269S = null;
        this.f19270T = null;
        this.f19271U = null;
        this.f19274a0 = false;
    }

    public final void l() {
        c0 c0Var;
        if (Build.VERSION.SDK_INT >= 31 && (c0Var = this.f19262L) != null) {
            c0Var.h();
        }
        this.f19275b0 = null;
        this.f0 = false;
        k();
        BlurSourceFrameLayout blurSourceFrameLayout = this.f19295z;
        if (blurSourceFrameLayout != null) {
            blurSourceFrameLayout.setCaptureEnabled(false);
        }
    }

    public final void m(Bitmap bitmap, int i6, int i7, float f6, boolean z5) {
        c0 c0Var;
        boolean z6 = false;
        if (z5 && bitmap != null && !bitmap.isRecycled() && i6 > 0 && i7 > 0) {
            boolean z7 = this.f0;
            if (!z7 || this.f19275b0 != bitmap || this.f19276c0 != i6 || this.f19277d0 != i7 || this.f19278e0 != f6) {
                z6 = true;
            }
            this.f0 = true;
            this.f19275b0 = bitmap;
            this.f19276c0 = i6;
            this.f19277d0 = i7;
            this.f19278e0 = f6;
            float f7 = this.f19254D;
            boolean o5 = o(!z7);
            if (z6) {
                this.f19255E = true;
            }
            if (o5 || f7 > 0.0f) {
                if (z6 || Math.abs(f7 - this.f19254D) > 0.001f) {
                    invalidate();
                    return;
                }
                return;
            }
            return;
        }
        if (this.f0 || this.f19275b0 != null) {
            this.f0 = false;
            this.f19275b0 = null;
            this.f19276c0 = 0;
            this.f19277d0 = 0;
            this.f19255E = true;
            if (Build.VERSION.SDK_INT >= 31 && (c0Var = this.f19262L) != null) {
                if (c0Var.f24748y) {
                    c0Var.f24726a.discardDisplayList();
                }
                c0Var.f24731h = null;
                c0Var.f24732i = null;
                c0Var.f24729d.setShader(null);
                c0Var.f24745v = Float.NaN;
                c0Var.f24746w = -1;
                c0Var.f24747x = -1;
            }
            o(true);
            if (this.f19254D > 0.0f) {
                invalidate();
            }
        }
    }

    public final void n(float f6, boolean z5) {
        if (Math.abs(this.f19259I - f6) < 0.5f && this.f19260J == z5) {
            return;
        }
        this.f19259I = f6;
        this.f19260J = z5;
        if (this.f19254D <= 0.0f) {
            return;
        }
        this.f19256F = true;
        invalidate();
    }

    public final boolean o(boolean z5) {
        boolean z6;
        boolean z7;
        float f6;
        View[] viewArr = this.f19251A;
        float f7 = 1.0f;
        boolean z8 = false;
        if (viewArr != null && viewArr.length != 0) {
            int height = getHeight();
            if (height > 0) {
                float f8 = 0.0f;
                for (View view : this.f19251A) {
                    if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.01f) {
                        float[] fArr = this.f19287r;
                        if (e(view, fArr)) {
                            if (view instanceof ViewGroup) {
                                f6 = d((ViewGroup) view, fArr[1], height, 0);
                            } else {
                                if (!i(view)) {
                                    float f9 = fArr[1];
                                    float height2 = view.getHeight() + f9;
                                    float f10 = height;
                                    if (f9 < f10 && height2 > 0.0f) {
                                        f6 = Math.min(f10, height2) - Math.max(0.0f, f9);
                                    }
                                }
                                f6 = 0.0f;
                            }
                            if (f6 > f8) {
                                f8 = f6;
                            }
                        }
                    }
                }
                if (f8 > 0.0f) {
                    float f11 = f8 / this.f19288s;
                    if (f11 < 1.0f) {
                        f7 = AbstractC1854a.j(f11, 2.0f, 3.0f, f11 * f11);
                    }
                }
            }
            f7 = 0.0f;
        }
        if (this.f19254D > 0.0f) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (f7 > 0.0f) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.f19254D = f7;
        BlurSourceFrameLayout blurSourceFrameLayout = this.f19295z;
        if (blurSourceFrameLayout != null && (z5 || z6 != z7)) {
            if (z7 && this.f19292w > 0.0f && !this.f0) {
                z8 = true;
            }
            blurSourceFrameLayout.setCaptureEnabled(z8);
        }
        return z7;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        BlurSourceFrameLayout blurSourceFrameLayout = this.f19295z;
        if (blurSourceFrameLayout != null) {
            blurSourceFrameLayout.setOnSourceInvalidatedListener(this);
            o(true);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        c0 c0Var;
        if (Build.VERSION.SDK_INT >= 31 && (c0Var = this.f19262L) != null) {
            c0Var.h();
        }
        this.f19275b0 = null;
        this.f0 = false;
        k();
        BlurSourceFrameLayout blurSourceFrameLayout = this.f19295z;
        if (blurSourceFrameLayout != null) {
            blurSourceFrameLayout.setCaptureEnabled(false);
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d7 A[Catch: all -> 0x01d1, TryCatch #0 {all -> 0x01d1, blocks: (B:143:0x01ae, B:145:0x01b2, B:147:0x01b6, B:149:0x01ba, B:151:0x01be, B:153:0x01c4, B:155:0x01c8, B:160:0x01d7, B:161:0x01da, B:166:0x01e9, B:168:0x01f1, B:170:0x01f8, B:172:0x01fe, B:176:0x021c, B:185:0x0210), top: B:142:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f1 A[Catch: all -> 0x01d1, TryCatch #0 {all -> 0x01d1, blocks: (B:143:0x01ae, B:145:0x01b2, B:147:0x01b6, B:149:0x01ba, B:151:0x01be, B:153:0x01c4, B:155:0x01c8, B:160:0x01d7, B:161:0x01da, B:166:0x01e9, B:168:0x01f1, B:170:0x01f8, B:172:0x01fe, B:176:0x021c, B:185:0x0210), top: B:142:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0494 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:402:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c3 A[Catch: all -> 0x00bd, TryCatch #4 {all -> 0x00bd, blocks: (B:52:0x00a4, B:54:0x00a8, B:56:0x00ac, B:58:0x00b0, B:60:0x00b4, B:65:0x00c3, B:66:0x00c6, B:69:0x00cf, B:71:0x00d3, B:73:0x00d7, B:79:0x00e3, B:81:0x00eb, B:83:0x00f1, B:85:0x00f7, B:90:0x011d, B:102:0x0112), top: B:51:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f6;
        int i6;
        boolean z5;
        View view;
        View[] viewArr;
        boolean z6;
        boolean z7;
        int length;
        int i7;
        int max;
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmap4;
        Bitmap bitmap5;
        Bitmap bitmap6;
        int i8;
        c0 c0Var;
        BlurSourceFrameLayout blurSourceFrameLayout;
        boolean hasDisplayList;
        boolean z8;
        RenderNode contentNode;
        boolean z9;
        boolean z10;
        int i9;
        boolean z11;
        int i10;
        boolean hasDisplayList2;
        boolean z12;
        Bitmap bitmap7;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        int i11;
        boolean hasDisplayList3;
        if (this.f19294y != null && this.f19292w > 0.0f) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                View[] viewArr2 = this.f19251A;
                if (viewArr2 != null && viewArr2.length > 0) {
                    o(false);
                }
                if (this.f19254D > 0.001f) {
                    if (Build.VERSION.SDK_INT >= 31 && (c0Var = this.f19262L) != null && !c0Var.f24725A && canvas.isHardwareAccelerated()) {
                        if (this.f0 && (bitmap7 = this.f19275b0) != null && !bitmap7.isRecycled() && this.f19276c0 > 0 && this.f19277d0 > 0) {
                            BlurSourceFrameLayout blurSourceFrameLayout2 = this.f19295z;
                            if (blurSourceFrameLayout2 != null && blurSourceFrameLayout2.a()) {
                                this.f19295z.setCaptureEnabled(false);
                            }
                            c0 c0Var2 = this.f19262L;
                            View view2 = this.f19294y;
                            float f7 = this.f19291v;
                            Bitmap bitmap8 = this.f19261K;
                            Bitmap bitmap9 = this.f19275b0;
                            int i12 = this.f19276c0;
                            int i13 = this.f19277d0;
                            float f8 = this.f19278e0;
                            f6 = 0.0f;
                            float f9 = this.f19259I;
                            float f10 = this.f19254D;
                            if (!this.f19258H && !this.f19255E && !this.f19256F && !this.f19257G) {
                                z13 = false;
                            } else {
                                z13 = true;
                            }
                            if (!c0Var2.f24725A && !bitmap9.isRecycled()) {
                                try {
                                    try {
                                        if (c0Var2.f24749z && c0Var2.f24748y && c0Var2.f24734k == width && c0Var2.f24735l == height && c0Var2.f24741r == f7) {
                                            z14 = false;
                                            if (z14) {
                                                c0Var2.d(width, f7, height);
                                            }
                                            if (c0Var2.f24730f == bitmap8) {
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            if (c0Var2.f24731h == bitmap9 && c0Var2.f24746w == i12 && c0Var2.f24747x == i13) {
                                                z16 = false;
                                                if (!z14 && !z13) {
                                                    hasDisplayList3 = c0Var2.f24726a.hasDisplayList();
                                                    if (hasDisplayList3 && c0Var2.f24745v == f8 && c0Var2.f24743t == f9 && c0Var2.f24744u == 0 && !z15 && !z16) {
                                                        z17 = false;
                                                        c0Var2.f24726a.setAlpha(f10);
                                                        canvas.drawRenderNode(c0Var2.f24726a);
                                                        this.f19258H = z17;
                                                        this.f19255E = z17;
                                                        this.f19256F = z17;
                                                        this.f19257G = z17;
                                                        i11 = this.f19290u;
                                                        if (i11 == 0) {
                                                            canvas.drawColor(i11);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                }
                                                c0Var2.f(view2, width, height, bitmap8, bitmap9, i12, i13, f8, f9);
                                                height = height;
                                                width = width;
                                                c0Var2.f24745v = f8;
                                                c0Var2.f24746w = i12;
                                                c0Var2.f24747x = i13;
                                                c0Var2.f24743t = f9;
                                                z17 = false;
                                                c0Var2.f24744u = 0;
                                                c0Var2.f24726a.setAlpha(f10);
                                                canvas.drawRenderNode(c0Var2.f24726a);
                                                this.f19258H = z17;
                                                this.f19255E = z17;
                                                this.f19256F = z17;
                                                this.f19257G = z17;
                                                i11 = this.f19290u;
                                                if (i11 == 0) {
                                                }
                                            }
                                            z16 = true;
                                            if (!z14) {
                                                hasDisplayList3 = c0Var2.f24726a.hasDisplayList();
                                                if (hasDisplayList3) {
                                                    z17 = false;
                                                    c0Var2.f24726a.setAlpha(f10);
                                                    canvas.drawRenderNode(c0Var2.f24726a);
                                                    this.f19258H = z17;
                                                    this.f19255E = z17;
                                                    this.f19256F = z17;
                                                    this.f19257G = z17;
                                                    i11 = this.f19290u;
                                                    if (i11 == 0) {
                                                    }
                                                }
                                            }
                                            c0Var2.f(view2, width, height, bitmap8, bitmap9, i12, i13, f8, f9);
                                            height = height;
                                            width = width;
                                            c0Var2.f24745v = f8;
                                            c0Var2.f24746w = i12;
                                            c0Var2.f24747x = i13;
                                            c0Var2.f24743t = f9;
                                            z17 = false;
                                            c0Var2.f24744u = 0;
                                            c0Var2.f24726a.setAlpha(f10);
                                            canvas.drawRenderNode(c0Var2.f24726a);
                                            this.f19258H = z17;
                                            this.f19255E = z17;
                                            this.f19256F = z17;
                                            this.f19257G = z17;
                                            i11 = this.f19290u;
                                            if (i11 == 0) {
                                            }
                                        }
                                        if (c0Var2.f24731h == bitmap9) {
                                            z16 = false;
                                            if (!z14) {
                                            }
                                            c0Var2.f(view2, width, height, bitmap8, bitmap9, i12, i13, f8, f9);
                                            height = height;
                                            width = width;
                                            c0Var2.f24745v = f8;
                                            c0Var2.f24746w = i12;
                                            c0Var2.f24747x = i13;
                                            c0Var2.f24743t = f9;
                                            z17 = false;
                                            c0Var2.f24744u = 0;
                                            c0Var2.f24726a.setAlpha(f10);
                                            canvas.drawRenderNode(c0Var2.f24726a);
                                            this.f19258H = z17;
                                            this.f19255E = z17;
                                            this.f19256F = z17;
                                            this.f19257G = z17;
                                            i11 = this.f19290u;
                                            if (i11 == 0) {
                                            }
                                        }
                                        c0Var2.f(view2, width, height, bitmap8, bitmap9, i12, i13, f8, f9);
                                        height = height;
                                        width = width;
                                        c0Var2.f24745v = f8;
                                        c0Var2.f24746w = i12;
                                        c0Var2.f24747x = i13;
                                        c0Var2.f24743t = f9;
                                        z17 = false;
                                        c0Var2.f24744u = 0;
                                        c0Var2.f24726a.setAlpha(f10);
                                        canvas.drawRenderNode(c0Var2.f24726a);
                                        this.f19258H = z17;
                                        this.f19255E = z17;
                                        this.f19256F = z17;
                                        this.f19257G = z17;
                                        i11 = this.f19290u;
                                        if (i11 == 0) {
                                        }
                                    } catch (Throwable unused) {
                                        height = height;
                                        width = width;
                                        c0Var2.f24725A = true;
                                        c0Var2.h();
                                        blurSourceFrameLayout = this.f19295z;
                                        if (blurSourceFrameLayout != null) {
                                        }
                                        if (this.f19292w > f6) {
                                            if (this.f19269S != null) {
                                            }
                                            k();
                                            this.f19293x = false;
                                            this.f19252B = width;
                                            this.f19253C = height;
                                            int max2 = Math.max(1, width / this.f19289t);
                                            int max3 = Math.max(1, height / this.f19289t);
                                            int i14 = (max3 - (max3 % 4)) + 4;
                                            this.f19272V = max2;
                                            this.f19273W = i14;
                                            Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                            this.f19263M = Bitmap.createBitmap(max2, i14, config);
                                            this.f19265O = Bitmap.createBitmap(max2, i14, config);
                                            this.f19266P = c(max2, this.f19291v, i14);
                                            Canvas canvas2 = new Canvas(this.f19263M);
                                            this.f19269S = canvas2;
                                            float f11 = 1.0f / this.f19289t;
                                            canvas2.scale(f11, f11);
                                            this.f19271U = new Canvas(this.f19265O);
                                            this.f19268R = null;
                                            this.f19274a0 = false;
                                            if (this.f19263M != null) {
                                                if (this.f19274a0) {
                                                }
                                                z5 = this.f0;
                                                Paint paint = this.f19282m;
                                                Paint paint2 = this.f19281l;
                                                if (!z5) {
                                                }
                                                if (!this.f19255E) {
                                                }
                                                Drawable background = view.getBackground();
                                                if (this.f19261K != null) {
                                                }
                                                this.f19263M.eraseColor(0);
                                                viewArr = this.f19251A;
                                                if (viewArr != null) {
                                                    length = viewArr.length;
                                                    i7 = 0;
                                                    while (true) {
                                                        float f12 = 0.01f;
                                                        if (i7 >= length) {
                                                        }
                                                        i7++;
                                                    }
                                                    z6 = true;
                                                    z7 = false;
                                                    if (this.f19263M != null) {
                                                    }
                                                    this.f19255E = z7;
                                                    this.f19256F = z7;
                                                    this.f19257G = z7;
                                                    this.f19258H = z7;
                                                    this.f19274a0 = z6;
                                                    bitmap6 = this.f19265O;
                                                    if (bitmap6 != null) {
                                                        Paint paint3 = this.f19280k;
                                                        paint3.setAlpha(Math.round(this.f19254D * 255.0f));
                                                        RectF rectF = this.f19285p;
                                                        rectF.set(0.0f, 0.0f, width, height);
                                                        canvas.drawBitmap(this.f19265O, (Rect) null, rectF, paint3);
                                                    }
                                                    i8 = this.f19290u;
                                                    if (i8 != 0) {
                                                    }
                                                }
                                                z6 = true;
                                                z7 = false;
                                                this.f19294y.draw(this.f19269S);
                                                if (this.f19263M != null) {
                                                }
                                                this.f19255E = z7;
                                                this.f19256F = z7;
                                                this.f19257G = z7;
                                                this.f19258H = z7;
                                                this.f19274a0 = z6;
                                                bitmap6 = this.f19265O;
                                                if (bitmap6 != null) {
                                                }
                                                i8 = this.f19290u;
                                                if (i8 != 0) {
                                                }
                                            }
                                            i6 = this.f19290u;
                                            if (i6 == 0) {
                                            }
                                        }
                                        k();
                                        i6 = this.f19290u;
                                        if (i6 == 0) {
                                        }
                                    }
                                    z14 = true;
                                    if (z14) {
                                    }
                                    if (c0Var2.f24730f == bitmap8) {
                                    }
                                    z16 = true;
                                    if (!z14) {
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        } else {
                            f6 = 0.0f;
                        }
                        blurSourceFrameLayout = this.f19295z;
                        if (blurSourceFrameLayout != null) {
                            if (!blurSourceFrameLayout.a()) {
                                BlurSourceFrameLayout blurSourceFrameLayout3 = this.f19295z;
                                if (this.f19292w > f6) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                blurSourceFrameLayout3.setCaptureEnabled(z12);
                            }
                            BlurSourceFrameLayout blurSourceFrameLayout4 = this.f19295z;
                            if (Build.VERSION.SDK_INT >= 31) {
                                C2189k c2189k = blurSourceFrameLayout4.f19206k;
                                if (c2189k != null && c2189k.e) {
                                    hasDisplayList = c2189k.f24793a.hasDisplayList();
                                    if (hasDisplayList) {
                                        c0 c0Var3 = this.f19262L;
                                        BlurSourceFrameLayout blurSourceFrameLayout5 = this.f19295z;
                                        int left = getLeft();
                                        int top = getTop();
                                        float f13 = this.f19292w;
                                        int i15 = this.f19289t;
                                        float f14 = this.f19291v;
                                        Bitmap bitmap10 = this.f19261K;
                                        float f15 = this.f19259I;
                                        float f16 = this.f19254D;
                                        if (!this.f19258H && !this.f19255E && !this.f19256F && !this.f19257G) {
                                            z8 = false;
                                        } else {
                                            z8 = true;
                                        }
                                        if (!c0Var3.f24725A && (contentNode = blurSourceFrameLayout5.getContentNode()) != null) {
                                            try {
                                                if (c0Var3.f24749z && !c0Var3.f24748y && c0Var3.f24734k == width && c0Var3.f24735l == height && c0Var3.f24739p == f13 && c0Var3.f24740q == i15 && c0Var3.f24741r == f14) {
                                                    z9 = false;
                                                    if (z9) {
                                                        c0Var3.e(f13, f14, width, height, i15);
                                                    }
                                                    long contentGeneration = blurSourceFrameLayout5.getContentGeneration();
                                                    if (c0Var3.f24730f == bitmap10) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    if (!z9 && !z8) {
                                                        hasDisplayList2 = c0Var3.f24726a.hasDisplayList();
                                                        if (hasDisplayList2) {
                                                            if (c0Var3.f24742s != contentGeneration || c0Var3.f24743t != f15 || c0Var3.f24744u != 0 || z10) {
                                                                i9 = left;
                                                                c0Var3.g(blurSourceFrameLayout5, contentNode, width, height, i9, top, bitmap10, f15);
                                                                c0Var3.f24742s = contentGeneration;
                                                                c0Var3.f24743t = f15;
                                                                z11 = false;
                                                                c0Var3.f24744u = 0;
                                                                c0Var3.f24726a.setAlpha(f16);
                                                                canvas.drawRenderNode(c0Var3.f24726a);
                                                                this.f19258H = z11;
                                                                this.f19255E = z11;
                                                                this.f19256F = z11;
                                                                this.f19257G = z11;
                                                                i10 = this.f19290u;
                                                                if (i10 == 0) {
                                                                    canvas.drawColor(i10);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            z11 = false;
                                                            c0Var3.f24726a.setAlpha(f16);
                                                            canvas.drawRenderNode(c0Var3.f24726a);
                                                            this.f19258H = z11;
                                                            this.f19255E = z11;
                                                            this.f19256F = z11;
                                                            this.f19257G = z11;
                                                            i10 = this.f19290u;
                                                            if (i10 == 0) {
                                                            }
                                                        }
                                                    }
                                                    i9 = left;
                                                    c0Var3.g(blurSourceFrameLayout5, contentNode, width, height, i9, top, bitmap10, f15);
                                                    c0Var3.f24742s = contentGeneration;
                                                    c0Var3.f24743t = f15;
                                                    z11 = false;
                                                    c0Var3.f24744u = 0;
                                                    c0Var3.f24726a.setAlpha(f16);
                                                    canvas.drawRenderNode(c0Var3.f24726a);
                                                    this.f19258H = z11;
                                                    this.f19255E = z11;
                                                    this.f19256F = z11;
                                                    this.f19257G = z11;
                                                    i10 = this.f19290u;
                                                    if (i10 == 0) {
                                                    }
                                                }
                                                z9 = true;
                                                if (z9) {
                                                }
                                                long contentGeneration2 = blurSourceFrameLayout5.getContentGeneration();
                                                if (c0Var3.f24730f == bitmap10) {
                                                }
                                                if (!z9) {
                                                    hasDisplayList2 = c0Var3.f24726a.hasDisplayList();
                                                    if (hasDisplayList2) {
                                                    }
                                                }
                                                i9 = left;
                                                c0Var3.g(blurSourceFrameLayout5, contentNode, width, height, i9, top, bitmap10, f15);
                                                c0Var3.f24742s = contentGeneration2;
                                                c0Var3.f24743t = f15;
                                                z11 = false;
                                                c0Var3.f24744u = 0;
                                                c0Var3.f24726a.setAlpha(f16);
                                                canvas.drawRenderNode(c0Var3.f24726a);
                                                this.f19258H = z11;
                                                this.f19255E = z11;
                                                this.f19256F = z11;
                                                this.f19257G = z11;
                                                i10 = this.f19290u;
                                                if (i10 == 0) {
                                                }
                                            } catch (Throwable unused3) {
                                                c0Var3.f24725A = true;
                                                c0Var3.h();
                                            }
                                        }
                                    }
                                }
                            } else {
                                blurSourceFrameLayout4.getClass();
                            }
                            if (this.f19295z.getVisibility() == 0 && this.f19295z.getWidth() > 0 && this.f19295z.getHeight() > 0 && this.f19295z.isAttachedToWindow()) {
                                this.f19295z.setCaptureEnabled(true);
                                this.f19295z.invalidate();
                                invalidate();
                                return;
                            }
                            return;
                        }
                    } else {
                        f6 = 0.0f;
                    }
                    try {
                    } catch (Throwable unused4) {
                        k();
                    }
                    if (this.f19292w > f6 && width > 0 && height > 0) {
                        if (this.f19269S != null || this.f19293x || this.f19252B != width || this.f19253C != height) {
                            k();
                            this.f19293x = false;
                            this.f19252B = width;
                            this.f19253C = height;
                            int max22 = Math.max(1, width / this.f19289t);
                            int max32 = Math.max(1, height / this.f19289t);
                            int i142 = (max32 - (max32 % 4)) + 4;
                            this.f19272V = max22;
                            this.f19273W = i142;
                            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                            this.f19263M = Bitmap.createBitmap(max22, i142, config2);
                            this.f19265O = Bitmap.createBitmap(max22, i142, config2);
                            this.f19266P = c(max22, this.f19291v, i142);
                            Canvas canvas22 = new Canvas(this.f19263M);
                            this.f19269S = canvas22;
                            float f112 = 1.0f / this.f19289t;
                            canvas22.scale(f112, f112);
                            this.f19271U = new Canvas(this.f19265O);
                            this.f19268R = null;
                            this.f19274a0 = false;
                        }
                        if (this.f19263M != null && this.f19265O != null && this.f19269S != null) {
                            if (this.f19274a0 || this.f19255E || this.f19256F || this.f19257G || this.f19258H) {
                                z5 = this.f0;
                                Paint paint4 = this.f19282m;
                                Paint paint22 = this.f19281l;
                                if (!z5 && (bitmap4 = this.f19275b0) != null && !bitmap4.isRecycled() && this.f19276c0 > 0 && this.f19277d0 > 0) {
                                    if (this.f19265O != null && this.f19271U != null && (bitmap5 = this.f19275b0) != null && !bitmap5.isRecycled() && this.f19276c0 > 0 && this.f19277d0 > 0) {
                                        this.f19265O.eraseColor(0);
                                        Bitmap bitmap11 = this.f19261K;
                                        if (bitmap11 != null && !bitmap11.isRecycled()) {
                                            g(height);
                                            if (this.f19267Q != null) {
                                                this.f19271U.drawBitmap(this.f19267Q, (this.f19272V / Math.max(1.0f, width)) * (-this.f19259I), 0.0f, (Paint) null);
                                            }
                                        } else {
                                            View view3 = this.f19294y;
                                            if (view3 != null && (view3.getBackground() instanceof ColorDrawable)) {
                                                this.f19265O.eraseColor(((ColorDrawable) this.f19294y.getBackground()).getColor());
                                            }
                                        }
                                        float max4 = Math.max(0.0f, this.f19278e0);
                                        float f17 = height;
                                        float min = Math.min(this.f19277d0, this.f19278e0 + f17);
                                        if (min > max4) {
                                            int width2 = this.f19275b0.getWidth();
                                            int height2 = this.f19275b0.getHeight();
                                            float f18 = height2;
                                            int max5 = Math.max(0, (int) Math.floor((max4 * f18) / this.f19277d0));
                                            int min2 = Math.min(height2, Math.max(max5 + 1, (int) Math.ceil((f18 * min) / this.f19277d0)));
                                            int min3 = Math.min(width2, Math.max(1, Math.round((width * width2) / this.f19276c0)));
                                            Rect rect = this.f19283n;
                                            rect.set(0, max5, min3, min2);
                                            float max6 = this.f19273W / Math.max(1.0f, f17);
                                            RectF rectF2 = this.f19279g0;
                                            float f19 = this.f19278e0;
                                            rectF2.set(0.0f, (max4 - f19) * max6, this.f19272V, (min - f19) * max6);
                                            this.f19271U.drawBitmap(this.f19275b0, rect, rectF2, paint22);
                                        }
                                        Bitmap bitmap12 = this.f19266P;
                                        if (bitmap12 != null && !bitmap12.isRecycled()) {
                                            this.f19271U.drawBitmap(this.f19266P, 0.0f, 0.0f, paint4);
                                        }
                                    }
                                    z6 = true;
                                    z7 = false;
                                } else {
                                    if ((!this.f19255E || !this.f19274a0) && (view = this.f19294y) != null && this.f19263M != null && this.f19269S != null) {
                                        Drawable background2 = view.getBackground();
                                        if (this.f19261K != null && (background2 instanceof ColorDrawable)) {
                                            this.f19263M.eraseColor(((ColorDrawable) background2).getColor());
                                        } else {
                                            this.f19263M.eraseColor(0);
                                        }
                                        viewArr = this.f19251A;
                                        if (viewArr != null && viewArr.length > 0) {
                                            length = viewArr.length;
                                            i7 = 0;
                                            while (true) {
                                                float f122 = 0.01f;
                                                if (i7 >= length) {
                                                    View view4 = viewArr[i7];
                                                    if ((view4 instanceof ViewGroup) && view4.getVisibility() == 0 && view4.getAlpha() > 0.01f && h((ViewGroup) view4, 0)) {
                                                        break;
                                                    } else {
                                                        i7++;
                                                    }
                                                } else {
                                                    float f20 = (this.f19292w * this.f19289t) + height;
                                                    View[] viewArr3 = this.f19251A;
                                                    int length2 = viewArr3.length;
                                                    int i16 = 0;
                                                    while (i16 < length2) {
                                                        View view5 = viewArr3[i16];
                                                        if (view5 != null && view5.getVisibility() == 0 && view5.getAlpha() > f122 && (view5 instanceof ViewGroup)) {
                                                            float[] fArr = this.f19287r;
                                                            if (e(view5, fArr)) {
                                                                f((ViewGroup) view5, fArr[0], fArr[1], f20, 0);
                                                                i16++;
                                                                f122 = 0.01f;
                                                            }
                                                        }
                                                        i16++;
                                                        f122 = 0.01f;
                                                    }
                                                }
                                            }
                                        }
                                        z6 = true;
                                        z7 = false;
                                        this.f19294y.draw(this.f19269S);
                                        if (this.f19263M != null && this.f19265O != null) {
                                            max = Math.max(z6 ? 1 : 0, Math.min(25, Math.round(this.f19292w)));
                                            bitmap = this.f19261K;
                                            if (bitmap == null && !bitmap.isRecycled()) {
                                                g(height);
                                                Bitmap bitmap13 = this.f19264N;
                                                if (bitmap13 == null || bitmap13.getWidth() != this.f19272V || this.f19264N.getHeight() != this.f19273W) {
                                                    Bitmap bitmap14 = this.f19264N;
                                                    if (bitmap14 != null) {
                                                        bitmap14.recycle();
                                                    }
                                                    this.f19264N = Bitmap.createBitmap(this.f19272V, this.f19273W, Bitmap.Config.ARGB_8888);
                                                    this.f19270T = new Canvas(this.f19264N);
                                                }
                                                if (this.f19267Q != null && this.f19270T != null) {
                                                    this.f19264N.eraseColor(z7 ? 1 : 0);
                                                    this.f19270T.drawBitmap(this.f19267Q, (-this.f19259I) / this.f19289t, 0.0f, (Paint) null);
                                                    this.f19270T.drawBitmap(this.f19263M, 0.0f, 0.0f, paint22);
                                                    bitmap2 = this.f19264N;
                                                } else {
                                                    bitmap2 = this.f19263M;
                                                }
                                            } else {
                                                bitmap2 = this.f19263M;
                                            }
                                            try {
                                                Toolkit.INSTANCE.blurInto(bitmap2, this.f19265O, max);
                                                if (this.f19265O.getWidth() > 0 && this.f19265O.getHeight() > 0) {
                                                    Bitmap bitmap15 = this.f19265O;
                                                    bitmap15.setPixel(z7 ? 1 : 0, z7 ? 1 : 0, bitmap15.getPixel(z7 ? 1 : 0, z7 ? 1 : 0));
                                                }
                                            } catch (Throwable unused5) {
                                                Bitmap O5 = com.bumptech.glide.d.O(bitmap2, this.f19272V, this.f19273W, max);
                                                if (O5 != null && !O5.isRecycled() && this.f19271U != null) {
                                                    this.f19265O.eraseColor(z7 ? 1 : 0);
                                                    this.f19271U.drawBitmap(O5, 0.0f, 0.0f, (Paint) null);
                                                    if (O5 != this.f19265O) {
                                                        O5.recycle();
                                                    }
                                                }
                                            }
                                            if (this.f19271U != null && (bitmap3 = this.f19266P) != null && !bitmap3.isRecycled()) {
                                                this.f19271U.drawBitmap(this.f19266P, 0.0f, 0.0f, paint4);
                                            }
                                        }
                                    }
                                    z6 = true;
                                    z7 = false;
                                    if (this.f19263M != null) {
                                        max = Math.max(z6 ? 1 : 0, Math.min(25, Math.round(this.f19292w)));
                                        bitmap = this.f19261K;
                                        if (bitmap == null) {
                                        }
                                        bitmap2 = this.f19263M;
                                        Toolkit.INSTANCE.blurInto(bitmap2, this.f19265O, max);
                                        if (this.f19265O.getWidth() > 0) {
                                            Bitmap bitmap152 = this.f19265O;
                                            bitmap152.setPixel(z7 ? 1 : 0, z7 ? 1 : 0, bitmap152.getPixel(z7 ? 1 : 0, z7 ? 1 : 0));
                                        }
                                        if (this.f19271U != null) {
                                            this.f19271U.drawBitmap(this.f19266P, 0.0f, 0.0f, paint4);
                                        }
                                    }
                                }
                                this.f19255E = z7;
                                this.f19256F = z7;
                                this.f19257G = z7;
                                this.f19258H = z7;
                                this.f19274a0 = z6;
                            }
                            bitmap6 = this.f19265O;
                            if (bitmap6 != null && !bitmap6.isRecycled()) {
                                Paint paint32 = this.f19280k;
                                paint32.setAlpha(Math.round(this.f19254D * 255.0f));
                                RectF rectF3 = this.f19285p;
                                rectF3.set(0.0f, 0.0f, width, height);
                                canvas.drawBitmap(this.f19265O, (Rect) null, rectF3, paint32);
                            }
                            i8 = this.f19290u;
                            if (i8 != 0) {
                                canvas.drawColor(i8);
                                return;
                            }
                            return;
                        }
                        i6 = this.f19290u;
                        if (i6 == 0) {
                            canvas.drawColor(i6);
                            return;
                        }
                        return;
                    }
                    k();
                    i6 = this.f19290u;
                    if (i6 == 0) {
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        this.f19285p.set(0.0f, 0.0f, i6, i7);
        this.f19258H = true;
        this.f19255E = true;
        o(true);
    }

    public void setBitmapBackground(Bitmap bitmap) {
        if (this.f19261K != bitmap) {
            this.f19261K = bitmap;
            this.f19257G = true;
            this.f19268R = null;
            if (this.f19254D > 0.0f) {
                invalidate();
            }
        }
    }

    public void setBlurRadius(int i6) {
        boolean z5 = false;
        float max = Math.max(0, Math.min(25, i6));
        if (this.f19292w != max) {
            this.f19292w = max;
            this.f19258H = true;
            this.f19255E = true;
            BlurSourceFrameLayout blurSourceFrameLayout = this.f19295z;
            if (blurSourceFrameLayout != null) {
                if (this.f19254D > 0.0f && max > 0.0f) {
                    z5 = true;
                }
                blurSourceFrameLayout.setCaptureEnabled(z5);
            }
            invalidate();
        }
    }

    public void setBlurredView(View view) {
        boolean z5;
        boolean z6;
        BlurSourceFrameLayout blurSourceFrameLayout = this.f19295z;
        if (blurSourceFrameLayout != null) {
            blurSourceFrameLayout.setOnSourceInvalidatedListener(null);
            this.f19295z.setCaptureEnabled(false);
            this.f19295z = null;
        }
        this.f19294y = view;
        if (view instanceof BlurSourceFrameLayout) {
            BlurSourceFrameLayout blurSourceFrameLayout2 = (BlurSourceFrameLayout) view;
            this.f19295z = blurSourceFrameLayout2;
            blurSourceFrameLayout2.setOnSourceInvalidatedListener(this);
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 31) {
                Boolean bool = f19249h0;
                if (bool != null) {
                    z6 = bool.booleanValue();
                } else {
                    if (i6 >= 31) {
                        try {
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            RenderEffect.createBlurEffect(2.0f, 2.0f, Shader.TileMode.CLAMP);
                            z6 = true;
                        } catch (Throwable unused) {
                        }
                        f19249h0 = Boolean.valueOf(z6);
                    }
                    z6 = false;
                    f19249h0 = Boolean.valueOf(z6);
                }
                if (z6 && this.f19262L == null) {
                    this.f19262L = new c0();
                }
            }
            BlurSourceFrameLayout blurSourceFrameLayout3 = this.f19295z;
            if (this.f19254D > 0.0f && this.f19292w > 0.0f) {
                z5 = true;
            } else {
                z5 = false;
            }
            blurSourceFrameLayout3.setCaptureEnabled(z5);
        }
        this.f19255E = true;
        this.f19274a0 = false;
        invalidate();
    }

    public void setDownSampleFactor(int i6) {
        if (i6 <= 0) {
            i6 = 1;
        }
        if (this.f19289t != i6) {
            this.f19289t = i6;
            this.f19293x = true;
            this.f19258H = true;
            this.f19255E = true;
            invalidate();
        }
    }

    public void setOverlayColor(int i6) {
        if (this.f19290u != i6) {
            this.f19290u = i6;
            invalidate();
        }
    }

    public void setTransparentPercent(float f6) {
        float max = Math.max(0.0f, Math.min(0.99f, f6));
        if (this.f19291v != max) {
            this.f19291v = max;
            this.f19258H = true;
            this.f19293x = true;
            invalidate();
        }
    }
}
