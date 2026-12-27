package com.luutinhit.launcher6.core;

import B2.c;
import B3.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.Folder;
import com.luutinhit.launcher6.Hotseat;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.V2;
import com.luutinhit.launcher6.appslibrary.h;
import com.luutinhit.launcher6.appslibrary.n;
import com.luutinhit.launcher6.editscreen.CustomizeGlassCardView;
import com.luutinhit.launcher6.util.CustomZoomButton;
import com.luutinhit.launcher6.util.EditWidgetButton;
import com.luutinhit.launcherios.g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import l3.C1893f;
import m3.C1954b;
import m3.C1957e;
import m3.m;
import m3.o;
import m3.p;
import m3.q;
import m3.w;
import m3.x;
import m3.y;
import w3.G;
import w3.O;
import w3.P;

/* loaded from: classes.dex */
public class LiquidGlassView extends FrameLayout {

    /* renamed from: O0, reason: collision with root package name */
    public static final /* synthetic */ int f17886O0 = 0;

    /* renamed from: A, reason: collision with root package name */
    public float f17887A;

    /* renamed from: A0, reason: collision with root package name */
    public q f17888A0;

    /* renamed from: B, reason: collision with root package name */
    public float f17889B;

    /* renamed from: B0, reason: collision with root package name */
    public float f17890B0;

    /* renamed from: C, reason: collision with root package name */
    public final float f17891C;

    /* renamed from: C0, reason: collision with root package name */
    public float f17892C0;

    /* renamed from: D, reason: collision with root package name */
    public final Paint f17893D;

    /* renamed from: D0, reason: collision with root package name */
    public float f17894D0;

    /* renamed from: E, reason: collision with root package name */
    public final Paint f17895E;

    /* renamed from: E0, reason: collision with root package name */
    public float f17896E0;

    /* renamed from: F, reason: collision with root package name */
    public final Matrix f17897F;

    /* renamed from: F0, reason: collision with root package name */
    public final l f17898F0;

    /* renamed from: G, reason: collision with root package name */
    public Bitmap f17899G;

    /* renamed from: G0, reason: collision with root package name */
    public boolean f17900G0;

    /* renamed from: H, reason: collision with root package name */
    public BitmapShader f17901H;

    /* renamed from: H0, reason: collision with root package name */
    public boolean f17902H0;

    /* renamed from: I, reason: collision with root package name */
    public int f17903I;

    /* renamed from: I0, reason: collision with root package name */
    public boolean f17904I0;

    /* renamed from: J, reason: collision with root package name */
    public boolean f17905J;

    /* renamed from: J0, reason: collision with root package name */
    public float f17906J0;

    /* renamed from: K, reason: collision with root package name */
    public int f17907K;

    /* renamed from: K0, reason: collision with root package name */
    public float f17908K0;

    /* renamed from: L, reason: collision with root package name */
    public int f17909L;

    /* renamed from: L0, reason: collision with root package name */
    public float f17910L0;

    /* renamed from: M, reason: collision with root package name */
    public boolean f17911M;

    /* renamed from: M0, reason: collision with root package name */
    public float f17912M0;

    /* renamed from: N, reason: collision with root package name */
    public p f17913N;

    /* renamed from: N0, reason: collision with root package name */
    public final int f17914N0;

    /* renamed from: O, reason: collision with root package name */
    public int f17915O;

    /* renamed from: P, reason: collision with root package name */
    public int f17916P;

    /* renamed from: Q, reason: collision with root package name */
    public final float[] f17917Q;

    /* renamed from: R, reason: collision with root package name */
    public float f17918R;

    /* renamed from: S, reason: collision with root package name */
    public float f17919S;

    /* renamed from: T, reason: collision with root package name */
    public float f17920T;

    /* renamed from: U, reason: collision with root package name */
    public float f17921U;

    /* renamed from: V, reason: collision with root package name */
    public long f17922V;

    /* renamed from: W, reason: collision with root package name */
    public int f17923W;

    /* renamed from: a0, reason: collision with root package name */
    public int f17924a0;

    /* renamed from: b0, reason: collision with root package name */
    public Bitmap f17925b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f17926c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f17927d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f17928e0;
    public int f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f17929g0;

    /* renamed from: h0, reason: collision with root package name */
    public float f17930h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f17931i0;

    /* renamed from: j0, reason: collision with root package name */
    public float f17932j0;

    /* renamed from: k, reason: collision with root package name */
    public m f17933k;

    /* renamed from: k0, reason: collision with root package name */
    public float f17934k0;

    /* renamed from: l, reason: collision with root package name */
    public final Path f17935l;

    /* renamed from: l0, reason: collision with root package name */
    public int f17936l0;

    /* renamed from: m, reason: collision with root package name */
    public C1957e f17937m;

    /* renamed from: m0, reason: collision with root package name */
    public int f17938m0;

    /* renamed from: n, reason: collision with root package name */
    public Bitmap f17939n;

    /* renamed from: n0, reason: collision with root package name */
    public float f17940n0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f17941o;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f17942o0;

    /* renamed from: p, reason: collision with root package name */
    public final int[] f17943p;

    /* renamed from: p0, reason: collision with root package name */
    public c f17944p0;

    /* renamed from: q, reason: collision with root package name */
    public final int[] f17945q;

    /* renamed from: q0, reason: collision with root package name */
    public final boolean f17946q0;

    /* renamed from: r, reason: collision with root package name */
    public final int[] f17947r;

    /* renamed from: r0, reason: collision with root package name */
    public ViewParent f17948r0;

    /* renamed from: s, reason: collision with root package name */
    public float f17949s;

    /* renamed from: s0, reason: collision with root package name */
    public V2 f17950s0;

    /* renamed from: t, reason: collision with root package name */
    public float f17951t;

    /* renamed from: t0, reason: collision with root package name */
    public Hotseat f17952t0;

    /* renamed from: u, reason: collision with root package name */
    public float f17953u;

    /* renamed from: u0, reason: collision with root package name */
    public View f17954u0;

    /* renamed from: v, reason: collision with root package name */
    public float f17955v;

    /* renamed from: v0, reason: collision with root package name */
    public DragLayer f17956v0;

    /* renamed from: w, reason: collision with root package name */
    public float f17957w;

    /* renamed from: w0, reason: collision with root package name */
    public View f17958w0;

    /* renamed from: x, reason: collision with root package name */
    public float f17959x;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f17960x0;

    /* renamed from: y, reason: collision with root package name */
    public float f17961y;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f17962y0;

    /* renamed from: z, reason: collision with root package name */
    public float f17963z;

    /* renamed from: z0, reason: collision with root package name */
    public boolean f17964z0;

    public LiquidGlassView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean F(View view) {
        if (view != null) {
            if (Math.abs(view.getScaleX() - 1.0f) > 0.001f || Math.abs(view.getScaleY() - 1.0f) > 0.001f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void J(View view) {
        if (view != null) {
            if (view instanceof LiquidGlassView) {
                ((LiquidGlassView) view).L();
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    J(viewGroup.getChildAt(i6));
                }
            }
        }
    }

    public static void e0(View view, float f6) {
        if (view != null && view.getVisibility() == 0) {
            if (view instanceof LiquidGlassView) {
                LiquidGlassView liquidGlassView = (LiquidGlassView) view;
                if ((!liquidGlassView.f17902H0 || liquidGlassView.f17911M) && liquidGlassView.B() && liquidGlassView.getVisibility() == 0 && liquidGlassView.getAlpha() > 0.01f) {
                    liquidGlassView.f17887A = f6;
                    m mVar = liquidGlassView.f17933k;
                    if (mVar != null) {
                        mVar.b(liquidGlassView.getCornerRadius(), liquidGlassView.f17953u, liquidGlassView.f17955v, liquidGlassView.f17961y, liquidGlassView.f17963z, liquidGlassView.f17887A);
                        liquidGlassView.invalidate();
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    e0(viewGroup.getChildAt(i6), f6);
                }
            }
        }
    }

    private Bitmap getActiveBackdropBitmap() {
        C1957e c1957e = this.f17937m;
        if (c1957e != null) {
            return c1957e.f22836a;
        }
        return this.f17939n;
    }

    private ViewGroup getActiveContainer() {
        C1957e c1957e = this.f17937m;
        if (c1957e != null) {
            c1957e.getClass();
        }
        return null;
    }

    public final boolean B() {
        if (!this.f17900G0 || N() != 0) {
            return false;
        }
        if (!this.f17902H0 && !Launcher.isUseLiquidGlass) {
            return false;
        }
        return true;
    }

    public final boolean C() {
        if (!this.f17900G0) {
            return false;
        }
        int N5 = N();
        if (N5 != 1 && N5 != 2) {
            return false;
        }
        return true;
    }

    public boolean E() {
        if (!this.f17964z0) {
            return false;
        }
        if (this.f17909L >= 0) {
            return true;
        }
        if ((this.f17902H0 && !this.f17911M) || (this instanceof BubbleTextView) || (this instanceof CustomZoomButton) || (this instanceof EditWidgetButton)) {
            return false;
        }
        return true;
    }

    public final void G() {
        boolean z5;
        if (B() || z()) {
            int glassWidth = getGlassWidth();
            int glassHeight = getGlassHeight();
            if (glassWidth == this.f17927d0 && glassHeight == this.f17928e0) {
                z5 = false;
            } else {
                z5 = true;
            }
            this.f17927d0 = glassWidth;
            this.f17928e0 = glassHeight;
            if (this.f17891C >= 0.0f && z5) {
                float min = Math.min(glassWidth, glassHeight);
                if (min > 0.0f) {
                    float f6 = min * this.f17891C;
                    this.f17889B = f6;
                    m mVar = this.f17933k;
                    if (mVar != null) {
                        mVar.k(f6);
                    }
                }
            }
            I();
            if (B()) {
                m mVar2 = this.f17933k;
                if (mVar2 != null && z5) {
                    mVar2.h(glassWidth, glassHeight);
                    f0();
                }
                b0();
            }
        }
    }

    public void H() {
        m mVar = this.f17933k;
        if (mVar instanceof y) {
            y yVar = (y) mVar;
            C1957e c1957e = this.f17937m;
            if (c1957e != null) {
                yVar.A(c1957e.c());
                yVar.f23062d = true;
                yVar.f23102y0 = true;
                yVar.f23080n0 = Float.NaN;
            }
        }
        this.f17925b0 = null;
        if (B()) {
            boolean j6 = j();
            if (getVisibility() == 0) {
                this.f17960x0 = j6;
                invalidate();
            }
        }
    }

    public final void I() {
        boolean z5;
        boolean z6;
        int glassWidth = getGlassWidth();
        int glassHeight = getGlassHeight();
        if (glassWidth > 0 && glassHeight > 0) {
            float cornerRadius = getCornerRadius();
            q qVar = this.f17888A0;
            if (qVar != null && qVar.G()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (((this.f17933k instanceof C1954b) && (z5 || this.f17962y0 || cornerRadius <= 0.5f || cornerRadius >= Math.min(glassWidth, glassHeight) * 0.495f)) || (!z5 && (this.f17933k instanceof y))) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (glassWidth != this.f0 || glassHeight != this.f17929g0 || cornerRadius != this.f17930h0 || (!z6 && this.f17931i0)) {
                this.f0 = glassWidth;
                this.f17929g0 = glassHeight;
                this.f17930h0 = cornerRadius;
                if (z6) {
                    this.f17931i0 = true;
                } else {
                    w.b(this.f17935l, 0.0f, 0.0f, glassWidth, glassHeight, cornerRadius, cornerRadius);
                    this.f17931i0 = false;
                }
            }
            float glassLeft = getGlassLeft();
            float glassTop = getGlassTop();
            if (z()) {
                if (!this.f17942o0 || glassLeft != this.f17932j0 || glassTop != this.f17934k0 || glassWidth != this.f17936l0 || glassHeight != this.f17938m0 || cornerRadius != this.f17940n0) {
                    this.f17942o0 = true;
                    this.f17932j0 = glassLeft;
                    this.f17934k0 = glassTop;
                    this.f17936l0 = glassWidth;
                    this.f17938m0 = glassHeight;
                    this.f17940n0 = cornerRadius;
                    setClipToOutline(true);
                    if (this.f17944p0 == null) {
                        c cVar = new c(4, this);
                        this.f17944p0 = cVar;
                        setOutlineProvider(cVar);
                        return;
                    }
                    invalidateOutline();
                    return;
                }
                return;
            }
            if (this.f17942o0) {
                this.f17942o0 = false;
                setClipToOutline(false);
            }
        }
    }

    public final void K() {
        ViewParent parent = getParent();
        this.f17948r0 = parent;
        this.f17950s0 = null;
        this.f17952t0 = null;
        this.f17954u0 = null;
        this.f17956v0 = null;
        this.f17958w0 = null;
        Object obj = parent;
        while (obj instanceof View) {
            View view = (View) obj;
            if (this.f17950s0 == null && (view instanceof V2)) {
                this.f17950s0 = (V2) view;
            }
            if (this.f17952t0 == null && (view instanceof Hotseat)) {
                this.f17952t0 = (Hotseat) view;
            }
            if (this.f17954u0 == null && ((view instanceof C1553a2) || (view instanceof Folder) || (view instanceof h) || (view instanceof n) || ((view instanceof LiquidGlassView) && (view.getParent() instanceof Folder)))) {
                this.f17954u0 = view;
            }
            if (this.f17956v0 == null && (view instanceof DragLayer)) {
                this.f17956v0 = (DragLayer) view;
            }
            if (this.f17958w0 == null && ((view instanceof C1553a2) || (view.getParent() instanceof RecyclerView))) {
                this.f17958w0 = view;
            }
            obj = view.getParent();
        }
    }

    public final void L() {
        if (this.f17902H0 && !this.f17911M) {
            return;
        }
        this.f17887A = P.f24693c;
        this.f17953u = P.a(this.f17957w);
        this.f17955v = P.b(this.f17959x);
        if (this.f17933k != null) {
            f0();
        }
        d0();
        invalidate();
    }

    public void M() {
        Bitmap bitmap;
        C1957e c1957e = this.f17937m;
        if (c1957e != null) {
            c1957e.g(this);
            this.f17937m = null;
        }
        if (this.f17941o && (bitmap = this.f17939n) != null && !bitmap.isRecycled()) {
            this.f17939n.recycle();
        }
        this.f17939n = null;
        this.f17941o = false;
        m mVar = this.f17933k;
        if (mVar != null) {
            mVar.c();
            this.f17933k = null;
        }
    }

    public final int N() {
        int i6 = this.f17907K;
        if (i6 >= 0) {
            return i6;
        }
        if (this.f17902H0 && !this.f17911M) {
            return 0;
        }
        return P.f24692b.f24683j;
    }

    public final int O() {
        O o5;
        int i6;
        int i7 = this.f17903I;
        if (i7 != 0) {
            return i7;
        }
        if (!this.f17905J || (i6 = (o5 = P.f24692b).f24688o) <= 0 || !Launcher.isUseLiquidGlass || o5.f24683j != 0) {
            return 0;
        }
        return P.d(o5.f24687n, i6);
    }

    public final void P(float f6, float f7, float[] fArr) {
        boolean z5;
        float f8;
        char c6;
        char c7;
        char c8;
        boolean z6;
        boolean z7;
        V2 v22;
        Hotseat hotseat;
        V2 v23;
        Hotseat hotseat2;
        View view;
        if (getParent() != this.f17948r0) {
            K();
        }
        float abs = Math.abs(getRotation());
        int[] iArr = this.f17943p;
        if (abs <= 0.001f && Math.abs(getScaleX() - 1.0f) <= 0.001f && Math.abs(getScaleY() - 1.0f) <= 0.001f && ((!this.f17946q0 || !((Hotseat) this).f17039X0) && (((v23 = this.f17950s0) == null || !v23.f17413w) && (((hotseat2 = this.f17952t0) == null || !hotseat2.f17039X0) && (((view = this.f17958w0) == null || Math.abs(view.getRotation()) <= 0.001f) && F(this.f17954u0) && F(this.f17956v0)))))) {
            getLocationOnScreen(iArr);
            fArr[0] = iArr[0] + f6;
            fArr[1] = iArr[1] + f7;
            fArr[2] = 1.0f;
            fArr[3] = 0.0f;
            return;
        }
        if (this.f17946q0 && ((Hotseat) this).f17039X0) {
            z5 = true;
        } else {
            z5 = false;
        }
        float f9 = f6;
        float f10 = f7;
        View view2 = this;
        float f11 = 0.0f;
        boolean z8 = false;
        while (true) {
            float rotation = view2.getRotation();
            if (Math.abs(rotation) > 0.001f) {
                f8 = 0.0f;
                c6 = 3;
                double d6 = rotation * 0.017453292519943295d;
                c7 = 2;
                c8 = 1;
                float cos = (float) Math.cos(d6);
                float sin = (float) Math.sin(d6);
                float pivotX = view2.getPivotX();
                float pivotY = view2.getPivotY();
                float f12 = f9 - pivotX;
                float f13 = f10 - pivotY;
                float f14 = ((f12 * cos) + pivotX) - (f13 * sin);
                f10 = (f13 * cos) + (f12 * sin) + pivotY;
                f11 += rotation;
                f9 = f14;
            } else {
                f8 = 0.0f;
                c6 = 3;
                c7 = 2;
                c8 = 1;
            }
            float scaleX = view2.getScaleX();
            float scaleY = view2.getScaleY();
            if (Math.abs(scaleX - 1.0f) > 0.001f || Math.abs(scaleY - 1.0f) > 0.001f) {
                if (view2 != this && !(view2 instanceof C1553a2) && !(view2 instanceof DragLayer) && !(view2 instanceof Folder) && !(view2 instanceof h) && !(view2 instanceof n) && (!(view2 instanceof LiquidGlassView) || !(view2.getParent() instanceof Folder))) {
                    z8 = true;
                } else {
                    z5 = true;
                }
            }
            if (view2 != this && ((view2 == (v22 = this.f17950s0) && v22.f17413w) || ((view2 == (hotseat = this.f17952t0) && hotseat.f17039X0) || ((view2 instanceof Hotseat) && ((Hotseat) view2).f17039X0)))) {
                z5 = true;
            }
            Object parent = view2.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            View view3 = (View) parent;
            f9 += view2.getLeft() - view3.getScrollX();
            f10 += view2.getTop() - view3.getScrollY();
            V2 v24 = this.f17950s0;
            if (view3 == v24 && v24.f17413w) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (view2 == this && this.f17946q0 && ((Hotseat) view2).f17039X0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (!z6) {
                float translationX = view2.getTranslationX() + f9;
                if (!z7) {
                    f9 = translationX;
                    f10 = view2.getTranslationY() + f10;
                } else {
                    f9 = translationX;
                }
            }
            view2 = view3;
        }
        if (!z5 && z8 && Math.abs(f11) <= 0.001f) {
            getLocationOnScreen(iArr);
            fArr[0] = iArr[0] + f6;
            fArr[c8] = iArr[c8] + f7;
            fArr[c7] = 1.0f;
            fArr[c6] = f8;
            return;
        }
        view2.getLocationOnScreen(iArr);
        if (z5 && Math.abs(f11) <= 0.001f) {
            fArr[0] = Math.round(f9 - f6) + iArr[0] + f6;
            fArr[c8] = Math.round(f10 - f7) + iArr[c8] + f7;
        } else {
            fArr[0] = iArr[0] + f9;
            fArr[c8] = iArr[c8] + f10;
        }
        if (Math.abs(f11) > 0.001f) {
            double d7 = f11 * 0.017453292519943295d;
            fArr[c7] = (float) Math.cos(d7);
            fArr[c6] = (float) Math.sin(d7);
        } else {
            fArr[c7] = 1.0f;
            fArr[c6] = f8;
        }
    }

    public final void R(Bitmap bitmap, int i6, int i7, boolean z5, int i8, int i9) {
        C1957e c1957e = this.f17937m;
        if (c1957e != null) {
            c1957e.f(bitmap, i6, i7, i8, i9);
            return;
        }
        Bitmap bitmap2 = this.f17939n;
        if (bitmap2 != bitmap) {
            if (this.f17941o && bitmap2 != null && !bitmap2.isRecycled()) {
                this.f17939n.recycle();
            }
            this.f17939n = bitmap;
        }
        this.f17941o = z5;
        int[] iArr = this.f17947r;
        iArr[0] = i6;
        iArr[1] = i7;
        this.f17915O = Math.max(0, i8);
        this.f17916P = Math.max(0, i9);
        this.f17925b0 = null;
        b0();
    }

    public void S(int i6, int i7) {
        this.f17904I0 = true;
        this.f17906J0 = i6;
        this.f17908K0 = i7;
        this.f17910L0 = 1.0f;
        this.f17912M0 = 1.0f;
        b0();
    }

    public final void T(float f6, float f7, float f8, float f9) {
        this.f17951t = Math.max(0.0f, f6);
        this.f17949s = -1.0f;
        this.f17953u = Math.max(0.0f, Math.min(1.0f, f7));
        this.f17955v = Math.max(0.0f, Math.min(1.0f, f8));
        this.f17889B = Math.max(0.0f, f9);
        if (!B() && !z()) {
            return;
        }
        I();
        if (B()) {
            f0();
        }
        invalidate();
    }

    public final void U(Bitmap bitmap, int i6, int i7, int i8) {
        if (Build.VERSION.SDK_INT >= 33) {
            m mVar = this.f17933k;
            if (mVar instanceof C1954b) {
                C1954b c1954b = (C1954b) mVar;
                if (bitmap != null) {
                    c1954b.getClass();
                    if (!bitmap.isRecycled() && i6 > 0 && i7 > 0) {
                        Bitmap bitmap2 = c1954b.f22756T0;
                        if (bitmap2 != bitmap || c1954b.f22765Y0 != i6 || c1954b.f22767Z0 != i7 || c1954b.f22770a1 != i8) {
                            if (bitmap2 != bitmap) {
                                c1954b.f22759V0 = null;
                                c1954b.U0 = null;
                            }
                            c1954b.f22756T0 = bitmap;
                            c1954b.f22765Y0 = i6;
                            c1954b.f22767Z0 = i7;
                            c1954b.f22770a1 = i8;
                            c1954b.j1 = -1;
                        }
                        if (!B() && getVisibility() == 0) {
                            invalidate();
                            return;
                        }
                    }
                }
                if (c1954b.f22756T0 != null || c1954b.f22759V0 != null) {
                    c1954b.f22756T0 = null;
                    c1954b.U0 = null;
                    c1954b.f22759V0 = null;
                    c1954b.f22761W0.setShader(null);
                    c1954b.f22765Y0 = 0;
                    c1954b.f22767Z0 = 0;
                    c1954b.f22779d1 = 0.0f;
                    c1954b.j1 = -1;
                    if (c1954b.f22754S0 == 2) {
                        c1954b.f22754S0 = 0;
                        RenderNode renderNode = c1954b.f22784g0;
                        if (renderNode != null) {
                            renderNode.discardDisplayList();
                        }
                    }
                }
                if (!B()) {
                }
            }
        }
    }

    public final void V(x xVar, int i6, int i7, float f6, int i8) {
        m mVar = this.f17933k;
        if (mVar instanceof y) {
            y yVar = (y) mVar;
            if (yVar.f23069i != xVar || yVar.f23071j != i6 || yVar.f23073k != i7 || yVar.f23075l != f6 || yVar.f23083p != i8) {
                yVar.f23069i = xVar;
                yVar.f23071j = Math.max(0, i6);
                yVar.f23073k = Math.max(0, i7);
                yVar.f23075l = Math.max(0.0f, f6);
                yVar.f23083p = i8;
                if (xVar != null && yVar.f23093u == null) {
                    yVar.f23093u = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
                }
                if (xVar == null) {
                    yVar.f23081o = 0.0f;
                    yVar.r();
                }
            }
            if (B() && getVisibility() == 0) {
                invalidate();
            }
        }
    }

    public final boolean W() {
        if (!B()) {
            if (C()) {
                if (this.f17907K < 0 && !this.f17911M) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public boolean X() {
        if (B() && this.f17935l != null && this.f17933k != null && getGlassWidth() > 0 && getGlassHeight() > 0) {
            return true;
        }
        return false;
    }

    public final void Y(float f6, float f7, float f8, float f9) {
        this.f17910L0 = Math.max(0.05f, f8);
        this.f17912M0 = Math.max(0.05f, f9);
        this.f17906J0 = f6;
        this.f17908K0 = f7;
        this.f17904I0 = true;
        if (j()) {
            this.f17960x0 = true;
        }
    }

    public final void Z(boolean z5) {
        if (B()) {
            if (!z5 && getGlassWidth() == this.f17927d0 && getGlassHeight() == this.f17928e0) {
                b0();
            } else {
                G();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (java.lang.Math.abs(r0.getRotation()) > 0.001f) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0() {
        if (B() && getVisibility() == 0 && isShown()) {
            m mVar = this.f17933k;
            if (mVar != null && !mVar.e()) {
                if (Math.abs(getRotation()) <= 0.001f) {
                    if (getParent() != this.f17948r0) {
                        K();
                    }
                    View view = this.f17958w0;
                    if (view != null) {
                    }
                }
                long uptimeMillis = SystemClock.uptimeMillis();
                if (uptimeMillis - this.f17922V >= 32) {
                    this.f17922V = uptimeMillis;
                } else {
                    return;
                }
            }
            if (j()) {
                this.f17960x0 = true;
                invalidate();
            }
        }
    }

    public void b0() {
        if (B() && j() && getVisibility() == 0) {
            this.f17960x0 = true;
            invalidate();
        }
    }

    public final void c0(float f6, float f7, float f8, float f9) {
        this.f17910L0 = Math.max(0.05f, f8);
        this.f17912M0 = Math.max(0.05f, f9);
        this.f17906J0 = f6;
        this.f17908K0 = f7;
        this.f17904I0 = true;
        b0();
    }

    public void d0() {
        boolean B5 = B();
        setWillNotDraw(!W());
        if (B5) {
            if (this.f17933k == null) {
                x(getContext(), this.f17914N0);
            }
            if (this.f17937m != null && isAttachedToWindow()) {
                this.f17937m.d(this);
                m mVar = this.f17933k;
                if (mVar instanceof y) {
                    ((y) mVar).A(this.f17937m.c());
                }
            }
            this.f17927d0 = -1;
            this.f17928e0 = -1;
            if (this.f17933k != null && getGlassWidth() > 0 && getGlassHeight() > 0) {
                this.f17927d0 = getGlassWidth();
                int glassHeight = getGlassHeight();
                this.f17928e0 = glassHeight;
                this.f17933k.h(this.f17927d0, glassHeight);
                f0();
            }
            I();
            this.f17918R = Float.NaN;
            this.f17919S = Float.NaN;
            this.f17920T = Float.NaN;
            this.f17921U = Float.NaN;
            this.f17925b0 = null;
            b0();
        } else {
            C1957e c1957e = this.f17937m;
            if (c1957e != null) {
                c1957e.g(this);
            }
            m mVar2 = this.f17933k;
            if (mVar2 != null) {
                mVar2.l();
            }
            this.f17925b0 = null;
            this.f17918R = Float.NaN;
            this.f17919S = Float.NaN;
            this.f17920T = Float.NaN;
            this.f17921U = Float.NaN;
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        B();
        super.draw(canvas);
    }

    public final void f0() {
        m mVar = this.f17933k;
        if (mVar != null) {
            mVar.f();
            this.f17933k.g(this.f17913N);
            this.f17933k.k(this.f17889B);
            this.f17933k.o(O());
            this.f17933k.b(getCornerRadius(), this.f17953u, this.f17955v, this.f17961y, this.f17963z, this.f17887A);
        }
    }

    public final void g0(float f6, float f7, float f8) {
        m mVar = this.f17933k;
        if (mVar instanceof y) {
            y yVar = (y) mVar;
            yVar.getClass();
            float max = Math.max(0.0f, Math.min(1.0f, f8));
            if (yVar.f23077m != f6 || yVar.f23079n != f7 || yVar.f23081o != max) {
                yVar.f23077m = f6;
                yVar.f23079n = f7;
                yVar.f23081o = max;
            } else {
                return;
            }
        } else if (Build.VERSION.SDK_INT >= 33 && (mVar instanceof C1954b)) {
            C1954b c1954b = (C1954b) mVar;
            c1954b.getClass();
            float max2 = Math.max(0.0f, Math.min(1.0f, f8));
            if (c1954b.f22773b1 != f6 || c1954b.f22776c1 != f7 || c1954b.f22779d1 != max2) {
                c1954b.f22773b1 = f6;
                c1954b.f22776c1 = f7;
                c1954b.f22779d1 = max2;
            } else {
                return;
            }
        } else {
            return;
        }
        if (B() && getVisibility() == 0) {
            invalidate();
        }
    }

    public Bitmap getBackdropBitmap() {
        return this.f17939n;
    }

    public C1957e getBackdropManager() {
        return this.f17937m;
    }

    public float getCornerRadius() {
        if (this.f17949s >= 0.0f) {
            return Math.min(getGlassWidth(), getGlassHeight()) * 0.5f * this.f17949s;
        }
        float f6 = this.f17951t;
        if (f6 >= 0.0f) {
            return f6;
        }
        return C1555b0.h(getContext());
    }

    public float getCornerRadiusFraction() {
        return this.f17949s;
    }

    public boolean getDefaultGlassEnabled() {
        return true;
    }

    public int getGlassHeight() {
        return getHeight();
    }

    public int getGlassHeightPx() {
        return getGlassHeight();
    }

    public float getGlassLeft() {
        return 0.0f;
    }

    public float getGlassLeftPx() {
        return getGlassLeft();
    }

    public float getGlassTop() {
        return 0.0f;
    }

    public float getGlassTopPx() {
        return getGlassTop();
    }

    public int getGlassWidth() {
        return getWidth();
    }

    public int getGlassWidthPx() {
        return getGlassWidth();
    }

    public float getRefractionAmountFraction() {
        return this.f17955v;
    }

    public float getRefractionHeightFraction() {
        return this.f17953u;
    }

    public m getRenderer() {
        return this.f17933k;
    }

    public Path getSmoothPath() {
        boolean z5 = this.f17931i0;
        Path path = this.f17935l;
        if (z5) {
            int glassWidth = getGlassWidth();
            int glassHeight = getGlassHeight();
            if (glassWidth > 0 && glassHeight > 0) {
                float cornerRadius = getCornerRadius();
                this.f0 = glassWidth;
                this.f17929g0 = glassHeight;
                this.f17930h0 = cornerRadius;
                w.b(path, 0.0f, 0.0f, glassWidth, glassHeight, cornerRadius, cornerRadius);
                this.f17931i0 = false;
            }
        }
        return path;
    }

    public float getStrokeWidthPx() {
        return this.f17889B;
    }

    public final void h0(int i6, int i7, int i8, int i9) {
        Bitmap bitmap;
        if (this.f17937m == null && (bitmap = this.f17939n) != null && !bitmap.isRecycled()) {
            int max = Math.max(0, i8);
            int max2 = Math.max(0, i9);
            int[] iArr = this.f17947r;
            if (iArr[0] != i6 || iArr[1] != i7 || this.f17915O != max || this.f17916P != max2) {
                iArr[0] = i6;
                iArr[1] = i7;
                this.f17915O = max;
                this.f17916P = max2;
                b0();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x013e, code lost:
    
        if (r8 < (r3 + r12)) goto L91;
     */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j() {
        boolean z5;
        int i6;
        int i7;
        float f6;
        float f7;
        boolean z6;
        int[] iArr;
        float f8;
        int i8;
        int i9;
        float f9;
        float f10;
        ?? r16;
        ?? r17;
        int generationId;
        if (B() && this.f17933k != null) {
            q qVar = this.f17888A0;
            if (qVar != null && qVar.G()) {
                z5 = true;
            } else {
                z5 = false;
            }
            Bitmap activeBackdropBitmap = getActiveBackdropBitmap();
            ViewGroup activeContainer = getActiveContainer();
            if ((activeBackdropBitmap != null || z5) && (this.f17904I0 || (isAttachedToWindow() && getWidth() > 0 && getHeight() > 0))) {
                boolean z7 = this.f17904I0;
                float[] fArr = this.f17917Q;
                if (z7) {
                    fArr[0] = getGlassLeft() + this.f17906J0;
                    fArr[1] = getGlassTop() + this.f17908K0;
                    fArr[2] = 1.0f;
                    fArr[3] = 0.0f;
                } else {
                    P(getGlassLeft(), getGlassTop(), fArr);
                }
                C1957e c1957e = this.f17937m;
                int[] iArr2 = this.f17945q;
                if (c1957e != null) {
                    c1957e.b(iArr2);
                } else if (activeContainer != null) {
                    activeContainer.getLocationOnScreen(iArr2);
                } else {
                    int[] iArr3 = this.f17947r;
                    iArr2[0] = iArr3[0];
                    iArr2[1] = iArr3[1];
                }
                float f11 = fArr[0];
                float f12 = fArr[1];
                float f13 = fArr[2];
                float f14 = fArr[3];
                C1957e c1957e2 = this.f17937m;
                if (c1957e2 != null) {
                    i6 = c1957e2.f22841h;
                } else {
                    i6 = this.f17915O;
                }
                int i10 = i6;
                if (c1957e2 != null) {
                    i7 = c1957e2.f22842i;
                } else {
                    i7 = this.f17916P;
                }
                int i11 = i7;
                boolean z8 = this.f17904I0;
                if (z8) {
                    f6 = this.f17910L0;
                } else {
                    f6 = 1.0f;
                }
                if (z8) {
                    f7 = this.f17912M0;
                } else {
                    f7 = 1.0f;
                }
                if (f11 == this.f17894D0 && f12 == this.f17896E0 && f6 == this.f17890B0 && f7 == this.f17892C0) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (!z5 && !z6) {
                    iArr = iArr2;
                    f8 = f12;
                    i8 = i10;
                    i9 = i11;
                    f9 = f6;
                    f10 = f7;
                } else {
                    this.f17933k.i(f11, f12, iArr2[0], iArr2[1], i10, i11, f6, f7);
                    iArr = iArr2;
                    f8 = f12;
                    i8 = i10;
                    i9 = i11;
                    f9 = f6;
                    f10 = f7;
                    this.f17894D0 = f11;
                    this.f17896E0 = f8;
                }
                if (activeBackdropBitmap == null) {
                    this.f17890B0 = f9;
                    this.f17892C0 = f10;
                    return z6;
                }
                if (!this.f17904I0 && this.f17937m != null && i8 > 0 && i9 > 0) {
                    int glassWidth = getGlassWidth();
                    int glassHeight = getGlassHeight();
                    if (glassWidth > 0 && glassHeight > 0) {
                        r16 = 0;
                        r17 = 1;
                        if (glassWidth + f11 > iArr[0] && f11 < r2 + i8) {
                            if (glassHeight + f8 > iArr[1]) {
                            }
                        }
                        this.f17918R = Float.NaN;
                        return false;
                    }
                }
                r16 = 0;
                r17 = 1;
                float f15 = f11 - iArr[r16];
                float f16 = f8 - iArr[r17];
                C1957e c1957e3 = this.f17937m;
                if (c1957e3 != null) {
                    generationId = c1957e3.f22843j;
                } else {
                    generationId = activeBackdropBitmap.getGenerationId();
                }
                if (f15 != this.f17918R || f16 != this.f17919S || f13 != this.f17920T || f14 != this.f17921U || f9 != this.f17890B0 || f10 != this.f17892C0 || i8 != this.f17923W || i9 != this.f17924a0 || activeBackdropBitmap != this.f17925b0 || generationId != this.f17926c0 || z5) {
                    this.f17918R = f15;
                    this.f17919S = f16;
                    this.f17920T = f13;
                    this.f17921U = f14;
                    this.f17890B0 = f9;
                    this.f17892C0 = f10;
                    this.f17923W = i8;
                    this.f17924a0 = i9;
                    this.f17925b0 = activeBackdropBitmap;
                    this.f17926c0 = generationId;
                    int[] iArr4 = iArr;
                    this.f17933k.j(activeBackdropBitmap, generationId, f11, f8, iArr4[r16], iArr4[r17], i8, i9, f13, f14);
                    return r17;
                }
                return r16;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
        } catch (Throwable unused) {
        }
        K();
        if (B()) {
            if (this.f17933k == null) {
                if (!this.f17902H0 || this.f17911M) {
                    this.f17887A = P.f24693c;
                    this.f17953u = P.a(this.f17957w);
                    this.f17955v = P.b(this.f17959x);
                }
                setWillNotDraw(!W());
                x(getContext(), this.f17914N0);
                this.f17927d0 = -1;
                this.f17928e0 = -1;
                if (this.f17933k != null && getGlassWidth() > 0 && getGlassHeight() > 0) {
                    this.f17927d0 = getGlassWidth();
                    int glassHeight = getGlassHeight();
                    this.f17928e0 = glassHeight;
                    this.f17933k.h(this.f17927d0, glassHeight);
                    f0();
                }
                I();
            } else if (willNotDraw() && W()) {
                setWillNotDraw(false);
            }
            C1957e c1957e = this.f17937m;
            if (c1957e != null) {
                c1957e.d(this);
                m mVar = this.f17933k;
                if (mVar instanceof y) {
                    ((y) mVar).A(this.f17937m.c());
                }
            }
            b0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f17898F0);
        this.f17960x0 = false;
        this.f17948r0 = null;
        this.f17950s0 = null;
        this.f17952t0 = null;
        this.f17954u0 = null;
        this.f17956v0 = null;
        this.f17958w0 = null;
        try {
            super.onDetachedFromWindow();
        } catch (Throwable unused) {
        }
        C1957e c1957e = this.f17937m;
        if (c1957e != null) {
            c1957e.g(this);
        }
        m mVar = this.f17933k;
        if (mVar != null) {
            mVar.l();
        }
        this.f17925b0 = null;
        this.f17918R = Float.NaN;
        this.f17919S = Float.NaN;
        this.f17920T = Float.NaN;
        this.f17921U = Float.NaN;
        this.f17894D0 = Float.NaN;
        this.f17896E0 = Float.NaN;
        this.f17890B0 = 1.0f;
        this.f17892C0 = 1.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (X()) {
            s(canvas, this.f17935l, getGlassLeft(), getGlassTop());
        } else if (C() && (this.f17907K >= 0 || this.f17911M)) {
            u(canvas, getGlassLeft(), getGlassTop());
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        Z(z5);
    }

    @Override // android.view.View
    public void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (!B() && !z()) {
            return;
        }
        G();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i6) {
        super.onVisibilityChanged(view, i6);
        if (i6 == 0 && B()) {
            l lVar = this.f17898F0;
            removeCallbacks(lVar);
            post(lVar);
        }
    }

    public final void q() {
        if (!this.f17904I0 && this.f17910L0 == 1.0f && this.f17912M0 == 1.0f) {
            return;
        }
        this.f17904I0 = false;
        this.f17910L0 = 1.0f;
        this.f17912M0 = 1.0f;
        this.f17890B0 = 1.0f;
        this.f17892C0 = 1.0f;
        b0();
    }

    public final void r() {
        V(null, 0, 0, 0.0f, 0);
        U(null, 0, 0, 0);
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect, boolean z5) {
        return false;
    }

    public final void s(Canvas canvas, Path path, float f6, float f7) {
        boolean z5;
        q qVar;
        q qVar2;
        if (B() && this.f17933k != null) {
            boolean z6 = false;
            if (this.f17960x0) {
                this.f17960x0 = false;
            } else {
                j();
            }
            if (path == this.f17935l && this.f17931i0) {
                if (canvas.isHardwareAccelerated() && (this.f17933k instanceof C1954b) && (qVar2 = this.f17888A0) != null && qVar2.G()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!canvas.isHardwareAccelerated() || (!z5 && !this.f17962y0 && (qVar = this.f17888A0) != null && qVar.G() && getCornerRadius() > 0.5f && getCornerRadius() < Math.min(getGlassWidth(), getGlassHeight()) * 0.495f)) {
                    path = getSmoothPath();
                }
            }
            if (path == null) {
                this.f17933k.getClass();
            }
            if (f6 != 0.0f || f7 != 0.0f) {
                z6 = true;
            }
            if (z6) {
                canvas.save();
                canvas.translate(f6, f7);
            }
            this.f17933k.o(O());
            this.f17933k.n(canvas, path);
            w(canvas, path);
            if (z6) {
                canvas.restore();
            }
        }
    }

    public void setApplyThemeOverlay(boolean z5) {
        if (this.f17905J == z5) {
            return;
        }
        this.f17905J = z5;
        m mVar = this.f17933k;
        if (mVar != null) {
            mVar.o(O());
        }
        invalidate();
    }

    public void setBackdropBitmap(Bitmap bitmap) {
        R(bitmap, 0, 0, false, 0, 0);
    }

    public void setBackdropManager(C1957e c1957e) {
        x xVar;
        C1957e c1957e2 = this.f17937m;
        if (c1957e2 != c1957e) {
            if (c1957e2 != null) {
                c1957e2.g(this);
            }
            this.f17937m = c1957e;
            if (c1957e != null && B()) {
                this.f17937m.d(this);
            }
            m mVar = this.f17933k;
            if (mVar instanceof y) {
                y yVar = (y) mVar;
                C1957e c1957e3 = this.f17937m;
                if (c1957e3 != null) {
                    xVar = c1957e3.c();
                } else {
                    xVar = null;
                }
                yVar.A(xVar);
            }
            this.f17925b0 = null;
            if (B()) {
                b0();
            }
        }
    }

    public void setChromaticAberration(float f6) {
        this.f17963z = Math.max(0.0f, Math.min(1.0f, f6));
        f0();
        invalidate();
    }

    public void setCornerRadius(float f6) {
        this.f17951t = Math.max(0.0f, f6);
        this.f17949s = -1.0f;
        if (!B() && !z()) {
            return;
        }
        I();
        if (B()) {
            f0();
        }
        invalidate();
    }

    public void setCornerRadiusFraction(float f6) {
        this.f17949s = Math.max(0.0f, Math.min(1.0f, f6));
        this.f17951t = -1.0f;
        if (!B() && !z()) {
            return;
        }
        I();
        if (B()) {
            f0();
        }
        invalidate();
    }

    public void setDepthEffect(float f6) {
        this.f17961y = Math.max(0.0f, Math.min(1.0f, f6));
        f0();
        invalidate();
    }

    public void setExplicitGlassStyle(int i6) {
        if (this.f17907K == i6) {
            return;
        }
        this.f17907K = i6;
        d0();
    }

    public void setExplicitOverlayColor(int i6) {
        if (this.f17903I == i6) {
            return;
        }
        this.f17903I = i6;
        m mVar = this.f17933k;
        if (mVar != null) {
            mVar.o(O());
        }
        invalidate();
    }

    public void setExplicitSeasonalOverlay(int i6) {
        if (this.f17909L != i6) {
            this.f17909L = i6;
            invalidate();
        }
    }

    public void setFollowGlobalGlassStyleWhenIgnored(boolean z5) {
        if (this.f17911M == z5) {
            return;
        }
        this.f17911M = z5;
        if (this.f17902H0 && !z5) {
            this.f17953u = this.f17957w;
            this.f17955v = this.f17959x;
        } else {
            this.f17887A = P.f24693c;
            this.f17953u = P.a(this.f17957w);
            this.f17955v = P.b(this.f17959x);
        }
        d0();
    }

    public void setGlassEnabled(boolean z5) {
        if (this.f17900G0 == z5) {
            return;
        }
        this.f17900G0 = z5;
        d0();
    }

    public void setHighlightAngle(float f6) {
        this.f17887A = f6;
        if (this.f17913N == p.f22917l) {
            this.f17913N = p.f22916k;
        }
        f0();
        invalidate();
    }

    public void setHighlightBlendMode(o oVar) {
        m mVar = this.f17933k;
        if (mVar != null) {
            mVar.f();
        }
        invalidate();
    }

    public void setHighlightStyle(p pVar) {
        this.f17913N = pVar;
        m mVar = this.f17933k;
        if (mVar != null) {
            mVar.g(pVar);
        }
        invalidate();
    }

    public void setIgnoreGlobalToggle(boolean z5) {
        if (this.f17902H0 == z5) {
            return;
        }
        this.f17902H0 = z5;
        d0();
    }

    public void setLiveBackdropSource(q qVar) {
        if (this.f17888A0 == qVar) {
            return;
        }
        this.f17888A0 = qVar;
        this.f17894D0 = Float.NaN;
        this.f17896E0 = Float.NaN;
        m mVar = this.f17933k;
        if (mVar != null) {
            mVar.m(qVar);
        }
        this.f17931i0 = true;
        I();
        invalidate();
    }

    public void setMotionLodEnabled(boolean z5) {
        boolean z6;
        if (this.f17962y0 != z5) {
            this.f17962y0 = z5;
            m mVar = this.f17933k;
            if (mVar != null) {
                mVar.d(z5);
                if (!z5 && B() && getVisibility() == 0) {
                    q qVar = this.f17888A0;
                    if (qVar != null && qVar.G()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6 && (this.f17933k instanceof C1954b)) {
                        if (this.f17963z > 0.0f) {
                            invalidate();
                        }
                    } else if (z6) {
                        I();
                        invalidate();
                    } else if (this.f17963z > 0.0f && Math.min(getGlassWidth(), getGlassHeight()) <= 280) {
                        invalidate();
                    }
                }
            }
        }
    }

    public void setRefractionAmountFraction(float f6) {
        float max = Math.max(0.0f, Math.min(1.0f, f6));
        this.f17959x = max;
        if (!this.f17902H0 || this.f17911M) {
            max = P.b(max);
        }
        this.f17955v = max;
        f0();
        invalidate();
    }

    public void setRefractionHeightFraction(float f6) {
        float max = Math.max(0.0f, Math.min(1.0f, f6));
        this.f17957w = max;
        if (!this.f17902H0 || this.f17911M) {
            max = P.a(max);
        }
        this.f17953u = max;
        f0();
        invalidate();
    }

    public void setRenderer(m mVar) {
        C1957e c1957e;
        m mVar2 = this.f17933k;
        if (mVar2 != null) {
            mVar2.c();
        }
        this.f17933k = mVar;
        this.f17918R = Float.NaN;
        this.f17919S = Float.NaN;
        this.f17920T = Float.NaN;
        this.f17921U = Float.NaN;
        this.f17925b0 = null;
        if (mVar != null) {
            if ((mVar instanceof y) && (c1957e = this.f17937m) != null) {
                ((y) mVar).A(c1957e.c());
            }
            m mVar3 = this.f17933k;
            getContext();
            mVar3.a();
            this.f17933k.h(getWidth(), getHeight());
            this.f17933k.f();
            this.f17933k.g(this.f17913N);
            this.f17933k.k(this.f17889B);
            this.f17933k.d(this.f17962y0);
            q qVar = this.f17888A0;
            if (qVar != null) {
                this.f17933k.m(qVar);
            }
            f0();
            j();
        }
        invalidate();
    }

    @Override // android.view.View
    public void setScaleX(float f6) {
        if (!Float.isNaN(f6) && !Float.isInfinite(f6)) {
            super.setScaleX(f6);
        }
    }

    @Override // android.view.View
    public void setScaleY(float f6) {
        if (!Float.isNaN(f6) && !Float.isInfinite(f6)) {
            super.setScaleY(f6);
        }
    }

    public void setSnowflakesEnabled(boolean z5) {
        if (this.f17964z0 != z5) {
            this.f17964z0 = z5;
            invalidate();
        }
    }

    public void setStrokeWidthPx(float f6) {
        float max = Math.max(0.0f, f6);
        this.f17889B = max;
        m mVar = this.f17933k;
        if (mVar != null) {
            mVar.k(max);
        }
        invalidate();
    }

    public final void t(Canvas canvas) {
        if (B() && this.f17933k != null) {
            s(canvas, getSmoothPath(), 0.0f, 0.0f);
        } else if (C()) {
            if (this.f17907K >= 0 || this.f17911M) {
                u(canvas, 0.0f, 0.0f);
            }
        }
    }

    public final void u(Canvas canvas, float f6, float f7) {
        boolean z5;
        C1893f c1893f;
        C1957e c1957e;
        Bitmap bitmap;
        int i6;
        C1893f c1893f2;
        int i7;
        C1893f c1893f3;
        float f8;
        float f9;
        int glassWidth = getGlassWidth();
        int glassHeight = getGlassHeight();
        if (glassWidth > 0 && glassHeight > 0) {
            int N5 = N();
            Path smoothPath = getSmoothPath();
            if (f6 == 0.0f && f7 == 0.0f) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5) {
                canvas.save();
                canvas.translate(f6, f7);
            }
            if (N5 == 1) {
                Launcher k5 = C1893f.k();
                if (k5 != null) {
                    c1893f = k5.getBlurWallpaperProvider();
                } else {
                    c1893f = null;
                }
                if ((c1893f == null || ((this.f17902H0 && !this.f17911M) || (bitmap = c1893f.g) == null || bitmap.isRecycled())) && ((c1957e = this.f17937m) == null || (bitmap = c1957e.f22836a) == null || bitmap.isRecycled())) {
                    Bitmap bitmap2 = this.f17939n;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        bitmap = this.f17939n;
                    } else if (c1893f != null) {
                        bitmap = c1893f.g;
                    } else {
                        bitmap = null;
                    }
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    if (this.f17899G != bitmap || this.f17901H == null) {
                        this.f17899G = bitmap;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        this.f17901H = new BitmapShader(bitmap, tileMode, tileMode);
                    }
                    C1957e c1957e2 = this.f17937m;
                    if ((c1957e2 == null || (i6 = c1957e2.f22841h) <= 0) && (i6 = this.f17915O) <= 0) {
                        Launcher k6 = C1893f.k();
                        if (k6 != null) {
                            c1893f2 = k6.getBlurWallpaperProvider();
                        } else {
                            c1893f2 = null;
                        }
                        if (c1893f2 != null && c1893f2.m() > 0) {
                            i6 = c1893f2.m();
                        } else {
                            i6 = bitmap.getWidth();
                        }
                    }
                    C1957e c1957e3 = this.f17937m;
                    if ((c1957e3 == null || (i7 = c1957e3.f22842i) <= 0) && (i7 = this.f17916P) <= 0) {
                        Launcher k7 = C1893f.k();
                        if (k7 != null) {
                            c1893f3 = k7.getBlurWallpaperProvider();
                        } else {
                            c1893f3 = null;
                        }
                        if (c1893f3 != null && c1893f3.l() > 0) {
                            i7 = c1893f3.l();
                        } else {
                            i7 = bitmap.getHeight();
                        }
                    }
                    float max = i6 / Math.max(1.0f, bitmap.getWidth());
                    float max2 = i7 / Math.max(1.0f, bitmap.getHeight());
                    if (this.f17904I0) {
                        f8 = this.f17906J0;
                        f9 = this.f17908K0;
                    } else {
                        getLocationOnScreen(this.f17943p);
                        int[] iArr = this.f17943p;
                        f8 = f6 + iArr[0];
                        f9 = f7 + iArr[1];
                    }
                    C1957e c1957e4 = this.f17937m;
                    if (c1957e4 != null) {
                        c1957e4.b(this.f17945q);
                    } else {
                        int[] iArr2 = this.f17945q;
                        int[] iArr3 = this.f17947r;
                        iArr2[0] = iArr3[0];
                        iArr2[1] = iArr3[1];
                    }
                    this.f17897F.setScale(max, max2);
                    Matrix matrix = this.f17897F;
                    int[] iArr4 = this.f17945q;
                    matrix.postTranslate(iArr4[0] - f8, iArr4[1] - f9);
                    this.f17901H.setLocalMatrix(this.f17897F);
                    this.f17895E.setShader(this.f17901H);
                    this.f17895E.setColor(-1);
                    canvas.drawPath(smoothPath, this.f17895E);
                    this.f17895E.setShader(null);
                }
                this.f17893D.setColor(687865855);
                canvas.drawPath(smoothPath, this.f17893D);
            } else {
                this.f17893D.setColor(922746879);
                canvas.drawPath(smoothPath, this.f17893D);
            }
            int O5 = O();
            if (O5 != 0) {
                this.f17893D.setColor(O5);
                canvas.drawPath(smoothPath, this.f17893D);
            }
            w(canvas, smoothPath);
            if (z5) {
                canvas.restore();
            }
        }
    }

    public final void w(Canvas canvas, Path path) {
        if (E()) {
            int i6 = this.f17909L;
            if (i6 < 0) {
                i6 = P.f24692b.f24690q;
            }
            int i7 = i6;
            int i8 = G.f24578a;
            if (i7 != 1 && i7 != 3) {
                return;
            }
            int glassWidth = getGlassWidth();
            int glassHeight = getGlassHeight();
            if (glassWidth > 0 && glassHeight > 0) {
                if (path == null || path.isEmpty()) {
                    path = getSmoothPath();
                }
                G.f(canvas, path, glassWidth, glassHeight, getResources().getDisplayMetrics().density, System.identityHashCode(this), i7, 1.0f);
            }
        }
    }

    public final void x(Context context, int i6) {
        int i7;
        C1957e c1957e;
        if (B()) {
            if (i6 != 0) {
                this.f17933k = m3.n.e(i6);
            } else {
                if (Build.VERSION.SDK_INT >= 33) {
                    i7 = 1;
                } else {
                    i7 = 2;
                }
                this.f17933k = m3.n.e(i7);
            }
            m mVar = this.f17933k;
            if (mVar != null) {
                if ((mVar instanceof y) && (c1957e = this.f17937m) != null) {
                    ((y) mVar).A(c1957e.c());
                }
                this.f17933k.a();
                this.f17933k.f();
                this.f17933k.g(this.f17913N);
                this.f17933k.k(this.f17889B);
                this.f17933k.d(this.f17962y0);
                q qVar = this.f17888A0;
                if (qVar != null) {
                    this.f17933k.m(qVar);
                }
                f0();
            }
        }
    }

    public boolean z() {
        return this instanceof CustomizeGlassCardView;
    }

    public LiquidGlassView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f17935l = new Path();
        this.f17941o = false;
        this.f17943p = new int[2];
        this.f17945q = new int[2];
        this.f17947r = new int[2];
        this.f17949s = -1.0f;
        this.f17951t = -1.0f;
        this.f17953u = 0.2f;
        this.f17955v = 0.2f;
        this.f17957w = 0.2f;
        this.f17959x = 0.2f;
        float f6 = 1.0f;
        this.f17961y = 1.0f;
        this.f17963z = 0.39f;
        this.f17887A = 45.0f;
        this.f17889B = 2.4f;
        this.f17891C = -1.0f;
        Paint paint = new Paint(1);
        this.f17893D = paint;
        Paint paint2 = new Paint(3);
        this.f17895E = paint2;
        this.f17897F = new Matrix();
        this.f17903I = 0;
        this.f17905J = true;
        this.f17907K = -1;
        this.f17909L = -1;
        this.f17911M = false;
        p pVar = p.f22916k;
        this.f17913N = pVar;
        this.f17915O = 0;
        this.f17916P = 0;
        this.f17917Q = new float[]{0.0f, 0.0f, 1.0f, 0.0f};
        this.f17918R = Float.NaN;
        this.f17919S = Float.NaN;
        this.f17920T = Float.NaN;
        this.f17921U = Float.NaN;
        this.f17922V = 0L;
        this.f17923W = 0;
        this.f17924a0 = 0;
        this.f17925b0 = null;
        this.f17926c0 = 0;
        this.f17927d0 = -1;
        this.f17928e0 = -1;
        this.f0 = -1;
        this.f17929g0 = -1;
        this.f17930h0 = -1.0f;
        this.f17931i0 = true;
        this.f17932j0 = Float.NaN;
        this.f17934k0 = Float.NaN;
        this.f17936l0 = -1;
        this.f17938m0 = -1;
        this.f17940n0 = -1.0f;
        this.f17942o0 = false;
        this.f17946q0 = false;
        this.f17948r0 = null;
        this.f17950s0 = null;
        this.f17952t0 = null;
        this.f17954u0 = null;
        this.f17956v0 = null;
        this.f17958w0 = null;
        this.f17960x0 = false;
        this.f17962y0 = false;
        this.f17964z0 = true;
        this.f17890B0 = 1.0f;
        this.f17892C0 = 1.0f;
        this.f17894D0 = Float.NaN;
        this.f17896E0 = Float.NaN;
        this.f17898F0 = new l(23, this);
        this.f17900G0 = true;
        this.f17902H0 = false;
        this.f17904I0 = false;
        this.f17906J0 = 0.0f;
        this.f17908K0 = 0.0f;
        this.f17910L0 = 1.0f;
        this.f17912M0 = 1.0f;
        this.f17946q0 = this instanceof Hotseat;
        this.f17900G0 = getDefaultGlassEnabled();
        this.f17914N0 = 0;
        if (context != null && context.getResources() != null) {
            f6 = context.getResources().getDisplayMetrics().density;
        }
        float f7 = f6 * 0.8f;
        this.f17889B = f7;
        if (attributeSet != null && context != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20318q);
            try {
                this.f17900G0 = obtainStyledAttributes.getBoolean(0, this.f17900G0);
                if (obtainStyledAttributes.hasValue(2)) {
                    this.f17949s = obtainStyledAttributes.getFloat(2, -1.0f);
                }
                this.f17953u = obtainStyledAttributes.getFloat(10, this.f17953u);
                this.f17955v = obtainStyledAttributes.getFloat(9, this.f17955v);
                this.f17961y = obtainStyledAttributes.getFloat(3, this.f17961y);
                this.f17963z = obtainStyledAttributes.getFloat(1, this.f17963z);
                this.f17887A = obtainStyledAttributes.getFloat(5, this.f17887A);
                this.f17889B = obtainStyledAttributes.getDimension(11, f7);
                if (obtainStyledAttributes.hasValue(8)) {
                    this.f17891C = obtainStyledAttributes.getFloat(8, -1.0f);
                }
                obtainStyledAttributes.getInt(6, 3);
                int i7 = obtainStyledAttributes.getInt(7, 0);
                if (i7 == 1) {
                    this.f17913N = p.f22917l;
                } else if (i7 == 2) {
                    this.f17913N = p.f22918m;
                } else {
                    this.f17913N = pVar;
                }
                int i8 = obtainStyledAttributes.getInt(4, 0);
                if (i8 == 1) {
                    this.f17914N0 = 1;
                } else if (i8 == 2) {
                    this.f17914N0 = 2;
                }
                obtainStyledAttributes.recycle();
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f17957w = this.f17953u;
        this.f17959x = this.f17955v;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setStyle(style);
        if (!this.f17902H0) {
            this.f17887A = P.f24693c;
            if (P.f24692b.f24684k >= 0) {
                this.f17953u = P.a(this.f17957w);
            }
            if (P.f24692b.f24685l >= 0) {
                this.f17955v = P.b(this.f17959x);
            }
        }
        setWillNotDraw(!W());
        x(getContext(), this.f17914N0);
    }
}
