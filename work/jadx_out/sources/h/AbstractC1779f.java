package h;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.support.v4.media.session.i;
import com.google.android.gms.ads.internal.util.G;

/* renamed from: h.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1779f extends Drawable implements Drawable.Callback {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f21575w = 0;

    /* renamed from: k, reason: collision with root package name */
    public C1775b f21576k;

    /* renamed from: l, reason: collision with root package name */
    public Rect f21577l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f21578m;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f21579n;

    /* renamed from: o, reason: collision with root package name */
    public int f21580o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f21581p;

    /* renamed from: q, reason: collision with root package name */
    public int f21582q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f21583r;

    /* renamed from: s, reason: collision with root package name */
    public G f21584s;

    /* renamed from: t, reason: collision with root package name */
    public long f21585t;

    /* renamed from: u, reason: collision with root package name */
    public long f21586u;

    /* renamed from: v, reason: collision with root package name */
    public C0.b f21587v;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z5) {
        boolean z6;
        Drawable drawable;
        boolean z7 = true;
        this.f21581p = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f21578m;
        if (drawable2 != null) {
            long j6 = this.f21585t;
            if (j6 != 0) {
                if (j6 <= uptimeMillis) {
                    drawable2.setAlpha(this.f21580o);
                    this.f21585t = 0L;
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j6 - uptimeMillis) * 255)) / this.f21576k.f21561y)) * this.f21580o) / 255);
                    z6 = true;
                    drawable = this.f21579n;
                    if (drawable == null) {
                        long j7 = this.f21586u;
                        if (j7 != 0) {
                            if (j7 <= uptimeMillis) {
                                drawable.setVisible(false, false);
                                this.f21579n = null;
                                this.f21586u = 0L;
                            } else {
                                drawable.setAlpha(((((int) ((j7 - uptimeMillis) * 255)) / this.f21576k.f21562z) * this.f21580o) / 255);
                                if (z5 && z7) {
                                    scheduleSelf(this.f21584s, uptimeMillis + 16);
                                    return;
                                }
                                return;
                            }
                        }
                    } else {
                        this.f21586u = 0L;
                    }
                    z7 = z6;
                    if (z5) {
                        return;
                    } else {
                        return;
                    }
                }
            }
        } else {
            this.f21585t = 0L;
        }
        z6 = false;
        drawable = this.f21579n;
        if (drawable == null) {
        }
        z7 = z6;
        if (z5) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        C1775b c1775b = this.f21576k;
        if (theme != null) {
            c1775b.c();
            int i6 = c1775b.f21544h;
            Drawable[] drawableArr = c1775b.g;
            for (int i7 = 0; i7 < i6; i7++) {
                Drawable drawable = drawableArr[i7];
                if (drawable != null && drawable.canApplyTheme()) {
                    drawableArr[i7].applyTheme(theme);
                    c1775b.e |= drawableArr[i7].getChangingConfigurations();
                }
            }
            Resources resources = theme.getResources();
            if (resources != null) {
                c1775b.f21540b = resources;
                int i8 = resources.getDisplayMetrics().densityDpi;
                if (i8 == 0) {
                    i8 = 160;
                }
                int i9 = c1775b.f21541c;
                c1775b.f21541c = i8;
                if (i9 != i8) {
                    c1775b.f21549m = false;
                    c1775b.f21546j = false;
                    return;
                }
                return;
            }
            return;
        }
        c1775b.getClass();
    }

    public final void b(Drawable drawable) {
        if (this.f21587v == null) {
            this.f21587v = new C0.b();
        }
        C0.b bVar = this.f21587v;
        bVar.f665l = drawable.getCallback();
        drawable.setCallback(bVar);
        try {
            if (this.f21576k.f21561y <= 0 && this.f21581p) {
                drawable.setAlpha(this.f21580o);
            }
            C1775b c1775b = this.f21576k;
            if (c1775b.f21531C) {
                drawable.setColorFilter(c1775b.f21530B);
            } else {
                if (c1775b.f21534F) {
                    drawable.setTintList(c1775b.f21532D);
                }
                C1775b c1775b2 = this.f21576k;
                if (c1775b2.f21535G) {
                    drawable.setTintMode(c1775b2.f21533E);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f21576k.f21559w);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                i.J(drawable, i.p(this));
            }
            drawable.setAutoMirrored(this.f21576k.f21529A);
            Rect rect = this.f21577l;
            if (rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
            C0.b bVar2 = this.f21587v;
            Drawable.Callback callback = (Drawable.Callback) bVar2.f665l;
            bVar2.f665l = null;
            drawable.setCallback(callback);
        } catch (Throwable th) {
            C0.b bVar3 = this.f21587v;
            Drawable.Callback callback2 = (Drawable.Callback) bVar3.f665l;
            bVar3.f665l = null;
            drawable.setCallback(callback2);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(int i6) {
        G g;
        if (i6 == this.f21582q) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f21576k.f21562z > 0) {
            Drawable drawable = this.f21579n;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f21578m;
            if (drawable2 != null) {
                this.f21579n = drawable2;
                this.f21586u = this.f21576k.f21562z + uptimeMillis;
            } else {
                this.f21579n = null;
                this.f21586u = 0L;
            }
        } else {
            Drawable drawable3 = this.f21578m;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i6 >= 0) {
            C1775b c1775b = this.f21576k;
            if (i6 < c1775b.f21544h) {
                Drawable d6 = c1775b.d(i6);
                this.f21578m = d6;
                this.f21582q = i6;
                if (d6 != null) {
                    int i7 = this.f21576k.f21561y;
                    if (i7 > 0) {
                        this.f21585t = uptimeMillis + i7;
                    }
                    b(d6);
                }
                if (this.f21585t == 0 || this.f21586u != 0) {
                    g = this.f21584s;
                    if (g != null) {
                        this.f21584s = new G(7, (C1778e) this);
                    } else {
                        unscheduleSelf(g);
                    }
                    a(true);
                }
                invalidateSelf();
                return true;
            }
        }
        this.f21578m = null;
        this.f21582q = -1;
        if (this.f21585t == 0) {
        }
        g = this.f21584s;
        if (g != null) {
        }
        a(true);
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        return this.f21576k.canApplyTheme();
    }

    public abstract void d(C1775b c1775b);

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f21578m;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f21579n;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f21580o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f21576k.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        boolean z5;
        C1775b c1775b = this.f21576k;
        if (c1775b.f21557u) {
            z5 = c1775b.f21558v;
        } else {
            c1775b.c();
            c1775b.f21557u = true;
            int i6 = c1775b.f21544h;
            Drawable[] drawableArr = c1775b.g;
            int i7 = 0;
            while (true) {
                if (i7 < i6) {
                    if (drawableArr[i7].getConstantState() == null) {
                        c1775b.f21558v = false;
                        z5 = false;
                        break;
                    }
                    i7++;
                } else {
                    c1775b.f21558v = true;
                    z5 = true;
                    break;
                }
            }
        }
        if (z5) {
            this.f21576k.f21542d = getChangingConfigurations();
            return this.f21576k;
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f21578m;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f21577l;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        C1775b c1775b = this.f21576k;
        if (c1775b.f21548l) {
            if (!c1775b.f21549m) {
                c1775b.b();
            }
            return c1775b.f21551o;
        }
        Drawable drawable = this.f21578m;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        C1775b c1775b = this.f21576k;
        if (c1775b.f21548l) {
            if (!c1775b.f21549m) {
                c1775b.b();
            }
            return c1775b.f21550n;
        }
        Drawable drawable = this.f21578m;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        C1775b c1775b = this.f21576k;
        if (c1775b.f21548l) {
            if (!c1775b.f21549m) {
                c1775b.b();
            }
            return c1775b.f21553q;
        }
        Drawable drawable = this.f21578m;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        C1775b c1775b = this.f21576k;
        if (c1775b.f21548l) {
            if (!c1775b.f21549m) {
                c1775b.b();
            }
            return c1775b.f21552p;
        }
        Drawable drawable = this.f21578m;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f21578m;
        int i6 = -2;
        if (drawable != null && drawable.isVisible()) {
            C1775b c1775b = this.f21576k;
            if (c1775b.f21554r) {
                return c1775b.f21555s;
            }
            c1775b.c();
            int i7 = c1775b.f21544h;
            Drawable[] drawableArr = c1775b.g;
            if (i7 > 0) {
                i6 = drawableArr[0].getOpacity();
            }
            for (int i8 = 1; i8 < i7; i8++) {
                i6 = Drawable.resolveOpacity(i6, drawableArr[i8].getOpacity());
            }
            c1775b.f21555s = i6;
            c1775b.f21554r = true;
        }
        return i6;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Drawable drawable = this.f21578m;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        C1775b c1775b = this.f21576k;
        boolean z5 = false;
        Rect rect2 = null;
        if (!c1775b.f21545i) {
            Rect rect3 = c1775b.f21547k;
            if (rect3 == null && !c1775b.f21546j) {
                c1775b.c();
                Rect rect4 = new Rect();
                int i6 = c1775b.f21544h;
                Drawable[] drawableArr = c1775b.g;
                for (int i7 = 0; i7 < i6; i7++) {
                    if (drawableArr[i7].getPadding(rect4)) {
                        if (rect2 == null) {
                            rect2 = new Rect(0, 0, 0, 0);
                        }
                        int i8 = rect4.left;
                        if (i8 > rect2.left) {
                            rect2.left = i8;
                        }
                        int i9 = rect4.top;
                        if (i9 > rect2.top) {
                            rect2.top = i9;
                        }
                        int i10 = rect4.right;
                        if (i10 > rect2.right) {
                            rect2.right = i10;
                        }
                        int i11 = rect4.bottom;
                        if (i11 > rect2.bottom) {
                            rect2.bottom = i11;
                        }
                    }
                }
                c1775b.f21546j = true;
                c1775b.f21547k = rect2;
            } else {
                rect2 = rect3;
            }
        }
        if (rect2 != null) {
            rect.set(rect2);
            if ((rect2.left | rect2.top | rect2.bottom | rect2.right) != 0) {
                z5 = true;
            }
        } else {
            Drawable drawable = this.f21578m;
            if (drawable != null) {
                z5 = drawable.getPadding(rect);
            } else {
                z5 = super.getPadding(rect);
            }
        }
        if (this.f21576k.f21529A && i.p(this) == 1) {
            int i12 = rect.left;
            rect.left = rect.right;
            rect.right = i12;
        }
        return z5;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        C1775b c1775b = this.f21576k;
        if (c1775b != null) {
            c1775b.f21554r = false;
            c1775b.f21556t = false;
        }
        if (drawable == this.f21578m && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.f21576k.f21529A;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z5;
        Drawable drawable = this.f21579n;
        boolean z6 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f21579n = null;
            z5 = true;
        } else {
            z5 = false;
        }
        Drawable drawable2 = this.f21578m;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f21581p) {
                this.f21578m.setAlpha(this.f21580o);
            }
        }
        if (this.f21586u != 0) {
            this.f21586u = 0L;
            z5 = true;
        }
        if (this.f21585t != 0) {
            this.f21585t = 0L;
        } else {
            z6 = z5;
        }
        if (z6) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f21583r && super.mutate() == this) {
            C1778e c1778e = (C1778e) this;
            C1775b c1775b = new C1775b(c1778e.f21574z, c1778e, null);
            c1775b.f21537I = c1775b.f21537I.clone();
            c1775b.f21538J = c1775b.f21538J.clone();
            d(c1775b);
            this.f21583r = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f21579n;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f21578m;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i6) {
        boolean z5;
        C1775b c1775b = this.f21576k;
        int i7 = this.f21582q;
        int i8 = c1775b.f21544h;
        Drawable[] drawableArr = c1775b.g;
        boolean z6 = false;
        for (int i9 = 0; i9 < i8; i9++) {
            Drawable drawable = drawableArr[i9];
            if (drawable != null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    z5 = i.J(drawable, i6);
                } else {
                    z5 = false;
                }
                if (i9 == i7) {
                    z6 = z5;
                }
            }
        }
        c1775b.f21560x = i6;
        return z6;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i6) {
        Drawable drawable = this.f21579n;
        if (drawable != null) {
            return drawable.setLevel(i6);
        }
        Drawable drawable2 = this.f21578m;
        if (drawable2 != null) {
            return drawable2.setLevel(i6);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        if (drawable == this.f21578m && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        if (!this.f21581p || this.f21580o != i6) {
            this.f21581p = true;
            this.f21580o = i6;
            Drawable drawable = this.f21578m;
            if (drawable != null) {
                if (this.f21585t == 0) {
                    drawable.setAlpha(i6);
                } else {
                    a(false);
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z5) {
        C1775b c1775b = this.f21576k;
        if (c1775b.f21529A != z5) {
            c1775b.f21529A = z5;
            Drawable drawable = this.f21578m;
            if (drawable != null) {
                drawable.setAutoMirrored(z5);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        C1775b c1775b = this.f21576k;
        c1775b.f21531C = true;
        if (c1775b.f21530B != colorFilter) {
            c1775b.f21530B = colorFilter;
            Drawable drawable = this.f21578m;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z5) {
        C1775b c1775b = this.f21576k;
        if (c1775b.f21559w != z5) {
            c1775b.f21559w = z5;
            Drawable drawable = this.f21578m;
            if (drawable != null) {
                drawable.setDither(z5);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f6, float f7) {
        Drawable drawable = this.f21578m;
        if (drawable != null) {
            drawable.setHotspot(f6, f7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i6, int i7, int i8, int i9) {
        Rect rect = this.f21577l;
        if (rect == null) {
            this.f21577l = new Rect(i6, i7, i8, i9);
        } else {
            rect.set(i6, i7, i8, i9);
        }
        Drawable drawable = this.f21578m;
        if (drawable != null) {
            drawable.setHotspotBounds(i6, i7, i8, i9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        C1775b c1775b = this.f21576k;
        c1775b.f21534F = true;
        if (c1775b.f21532D != colorStateList) {
            c1775b.f21532D = colorStateList;
            this.f21578m.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        C1775b c1775b = this.f21576k;
        c1775b.f21535G = true;
        if (c1775b.f21533E != mode) {
            c1775b.f21533E = mode;
            this.f21578m.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        Drawable drawable = this.f21579n;
        if (drawable != null) {
            drawable.setVisible(z5, z6);
        }
        Drawable drawable2 = this.f21578m;
        if (drawable2 != null) {
            drawable2.setVisible(z5, z6);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable == this.f21578m && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }
}
