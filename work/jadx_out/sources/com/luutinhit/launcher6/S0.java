package com.luutinhit.launcher6;

import android.view.KeyEvent;
import android.view.View;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class S0 implements View.OnKeyListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17334k;

    public /* synthetic */ S0(int i6) {
        this.f17334k = i6;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:11|(1:13)(17:60|(1:62)|63|(1:65)|66|(2:79|(1:81))(2:69|(1:75)(1:72))|76|15|(4:19|(7:21|(2:23|(2:25|(1:27)(1:40))(1:41))|42|43|44|(1:46)|29)(1:50)|(1:33)|(2:(1:37)|(1:39)))|51|52|53|54|(1:56)|29|(2:31|33)|(0))|14|15|(5:17|19|(0)(0)|(0)|(0))|51|52|53|54|(0)|29|(0)|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x010b, code lost:
    
        if (r3 != (-2)) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01a9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01aa, code lost:
    
        r0.getMessage();
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a1 A[Catch: all -> 0x01a9, TRY_LEAVE, TryCatch #1 {all -> 0x01a9, blocks: (B:54:0x0186, B:56:0x01a1), top: B:53:0x0186 }] */
    @Override // android.view.View.OnKeyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onKey(View view, int i6, KeyEvent keyEvent) {
        int[][] h6;
        int[][] iArr;
        int i7;
        int o5;
        int i8;
        V2 v22;
        switch (this.f17334k) {
            case 0:
                if (i6 != 21 && i6 != 22 && i6 != 93 && i6 != 92) {
                    return false;
                }
                return e2.e.A(view, i6, keyEvent);
            case 1:
                boolean D5 = w3.j0.D(i6);
                if (keyEvent.getAction() != 1 && D5) {
                    Launcher launcher = (Launcher) view.getContext();
                    C1555b0 deviceProfile = launcher.getDeviceProfile();
                    Workspace workspace = (Workspace) view.getRootView().findViewById(R.id.workspace);
                    V2 v23 = (V2) view.getParent();
                    CellLayout cellLayout = (CellLayout) v23.getParent();
                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) view.getTag();
                    int nextPage = workspace.getNextPage();
                    int childCount = workspace.getChildCount();
                    int indexOfChild = v23.indexOfChild(view);
                    int i9 = ((L) cellLayout.getShortcutsAndWidgets().getChildAt(indexOfChild).getLayoutParams()).f17099a;
                    CellLayout cellLayout2 = (CellLayout) workspace.getChildAt(nextPage);
                    if (cellLayout2 != null) {
                        V2 shortcutsAndWidgets = cellLayout2.getShortcutsAndWidgets();
                        V2 v24 = v23;
                        View view2 = null;
                        if (i6 == 19) {
                            deviceProfile.getClass();
                            int[][] i10 = w3.j0.i(cellLayout2, cellLayout, deviceProfile.f17796a.f18286l);
                            indexOfChild += shortcutsAndWidgets.getChildCount();
                            iArr = i10;
                            v24 = shortcutsAndWidgets;
                        } else {
                            if (i6 == 21) {
                                deviceProfile.getClass();
                            }
                            if (i6 == 22) {
                                deviceProfile.getClass();
                            }
                            int keyCode = keyEvent.getKeyCode();
                            if ((keyCode == 67 || keyCode == 112) && keyEvent.hasModifiers(4097)) {
                                h6 = w3.j0.h(cellLayout2);
                                if (UninstallDropTarget.F(launcher, abstractC1584i1)) {
                                    UninstallDropTarget.D(launcher, abstractC1584i1);
                                }
                            } else {
                                int keyCode2 = keyEvent.getKeyCode();
                                if ((keyCode2 == 67 || keyCode2 == 112) && keyEvent.hasModifiers(4096)) {
                                    h6 = w3.j0.h(cellLayout2);
                                    launcher.removeItem(view, abstractC1584i1, true);
                                } else {
                                    iArr = w3.j0.h(cellLayout);
                                }
                            }
                            iArr = h6;
                            i7 = indexOfChild;
                            v24 = null;
                            o5 = w3.j0.o(i6, i7, nextPage, childCount, f3.z(view.getResources()), iArr);
                            if (o5 != -10 && o5 != -9) {
                                if (o5 == -8) {
                                    if (o5 != -5) {
                                        if (o5 != -4) {
                                            if (o5 != -3) {
                                                break;
                                            } else {
                                                int i11 = nextPage - 1;
                                                v22 = ((CellLayout) workspace.getChildAt(i11)).getShortcutsAndWidgets();
                                                view2 = v22.getChildAt(0);
                                                workspace.n0(i11);
                                            }
                                        } else {
                                            int i12 = nextPage - 1;
                                            v22 = ((CellLayout) workspace.getChildAt(i12)).getShortcutsAndWidgets();
                                            view2 = v22.getChildAt(v22.getChildCount() - 1);
                                            workspace.n0(i12);
                                        }
                                    }
                                    int i13 = nextPage - 1;
                                    try {
                                        workspace.n0(i13);
                                        if (((L) ((CellLayout) workspace.getChildAt(i13)).getShortcutsAndWidgets().getChildAt(0).getLayoutParams()).f17105i) {
                                            workspace.getChildAt(i13).requestFocus();
                                        }
                                    } catch (Throwable th) {
                                        th.getMessage();
                                    }
                                    v22 = v24;
                                } else {
                                    int i14 = nextPage + 1;
                                    v22 = ((CellLayout) workspace.getChildAt(i14)).getShortcutsAndWidgets();
                                    view2 = v22.getChildAt(0);
                                    workspace.n0(i14);
                                }
                                if (v22 == shortcutsAndWidgets && o5 >= shortcutsAndWidgets.getChildCount()) {
                                    o5 -= shortcutsAndWidgets.getChildCount();
                                }
                                if (v22 != null) {
                                    if (view2 == null && o5 >= 0) {
                                        view2 = v22.getChildAt(o5);
                                    }
                                    if (view2 != null) {
                                        view2.requestFocus();
                                        e2.e.I(i6, view);
                                    }
                                }
                            }
                            i8 = nextPage + 1;
                            workspace.n0(i8);
                            if (((L) ((CellLayout) workspace.getChildAt(i8)).getShortcutsAndWidgets().getChildAt(0).getLayoutParams()).f17105i) {
                                workspace.getChildAt(i8).requestFocus();
                            }
                            v22 = v24;
                            if (v22 == shortcutsAndWidgets) {
                                o5 -= shortcutsAndWidgets.getChildCount();
                            }
                            if (v22 != null) {
                            }
                        }
                        i7 = indexOfChild;
                        o5 = w3.j0.o(i6, i7, nextPage, childCount, f3.z(view.getResources()), iArr);
                        if (o5 != -10) {
                            if (o5 == -8) {
                            }
                            if (v22 == shortcutsAndWidgets) {
                            }
                            if (v22 != null) {
                            }
                        }
                        i8 = nextPage + 1;
                        workspace.n0(i8);
                        if (((L) ((CellLayout) workspace.getChildAt(i8)).getShortcutsAndWidgets().getChildAt(0).getLayoutParams()).f17105i) {
                        }
                        v22 = v24;
                        if (v22 == shortcutsAndWidgets) {
                        }
                        if (v22 != null) {
                        }
                    }
                }
                return D5;
            default:
                return e2.e.A(view, i6, keyEvent);
        }
    }
}
