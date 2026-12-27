package com.luutinhit.launcher6;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.Keep;
import androidx.constraintlayout.motion.widget.MotionLayout;

@Keep
/* loaded from: classes.dex */
public class InsertAbleMotionLayout extends MotionLayout implements ViewGroup.OnHierarchyChangeListener, InterfaceC1564d1 {
    protected Rect mInsets;

    public InsertAbleMotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInsets = new Rect();
        setOnHierarchyChangeListener(this);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1560c1;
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
        C1560c1 c1560c1 = (C1560c1) view.getLayoutParams();
        if (view instanceof InterfaceC1564d1) {
            ((InterfaceC1564d1) view).setInsets(rect);
        } else if (!c1560c1.f17846q0) {
            ((ViewGroup.MarginLayoutParams) c1560c1).topMargin = (rect.top - rect2.top) + ((ViewGroup.MarginLayoutParams) c1560c1).topMargin;
            ((ViewGroup.MarginLayoutParams) c1560c1).leftMargin = (rect.left - rect2.left) + ((ViewGroup.MarginLayoutParams) c1560c1).leftMargin;
            ((ViewGroup.MarginLayoutParams) c1560c1).rightMargin = (rect.right - rect2.right) + ((ViewGroup.MarginLayoutParams) c1560c1).rightMargin;
            ((ViewGroup.MarginLayoutParams) c1560c1).bottomMargin = (rect.bottom - rect2.bottom) + ((ViewGroup.MarginLayoutParams) c1560c1).bottomMargin;
        }
        view.setLayoutParams(c1560c1);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public void setInsets(Rect rect) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            setFrameLayoutChildInsets(getChildAt(i6), rect, this.mInsets);
        }
        this.mInsets.set(rect);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.constraintlayout.widget.d, com.luutinhit.launcher6.c1] */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public C1560c1 generateDefaultLayoutParams() {
        ?? dVar = new androidx.constraintlayout.widget.d(-2, -2);
        dVar.f17846q0 = false;
        return dVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.constraintlayout.widget.d, com.luutinhit.launcher6.c1] */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public C1560c1 generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ?? dVar = new androidx.constraintlayout.widget.d(context, attributeSet);
        dVar.f17846q0 = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20316o);
        dVar.f17846q0 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return dVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.constraintlayout.widget.d, com.luutinhit.launcher6.c1] */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public C1560c1 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ?? dVar = new androidx.constraintlayout.widget.d(layoutParams);
        dVar.f17846q0 = false;
        return dVar;
    }
}
