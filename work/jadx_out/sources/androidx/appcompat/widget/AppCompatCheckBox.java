package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import com.google.android.gms.ads.internal.util.D;
import com.google.android.renderscript.R;
import m.C1945y;
import m.E0;
import m.F0;
import m.O;

/* loaded from: classes.dex */
public class AppCompatCheckBox extends CheckBox {

    /* renamed from: k, reason: collision with root package name */
    public final D f5117k;

    /* renamed from: l, reason: collision with root package name */
    public final com.google.android.material.datepicker.c f5118l;

    /* renamed from: m, reason: collision with root package name */
    public final O f5119m;

    /* renamed from: n, reason: collision with root package name */
    public C1945y f5120n;

    public AppCompatCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    private C1945y getEmojiTextViewHelper() {
        if (this.f5120n == null) {
            this.f5120n = new C1945y(this);
        }
        return this.f5120n;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.datepicker.c cVar = this.f5118l;
        if (cVar != null) {
            cVar.a();
        }
        O o5 = this.f5119m;
        if (o5 != null) {
            o5.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        D d6 = this.f5117k;
        if (d6 != null) {
            d6.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        com.google.android.material.datepicker.c cVar = this.f5118l;
        if (cVar != null) {
            return cVar.i();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        com.google.android.material.datepicker.c cVar = this.f5118l;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        D d6 = this.f5117k;
        if (d6 != null) {
            return (ColorStateList) d6.e;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        D d6 = this.f5117k;
        if (d6 != null) {
            return (PorterDuff.Mode) d6.f6963f;
        }
        return null;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().c(z5);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        com.google.android.material.datepicker.c cVar = this.f5118l;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        com.google.android.material.datepicker.c cVar = this.f5118l;
        if (cVar != null) {
            cVar.o(i6);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        D d6 = this.f5117k;
        if (d6 != null) {
            if (d6.f6961c) {
                d6.f6961c = false;
            } else {
                d6.f6961c = true;
                d6.a();
            }
        }
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().d(z5);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        com.google.android.material.datepicker.c cVar = this.f5118l;
        if (cVar != null) {
            cVar.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        com.google.android.material.datepicker.c cVar = this.f5118l;
        if (cVar != null) {
            cVar.u(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        D d6 = this.f5117k;
        if (d6 != null) {
            d6.e = colorStateList;
            d6.f6959a = true;
            d6.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        D d6 = this.f5117k;
        if (d6 != null) {
            d6.f6963f = mode;
            d6.f6960b = true;
            d6.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        F0.a(context);
        E0.a(getContext(), this);
        D d6 = new D(this);
        this.f5117k = d6;
        d6.d(attributeSet, i6);
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c(this);
        this.f5118l = cVar;
        cVar.l(attributeSet, i6);
        O o5 = new O(this);
        this.f5119m = o5;
        o5.d(attributeSet, i6);
        getEmojiTextViewHelper().b(attributeSet, i6);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i6) {
        setButtonDrawable(c2.a.q(getContext(), i6));
    }
}
