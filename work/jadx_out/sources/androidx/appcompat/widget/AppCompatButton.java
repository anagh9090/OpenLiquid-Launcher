package androidx.appcompat.widget;

import R.l;
import T4.C0128i;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.bumptech.glide.d;
import com.google.android.renderscript.R;
import m.C1945y;
import m.E0;
import m.F0;
import m.O;
import m.U;

/* loaded from: classes.dex */
public class AppCompatButton extends Button implements R.b, l {

    /* renamed from: k, reason: collision with root package name */
    public final com.google.android.material.datepicker.c f5114k;

    /* renamed from: l, reason: collision with root package name */
    public final O f5115l;

    /* renamed from: m, reason: collision with root package name */
    public C1945y f5116m;

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    private C1945y getEmojiTextViewHelper() {
        if (this.f5116m == null) {
            this.f5116m = new C1945y(this);
        }
        return this.f5116m;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.datepicker.c cVar = this.f5114k;
        if (cVar != null) {
            cVar.a();
        }
        O o5 = this.f5115l;
        if (o5 != null) {
            o5.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (R.b.e) {
            return super.getAutoSizeMaxTextSize();
        }
        O o5 = this.f5115l;
        if (o5 != null) {
            return Math.round(o5.f22435i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (R.b.e) {
            return super.getAutoSizeMinTextSize();
        }
        O o5 = this.f5115l;
        if (o5 != null) {
            return Math.round(o5.f22435i.f22471d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (R.b.e) {
            return super.getAutoSizeStepGranularity();
        }
        O o5 = this.f5115l;
        if (o5 != null) {
            return Math.round(o5.f22435i.f22470c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (R.b.e) {
            return super.getAutoSizeTextAvailableSizes();
        }
        O o5 = this.f5115l;
        if (o5 != null) {
            return o5.f22435i.f22472f;
        }
        return new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (R.b.e) {
            if (super.getAutoSizeTextType() != 1) {
                return 0;
            }
            return 1;
        }
        O o5 = this.f5115l;
        if (o5 == null) {
            return 0;
        }
        return o5.f22435i.f22468a;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return d.i0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        com.google.android.material.datepicker.c cVar = this.f5114k;
        if (cVar != null) {
            return cVar.i();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        com.google.android.material.datepicker.c cVar = this.f5114k;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        C0128i c0128i = this.f5115l.f22434h;
        if (c0128i != null) {
            return (ColorStateList) c0128i.f3415c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        C0128i c0128i = this.f5115l.f22434h;
        if (c0128i != null) {
            return (PorterDuff.Mode) c0128i.f3416d;
        }
        return null;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        O o5 = this.f5115l;
        if (o5 != null && !R.b.e) {
            o5.f22435i.a();
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        O o5 = this.f5115l;
        if (o5 != null && !R.b.e) {
            U u4 = o5.f22435i;
            if (u4.f()) {
                u4.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().c(z5);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i6, int i7, int i8, int i9) {
        if (R.b.e) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
            return;
        }
        O o5 = this.f5115l;
        if (o5 != null) {
            o5.g(i6, i7, i8, i9);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i6) {
        if (R.b.e) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
            return;
        }
        O o5 = this.f5115l;
        if (o5 != null) {
            o5.h(iArr, i6);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i6) {
        if (R.b.e) {
            super.setAutoSizeTextTypeWithDefaults(i6);
            return;
        }
        O o5 = this.f5115l;
        if (o5 != null) {
            o5.i(i6);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        com.google.android.material.datepicker.c cVar = this.f5114k;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        com.google.android.material.datepicker.c cVar = this.f5114k;
        if (cVar != null) {
            cVar.o(i6);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(d.j0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().d(z5);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z5) {
        O o5 = this.f5115l;
        if (o5 != null) {
            o5.f22429a.setAllCaps(z5);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        com.google.android.material.datepicker.c cVar = this.f5114k;
        if (cVar != null) {
            cVar.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        com.google.android.material.datepicker.c cVar = this.f5114k;
        if (cVar != null) {
            cVar.u(mode);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, T4.i] */
    @Override // R.l
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        boolean z5;
        O o5 = this.f5115l;
        if (o5.f22434h == null) {
            o5.f22434h = new Object();
        }
        C0128i c0128i = o5.f22434h;
        c0128i.f3415c = colorStateList;
        if (colorStateList != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0128i.f3414b = z5;
        o5.f22430b = c0128i;
        o5.f22431c = c0128i;
        o5.f22432d = c0128i;
        o5.e = c0128i;
        o5.f22433f = c0128i;
        o5.g = c0128i;
        o5.b();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, T4.i] */
    @Override // R.l
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        boolean z5;
        O o5 = this.f5115l;
        if (o5.f22434h == null) {
            o5.f22434h = new Object();
        }
        C0128i c0128i = o5.f22434h;
        c0128i.f3416d = mode;
        if (mode != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0128i.f3413a = z5;
        o5.f22430b = c0128i;
        o5.f22431c = c0128i;
        o5.f22432d = c0128i;
        o5.e = c0128i;
        o5.f22433f = c0128i;
        o5.g = c0128i;
        o5.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        O o5 = this.f5115l;
        if (o5 != null) {
            o5.e(context, i6);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i6, float f6) {
        boolean z5 = R.b.e;
        if (z5) {
            super.setTextSize(i6, f6);
            return;
        }
        O o5 = this.f5115l;
        if (o5 != null && !z5) {
            U u4 = o5.f22435i;
            if (!u4.f()) {
                u4.g(i6, f6);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatButton(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        F0.a(context);
        E0.a(getContext(), this);
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c(this);
        this.f5114k = cVar;
        cVar.l(attributeSet, i6);
        O o5 = new O(this);
        this.f5115l = o5;
        o5.d(attributeSet, i6);
        o5.b();
        getEmojiTextViewHelper().b(attributeSet, i6);
    }
}
