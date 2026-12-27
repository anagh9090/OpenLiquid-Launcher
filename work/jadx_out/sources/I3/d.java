package I3;

import O.S;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.widget.NestedScrollView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class d extends NestedScrollView {

    /* renamed from: Q, reason: collision with root package name */
    public boolean f1682Q;

    /* renamed from: R, reason: collision with root package name */
    public float f1683R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f1684S;

    /* renamed from: T, reason: collision with root package name */
    public long f1685T;

    /* renamed from: U, reason: collision with root package name */
    public int f1686U;

    /* renamed from: V, reason: collision with root package name */
    public Interpolator f1687V;

    /* renamed from: W, reason: collision with root package name */
    public View f1688W;

    /* renamed from: a0, reason: collision with root package name */
    public float f1689a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f1690b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f1691c0;

    /* renamed from: d0, reason: collision with root package name */
    public final Rect f1692d0;

    /* renamed from: e0, reason: collision with root package name */
    public b f1693e0;

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        boolean z5;
        this.f1692d0 = new Rect();
        setOverScrollMode(2);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setFillViewport(true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20307d, 0, 0);
        this.f1683R = obtainStyledAttributes.getFloat(1, 4.0f);
        if (obtainStyledAttributes.getInt(3, 0) == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f1682Q = z5;
        this.f1684S = obtainStyledAttributes.getBoolean(2, true);
        this.f1685T = obtainStyledAttributes.getInt(0, 400);
        this.f1686U = obtainStyledAttributes.getInt(4, 20);
        obtainStyledAttributes.recycle();
        if (this.f1684S) {
            this.f1687V = new A3.g(2);
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i6) {
        return this.f1682Q;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i6) {
        return !this.f1682Q;
    }

    public long getBounceDelay() {
        return this.f1685T;
    }

    public float getDamping() {
        return this.f1683R;
    }

    public int getTriggerOverScrollThreshold() {
        return this.f1686U;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 0) {
            this.f1688W = getChildAt(0);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float y5;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                if (this.f1682Q) {
                    if (Math.abs(motionEvent.getX() - this.f1689a0) >= this.f1686U) {
                        return true;
                    }
                    return false;
                }
                if (Math.abs(motionEvent.getY() - this.f1689a0) >= this.f1686U) {
                    return true;
                }
                return false;
            }
        } else {
            if (this.f1682Q) {
                y5 = motionEvent.getX();
            } else {
                y5 = motionEvent.getY();
            }
            this.f1689a0 = y5;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        View childAt;
        int measuredHeight;
        int i8;
        super.onMeasure(i6, i7);
        if (getChildCount() > 0 && (measuredHeight = (childAt = getChildAt(0)).getMeasuredHeight()) > 0) {
            int measuredWidth = childAt.getMeasuredWidth();
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int marginStart = marginLayoutParams.getMarginStart();
                int i9 = marginLayoutParams.topMargin;
                int marginEnd = marginLayoutParams.getMarginEnd();
                int i10 = marginLayoutParams.bottomMargin;
                if (marginStart != 0 || i9 != 0 || marginEnd != 0 || i10 != 0) {
                    if (measuredHeight <= getMeasuredHeight()) {
                        measuredWidth -= marginStart + marginEnd;
                        i8 = measuredHeight - (i9 + i10);
                    } else {
                        i8 = measuredHeight + i9 + i10;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x00a4, code lost:
    
        if (r5 > 0.0f) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x00ab, code lost:
    
        if (r5 > 0.0f) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r3 != 3) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0036, code lost:
    
        if (r5 > 0.0f) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010b, code lost:
    
        if (r4.isEmpty() == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010d, code lost:
    
        r4.set(r14.f1688W.getLeft(), r14.f1688W.getTop(), r14.f1688W.getRight(), r14.f1688W.getBottom());
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012a, code lost:
    
        if (r14.f1682Q == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x012c, code lost:
    
        r0 = r14.f1688W;
        r0.layout(r0.getLeft() - r3, r14.f1688W.getTop(), r14.f1688W.getRight() - r3, r14.f1688W.getBottom());
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0167, code lost:
    
        r0 = r14.f1693e0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0169, code lost:
    
        if (r0 == null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x016b, code lost:
    
        r4 = r14.f1691c0 + r3;
        r14.f1691c0 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0170, code lost:
    
        if (r4 > 0) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0173, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0174, code lost:
    
        ((I0.j) r0).j(java.lang.Math.abs(r4), r1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x014a, code lost:
    
        r0 = r14.f1688W;
        r0.layout(r0.getLeft(), r14.f1688W.getTop() - r3, r14.f1688W.getRight(), r14.f1688W.getBottom() - r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00f0, code lost:
    
        if (getScrollX() == r0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0105, code lost:
    
        if (getScrollY() == r0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x004e, code lost:
    
        if (r5 > 0.0f) goto L20;
     */
    @Override // androidx.core.widget.NestedScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i6;
        ObjectAnimator ofFloat;
        int paddingStart;
        int marginStart;
        float y5;
        int measuredHeight;
        int abs;
        float f6;
        boolean z5;
        boolean z6 = true;
        int i7 = 0;
        if (this.f1688W == null) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        Rect rect = this.f1692d0;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.f1682Q) {
                    y5 = motionEvent.getX();
                } else {
                    y5 = motionEvent.getY();
                }
                float f7 = this.f1689a0 - y5;
                View view = this.f1688W;
                float f8 = 4.0f;
                if (view == null) {
                    f6 = this.f1683R;
                } else {
                    if (this.f1682Q) {
                        measuredHeight = view.getMeasuredWidth();
                    } else {
                        measuredHeight = view.getMeasuredHeight();
                    }
                    if (measuredHeight <= 0) {
                        f6 = this.f1683R;
                    } else {
                        if (this.f1682Q) {
                            abs = Math.abs(this.f1688W.getLeft());
                        } else {
                            abs = Math.abs(this.f1688W.getTop());
                        }
                        float f9 = ((abs * 1.0f) / measuredHeight) + 0.2f;
                        if (this.f1684S) {
                            float pow = 1.0f - ((float) Math.pow(f9, 2.0d));
                            if (pow <= 0.01f) {
                                pow = 0.01f;
                            }
                            f6 = this.f1683R / pow;
                            if (Float.isNaN(f6) || Float.isInfinite(f6) || f6 <= 0.0f) {
                                f6 = this.f1683R;
                            }
                            f8 = f6;
                            int i8 = (int) (f7 / f8);
                            this.f1689a0 = y5;
                            int i9 = this.f1690b0;
                            if ((i9 <= 0 && i8 > 0) || (i9 >= 0 && i8 < 0)) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            this.f1690b0 = i8;
                            if (z5) {
                                if (i8 != 0 && i8 < 0) {
                                    if (this.f1682Q) {
                                    }
                                } else if (this.f1682Q) {
                                    int measuredWidth = this.f1688W.getMeasuredWidth() - getWidth();
                                    if (measuredWidth < 0) {
                                        measuredWidth = 0;
                                    }
                                } else {
                                    int measuredHeight2 = this.f1688W.getMeasuredHeight() - getHeight();
                                    if (measuredHeight2 < 0) {
                                        measuredHeight2 = 0;
                                    }
                                }
                            }
                        } else {
                            f6 = this.f1683R;
                        }
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        super.performClick();
        if (!rect.isEmpty()) {
            ViewGroup.LayoutParams layoutParams = this.f1688W.getLayoutParams();
            if (this.f1682Q) {
                WeakHashMap weakHashMap = S.f2213a;
                if (getLayoutDirection() == 1) {
                    paddingStart = getPaddingEnd();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginStart = ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd();
                        ofFloat = ObjectAnimator.ofFloat(this.f1688W, (Property<View, Float>) View.TRANSLATION_X, (r6.getLeft() - paddingStart) - marginStart, (rect.left - paddingStart) - marginStart);
                    }
                    marginStart = 0;
                    ofFloat = ObjectAnimator.ofFloat(this.f1688W, (Property<View, Float>) View.TRANSLATION_X, (r6.getLeft() - paddingStart) - marginStart, (rect.left - paddingStart) - marginStart);
                } else {
                    paddingStart = getPaddingStart();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginStart = ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart();
                        ofFloat = ObjectAnimator.ofFloat(this.f1688W, (Property<View, Float>) View.TRANSLATION_X, (r6.getLeft() - paddingStart) - marginStart, (rect.left - paddingStart) - marginStart);
                    }
                    marginStart = 0;
                    ofFloat = ObjectAnimator.ofFloat(this.f1688W, (Property<View, Float>) View.TRANSLATION_X, (r6.getLeft() - paddingStart) - marginStart, (rect.left - paddingStart) - marginStart);
                }
            } else {
                int paddingTop = getPaddingTop();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    i6 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                } else {
                    i6 = 0;
                }
                ofFloat = ObjectAnimator.ofFloat(this.f1688W, (Property<View, Float>) View.TRANSLATION_Y, (r6.getTop() - paddingTop) - i6, (rect.top - paddingTop) - i6);
            }
            ofFloat.setInterpolator(this.f1687V);
            ofFloat.setDuration(this.f1685T);
            ofFloat.addUpdateListener(new a(i7, this));
            ofFloat.start();
            this.f1688W.layout(rect.left, rect.top, rect.right, rect.bottom);
            rect.setEmpty();
        }
        this.f1690b0 = 0;
        this.f1691c0 = 0;
        return super.onTouchEvent(motionEvent);
    }

    public void setBounceDelay(long j6) {
        if (j6 >= 0) {
            this.f1685T = j6;
        }
    }

    public void setBounceInterpolator(Interpolator interpolator) {
        this.f1687V = interpolator;
    }

    public void setDamping(float f6) {
        if (this.f1683R > 0.0f) {
            this.f1683R = f6;
        }
    }

    public void setIncrementalDamping(boolean z5) {
        this.f1684S = z5;
    }

    public void setOnOverScrollListener(b bVar) {
        this.f1693e0 = bVar;
    }

    public void setScrollHorizontally(boolean z5) {
        this.f1682Q = z5;
    }

    public void setTriggerOverScrollThreshold(int i6) {
        if (i6 >= 0) {
            this.f1686U = i6;
        }
    }

    public void setOnScrollListener(c cVar) {
    }
}
