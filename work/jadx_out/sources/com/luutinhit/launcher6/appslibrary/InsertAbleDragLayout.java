package com.luutinhit.launcher6.appslibrary;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import com.luutinhit.launcher6.InterfaceC1564d1;

@Keep
/* loaded from: classes.dex */
public class InsertAbleDragLayout extends s implements ViewGroup.OnHierarchyChangeListener, InterfaceC1564d1 {
    protected Rect mInsets;

    public InsertAbleDragLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInsets = new Rect();
        setOnHierarchyChangeListener(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof v;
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
        v vVar = (v) view.getLayoutParams();
        if (view instanceof InterfaceC1564d1) {
            ((InterfaceC1564d1) view).setInsets(rect);
        } else if (!vVar.f17758a) {
            ((FrameLayout.LayoutParams) vVar).topMargin = (rect.top - rect2.top) + ((FrameLayout.LayoutParams) vVar).topMargin;
            ((FrameLayout.LayoutParams) vVar).leftMargin = (rect.left - rect2.left) + ((FrameLayout.LayoutParams) vVar).leftMargin;
            ((FrameLayout.LayoutParams) vVar).rightMargin = (rect.right - rect2.right) + ((FrameLayout.LayoutParams) vVar).rightMargin;
            ((FrameLayout.LayoutParams) vVar).bottomMargin = (rect.bottom - rect2.bottom) + ((FrameLayout.LayoutParams) vVar).bottomMargin;
        }
        view.setLayoutParams(vVar);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public void setInsets(Rect rect) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            setFrameLayoutChildInsets(getChildAt(i6), rect, this.mInsets);
        }
        this.mInsets.set(rect);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.appslibrary.v, android.widget.FrameLayout$LayoutParams] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public v generateDefaultLayoutParams() {
        ?? layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.f17758a = false;
        return layoutParams;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.appslibrary.v, android.widget.FrameLayout$LayoutParams] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public v generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ?? layoutParams = new FrameLayout.LayoutParams(context, attributeSet);
        layoutParams.f17758a = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20316o);
        layoutParams.f17758a = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return layoutParams;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.appslibrary.v, android.widget.FrameLayout$LayoutParams] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public v generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ?? layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.f17758a = false;
        return layoutParams2;
    }
}
