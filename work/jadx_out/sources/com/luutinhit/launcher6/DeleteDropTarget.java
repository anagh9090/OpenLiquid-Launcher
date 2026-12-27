package com.luutinhit.launcher6;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public class DeleteDropTarget extends ButtonDropTarget {
    public DeleteDropTarget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static void A(Launcher launcher, AbstractC1584i1 abstractC1584i1, View view) {
        launcher.removeItem(view, abstractC1584i1, true);
        launcher.getWorkspace().t1();
        launcher.getDragLayer().announceForAccessibility(launcher.getString(R.string.item_removed));
    }

    public static boolean D(Object obj) {
        boolean z5;
        boolean z6 = obj instanceof W2;
        if (!z6 && !(obj instanceof C1557b2) && !(obj instanceof P0)) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z6) {
            W2 w22 = (W2) obj;
            if (T1.b().e.f18278b) {
                if (w22.f18358l != 1) {
                    return false;
                }
                return true;
            }
        }
        return z5;
    }

    @Override // com.luutinhit.launcher6.ButtonDropTarget, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f16607q = getResources().getColor(R.color.delete_target_hover_tint);
        setDrawable(R.drawable.ic_remove_launcher);
    }

    @Override // com.luutinhit.launcher6.ButtonDropTarget
    public final void x(C1636p0 c1636p0) {
        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) c1636p0.g;
        InterfaceC1624m0 interfaceC1624m0 = c1636p0.f19059h;
        if (!(interfaceC1624m0 instanceof Workspace) && !(interfaceC1624m0 instanceof Folder)) {
            return;
        }
        A(this.f16601k, abstractC1584i1, null);
    }

    @Override // com.luutinhit.launcher6.ButtonDropTarget
    public final boolean y(InterfaceC1624m0 interfaceC1624m0, Object obj) {
        if (interfaceC1624m0.t() && D(obj)) {
            return true;
        }
        return false;
    }
}
