package m;

import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public final class u0 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22643k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SearchView f22644l;

    public /* synthetic */ u0(SearchView searchView, int i6) {
        this.f22643k = i6;
        this.f22644l = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22643k) {
            case 0:
                this.f22644l.u();
                return;
            default:
                S.a aVar = this.f22644l.f5184b0;
                if (aVar instanceof D0) {
                    aVar.b(null);
                    return;
                }
                return;
        }
    }
}
