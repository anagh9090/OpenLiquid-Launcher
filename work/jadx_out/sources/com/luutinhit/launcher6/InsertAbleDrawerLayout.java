package com.luutinhit.launcher6;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.Keep;
import androidx.drawerlayout.widget.DrawerLayout;

@Keep
/* loaded from: classes.dex */
public class InsertAbleDrawerLayout extends DrawerLayout implements ViewGroup.OnHierarchyChangeListener, InterfaceC1564d1 {
    protected Rect mInsets;

    public InsertAbleDrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInsets = new Rect();
        setOnHierarchyChangeListener(this);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof Z0;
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
        Z0 z02 = (Z0) view.getLayoutParams();
        if (view instanceof InterfaceC1564d1) {
            ((InterfaceC1564d1) view).setInsets(rect);
        } else if (!z02.e) {
            ((ViewGroup.MarginLayoutParams) z02).topMargin = (rect.top - rect2.top) + ((ViewGroup.MarginLayoutParams) z02).topMargin;
            ((ViewGroup.MarginLayoutParams) z02).leftMargin = (rect.left - rect2.left) + ((ViewGroup.MarginLayoutParams) z02).leftMargin;
            ((ViewGroup.MarginLayoutParams) z02).rightMargin = (rect.right - rect2.right) + ((ViewGroup.MarginLayoutParams) z02).rightMargin;
            ((ViewGroup.MarginLayoutParams) z02).bottomMargin = (rect.bottom - rect2.bottom) + ((ViewGroup.MarginLayoutParams) z02).bottomMargin;
        }
        view.setLayoutParams(z02);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public void setInsets(Rect rect) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            setFrameLayoutChildInsets(getChildAt(i6), rect, this.mInsets);
        }
        this.mInsets.set(rect);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.drawerlayout.widget.e, com.luutinhit.launcher6.Z0] */
    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup
    public Z0 generateDefaultLayoutParams() {
        ?? eVar = new androidx.drawerlayout.widget.e(-2, -2);
        eVar.e = false;
        return eVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.drawerlayout.widget.e, com.luutinhit.launcher6.Z0] */
    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup
    public Z0 generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ?? eVar = new androidx.drawerlayout.widget.e(context, attributeSet);
        eVar.e = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20316o);
        eVar.e = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return eVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.drawerlayout.widget.e, com.luutinhit.launcher6.Z0] */
    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup
    public Z0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ?? eVar = new androidx.drawerlayout.widget.e(layoutParams);
        eVar.e = false;
        return eVar;
    }
}
