package androidx.appcompat.app;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import k.AbstractC1845a;
import k.C1852h;
import l.InterfaceC1882i;
import l.MenuC1884k;
import m.C1922k;

/* loaded from: classes.dex */
public final class B extends AbstractC1845a implements InterfaceC1882i {

    /* renamed from: m, reason: collision with root package name */
    public final Context f4841m;

    /* renamed from: n, reason: collision with root package name */
    public final MenuC1884k f4842n;

    /* renamed from: o, reason: collision with root package name */
    public g2.g f4843o;

    /* renamed from: p, reason: collision with root package name */
    public WeakReference f4844p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C f4845q;

    public B(C c6, Context context, g2.g gVar) {
        this.f4845q = c6;
        this.f4841m = context;
        this.f4843o = gVar;
        MenuC1884k menuC1884k = new MenuC1884k(context);
        menuC1884k.f22200v = 1;
        this.f4842n = menuC1884k;
        menuC1884k.f22193o = this;
    }

    @Override // k.AbstractC1845a
    public final void a() {
        C c6 = this.f4845q;
        if (c6.f4862q != this) {
            return;
        }
        if (c6.f4869x) {
            c6.f4863r = this;
            c6.f4864s = this.f4843o;
        } else {
            this.f4843o.M(this);
        }
        this.f4843o = null;
        c6.p0(false);
        ActionBarContextView actionBarContextView = c6.f4859n;
        if (actionBarContextView.f5069u == null) {
            actionBarContextView.e();
        }
        c6.f4856k.setHideOnContentScrollEnabled(c6.f4850C);
        c6.f4862q = null;
    }

    @Override // l.InterfaceC1882i
    public final boolean b(MenuC1884k menuC1884k, MenuItem menuItem) {
        g2.g gVar = this.f4843o;
        if (gVar != null) {
            return ((androidx.work.impl.constraints.trackers.h) gVar.f21504l).n(this, menuItem);
        }
        return false;
    }

    @Override // k.AbstractC1845a
    public final View c() {
        WeakReference weakReference = this.f4844p;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // k.AbstractC1845a
    public final MenuC1884k d() {
        return this.f4842n;
    }

    @Override // k.AbstractC1845a
    public final MenuInflater e() {
        return new C1852h(this.f4841m);
    }

    @Override // k.AbstractC1845a
    public final CharSequence f() {
        return this.f4845q.f4859n.getSubtitle();
    }

    @Override // k.AbstractC1845a
    public final CharSequence g() {
        return this.f4845q.f4859n.getTitle();
    }

    @Override // k.AbstractC1845a
    public final void h() {
        if (this.f4845q.f4862q != this) {
            return;
        }
        MenuC1884k menuC1884k = this.f4842n;
        menuC1884k.w();
        try {
            this.f4843o.O(this, menuC1884k);
        } finally {
            menuC1884k.v();
        }
    }

    @Override // k.AbstractC1845a
    public final boolean i() {
        return this.f4845q.f4859n.f5057C;
    }

    @Override // k.AbstractC1845a
    public final void j(View view) {
        this.f4845q.f4859n.setCustomView(view);
        this.f4844p = new WeakReference(view);
    }

    @Override // k.AbstractC1845a
    public final void k(int i6) {
        l(this.f4845q.f4854i.getResources().getString(i6));
    }

    @Override // k.AbstractC1845a
    public final void l(CharSequence charSequence) {
        this.f4845q.f4859n.setSubtitle(charSequence);
    }

    @Override // k.AbstractC1845a
    public final void m(int i6) {
        n(this.f4845q.f4854i.getResources().getString(i6));
    }

    @Override // k.AbstractC1845a
    public final void n(CharSequence charSequence) {
        this.f4845q.f4859n.setTitle(charSequence);
    }

    @Override // k.AbstractC1845a
    public final void o(boolean z5) {
        this.f21896l = z5;
        this.f4845q.f4859n.setTitleOptional(z5);
    }

    @Override // l.InterfaceC1882i
    public final void u(MenuC1884k menuC1884k) {
        if (this.f4843o != null) {
            h();
            C1922k c1922k = this.f4845q.f4859n.f5062n;
            if (c1922k != null) {
                c1922k.n();
            }
        }
    }
}
