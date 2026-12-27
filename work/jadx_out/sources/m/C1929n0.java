package m;

import android.content.Context;
import android.os.Build;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import l.MenuC1884k;

/* renamed from: m.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1929n0 extends C1923k0 implements InterfaceC1925l0 {

    /* renamed from: N, reason: collision with root package name */
    public static final Method f22590N;

    /* renamed from: M, reason: collision with root package name */
    public com.luutinhit.launcherios.activity.u f22591M;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f22590N = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    @Override // m.InterfaceC1925l0
    public final void j(MenuC1884k menuC1884k, l.m mVar) {
        com.luutinhit.launcherios.activity.u uVar = this.f22591M;
        if (uVar != null) {
            uVar.j(menuC1884k, mVar);
        }
    }

    @Override // m.C1923k0
    public final C1909d0 p(Context context, boolean z5) {
        C1927m0 c1927m0 = new C1927m0(context, z5);
        c1927m0.setHoverListener(this);
        return c1927m0;
    }

    @Override // m.InterfaceC1925l0
    public final void q(MenuC1884k menuC1884k, l.m mVar) {
        com.luutinhit.launcherios.activity.u uVar = this.f22591M;
        if (uVar != null) {
            uVar.q(menuC1884k, mVar);
        }
    }
}
