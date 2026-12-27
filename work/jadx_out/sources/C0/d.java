package C0;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import k1.C1857b;

/* loaded from: classes.dex */
public final class d extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f670a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f671b;

    public /* synthetic */ d(int i6, Object obj) {
        this.f670a = i6;
        this.f671b = obj;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.f670a) {
            case 0:
                return ((Drawable.ConstantState) this.f671b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f670a) {
            case 0:
                return ((Drawable.ConstantState) this.f671b).getChangingConfigurations();
            case 1:
                return 0;
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        switch (this.f670a) {
            case 0:
                e eVar = new e(null);
                Drawable newDrawable = ((Drawable.ConstantState) this.f671b).newDrawable();
                eVar.f678k = newDrawable;
                newDrawable.setCallback(eVar.f674n);
                return eVar;
            case 1:
                return (H2.a) this.f671b;
            default:
                return new C1857b(this);
        }
    }

    public d(H2.a aVar) {
        this.f670a = 1;
        this.f671b = aVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        switch (this.f670a) {
            case 0:
                e eVar = new e(null);
                Drawable newDrawable = ((Drawable.ConstantState) this.f671b).newDrawable(resources);
                eVar.f678k = newDrawable;
                newDrawable.setCallback(eVar.f674n);
                return eVar;
            case 1:
            default:
                return super.newDrawable(resources);
            case 2:
                return new C1857b(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f670a) {
            case 0:
                e eVar = new e(null);
                Drawable newDrawable = ((Drawable.ConstantState) this.f671b).newDrawable(resources, theme);
                eVar.f678k = newDrawable;
                newDrawable.setCallback(eVar.f674n);
                return eVar;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
