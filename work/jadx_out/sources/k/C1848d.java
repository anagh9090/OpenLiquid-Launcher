package k;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import l.InterfaceC1882i;
import l.MenuC1884k;
import m.C1922k;

/* renamed from: k.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1848d extends AbstractC1845a implements InterfaceC1882i {

    /* renamed from: m, reason: collision with root package name */
    public Context f21901m;

    /* renamed from: n, reason: collision with root package name */
    public ActionBarContextView f21902n;

    /* renamed from: o, reason: collision with root package name */
    public g2.g f21903o;

    /* renamed from: p, reason: collision with root package name */
    public WeakReference f21904p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f21905q;

    /* renamed from: r, reason: collision with root package name */
    public MenuC1884k f21906r;

    @Override // k.AbstractC1845a
    public final void a() {
        if (this.f21905q) {
            return;
        }
        this.f21905q = true;
        this.f21903o.M(this);
    }

    @Override // l.InterfaceC1882i
    public final boolean b(MenuC1884k menuC1884k, MenuItem menuItem) {
        return ((androidx.work.impl.constraints.trackers.h) this.f21903o.f21504l).n(this, menuItem);
    }

    @Override // k.AbstractC1845a
    public final View c() {
        WeakReference weakReference = this.f21904p;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // k.AbstractC1845a
    public final MenuC1884k d() {
        return this.f21906r;
    }

    @Override // k.AbstractC1845a
    public final MenuInflater e() {
        return new C1852h(this.f21902n.getContext());
    }

    @Override // k.AbstractC1845a
    public final CharSequence f() {
        return this.f21902n.getSubtitle();
    }

    @Override // k.AbstractC1845a
    public final CharSequence g() {
        return this.f21902n.getTitle();
    }

    @Override // k.AbstractC1845a
    public final void h() {
        this.f21903o.O(this, this.f21906r);
    }

    @Override // k.AbstractC1845a
    public final boolean i() {
        return this.f21902n.f5057C;
    }

    @Override // k.AbstractC1845a
    public final void j(View view) {
        WeakReference weakReference;
        this.f21902n.setCustomView(view);
        if (view != null) {
            weakReference = new WeakReference(view);
        } else {
            weakReference = null;
        }
        this.f21904p = weakReference;
    }

    @Override // k.AbstractC1845a
    public final void k(int i6) {
        l(this.f21901m.getString(i6));
    }

    @Override // k.AbstractC1845a
    public final void l(CharSequence charSequence) {
        this.f21902n.setSubtitle(charSequence);
    }

    @Override // k.AbstractC1845a
    public final void m(int i6) {
        n(this.f21901m.getString(i6));
    }

    @Override // k.AbstractC1845a
    public final void n(CharSequence charSequence) {
        this.f21902n.setTitle(charSequence);
    }

    @Override // k.AbstractC1845a
    public final void o(boolean z5) {
        this.f21896l = z5;
        this.f21902n.setTitleOptional(z5);
    }

    @Override // l.InterfaceC1882i
    public final void u(MenuC1884k menuC1884k) {
        h();
        C1922k c1922k = this.f21902n.f5062n;
        if (c1922k != null) {
            c1922k.n();
        }
    }
}
