package I3;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import r0.C2074i;
import r0.C2081p;

/* loaded from: classes.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1680k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1681l;

    public /* synthetic */ a(int i6, Object obj) {
        this.f1680k = i6;
        this.f1681l = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z5;
        switch (this.f1680k) {
            case 0:
                d dVar = (d) this.f1681l;
                if (dVar.f1693e0 != null) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    b bVar = dVar.f1693e0;
                    if (floatValue <= 0.0f) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ((I0.j) bVar).j((int) Math.abs(floatValue), z5, true);
                    return;
                }
                return;
            case 1:
                ((TabLayout) this.f1681l).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                return;
            case 2:
                ((T2.p) this.f1681l).f3257c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                ((TextInputLayout) this.f1681l).f16370M0.l(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                int floatValue2 = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                C2074i c2074i = (C2074i) this.f1681l;
                c2074i.f23740m.setAlpha(floatValue2);
                c2074i.f23741n.setAlpha(floatValue2);
                c2074i.f23728C.invalidate();
                return;
            case 5:
                ((C2081p) this.f1681l).f23805w = valueAnimator.getAnimatedFraction();
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                P2.g gVar = ((BottomSheetBehavior) this.f1681l).f16088h;
                if (gVar != null) {
                    P2.f fVar = gVar.f2426k;
                    if (fVar.f2410i != floatValue3) {
                        fVar.f2410i = floatValue3;
                        gVar.f2430o = true;
                        gVar.invalidateSelf();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
