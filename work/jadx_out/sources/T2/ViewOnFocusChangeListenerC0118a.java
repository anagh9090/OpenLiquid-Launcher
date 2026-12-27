package T2;

import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.luutinhit.launcher6.allapps.AllAppsContainerView;

/* renamed from: T2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnFocusChangeListenerC0118a implements View.OnFocusChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3217k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3218l;

    public /* synthetic */ ViewOnFocusChangeListenerC0118a(int i6, Object obj) {
        this.f3217k = i6;
        this.f3218l = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z5) {
        switch (this.f3217k) {
            case 0:
                g gVar = (g) this.f3218l;
                gVar.e(g.d(gVar));
                return;
            case 1:
                p pVar = (p) this.f3218l;
                pVar.f3255a.setEndIconActivated(z5);
                if (!z5) {
                    pVar.i(false);
                    pVar.f3247l = false;
                    return;
                }
                return;
            case 2:
                if (z5) {
                    ((AllAppsContainerView) this.f3218l).f17600x.requestFocus();
                    return;
                }
                return;
            default:
                SearchView searchView = (SearchView) this.f3218l;
                View.OnFocusChangeListener onFocusChangeListener = searchView.f5180U;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z5);
                    return;
                }
                return;
        }
    }
}
