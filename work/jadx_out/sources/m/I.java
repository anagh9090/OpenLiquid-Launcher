package m;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* loaded from: classes.dex */
public final class I implements PopupWindow.OnDismissListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ K2.a f22386k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ J f22387l;

    public I(J j6, K2.a aVar) {
        this.f22387l = j6;
        this.f22386k = aVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f22387l.f22395Q.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f22386k);
        }
    }
}
