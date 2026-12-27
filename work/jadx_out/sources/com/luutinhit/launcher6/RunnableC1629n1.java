package com.luutinhit.launcher6;

import android.view.KeyEvent;
import android.view.View;
import com.luutinhit.launcher6.widget.WidgetsContainerView;

/* renamed from: com.luutinhit.launcher6.n1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1629n1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19015k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f19016l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f19017m;

    public /* synthetic */ RunnableC1629n1(KeyEvent.Callback callback, boolean z5, int i6) {
        this.f19015k = i6;
        this.f19017m = callback;
        this.f19016l = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WidgetsContainerView widgetsContainerView;
        Launcher launcher;
        C1576g1 c1576g1;
        boolean z5;
        boolean z6 = this.f19016l;
        KeyEvent.Callback callback = this.f19017m;
        switch (this.f19015k) {
            case 0:
                Launcher launcher2 = (Launcher) callback;
                if (launcher2.mState != Q1.f17311o && (widgetsContainerView = launcher2.mWidgetsView) != null) {
                    widgetsContainerView.clearFocus();
                    launcher2.mWidgetsView.w();
                    launcher2.mWidgetsView.setVisibility(8);
                    launcher2.mWidgetsView.setPanelStateInternal(A3.e.f100l);
                    launcher2.mWidgetsView.q();
                    launcher2.mWidgetsView.A();
                    if (z6) {
                        launcher2.onShakingAllApps();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                Boolean bool = BlurScreenLayout.f16524T;
                BlurScreenLayout blurScreenLayout = (BlurScreenLayout) callback;
                blurScreenLayout.A(false);
                if (z6 && (launcher = blurScreenLayout.f16552s) != null && launcher.getDragLayer() != null && blurScreenLayout.getParent() == launcher.getDragLayer()) {
                    launcher.getDragLayer().removeView(blurScreenLayout);
                    return;
                }
                return;
            default:
                Workspace workspace = (Workspace) callback;
                C1555b0 c1555b0 = workspace.f17466N0;
                if (c1555b0 != null && (c1576g1 = c1555b0.f17796a) != null) {
                    if (z6) {
                        int pageCount = workspace.getPageCount() - workspace.getNumRightCustomPages();
                        for (int numLeftCustomPages = workspace.getNumLeftCustomPages(); numLeftCustomPages < pageCount; numLeftCustomPages++) {
                            View childAt = workspace.getChildAt(numLeftCustomPages);
                            if (childAt instanceof CellLayout) {
                                CellLayout cellLayout = (CellLayout) childAt;
                                if (numLeftCustomPages == workspace.getCurrentPage()) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                cellLayout.e(c1576g1, z5);
                            }
                        }
                        return;
                    }
                    CellLayout currentCellLayout = workspace.getCurrentCellLayout();
                    if (currentCellLayout != null) {
                        currentCellLayout.e(c1576g1, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
