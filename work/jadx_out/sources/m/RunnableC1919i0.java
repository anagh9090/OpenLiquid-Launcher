package m;

import java.util.WeakHashMap;

/* renamed from: m.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1919i0 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22524k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1923k0 f22525l;

    public /* synthetic */ RunnableC1919i0(C1923k0 c1923k0, int i6) {
        this.f22524k = i6;
        this.f22525l = c1923k0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1923k0 c1923k0 = this.f22525l;
        switch (this.f22524k) {
            case 0:
                C1909d0 c1909d0 = c1923k0.f22567m;
                if (c1909d0 != null) {
                    c1909d0.setListSelectionHidden(true);
                    c1909d0.requestLayout();
                    return;
                }
                return;
            default:
                C1909d0 c1909d02 = c1923k0.f22567m;
                if (c1909d02 != null) {
                    WeakHashMap weakHashMap = O.S.f2213a;
                    if (c1909d02.isAttachedToWindow() && c1923k0.f22567m.getCount() > c1923k0.f22567m.getChildCount() && c1923k0.f22567m.getChildCount() <= c1923k0.f22577w) {
                        c1923k0.f22564I.setInputMethodMode(2);
                        c1923k0.c();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
