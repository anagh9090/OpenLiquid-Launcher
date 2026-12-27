package androidx.appcompat.widget;

import O.S;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.renderscript.R;
import f.AbstractC1735a;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* renamed from: k, reason: collision with root package name */
    public boolean f5133k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f5134l;

    /* renamed from: m, reason: collision with root package name */
    public int f5135m;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5135m = -1;
        int[] iArr = AbstractC1735a.f21337l;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        S.o(this, context, iArr, attributeSet, obtainStyledAttributes, 0);
        this.f5133k = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f5133k);
        }
    }

    private void setStacked(boolean z5) {
        int i6;
        int i7;
        if (this.f5134l != z5) {
            if (!z5 || this.f5133k) {
                this.f5134l = z5;
                setOrientation(z5 ? 1 : 0);
                if (z5) {
                    i6 = 8388613;
                } else {
                    i6 = 80;
                }
                setGravity(i6);
                View findViewById = findViewById(R.id.spacer);
                if (findViewById != null) {
                    if (z5) {
                        i7 = 8;
                    } else {
                        i7 = 4;
                    }
                    findViewById.setVisibility(i7);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        boolean z5;
        int i9;
        int size = View.MeasureSpec.getSize(i6);
        int i10 = 0;
        if (this.f5133k) {
            if (size > this.f5135m && this.f5134l) {
                setStacked(false);
            }
            this.f5135m = size;
        }
        if (!this.f5134l && View.MeasureSpec.getMode(i6) == 1073741824) {
            i8 = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z5 = true;
        } else {
            i8 = i6;
            z5 = false;
        }
        super.onMeasure(i8, i7);
        if (this.f5133k && !this.f5134l && (getMeasuredWidthAndState() & (-16777216)) == 16777216) {
            setStacked(true);
            z5 = true;
        }
        if (z5) {
            super.onMeasure(i6, i7);
        }
        int childCount = getChildCount();
        int i11 = 0;
        while (true) {
            i9 = -1;
            if (i11 < childCount) {
                if (getChildAt(i11).getVisibility() == 0) {
                    break;
                } else {
                    i11++;
                }
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 >= 0) {
            View childAt = getChildAt(i11);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (this.f5134l) {
                int i12 = i11 + 1;
                int childCount2 = getChildCount();
                while (true) {
                    if (i12 >= childCount2) {
                        break;
                    }
                    if (getChildAt(i12).getVisibility() == 0) {
                        i9 = i12;
                        break;
                    }
                    i12++;
                }
                if (i9 >= 0) {
                    i10 = getChildAt(i9).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f)) + measuredHeight;
                } else {
                    i10 = measuredHeight;
                }
            } else {
                i10 = getPaddingBottom() + measuredHeight;
            }
        }
        WeakHashMap weakHashMap = S.f2213a;
        if (getMinimumHeight() != i10) {
            setMinimumHeight(i10);
            if (i7 == 0) {
                super.onMeasure(i6, i7);
            }
        }
    }

    public void setAllowStacking(boolean z5) {
        if (this.f5133k != z5) {
            this.f5133k = z5;
            if (!z5 && this.f5134l) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
