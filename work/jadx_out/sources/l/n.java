package l;

import O.AbstractC0070c;
import android.view.ActionProvider;
import android.view.View;

/* loaded from: classes.dex */
public final class n extends AbstractC0070c implements ActionProvider.VisibilityListener {

    /* renamed from: b, reason: collision with root package name */
    public final ActionProvider f22237b;

    /* renamed from: c, reason: collision with root package name */
    public androidx.media.j f22238c;

    public n(r rVar, ActionProvider actionProvider) {
        this.f22237b = actionProvider;
    }

    @Override // O.AbstractC0070c
    public final boolean a() {
        return this.f22237b.hasSubMenu();
    }

    @Override // O.AbstractC0070c
    public final boolean b() {
        return this.f22237b.isVisible();
    }

    @Override // O.AbstractC0070c
    public final View c() {
        return this.f22237b.onCreateActionView();
    }

    @Override // O.AbstractC0070c
    public final View d(m mVar) {
        return this.f22237b.onCreateActionView(mVar);
    }

    @Override // O.AbstractC0070c
    public final boolean e() {
        return this.f22237b.onPerformDefaultAction();
    }

    @Override // O.AbstractC0070c
    public final void f(SubMenuC1873C subMenuC1873C) {
        this.f22237b.onPrepareSubMenu(subMenuC1873C);
    }

    @Override // O.AbstractC0070c
    public final boolean g() {
        return this.f22237b.overridesItemVisibility();
    }

    @Override // O.AbstractC0070c
    public final void h(androidx.media.j jVar) {
        this.f22238c = jVar;
        this.f22237b.setVisibilityListener(this);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z5) {
        androidx.media.j jVar = this.f22238c;
        if (jVar != null) {
            MenuC1884k menuC1884k = ((m) jVar.f6352l).f22234x;
            menuC1884k.f22196r = true;
            menuC1884k.p(true);
        }
    }
}
