package y;

import android.view.View;

/* loaded from: classes.dex */
public final class g extends k {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f25086f;

    @Override // y.k
    public final void c(View view, float f6) {
        switch (this.f25086f) {
            case 0:
                view.setAlpha(a(f6));
                return;
            case 1:
                view.setElevation(a(f6));
                return;
            case 2:
                view.setPivotX(a(f6));
                return;
            case 3:
                view.setPivotY(a(f6));
                return;
            case 4:
                view.setRotation(a(f6));
                return;
            case 5:
                view.setRotationX(a(f6));
                return;
            case 6:
                view.setRotationY(a(f6));
                return;
            case 7:
                view.setScaleX(a(f6));
                return;
            case 8:
                view.setScaleY(a(f6));
                return;
            case 9:
                view.setTranslationX(a(f6));
                return;
            case 10:
                view.setTranslationY(a(f6));
                return;
            default:
                view.setTranslationZ(a(f6));
                return;
        }
    }
}
