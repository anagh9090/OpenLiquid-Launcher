package T2;

import android.text.Editable;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class k extends I2.B {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3234k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ q f3235l;

    public /* synthetic */ k(q qVar, int i6) {
        this.f3234k = i6;
        this.f3235l = qVar;
    }

    @Override // I2.B, android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        switch (this.f3234k) {
            case 0:
                p pVar = (p) this.f3235l;
                EditText editText = pVar.f3255a.getEditText();
                if (editText instanceof AutoCompleteTextView) {
                    AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
                    if (pVar.f3252q.isTouchExplorationEnabled() && p.h(autoCompleteTextView) && !pVar.f3257c.hasFocus()) {
                        autoCompleteTextView.dismissDropDown();
                    }
                    autoCompleteTextView.post(new A1.d(this, autoCompleteTextView, 16, false));
                    return;
                }
                throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            default:
                return;
        }
    }

    @Override // I2.B, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        switch (this.f3234k) {
            case 1:
                ((x) this.f3235l).f3257c.setChecked(!x.d(r1));
                return;
            default:
                return;
        }
    }
}
