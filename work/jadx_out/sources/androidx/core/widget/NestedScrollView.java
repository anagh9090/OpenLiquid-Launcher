package androidx.core.widget;

import O.A;
import O.AbstractC0092z;
import O.B;
import O.C0076i;
import O.C0080m;
import O.C0083p;
import O.C0088v;
import O.I;
import O.InterfaceC0082o;
import O.S;
import O.T;
import R.d;
import R.f;
import R.g;
import R.h;
import R.i;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import e5.b;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC0082o {

    /* renamed from: N, reason: collision with root package name */
    public static final float f5902N = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: O, reason: collision with root package name */
    public static final f f5903O = new f(0);

    /* renamed from: P, reason: collision with root package name */
    public static final int[] f5904P = {R.attr.fillViewport};

    /* renamed from: A, reason: collision with root package name */
    public final int f5905A;

    /* renamed from: B, reason: collision with root package name */
    public final int f5906B;

    /* renamed from: C, reason: collision with root package name */
    public int f5907C;

    /* renamed from: D, reason: collision with root package name */
    public final int[] f5908D;

    /* renamed from: E, reason: collision with root package name */
    public final int[] f5909E;

    /* renamed from: F, reason: collision with root package name */
    public int f5910F;

    /* renamed from: G, reason: collision with root package name */
    public int f5911G;

    /* renamed from: H, reason: collision with root package name */
    public i f5912H;

    /* renamed from: I, reason: collision with root package name */
    public final C0083p f5913I;

    /* renamed from: J, reason: collision with root package name */
    public final C0080m f5914J;

    /* renamed from: K, reason: collision with root package name */
    public float f5915K;

    /* renamed from: L, reason: collision with root package name */
    public h f5916L;

    /* renamed from: M, reason: collision with root package name */
    public final C0076i f5917M;

    /* renamed from: k, reason: collision with root package name */
    public final float f5918k;

    /* renamed from: l, reason: collision with root package name */
    public long f5919l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f5920m;

    /* renamed from: n, reason: collision with root package name */
    public final OverScroller f5921n;

    /* renamed from: o, reason: collision with root package name */
    public final EdgeEffect f5922o;

    /* renamed from: p, reason: collision with root package name */
    public final EdgeEffect f5923p;

    /* renamed from: q, reason: collision with root package name */
    public C0088v f5924q;

    /* renamed from: r, reason: collision with root package name */
    public int f5925r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f5926s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5927t;

    /* renamed from: u, reason: collision with root package name */
    public View f5928u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f5929v;

    /* renamed from: w, reason: collision with root package name */
    public VelocityTracker f5930w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f5931x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f5932y;

    /* renamed from: z, reason: collision with root package name */
    public final int f5933z;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.renderscript.R.attr.nestedScrollViewStyle);
    }

    private C0088v getScrollFeedbackProvider() {
        if (this.f5924q == null) {
            this.f5924q = new C0088v(this);
        }
        return this.f5924q;
    }

    public static boolean j(View view, NestedScrollView nestedScrollView) {
        if (view != nestedScrollView) {
            Object parent = view.getParent();
            if ((parent instanceof ViewGroup) && j((View) parent, nestedScrollView)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void A(int i6) {
        this.f5914J.h(i6);
    }

    public final boolean a(int i6) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View view = findFocus;
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i6);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus != null && q(findNextFocus, maxScrollAmount, getHeight())) {
            Rect rect = this.f5920m;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            w(b(rect), -1, null, 0, 1, true);
            findNextFocus.requestFocus(i6);
        } else {
            if (i6 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i6 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i6 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            w(maxScrollAmount, -1, null, 0, 1, true);
        }
        if (view != null && view.isFocused() && !q(view, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final int b(Rect rect) {
        int i6;
        int i7;
        int i8;
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i9 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        if (rect.bottom < childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin) {
            i6 = i9 - verticalFadingEdgeLength;
        } else {
            i6 = i9;
        }
        int i10 = rect.bottom;
        if (i10 > i6 && rect.top > scrollY) {
            if (rect.height() > height) {
                i8 = rect.top - scrollY;
            } else {
                i8 = rect.bottom - i6;
            }
            return Math.min(i8, (childAt.getBottom() + layoutParams.bottomMargin) - i9);
        }
        if (rect.top >= scrollY || i10 >= i6) {
            return 0;
        }
        if (rect.height() > height) {
            i7 = 0 - (i6 - rect.bottom);
        } else {
            i7 = 0 - (scrollY - rect.top);
        }
        return Math.max(i7, -getScrollY());
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0100  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void computeScroll() {
        int round;
        int i6;
        if (this.f5921n.isFinished()) {
            return;
        }
        this.f5921n.computeScrollOffset();
        int currY = this.f5921n.getCurrY();
        int i7 = currY - this.f5911G;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f5923p;
        EdgeEffect edgeEffect2 = this.f5922o;
        if (i7 > 0 && b.y(edgeEffect2) != 0.0f) {
            round = Math.round(b.D(edgeEffect2, ((-i7) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
            if (round != i7) {
                edgeEffect2.finish();
            }
        } else {
            if (i7 < 0 && b.y(edgeEffect) != 0.0f) {
                float f6 = height;
                round = Math.round(b.D(edgeEffect, (i7 * 4.0f) / f6, 0.5f) * (f6 / 4.0f));
                if (round != i7) {
                    edgeEffect.finish();
                }
            }
            int i8 = i7;
            this.f5911G = currY;
            int[] iArr = this.f5909E;
            iArr[1] = 0;
            this.f5914J.c(0, i8, 1, iArr, null);
            i6 = i8 - iArr[1];
            int scrollRange = getScrollRange();
            if (Build.VERSION.SDK_INT >= 35) {
                g.a(this, Math.abs(this.f5921n.getCurrVelocity()));
            }
            if (i6 != 0) {
                int scrollY = getScrollY();
                t(i6, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i9 = i6 - scrollY2;
                iArr[1] = 0;
                this.f5914J.d(0, scrollY2, 0, i9, this.f5908D, 1, iArr);
                i6 = i9 - iArr[1];
            }
            if (i6 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i6 < 0) {
                        if (edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb((int) this.f5921n.getCurrVelocity());
                        }
                    } else if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f5921n.getCurrVelocity());
                    }
                }
                this.f5921n.abortAnimation();
                A(1);
            }
            if (this.f5921n.isFinished()) {
                postInvalidateOnAnimation();
                return;
            } else {
                A(1);
                return;
            }
        }
        i7 -= round;
        int i82 = i7;
        this.f5911G = currY;
        int[] iArr2 = this.f5909E;
        iArr2[1] = 0;
        this.f5914J.c(0, i82, 1, iArr2, null);
        i6 = i82 - iArr2[1];
        int scrollRange2 = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
        }
        if (i6 != 0) {
        }
        if (i6 != 0) {
        }
        if (this.f5921n.isFinished()) {
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        if (scrollY > max) {
            return (scrollY - max) + bottom;
        }
        return bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent) && !e(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f6, float f7, boolean z5) {
        return this.f5914J.a(f6, f7, z5);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f6, float f7) {
        return this.f5914J.b(f6, f7);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return this.f5914J.c(i6, i7, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return this.f5914J.d(i6, i7, i8, i9, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i6;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f5922o;
        int i7 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                i6 = getPaddingLeft();
            } else {
                i6 = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate(i6, min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.f5923p;
        if (!edgeEffect2.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int max = Math.max(getScrollRange(), scrollY) + height2;
            if (getClipToPadding()) {
                width2 -= getPaddingRight() + getPaddingLeft();
                i7 = getPaddingLeft();
            }
            if (getClipToPadding()) {
                height2 -= getPaddingBottom() + getPaddingTop();
                max -= getPaddingBottom();
            }
            canvas.translate(i7 - width2, max);
            canvas.rotate(180.0f, width2, 0.0f);
            edgeEffect2.setSize(width2, height2);
            if (edgeEffect2.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save2);
        }
    }

    public final boolean e(KeyEvent keyEvent) {
        this.f5920m.setEmpty();
        int i6 = 130;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode != 19) {
                        if (keyCode != 20) {
                            if (keyCode != 62) {
                                if (keyCode != 92) {
                                    if (keyCode != 93) {
                                        if (keyCode != 122) {
                                            if (keyCode == 123) {
                                                u(130);
                                                return false;
                                            }
                                        } else {
                                            u(33);
                                            return false;
                                        }
                                    } else {
                                        return h(130);
                                    }
                                } else {
                                    return h(33);
                                }
                            } else {
                                if (keyEvent.isShiftPressed()) {
                                    i6 = 33;
                                }
                                u(i6);
                                return false;
                            }
                        } else {
                            if (keyEvent.isAltPressed()) {
                                return h(130);
                            }
                            return a(130);
                        }
                    } else {
                        if (keyEvent.isAltPressed()) {
                            return h(33);
                        }
                        return a(33);
                    }
                }
                return false;
            }
        }
        if (isFocused() && keyEvent.getKeyCode() != 4) {
            View findFocus = findFocus();
            if (findFocus == this) {
                findFocus = null;
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
            if (findNextFocus != null && findNextFocus != this && findNextFocus.requestFocus(130)) {
                return true;
            }
        }
        return false;
    }

    public final void f(int i6) {
        if (getChildCount() > 0) {
            this.f5921n.fling(getScrollX(), getScrollY(), 0, i6, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            this.f5914J.g(2, 1);
            this.f5911G = getScrollY();
            postInvalidateOnAnimation();
            if (Build.VERSION.SDK_INT >= 35) {
                g.a(this, Math.abs(this.f5921n.getCurrVelocity()));
            }
        }
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0083p c0083p = this.f5913I;
        return c0083p.f2281b | c0083p.f2280a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f5915K == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                this.f5915K = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.f5915K;
    }

    public final boolean h(int i6) {
        boolean z5;
        int childCount;
        if (i6 == 130) {
            z5 = true;
        } else {
            z5 = false;
        }
        int height = getHeight();
        Rect rect = this.f5920m;
        rect.top = 0;
        rect.bottom = height;
        if (z5 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return v(i6, rect.top, rect.bottom);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f5914J.f(0);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f5914J.f2279d;
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i6, int i7) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5927t = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x0130, code lost:
    
        if (r6 >= 0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x00dd, code lost:
    
        if (r7 >= 0) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02ce  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        boolean z5;
        float f6;
        int i6;
        int i7;
        boolean z6;
        char c6;
        int i8;
        int i9;
        boolean z7;
        int i10;
        int scaledMaximumFlingVelocity;
        boolean z8;
        VelocityTracker velocityTracker;
        float f7;
        float f8;
        long j6;
        float f9;
        float f10;
        float sqrt;
        VelocityTracker velocityTracker2;
        int i11;
        float f11;
        if (motionEvent.getAction() == 8 && !this.f5929v) {
            if ((motionEvent.getSource() & 2) == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                float axisValue = motionEvent.getAxisValue(9);
                i7 = (int) motionEvent.getX();
                f6 = axisValue;
                i6 = 9;
            } else if ((motionEvent.getSource() & 4194304) == 4194304) {
                float axisValue2 = motionEvent.getAxisValue(26);
                i7 = getWidth() / 2;
                f6 = axisValue2;
                i6 = 26;
            } else {
                f6 = 0.0f;
                i6 = 0;
                i7 = 0;
            }
            if (f6 != 0.0f) {
                int verticalScrollFactorCompat = (int) (getVerticalScrollFactorCompat() * f6);
                if ((motionEvent.getSource() & 8194) == 8194) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                w(-verticalScrollFactorCompat, i6, motionEvent, i7, 1, z6);
                if (i6 != 0) {
                    C0076i c0076i = this.f5917M;
                    c0076i.getClass();
                    int source = motionEvent.getSource();
                    int deviceId = motionEvent.getDeviceId();
                    int i12 = c0076i.f2265f;
                    int[] iArr = c0076i.f2266h;
                    if (i12 == source && c0076i.g == deviceId && c0076i.e == i6) {
                        z8 = false;
                        c6 = 0;
                    } else {
                        Context context = c0076i.f2261a;
                        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                        int deviceId2 = motionEvent.getDeviceId();
                        int source2 = motionEvent.getSource();
                        c6 = 0;
                        int i13 = Build.VERSION.SDK_INT;
                        if (i13 >= 34) {
                            Method method = T.f2218a;
                            i8 = AbstractC0092z.f(viewConfiguration, deviceId2, i6, source2);
                        } else {
                            Method method2 = T.f2218a;
                            InputDevice device = InputDevice.getDevice(deviceId2);
                            if (device != null && device.getMotionRange(i6, source2) != null) {
                                Resources resources = context.getResources();
                                if (source2 == 4194304 && i6 == 26) {
                                    i9 = resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android");
                                } else {
                                    i9 = -1;
                                }
                                Objects.requireNonNull(viewConfiguration);
                                if (i9 != -1) {
                                    if (i9 != 0) {
                                        i8 = resources.getDimensionPixelSize(i9);
                                    }
                                } else {
                                    i8 = viewConfiguration.getScaledMinimumFlingVelocity();
                                }
                            }
                            i8 = Integer.MAX_VALUE;
                        }
                        iArr[0] = i8;
                        int deviceId3 = motionEvent.getDeviceId();
                        int source3 = motionEvent.getSource();
                        if (i13 >= 34) {
                            scaledMaximumFlingVelocity = AbstractC0092z.e(viewConfiguration, deviceId3, i6, source3);
                        } else {
                            InputDevice device2 = InputDevice.getDevice(deviceId3);
                            if (device2 != null && device2.getMotionRange(i6, source3) != null) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z7) {
                                Resources resources2 = context.getResources();
                                if (source3 == 4194304 && i6 == 26) {
                                    i10 = resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android");
                                } else {
                                    i10 = -1;
                                }
                                Objects.requireNonNull(viewConfiguration);
                                if (i10 != -1) {
                                    if (i10 != 0) {
                                        scaledMaximumFlingVelocity = resources2.getDimensionPixelSize(i10);
                                    }
                                } else {
                                    scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                                }
                            }
                            scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                        }
                        iArr[1] = scaledMaximumFlingVelocity;
                        c0076i.f2265f = source;
                        c0076i.g = deviceId;
                        c0076i.e = i6;
                        z8 = true;
                    }
                    if (iArr[c6] == Integer.MAX_VALUE) {
                        VelocityTracker velocityTracker3 = c0076i.f2263c;
                        if (velocityTracker3 == null) {
                            return true;
                        }
                        velocityTracker3.recycle();
                        c0076i.f2263c = null;
                        return true;
                    }
                    if (c0076i.f2263c == null) {
                        c0076i.f2263c = VelocityTracker.obtain();
                    }
                    VelocityTracker velocityTracker4 = c0076i.f2263c;
                    Map map = A.f2195a;
                    velocityTracker4.addMovement(motionEvent);
                    if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
                        Map map2 = A.f2195a;
                        if (!map2.containsKey(velocityTracker4)) {
                            map2.put(velocityTracker4, new B());
                        }
                        B b2 = (B) map2.get(velocityTracker4);
                        b2.getClass();
                        long eventTime = motionEvent.getEventTime();
                        int i14 = b2.f2199d;
                        long[] jArr = b2.f2197b;
                        if (i14 != 0 && eventTime - jArr[b2.e] > 40) {
                            b2.f2199d = 0;
                            b2.f2198c = 0.0f;
                        }
                        int i15 = (b2.e + 1) % 20;
                        b2.e = i15;
                        int i16 = b2.f2199d;
                        if (i16 != 20) {
                            b2.f2199d = i16 + 1;
                        }
                        b2.f2196a[i15] = motionEvent.getAxisValue(26);
                        jArr[b2.e] = eventTime;
                    }
                    velocityTracker4.computeCurrentVelocity(1000, Float.MAX_VALUE);
                    B b6 = (B) A.f2195a.get(velocityTracker4);
                    if (b6 != null) {
                        int i17 = b6.f2199d;
                        if (i17 >= 2) {
                            int i18 = b6.e;
                            int i19 = ((i18 + 20) - (i17 - 1)) % 20;
                            long[] jArr2 = b6.f2197b;
                            long j7 = jArr2[i18];
                            while (true) {
                                j6 = jArr2[i19];
                                if (j7 - j6 <= 100) {
                                    break;
                                }
                                b6.f2199d--;
                                i19 = (i19 + 1) % 20;
                            }
                            int i20 = b6.f2199d;
                            if (i20 >= 2) {
                                float[] fArr = b6.f2196a;
                                if (i20 == 2) {
                                    int i21 = (i19 + 1) % 20;
                                    long j8 = jArr2[i21];
                                    if (j6 != j8) {
                                        velocityTracker = velocityTracker4;
                                        sqrt = fArr[i21] / ((float) (j8 - j6));
                                        f10 = Float.MAX_VALUE;
                                    }
                                } else {
                                    float f12 = 0.0f;
                                    int i22 = 0;
                                    int i23 = 0;
                                    while (true) {
                                        f9 = 1.0f;
                                        if (i22 >= b6.f2199d - 1) {
                                            break;
                                        }
                                        int i24 = i22 + i19;
                                        long j9 = jArr2[i24 % 20];
                                        int i25 = (i24 + 1) % 20;
                                        if (jArr2[i25] == j9) {
                                            velocityTracker2 = velocityTracker4;
                                            i11 = 1;
                                        } else {
                                            i23++;
                                            if (f12 < 0.0f) {
                                                f9 = -1.0f;
                                            }
                                            velocityTracker2 = velocityTracker4;
                                            float sqrt2 = f9 * ((float) Math.sqrt(Math.abs(f12) * 2.0f));
                                            float f13 = fArr[i25] / ((float) (jArr2[i25] - j9));
                                            float abs = (Math.abs(f13) * (f13 - sqrt2)) + f12;
                                            i11 = 1;
                                            if (i23 == 1) {
                                                abs *= 0.5f;
                                            }
                                            f12 = abs;
                                        }
                                        i22 += i11;
                                        velocityTracker4 = velocityTracker2;
                                    }
                                    velocityTracker = velocityTracker4;
                                    f10 = Float.MAX_VALUE;
                                    if (f12 < 0.0f) {
                                        f9 = -1.0f;
                                    }
                                    sqrt = ((float) Math.sqrt(Math.abs(f12) * 2.0f)) * f9;
                                }
                                f11 = sqrt * 1000;
                                b6.f2198c = f11;
                                if (f11 >= (-Math.abs(f10))) {
                                    b6.f2198c = -Math.abs(f10);
                                } else if (b6.f2198c > Math.abs(f10)) {
                                    b6.f2198c = Math.abs(f10);
                                }
                            }
                        }
                        velocityTracker = velocityTracker4;
                        f10 = Float.MAX_VALUE;
                        sqrt = 0.0f;
                        f11 = sqrt * 1000;
                        b6.f2198c = f11;
                        if (f11 >= (-Math.abs(f10))) {
                        }
                    } else {
                        velocityTracker = velocityTracker4;
                    }
                    if (Build.VERSION.SDK_INT >= 34) {
                        f7 = AbstractC0092z.b(velocityTracker, i6);
                    } else {
                        VelocityTracker velocityTracker5 = velocityTracker;
                        if (i6 == 0) {
                            f7 = velocityTracker5.getXVelocity();
                        } else if (i6 == 1) {
                            f7 = velocityTracker5.getYVelocity();
                        } else {
                            B b7 = (B) A.f2195a.get(velocityTracker5);
                            if (b7 != null && i6 == 26) {
                                f7 = b7.f2198c;
                            } else {
                                f7 = 0.0f;
                            }
                        }
                    }
                    NestedScrollView nestedScrollView = (NestedScrollView) c0076i.f2262b.f2873l;
                    float f14 = f7 * (-nestedScrollView.getVerticalScrollFactorCompat());
                    float signum = Math.signum(f14);
                    if (z8 || (signum != Math.signum(c0076i.f2264d) && signum != 0.0f)) {
                        nestedScrollView.f5921n.abortAnimation();
                    }
                    if (Math.abs(f14) >= iArr[0]) {
                        float max = Math.max(-r4, Math.min(f14, iArr[1]));
                        if (max == 0.0f) {
                            f8 = 0.0f;
                        } else {
                            nestedScrollView.f5921n.abortAnimation();
                            nestedScrollView.f((int) max);
                            f8 = max;
                        }
                        c0076i.f2264d = f8;
                        return true;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int findPointerIndex;
        int action = motionEvent.getAction();
        boolean z5 = true;
        if (action == 2 && this.f5929v) {
            return true;
        }
        int i6 = action & 255;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 == 6) {
                            s(motionEvent);
                        }
                    }
                } else {
                    int i7 = this.f5907C;
                    if (i7 != -1 && (findPointerIndex = motionEvent.findPointerIndex(i7)) != -1) {
                        int y5 = (int) motionEvent.getY(findPointerIndex);
                        if (Math.abs(y5 - this.f5925r) > this.f5933z && (2 & getNestedScrollAxes()) == 0) {
                            this.f5929v = true;
                            this.f5925r = y5;
                            if (this.f5930w == null) {
                                this.f5930w = VelocityTracker.obtain();
                            }
                            this.f5930w.addMovement(motionEvent);
                            this.f5910F = 0;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
            }
            this.f5929v = false;
            this.f5907C = -1;
            VelocityTracker velocityTracker = this.f5930w;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f5930w = null;
            }
            if (this.f5921n.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            A(0);
        } else {
            int y6 = (int) motionEvent.getY();
            int x2 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y6 >= childAt.getTop() - scrollY && y6 < childAt.getBottom() - scrollY && x2 >= childAt.getLeft() && x2 < childAt.getRight()) {
                    this.f5925r = y6;
                    this.f5907C = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.f5930w;
                    if (velocityTracker2 == null) {
                        this.f5930w = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.f5930w.addMovement(motionEvent);
                    this.f5921n.computeScrollOffset();
                    if (!z(motionEvent) && this.f5921n.isFinished()) {
                        z5 = false;
                    }
                    this.f5929v = z5;
                    this.f5914J.g(2, 0);
                }
            }
            if (!z(motionEvent) && this.f5921n.isFinished()) {
                z5 = false;
            }
            this.f5929v = z5;
            VelocityTracker velocityTracker3 = this.f5930w;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f5930w = null;
            }
        }
        return this.f5929v;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10;
        super.onLayout(z5, i6, i7, i8, i9);
        int i11 = 0;
        this.f5926s = false;
        View view = this.f5928u;
        if (view != null && j(view, this)) {
            View view2 = this.f5928u;
            Rect rect = this.f5920m;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int b2 = b(rect);
            if (b2 != 0) {
                scrollBy(0, b2);
            }
        }
        this.f5928u = null;
        if (!this.f5927t) {
            if (this.f5912H != null) {
                scrollTo(getScrollX(), this.f5912H.f2854k);
                this.f5912H = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i10 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i10 = 0;
            }
            int paddingTop = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i10 && scrollY >= 0) {
                i11 = paddingTop + scrollY > i10 ? i10 - paddingTop : scrollY;
            }
            if (i11 != scrollY) {
                scrollTo(getScrollX(), i11);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f5927t = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (this.f5931x && View.MeasureSpec.getMode(i7) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f6, float f7, boolean z5) {
        if (!z5) {
            dispatchNestedFling(0.0f, f7, true);
            f((int) f7);
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f6, float f7) {
        return this.f5914J.b(f6, f7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
        this.f5914J.c(i6, i7, 0, iArr, null);
    }

    @Override // O.InterfaceC0082o
    public final void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        r(i9, i10, iArr);
    }

    @Override // O.InterfaceC0081n
    public final void onNestedScrollAccepted(View view, View view2, int i6, int i7) {
        C0083p c0083p = this.f5913I;
        if (i7 == 1) {
            c0083p.f2281b = i6;
        } else {
            c0083p.f2280a = i6;
        }
        this.f5914J.g(2, i7);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i6, int i7, boolean z5, boolean z6) {
        super.scrollTo(i6, i7);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i6, Rect rect) {
        View findNextFocusFromRect;
        if (i6 == 2) {
            i6 = 130;
        } else if (i6 == 1) {
            i6 = 33;
        }
        if (rect == null) {
            findNextFocusFromRect = FocusFinder.getInstance().findNextFocus(this, null, i6);
        } else {
            findNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i6);
        }
        if (findNextFocusFromRect == null || !q(findNextFocusFromRect, 0, getHeight())) {
            return false;
        }
        return findNextFocusFromRect.requestFocus(i6, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.getSuperState());
        this.f5912H = iVar;
        requestLayout();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, R.i] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f2854k = getScrollY();
        return baseSavedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i6, int i7, int i8, int i9) {
        super.onScrollChanged(i6, i7, i8, i9);
        h hVar = this.f5916L;
        if (hVar != null) {
            hVar.c(this, i6, i7, i9);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && q(findFocus, 0, i9)) {
            Rect rect = this.f5920m;
            findFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findFocus, rect);
            int b2 = b(rect);
            if (b2 != 0) {
                if (this.f5932y) {
                    y(0, b2, false);
                } else {
                    scrollBy(0, b2);
                }
            }
        }
    }

    @Override // O.InterfaceC0081n
    public final boolean onStartNestedScroll(View view, View view2, int i6, int i7) {
        return (i6 & 2) != 0;
    }

    @Override // O.InterfaceC0081n
    public final void onStopNestedScroll(View view, int i6) {
        C0083p c0083p = this.f5913I;
        if (i6 == 1) {
            c0083p.f2281b = 0;
        } else {
            c0083p.f2280a = 0;
        }
        A(i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0133  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float D5;
        int round;
        int i6;
        ViewParent parent2;
        if (this.f5930w == null) {
            this.f5930w = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5910F = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        float f6 = 0.0f;
        obtain.offsetLocation(0.0f, this.f5910F);
        C0080m c0080m = this.f5914J;
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f5923p;
            EdgeEffect edgeEffect2 = this.f5922o;
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                s(motionEvent);
                                this.f5925r = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f5907C));
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.f5925r = (int) motionEvent.getY(actionIndex);
                            this.f5907C = motionEvent.getPointerId(actionIndex);
                        }
                    } else {
                        if (this.f5929v && getChildCount() > 0 && this.f5921n.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            postInvalidateOnAnimation();
                        }
                        this.f5907C = -1;
                        this.f5929v = false;
                        VelocityTracker velocityTracker = this.f5930w;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.f5930w = null;
                        }
                        A(0);
                        this.f5922o.onRelease();
                        this.f5923p.onRelease();
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f5907C);
                    if (findPointerIndex != -1) {
                        int y5 = (int) motionEvent.getY(findPointerIndex);
                        int i7 = this.f5925r - y5;
                        float x2 = motionEvent.getX(findPointerIndex) / getWidth();
                        float height = i7 / getHeight();
                        if (b.y(edgeEffect2) != 0.0f) {
                            D5 = -b.D(edgeEffect2, -height, x2);
                            if (b.y(edgeEffect2) == 0.0f) {
                                edgeEffect2.onRelease();
                            }
                        } else {
                            if (b.y(edgeEffect) != 0.0f) {
                                D5 = b.D(edgeEffect, height, 1.0f - x2);
                                if (b.y(edgeEffect) == 0.0f) {
                                    edgeEffect.onRelease();
                                }
                            }
                            round = Math.round(f6 * getHeight());
                            if (round != 0) {
                                invalidate();
                            }
                            i6 = i7 - round;
                            if (!this.f5929v && Math.abs(i6) > this.f5933z) {
                                parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                                this.f5929v = true;
                                i6 = i6 <= 0 ? i6 - this.f5933z : i6 + this.f5933z;
                            }
                            if (this.f5929v) {
                                int w5 = w(i6, 1, motionEvent, (int) motionEvent.getX(findPointerIndex), 0, false);
                                this.f5925r = y5 - w5;
                                this.f5910F += w5;
                            }
                        }
                        f6 = D5;
                        round = Math.round(f6 * getHeight());
                        if (round != 0) {
                        }
                        i6 = i7 - round;
                        if (!this.f5929v) {
                            parent2 = getParent();
                            if (parent2 != null) {
                            }
                            this.f5929v = true;
                            if (i6 <= 0) {
                            }
                        }
                        if (this.f5929v) {
                        }
                    }
                }
            } else {
                VelocityTracker velocityTracker2 = this.f5930w;
                velocityTracker2.computeCurrentVelocity(1000, this.f5906B);
                int yVelocity = (int) velocityTracker2.getYVelocity(this.f5907C);
                if (Math.abs(yVelocity) >= this.f5905A) {
                    if (b.y(edgeEffect2) != 0.0f) {
                        if (x(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            f(-yVelocity);
                        }
                    } else if (b.y(edgeEffect) != 0.0f) {
                        int i8 = -yVelocity;
                        if (x(edgeEffect, i8)) {
                            edgeEffect.onAbsorb(i8);
                        } else {
                            f(i8);
                        }
                    } else {
                        int i9 = -yVelocity;
                        float f7 = i9;
                        if (!c0080m.b(0.0f, f7)) {
                            dispatchNestedFling(0.0f, f7, true);
                            f(i9);
                        }
                    }
                } else if (this.f5921n.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f5907C = -1;
                this.f5929v = false;
                VelocityTracker velocityTracker3 = this.f5930w;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f5930w = null;
                }
                A(0);
                this.f5922o.onRelease();
                this.f5923p.onRelease();
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f5929v && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f5921n.isFinished()) {
                this.f5921n.abortAnimation();
                A(1);
            }
            int y6 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f5925r = y6;
            this.f5907C = pointerId;
            c0080m.g(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f5930w;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public final boolean q(View view, int i6, int i7) {
        Rect rect = this.f5920m;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        if (rect.bottom + i6 >= getScrollY() && rect.top - i6 <= getScrollY() + i7) {
            return true;
        }
        return false;
    }

    public final void r(int i6, int i7, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i6);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f5914J.d(0, scrollY2, 0, i6 - scrollY2, null, i7, iArr);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (!this.f5926s) {
            Rect rect = this.f5920m;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int b2 = b(rect);
            if (b2 != 0) {
                scrollBy(0, b2);
            }
        } else {
            this.f5928u = view2;
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        boolean z6;
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int b2 = b(rect);
        if (b2 != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            if (z5) {
                scrollBy(0, b2);
                return z6;
            }
            y(0, b2, false);
        }
        return z6;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z5) {
        VelocityTracker velocityTracker;
        if (z5 && (velocityTracker = this.f5930w) != null) {
            velocityTracker.recycle();
            this.f5930w = null;
        }
        super.requestDisallowInterceptTouchEvent(z5);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f5926s = true;
        super.requestLayout();
    }

    public final void s(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f5907C) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.f5925r = (int) motionEvent.getY(i6);
            this.f5907C = motionEvent.getPointerId(i6);
            VelocityTracker velocityTracker = this.f5930w;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i6, int i7) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width < width2 && i6 >= 0) {
                if (width + i6 > width2) {
                    i6 = width2 - width;
                }
            } else {
                i6 = 0;
            }
            if (height < height2 && i7 >= 0) {
                if (height + i7 > height2) {
                    i7 = height2 - height;
                }
            } else {
                i7 = 0;
            }
            if (i6 != getScrollX() || i7 != getScrollY()) {
                super.scrollTo(i6, i7);
            }
        }
    }

    public void setFillViewport(boolean z5) {
        if (z5 != this.f5931x) {
            this.f5931x = z5;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z5) {
        C0080m c0080m = this.f5914J;
        if (c0080m.f2279d) {
            WeakHashMap weakHashMap = S.f2213a;
            I.n(c0080m.f2278c);
        }
        c0080m.f2279d = z5;
    }

    public void setOnScrollChangeListener(h hVar) {
        this.f5916L = hVar;
    }

    public void setSmoothScrollingEnabled(boolean z5) {
        this.f5932y = z5;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i6) {
        return this.f5914J.g(i6, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        A(0);
    }

    public final boolean t(int i6, int i7, int i8, int i9) {
        int i10;
        boolean z5;
        int i11;
        boolean z6;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i12 = i8 + i6;
        if (i7 > 0 || i7 < 0) {
            z5 = true;
            i10 = 0;
        } else {
            i10 = i7;
            z5 = false;
        }
        if (i12 > i9) {
            i11 = i9;
            z6 = true;
        } else if (i12 < 0) {
            z6 = true;
            i11 = 0;
        } else {
            i11 = i12;
            z6 = false;
        }
        if (z6 && !this.f5914J.f(1)) {
            this.f5921n.springBack(i10, i11, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i10, i11);
        if (z5 || z6) {
            return true;
        }
        return false;
    }

    public final void u(int i6) {
        boolean z5;
        if (i6 == 130) {
            z5 = true;
        } else {
            z5 = false;
        }
        int height = getHeight();
        Rect rect = this.f5920m;
        if (z5) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i7 = rect.top;
        int i8 = height + i7;
        rect.bottom = i8;
        v(i6, i7, i8);
    }

    public final boolean v(int i6, int i7, int i8) {
        boolean z5;
        View view;
        int i9;
        boolean z6;
        boolean z7;
        boolean z8;
        int height = getHeight();
        int scrollY = getScrollY();
        int i10 = height + scrollY;
        if (i6 == 33) {
            z5 = true;
        } else {
            z5 = false;
        }
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view2 = null;
        boolean z9 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view3 = focusables.get(i11);
            int top = view3.getTop();
            int bottom = view3.getBottom();
            if (i7 < bottom && top < i8) {
                if (i7 < top && bottom < i8) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (view2 == null) {
                    view2 = view3;
                    z9 = z7;
                } else {
                    if ((z5 && top < view2.getTop()) || (!z5 && bottom > view2.getBottom())) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (z9) {
                        if (z7) {
                            if (!z8) {
                            }
                            view2 = view3;
                        }
                    } else if (z7) {
                        view2 = view3;
                        z9 = true;
                    } else {
                        if (!z8) {
                        }
                        view2 = view3;
                    }
                }
            }
        }
        if (view2 == null) {
            view = this;
        } else {
            view = view2;
        }
        if (i7 >= scrollY && i8 <= i10) {
            z6 = false;
        } else {
            if (z5) {
                i9 = i7 - scrollY;
            } else {
                i9 = i8 - i10;
            }
            w(i9, -1, null, 0, 1, true);
            z6 = true;
        }
        if (view != findFocus()) {
            view.requestFocus(i6);
        }
        return z6;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int w(int i6, int i7, MotionEvent motionEvent, int i8, int i9, boolean z5) {
        int i10;
        int i11;
        boolean z6;
        boolean z7;
        boolean z8;
        VelocityTracker velocityTracker;
        C0080m c0080m = this.f5914J;
        if (i9 == 1) {
            c0080m.g(2, i9);
        }
        boolean c6 = this.f5914J.c(0, i6, i9, this.f5909E, this.f5908D);
        int[] iArr = this.f5909E;
        int[] iArr2 = this.f5908D;
        if (c6) {
            i10 = i6 - iArr[1];
            i11 = iArr2[1];
        } else {
            i10 = i6;
            i11 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        if ((overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z5) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (t(i10, 0, scrollY, scrollRange) && !c0080m.f(i9)) {
            z7 = true;
        } else {
            z7 = false;
        }
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().f2291a.h(motionEvent.getDeviceId(), motionEvent.getSource(), i7, scrollY2);
        }
        iArr[1] = 0;
        this.f5914J.d(0, scrollY2, 0, i10 - scrollY2, this.f5908D, i9, iArr);
        int i12 = i11 + iArr2[1];
        int i13 = i10 - iArr[1];
        int i14 = scrollY + i13;
        EdgeEffect edgeEffect = this.f5923p;
        EdgeEffect edgeEffect2 = this.f5922o;
        if (i14 < 0) {
            if (z6) {
                b.D(edgeEffect2, (-i13) / getHeight(), i8 / getWidth());
                if (motionEvent != null) {
                    getScrollFeedbackProvider().f2291a.a(motionEvent.getDeviceId(), motionEvent.getSource(), i7, true);
                }
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i14 > scrollRange && z6) {
            b.D(edgeEffect, i13 / getHeight(), 1.0f - (i8 / getWidth()));
            if (motionEvent != null) {
                getScrollFeedbackProvider().f2291a.a(motionEvent.getDeviceId(), motionEvent.getSource(), i7, false);
            }
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
            if (!edgeEffect2.isFinished() && edgeEffect.isFinished()) {
                z8 = z7;
            } else {
                postInvalidateOnAnimation();
                z8 = false;
            }
            if (z8 && i9 == 0 && (velocityTracker = this.f5930w) != null) {
                velocityTracker.clear();
            }
            if (i9 == 1) {
                A(i9);
                edgeEffect2.onRelease();
                edgeEffect.onRelease();
            }
            return i12;
        }
        if (!edgeEffect2.isFinished()) {
        }
        postInvalidateOnAnimation();
        z8 = false;
        if (z8) {
            velocityTracker.clear();
        }
        if (i9 == 1) {
        }
        return i12;
    }

    public final boolean x(EdgeEffect edgeEffect, int i6) {
        if (i6 > 0) {
            return true;
        }
        float y5 = b.y(edgeEffect) * getHeight();
        float abs = Math.abs(-i6) * 0.35f;
        float f6 = this.f5918k * 0.015f;
        double log = Math.log(abs / f6);
        double d6 = f5902N;
        if (((float) (Math.exp((d6 / (d6 - 1.0d)) * log) * f6)) < y5) {
            return true;
        }
        return false;
    }

    public final void y(int i6, int i7, boolean z5) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f5919l > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f5921n.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i7 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z5) {
                this.f5914J.g(2, 1);
            } else {
                A(1);
            }
            this.f5911G = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.f5921n.isFinished()) {
                this.f5921n.abortAnimation();
                A(1);
            }
            scrollBy(i6, i7);
        }
        this.f5919l = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean z(MotionEvent motionEvent) {
        boolean z5;
        EdgeEffect edgeEffect = this.f5922o;
        if (b.y(edgeEffect) != 0.0f) {
            b.D(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z5 = true;
        } else {
            z5 = false;
        }
        EdgeEffect edgeEffect2 = this.f5923p;
        if (b.y(edgeEffect2) != 0.0f) {
            b.D(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
            return true;
        }
        return z5;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [O.p, java.lang.Object] */
    public NestedScrollView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        this.f5920m = new Rect();
        this.f5926s = true;
        this.f5927t = false;
        this.f5928u = null;
        this.f5929v = false;
        this.f5932y = true;
        this.f5907C = -1;
        this.f5908D = new int[2];
        this.f5909E = new int[2];
        this.f5917M = new C0076i(getContext(), new R0.f(16, this));
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 31) {
            edgeEffect = d.a(context, attributeSet);
        } else {
            edgeEffect = new EdgeEffect(context);
        }
        this.f5922o = edgeEffect;
        if (i7 >= 31) {
            edgeEffect2 = d.a(context, attributeSet);
        } else {
            edgeEffect2 = new EdgeEffect(context);
        }
        this.f5923p = edgeEffect2;
        this.f5918k = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f5921n = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f5933z = viewConfiguration.getScaledTouchSlop();
        this.f5905A = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f5906B = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f5904P, i6, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f5913I = new Object();
        this.f5914J = new C0080m(this);
        setNestedScrollingEnabled(true);
        S.p(this, f5903O);
    }

    @Override // O.InterfaceC0081n
    public final void onNestedPreScroll(View view, int i6, int i7, int[] iArr, int i8) {
        this.f5914J.c(i6, i7, i8, iArr, null);
    }

    @Override // O.InterfaceC0081n
    public final void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10) {
        r(i9, i10, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i6) {
        return onStartNestedScroll(view, view2, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        r(i9, 0, null);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i6) {
        if (getChildCount() <= 0) {
            super.addView(view, i6);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i6) {
        onNestedScrollAccepted(view, view2, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i6, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
