package com.google.android.material.textview;

import U2.a;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import e2.e;
import m.P;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public class MaterialTextView extends P {
    public MaterialTextView(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.textViewStyle, 0), attributeSet, R.attr.textViewStyle);
        Context context2 = getContext();
        TypedValue K5 = e.K(context2, com.google.android.renderscript.R.attr.textAppearanceLineHeightEnabled);
        if (K5 != null && K5.type == 18 && K5.data == 0) {
            return;
        }
        Resources.Theme theme = context2.getTheme();
        int[] iArr = AbstractC2111a.f24025v;
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
        int h6 = h(context2, obtainStyledAttributes, 1, 2);
        obtainStyledAttributes.recycle();
        if (h6 == -1) {
            TypedArray obtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
            int resourceId = obtainStyledAttributes2.getResourceId(0, -1);
            obtainStyledAttributes2.recycle();
            if (resourceId != -1) {
                TypedArray obtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, AbstractC2111a.f24024u);
                int h7 = h(getContext(), obtainStyledAttributes3, 1, 2);
                obtainStyledAttributes3.recycle();
                if (h7 >= 0) {
                    setLineHeight(h7);
                }
            }
        }
    }

    public static int h(Context context, TypedArray typedArray, int... iArr) {
        int i6 = -1;
        for (int i7 = 0; i7 < iArr.length && i6 < 0; i7++) {
            int i8 = iArr[i7];
            TypedValue typedValue = new TypedValue();
            if (typedArray.getValue(i8, typedValue) && typedValue.type == 2) {
                TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, -1);
                obtainStyledAttributes.recycle();
                i6 = dimensionPixelSize;
            } else {
                i6 = typedArray.getDimensionPixelSize(i8, -1);
            }
        }
        return i6;
    }

    @Override // m.P, android.widget.TextView
    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        TypedValue K5 = e.K(context, com.google.android.renderscript.R.attr.textAppearanceLineHeightEnabled);
        if (K5 != null && K5.type == 18 && K5.data == 0) {
            return;
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(i6, AbstractC2111a.f24024u);
        int h6 = h(getContext(), obtainStyledAttributes, 1, 2);
        obtainStyledAttributes.recycle();
        if (h6 >= 0) {
            setLineHeight(h6);
        }
    }
}
