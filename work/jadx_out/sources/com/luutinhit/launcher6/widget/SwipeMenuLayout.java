package com.luutinhit.launcher6.widget;

import B3.d;
import B3.e;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import com.luutinhit.launcherios.g;

/* loaded from: classes.dex */
public class SwipeMenuLayout extends ViewGroup {

    /* renamed from: C, reason: collision with root package name */
    public static SwipeMenuLayout f19381C;

    /* renamed from: D, reason: collision with root package name */
    public static boolean f19382D;

    /* renamed from: A, reason: collision with root package name */
    public ValueAnimator f19383A;

    /* renamed from: B, reason: collision with root package name */
    public ValueAnimator f19384B;

    /* renamed from: k, reason: collision with root package name */
    public final int f19385k;

    /* renamed from: l, reason: collision with root package name */
    public final int f19386l;

    /* renamed from: m, reason: collision with root package name */
    public int f19387m;

    /* renamed from: n, reason: collision with root package name */
    public int f19388n;

    /* renamed from: o, reason: collision with root package name */
    public int f19389o;

    /* renamed from: p, reason: collision with root package name */
    public int f19390p;

    /* renamed from: q, reason: collision with root package name */
    public View f19391q;

    /* renamed from: r, reason: collision with root package name */
    public final PointF f19392r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f19393s;

    /* renamed from: t, reason: collision with root package name */
    public final PointF f19394t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f19395u;

    /* renamed from: v, reason: collision with root package name */
    public VelocityTracker f19396v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f19397w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f19398x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f19399y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f19400z;

    public SwipeMenuLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f19392r = new PointF();
        this.f19393s = true;
        this.f19394t = new PointF();
        this.f19397w = true;
        this.f19398x = true;
        this.f19400z = true;
        this.f19385k = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f19386l = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20298E);
        this.f19397w = obtainStyledAttributes.getBoolean(2, true);
        this.f19398x = obtainStyledAttributes.getBoolean(0, true);
        this.f19400z = obtainStyledAttributes.getBoolean(1, true);
        obtainStyledAttributes.recycle();
    }

    public static SwipeMenuLayout getViewCache() {
        return f19381C;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.f19384B;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f19384B.cancel();
        }
        ValueAnimator valueAnimator2 = this.f19383A;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.f19383A.cancel();
        }
    }

    public final void b() {
        f19381C = null;
        View view = this.f19391q;
        if (view != null) {
            view.setLongClickable(true);
        }
        a();
        ValueAnimator ofInt = ValueAnimator.ofInt(getScrollX(), 0);
        this.f19384B = ofInt;
        ofInt.addUpdateListener(new d(this, 1));
        this.f19384B.setInterpolator(new AccelerateInterpolator());
        this.f19384B.addListener(new e(this, 1));
        this.f19384B.setDuration(300L).start();
    }

    public final void c() {
        int i6;
        f19381C = this;
        View view = this.f19391q;
        if (view != null) {
            view.setLongClickable(false);
        }
        a();
        int scrollX = getScrollX();
        if (this.f19400z) {
            i6 = this.f19389o;
        } else {
            i6 = -this.f19389o;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(scrollX, i6);
        this.f19383A = ofInt;
        ofInt.addUpdateListener(new d(this, 0));
        this.f19383A.setInterpolator(new OvershootInterpolator());
        this.f19383A.addListener(new e(this, 0));
        this.f19383A.setDuration(300L).start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r1 != 3) goto L75;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f19397w) {
            if (this.f19396v == null) {
                this.f19396v = VelocityTracker.obtain();
            }
            this.f19396v.addMovement(motionEvent);
            VelocityTracker velocityTracker = this.f19396v;
            int action = motionEvent.getAction();
            PointF pointF = this.f19394t;
            PointF pointF2 = this.f19392r;
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (!this.f19399y) {
                            float rawX = pointF2.x - motionEvent.getRawX();
                            if (Math.abs(rawX) > 10.0f || Math.abs(getScrollX()) > 10) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            if (Math.abs(rawX) > this.f19385k) {
                                this.f19393s = false;
                            }
                            scrollBy((int) rawX, 0);
                            if (this.f19400z) {
                                if (getScrollX() < 0) {
                                    scrollTo(0, 0);
                                }
                                int scrollX = getScrollX();
                                int i6 = this.f19389o;
                                if (scrollX > i6) {
                                    scrollTo(i6, 0);
                                }
                            } else {
                                int scrollX2 = getScrollX();
                                int i7 = this.f19389o;
                                if (scrollX2 < (-i7)) {
                                    scrollTo(-i7, 0);
                                }
                                if (getScrollX() > 0) {
                                    scrollTo(0, 0);
                                }
                            }
                            pointF2.set(motionEvent.getRawX(), motionEvent.getRawY());
                        }
                    }
                }
                if (Math.abs(motionEvent.getRawX() - pointF.x) > this.f19385k) {
                    this.f19395u = true;
                }
                if (!this.f19399y) {
                    velocityTracker.computeCurrentVelocity(1000, this.f19386l);
                    float xVelocity = velocityTracker.getXVelocity(this.f19387m);
                    if (Math.abs(xVelocity) > 1000.0f) {
                        if (xVelocity < -1000.0f) {
                            if (this.f19400z) {
                                c();
                            } else {
                                b();
                            }
                        } else if (this.f19400z) {
                            b();
                        } else {
                            c();
                        }
                    } else if (Math.abs(getScrollX()) > this.f19390p) {
                        c();
                    } else {
                        b();
                    }
                }
                VelocityTracker velocityTracker2 = this.f19396v;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                    this.f19396v.recycle();
                    this.f19396v = null;
                }
                f19382D = false;
            } else {
                this.f19395u = false;
                this.f19393s = true;
                this.f19399y = false;
                if (f19382D) {
                    return false;
                }
                f19382D = true;
                pointF2.set(motionEvent.getRawX(), motionEvent.getRawY());
                pointF.set(motionEvent.getRawX(), motionEvent.getRawY());
                SwipeMenuLayout swipeMenuLayout = f19381C;
                if (swipeMenuLayout != null) {
                    if (swipeMenuLayout != this) {
                        swipeMenuLayout.b();
                        this.f19399y = this.f19398x;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f19387m = motionEvent.getPointerId(0);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        SwipeMenuLayout swipeMenuLayout = f19381C;
        if (this == swipeMenuLayout) {
            swipeMenuLayout.b();
            f19381C = null;
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0070, code lost:
    
        if (r4.f19399y != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if (r4.f19395u == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (java.lang.Math.abs(r5.getRawX() - r4.f19394t.x) <= r4.f19385k) goto L33;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f19397w) {
            int action = motionEvent.getAction();
            if (action != 1) {
                if (action == 2) {
                }
            } else if (this.f19400z) {
                if (getScrollX() > this.f19385k && motionEvent.getX() < getWidth() - getScrollX()) {
                    if (this.f19393s) {
                        b();
                        return true;
                    }
                    return true;
                }
            } else if ((-getScrollX()) > this.f19385k && motionEvent.getX() > (-getScrollX())) {
                if (this.f19393s) {
                    b();
                    return true;
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int measuredWidth;
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingLeft2 = getPaddingLeft();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                if (i10 == 0) {
                    childAt.layout(paddingLeft, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + getPaddingTop());
                    measuredWidth = childAt.getMeasuredWidth();
                } else if (this.f19400z) {
                    childAt.layout(paddingLeft, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + getPaddingTop());
                    measuredWidth = childAt.getMeasuredWidth();
                } else {
                    childAt.layout(paddingLeft2 - childAt.getMeasuredWidth(), getPaddingTop(), paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                    paddingLeft2 -= childAt.getMeasuredWidth();
                }
                paddingLeft = measuredWidth + paddingLeft;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        boolean z5;
        SwipeMenuLayout swipeMenuLayout = this;
        super.onMeasure(i6, i7);
        swipeMenuLayout.setClickable(true);
        swipeMenuLayout.f19389o = 0;
        swipeMenuLayout.f19388n = 0;
        int childCount = swipeMenuLayout.getChildCount();
        if (View.MeasureSpec.getMode(i7) != 1073741824) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i8 = 0;
        boolean z6 = false;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = swipeMenuLayout.getChildAt(i9);
            childAt.setClickable(true);
            if (childAt.getVisibility() != 8) {
                swipeMenuLayout.measureChild(childAt, i6, i7);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                swipeMenuLayout.f19388n = Math.max(swipeMenuLayout.f19388n, childAt.getMeasuredHeight());
                if (z5 && marginLayoutParams.height == -1) {
                    z6 = true;
                }
                if (i9 > 0) {
                    swipeMenuLayout.f19389o = childAt.getMeasuredWidth() + swipeMenuLayout.f19389o;
                } else {
                    swipeMenuLayout.f19391q = childAt;
                    i8 = childAt.getMeasuredWidth();
                }
            }
        }
        int i10 = i6;
        swipeMenuLayout.setMeasuredDimension(swipeMenuLayout.getPaddingRight() + swipeMenuLayout.getPaddingLeft() + i8, swipeMenuLayout.getPaddingBottom() + swipeMenuLayout.getPaddingTop() + swipeMenuLayout.f19388n);
        swipeMenuLayout.f19390p = (swipeMenuLayout.f19389o * 4) / 10;
        if (z6) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(swipeMenuLayout.getMeasuredHeight(), 1073741824);
            int i11 = 0;
            while (i11 < childCount) {
                View childAt2 = swipeMenuLayout.getChildAt(i11);
                if (childAt2.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) childAt2.getLayoutParams();
                    if (marginLayoutParams2.height == -1) {
                        int i12 = marginLayoutParams2.width;
                        marginLayoutParams2.width = childAt2.getMeasuredWidth();
                        swipeMenuLayout.measureChildWithMargins(childAt2, i10, 0, makeMeasureSpec, 0);
                        marginLayoutParams2.width = i12;
                    }
                }
                i11++;
                swipeMenuLayout = this;
                i10 = i6;
            }
        }
    }

    @Override // android.view.View
    public final boolean performLongClick() {
        if (Math.abs(getScrollX()) <= this.f19385k && super.performLongClick()) {
            return true;
        }
        return false;
    }

    public void setSwipeEnable(boolean z5) {
        this.f19397w = z5;
    }
}
