package com.luutinhit.launcher6;

import android.content.ComponentName;
import android.content.Context;
import android.util.AttributeSet;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public class InfoDropTarget extends ButtonDropTarget {
    public InfoDropTarget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static void A(Launcher launcher, Object obj) {
        ComponentName componentName;
        com.luutinhit.launcher6.compat.q b2;
        if (obj instanceof C1558c) {
            componentName = ((C1558c) obj).f17842E;
        } else if (obj instanceof W2) {
            componentName = ((W2) obj).f17428B.getComponent();
        } else if (obj instanceof Q2) {
            componentName = ((Q2) obj).f17314B;
        } else {
            componentName = null;
        }
        if (obj instanceof AbstractC1584i1) {
            b2 = ((AbstractC1584i1) obj).f18356A;
        } else {
            b2 = com.luutinhit.launcher6.compat.q.b();
        }
        if (componentName != null) {
            launcher.startApplicationDetailsActivity(componentName, b2);
        }
    }

    public static boolean D(Object obj) {
        boolean z5;
        if (!(obj instanceof C1558c) && !(obj instanceof Q2)) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (obj instanceof W2) {
            W2 w22 = (W2) obj;
            if (T1.b().e.f18278b) {
                if (w22.f18358l == 0) {
                    return true;
                }
                return false;
            }
        }
        return z5;
    }

    @Override // com.luutinhit.launcher6.ButtonDropTarget, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f16607q = getResources().getColor(R.color.info_target_hover_tint);
        setDrawable(R.drawable.ic_info_launcher);
    }

    @Override // com.luutinhit.launcher6.ButtonDropTarget
    public final void x(C1636p0 c1636p0) {
        A(this.f16601k, c1636p0.g);
    }

    @Override // com.luutinhit.launcher6.ButtonDropTarget
    public final boolean y(InterfaceC1624m0 interfaceC1624m0, Object obj) {
        if (interfaceC1624m0.r()) {
            getContext();
            if (D(obj)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
