package N2;

import P2.k;
import P2.v;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class b extends Drawable implements v, I.b {

    /* renamed from: k, reason: collision with root package name */
    public a f2179k;

    public b(a aVar) {
        this.f2179k = aVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        a aVar = this.f2179k;
        if (aVar.f2178b) {
            aVar.f2177a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f2179k;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        this.f2179k.f2177a.getClass();
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f2179k = new a(this.f2179k);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f2179k.f2177a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f2179k.f2177a.setState(iArr)) {
            onStateChange = true;
        }
        boolean b2 = c.b(iArr);
        a aVar = this.f2179k;
        if (aVar.f2178b != b2) {
            aVar.f2178b = b2;
            return true;
        }
        return onStateChange;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        this.f2179k.f2177a.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f2179k.f2177a.setColorFilter(colorFilter);
    }

    @Override // P2.v
    public final void setShapeAppearanceModel(k kVar) {
        this.f2179k.f2177a.setShapeAppearanceModel(kVar);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i6) {
        this.f2179k.f2177a.setTint(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f2179k.f2177a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f2179k.f2177a.setTintMode(mode);
    }
}
