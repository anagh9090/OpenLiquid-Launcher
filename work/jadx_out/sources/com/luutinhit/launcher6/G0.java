package com.luutinhit.launcher6;

import android.view.ViewParent;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class G0 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ H0 f16928k;

    public G0(H0 h02) {
        this.f16928k = h02;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        H0 h02 = this.f16928k;
        h02.k();
        Folder folder = h02.f16966O0;
        if (folder.isAttachedToWindow()) {
            ViewParent parent = folder.getParent();
            if (parent instanceof DragLayer) {
                DragLayer dragLayer = (DragLayer) parent;
                if (folder.f16844M == 1 && !h02.f16963N) {
                    h02.b(dragLayer);
                }
            }
        }
        return true;
    }
}
