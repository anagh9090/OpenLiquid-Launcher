package com.luutinhit.launcher6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.luutinhit.launcher6.util.DeleteCircleView;
import java.util.Objects;

/* loaded from: classes.dex */
public final class L0 extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17110k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ M0 f17111l;

    public /* synthetic */ L0(M0 m02, int i6) {
        this.f17110k = i6;
        this.f17111l = m02;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f17110k) {
            case 1:
                M0 m02 = this.f17111l;
                try {
                    FolderIcon folderIcon = m02.e;
                    if (folderIcon != null) {
                        folderIcon.f16892W0.getIconView().setVisibility(0);
                    }
                    CellLayout cellLayout = m02.f17175c;
                    if (cellLayout != null) {
                        Objects.toString(m02);
                        cellLayout.f16625A.remove(m02);
                        cellLayout.invalidate();
                        CellLayout cellLayout2 = m02.f17175c;
                        m02.f17175c.getShortcutsAndWidgets().q(cellLayout2.f16637M.e(m02.f17173a, m02.f17174b));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
            default:
                super.onAnimationEnd(animator);
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f17110k) {
            case 0:
                M0 m02 = this.f17111l;
                FolderIcon folderIcon = m02.e;
                if (folderIcon != null) {
                    folderIcon.f16892W0.getIconView().setVisibility(4);
                }
                CellLayout cellLayout = m02.f17175c;
                if (cellLayout != null) {
                    View e = cellLayout.f16637M.e(m02.f17173a, m02.f17174b);
                    V2 shortcutsAndWidgets = m02.f17175c.getShortcutsAndWidgets();
                    shortcutsAndWidgets.getClass();
                    if (e instanceof BubbleTextView) {
                        ((BubbleTextView) e).f16589i1.b(8, true);
                    } else if (e instanceof C1553a2) {
                        DeleteCircleView deleteCircleView = ((C1553a2) e).f17569r;
                        Objects.toString(deleteCircleView);
                        if (deleteCircleView != null) {
                            deleteCircleView.b(8, true);
                        }
                    }
                    ((ValueAnimator) shortcutsAndWidgets.f17414x.get(e)).end();
                    ((ValueAnimator) shortcutsAndWidgets.f17415y.get(e)).start();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
