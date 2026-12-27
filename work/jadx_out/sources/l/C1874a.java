package l;

import O.AbstractC0070c;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: l.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1874a implements J.a {

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f22120k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f22121l;

    /* renamed from: m, reason: collision with root package name */
    public Intent f22122m;

    /* renamed from: n, reason: collision with root package name */
    public char f22123n;

    /* renamed from: o, reason: collision with root package name */
    public int f22124o;

    /* renamed from: p, reason: collision with root package name */
    public char f22125p;

    /* renamed from: q, reason: collision with root package name */
    public int f22126q;

    /* renamed from: r, reason: collision with root package name */
    public Drawable f22127r;

    /* renamed from: s, reason: collision with root package name */
    public Context f22128s;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f22129t;

    /* renamed from: u, reason: collision with root package name */
    public CharSequence f22130u;

    /* renamed from: v, reason: collision with root package name */
    public ColorStateList f22131v;

    /* renamed from: w, reason: collision with root package name */
    public PorterDuff.Mode f22132w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f22133x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f22134y;

    /* renamed from: z, reason: collision with root package name */
    public int f22135z;

    @Override // J.a
    public final AbstractC0070c a() {
        return null;
    }

    @Override // J.a
    public final J.a b(AbstractC0070c abstractC0070c) {
        throw new UnsupportedOperationException();
    }

    public final void c() {
        Drawable drawable = this.f22127r;
        if (drawable != null) {
            if (this.f22133x || this.f22134y) {
                Drawable R5 = android.support.v4.media.session.i.R(drawable);
                this.f22127r = R5;
                Drawable mutate = R5.mutate();
                this.f22127r = mutate;
                if (this.f22133x) {
                    mutate.setTintList(this.f22131v);
                }
                if (this.f22134y) {
                    this.f22127r.setTintMode(this.f22132w);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // J.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f22126q;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f22125p;
    }

    @Override // J.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f22129t;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f22127r;
    }

    @Override // J.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f22131v;
    }

    @Override // J.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f22132w;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f22122m;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // J.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f22124o;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f22123n;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f22120k;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f22121l;
        if (charSequence != null) {
            return charSequence;
        }
        return this.f22120k;
    }

    @Override // J.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f22130u;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        if ((this.f22135z & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        if ((this.f22135z & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        if ((this.f22135z & 16) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        if ((this.f22135z & 8) == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6) {
        this.f22125p = Character.toLowerCase(c6);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z5) {
        this.f22135z = (z5 ? 1 : 0) | (this.f22135z & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z5) {
        int i6;
        int i7 = this.f22135z & (-3);
        if (z5) {
            i6 = 2;
        } else {
            i6 = 0;
        }
        this.f22135z = i6 | i7;
        return this;
    }

    @Override // J.a, android.view.MenuItem
    public final J.a setContentDescription(CharSequence charSequence) {
        this.f22129t = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z5) {
        int i6;
        int i7 = this.f22135z & (-17);
        if (z5) {
            i6 = 16;
        } else {
            i6 = 0;
        }
        this.f22135z = i6 | i7;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f22127r = drawable;
        c();
        return this;
    }

    @Override // J.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f22131v = colorStateList;
        this.f22133x = true;
        c();
        return this;
    }

    @Override // J.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f22132w = mode;
        this.f22134y = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f22122m = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6) {
        this.f22123n = c6;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c7) {
        this.f22123n = c6;
        this.f22125p = Character.toLowerCase(c7);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f22120k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f22121l = charSequence;
        return this;
    }

    @Override // J.a, android.view.MenuItem
    public final J.a setTooltipText(CharSequence charSequence) {
        this.f22130u = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z5) {
        int i6 = 8;
        int i7 = this.f22135z & 8;
        if (z5) {
            i6 = 0;
        }
        this.f22135z = i7 | i6;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // J.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6, int i6) {
        this.f22125p = Character.toLowerCase(c6);
        this.f22126q = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f22129t = charSequence;
        return this;
    }

    @Override // J.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6, int i6) {
        this.f22123n = c6;
        this.f22124o = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i6) {
        this.f22120k = this.f22128s.getResources().getString(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f22130u = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i6) {
        this.f22127r = this.f22128s.getDrawable(i6);
        c();
        return this;
    }

    @Override // J.a, android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c7, int i6, int i7) {
        this.f22123n = c6;
        this.f22124o = KeyEvent.normalizeMetaState(i6);
        this.f22125p = Character.toLowerCase(c7);
        this.f22126q = KeyEvent.normalizeMetaState(i7);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i6) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i6) {
        return this;
    }
}
