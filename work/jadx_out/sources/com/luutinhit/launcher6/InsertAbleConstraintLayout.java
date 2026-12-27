package com.luutinhit.launcher6;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.Keep;
import androidx.constraintlayout.widget.ConstraintLayout;

@Keep
/* loaded from: classes.dex */
public class InsertAbleConstraintLayout extends ConstraintLayout implements ViewGroup.OnHierarchyChangeListener, InterfaceC1564d1 {
    protected Rect mInsets;

    public InsertAbleConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInsets = new Rect();
        setOnHierarchyChangeListener(this);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof Y0;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        setFrameLayoutChildInsets(view2, this.mInsets, new Rect());
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setFrameLayoutChildInsets(View view, Rect rect, Rect rect2) {
        if (view instanceof ViewStub) {
            return;
        }
        Y0 y02 = (Y0) view.getLayoutParams();
        if (view instanceof InterfaceC1564d1) {
            ((InterfaceC1564d1) view).setInsets(rect);
        } else if (!y02.f17535q0) {
            ((ViewGroup.MarginLayoutParams) y02).topMargin = (rect.top - rect2.top) + ((ViewGroup.MarginLayoutParams) y02).topMargin;
            ((ViewGroup.MarginLayoutParams) y02).leftMargin = (rect.left - rect2.left) + ((ViewGroup.MarginLayoutParams) y02).leftMargin;
            ((ViewGroup.MarginLayoutParams) y02).rightMargin = (rect.right - rect2.right) + ((ViewGroup.MarginLayoutParams) y02).rightMargin;
            ((ViewGroup.MarginLayoutParams) y02).bottomMargin = (rect.bottom - rect2.bottom) + ((ViewGroup.MarginLayoutParams) y02).bottomMargin;
        }
        view.setLayoutParams(y02);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public void setInsets(Rect rect) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            setFrameLayoutChildInsets(getChildAt(i6), rect, this.mInsets);
        }
        this.mInsets.set(rect);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.constraintlayout.widget.d, com.luutinhit.launcher6.Y0] */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public Y0 generateDefaultLayoutParams() {
        ?? dVar = new androidx.constraintlayout.widget.d(-2, -2);
        dVar.f17535q0 = false;
        return dVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.constraintlayout.widget.d, com.luutinhit.launcher6.Y0] */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public Y0 generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ?? dVar = new androidx.constraintlayout.widget.d(context, attributeSet);
        dVar.f17535q0 = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20316o);
        dVar.f17535q0 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return dVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.constraintlayout.widget.d, com.luutinhit.launcher6.Y0] */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public Y0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ?? dVar = new androidx.constraintlayout.widget.d(layoutParams);
        dVar.f17535q0 = false;
        return dVar;
    }
}
