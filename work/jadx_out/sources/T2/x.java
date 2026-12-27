package T2;

import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.renderscript.R;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class x extends q {
    public final k e;

    /* renamed from: f, reason: collision with root package name */
    public final C0119b f3291f;
    public final c g;

    public x(TextInputLayout textInputLayout, int i6) {
        super(textInputLayout, i6);
        this.e = new k(this, 1);
        this.f3291f = new C0119b(this, 2);
        this.g = new c(this, 2);
    }

    public static boolean d(x xVar) {
        EditText editText = xVar.f3255a.getEditText();
        if (editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod)) {
            return true;
        }
        return false;
    }

    @Override // T2.q
    public final void a() {
        int i6 = this.f3258d;
        if (i6 == 0) {
            i6 = R.drawable.design_password_eye;
        }
        TextInputLayout textInputLayout = this.f3255a;
        textInputLayout.setEndIconDrawable(i6);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.password_toggle_content_description));
        textInputLayout.setEndIconVisible(true);
        textInputLayout.setEndIconCheckable(true);
        textInputLayout.setEndIconOnClickListener(new w(this));
        LinkedHashSet linkedHashSet = textInputLayout.f16398l0;
        C0119b c0119b = this.f3291f;
        linkedHashSet.add(c0119b);
        if (textInputLayout.f16403o != null) {
            c0119b.a(textInputLayout);
        }
        textInputLayout.f16406p0.add(this.g);
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }
}
