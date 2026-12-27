package X;

import android.view.View;

/* loaded from: classes.dex */
public final class c extends com.bumptech.glide.e {
    public final /* synthetic */ int e;

    @Override // com.bumptech.glide.e
    public final float I(Object obj) {
        switch (this.e) {
            case 0:
                return ((View) obj).getAlpha();
            case 1:
                return ((View) obj).getTranslationX();
            case 2:
                return ((View) obj).getTranslationY();
            case 3:
                return ((View) obj).getScaleX();
            case 4:
                return ((View) obj).getScaleY();
            case 5:
                return ((View) obj).getRotation();
            case 6:
                return ((View) obj).getRotationX();
            default:
                return ((View) obj).getRotationY();
        }
    }

    @Override // com.bumptech.glide.e
    public final void U(Object obj, float f6) {
        switch (this.e) {
            case 0:
                ((View) obj).setAlpha(f6);
                return;
            case 1:
                ((View) obj).setTranslationX(f6);
                return;
            case 2:
                ((View) obj).setTranslationY(f6);
                return;
            case 3:
                ((View) obj).setScaleX(f6);
                return;
            case 4:
                ((View) obj).setScaleY(f6);
                return;
            case 5:
                ((View) obj).setRotation(f6);
                return;
            case 6:
                ((View) obj).setRotationX(f6);
                return;
            default:
                ((View) obj).setRotationY(f6);
                return;
        }
    }
}
