package l;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import m.AbstractViewOnTouchListenerC1915g0;
import m.C1912f;
import m.C1914g;
import m.C1918i;
import m.C1922k;
import m.C1941u;

/* renamed from: l.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1875b extends AbstractViewOnTouchListenerC1915g0 {

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f22136t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ View f22137u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1875b(View view, View view2, int i6) {
        super(view2);
        this.f22136t = i6;
        this.f22137u = view;
    }

    @Override // m.AbstractViewOnTouchListenerC1915g0
    public final InterfaceC1871A b() {
        C1912f c1912f;
        switch (this.f22136t) {
            case 0:
                AbstractC1876c abstractC1876c = ((ActionMenuItemView) this.f22137u).f5022v;
                if (abstractC1876c != null && (c1912f = ((C1914g) abstractC1876c).f22511a.f22532E) != null) {
                    return c1912f.a();
                }
                return null;
            case 1:
                C1912f c1912f2 = ((C1918i) this.f22137u).f22523n.f22531D;
                if (c1912f2 == null) {
                    return null;
                }
                return c1912f2.a();
            default:
                return ((C1941u) this.f22137u).getListPopupWindow();
        }
    }

    @Override // m.AbstractViewOnTouchListenerC1915g0
    public final boolean e() {
        InterfaceC1871A b2;
        switch (this.f22136t) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f22137u;
                InterfaceC1883j interfaceC1883j = actionMenuItemView.f5020t;
                if (interfaceC1883j != null && interfaceC1883j.b(actionMenuItemView.f5017q) && (b2 = b()) != null && b2.a()) {
                    return true;
                }
                return false;
            case 1:
                ((C1918i) this.f22137u).f22523n.n();
                return true;
            default:
                C1941u c1941u = (C1941u) this.f22137u;
                if (!c1941u.b() && c1941u.f22642z) {
                    c1941u.f22640x = false;
                    c1941u.c(c1941u.f22641y);
                    return true;
                }
                return true;
        }
    }

    @Override // m.AbstractViewOnTouchListenerC1915g0
    public boolean f() {
        switch (this.f22136t) {
            case 1:
                C1922k c1922k = ((C1918i) this.f22137u).f22523n;
                if (c1922k.f22533F != null) {
                    return false;
                }
                c1922k.c();
                return true;
            case 2:
                ((C1941u) this.f22137u).a();
                return true;
            default:
                return super.f();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1875b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f22136t = 0;
        this.f22137u = actionMenuItemView;
    }
}
