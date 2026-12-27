package N2;

import P2.g;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class a extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public g f2177a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2178b;

    public a(a aVar) {
        this.f2177a = (g) aVar.f2177a.f2426k.newDrawable();
        this.f2178b = aVar.f2178b;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new b(new a(this));
    }
}
