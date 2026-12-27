package T2;

import android.text.Editable;
import android.view.View;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g f3223k;

    public d(g gVar) {
        this.f3223k = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g gVar = this.f3223k;
        Editable text = gVar.f3255a.getEditText().getText();
        if (text != null) {
            text.clear();
        }
        TextInputLayout textInputLayout = gVar.f3255a;
        e5.b.L(textInputLayout, textInputLayout.f16404o0, textInputLayout.f16408q0);
    }
}
