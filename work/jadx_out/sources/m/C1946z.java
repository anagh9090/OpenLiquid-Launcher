package m;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;

/* renamed from: m.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1946z extends MultiAutoCompleteTextView {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f22661n = {R.attr.popupBackground};

    /* renamed from: k, reason: collision with root package name */
    public final com.google.android.material.datepicker.c f22662k;

    /* renamed from: l, reason: collision with root package name */
    public final O f22663l;

    /* renamed from: m, reason: collision with root package name */
    public final C1896B f22664m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1946z(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.google.android.renderscript.R.attr.autoCompleteTextViewStyle);
        F0.a(context);
        E0.a(getContext(), this);
        g2.e E5 = g2.e.E(getContext(), attributeSet, f22661n, com.google.android.renderscript.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) E5.f21498m).hasValue(0)) {
            setDropDownBackgroundDrawable(E5.t(0));
        }
        E5.G();
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c(this);
        this.f22662k = cVar;
        cVar.l(attributeSet, com.google.android.renderscript.R.attr.autoCompleteTextViewStyle);
        O o5 = new O(this);
        this.f22663l = o5;
        o5.d(attributeSet, com.google.android.renderscript.R.attr.autoCompleteTextViewStyle);
        o5.b();
        C1896B c1896b = new C1896B(this);
        this.f22664m = c1896b;
        c1896b.b(attributeSet, com.google.android.renderscript.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = isFocusable();
            int inputType = getInputType();
            KeyListener a6 = c1896b.a(keyListener);
            if (a6 != keyListener) {
                super.setKeyListener(a6);
                setRawInputType(inputType);
                setFocusable(isFocusable);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.datepicker.c cVar = this.f22662k;
        if (cVar != null) {
            cVar.a();
        }
        O o5 = this.f22663l;
        if (o5 != null) {
            o5.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        com.google.android.material.datepicker.c cVar = this.f22662k;
        if (cVar != null) {
            return cVar.i();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        com.google.android.material.datepicker.c cVar = this.f22662k;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        e2.e.E(editorInfo, onCreateInputConnection, this);
        return this.f22664m.c(onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        com.google.android.material.datepicker.c cVar = this.f22662k;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        com.google.android.material.datepicker.c cVar = this.f22662k;
        if (cVar != null) {
            cVar.o(i6);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i6) {
        setDropDownBackgroundDrawable(c2.a.q(getContext(), i6));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        this.f22664m.d(z5);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f22664m.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        com.google.android.material.datepicker.c cVar = this.f22662k;
        if (cVar != null) {
            cVar.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        com.google.android.material.datepicker.c cVar = this.f22662k;
        if (cVar != null) {
            cVar.u(mode);
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        O o5 = this.f22663l;
        if (o5 != null) {
            o5.e(context, i6);
        }
    }
}
