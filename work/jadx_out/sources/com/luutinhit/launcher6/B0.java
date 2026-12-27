package com.luutinhit.launcher6;

import android.view.View;
import android.view.ViewParent;
import java.util.Objects;

/* loaded from: classes.dex */
public final class B0 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f16483k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Folder f16484l;

    public /* synthetic */ B0(Folder folder, int i6) {
        this.f16483k = i6;
        this.f16484l = folder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        switch (this.f16483k) {
            case 0:
                this.f16484l.f16871q.exitSpringLoadedDragModeDelayed(true, Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT, null);
                return;
            case 1:
                Folder folder = this.f16484l;
                if (folder.getItemCount() <= 1) {
                    folder.Y();
                    return;
                }
                return;
            default:
                Folder folder2 = this.f16484l;
                int size = folder2.f16873s.f17265B.size();
                if (size <= 1) {
                    Launcher launcher = folder2.f16871q;
                    if (size == 1) {
                        P0 p02 = folder2.f16873s;
                        CellLayout cellLayout = launcher.getCellLayout(p02.f18359m, p02.f18360n);
                        W2 w22 = (W2) folder2.f16873s.f17265B.remove(0);
                        view = launcher.createShortcut(cellLayout, w22);
                        P0 p03 = folder2.f16873s;
                        LauncherModel.d(folder2.f16871q, w22, p03.f18359m, p03.f18360n, p03.f18361o, p03.f18362p);
                    } else {
                        view = null;
                    }
                    View view2 = view;
                    folder2.f16874t.clearAnimation();
                    launcher.removeItem(folder2.f16874t, folder2.f16873s, true);
                    ViewParent viewParent = folder2.f16874t;
                    if (viewParent instanceof InterfaceC1640q0) {
                        folder2.f16872r.f17978l.remove((InterfaceC1640q0) viewParent);
                    }
                    if (view2 != null) {
                        Workspace workspace = launcher.getWorkspace();
                        P0 p04 = folder2.f16873s;
                        long j6 = p04.f18359m;
                        long j7 = p04.f18360n;
                        int i6 = p04.f18361o;
                        int i7 = p04.f18362p;
                        int i8 = p04.f18363q;
                        int i9 = p04.f18364r;
                        workspace.getClass();
                        Objects.toString(view2);
                        workspace.x0(view2, j6, j7, i6, i7, i8, i9, false, true);
                        view2.requestFocus();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
