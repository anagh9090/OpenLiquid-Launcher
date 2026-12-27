package com.luutinhit.launcher6;

import android.view.View;

/* renamed from: com.luutinhit.launcher6.m1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1625m1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18998k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Launcher f18999l;

    public /* synthetic */ RunnableC1625m1(Launcher launcher, int i6) {
        this.f18998k = i6;
        this.f18999l = launcher;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18998k) {
            case 0:
                Workspace workspace = this.f18999l.mWorkspace;
                int i6 = workspace.f17445C0;
                if (!workspace.A1()) {
                    workspace.setCurrentPage(i6);
                }
                View childAt = workspace.getChildAt(i6);
                if (childAt != null) {
                    childAt.requestFocus();
                    return;
                }
                return;
            case 1:
                Launcher launcher = this.f18999l;
                if (launcher.autoRearrange) {
                    launcher.rearrangeApps(false);
                    return;
                }
                return;
            case 2:
                Launcher.r(this.f18999l);
                return;
            case 3:
                Launcher.b(this.f18999l);
                return;
            default:
                Launcher.q(this.f18999l);
                return;
        }
    }
}
