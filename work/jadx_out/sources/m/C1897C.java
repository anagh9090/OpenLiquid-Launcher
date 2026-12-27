package m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.google.android.renderscript.R;

/* renamed from: m.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1897C extends RadioButton {

    /* renamed from: k, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.D f22345k;

    /* renamed from: l, reason: collision with root package name */
    public final com.google.android.material.datepicker.c f22346l;

    /* renamed from: m, reason: collision with root package name */
    public final O f22347m;

    /* renamed from: n, reason: collision with root package name */
    public C1945y f22348n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1897C(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        F0.a(context);
        E0.a(getContext(), this);
        com.google.android.gms.ads.internal.util.D d6 = new com.google.android.gms.ads.internal.util.D(this);
        this.f22345k = d6;
        d6.d(attributeSet, R.attr.radioButtonStyle);
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c(this);
        this.f22346l = cVar;
        cVar.l(attributeSet, R.attr.radioButtonStyle);
        O o5 = new O(this);
        this.f22347m = o5;
        o5.d(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.radioButtonStyle);
    }

    private C1945y getEmojiTextViewHelper() {
        if (this.f22348n == null) {
            this.f22348n = new C1945y(this);
        }
        return this.f22348n;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.datepicker.c cVar = this.f22346l;
        if (cVar != null) {
            cVar.a();
        }
        O o5 = this.f22347m;
        if (o5 != null) {
            o5.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        com.google.android.gms.ads.internal.util.D d6 = this.f22345k;
        if (d6 != null) {
            d6.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        com.google.android.material.datepicker.c cVar = this.f22346l;
        if (cVar != null) {
            return cVar.i();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        com.google.android.material.datepicker.c cVar = this.f22346l;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        com.google.android.gms.ads.internal.util.D d6 = this.f22345k;
        if (d6 != null) {
            return (ColorStateList) d6.e;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        com.google.android.gms.ads.internal.util.D d6 = this.f22345k;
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
        com.google.android.material.datepicker.c cVar = this.f22346l;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        com.google.android.material.datepicker.c cVar = this.f22346l;
        if (cVar != null) {
            cVar.o(i6);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        com.google.android.gms.ads.internal.util.D d6 = this.f22345k;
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
        com.google.android.material.datepicker.c cVar = this.f22346l;
        if (cVar != null) {
            cVar.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        com.google.android.material.datepicker.c cVar = this.f22346l;
        if (cVar != null) {
            cVar.u(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        com.google.android.gms.ads.internal.util.D d6 = this.f22345k;
        if (d6 != null) {
            d6.e = colorStateList;
            d6.f6959a = true;
            d6.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        com.google.android.gms.ads.internal.util.D d6 = this.f22345k;
        if (d6 != null) {
            d6.f6963f = mode;
            d6.f6960b = true;
            d6.a();
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i6) {
        setButtonDrawable(c2.a.q(getContext(), i6));
    }
}
