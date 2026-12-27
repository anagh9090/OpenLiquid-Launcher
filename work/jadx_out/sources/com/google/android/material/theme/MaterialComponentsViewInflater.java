package com.google.android.material.theme;

import I2.C;
import T2.v;
import U2.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.app.x;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.google.android.renderscript.R;
import e5.b;
import m.C1897C;
import m.C1942v;
import m.P;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public class MaterialComponentsViewInflater extends x {
    @Override // androidx.appcompat.app.x
    public final C1942v a(Context context, AttributeSet attributeSet) {
        return new v(context, attributeSet);
    }

    @Override // androidx.appcompat.app.x
    public final AppCompatButton b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.CompoundButton, android.view.View, A2.a, androidx.appcompat.widget.AppCompatCheckBox] */
    @Override // androidx.appcompat.app.x
    public final AppCompatCheckBox c(Context context, AttributeSet attributeSet) {
        ?? appCompatCheckBox = new AppCompatCheckBox(a.a(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, R.attr.checkboxStyle);
        Context context2 = appCompatCheckBox.getContext();
        TypedArray g = C.g(context2, attributeSet, AbstractC2111a.f24020q, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        if (g.hasValue(0)) {
            appCompatCheckBox.setButtonTintList(b.v(context2, g, 0));
        }
        appCompatCheckBox.f94p = g.getBoolean(2, false);
        appCompatCheckBox.f95q = g.getBoolean(1, true);
        g.recycle();
        return appCompatCheckBox;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [m.C, android.widget.CompoundButton, android.view.View, L2.a] */
    @Override // androidx.appcompat.app.x
    public final C1897C d(Context context, AttributeSet attributeSet) {
        ?? c1897c = new C1897C(a.a(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = c1897c.getContext();
        TypedArray g = C.g(context2, attributeSet, AbstractC2111a.f24022s, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (g.hasValue(0)) {
            c1897c.setButtonTintList(b.v(context2, g, 0));
        }
        c1897c.f2057p = g.getBoolean(1, false);
        g.recycle();
        return c1897c;
    }

    @Override // androidx.appcompat.app.x
    public final P e(Context context, AttributeSet attributeSet) {
        return new MaterialTextView(context, attributeSet);
    }
}
