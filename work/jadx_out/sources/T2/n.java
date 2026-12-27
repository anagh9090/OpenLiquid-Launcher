package T2;

import android.view.View;
import android.widget.AutoCompleteTextView;

/* loaded from: classes.dex */
public final class n implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p f3239k;

    public n(p pVar) {
        this.f3239k = pVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        p pVar = this.f3239k;
        p.d(pVar, (AutoCompleteTextView) pVar.f3255a.getEditText());
    }
}
