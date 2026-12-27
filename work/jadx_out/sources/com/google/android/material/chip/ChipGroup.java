package com.google.android.material.chip;

import B2.g;
import B2.i;
import B2.j;
import I2.AbstractC0061e;
import I2.C;
import I2.C0057a;
import O.S;
import U2.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.renderscript.R;
import f5.h;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public class ChipGroup extends AbstractC0061e {

    /* renamed from: o, reason: collision with root package name */
    public int f16155o;

    /* renamed from: p, reason: collision with root package name */
    public int f16156p;

    /* renamed from: q, reason: collision with root package name */
    public i f16157q;

    /* renamed from: r, reason: collision with root package name */
    public final C0057a f16158r;

    /* renamed from: s, reason: collision with root package name */
    public final int f16159s;

    /* renamed from: t, reason: collision with root package name */
    public final j f16160t;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ChipGroup(Context context, AttributeSet attributeSet) {
        super(r11, attributeSet, R.attr.chipGroupStyle);
        Context a6 = a.a(context, attributeSet, R.attr.chipGroupStyle, R.style.Widget_MaterialComponents_ChipGroup);
        this.f1617m = false;
        TypedArray obtainStyledAttributes = a6.getTheme().obtainStyledAttributes(attributeSet, AbstractC2111a.f24013j, 0, 0);
        this.f1615k = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f1616l = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        C0057a c0057a = new C0057a();
        this.f16158r = c0057a;
        j jVar = new j(this);
        this.f16160t = jVar;
        TypedArray g = C.g(getContext(), attributeSet, AbstractC2111a.f24009d, R.attr.chipGroupStyle, R.style.Widget_MaterialComponents_ChipGroup, new int[0]);
        int dimensionPixelOffset = g.getDimensionPixelOffset(1, 0);
        setChipSpacingHorizontal(g.getDimensionPixelOffset(2, dimensionPixelOffset));
        setChipSpacingVertical(g.getDimensionPixelOffset(3, dimensionPixelOffset));
        setSingleLine(g.getBoolean(5, false));
        setSingleSelection(g.getBoolean(6, false));
        setSelectionRequired(g.getBoolean(4, false));
        this.f16159s = g.getResourceId(0, -1);
        g.recycle();
        c0057a.f1561o = new h(2, this);
        super.setOnHierarchyChangeListener(jVar);
        WeakHashMap weakHashMap = S.f2213a;
        setImportantForAccessibility(1);
    }

    private int getChipCount() {
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if (getChildAt(i7) instanceof Chip) {
                i6++;
            }
        }
        return i6;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (super.checkLayoutParams(layoutParams) && (layoutParams instanceof g)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        return this.f16158r.c();
    }

    public List<Integer> getCheckedChipIds() {
        return this.f16158r.b(this);
    }

    public int getChipSpacingHorizontal() {
        return this.f16155o;
    }

    public int getChipSpacingVertical() {
        return this.f16156p;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i6 = this.f16159s;
        if (i6 != -1) {
            C0057a c0057a = this.f16158r;
            I2.h hVar = (I2.h) ((HashMap) c0057a.f1559m).get(Integer.valueOf(i6));
            if (hVar != null && c0057a.a(hVar)) {
                c0057a.d();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i6;
        int i7;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f1617m) {
            i6 = getChipCount();
        } else {
            i6 = -1;
        }
        int rowCount = getRowCount();
        if (this.f16158r.f1557k) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) I0.j.i(rowCount, i6, i7).f1536l);
    }

    public void setChipSpacing(int i6) {
        setChipSpacingHorizontal(i6);
        setChipSpacingVertical(i6);
    }

    public void setChipSpacingHorizontal(int i6) {
        if (this.f16155o != i6) {
            this.f16155o = i6;
            setItemSpacing(i6);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i6) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i6));
    }

    public void setChipSpacingResource(int i6) {
        setChipSpacing(getResources().getDimensionPixelOffset(i6));
    }

    public void setChipSpacingVertical(int i6) {
        if (this.f16156p != i6) {
            this.f16156p = i6;
            setLineSpacing(i6);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i6) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i6));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i6) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(B2.h hVar) {
        if (hVar == null) {
            setOnCheckedStateChangeListener(null);
        } else {
            setOnCheckedStateChangeListener(new I0.j(2, this));
        }
    }

    public void setOnCheckedStateChangeListener(i iVar) {
        this.f16157q = iVar;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f16160t.f532k = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z5) {
        this.f16158r.f1558l = z5;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i6) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i6) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Override // I2.AbstractC0061e
    public void setSingleLine(boolean z5) {
        super.setSingleLine(z5);
    }

    public void setSingleSelection(boolean z5) {
        C0057a c0057a = this.f16158r;
        if (c0057a.f1557k != z5) {
            c0057a.f1557k = z5;
            boolean isEmpty = ((HashSet) c0057a.f1560n).isEmpty();
            Iterator it = ((HashMap) c0057a.f1559m).values().iterator();
            while (it.hasNext()) {
                c0057a.e((I2.h) it.next(), false);
            }
            if (isEmpty) {
                return;
            }
            c0057a.d();
        }
    }

    public void setSingleLine(int i6) {
        setSingleLine(getResources().getBoolean(i6));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public void setSingleSelection(int i6) {
        setSingleSelection(getResources().getBoolean(i6));
    }
}
