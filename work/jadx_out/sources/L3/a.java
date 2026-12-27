package L3;

import M3.i;
import R.h;
import android.os.Handler;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import x3.InterfaceC2233a;
import x3.InterfaceC2239g;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements i, InterfaceC2239g, h, InterfaceC2233a {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ SearchViewLayout f2058k;

    public /* synthetic */ a(SearchViewLayout searchViewLayout) {
        this.f2058k = searchViewLayout;
    }

    @Override // R.h
    public void c(NestedScrollView nestedScrollView, int i6, int i7, int i8) {
        int i9 = SearchViewLayout.f20334U;
        SearchViewLayout searchViewLayout = this.f2058k;
        searchViewLayout.N(false);
        if (i7 != i8) {
            searchViewLayout.M(true);
            Handler handler = searchViewLayout.f20347M;
            if (handler != null) {
                c cVar = searchViewLayout.f20351Q;
                handler.removeCallbacks(cVar);
                handler.postDelayed(cVar, 80L);
            }
        }
    }

    @Override // x3.InterfaceC2233a
    public void q(int i6) {
        int i7 = SearchViewLayout.f20334U;
        SearchViewLayout searchViewLayout = this.f2058k;
        searchViewLayout.N(true);
        searchViewLayout.M(false);
        Handler handler = searchViewLayout.f20347M;
        if (handler != null) {
            handler.removeCallbacks(searchViewLayout.f20351Q);
            c cVar = searchViewLayout.f20352R;
            handler.removeCallbacks(cVar);
            handler.post(cVar);
        }
    }

    @Override // M3.i
    public void r(View view) {
        int i6 = SearchViewLayout.f20334U;
        SearchViewLayout searchViewLayout = this.f2058k;
        searchViewLayout.getClass();
        try {
            searchViewLayout.f20358n.startAppShortcutOrInfoActivity(view);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
