package com.luutinhit.launcher6;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n3 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19018k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Workspace f19019l;

    public /* synthetic */ n3(Workspace workspace, int i6) {
        this.f19018k = i6;
        this.f19019l = workspace;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        Runnable[] runnableArr;
        switch (this.f19018k) {
            case 0:
                LauncherModel model = this.f19019l.f17487b1.getModel();
                model.getClass();
                ArrayList arrayList = LauncherModel.f17121C;
                if (!arrayList.isEmpty()) {
                    synchronized (arrayList) {
                        runnableArr = (Runnable[]) arrayList.toArray(new Runnable[0]);
                        arrayList.clear();
                    }
                    for (Runnable runnable : runnableArr) {
                        model.f17134n.d(runnable);
                    }
                    return;
                }
                return;
            default:
                this.f19019l.f17487b1.exitSpringLoadedDragModeDelayed(true, Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT, null);
                return;
        }
    }
}
