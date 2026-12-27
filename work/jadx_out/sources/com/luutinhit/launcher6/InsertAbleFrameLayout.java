package com.luutinhit.launcher6;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.annotation.Keep;

@Keep
/* loaded from: classes.dex */
public class InsertAbleFrameLayout extends FrameLayout implements ViewGroup.OnHierarchyChangeListener, InterfaceC1564d1 {
    private static final Rect ZERO_INSETS = new Rect();
    protected Rect mInsets;
    private boolean mInsetsInitialized;

    public InsertAbleFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInsets = new Rect();
        this.mInsetsInitialized = false;
        setOnHierarchyChangeListener(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1552a1;
    }

    public void onChildViewAdded(View view, View view2) {
        setFrameLayoutChildInsets(view2, this.mInsets, ZERO_INSETS);
    }

    public void onChildViewRemoved(View view, View view2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setFrameLayoutChildInsets(View view, Rect rect, Rect rect2) {
        if (view instanceof ViewStub) {
            return;
        }
        C1552a1 c1552a1 = (C1552a1) view.getLayoutParams();
        if (view instanceof InterfaceC1564d1) {
            ((InterfaceC1564d1) view).setInsets(rect);
            view.setLayoutParams(c1552a1);
            return;
        }
        if (!c1552a1.f17549a) {
            int i6 = rect.top - rect2.top;
            int i7 = rect.left - rect2.left;
            int i8 = rect.right - rect2.right;
            int i9 = rect.bottom - rect2.bottom;
            if (i6 != 0 || i7 != 0 || i8 != 0 || i9 != 0) {
                ((FrameLayout.LayoutParams) c1552a1).topMargin += i6;
                ((FrameLayout.LayoutParams) c1552a1).leftMargin += i7;
                ((FrameLayout.LayoutParams) c1552a1).rightMargin += i8;
                ((FrameLayout.LayoutParams) c1552a1).bottomMargin += i9;
                view.setLayoutParams(c1552a1);
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public void setInsets(Rect rect) {
        if (this.mInsetsInitialized && this.mInsets.equals(rect)) {
            return;
        }
        this.mInsetsInitialized = true;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            setFrameLayoutChildInsets(getChildAt(i6), rect, this.mInsets);
        }
        this.mInsets.set(rect);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public C1552a1 generateDefaultLayoutParams() {
        return new C1552a1(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public C1552a1 generateLayoutParams(AttributeSet attributeSet) {
        return new C1552a1(getContext(), attributeSet);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public C1552a1 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1552a1(layoutParams);
    }
}
