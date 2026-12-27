package T2;

import O.S;
import android.graphics.drawable.Drawable;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;

/* renamed from: T2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0119b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3219a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f3220b;

    public /* synthetic */ C0119b(q qVar, int i6) {
        this.f3219a = i6;
        this.f3220b = qVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        q qVar = this.f3220b;
        switch (this.f3219a) {
            case 0:
                EditText editText = textInputLayout.getEditText();
                g gVar = (g) qVar;
                textInputLayout.setEndIconVisible(g.d(gVar));
                ViewOnFocusChangeListenerC0118a viewOnFocusChangeListenerC0118a = gVar.f3228f;
                editText.setOnFocusChangeListener(viewOnFocusChangeListenerC0118a);
                gVar.f3257c.setOnFocusChangeListener(viewOnFocusChangeListenerC0118a);
                B3.s sVar = gVar.e;
                editText.removeTextChangedListener(sVar);
                editText.addTextChangedListener(sVar);
                return;
            case 1:
                EditText editText2 = textInputLayout.getEditText();
                if (editText2 instanceof AutoCompleteTextView) {
                    AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText2;
                    p pVar = (p) qVar;
                    int boxBackgroundMode = pVar.f3255a.getBoxBackgroundMode();
                    if (boxBackgroundMode == 2) {
                        autoCompleteTextView.setDropDownBackgroundDrawable(pVar.f3251p);
                    } else if (boxBackgroundMode == 1) {
                        autoCompleteTextView.setDropDownBackgroundDrawable(pVar.f3250o);
                    }
                    pVar.e(autoCompleteTextView);
                    autoCompleteTextView.setOnTouchListener(new o(pVar, autoCompleteTextView));
                    autoCompleteTextView.setOnFocusChangeListener(pVar.f3242f);
                    autoCompleteTextView.setOnDismissListener(new j(pVar));
                    autoCompleteTextView.setThreshold(0);
                    k kVar = pVar.e;
                    autoCompleteTextView.removeTextChangedListener(kVar);
                    autoCompleteTextView.addTextChangedListener(kVar);
                    textInputLayout.setEndIconCheckable(true);
                    textInputLayout.setErrorIconDrawable((Drawable) null);
                    if (autoCompleteTextView.getKeyListener() == null && pVar.f3252q.isTouchExplorationEnabled()) {
                        CheckableImageButton checkableImageButton = pVar.f3257c;
                        WeakHashMap weakHashMap = S.f2213a;
                        checkableImageButton.setImportantForAccessibility(2);
                    }
                    textInputLayout.setTextInputAccessibilityDelegate(pVar.g);
                    textInputLayout.setEndIconVisible(true);
                    return;
                }
                throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            default:
                EditText editText3 = textInputLayout.getEditText();
                x xVar = (x) qVar;
                xVar.f3257c.setChecked(true ^ x.d(xVar));
                k kVar2 = xVar.e;
                editText3.removeTextChangedListener(kVar2);
                editText3.addTextChangedListener(kVar2);
                return;
        }
    }
}
