package com.luutinhit.launcher6;

/* loaded from: classes.dex */
public final class F1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f16759k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ RunnableC1672y1 f16760l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Launcher f16761m;

    public F1(Launcher launcher, int i6, RunnableC1672y1 runnableC1672y1) {
        this.f16761m = launcher;
        this.f16759k = i6;
        this.f16760l = runnableC1672y1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Launcher launcher = this.f16761m;
        Workspace workspace = launcher.mWorkspace;
        if (workspace != null) {
            workspace.n0(this.f16759k);
            launcher.mWorkspace.postDelayed(this.f16760l, Launcher.NEW_APPS_ANIMATION_DELAY);
        }
    }
}
