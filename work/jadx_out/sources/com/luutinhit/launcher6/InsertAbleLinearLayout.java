package com.luutinhit.launcher6;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.annotation.Keep;
import com.luutinhit.launcher6.util.overscroll.OverScrollLayout;

@Keep
/* loaded from: classes.dex */
public class InsertAbleLinearLayout extends OverScrollLayout implements ViewGroup.OnHierarchyChangeListener, InterfaceC1564d1 {
    protected Rect mInsets;

    public InsertAbleLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInsets = new Rect();
        setOnHierarchyChangeListener(this);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1556b1;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        setLinearLayoutChildInsets(view2, this.mInsets, new Rect());
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public void setInsets(Rect rect) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            setLinearLayoutChildInsets(getChildAt(i6), rect, this.mInsets);
        }
        this.mInsets.set(rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLinearLayoutChildInsets(View view, Rect rect, Rect rect2) {
        if (view instanceof ViewStub) {
            return;
        }
        C1556b1 c1556b1 = (C1556b1) view.getLayoutParams();
        if (view instanceof InterfaceC1564d1) {
            ((InterfaceC1564d1) view).setInsets(rect);
        } else if (!c1556b1.f17832a) {
            ((LinearLayout.LayoutParams) c1556b1).topMargin = (rect.top - rect2.top) + ((LinearLayout.LayoutParams) c1556b1).topMargin;
            ((LinearLayout.LayoutParams) c1556b1).leftMargin = (rect.left - rect2.left) + ((LinearLayout.LayoutParams) c1556b1).leftMargin;
            ((LinearLayout.LayoutParams) c1556b1).rightMargin = (rect.right - rect2.right) + ((LinearLayout.LayoutParams) c1556b1).rightMargin;
            ((LinearLayout.LayoutParams) c1556b1).bottomMargin = (rect.bottom - rect2.bottom) + ((LinearLayout.LayoutParams) c1556b1).bottomMargin;
        }
        view.setLayoutParams(c1556b1);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.b1, android.widget.LinearLayout$LayoutParams] */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public C1556b1 generateDefaultLayoutParams() {
        ?? layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.f17832a = false;
        return layoutParams;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.b1, android.widget.LinearLayout$LayoutParams] */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public C1556b1 generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ?? layoutParams = new LinearLayout.LayoutParams(context, attributeSet);
        layoutParams.f17832a = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20316o);
        layoutParams.f17832a = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return layoutParams;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.b1, android.widget.LinearLayout$LayoutParams] */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public C1556b1 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ?? layoutParams2 = new LinearLayout.LayoutParams(layoutParams);
        layoutParams2.f17832a = false;
        return layoutParams2;
    }
}
