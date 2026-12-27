package r0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: r0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2090y extends androidx.emoji2.text.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f23879d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2090y(AbstractC2057L abstractC2057L, int i6) {
        super(abstractC2057L);
        this.f23879d = i6;
    }

    @Override // androidx.emoji2.text.e
    public final int b(View view) {
        switch (this.f23879d) {
            case 0:
                C2058M c2058m = (C2058M) view.getLayoutParams();
                ((AbstractC2057L) this.f5956b).getClass();
                return AbstractC2057L.B(view) + ((ViewGroup.MarginLayoutParams) c2058m).rightMargin;
            default:
                C2058M c2058m2 = (C2058M) view.getLayoutParams();
                ((AbstractC2057L) this.f5956b).getClass();
                return AbstractC2057L.y(view) + ((ViewGroup.MarginLayoutParams) c2058m2).bottomMargin;
        }
    }

    @Override // androidx.emoji2.text.e
    public final int c(View view) {
        switch (this.f23879d) {
            case 0:
                C2058M c2058m = (C2058M) view.getLayoutParams();
                ((AbstractC2057L) this.f5956b).getClass();
                Rect rect = ((C2058M) view.getLayoutParams()).f23612b;
                return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c2058m).leftMargin + ((ViewGroup.MarginLayoutParams) c2058m).rightMargin;
            default:
                C2058M c2058m2 = (C2058M) view.getLayoutParams();
                ((AbstractC2057L) this.f5956b).getClass();
                return AbstractC2057L.A(view) + ((ViewGroup.MarginLayoutParams) c2058m2).topMargin + ((ViewGroup.MarginLayoutParams) c2058m2).bottomMargin;
        }
    }

    @Override // androidx.emoji2.text.e
    public final int d(View view) {
        switch (this.f23879d) {
            case 0:
                C2058M c2058m = (C2058M) view.getLayoutParams();
                ((AbstractC2057L) this.f5956b).getClass();
                return AbstractC2057L.A(view) + ((ViewGroup.MarginLayoutParams) c2058m).topMargin + ((ViewGroup.MarginLayoutParams) c2058m).bottomMargin;
            default:
                C2058M c2058m2 = (C2058M) view.getLayoutParams();
                ((AbstractC2057L) this.f5956b).getClass();
                Rect rect = ((C2058M) view.getLayoutParams()).f23612b;
                return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c2058m2).leftMargin + ((ViewGroup.MarginLayoutParams) c2058m2).rightMargin;
        }
    }

    @Override // androidx.emoji2.text.e
    public final int e(View view) {
        switch (this.f23879d) {
            case 0:
                C2058M c2058m = (C2058M) view.getLayoutParams();
                ((AbstractC2057L) this.f5956b).getClass();
                return AbstractC2057L.z(view) - ((ViewGroup.MarginLayoutParams) c2058m).leftMargin;
            default:
                C2058M c2058m2 = (C2058M) view.getLayoutParams();
                ((AbstractC2057L) this.f5956b).getClass();
                return AbstractC2057L.C(view) - ((ViewGroup.MarginLayoutParams) c2058m2).topMargin;
        }
    }

    @Override // androidx.emoji2.text.e
    public final int f() {
        switch (this.f23879d) {
            case 0:
                return ((AbstractC2057L) this.f5956b).f23609n;
            default:
                return ((AbstractC2057L) this.f5956b).f23610o;
        }
    }

    @Override // androidx.emoji2.text.e
    public final int g() {
        switch (this.f23879d) {
            case 0:
                AbstractC2057L abstractC2057L = (AbstractC2057L) this.f5956b;
                return abstractC2057L.f23609n - abstractC2057L.G();
            default:
                AbstractC2057L abstractC2057L2 = (AbstractC2057L) this.f5956b;
                return abstractC2057L2.f23610o - abstractC2057L2.E();
        }
    }

    @Override // androidx.emoji2.text.e
    public final int h() {
        switch (this.f23879d) {
            case 0:
                return ((AbstractC2057L) this.f5956b).G();
            default:
                return ((AbstractC2057L) this.f5956b).E();
        }
    }

    @Override // androidx.emoji2.text.e
    public final int i() {
        switch (this.f23879d) {
            case 0:
                return ((AbstractC2057L) this.f5956b).f23607l;
            default:
                return ((AbstractC2057L) this.f5956b).f23608m;
        }
    }

    @Override // androidx.emoji2.text.e
    public final int j() {
        switch (this.f23879d) {
            case 0:
                return ((AbstractC2057L) this.f5956b).f23608m;
            default:
                return ((AbstractC2057L) this.f5956b).f23607l;
        }
    }

    @Override // androidx.emoji2.text.e
    public final int k() {
        switch (this.f23879d) {
            case 0:
                return ((AbstractC2057L) this.f5956b).F();
            default:
                return ((AbstractC2057L) this.f5956b).H();
        }
    }

    @Override // androidx.emoji2.text.e
    public final int l() {
        switch (this.f23879d) {
            case 0:
                AbstractC2057L abstractC2057L = (AbstractC2057L) this.f5956b;
                return (abstractC2057L.f23609n - abstractC2057L.F()) - abstractC2057L.G();
            default:
                AbstractC2057L abstractC2057L2 = (AbstractC2057L) this.f5956b;
                return (abstractC2057L2.f23610o - abstractC2057L2.H()) - abstractC2057L2.E();
        }
    }

    @Override // androidx.emoji2.text.e
    public final int m(View view) {
        switch (this.f23879d) {
            case 0:
                AbstractC2057L abstractC2057L = (AbstractC2057L) this.f5956b;
                Rect rect = (Rect) this.f5957c;
                abstractC2057L.L(view, rect);
                return rect.right;
            default:
                AbstractC2057L abstractC2057L2 = (AbstractC2057L) this.f5956b;
                Rect rect2 = (Rect) this.f5957c;
                abstractC2057L2.L(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // androidx.emoji2.text.e
    public final int n(View view) {
        switch (this.f23879d) {
            case 0:
                AbstractC2057L abstractC2057L = (AbstractC2057L) this.f5956b;
                Rect rect = (Rect) this.f5957c;
                abstractC2057L.L(view, rect);
                return rect.left;
            default:
                AbstractC2057L abstractC2057L2 = (AbstractC2057L) this.f5956b;
                Rect rect2 = (Rect) this.f5957c;
                abstractC2057L2.L(view, rect2);
                return rect2.top;
        }
    }

    @Override // androidx.emoji2.text.e
    public final void o(int i6) {
        switch (this.f23879d) {
            case 0:
                ((AbstractC2057L) this.f5956b).P(i6);
                return;
            default:
                ((AbstractC2057L) this.f5956b).Q(i6);
                return;
        }
    }
}
