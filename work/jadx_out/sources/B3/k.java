package B3;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.luutinhit.launcher6.ExtendedEditText;
import com.luutinhit.launcher6.widget.WidgetsContainerView;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements View.OnTouchListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f572k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f573l;

    public /* synthetic */ k(ViewGroup viewGroup, int i6) {
        this.f572k = i6;
        this.f573l = viewGroup;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ExtendedEditText extendedEditText;
        ViewGroup viewGroup = this.f573l;
        switch (this.f572k) {
            case 0:
                int i6 = WidgetsContainerView.f19404u0;
                WidgetsContainerView widgetsContainerView = (WidgetsContainerView) viewGroup;
                if (motionEvent.getActionMasked() == 0 && (extendedEditText = widgetsContainerView.f19412g0) != null && extendedEditText.hasFocus()) {
                    widgetsContainerView.f19412g0.clearFocus();
                    InputMethodManager inputMethodManager = widgetsContainerView.f19416k0;
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                    }
                }
                return false;
            default:
                com.luutinhit.launcher6.appslibrary.n nVar = (com.luutinhit.launcher6.appslibrary.n) viewGroup;
                nVar.getClass();
                if (motionEvent.getAction() == 1) {
                    if (nVar.f17745v) {
                        nVar.transitionToStart();
                    } else {
                        nVar.transitionToEnd();
                    }
                }
                return true;
        }
    }
}
