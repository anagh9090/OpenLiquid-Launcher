package com.luutinhit.launcher6;

import android.view.View;
import android.view.ViewGroup;
import o3.ViewOnClickListenerC1988d;

/* renamed from: com.luutinhit.launcher6.w1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1664w1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19369k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Launcher f19370l;

    public /* synthetic */ RunnableC1664w1(Launcher launcher, int i6) {
        this.f19369k = i6;
        this.f19370l = launcher;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        Workspace workspace;
        int i6;
        boolean z6;
        boolean z7;
        ViewOnClickListenerC1988d viewOnClickListenerC1988d;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        switch (this.f19369k) {
            case 0:
                Launcher launcher = this.f19370l;
                z5 = launcher.mPaused;
                if (!z5 && !launcher.isFinishing() && !launcher.isDestroyed() && (workspace = launcher.mWorkspace) != null) {
                    try {
                        int pageCount = workspace.getPageCount();
                        i6 = launcher.mDeferredWidgetResumeCurrentPage;
                        z6 = launcher.mDeferredWidgetResumeIncludeVisiblePage;
                        if (z6 && i6 >= 0 && i6 < pageCount) {
                            View childAt = launcher.mWorkspace.getChildAt(i6);
                            if (childAt instanceof CellLayout) {
                                Launcher.V(((CellLayout) childAt).getShortcutsAndWidgets());
                            }
                        }
                        for (int i7 = 0; i7 < pageCount; i7++) {
                            if (i7 != i6) {
                                View childAt2 = launcher.mWorkspace.getChildAt(i7);
                                if (childAt2 instanceof CellLayout) {
                                    Launcher.V(((CellLayout) childAt2).getShortcutsAndWidgets());
                                }
                            }
                        }
                        z7 = launcher.mDeferredWidgetResumeSkipLeftPage;
                        if (!z7 && (viewOnClickListenerC1988d = launcher.leftPage) != null) {
                            Launcher.W(viewOnClickListenerC1988d);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th.getMessage();
                        return;
                    }
                }
                return;
            case 1:
                Workspace workspace2 = this.f19370l.mWorkspace;
                if (workspace2 != null) {
                    int i8 = workspace2.f17445C0;
                    if (!workspace2.A1()) {
                        workspace2.n0(i8);
                    }
                    View childAt3 = workspace2.getChildAt(i8);
                    if (childAt3 != null) {
                        childAt3.requestFocus();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                Workspace workspace3 = this.f19370l.mWorkspace;
                if (workspace3 != null) {
                    workspace3.v1(true);
                    if (workspace3.getWindowToken() != null) {
                        int childCount = workspace3.getChildCount();
                        for (int i9 = 0; i9 < childCount; i9++) {
                            CellLayout cellLayout = (CellLayout) workspace3.getChildAt(i9);
                            cellLayout.getClass();
                            if (!Launcher.isUseLiquidGlass && !w3.M.K() && (!com.luutinhit.launcher6.leftpage.widgets.r.f18955j || cellLayout.f16637M.f17398J <= 0)) {
                                cellLayout.post(new RunnableC1668x1(1, cellLayout));
                            }
                        }
                    }
                    workspace3.v1(false);
                    return;
                }
                return;
            case 3:
                Launcher launcher2 = this.f19370l;
                launcher2.bindAllApplications(launcher2.mTmpAppsList);
                launcher2.mTmpAppsList = null;
                return;
            case 4:
                Launcher launcher3 = this.f19370l;
                launcher3.bindWidgetsModel(launcher3.mWidgetsModel);
                return;
            case 5:
                Launcher launcher4 = this.f19370l;
                launcher4.mDragLayer.dismissOverlayView();
                launcher4.showFirstRunClings();
                return;
            case 6:
                this.f19370l.exitSpringLoadedDragModeDelayed(true, Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT, null);
                return;
            case 7:
                Launcher launcher5 = this.f19370l;
                viewGroup = launcher5.mOverviewPanel;
                if (viewGroup != null) {
                    viewGroup2 = launcher5.mOverviewPanel;
                    viewGroup2.requestFocusFromTouch();
                    return;
                }
                return;
            case 8:
                this.f19370l.finishBindingItems();
                return;
            case 9:
                this.f19370l.setOrientation();
                return;
            case 10:
                this.f19370l.setRequestedOrientation(-1);
                return;
            default:
                this.f19370l.exitSpringLoadedDragModeDelayed(false, 0, null);
                return;
        }
    }
}
