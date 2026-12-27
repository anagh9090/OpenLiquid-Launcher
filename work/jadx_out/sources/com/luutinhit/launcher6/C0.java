package com.luutinhit.launcher6;

import android.graphics.Bitmap;
import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* loaded from: classes.dex */
public final class C0 implements m3.q, InterfaceC1643r0, I2 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f16618k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Folder f16619l;

    public /* synthetic */ C0(Folder folder, int i6) {
        this.f16618k = i6;
        this.f16619l = folder;
    }

    @Override // m3.q
    public boolean A() {
        return true;
    }

    @Override // m3.q
    public long E() {
        DragLayer dragLayer;
        Folder folder = this.f16619l;
        Launcher launcher = folder.f16871q;
        if (launcher != null) {
            dragLayer = launcher.getDragLayer();
        } else {
            dragLayer = null;
        }
        if (dragLayer != null) {
            if (dragLayer.isBackdropTarget(folder) || dragLayer.isOverlayUnderlyingFolder(folder)) {
                return dragLayer.getFolderBackdropGeneration();
            }
            return 0L;
        }
        return 0L;
    }

    @Override // m3.q
    public boolean G() {
        DragLayer dragLayer;
        Launcher launcher = this.f16619l.f16871q;
        if (launcher != null) {
            dragLayer = launcher.getDragLayer();
        } else {
            dragLayer = null;
        }
        if (Launcher.isUseLiquidGlass && dragLayer != null) {
            if ((dragLayer.isBackdropTarget(this.f16619l) || dragLayer.isOverlayUnderlyingFolder(this.f16619l)) && !dragLayer.isRecordingBackdrop() && dragLayer.hasValidFolderBackdropNode()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // m3.q
    public View i() {
        Launcher launcher = this.f16619l.f16871q;
        if (launcher != null) {
            return launcher.getDragLayer();
        }
        return null;
    }

    @Override // com.luutinhit.launcher6.I2
    public void j(RunnableC1550a runnableC1550a) {
        int i6;
        int i7;
        boolean z5;
        int width;
        switch (this.f16618k) {
            case 2:
                Folder folder = this.f16619l;
                FolderPagedView folderPagedView = folder.f16875u;
                int i8 = folder.f16843L;
                int i9 = folder.f16841J;
                folderPagedView.z0();
                int nextPage = folderPagedView.getNextPage();
                int i10 = folderPagedView.f16911E0;
                int i11 = i9 / i10;
                int i12 = i9 % i10;
                int i13 = i8 % i10;
                int i14 = i8 / i10;
                if (i9 != i8) {
                    int i15 = -1;
                    if (i9 > i8) {
                        if (i14 < nextPage) {
                            i15 = nextPage * i10;
                            i13 = 0;
                        } else {
                            i8 = -1;
                        }
                        i7 = 1;
                    } else {
                        if (i14 > nextPage) {
                            i6 = ((nextPage + 1) * i10) - 1;
                            i13 = i10 - 1;
                        } else {
                            i8 = -1;
                            i6 = -1;
                        }
                        i15 = i6;
                        i7 = -1;
                    }
                    while (i8 != i15) {
                        int i16 = i8 + i7;
                        int i17 = i16 / i10;
                        int i18 = i16 % i10;
                        int i19 = folderPagedView.f16913G0;
                        int i20 = i18 % i19;
                        int i21 = i18 / i19;
                        CellLayout cellLayout = (CellLayout) folderPagedView.getChildAt(i17);
                        View e = cellLayout.f16637M.e(i20, i21);
                        if (e != null) {
                            if (nextPage != i17) {
                                cellLayout.removeView(e);
                                folderPagedView.w0(e, (W2) e.getTag(), i8);
                            } else {
                                Q0 q02 = new Q0(folderPagedView, e, e.getTranslationX(), i8);
                                ViewPropertyAnimator animate = e.animate();
                                if (i7 > 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z5 ^ folderPagedView.f16919y0) {
                                    width = -e.getWidth();
                                } else {
                                    width = e.getWidth();
                                }
                                animate.translationXBy(width).setDuration(230L).setStartDelay(0L).withEndAction(q02);
                                folderPagedView.f16908B0.put(e, q02);
                            }
                        }
                        i8 = i16;
                    }
                    if ((i12 - i13) * i7 > 0) {
                        CellLayout cellLayout2 = (CellLayout) folderPagedView.getChildAt(nextPage);
                        float f6 = 30.0f;
                        int i22 = 0;
                        while (i13 != i12) {
                            int i23 = i13 + i7;
                            int i24 = folderPagedView.f16913G0;
                            View e4 = cellLayout2.f16637M.e(i23 % i24, i23 / i24);
                            if (e4 != null) {
                                ((AbstractC1584i1) e4.getTag()).f18367u -= i7;
                            }
                            int i25 = folderPagedView.f16913G0;
                            CellLayout cellLayout3 = cellLayout2;
                            if (cellLayout3.c(e4, i13 % i25, i13 / i25, 230, i22, true, true)) {
                                i22 += (int) f6;
                                f6 *= 0.9f;
                            }
                            i13 = i23;
                            cellLayout2 = cellLayout3;
                        }
                    }
                }
                folder.f16843L = folder.f16841J;
                return;
            default:
                this.f16619l.M();
                return;
        }
    }

    @Override // m3.q
    public Bitmap r() {
        return this.f16619l.Z();
    }

    @Override // m3.q
    public float t() {
        return this.f16619l.f16837F;
    }

    @Override // m3.q
    public RenderNode y() {
        DragLayer dragLayer;
        Folder folder = this.f16619l;
        Launcher launcher = folder.f16871q;
        if (launcher != null) {
            dragLayer = launcher.getDragLayer();
        } else {
            dragLayer = null;
        }
        if (dragLayer == null || ((!dragLayer.isBackdropTarget(folder) && !dragLayer.isOverlayUnderlyingFolder(folder)) || dragLayer.isRecordingBackdrop())) {
            return null;
        }
        return dragLayer.getFolderBackdropNode();
    }
}
