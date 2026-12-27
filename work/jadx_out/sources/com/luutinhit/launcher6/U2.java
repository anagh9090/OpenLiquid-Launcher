package com.luutinhit.launcher6;

import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class U2 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17377k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ V2 f17378l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Runnable f17379m;

    public /* synthetic */ U2(V2 v22, Runnable runnable, int i6) {
        this.f17377k = i6;
        this.f17378l = v22;
        this.f17379m = runnable;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f17377k) {
            case 0:
                ((T2) this.f17379m).run();
                this.f17378l.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                return;
            default:
                ((T2) this.f17379m).run();
                this.f17378l.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                return;
        }
    }
}
