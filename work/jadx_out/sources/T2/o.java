package T2;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* loaded from: classes.dex */
public final class o implements View.OnTouchListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ AutoCompleteTextView f3240k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p f3241l;

    public o(p pVar, AutoCompleteTextView autoCompleteTextView) {
        this.f3241l = pVar;
        this.f3240k = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            p pVar = this.f3241l;
            pVar.getClass();
            long currentTimeMillis = System.currentTimeMillis() - pVar.f3249n;
            if (currentTimeMillis < 0 || currentTimeMillis > 300) {
                pVar.f3247l = false;
            }
            p.d(pVar, this.f3240k);
            pVar.f3247l = true;
            pVar.f3249n = System.currentTimeMillis();
        }
        return false;
    }
}
