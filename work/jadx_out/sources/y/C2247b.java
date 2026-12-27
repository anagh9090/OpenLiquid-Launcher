package y;

import android.view.View;

/* renamed from: y.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2247b extends f {
    public final /* synthetic */ int g;

    @Override // y.f
    public final void e(View view, float f6) {
        switch (this.g) {
            case 0:
                view.setAlpha(a(f6));
                return;
            case 1:
                view.setElevation(a(f6));
                return;
            case 2:
                view.setRotation(a(f6));
                return;
            case 3:
                view.setRotationX(a(f6));
                return;
            case 4:
                view.setRotationY(a(f6));
                return;
            case 5:
                view.setScaleX(a(f6));
                return;
            case 6:
                view.setScaleY(a(f6));
                return;
            case 7:
                view.setTranslationX(a(f6));
                return;
            case 8:
                view.setTranslationY(a(f6));
                return;
            default:
                view.setTranslationZ(a(f6));
                return;
        }
    }
}
