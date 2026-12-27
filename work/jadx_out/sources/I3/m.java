package I3;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1713k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f1714l;

    public /* synthetic */ m(int i6, View view) {
        this.f1713k = i6;
        this.f1714l = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1713k) {
            case 0:
                View view = this.f1714l;
                if (view.isAttachedToWindow() && !com.bumptech.glide.d.E(view.getContext())) {
                    try {
                        view.requestFocus();
                        InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.showSoftInput(view, 0);
                        } else {
                            return;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            default:
                View view2 = this.f1714l;
                ((InputMethodManager) view2.getContext().getSystemService("input_method")).showSoftInput(view2, 0);
                return;
        }
    }
}
