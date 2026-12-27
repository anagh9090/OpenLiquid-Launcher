package com.luutinhit.launcher6;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.UserManager;
import android.util.AttributeSet;
import android.util.Pair;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public class UninstallDropTarget extends ButtonDropTarget {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f17380x = 0;

    public UninstallDropTarget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static Pair A(Object obj) {
        if (obj instanceof C1558c) {
            C1558c c1558c = (C1558c) obj;
            return Pair.create(c1558c.f17842E, Integer.valueOf(c1558c.f17844G));
        }
        if (obj instanceof W2) {
            W2 w22 = (W2) obj;
            ComponentName g = w22.g();
            if (w22.f18358l == 0 && g != null) {
                return Pair.create(g, Integer.valueOf(w22.f17437K));
            }
            return null;
        }
        return null;
    }

    public static boolean D(Launcher launcher, Object obj) {
        Pair A5 = A(obj);
        return launcher.startApplicationUninstallActivity((ComponentName) A5.first, ((Integer) A5.second).intValue(), ((AbstractC1584i1) obj).f18356A);
    }

    public static boolean F(Context context, Object obj) {
        if (f3.f18261n) {
            Bundle userRestrictions = ((UserManager) context.getSystemService("user")).getUserRestrictions();
            if (userRestrictions.getBoolean("no_control_apps", false) || userRestrictions.getBoolean("no_uninstall_apps", false)) {
                return false;
            }
        }
        Pair A5 = A(obj);
        if (A5 == null || (((Integer) A5.second).intValue() & 1) == 0) {
            return false;
        }
        return true;
    }

    @Override // com.luutinhit.launcher6.ButtonDropTarget, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f16607q = getResources().getColor(R.color.uninstall_target_hover_tint);
        setDrawable(R.drawable.ic_uninstall_launcher);
    }

    @Override // com.luutinhit.launcher6.ButtonDropTarget, com.luutinhit.launcher6.InterfaceC1640q0
    public final void s(C1636p0 c1636p0) {
        InterfaceC1624m0 interfaceC1624m0 = c1636p0.f19059h;
        if (interfaceC1624m0 instanceof b3) {
            ((b3) interfaceC1624m0).j();
        }
        super.s(c1636p0);
    }

    @Override // com.luutinhit.launcher6.ButtonDropTarget
    public final void x(C1636p0 c1636p0) {
        Pair A5 = A(c1636p0.g);
        Object obj = c1636p0.g;
        com.luutinhit.launcher6.compat.q qVar = ((AbstractC1584i1) obj).f18356A;
        if (D(this.f16601k, obj)) {
            this.f16601k.addOnResumeCallback(new F1.c(this, A5, qVar, c1636p0, 17, false));
        } else {
            InterfaceC1624m0 interfaceC1624m0 = c1636p0.f19059h;
            if (interfaceC1624m0 instanceof b3) {
                ((b3) interfaceC1624m0).w(false);
            }
        }
    }

    @Override // com.luutinhit.launcher6.ButtonDropTarget
    public final boolean y(InterfaceC1624m0 interfaceC1624m0, Object obj) {
        return F(getContext(), obj);
    }
}
