package androidx.appcompat.widget;

import O.S;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import f.AbstractC1735a;
import g2.e;
import java.util.WeakHashMap;
import m.C1917h0;
import m.T0;

/* loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* renamed from: k, reason: collision with root package name */
    public boolean f5144k;

    /* renamed from: l, reason: collision with root package name */
    public int f5145l;

    /* renamed from: m, reason: collision with root package name */
    public int f5146m;

    /* renamed from: n, reason: collision with root package name */
    public int f5147n;

    /* renamed from: o, reason: collision with root package name */
    public int f5148o;

    /* renamed from: p, reason: collision with root package name */
    public int f5149p;

    /* renamed from: q, reason: collision with root package name */
    public float f5150q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f5151r;

    /* renamed from: s, reason: collision with root package name */
    public int[] f5152s;

    /* renamed from: t, reason: collision with root package name */
    public int[] f5153t;

    /* renamed from: u, reason: collision with root package name */
    public Drawable f5154u;

    /* renamed from: v, reason: collision with root package name */
    public int f5155v;

    /* renamed from: w, reason: collision with root package name */
    public int f5156w;

    /* renamed from: x, reason: collision with root package name */
    public int f5157x;

    /* renamed from: y, reason: collision with root package name */
    public int f5158y;

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1917h0;
    }

    public final void f(Canvas canvas, int i6) {
        this.f5154u.setBounds(getPaddingLeft() + this.f5158y, i6, (getWidth() - getPaddingRight()) - this.f5158y, this.f5156w + i6);
        this.f5154u.draw(canvas);
    }

    public final void g(Canvas canvas, int i6) {
        this.f5154u.setBounds(i6, getPaddingTop() + this.f5158y, this.f5155v + i6, (getHeight() - getPaddingBottom()) - this.f5158y);
        this.f5154u.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i6;
        if (this.f5145l < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i7 = this.f5145l;
        if (childCount > i7) {
            View childAt = getChildAt(i7);
            int baseline = childAt.getBaseline();
            if (baseline == -1) {
                if (this.f5145l == 0) {
                    return -1;
                }
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
            int i8 = this.f5146m;
            if (this.f5147n == 1 && (i6 = this.f5148o & 112) != 48) {
                if (i6 != 16) {
                    if (i6 == 80) {
                        i8 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f5149p;
                    }
                } else {
                    i8 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f5149p) / 2;
                }
            }
            return i8 + ((LinearLayout.LayoutParams) ((C1917h0) childAt.getLayoutParams())).topMargin + baseline;
        }
        throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
    }

    public int getBaselineAlignedChildIndex() {
        return this.f5145l;
    }

    public Drawable getDividerDrawable() {
        return this.f5154u;
    }

    public int getDividerPadding() {
        return this.f5158y;
    }

    public int getDividerWidth() {
        return this.f5155v;
    }

    public int getGravity() {
        return this.f5148o;
    }

    public int getOrientation() {
        return this.f5147n;
    }

    public int getShowDividers() {
        return this.f5157x;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f5150q;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.widget.LinearLayout$LayoutParams, m.h0] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.widget.LinearLayout$LayoutParams, m.h0] */
    @Override // android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C1917h0 generateDefaultLayoutParams() {
        int i6 = this.f5147n;
        if (i6 == 0) {
            return new LinearLayout.LayoutParams(-2, -2);
        }
        if (i6 == 1) {
            return new LinearLayout.LayoutParams(-1, -2);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.LinearLayout$LayoutParams, m.h0] */
    @Override // android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public C1917h0 generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.LinearLayout$LayoutParams, m.h0] */
    @Override // android.view.ViewGroup
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public C1917h0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LinearLayout.LayoutParams(layoutParams);
    }

    public final boolean k(int i6) {
        if (i6 == 0) {
            if ((this.f5157x & 1) == 0) {
                return false;
            }
            return true;
        }
        if (i6 == getChildCount()) {
            if ((this.f5157x & 4) == 0) {
                return false;
            }
            return true;
        }
        if ((this.f5157x & 2) != 0) {
            for (int i7 = i6 - 1; i7 >= 0; i7--) {
                if (getChildAt(i7).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i6;
        int left2;
        int bottom;
        if (this.f5154u != null) {
            int i7 = 0;
            if (this.f5147n == 1) {
                int virtualChildCount = getVirtualChildCount();
                while (i7 < virtualChildCount) {
                    View childAt = getChildAt(i7);
                    if (childAt != null && childAt.getVisibility() != 8 && k(i7)) {
                        f(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((C1917h0) childAt.getLayoutParams())).topMargin) - this.f5156w);
                    }
                    i7++;
                }
                if (k(virtualChildCount)) {
                    View childAt2 = getChildAt(virtualChildCount - 1);
                    if (childAt2 == null) {
                        bottom = (getHeight() - getPaddingBottom()) - this.f5156w;
                    } else {
                        bottom = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((C1917h0) childAt2.getLayoutParams())).bottomMargin;
                    }
                    f(canvas, bottom);
                    return;
                }
                return;
            }
            int virtualChildCount2 = getVirtualChildCount();
            boolean a6 = T0.a(this);
            while (i7 < virtualChildCount2) {
                View childAt3 = getChildAt(i7);
                if (childAt3 != null && childAt3.getVisibility() != 8 && k(i7)) {
                    C1917h0 c1917h0 = (C1917h0) childAt3.getLayoutParams();
                    if (a6) {
                        left2 = childAt3.getRight() + ((LinearLayout.LayoutParams) c1917h0).rightMargin;
                    } else {
                        left2 = (childAt3.getLeft() - ((LinearLayout.LayoutParams) c1917h0).leftMargin) - this.f5155v;
                    }
                    g(canvas, left2);
                }
                i7++;
            }
            if (k(virtualChildCount2)) {
                View childAt4 = getChildAt(virtualChildCount2 - 1);
                if (childAt4 == null) {
                    if (a6) {
                        right = getPaddingLeft();
                    } else {
                        left = getWidth() - getPaddingRight();
                        i6 = this.f5155v;
                        right = left - i6;
                    }
                } else {
                    C1917h0 c1917h02 = (C1917h0) childAt4.getLayoutParams();
                    if (a6) {
                        left = childAt4.getLeft() - ((LinearLayout.LayoutParams) c1917h02).leftMargin;
                        i6 = this.f5155v;
                        right = left - i6;
                    } else {
                        right = childAt4.getRight() + ((LinearLayout.LayoutParams) c1917h02).rightMargin;
                    }
                }
                g(canvas, right);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018c  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int paddingLeft;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int paddingTop;
        int i20;
        int i21;
        int i22;
        int i23 = 8;
        if (this.f5147n == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i24 = i8 - i6;
            int paddingRight = i24 - getPaddingRight();
            int paddingRight2 = (i24 - paddingLeft2) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i25 = this.f5148o;
            int i26 = i25 & 112;
            int i27 = 8388615 & i25;
            if (i26 != 16) {
                if (i26 != 80) {
                    paddingTop = getPaddingTop();
                } else {
                    paddingTop = ((getPaddingTop() + i9) - i7) - this.f5149p;
                }
            } else {
                paddingTop = getPaddingTop() + (((i9 - i7) - this.f5149p) / 2);
            }
            int i28 = 0;
            while (i28 < virtualChildCount) {
                View childAt = getChildAt(i28);
                if (childAt != null && childAt.getVisibility() != i23) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    C1917h0 c1917h0 = (C1917h0) childAt.getLayoutParams();
                    int i29 = ((LinearLayout.LayoutParams) c1917h0).gravity;
                    if (i29 < 0) {
                        i29 = i27;
                    }
                    WeakHashMap weakHashMap = S.f2213a;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i29, getLayoutDirection()) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            i22 = ((LinearLayout.LayoutParams) c1917h0).leftMargin + paddingLeft2;
                            if (k(i28)) {
                                paddingTop += this.f5156w;
                            }
                            int i30 = paddingTop + ((LinearLayout.LayoutParams) c1917h0).topMargin;
                            childAt.layout(i22, i30, measuredWidth + i22, i30 + measuredHeight);
                            paddingTop = measuredHeight + ((LinearLayout.LayoutParams) c1917h0).bottomMargin + i30;
                        } else {
                            i20 = paddingRight - measuredWidth;
                            i21 = ((LinearLayout.LayoutParams) c1917h0).rightMargin;
                        }
                    } else {
                        i20 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((LinearLayout.LayoutParams) c1917h0).leftMargin;
                        i21 = ((LinearLayout.LayoutParams) c1917h0).rightMargin;
                    }
                    i22 = i20 - i21;
                    if (k(i28)) {
                    }
                    int i302 = paddingTop + ((LinearLayout.LayoutParams) c1917h0).topMargin;
                    childAt.layout(i22, i302, measuredWidth + i22, i302 + measuredHeight);
                    paddingTop = measuredHeight + ((LinearLayout.LayoutParams) c1917h0).bottomMargin + i302;
                }
                i28++;
                i23 = 8;
            }
            return;
        }
        boolean a6 = T0.a(this);
        int paddingTop2 = getPaddingTop();
        int i31 = i9 - i7;
        int paddingBottom = i31 - getPaddingBottom();
        int paddingBottom2 = (i31 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i32 = this.f5148o;
        int i33 = 8388615 & i32;
        int i34 = i32 & 112;
        boolean z6 = this.f5144k;
        int[] iArr = this.f5152s;
        int[] iArr2 = this.f5153t;
        WeakHashMap weakHashMap2 = S.f2213a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i33, getLayoutDirection());
        if (absoluteGravity2 != 1) {
            if (absoluteGravity2 != 5) {
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = ((getPaddingLeft() + i8) - i6) - this.f5149p;
            }
        } else {
            paddingLeft = getPaddingLeft() + (((i8 - i6) - this.f5149p) / 2);
        }
        if (a6) {
            i10 = virtualChildCount2 - 1;
            i11 = -1;
        } else {
            i10 = 0;
            i11 = 1;
        }
        int i35 = 0;
        while (i35 < virtualChildCount2) {
            int i36 = (i11 * i35) + i10;
            View childAt2 = getChildAt(i36);
            if (childAt2 == null) {
                i12 = i10;
            } else {
                i12 = i10;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight2 = childAt2.getMeasuredHeight();
                    C1917h0 c1917h02 = (C1917h0) childAt2.getLayoutParams();
                    int i37 = paddingLeft;
                    if (z6) {
                        i13 = paddingTop2;
                        if (((LinearLayout.LayoutParams) c1917h02).height != -1) {
                            i14 = childAt2.getBaseline();
                            i15 = ((LinearLayout.LayoutParams) c1917h02).gravity;
                            if (i15 < 0) {
                                i15 = i34;
                            }
                            i16 = i15 & 112;
                            if (i16 == 16) {
                                if (i16 != 48) {
                                    if (i16 != 80) {
                                        i17 = i13;
                                    } else {
                                        i17 = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) c1917h02).bottomMargin;
                                        if (i14 != -1) {
                                            i18 = iArr2[2] - (childAt2.getMeasuredHeight() - i14);
                                        }
                                    }
                                } else {
                                    i17 = i13 + ((LinearLayout.LayoutParams) c1917h02).topMargin;
                                    if (i14 != -1) {
                                        i17 = (iArr[1] - i14) + i17;
                                    }
                                }
                                if (k(i36)) {
                                    i19 = i37 + this.f5155v;
                                } else {
                                    i19 = i37;
                                }
                                int i38 = i19 + ((LinearLayout.LayoutParams) c1917h02).leftMargin;
                                childAt2.layout(i38, i17, i38 + measuredWidth2, i17 + measuredHeight2);
                                paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) c1917h02).rightMargin + i38;
                                i35++;
                                i10 = i12;
                                paddingTop2 = i13;
                            } else {
                                i17 = ((paddingBottom2 - measuredHeight2) / 2) + i13 + ((LinearLayout.LayoutParams) c1917h02).topMargin;
                                i18 = ((LinearLayout.LayoutParams) c1917h02).bottomMargin;
                            }
                            i17 -= i18;
                            if (k(i36)) {
                            }
                            int i382 = i19 + ((LinearLayout.LayoutParams) c1917h02).leftMargin;
                            childAt2.layout(i382, i17, i382 + measuredWidth2, i17 + measuredHeight2);
                            paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) c1917h02).rightMargin + i382;
                            i35++;
                            i10 = i12;
                            paddingTop2 = i13;
                        }
                    } else {
                        i13 = paddingTop2;
                    }
                    i14 = -1;
                    i15 = ((LinearLayout.LayoutParams) c1917h02).gravity;
                    if (i15 < 0) {
                    }
                    i16 = i15 & 112;
                    if (i16 == 16) {
                    }
                    i17 -= i18;
                    if (k(i36)) {
                    }
                    int i3822 = i19 + ((LinearLayout.LayoutParams) c1917h02).leftMargin;
                    childAt2.layout(i3822, i17, i3822 + measuredWidth2, i17 + measuredHeight2);
                    paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) c1917h02).rightMargin + i3822;
                    i35++;
                    i10 = i12;
                    paddingTop2 = i13;
                }
            }
            i13 = paddingTop2;
            i35++;
            i10 = i12;
            paddingTop2 = i13;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0145  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i6, int i7) {
        boolean z5;
        int max;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z6;
        int i12;
        boolean z7;
        int baseline;
        int i13;
        int i14;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        boolean z8;
        boolean z9;
        C1917h0 c1917h0;
        int i18;
        int[] iArr2;
        int i19;
        View view;
        int i20;
        boolean z10;
        boolean z11;
        boolean z12;
        int max2;
        int i21;
        int i22;
        int i23;
        boolean z13;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        boolean z14;
        int i29;
        int i30;
        int i31;
        View view2;
        boolean z15;
        boolean z16;
        LinearLayoutCompat linearLayoutCompat = this;
        int i32 = -2;
        int i33 = 1073741824;
        int i34 = 8;
        int i35 = 0;
        if (linearLayoutCompat.f5147n == 1) {
            linearLayoutCompat.f5149p = 0;
            int virtualChildCount = linearLayoutCompat.getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            int i36 = linearLayoutCompat.f5145l;
            boolean z17 = linearLayoutCompat.f5151r;
            int i37 = 0;
            int i38 = 0;
            int i39 = 0;
            int i40 = 0;
            float f6 = 0.0f;
            boolean z18 = false;
            int i41 = 0;
            boolean z19 = false;
            boolean z20 = true;
            while (i37 < virtualChildCount) {
                int i42 = mode;
                View childAt = linearLayoutCompat.getChildAt(i37);
                if (childAt == null) {
                    linearLayoutCompat.f5149p = linearLayoutCompat.f5149p;
                } else if (childAt.getVisibility() != i34) {
                    if (linearLayoutCompat.k(i37)) {
                        linearLayoutCompat.f5149p += linearLayoutCompat.f5156w;
                    }
                    C1917h0 c1917h02 = (C1917h0) childAt.getLayoutParams();
                    float f7 = ((LinearLayout.LayoutParams) c1917h02).weight;
                    f6 += f7;
                    if (mode2 == i33 && ((LinearLayout.LayoutParams) c1917h02).height == 0 && f7 > 0.0f) {
                        int i43 = linearLayoutCompat.f5149p;
                        linearLayoutCompat.f5149p = Math.max(i43, ((LinearLayout.LayoutParams) c1917h02).topMargin + i43 + ((LinearLayout.LayoutParams) c1917h02).bottomMargin);
                        view2 = childAt;
                        i28 = mode2;
                        i29 = i36;
                        z14 = z17;
                        i30 = i37;
                        i31 = i42;
                        z18 = true;
                    } else {
                        if (((LinearLayout.LayoutParams) c1917h02).height == 0 && f7 > 0.0f) {
                            ((LinearLayout.LayoutParams) c1917h02).height = i32;
                            i25 = 0;
                        } else {
                            i25 = Integer.MIN_VALUE;
                        }
                        if (f6 == 0.0f) {
                            i26 = i37;
                            i27 = linearLayoutCompat.f5149p;
                        } else {
                            i26 = i37;
                            i27 = 0;
                        }
                        i28 = mode2;
                        z14 = z17;
                        i29 = i36;
                        i30 = i26;
                        i31 = i42;
                        linearLayoutCompat.measureChildWithMargins(childAt, i6, 0, i7, i27);
                        if (i25 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) c1917h02).height = i25;
                        }
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i44 = linearLayoutCompat.f5149p;
                        view2 = childAt;
                        linearLayoutCompat.f5149p = Math.max(i44, i44 + measuredHeight + ((LinearLayout.LayoutParams) c1917h02).topMargin + ((LinearLayout.LayoutParams) c1917h02).bottomMargin);
                        if (z14) {
                            i40 = Math.max(measuredHeight, i40);
                        }
                    }
                    if (i29 >= 0 && i29 == i30 + 1) {
                        linearLayoutCompat.f5146m = linearLayoutCompat.f5149p;
                    }
                    if (i30 < i29 && ((LinearLayout.LayoutParams) c1917h02).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (i31 != 1073741824 && ((LinearLayout.LayoutParams) c1917h02).width == -1) {
                        z15 = true;
                        z19 = true;
                    } else {
                        z15 = false;
                    }
                    int i45 = ((LinearLayout.LayoutParams) c1917h02).leftMargin + ((LinearLayout.LayoutParams) c1917h02).rightMargin;
                    int measuredWidth = view2.getMeasuredWidth() + i45;
                    int max3 = Math.max(i35, measuredWidth);
                    int measuredState = view2.getMeasuredState();
                    boolean z21 = z15;
                    int combineMeasuredStates = View.combineMeasuredStates(i41, measuredState);
                    if (z20) {
                        i41 = combineMeasuredStates;
                        if (((LinearLayout.LayoutParams) c1917h02).width == -1) {
                            z16 = true;
                            if (((LinearLayout.LayoutParams) c1917h02).weight <= 0.0f) {
                                if (!z21) {
                                    i45 = measuredWidth;
                                }
                                i39 = Math.max(i39, i45);
                            } else {
                                if (!z21) {
                                    i45 = measuredWidth;
                                }
                                i38 = Math.max(i38, i45);
                            }
                            z20 = z16;
                            i35 = max3;
                            i37 = i30 + 1;
                            i36 = i29;
                            mode = i31;
                            z17 = z14;
                            mode2 = i28;
                            i32 = -2;
                            i33 = 1073741824;
                            i34 = 8;
                        }
                    } else {
                        i41 = combineMeasuredStates;
                    }
                    z16 = false;
                    if (((LinearLayout.LayoutParams) c1917h02).weight <= 0.0f) {
                    }
                    z20 = z16;
                    i35 = max3;
                    i37 = i30 + 1;
                    i36 = i29;
                    mode = i31;
                    z17 = z14;
                    mode2 = i28;
                    i32 = -2;
                    i33 = 1073741824;
                    i34 = 8;
                }
                i28 = mode2;
                i29 = i36;
                z14 = z17;
                i30 = i37;
                i31 = i42;
                i37 = i30 + 1;
                i36 = i29;
                mode = i31;
                z17 = z14;
                mode2 = i28;
                i32 = -2;
                i33 = 1073741824;
                i34 = 8;
            }
            int i46 = mode;
            int i47 = mode2;
            boolean z22 = z17;
            int i48 = i41;
            int i49 = i7;
            if (linearLayoutCompat.f5149p > 0 && linearLayoutCompat.k(virtualChildCount)) {
                linearLayoutCompat.f5149p += linearLayoutCompat.f5156w;
            }
            if (z22 && (i47 == Integer.MIN_VALUE || i47 == 0)) {
                linearLayoutCompat.f5149p = 0;
                for (int i50 = 0; i50 < virtualChildCount; i50++) {
                    View childAt2 = linearLayoutCompat.getChildAt(i50);
                    if (childAt2 == null) {
                        linearLayoutCompat.f5149p = linearLayoutCompat.f5149p;
                    } else if (childAt2.getVisibility() != 8) {
                        C1917h0 c1917h03 = (C1917h0) childAt2.getLayoutParams();
                        int i51 = linearLayoutCompat.f5149p;
                        linearLayoutCompat.f5149p = Math.max(i51, i51 + i40 + ((LinearLayout.LayoutParams) c1917h03).topMargin + ((LinearLayout.LayoutParams) c1917h03).bottomMargin);
                    }
                }
            }
            int paddingBottom = linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + linearLayoutCompat.f5149p;
            linearLayoutCompat.f5149p = paddingBottom;
            int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, linearLayoutCompat.getSuggestedMinimumHeight()), i49, 0);
            int i52 = (resolveSizeAndState & 16777215) - linearLayoutCompat.f5149p;
            if (!z18 && (i52 == 0 || f6 <= 0.0f)) {
                i38 = Math.max(i38, i39);
                if (z22 && i47 != 1073741824) {
                    for (int i53 = 0; i53 < virtualChildCount; i53++) {
                        View childAt3 = linearLayoutCompat.getChildAt(i53);
                        if (childAt3 != null && childAt3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C1917h0) childAt3.getLayoutParams())).weight > 0.0f) {
                            childAt3.measure(View.MeasureSpec.makeMeasureSpec(childAt3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i40, 1073741824));
                        }
                    }
                }
            } else {
                float f8 = linearLayoutCompat.f5150q;
                if (f8 > 0.0f) {
                    f6 = f8;
                }
                linearLayoutCompat.f5149p = 0;
                int i54 = i48;
                int i55 = 0;
                while (i55 < virtualChildCount) {
                    View childAt4 = linearLayoutCompat.getChildAt(i55);
                    if (childAt4.getVisibility() == 8) {
                        i22 = i55;
                    } else {
                        C1917h0 c1917h04 = (C1917h0) childAt4.getLayoutParams();
                        float f9 = ((LinearLayout.LayoutParams) c1917h04).weight;
                        if (f9 > 0.0f) {
                            int i56 = (int) ((i52 * f9) / f6);
                            f6 -= f9;
                            i52 -= i56;
                            i22 = i55;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + ((LinearLayout.LayoutParams) c1917h04).leftMargin + ((LinearLayout.LayoutParams) c1917h04).rightMargin, ((LinearLayout.LayoutParams) c1917h04).width);
                            if (((LinearLayout.LayoutParams) c1917h04).height == 0) {
                                i24 = 1073741824;
                                if (i47 == 1073741824) {
                                    if (i56 <= 0) {
                                        i56 = 0;
                                    }
                                    childAt4.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i56, 1073741824));
                                    i54 = View.combineMeasuredStates(i54, childAt4.getMeasuredState() & (-256));
                                }
                            } else {
                                i24 = 1073741824;
                            }
                            int measuredHeight2 = childAt4.getMeasuredHeight() + i56;
                            if (measuredHeight2 < 0) {
                                measuredHeight2 = 0;
                            }
                            childAt4.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, i24));
                            i54 = View.combineMeasuredStates(i54, childAt4.getMeasuredState() & (-256));
                        } else {
                            i22 = i55;
                        }
                        int i57 = ((LinearLayout.LayoutParams) c1917h04).leftMargin + ((LinearLayout.LayoutParams) c1917h04).rightMargin;
                        int measuredWidth2 = childAt4.getMeasuredWidth() + i57;
                        i35 = Math.max(i35, measuredWidth2);
                        if (i46 != 1073741824) {
                            i23 = -1;
                            if (((LinearLayout.LayoutParams) c1917h04).width == -1) {
                                measuredWidth2 = i57;
                            }
                        } else {
                            i23 = -1;
                        }
                        i38 = Math.max(i38, measuredWidth2);
                        if (z20 && ((LinearLayout.LayoutParams) c1917h04).width == i23) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        int i58 = linearLayoutCompat.f5149p;
                        linearLayoutCompat.f5149p = Math.max(i58, childAt4.getMeasuredHeight() + i58 + ((LinearLayout.LayoutParams) c1917h04).topMargin + ((LinearLayout.LayoutParams) c1917h04).bottomMargin);
                        z20 = z13;
                    }
                    i55 = i22 + 1;
                }
                linearLayoutCompat.f5149p = linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + linearLayoutCompat.f5149p;
                i48 = i54;
            }
            if (z20 || i46 == 1073741824) {
                i38 = i35;
            }
            linearLayoutCompat.setMeasuredDimension(View.resolveSizeAndState(Math.max(linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + i38, linearLayoutCompat.getSuggestedMinimumWidth()), i6, i48), resolveSizeAndState);
            if (z19) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(linearLayoutCompat.getMeasuredWidth(), 1073741824);
                int i59 = 0;
                while (i59 < virtualChildCount) {
                    View childAt5 = linearLayoutCompat.getChildAt(i59);
                    if (childAt5.getVisibility() != 8) {
                        C1917h0 c1917h05 = (C1917h0) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) c1917h05).width == -1) {
                            int i60 = ((LinearLayout.LayoutParams) c1917h05).height;
                            ((LinearLayout.LayoutParams) c1917h05).height = childAt5.getMeasuredHeight();
                            linearLayoutCompat.measureChildWithMargins(childAt5, makeMeasureSpec, 0, i49, 0);
                            ((LinearLayout.LayoutParams) c1917h05).height = i60;
                        }
                    }
                    i59++;
                    i49 = i7;
                }
                return;
            }
            return;
        }
        int i61 = i6;
        linearLayoutCompat.f5149p = 0;
        int virtualChildCount2 = linearLayoutCompat.getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i61);
        int mode4 = View.MeasureSpec.getMode(i7);
        if (linearLayoutCompat.f5152s == null || linearLayoutCompat.f5153t == null) {
            linearLayoutCompat.f5152s = new int[4];
            linearLayoutCompat.f5153t = new int[4];
        }
        int[] iArr3 = linearLayoutCompat.f5152s;
        int[] iArr4 = linearLayoutCompat.f5153t;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z23 = linearLayoutCompat.f5144k;
        boolean z24 = linearLayoutCompat.f5151r;
        if (mode3 == 1073741824) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i62 = 0;
        int i63 = 0;
        int i64 = 0;
        int i65 = 0;
        int i66 = 0;
        int i67 = 0;
        boolean z25 = false;
        boolean z26 = false;
        float f10 = 0.0f;
        boolean z27 = true;
        while (i62 < virtualChildCount2) {
            View childAt6 = linearLayoutCompat.getChildAt(i62);
            if (childAt6 == null) {
                linearLayoutCompat.f5149p = linearLayoutCompat.f5149p;
                i17 = i62;
                i21 = i64;
                iArr2 = iArr3;
                iArr = iArr4;
                z8 = z23;
                z9 = z24;
            } else {
                int i68 = i63;
                if (childAt6.getVisibility() == 8) {
                    i61 = i6;
                    i17 = i62;
                    i21 = i64;
                    iArr = iArr4;
                    z8 = z23;
                    z9 = z24;
                    i63 = i68;
                    iArr2 = iArr3;
                } else {
                    if (linearLayoutCompat.k(i62)) {
                        linearLayoutCompat.f5149p += linearLayoutCompat.f5155v;
                    }
                    C1917h0 c1917h06 = (C1917h0) childAt6.getLayoutParams();
                    float f11 = ((LinearLayout.LayoutParams) c1917h06).weight;
                    f10 += f11;
                    int i69 = i62;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) c1917h06).width == 0 && f11 > 0.0f) {
                        if (z5) {
                            linearLayoutCompat.f5149p = ((LinearLayout.LayoutParams) c1917h06).leftMargin + ((LinearLayout.LayoutParams) c1917h06).rightMargin + linearLayoutCompat.f5149p;
                        } else {
                            int i70 = linearLayoutCompat.f5149p;
                            linearLayoutCompat.f5149p = Math.max(i70, ((LinearLayout.LayoutParams) c1917h06).leftMargin + i70 + ((LinearLayout.LayoutParams) c1917h06).rightMargin);
                        }
                        if (z23) {
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(makeMeasureSpec2, makeMeasureSpec2);
                            view = childAt6;
                            z8 = z23;
                            z9 = z24;
                            i18 = i68;
                            i17 = i69;
                            c1917h0 = c1917h06;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i61 = i6;
                            i19 = i64;
                            i16 = i65;
                        } else {
                            view = childAt6;
                            z8 = z23;
                            z9 = z24;
                            i18 = i68;
                            i17 = i69;
                            i20 = 1073741824;
                            z26 = true;
                            c1917h0 = c1917h06;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i61 = i6;
                            i19 = i64;
                            i16 = i65;
                            if (mode4 == i20 && ((LinearLayout.LayoutParams) c1917h0).height == -1) {
                                z10 = true;
                                z25 = true;
                            } else {
                                z10 = false;
                            }
                            int i71 = ((LinearLayout.LayoutParams) c1917h0).topMargin + ((LinearLayout.LayoutParams) c1917h0).bottomMargin;
                            int measuredHeight3 = view.getMeasuredHeight() + i71;
                            i67 = View.combineMeasuredStates(i67, view.getMeasuredState());
                            if (!z8) {
                                int baseline2 = view.getBaseline();
                                z11 = z10;
                                if (baseline2 != -1) {
                                    int i72 = ((LinearLayout.LayoutParams) c1917h0).gravity;
                                    if (i72 < 0) {
                                        i72 = linearLayoutCompat.f5148o;
                                    }
                                    int i73 = (((i72 & 112) >> 4) & (-2)) >> 1;
                                    iArr2[i73] = Math.max(iArr2[i73], baseline2);
                                    iArr[i73] = Math.max(iArr[i73], measuredHeight3 - baseline2);
                                }
                            } else {
                                z11 = z10;
                            }
                            int max4 = Math.max(i18, measuredHeight3);
                            if (!z27 && ((LinearLayout.LayoutParams) c1917h0).height == -1) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (((LinearLayout.LayoutParams) c1917h0).weight <= 0.0f) {
                                if (!z11) {
                                    i71 = measuredHeight3;
                                }
                                i65 = Math.max(i16, i71);
                                max2 = i19;
                            } else {
                                if (!z11) {
                                    i71 = measuredHeight3;
                                }
                                max2 = Math.max(i19, i71);
                                i65 = i16;
                            }
                            int i74 = max2;
                            i63 = max4;
                            i21 = i74;
                            z27 = z12;
                        }
                    } else {
                        if (((LinearLayout.LayoutParams) c1917h06).width == 0 && f11 > 0.0f) {
                            ((LinearLayout.LayoutParams) c1917h06).width = -2;
                            i14 = 0;
                        } else {
                            i14 = Integer.MIN_VALUE;
                        }
                        if (f10 == 0.0f) {
                            i15 = linearLayoutCompat.f5149p;
                        } else {
                            i15 = 0;
                        }
                        iArr = iArr4;
                        i16 = i65;
                        i17 = i69;
                        z8 = z23;
                        z9 = z24;
                        int i75 = i14;
                        c1917h0 = c1917h06;
                        i18 = i68;
                        i61 = i6;
                        iArr2 = iArr3;
                        i19 = i64;
                        linearLayoutCompat.measureChildWithMargins(childAt6, i61, i15, i7, 0);
                        if (i75 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) c1917h0).width = i75;
                        }
                        int measuredWidth3 = childAt6.getMeasuredWidth();
                        if (z5) {
                            view = childAt6;
                            linearLayoutCompat.f5149p = ((LinearLayout.LayoutParams) c1917h0).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) c1917h0).rightMargin + linearLayoutCompat.f5149p;
                        } else {
                            view = childAt6;
                            int i76 = linearLayoutCompat.f5149p;
                            linearLayoutCompat.f5149p = Math.max(i76, i76 + measuredWidth3 + ((LinearLayout.LayoutParams) c1917h0).leftMargin + ((LinearLayout.LayoutParams) c1917h0).rightMargin);
                        }
                        if (z9) {
                            i66 = Math.max(measuredWidth3, i66);
                        }
                    }
                    i20 = 1073741824;
                    if (mode4 == i20) {
                    }
                    z10 = false;
                    int i712 = ((LinearLayout.LayoutParams) c1917h0).topMargin + ((LinearLayout.LayoutParams) c1917h0).bottomMargin;
                    int measuredHeight32 = view.getMeasuredHeight() + i712;
                    i67 = View.combineMeasuredStates(i67, view.getMeasuredState());
                    if (!z8) {
                    }
                    int max42 = Math.max(i18, measuredHeight32);
                    if (!z27) {
                    }
                    z12 = false;
                    if (((LinearLayout.LayoutParams) c1917h0).weight <= 0.0f) {
                    }
                    int i742 = max2;
                    i63 = max42;
                    i21 = i742;
                    z27 = z12;
                }
            }
            i64 = i21;
            i62 = i17 + 1;
            iArr3 = iArr2;
            iArr4 = iArr;
            z23 = z8;
            z24 = z9;
        }
        int i77 = i63;
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        boolean z28 = z23;
        boolean z29 = z24;
        int i78 = i64;
        int i79 = i65;
        if (linearLayoutCompat.f5149p > 0 && linearLayoutCompat.k(virtualChildCount2)) {
            linearLayoutCompat.f5149p += linearLayoutCompat.f5155v;
        }
        int i80 = iArr5[1];
        if (i80 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) {
            max = i77;
        } else {
            max = Math.max(i77, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i80, iArr5[2]))));
        }
        if (z29 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
            linearLayoutCompat.f5149p = 0;
            for (int i81 = 0; i81 < virtualChildCount2; i81++) {
                View childAt7 = linearLayoutCompat.getChildAt(i81);
                if (childAt7 == null) {
                    linearLayoutCompat.f5149p = linearLayoutCompat.f5149p;
                } else if (childAt7.getVisibility() != 8) {
                    C1917h0 c1917h07 = (C1917h0) childAt7.getLayoutParams();
                    if (z5) {
                        linearLayoutCompat.f5149p = ((LinearLayout.LayoutParams) c1917h07).leftMargin + i66 + ((LinearLayout.LayoutParams) c1917h07).rightMargin + linearLayoutCompat.f5149p;
                    } else {
                        int i82 = linearLayoutCompat.f5149p;
                        linearLayoutCompat.f5149p = Math.max(i82, i82 + i66 + ((LinearLayout.LayoutParams) c1917h07).leftMargin + ((LinearLayout.LayoutParams) c1917h07).rightMargin);
                    }
                }
            }
        }
        int paddingRight = linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + linearLayoutCompat.f5149p;
        linearLayoutCompat.f5149p = paddingRight;
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, linearLayoutCompat.getSuggestedMinimumWidth()), i61, 0);
        int i83 = (resolveSizeAndState2 & 16777215) - linearLayoutCompat.f5149p;
        if (!z26 && (i83 == 0 || f10 <= 0.0f)) {
            i10 = Math.max(i78, i79);
            if (z29 && mode3 != 1073741824) {
                for (int i84 = 0; i84 < virtualChildCount2; i84++) {
                    View childAt8 = linearLayoutCompat.getChildAt(i84);
                    if (childAt8 != null && childAt8.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C1917h0) childAt8.getLayoutParams())).weight > 0.0f) {
                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(i66, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt8.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i8 = resolveSizeAndState2;
            i9 = -16777216;
        } else {
            float f12 = linearLayoutCompat.f5150q;
            if (f12 > 0.0f) {
                f10 = f12;
            }
            iArr5[3] = -1;
            iArr5[2] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[2] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            linearLayoutCompat.f5149p = 0;
            max = -1;
            int i85 = 0;
            while (i85 < virtualChildCount2) {
                View childAt9 = linearLayoutCompat.getChildAt(i85);
                if (childAt9 == null || childAt9.getVisibility() == 8) {
                    i11 = resolveSizeAndState2;
                } else {
                    C1917h0 c1917h08 = (C1917h0) childAt9.getLayoutParams();
                    float f13 = ((LinearLayout.LayoutParams) c1917h08).weight;
                    if (f13 > 0.0f) {
                        int i86 = (int) ((i83 * f13) / f10);
                        f10 -= f13;
                        i83 -= i86;
                        i11 = resolveSizeAndState2;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i7, linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + ((LinearLayout.LayoutParams) c1917h08).topMargin + ((LinearLayout.LayoutParams) c1917h08).bottomMargin, ((LinearLayout.LayoutParams) c1917h08).height);
                        if (((LinearLayout.LayoutParams) c1917h08).width == 0) {
                            i13 = 1073741824;
                            if (mode3 == 1073741824) {
                                if (i86 <= 0) {
                                    i86 = 0;
                                }
                                childAt9.measure(View.MeasureSpec.makeMeasureSpec(i86, 1073741824), childMeasureSpec2);
                                i67 = View.combineMeasuredStates(i67, childAt9.getMeasuredState() & (-16777216));
                            }
                        } else {
                            i13 = 1073741824;
                        }
                        int measuredWidth4 = childAt9.getMeasuredWidth() + i86;
                        if (measuredWidth4 < 0) {
                            measuredWidth4 = 0;
                        }
                        childAt9.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i13), childMeasureSpec2);
                        i67 = View.combineMeasuredStates(i67, childAt9.getMeasuredState() & (-16777216));
                    } else {
                        i11 = resolveSizeAndState2;
                    }
                    if (z5) {
                        linearLayoutCompat.f5149p = childAt9.getMeasuredWidth() + ((LinearLayout.LayoutParams) c1917h08).leftMargin + ((LinearLayout.LayoutParams) c1917h08).rightMargin + linearLayoutCompat.f5149p;
                    } else {
                        int i87 = linearLayoutCompat.f5149p;
                        linearLayoutCompat.f5149p = Math.max(i87, childAt9.getMeasuredWidth() + i87 + ((LinearLayout.LayoutParams) c1917h08).leftMargin + ((LinearLayout.LayoutParams) c1917h08).rightMargin);
                    }
                    if (mode4 != 1073741824 && ((LinearLayout.LayoutParams) c1917h08).height == -1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    int i88 = ((LinearLayout.LayoutParams) c1917h08).topMargin + ((LinearLayout.LayoutParams) c1917h08).bottomMargin;
                    int measuredHeight4 = childAt9.getMeasuredHeight() + i88;
                    max = Math.max(max, measuredHeight4);
                    if (!z6) {
                        i88 = measuredHeight4;
                    }
                    int max5 = Math.max(i78, i88);
                    if (z27) {
                        i12 = -1;
                        if (((LinearLayout.LayoutParams) c1917h08).height == -1) {
                            z7 = true;
                            if (!z28 && (baseline = childAt9.getBaseline()) != i12) {
                                int i89 = ((LinearLayout.LayoutParams) c1917h08).gravity;
                                if (i89 < 0) {
                                    i89 = linearLayoutCompat.f5148o;
                                }
                                int i90 = (((i89 & 112) >> 4) & (-2)) >> 1;
                                iArr5[i90] = Math.max(iArr5[i90], baseline);
                                iArr6[i90] = Math.max(iArr6[i90], measuredHeight4 - baseline);
                            }
                            z27 = z7;
                            i78 = max5;
                        }
                    } else {
                        i12 = -1;
                    }
                    z7 = false;
                    if (!z28) {
                    }
                    z27 = z7;
                    i78 = max5;
                }
                i85++;
                resolveSizeAndState2 = i11;
            }
            i8 = resolveSizeAndState2;
            i9 = -16777216;
            linearLayoutCompat.f5149p = linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + linearLayoutCompat.f5149p;
            int i91 = iArr5[1];
            if (i91 != -1 || iArr5[0] != -1 || iArr5[2] != -1 || iArr5[3] != -1) {
                max = Math.max(max, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i91, iArr5[2]))));
            }
            i10 = i78;
        }
        if (!z27 && mode4 != 1073741824) {
            max = i10;
        }
        linearLayoutCompat.setMeasuredDimension(i8 | (i67 & i9), View.resolveSizeAndState(Math.max(linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + max, linearLayoutCompat.getSuggestedMinimumHeight()), i7, i67 << 16));
        if (z25) {
            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(linearLayoutCompat.getMeasuredHeight(), 1073741824);
            int i92 = 0;
            while (i92 < virtualChildCount2) {
                View childAt10 = linearLayoutCompat.getChildAt(i92);
                if (childAt10.getVisibility() != 8) {
                    C1917h0 c1917h09 = (C1917h0) childAt10.getLayoutParams();
                    if (((LinearLayout.LayoutParams) c1917h09).height == -1) {
                        int i93 = ((LinearLayout.LayoutParams) c1917h09).width;
                        ((LinearLayout.LayoutParams) c1917h09).width = childAt10.getMeasuredWidth();
                        linearLayoutCompat.measureChildWithMargins(childAt10, i61, 0, makeMeasureSpec3, 0);
                        ((LinearLayout.LayoutParams) c1917h09).width = i93;
                    }
                }
                i92++;
                linearLayoutCompat = this;
                i61 = i6;
            }
        }
    }

    public void setBaselineAligned(boolean z5) {
        this.f5144k = z5;
    }

    public void setBaselineAlignedChildIndex(int i6) {
        if (i6 >= 0 && i6 < getChildCount()) {
            this.f5145l = i6;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f5154u) {
            return;
        }
        this.f5154u = drawable;
        boolean z5 = false;
        if (drawable != null) {
            this.f5155v = drawable.getIntrinsicWidth();
            this.f5156w = drawable.getIntrinsicHeight();
        } else {
            this.f5155v = 0;
            this.f5156w = 0;
        }
        if (drawable == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        requestLayout();
    }

    public void setDividerPadding(int i6) {
        this.f5158y = i6;
    }

    public void setGravity(int i6) {
        if (this.f5148o != i6) {
            if ((8388615 & i6) == 0) {
                i6 |= 8388611;
            }
            if ((i6 & 112) == 0) {
                i6 |= 48;
            }
            this.f5148o = i6;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i6) {
        int i7 = i6 & 8388615;
        int i8 = this.f5148o;
        if ((8388615 & i8) != i7) {
            this.f5148o = i7 | ((-8388616) & i8);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z5) {
        this.f5151r = z5;
    }

    public void setOrientation(int i6) {
        if (this.f5147n != i6) {
            this.f5147n = i6;
            requestLayout();
        }
    }

    public void setShowDividers(int i6) {
        if (i6 != this.f5157x) {
            requestLayout();
        }
        this.f5157x = i6;
    }

    public void setVerticalGravity(int i6) {
        int i7 = i6 & 112;
        int i8 = this.f5148o;
        if ((i8 & 112) != i7) {
            this.f5148o = i7 | (i8 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f6) {
        this.f5150q = Math.max(0.0f, f6);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f5144k = true;
        this.f5145l = -1;
        this.f5146m = 0;
        this.f5148o = 8388659;
        int[] iArr = AbstractC1735a.f21340o;
        e E5 = e.E(context, attributeSet, iArr, i6);
        S.o(this, context, iArr, attributeSet, (TypedArray) E5.f21498m, i6);
        TypedArray typedArray = (TypedArray) E5.f21498m;
        int i7 = typedArray.getInt(1, -1);
        if (i7 >= 0) {
            setOrientation(i7);
        }
        int i8 = typedArray.getInt(0, -1);
        if (i8 >= 0) {
            setGravity(i8);
        }
        boolean z5 = typedArray.getBoolean(2, true);
        if (!z5) {
            setBaselineAligned(z5);
        }
        this.f5150q = typedArray.getFloat(4, -1.0f);
        this.f5145l = typedArray.getInt(3, -1);
        this.f5151r = typedArray.getBoolean(7, false);
        setDividerDrawable(E5.t(5));
        this.f5157x = typedArray.getInt(8, 0);
        this.f5158y = typedArray.getDimensionPixelSize(6, 0);
        E5.G();
    }
}
