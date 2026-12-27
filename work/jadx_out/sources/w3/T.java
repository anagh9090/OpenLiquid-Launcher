package w3;

import com.luutinhit.launcherios.searchview.SearchViewLayout;

/* loaded from: classes.dex */
public final /* synthetic */ class T implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f24697k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ W f24698l;

    public /* synthetic */ T(W w5, int i6) {
        this.f24697k = i6;
        this.f24698l = w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24697k) {
            case 0:
                SearchViewLayout searchViewLayout = this.f24698l.f24715m;
                if (searchViewLayout != null) {
                    searchViewLayout.setState(true);
                    return;
                }
                return;
            default:
                SearchViewLayout searchViewLayout2 = this.f24698l.f24715m;
                if (searchViewLayout2 != null) {
                    searchViewLayout2.setState(true);
                    return;
                }
                return;
        }
    }
}
