package I;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.support.v4.media.session.i;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class d extends Drawable implements Drawable.Callback, c, b {

    /* renamed from: q, reason: collision with root package name */
    public static final PorterDuff.Mode f1514q = PorterDuff.Mode.SRC_IN;

    /* renamed from: r, reason: collision with root package name */
    public static Method f1515r;

    /* renamed from: k, reason: collision with root package name */
    public int f1516k;

    /* renamed from: l, reason: collision with root package name */
    public PorterDuff.Mode f1517l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1518m;

    /* renamed from: n, reason: collision with root package name */
    public e f1519n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f1520o;

    /* renamed from: p, reason: collision with root package name */
    public Drawable f1521p;

    public final boolean a() {
        if (Build.VERSION.SDK_INT != 21) {
            return false;
        }
        Drawable drawable = this.f1521p;
        if (!(drawable instanceof GradientDrawable) && !(drawable instanceof DrawableContainer) && !(drawable instanceof InsetDrawable) && !(drawable instanceof RippleDrawable)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [I.e, android.graphics.drawable.Drawable$ConstantState] */
    public final e b() {
        e eVar = this.f1519n;
        ?? constantState = new Drawable.ConstantState();
        constantState.f1524c = null;
        constantState.f1525d = f1514q;
        if (eVar != null) {
            constantState.f1522a = eVar.f1522a;
            constantState.f1523b = eVar.f1523b;
            constantState.f1524c = eVar.f1524c;
            constantState.f1525d = eVar.f1525d;
        }
        return constantState;
    }

    public final boolean c(int[] iArr) {
        boolean state = this.f1521p.setState(iArr);
        if (!h(iArr) && !state) {
            return false;
        }
        return true;
    }

    public final void d(int i6) {
        setTintList(ColorStateList.valueOf(i6));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f1521p.draw(canvas);
    }

    public final void e(ColorStateList colorStateList) {
        this.f1519n.f1524c = colorStateList;
        h(this.f1521p.getState());
    }

    public final void f(PorterDuff.Mode mode) {
        this.f1519n.f1525d = mode;
        h(this.f1521p.getState());
    }

    public final void g(Drawable drawable) {
        Drawable drawable2 = this.f1521p;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1521p = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            e eVar = this.f1519n;
            if (eVar != null) {
                eVar.f1523b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int i6;
        int changingConfigurations = super.getChangingConfigurations();
        e eVar = this.f1519n;
        if (eVar != null) {
            i6 = eVar.getChangingConfigurations();
        } else {
            i6 = 0;
        }
        return changingConfigurations | i6 | this.f1521p.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        e eVar = this.f1519n;
        if (eVar != null && eVar.f1523b != null) {
            eVar.f1522a = getChangingConfigurations();
            return this.f1519n;
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f1521p.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        return this.f1521p.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f1521p.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f1521p.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getLayoutDirection() {
        return i.p(this.f1521p);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return this.f1521p.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return this.f1521p.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f1521p.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        this.f1521p.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        return this.f1521p.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final int[] getState() {
        return this.f1521p.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        return this.f1521p.getTransparentRegion();
    }

    public final boolean h(int[] iArr) {
        if (a()) {
            e eVar = this.f1519n;
            ColorStateList colorStateList = eVar.f1524c;
            PorterDuff.Mode mode = eVar.f1525d;
            if (colorStateList != null && mode != null) {
                int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
                if (!this.f1518m || colorForState != this.f1516k || mode != this.f1517l) {
                    setColorFilter(colorForState, mode);
                    this.f1516k = colorForState;
                    this.f1517l = mode;
                    this.f1518m = true;
                    return true;
                }
            } else {
                this.f1518m = false;
                clearColorFilter();
                return false;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.f1521p.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isProjected() {
        Method method;
        Drawable drawable = this.f1521p;
        if (drawable != null && (method = f1515r) != null) {
            try {
                return ((Boolean) method.invoke(drawable, null)).booleanValue();
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        e eVar;
        if (a() && (eVar = this.f1519n) != null) {
            colorStateList = eVar.f1524c;
        } else {
            colorStateList = null;
        }
        if ((colorStateList != null && colorStateList.isStateful()) || this.f1521p.isStateful()) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f1521p.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable.ConstantState constantState;
        if (!this.f1520o && super.mutate() == this) {
            this.f1519n = b();
            Drawable drawable = this.f1521p;
            if (drawable != null) {
                drawable.mutate();
            }
            e eVar = this.f1519n;
            if (eVar != null) {
                Drawable drawable2 = this.f1521p;
                if (drawable2 != null) {
                    constantState = drawable2.getConstantState();
                } else {
                    constantState = null;
                }
                eVar.f1523b = constantState;
            }
            this.f1520o = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f1521p;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i6) {
        return i.J(this.f1521p, i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i6) {
        return this.f1521p.setLevel(i6);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        scheduleSelf(runnable, j6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        this.f1521p.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z5) {
        this.f1521p.setAutoMirrored(z5);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setChangingConfigurations(int i6) {
        this.f1521p.setChangingConfigurations(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f1521p.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z5) {
        this.f1521p.setDither(z5);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z5) {
        this.f1521p.setFilterBitmap(z5);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f6, float f7) {
        this.f1521p.setHotspot(f6, f7);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i6, int i7, int i8, int i9) {
        this.f1521p.setHotspotBounds(i6, i7, i8, i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        if (c(iArr)) {
            invalidateSelf();
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i6) {
        if (a()) {
            d(i6);
        } else {
            this.f1521p.setTint(i6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (a()) {
            e(colorStateList);
        } else {
            this.f1521p.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (a()) {
            f(mode);
        } else {
            this.f1521p.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        if (!super.setVisible(z5, z6) && !this.f1521p.setVisible(z5, z6)) {
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
