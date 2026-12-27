package com.luutinhit.launcher6;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import java.lang.ref.WeakReference;

/* renamed from: com.luutinhit.launcher6.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnKeyListenerC1667x0 implements View.OnKeyListener {

    /* renamed from: k, reason: collision with root package name */
    public final Folder f19594k;

    public ViewOnKeyListenerC1667x0(Folder folder) {
        this.f19594k = folder;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i6, KeyEvent keyEvent) {
        boolean z5;
        boolean z6;
        boolean D5 = w3.j0.D(i6);
        if (keyEvent.getAction() != 1) {
            ViewParent parent = view.getParent();
            if (parent instanceof V2) {
                V2 v22 = (V2) parent;
                CellLayout cellLayout = (CellLayout) v22.getParent();
                int indexOfChild = v22.indexOfChild(view);
                FolderPagedView folderPagedView = (FolderPagedView) cellLayout.getParent();
                int indexOfChild2 = folderPagedView.indexOfChild(cellLayout);
                int pageCount = folderPagedView.getPageCount();
                boolean z7 = f3.z(view.getResources());
                int[][] h6 = w3.j0.h(cellLayout);
                int o5 = w3.j0.o(i6, indexOfChild, indexOfChild2, pageCount, z7, h6);
                Folder folder = this.f19594k;
                if (o5 == -1) {
                    if (i6 == 20) {
                        folder.f16840I.requestFocus();
                        e2.e.I(i6, view);
                        return D5;
                    }
                } else {
                    View view2 = null;
                    switch (o5) {
                        case -10:
                        case -9:
                            int i7 = indexOfChild2 + 1;
                            V2 shortcutsAndWidgets = ((CellLayout) folderPagedView.getChildAt(i7)).getShortcutsAndWidgets();
                            if (shortcutsAndWidgets != null) {
                                folderPagedView.n0(i7);
                                int i8 = ((L) view.getLayoutParams()).f17100b;
                                if (o5 == -9) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                int countX = z5 ^ shortcutsAndWidgets.f() ? 0 : ((CellLayout) shortcutsAndWidgets.getParent()).getCountX() - 1;
                                while (true) {
                                    if (countX < 0) {
                                        break;
                                    } else {
                                        for (int i9 = i8; i9 >= 0; i9--) {
                                            View e = shortcutsAndWidgets.e(countX, i9);
                                            if (e != null) {
                                                view2 = e;
                                                break;
                                            }
                                        }
                                        countX--;
                                    }
                                }
                            }
                            break;
                        case -8:
                            int i10 = indexOfChild2 + 1;
                            V2 shortcutsAndWidgets2 = ((CellLayout) folderPagedView.getChildAt(i10)).getShortcutsAndWidgets();
                            if (shortcutsAndWidgets2 != null) {
                                folderPagedView.n0(i10);
                                view2 = shortcutsAndWidgets2.e(0, 0);
                                break;
                            }
                            break;
                        case -7:
                            view2 = folderPagedView.getLastItem();
                            break;
                        case -6:
                            view2 = cellLayout.f16637M.e(0, 0);
                            break;
                        case -5:
                        case -2:
                            int i11 = indexOfChild2 - 1;
                            V2 shortcutsAndWidgets3 = ((CellLayout) folderPagedView.getChildAt(i11)).getShortcutsAndWidgets();
                            if (shortcutsAndWidgets3 != null) {
                                int i12 = ((L) view.getLayoutParams()).f17100b;
                                folderPagedView.n0(i11);
                                if (o5 == -5) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                view2 = shortcutsAndWidgets3.e(z6 ^ shortcutsAndWidgets3.f() ? 0 : h6.length - 1, i12);
                                break;
                            }
                            break;
                        case -4:
                            int i13 = indexOfChild2 - 1;
                            V2 shortcutsAndWidgets4 = ((CellLayout) folderPagedView.getChildAt(i13)).getShortcutsAndWidgets();
                            if (shortcutsAndWidgets4 != null) {
                                folderPagedView.n0(i13);
                                view2 = shortcutsAndWidgets4.e(h6.length - 1, h6[0].length - 1);
                                break;
                            }
                            break;
                        case -3:
                            int i14 = indexOfChild2 - 1;
                            V2 shortcutsAndWidgets5 = ((CellLayout) folderPagedView.getChildAt(i14)).getShortcutsAndWidgets();
                            if (shortcutsAndWidgets5 != null) {
                                folderPagedView.n0(i14);
                                view2 = shortcutsAndWidgets5.e(0, 0);
                                break;
                            }
                            break;
                        default:
                            view2 = v22.getChildAt(o5);
                            break;
                    }
                    if (view2 != null) {
                        view2.requestFocus();
                        e2.e.I(i6, view);
                        return D5;
                    }
                    if (i6 == 20) {
                        folder.f16840I.requestFocus();
                        e2.e.I(i6, view);
                    }
                }
            } else {
                WeakReference weakReference = T1.f17362h;
                return false;
            }
        }
        return D5;
    }
}
