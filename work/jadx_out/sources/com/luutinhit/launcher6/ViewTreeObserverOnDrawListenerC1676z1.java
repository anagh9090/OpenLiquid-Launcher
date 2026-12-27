package com.luutinhit.launcher6;

import android.view.ViewTreeObserver;

/* renamed from: com.luutinhit.launcher6.z1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC1676z1 implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public boolean f19643a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Launcher f19644b;

    public ViewTreeObserverOnDrawListenerC1676z1(Launcher launcher) {
        this.f19644b = launcher;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        if (this.f19643a) {
            return;
        }
        this.f19643a = true;
        Launcher launcher = this.f19644b;
        launcher.mWorkspace.postDelayed(launcher.mBuildLayersRunnable, 500L);
        launcher.mWorkspace.post(new RunnableC1672y1(0, this, this));
    }
}
