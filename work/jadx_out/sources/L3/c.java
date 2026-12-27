package L3;

import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.appslibrary.SearchBoxBackground;
import com.luutinhit.launcherios.searchview.SearchViewLayout;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2060k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SearchViewLayout f2061l;

    public /* synthetic */ c(SearchViewLayout searchViewLayout, int i6) {
        this.f2060k = i6;
        this.f2061l = searchViewLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SearchBoxBackground searchBoxBackground;
        SearchBoxBackground searchBoxBackground2;
        switch (this.f2060k) {
            case 0:
                SearchViewLayout searchViewLayout = this.f2061l;
                searchViewLayout.getClass();
                if (Launcher.isUseLiquidGlass && (searchBoxBackground = searchViewLayout.f20363s) != null) {
                    searchBoxBackground.b0();
                }
                searchViewLayout.N(true);
                searchViewLayout.M(false);
                return;
            case 1:
                int i6 = SearchViewLayout.f20334U;
                SearchViewLayout searchViewLayout2 = this.f2061l;
                searchViewLayout2.N(true);
                searchViewLayout2.M(false);
                return;
            default:
                SearchViewLayout searchViewLayout3 = this.f2061l;
                int i7 = SearchViewLayout.f20334U;
                searchViewLayout3.getClass();
                if (Launcher.isUseLiquidGlass && (searchBoxBackground2 = searchViewLayout3.f20363s) != null) {
                    searchBoxBackground2.b0();
                }
                searchViewLayout3.N(true);
                searchViewLayout3.M(false);
                return;
        }
    }
}
