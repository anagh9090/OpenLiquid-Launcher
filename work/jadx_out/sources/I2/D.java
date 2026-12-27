package I2;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes.dex */
public final class D implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1551k;

    /* renamed from: l, reason: collision with root package name */
    public final View f1552l;

    public /* synthetic */ D(int i6, View view) {
        this.f1551k = i6;
        this.f1552l = view;
    }

    public void a(String str) {
        View view = this.f1552l;
        view.setContentDescription(str);
        view.removeCallbacks(this);
        view.postDelayed(this, 200L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1551k) {
            case 0:
                View view = this.f1552l;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 1);
                return;
            default:
                this.f1552l.sendAccessibilityEvent(4);
                return;
        }
    }
}
