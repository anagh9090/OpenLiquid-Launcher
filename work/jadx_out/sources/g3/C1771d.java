package g3;

import android.appwidget.AppWidgetProviderInfo;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.gms.internal.ads.RunnableC1044oe;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.C1557b2;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.C1563d0;
import com.luutinhit.launcher6.C1636p0;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.DeleteDropTarget;
import com.luutinhit.launcher6.Folder;
import com.luutinhit.launcher6.InfoDropTarget;
import com.luutinhit.launcher6.InterfaceC1559c0;
import com.luutinhit.launcher6.InterfaceC1624m0;
import com.luutinhit.launcher6.InterfaceC1640q0;
import com.luutinhit.launcher6.J;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.P0;
import com.luutinhit.launcher6.Q2;
import com.luutinhit.launcher6.UninstallDropTarget;
import com.luutinhit.launcher6.W2;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.leftpage.widgets.C1605h;
import java.util.ArrayList;

/* renamed from: g3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1771d extends View.AccessibilityDelegate implements InterfaceC1559c0 {

    /* renamed from: k, reason: collision with root package name */
    public final SparseArray f21513k;

    /* renamed from: l, reason: collision with root package name */
    public final Launcher f21514l;

    /* renamed from: m, reason: collision with root package name */
    public G.d f21515m;

    /* renamed from: n, reason: collision with root package name */
    public ViewGroup f21516n;

    public C1771d(Launcher launcher) {
        SparseArray sparseArray = new SparseArray();
        this.f21513k = sparseArray;
        this.f21515m = null;
        this.f21516n = null;
        this.f21514l = launcher;
        sparseArray.put(R.id.action_remove, new AccessibilityNodeInfo.AccessibilityAction(R.id.action_remove, launcher.getText(R.string.delete_target_label)));
        sparseArray.put(R.id.action_info, new AccessibilityNodeInfo.AccessibilityAction(R.id.action_info, launcher.getText(R.string.info_target_label)));
        sparseArray.put(R.id.action_uninstall, new AccessibilityNodeInfo.AccessibilityAction(R.id.action_uninstall, launcher.getText(R.string.delete_target_uninstall_label)));
        sparseArray.put(R.id.action_add_to_workspace, new AccessibilityNodeInfo.AccessibilityAction(R.id.action_add_to_workspace, launcher.getText(R.string.action_add_to_workspace)));
        sparseArray.put(R.id.action_move, new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move, launcher.getText(R.string.action_move)));
        sparseArray.put(R.id.action_move_to_workspace, new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_to_workspace, launcher.getText(R.string.action_move_to_workspace)));
        sparseArray.put(R.id.action_resize, new AccessibilityNodeInfo.AccessibilityAction(R.id.action_resize, launcher.getText(R.string.action_resize)));
    }

    public static ArrayList b(View view, C1557b2 c1557b2) {
        ArrayList arrayList = new ArrayList();
        AppWidgetProviderInfo appWidgetInfo = ((C1553a2) view).getAppWidgetInfo();
        if (appWidgetInfo != null) {
            CellLayout cellLayout = (CellLayout) view.getParent().getParent();
            if ((appWidgetInfo.resizeMode & 1) != 0) {
                if (cellLayout.v(c1557b2.f18361o + c1557b2.f18363q, c1557b2.f18362p, 1, c1557b2.f18364r) || cellLayout.v(c1557b2.f18361o - 1, c1557b2.f18362p, 1, c1557b2.f18364r)) {
                    arrayList.add(Integer.valueOf(R.string.action_increase_width));
                }
                int i6 = c1557b2.f18363q;
                if (i6 > c1557b2.f18365s && i6 > 1) {
                    arrayList.add(Integer.valueOf(R.string.action_decrease_width));
                }
            }
            if ((appWidgetInfo.resizeMode & 2) != 0) {
                if (cellLayout.v(c1557b2.f18361o, c1557b2.f18362p + c1557b2.f18364r, c1557b2.f18363q, 1) || cellLayout.v(c1557b2.f18361o, c1557b2.f18362p - 1, c1557b2.f18363q, 1)) {
                    arrayList.add(Integer.valueOf(R.string.action_increase_height));
                }
                int i7 = c1557b2.f18364r;
                if (i7 > c1557b2.f18366t && i7 > 1) {
                    arrayList.add(Integer.valueOf(R.string.action_decrease_height));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.ViewGroup, g3.c] */
    @Override // com.luutinhit.launcher6.InterfaceC1559c0
    public final void C() {
        this.f21514l.getDragController().f17979m.remove(this);
        this.f21515m = null;
        ?? r12 = this.f21516n;
        if (r12 != 0) {
            r12.q(false);
            this.f21516n = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(AbstractC1584i1 abstractC1584i1, int[] iArr) {
        boolean z5;
        Workspace workspace = this.f21514l.getWorkspace();
        ArrayList<Long> screenOrder = workspace.getScreenOrder();
        int currentPage = workspace.getCurrentPage();
        long longValue = screenOrder.get(currentPage).longValue();
        CellLayout cellLayout = (CellLayout) workspace.getChildAt(currentPage);
        if (!Workspace.c1(longValue) && cellLayout != null && cellLayout.p(abstractC1584i1.f18363q, abstractC1584i1.f18364r, iArr)) {
            z5 = true;
        } else {
            z5 = false;
        }
        int lastNormalPageIndex = workspace.getLastNormalPageIndex();
        for (int firstNormalPageIndex = workspace.getFirstNormalPageIndex(); !z5 && firstNormalPageIndex <= lastNormalPageIndex && firstNormalPageIndex < screenOrder.size(); firstNormalPageIndex++) {
            longValue = screenOrder.get(firstNormalPageIndex).longValue();
            CellLayout cellLayout2 = (CellLayout) workspace.getChildAt(firstNormalPageIndex);
            if (cellLayout2 != null && cellLayout2.p(abstractC1584i1.f18363q, abstractC1584i1.f18364r, iArr)) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        workspace.w0();
        long F02 = workspace.F0();
        workspace.W0(F02).p(abstractC1584i1.f18363q, abstractC1584i1.f18364r, iArr);
        return F02;
    }

    public final void c(View view, Rect rect, String str) {
        if (this.f21515m != null) {
            int[] iArr = new int[2];
            if (rect == null) {
                iArr[0] = view.getWidth() / 2;
                iArr[1] = view.getHeight() / 2;
            } else {
                iArr[0] = rect.centerX();
                iArr[1] = rect.centerY();
            }
            Launcher launcher = this.f21514l;
            launcher.getDragLayer().getDescendantCoordRelativeToSelf(view, iArr);
            C1563d0 dragController = launcher.getDragController();
            dragController.getClass();
            int i6 = iArr[0];
            int i7 = iArr[1];
            int[] iArr2 = dragController.f17972d;
            InterfaceC1640q0 g = dragController.g(i6, i7, iArr2);
            C1636p0 c1636p0 = dragController.f17977k;
            c1636p0.f19054a = iArr2[0];
            c1636p0.f19055b = iArr2[1];
            dragController.c(g);
            g.h();
            dragController.e(iArr[0], iArr[1]);
            dragController.f();
            if (!TextUtils.isEmpty(str)) {
                launcher.getDragLayer().announceForAccessibility(str);
            }
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        if (view.getTag() instanceof AbstractC1584i1) {
            AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) view.getTag();
            boolean D5 = DeleteDropTarget.D(abstractC1584i1);
            SparseArray sparseArray = this.f21513k;
            if (D5) {
                accessibilityNodeInfo.addAction((AccessibilityNodeInfo.AccessibilityAction) sparseArray.get(R.id.action_remove));
            }
            if (UninstallDropTarget.F(view.getContext(), abstractC1584i1)) {
                accessibilityNodeInfo.addAction((AccessibilityNodeInfo.AccessibilityAction) sparseArray.get(R.id.action_uninstall));
            }
            view.getContext();
            if (InfoDropTarget.D(abstractC1584i1)) {
                accessibilityNodeInfo.addAction((AccessibilityNodeInfo.AccessibilityAction) sparseArray.get(R.id.action_info));
            }
            if ((abstractC1584i1 instanceof W2) || (abstractC1584i1 instanceof C1557b2) || (abstractC1584i1 instanceof P0)) {
                accessibilityNodeInfo.addAction((AccessibilityNodeInfo.AccessibilityAction) sparseArray.get(R.id.action_move));
                if (abstractC1584i1.f18359m >= 0) {
                    accessibilityNodeInfo.addAction((AccessibilityNodeInfo.AccessibilityAction) sparseArray.get(R.id.action_move_to_workspace));
                } else if ((abstractC1584i1 instanceof C1557b2) && !b(view, (C1557b2) abstractC1584i1).isEmpty()) {
                    accessibilityNodeInfo.addAction((AccessibilityNodeInfo.AccessibilityAction) sparseArray.get(R.id.action_resize));
                }
            }
            if (!(abstractC1584i1 instanceof C1558c) && !(abstractC1584i1 instanceof Q2)) {
                return;
            }
            accessibilityNodeInfo.addAction((AccessibilityNodeInfo.AccessibilityAction) sparseArray.get(R.id.action_add_to_workspace));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x014e A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, g3.c] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.ViewGroup, g3.c] */
    @Override // android.view.View.AccessibilityDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean performAccessibilityAction(View view, int i6, Bundle bundle) {
        boolean z5;
        if (view.getTag() instanceof AbstractC1584i1) {
            AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) view.getTag();
            Launcher launcher = this.f21514l;
            if (i6 == R.id.action_remove) {
                DeleteDropTarget.A(launcher, abstractC1584i1, view);
            } else if (i6 == R.id.action_info) {
                InfoDropTarget.A(launcher, abstractC1584i1);
            } else {
                if (i6 == R.id.action_uninstall) {
                    z5 = UninstallDropTarget.D(launcher, abstractC1584i1);
                } else {
                    if (i6 == R.id.action_move) {
                        G.d dVar = new G.d();
                        this.f21515m = dVar;
                        dVar.f1219c = abstractC1584i1;
                        dVar.f1220d = view;
                        dVar.f1218b = 1;
                        if (abstractC1584i1 instanceof P0) {
                            dVar.f1218b = 2;
                        } else if (abstractC1584i1 instanceof C1557b2) {
                            dVar.f1218b = 3;
                        }
                        J j6 = new J(view, abstractC1584i1);
                        Rect rect = new Rect();
                        launcher.getDragLayer().getDescendantRectRelativeToSelf(view, rect);
                        C1563d0 dragController = launcher.getDragController();
                        int centerX = rect.centerX();
                        int centerY = rect.centerY();
                        dragController.f17974h = centerX;
                        dragController.f17975i = centerY;
                        dragController.f17986t = null;
                        Workspace workspace = launcher.getWorkspace();
                        Folder openFolder = workspace.getOpenFolder();
                        if (openFolder != null) {
                            if (openFolder.getItemsInReadingOrder().contains(view)) {
                                this.f21516n = openFolder;
                            } else {
                                launcher.closeFolder();
                            }
                        }
                        if (this.f21516n == null) {
                            this.f21516n = workspace;
                        }
                        this.f21516n.q(true);
                        this.f21516n.x(j6, true);
                        if (launcher.getDragController().f17973f) {
                            launcher.getDragController().f17979m.add(this);
                        }
                    } else if (i6 == R.id.action_add_to_workspace) {
                        int[] iArr = new int[2];
                        launcher.showWorkspace(true, (Runnable) new RunnableC1044oe(this, abstractC1584i1, a(abstractC1584i1, iArr), iArr));
                    } else if (i6 == R.id.action_move_to_workspace) {
                        Folder openFolder2 = launcher.getWorkspace().getOpenFolder();
                        launcher.closeFolder(openFolder2, true);
                        W2 w22 = (W2) abstractC1584i1;
                        openFolder2.getInfo().g(w22);
                        int[] iArr2 = new int[2];
                        LauncherModel.u(this.f21514l, w22, -100L, a(abstractC1584i1, iArr2), iArr2[0], iArr2[1]);
                        new Handler().post(new A1.d(this, abstractC1584i1, 29, false));
                    } else if (i6 == R.id.action_resize) {
                        C1557b2 c1557b2 = (C1557b2) abstractC1584i1;
                        ArrayList b2 = b(view, c1557b2);
                        int size = b2.size();
                        CharSequence[] charSequenceArr = new CharSequence[size];
                        for (int i7 = 0; i7 < b2.size(); i7++) {
                            charSequenceArr[i7] = launcher.getText(((Integer) b2.get(i7)).intValue());
                        }
                        C1605h c1605h = new C1605h(this, b2, view, c1557b2);
                        if (!com.bumptech.glide.d.E(launcher) && size != 0) {
                            com.bumptech.glide.d.d(launcher, R.string.action_resize, charSequenceArr, -1, c1605h);
                        }
                    }
                    z5 = false;
                }
                if (z5) {
                    return true;
                }
            }
            z5 = true;
            if (z5) {
            }
        }
        return super.performAccessibilityAction(view, i6, bundle);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1559c0
    public final void E(InterfaceC1624m0 interfaceC1624m0, Object obj) {
    }
}
