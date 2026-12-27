package T2;

import android.widget.AutoCompleteTextView;

/* loaded from: classes.dex */
public final class j implements AutoCompleteTextView.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f3233a;

    public j(p pVar) {
        this.f3233a = pVar;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public final void onDismiss() {
        p pVar = this.f3233a;
        pVar.f3247l = true;
        pVar.f3249n = System.currentTimeMillis();
        pVar.i(false);
    }
}
