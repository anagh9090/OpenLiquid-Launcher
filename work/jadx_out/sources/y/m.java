package y;

import android.view.View;

/* loaded from: classes.dex */
public final class m extends q {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f25097k;

    @Override // y.q
    public final boolean d(float f6, long j6, View view, v.f fVar) {
        switch (this.f25097k) {
            case 0:
                view.setAlpha(b(f6, j6, view, fVar));
                return this.f25108h;
            case 1:
                view.setElevation(b(f6, j6, view, fVar));
                return this.f25108h;
            case 2:
                view.setRotation(b(f6, j6, view, fVar));
                return this.f25108h;
            case 3:
                view.setRotationX(b(f6, j6, view, fVar));
                return this.f25108h;
            case 4:
                view.setRotationY(b(f6, j6, view, fVar));
                return this.f25108h;
            case 5:
                view.setScaleX(b(f6, j6, view, fVar));
                return this.f25108h;
            case 6:
                view.setScaleY(b(f6, j6, view, fVar));
                return this.f25108h;
            case 7:
                view.setTranslationX(b(f6, j6, view, fVar));
                return this.f25108h;
            case 8:
                view.setTranslationY(b(f6, j6, view, fVar));
                return this.f25108h;
            default:
                view.setTranslationZ(b(f6, j6, view, fVar));
                return this.f25108h;
        }
    }
}
