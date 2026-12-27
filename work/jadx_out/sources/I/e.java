package I;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class e extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public int f1522a;

    /* renamed from: b, reason: collision with root package name */
    public Drawable.ConstantState f1523b;

    /* renamed from: c, reason: collision with root package name */
    public ColorStateList f1524c;

    /* renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f1525d;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        int i6;
        int i7 = this.f1522a;
        Drawable.ConstantState constantState = this.f1523b;
        if (constantState != null) {
            i6 = constantState.getChangingConfigurations();
        } else {
            i6 = 0;
        }
        return i7 | i6;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return newDrawable(null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.graphics.drawable.Drawable, I.d] */
    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        ?? drawable = new Drawable();
        drawable.f1519n = this;
        Drawable.ConstantState constantState = this.f1523b;
        if (constantState != null) {
            drawable.g(constantState.newDrawable(resources));
        }
        if (d.f1515r == null) {
            try {
                d.f1515r = Drawable.class.getDeclaredMethod("isProjected", null);
            } catch (Exception unused) {
            }
        }
        return drawable;
    }
}
