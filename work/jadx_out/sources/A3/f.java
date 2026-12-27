package A3;

import O.S;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class f extends ViewGroup {

    /* renamed from: U, reason: collision with root package name */
    public static final int[] f105U = {R.attr.gravity};

    /* renamed from: A, reason: collision with root package name */
    public View f106A;

    /* renamed from: B, reason: collision with root package name */
    public e f107B;

    /* renamed from: C, reason: collision with root package name */
    public e f108C;

    /* renamed from: D, reason: collision with root package name */
    public float f109D;

    /* renamed from: E, reason: collision with root package name */
    public int f110E;

    /* renamed from: F, reason: collision with root package name */
    public float f111F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f112G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f113H;

    /* renamed from: I, reason: collision with root package name */
    public float f114I;

    /* renamed from: J, reason: collision with root package name */
    public float f115J;

    /* renamed from: K, reason: collision with root package name */
    public float f116K;

    /* renamed from: L, reason: collision with root package name */
    public float f117L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f118M;

    /* renamed from: N, reason: collision with root package name */
    public final CopyOnWriteArrayList f119N;

    /* renamed from: O, reason: collision with root package name */
    public View.OnClickListener f120O;

    /* renamed from: P, reason: collision with root package name */
    public final i f121P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f122Q;

    /* renamed from: R, reason: collision with root package name */
    public final Rect f123R;

    /* renamed from: S, reason: collision with root package name */
    public final int[] f124S;

    /* renamed from: T, reason: collision with root package name */
    public final int[] f125T;

    /* renamed from: k, reason: collision with root package name */
    public int f126k;

    /* renamed from: l, reason: collision with root package name */
    public int f127l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f128m;

    /* renamed from: n, reason: collision with root package name */
    public final Drawable f129n;

    /* renamed from: o, reason: collision with root package name */
    public int f130o;

    /* renamed from: p, reason: collision with root package name */
    public int f131p;

    /* renamed from: q, reason: collision with root package name */
    public int f132q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f133r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f134s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f135t;

    /* renamed from: u, reason: collision with root package name */
    public View f136u;

    /* renamed from: v, reason: collision with root package name */
    public int f137v;

    /* renamed from: w, reason: collision with root package name */
    public View f138w;

    /* renamed from: x, reason: collision with root package name */
    public final int f139x;

    /* renamed from: y, reason: collision with root package name */
    public a f140y;

    /* renamed from: z, reason: collision with root package name */
    public View f141z;

    /* JADX WARN: Removed duplicated region for block: B:18:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0123  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, A3.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Interpolator interpolator;
        this.f126k = 400;
        this.f127l = -1728053248;
        this.f128m = new Paint();
        this.f130o = -1;
        this.f131p = -1;
        this.f132q = -1;
        this.f134s = false;
        this.f135t = true;
        this.f137v = -1;
        this.f140y = new Object();
        e eVar = e.f100l;
        this.f107B = eVar;
        this.f108C = eVar;
        this.f111F = 1.0f;
        this.f118M = false;
        this.f119N = new CopyOnWriteArrayList();
        this.f122Q = true;
        this.f123R = new Rect();
        this.f124S = new int[2];
        this.f125T = new int[2];
        if (isInEditMode()) {
            this.f129n = null;
            this.f121P = null;
            return;
        }
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f105U);
            if (obtainStyledAttributes != null) {
                setGravity(obtainStyledAttributes.getInt(0, 0));
                obtainStyledAttributes.recycle();
            }
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20294A);
            if (obtainStyledAttributes2 != null) {
                this.f130o = obtainStyledAttributes2.getDimensionPixelSize(7, -1);
                this.f131p = obtainStyledAttributes2.getDimensionPixelSize(11, -1);
                this.f132q = obtainStyledAttributes2.getDimensionPixelSize(8, -1);
                this.f126k = obtainStyledAttributes2.getInt(4, 400);
                this.f127l = obtainStyledAttributes2.getColor(3, -1728053248);
                this.f137v = obtainStyledAttributes2.getResourceId(2, -1);
                this.f139x = obtainStyledAttributes2.getResourceId(10, -1);
                this.f134s = obtainStyledAttributes2.getBoolean(6, false);
                this.f135t = obtainStyledAttributes2.getBoolean(1, true);
                this.f111F = obtainStyledAttributes2.getFloat(0, 1.0f);
                this.f107B = e.values()[obtainStyledAttributes2.getInt(5, 1)];
                int resourceId = obtainStyledAttributes2.getResourceId(9, -1);
                if (resourceId != -1) {
                    interpolator = AnimationUtils.loadInterpolator(context, resourceId);
                } else {
                    interpolator = null;
                }
                obtainStyledAttributes2.recycle();
                float f6 = context.getResources().getDisplayMetrics().density;
                if (this.f130o == -1) {
                    this.f130o = (int) ((68.0f * f6) + 0.5f);
                }
                if (this.f131p == -1) {
                    this.f131p = (int) ((f6 * 0.0f) + 0.5f);
                }
                if (this.f132q == -1) {
                    this.f132q = (int) (0.0f * f6);
                }
                if (this.f131p <= 0) {
                    if (this.f133r) {
                        this.f129n = context.getDrawable(com.google.android.renderscript.R.drawable.above_shadow);
                    } else {
                        this.f129n = context.getDrawable(com.google.android.renderscript.R.drawable.below_shadow);
                    }
                } else {
                    this.f129n = null;
                }
                setWillNotDraw(false);
                i iVar = new i(getContext(), this, interpolator, new R0.f(1, this));
                iVar.f147b = (int) (2.0f * iVar.f147b);
                this.f121P = iVar;
                iVar.f156m = this.f126k * f6;
                this.f113H = true;
            }
        }
        interpolator = null;
        float f62 = context.getResources().getDisplayMetrics().density;
        if (this.f130o == -1) {
        }
        if (this.f131p == -1) {
        }
        if (this.f132q == -1) {
        }
        if (this.f131p <= 0) {
        }
        setWillNotDraw(false);
        i iVar2 = new i(getContext(), this, interpolator, new R0.f(1, this));
        iVar2.f147b = (int) (2.0f * iVar2.f147b);
        this.f121P = iVar2;
        iVar2.f156m = this.f126k * f62;
        this.f113H = true;
    }

    public final void a(d dVar) {
        Objects.toString(dVar);
        synchronized (this.f119N) {
            this.f119N.add(dVar);
        }
    }

    public final void b() {
        if (this.f132q > 0) {
            this.f106A.setTranslationY(getCurrentParallaxOffset());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Objects.toString(layoutParams);
        if ((layoutParams instanceof c) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void computeScroll() {
        i iVar = this.f121P;
        if (iVar != null) {
            boolean z5 = false;
            if (iVar.f160q != null) {
                if (iVar.f146a == 2) {
                    OverScroller overScroller = iVar.f158o;
                    boolean computeScrollOffset = overScroller.computeScrollOffset();
                    int currX = overScroller.getCurrX();
                    int currY = overScroller.getCurrY();
                    int left = currX - iVar.f160q.getLeft();
                    int top = currY - iVar.f160q.getTop();
                    if (left != 0) {
                        iVar.f160q.offsetLeftAndRight(left);
                    }
                    if (top != 0) {
                        iVar.f160q.offsetTopAndBottom(top);
                    }
                    if (left != 0 || top != 0) {
                        iVar.f159p.B(currY, iVar.f160q);
                    }
                    if (computeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                        overScroller.abortAnimation();
                        computeScrollOffset = overScroller.isFinished();
                    }
                    if (!computeScrollOffset) {
                        iVar.f162s.post(iVar.f163t);
                    }
                }
                if (iVar.f146a == 2) {
                    z5 = true;
                }
            }
            if (z5) {
                if (!isEnabled()) {
                    iVar.a();
                } else {
                    WeakHashMap weakHashMap = S.f2213a;
                    postInvalidateOnAnimation();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action;
        int i6;
        boolean z5;
        i iVar = this.f121P;
        try {
            action = motionEvent.getAction();
        } catch (Throwable th) {
            th.getMessage();
        }
        if (iVar.f146a == 2 && action == 0) {
            return true;
        }
        if (isEnabled() && h() && (!this.f112G || action == 0)) {
            float x2 = motionEvent.getX();
            float y5 = motionEvent.getY();
            if (action == 0) {
                this.f118M = false;
                this.f114I = x2;
                this.f115J = y5;
            } else if (action == 2) {
                float f6 = x2 - this.f114I;
                float f7 = y5 - this.f115J;
                this.f114I = x2;
                this.f115J = y5;
                if (Math.abs(f6) > Math.abs(f7)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                if (!j(this.f138w, (int) this.f116K, (int) this.f117L)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                boolean z6 = this.f133r;
                int i7 = -1;
                if (z6) {
                    i6 = 1;
                } else {
                    i6 = -1;
                }
                if (i6 * f7 > 0.0f) {
                    a aVar = this.f140y;
                    View view = this.f138w;
                    aVar.getClass();
                    if (a.a(view, z6) > 0) {
                        this.f118M = true;
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    if (this.f118M) {
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        obtain.setAction(3);
                        super.dispatchTouchEvent(obtain);
                        obtain.recycle();
                        motionEvent.setAction(0);
                    }
                    this.f118M = false;
                    return onTouchEvent(motionEvent);
                }
                if (z6) {
                    i7 = 1;
                }
                if (f7 * i7 < 0.0f) {
                    if (this.f109D < 1.0f) {
                        this.f118M = false;
                        return onTouchEvent(motionEvent);
                    }
                    if (!this.f118M) {
                        if (iVar.f146a == 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            iVar.b();
                            motionEvent.setAction(0);
                        }
                    }
                    this.f118M = true;
                    return super.dispatchTouchEvent(motionEvent);
                }
            } else if (action == 1 && this.f118M) {
                iVar.l(0);
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        iVar.a();
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        View view;
        int bottom;
        int bottom2;
        super.draw(canvas);
        Drawable drawable = this.f129n;
        if (drawable != null && (view = this.f141z) != null) {
            int right = view.getRight();
            if (this.f133r) {
                bottom = this.f141z.getTop() - this.f131p;
                bottom2 = this.f141z.getTop();
            } else {
                bottom = this.f141z.getBottom();
                bottom2 = this.f141z.getBottom() + this.f131p;
            }
            drawable.setBounds(this.f141z.getLeft(), bottom, right, bottom2);
            drawable.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j6) {
        boolean drawChild;
        int save = canvas.save();
        View view2 = this.f141z;
        if (view2 != null && view2 != view) {
            Rect rect = this.f123R;
            canvas.getClipBounds(rect);
            if (!this.f134s) {
                if (this.f133r) {
                    rect.bottom = Math.min(rect.bottom, this.f141z.getTop());
                } else {
                    rect.top = Math.max(rect.top, this.f141z.getBottom());
                }
            }
            if (this.f135t) {
                canvas.clipRect(rect);
            }
            drawChild = super.drawChild(canvas, view, j6);
            int i6 = this.f127l;
            if (i6 != 0) {
                float f6 = this.f109D;
                if (f6 > 0.0f) {
                    int i7 = (i6 & 16777215) | (((int) ((((-16777216) & i6) >>> 24) * f6)) << 24);
                    Paint paint = this.f128m;
                    paint.setColor(i7);
                    canvas.drawRect(rect, paint);
                }
            }
        } else {
            drawChild = super.drawChild(canvas, view, j6);
        }
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final int e(float f6) {
        int i6;
        View view = this.f141z;
        if (view != null) {
            i6 = view.getMeasuredHeight();
        } else {
            i6 = 0;
        }
        int i7 = (int) (f6 * this.f110E);
        if (this.f133r) {
            return ((getMeasuredHeight() - getPaddingBottom()) - this.f130o) - i7;
        }
        return (getPaddingTop() - i6) + this.f130o + i7;
    }

    public final float f(int i6) {
        float f6;
        int i7;
        int e = e(0.0f);
        if (this.f133r) {
            f6 = e - i6;
            i7 = this.f110E;
        } else {
            f6 = i6 - e;
            i7 = this.f110E;
        }
        return f6 / i7;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, A3.c] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.f98a = 0.0f;
        return marginLayoutParams;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, A3.c] */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, A3.c] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Objects.toString(layoutParams);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ?? marginLayoutParams = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            marginLayoutParams.f98a = 0.0f;
            return marginLayoutParams;
        }
        ?? marginLayoutParams2 = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams2.f98a = 0.0f;
        return marginLayoutParams2;
    }

    public float getAnchorPoint() {
        return this.f111F;
    }

    public int getCoveredFadeColor() {
        return this.f127l;
    }

    public int getCurrentParallaxOffset() {
        int max = (int) (Math.max(this.f109D, 0.0f) * this.f132q);
        if (this.f133r) {
            return -max;
        }
        return max;
    }

    public float getCurrentSlideOffset() {
        return this.f109D;
    }

    public View getDragView() {
        return this.f136u;
    }

    public int getMinFlingVelocity() {
        return this.f126k;
    }

    public int getPanelHeight() {
        return this.f130o;
    }

    public e getPanelState() {
        return this.f107B;
    }

    public int getShadowHeight() {
        return this.f131p;
    }

    public final boolean h() {
        if (this.f113H && this.f141z != null && this.f107B != e.f102n) {
            return true;
        }
        return false;
    }

    public boolean j(View view, int i6, int i7) {
        int i8;
        if (view == null) {
            return false;
        }
        int[] iArr = this.f124S;
        view.getLocationOnScreen(iArr);
        int[] iArr2 = this.f125T;
        getLocationOnScreen(iArr2);
        int i9 = iArr2[0] + i6;
        int i10 = iArr2[1] + i7;
        int i11 = iArr[0];
        if (i9 < i11 || i9 >= view.getWidth() + i11 || i10 < (i8 = iArr[1]) || i10 >= view.getHeight() + i8) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f122Q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f122Q = true;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i6 = this.f137v;
        if (i6 != -1) {
            setDragView(findViewById(i6));
        }
        int i7 = this.f139x;
        if (i7 != -1) {
            setScrollableView(findViewById(i7));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0036, code lost:
    
        if (r0 != 3) goto L39;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View f6;
        boolean z5 = this.f118M;
        i iVar = this.f121P;
        if (!z5 && h()) {
            int action = motionEvent.getAction();
            float x2 = motionEvent.getX();
            float y5 = motionEvent.getY();
            float abs = Math.abs(x2 - this.f116K);
            float abs2 = Math.abs(y5 - this.f117L);
            int i6 = iVar.f147b;
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (abs2 > i6 && abs > abs2) {
                            iVar.b();
                            this.f112G = true;
                            return false;
                        }
                    }
                }
                if (iVar.f146a == 1) {
                    iVar.h(motionEvent);
                    return true;
                }
                float f7 = i6;
                if (abs2 <= f7 && abs <= f7 && this.f109D > 0.0f && !j(this.f141z, (int) this.f116K, (int) this.f117L) && this.f120O != null) {
                    playSoundEffect(0);
                    this.f120O.onClick(this);
                    return true;
                }
            } else {
                this.f112G = false;
                this.f116K = x2;
                this.f117L = y5;
                if (!j(this.f136u, (int) x2, (int) y5)) {
                    iVar.b();
                    this.f112G = true;
                    return false;
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            int actionIndex = motionEvent.getActionIndex();
            if (actionMasked == 0) {
                iVar.b();
            }
            if (iVar.f154k == null) {
                iVar.f154k = VelocityTracker.obtain();
            }
            iVar.f154k.addMovement(motionEvent);
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked != 5) {
                                if (actionMasked == 6) {
                                    iVar.c(motionEvent.getPointerId(actionIndex));
                                }
                            } else {
                                int pointerId = motionEvent.getPointerId(actionIndex);
                                float x5 = motionEvent.getX(actionIndex);
                                float y6 = motionEvent.getY(actionIndex);
                                iVar.j(pointerId, x5, y6);
                                int i7 = iVar.f146a;
                                if (i7 == 0) {
                                    int i8 = iVar.f151h[pointerId];
                                } else if (i7 == 2 && (f6 = iVar.f((int) x5, (int) y6)) == iVar.f160q) {
                                    iVar.m(pointerId, f6);
                                }
                            }
                        }
                    } else {
                        int pointerCount = motionEvent.getPointerCount();
                        for (int i9 = 0; i9 < pointerCount && iVar.f149d != null && iVar.e != null; i9++) {
                            int pointerId2 = motionEvent.getPointerId(i9);
                            if (pointerId2 < iVar.f149d.length && pointerId2 < iVar.e.length) {
                                float x6 = motionEvent.getX(i9);
                                float y7 = motionEvent.getY(i9);
                                float f8 = x6 - iVar.f149d[pointerId2];
                                float f9 = y7 - iVar.e[pointerId2];
                                Math.abs(f8);
                                Math.abs(f9);
                                int i10 = iVar.f151h[pointerId2];
                                Math.abs(f9);
                                Math.abs(f8);
                                int i11 = iVar.f151h[pointerId2];
                                Math.abs(f8);
                                Math.abs(f9);
                                int i12 = iVar.f151h[pointerId2];
                                Math.abs(f9);
                                Math.abs(f8);
                                int i13 = iVar.f151h[pointerId2];
                                if (iVar.f146a == 1) {
                                    break;
                                }
                                View f10 = iVar.f((int) iVar.f149d[pointerId2], (int) iVar.e[pointerId2]);
                                if (f10 != null) {
                                    R0.f fVar = iVar.f159p;
                                    Objects.toString(f10);
                                    if (((f) fVar.f2873l).f110E > 0 && Math.abs(f9) > iVar.f147b && iVar.m(pointerId2, f10)) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        iVar.k(motionEvent);
                    }
                }
                iVar.b();
            } else {
                float x7 = motionEvent.getX();
                float y8 = motionEvent.getY();
                int pointerId3 = motionEvent.getPointerId(0);
                iVar.j(pointerId3, x7, y8);
                View f11 = iVar.f((int) x7, (int) y8);
                if (f11 == iVar.f160q && iVar.f146a == 2) {
                    iVar.m(pointerId3, f11);
                }
                int i14 = iVar.f151h[pointerId3];
            }
            if (iVar.f146a != 1) {
                return false;
            }
            return true;
        }
        iVar.a();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f122Q) {
            int ordinal = this.f107B.ordinal();
            if (ordinal != 0) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        this.f109D = 0.0f;
                    } else {
                        int e = e(0.0f);
                        if (this.f133r) {
                            i11 = this.f130o;
                        } else {
                            i11 = -this.f130o;
                        }
                        this.f109D = f(e + i11);
                    }
                } else {
                    this.f109D = this.f111F;
                }
            } else {
                this.f109D = 1.0f;
            }
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            c cVar = (c) childAt.getLayoutParams();
            if (childAt.getVisibility() != 8 || (i12 != 0 && !this.f122Q)) {
                int measuredHeight = childAt.getMeasuredHeight();
                if (childAt == this.f141z) {
                    i10 = e(this.f109D);
                } else {
                    i10 = paddingTop;
                }
                if (!this.f133r && childAt == this.f106A && !this.f134s) {
                    i10 = e(this.f109D) + this.f141z.getMeasuredHeight();
                }
                int i13 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin + paddingLeft;
                childAt.layout(i13, i10, childAt.getMeasuredWidth() + i13, measuredHeight + i10);
            }
        }
        if (this.f122Q) {
            u();
        }
        b();
        this.f122Q = false;
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int makeMeasureSpec;
        int makeMeasureSpec2;
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mode != 1073741824 && mode != Integer.MIN_VALUE) {
            throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
        }
        if (mode2 != 1073741824 && mode2 != Integer.MIN_VALUE) {
            throw new IllegalStateException("Height must have an exact value or MATCH_PARENT");
        }
        int childCount = getChildCount();
        if (childCount == 2) {
            this.f106A = getChildAt(0);
            View childAt = getChildAt(1);
            this.f141z = childAt;
            if (this.f136u == null) {
                setDragView(childAt);
            }
            int visibility = this.f141z.getVisibility();
            e eVar = e.f102n;
            if (visibility != 0) {
                this.f107B = eVar;
            }
            int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt2 = getChildAt(i10);
                c cVar = (c) childAt2.getLayoutParams();
                if (childAt2.getVisibility() != 8 || i10 != 0) {
                    if (childAt2 == this.f106A) {
                        if (!this.f134s && this.f107B != eVar) {
                            i8 = paddingTop - this.f130o;
                        } else {
                            i8 = paddingTop;
                        }
                        i9 = paddingLeft - (((ViewGroup.MarginLayoutParams) cVar).leftMargin + ((ViewGroup.MarginLayoutParams) cVar).rightMargin);
                    } else {
                        if (childAt2 == this.f141z) {
                            i8 = paddingTop - ((ViewGroup.MarginLayoutParams) cVar).topMargin;
                        } else {
                            i8 = paddingTop;
                        }
                        i9 = paddingLeft;
                    }
                    int i11 = ((ViewGroup.MarginLayoutParams) cVar).width;
                    if (i11 == -2) {
                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, Integer.MIN_VALUE);
                    } else if (i11 == -1) {
                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
                    } else {
                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                    }
                    int i12 = ((ViewGroup.MarginLayoutParams) cVar).height;
                    if (i12 == -2) {
                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                    } else {
                        float f6 = cVar.f98a;
                        if (f6 > 0.0f && f6 < 1.0f) {
                            i8 = (int) (i8 * f6);
                        } else if (i12 != -1) {
                            i8 = i12;
                        }
                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                    }
                    childAt2.measure(makeMeasureSpec, makeMeasureSpec2);
                    View view = this.f141z;
                    if (childAt2 == view) {
                        this.f110E = view.getMeasuredHeight() - this.f130o;
                    }
                }
            }
            setMeasuredDimension(size, size2);
            return;
        }
        throw new IllegalStateException("Sliding up panel layout must have exactly 2 children!");
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Objects.toString(parcelable);
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            e eVar = (e) bundle.getSerializable("sliding_state");
            this.f107B = eVar;
            if (eVar == null) {
                eVar = e.f100l;
            }
            this.f107B = eVar;
            parcelable = bundle.getParcelable("superState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("superState", super.onSaveInstanceState());
        e eVar = this.f107B;
        if (eVar == e.f103o) {
            eVar = this.f108C;
        }
        bundle.putSerializable("sliding_state", eVar);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i7 != i9) {
            this.f122Q = true;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && h()) {
            try {
                this.f121P.h(motionEvent);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void q() {
        i iVar = this.f121P;
        if (iVar != null) {
            iVar.b();
            if (iVar.f146a == 2) {
                iVar.f158o.abortAnimation();
            }
            iVar.f146a = 0;
        }
        this.f109D = 0.0f;
        int e = e(0.0f);
        View view = this.f141z;
        if (view != null) {
            view.offsetTopAndBottom(e - view.getTop());
        }
        b();
    }

    public final void s(float f6) {
        if (isEnabled() && this.f141z != null) {
            int e = e(f6);
            View view = this.f141z;
            int left = view.getLeft();
            i iVar = this.f121P;
            iVar.f160q = view;
            iVar.f148c = -1;
            if (iVar.g(left, e, 0, 0)) {
                int childCount = getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = getChildAt(i6);
                    if (childAt.getVisibility() == 4) {
                        childAt.setVisibility(0);
                    }
                }
                WeakHashMap weakHashMap = S.f2213a;
                postInvalidateOnAnimation();
                return;
            }
            if (this.f141z.getTop() == e) {
                this.f109D = f6;
                if (f6 == 1.0f) {
                    setPanelStateInternal(e.f99k);
                    return;
                }
                if (f6 == 0.0f) {
                    setPanelStateInternal(e.f100l);
                } else if (f6 < 0.0f) {
                    setPanelStateInternal(e.f102n);
                } else {
                    setPanelStateInternal(e.f101m);
                }
            }
        }
    }

    public void setAnchorPoint(float f6) {
        if (f6 > 0.0f && f6 <= 1.0f) {
            this.f111F = f6;
            this.f122Q = true;
            requestLayout();
        }
    }

    public void setClipPanel(boolean z5) {
        this.f135t = z5;
    }

    public void setCoveredFadeColor(int i6) {
        this.f127l = i6;
        requestLayout();
    }

    public void setDragView(View view) {
        Objects.toString(view);
        View view2 = this.f136u;
        if (view2 != null) {
            view2.setOnClickListener(null);
        }
        this.f136u = view;
        if (view != null) {
            view.setClickable(true);
            this.f136u.setFocusable(false);
            this.f136u.setFocusableInTouchMode(false);
            this.f136u.setOnClickListener(new b(this));
        }
    }

    public void setFadeOnClickListener(View.OnClickListener onClickListener) {
        Objects.toString(onClickListener);
        this.f120O = onClickListener;
    }

    public void setGravity(int i6) {
        boolean z5;
        if (i6 != 48 && i6 != 80) {
            throw new IllegalArgumentException("gravity must be set to either top or bottom");
        }
        if (i6 == 80) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f133r = z5;
        if (!this.f122Q) {
            requestLayout();
        }
    }

    public void setMinFlingVelocity(int i6) {
        this.f126k = i6;
    }

    public void setOverlayed(boolean z5) {
        this.f134s = z5;
    }

    public void setPanelHeight(int i6) {
        if (getPanelHeight() != i6) {
            this.f130o = i6;
            if (!this.f122Q) {
                requestLayout();
            }
            if (getPanelState() == e.f100l) {
                s(0.0f);
                invalidate();
            }
        }
    }

    public void setPanelState(e eVar) {
        boolean z5;
        e eVar2;
        int i6;
        e eVar3;
        i iVar = this.f121P;
        if (iVar != null && iVar.f146a == 2) {
            iVar.b();
            if (iVar.f146a == 2) {
                iVar.f158o.abortAnimation();
            }
            iVar.f146a = 0;
            z5 = true;
        } else {
            z5 = false;
        }
        if (eVar != null && eVar != (eVar2 = e.f103o)) {
            if (isEnabled()) {
                boolean z6 = this.f122Q;
                if (z6 || this.f141z != null) {
                    if (z5 || (eVar != (eVar3 = this.f107B) && eVar3 != eVar2)) {
                        if (z6) {
                            setPanelStateInternal(eVar);
                            return;
                        }
                        if (this.f107B == e.f102n) {
                            this.f141z.setVisibility(0);
                            requestLayout();
                        }
                        int ordinal = eVar.ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                if (ordinal != 2) {
                                    if (ordinal == 3) {
                                        int e = e(0.0f);
                                        if (this.f133r) {
                                            i6 = this.f130o;
                                        } else {
                                            i6 = -this.f130o;
                                        }
                                        s(f(e + i6));
                                        return;
                                    }
                                    return;
                                }
                                s(this.f111F);
                                return;
                            }
                            s(0.0f);
                            return;
                        }
                        s(1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Panel state cannot be null or DRAGGING.");
    }

    public void setPanelStateInternal(e eVar) {
        Objects.toString(eVar);
        if (this.f107B == eVar) {
            return;
        }
        this.f107B = eVar;
        synchronized (this.f119N) {
            try {
                Iterator it = this.f119N.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).a(eVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sendAccessibilityEvent(32);
    }

    public void setParallaxOffset(int i6) {
        this.f132q = i6;
        if (!this.f122Q) {
            requestLayout();
        }
    }

    public void setScrollableView(View view) {
        Objects.toString(view);
        this.f138w = view;
    }

    public void setScrollableViewHelper(a aVar) {
        Objects.toString(aVar);
        this.f140y = aVar;
    }

    public void setShadowHeight(int i6) {
        this.f131p = i6;
        if (!this.f122Q) {
            invalidate();
        }
    }

    public void setTouchEnabled(boolean z5) {
        this.f113H = z5;
    }

    public final void u() {
        int i6;
        int i7;
        int i8;
        int i9;
        Drawable background;
        if (getChildCount() == 0) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int width = getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        View view = this.f141z;
        int i10 = 0;
        if (view != null && (background = view.getBackground()) != null && background.getOpacity() == -1) {
            i6 = this.f141z.getLeft();
            i7 = this.f141z.getRight();
            i8 = this.f141z.getTop();
            i9 = this.f141z.getBottom();
        } else {
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
        }
        View childAt = getChildAt(0);
        int max = Math.max(paddingLeft, childAt.getLeft());
        int max2 = Math.max(paddingTop, childAt.getTop());
        int min = Math.min(width, childAt.getRight());
        int min2 = Math.min(height, childAt.getBottom());
        if (max >= i6 && max2 >= i8 && min <= i7 && min2 <= i9) {
            i10 = 4;
        }
        childAt.setVisibility(i10);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, A3.c] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Objects.toString(attributeSet);
        Context context = getContext();
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.f98a = 0.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.f97b);
        if (obtainStyledAttributes != null) {
            marginLayoutParams.f98a = obtainStyledAttributes.getFloat(0, 0.0f);
            obtainStyledAttributes.recycle();
        }
        return marginLayoutParams;
    }

    public void setDragView(int i6) {
        this.f137v = i6;
        setDragView(findViewById(i6));
    }
}
