package k;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import l.z;

/* renamed from: k.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1849e extends ActionMode {

    /* renamed from: a, reason: collision with root package name */
    public final Context f21907a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1845a f21908b;

    public C1849e(Context context, AbstractC1845a abstractC1845a) {
        this.f21907a = context;
        this.f21908b = abstractC1845a;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f21908b.a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f21908b.c();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new z(this.f21907a, this.f21908b.d());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f21908b.e();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f21908b.f();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f21908b.f21895k;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f21908b.g();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f21908b.f21896l;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f21908b.h();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f21908b.i();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f21908b.j(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f21908b.l(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f21908b.f21895k = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f21908b.n(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z5) {
        this.f21908b.o(z5);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i6) {
        this.f21908b.k(i6);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i6) {
        this.f21908b.m(i6);
    }
}
