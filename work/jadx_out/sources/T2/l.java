package T2;

import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public final class l extends A {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p f3236o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f3236o = pVar;
    }

    @Override // T2.A, O.C0069b
    public final void f(View view, P.g gVar) {
        boolean e;
        super.f(view, gVar);
        if (!p.h(this.f3236o.f3255a.getEditText())) {
            gVar.i(Spinner.class.getName());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            e = gVar.f2382a.isShowingHintText();
        } else {
            e = gVar.e(4);
        }
        if (e) {
            gVar.l(null);
        }
    }

    @Override // O.C0069b
    public final void h(View view, AccessibilityEvent accessibilityEvent) {
        super.h(view, accessibilityEvent);
        p pVar = this.f3236o;
        EditText editText = pVar.f3255a.getEditText();
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (accessibilityEvent.getEventType() == 1 && pVar.f3252q.isEnabled() && !p.h(pVar.f3255a.getEditText())) {
                p.d(pVar, autoCompleteTextView);
                pVar.f3247l = true;
                pVar.f3249n = System.currentTimeMillis();
                return;
            }
            return;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }
}
