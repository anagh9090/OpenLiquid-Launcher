package m;

import android.os.Handler;
import android.widget.AbsListView;

/* renamed from: m.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1921j0 implements AbsListView.OnScrollListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1923k0 f22527a;

    public C1921j0(C1923k0 c1923k0) {
        this.f22527a = c1923k0;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i6) {
        if (i6 == 1) {
            C1923k0 c1923k0 = this.f22527a;
            if (c1923k0.f22564I.getInputMethodMode() != 2 && c1923k0.f22564I.getContentView() != null) {
                Handler handler = c1923k0.f22560E;
                RunnableC1919i0 runnableC1919i0 = c1923k0.f22556A;
                handler.removeCallbacks(runnableC1919i0);
                runnableC1919i0.run();
            }
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i6, int i7, int i8) {
    }
}
