package H2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.renderscript.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k extends i {
    @Override // H2.i
    public final float e() {
        return this.f1494s.getElevation();
    }

    @Override // H2.i
    public final void f(Rect rect) {
        if (((FloatingActionButton) this.f1495t.f21401l).f16255u) {
            super.f(rect);
            return;
        }
        if (this.f1482f) {
            FloatingActionButton floatingActionButton = this.f1494s;
            int sizeDimension = floatingActionButton.getSizeDimension();
            int i6 = this.f1486k;
            if (sizeDimension < i6) {
                int sizeDimension2 = (i6 - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
                return;
            }
        }
        rect.set(0, 0, 0, 0);
    }

    @Override // H2.i
    public final void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i6) {
        Drawable drawable;
        P2.k kVar = this.f1478a;
        kVar.getClass();
        P2.g gVar = new P2.g(kVar);
        this.f1479b = gVar;
        gVar.setTintList(colorStateList);
        if (mode != null) {
            this.f1479b.setTintMode(mode);
        }
        P2.g gVar2 = this.f1479b;
        FloatingActionButton floatingActionButton = this.f1494s;
        gVar2.i(floatingActionButton.getContext());
        if (i6 > 0) {
            Context context = floatingActionButton.getContext();
            P2.k kVar2 = this.f1478a;
            kVar2.getClass();
            a aVar = new a(kVar2);
            int l2 = android.support.v4.media.session.i.l(context, R.color.design_fab_stroke_top_outer_color);
            int l5 = android.support.v4.media.session.i.l(context, R.color.design_fab_stroke_top_inner_color);
            int l6 = android.support.v4.media.session.i.l(context, R.color.design_fab_stroke_end_inner_color);
            int l7 = android.support.v4.media.session.i.l(context, R.color.design_fab_stroke_end_outer_color);
            aVar.f1441i = l2;
            aVar.f1442j = l5;
            aVar.f1443k = l6;
            aVar.f1444l = l7;
            float f6 = i6;
            if (aVar.f1440h != f6) {
                aVar.f1440h = f6;
                aVar.f1436b.setStrokeWidth(f6 * 1.3333f);
                aVar.f1446n = true;
                aVar.invalidateSelf();
            }
            if (colorStateList != null) {
                aVar.f1445m = colorStateList.getColorForState(aVar.getState(), aVar.f1445m);
            }
            aVar.f1448p = colorStateList;
            aVar.f1446n = true;
            aVar.invalidateSelf();
            this.f1481d = aVar;
            a aVar2 = this.f1481d;
            aVar2.getClass();
            P2.g gVar3 = this.f1479b;
            gVar3.getClass();
            drawable = new LayerDrawable(new Drawable[]{aVar2, gVar3});
        } else {
            this.f1481d = null;
            drawable = this.f1479b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(N2.c.a(colorStateList2), drawable, null);
        this.f1480c = rippleDrawable;
        this.e = rippleDrawable;
    }

    @Override // H2.i
    public final void i() {
        q();
    }

    @Override // H2.i
    public final void j(int[] iArr) {
        if (Build.VERSION.SDK_INT == 21) {
            FloatingActionButton floatingActionButton = this.f1494s;
            if (floatingActionButton.isEnabled()) {
                floatingActionButton.setElevation(this.f1483h);
                if (floatingActionButton.isPressed()) {
                    floatingActionButton.setTranslationZ(this.f1485j);
                    return;
                } else if (!floatingActionButton.isFocused() && !floatingActionButton.isHovered()) {
                    floatingActionButton.setTranslationZ(0.0f);
                    return;
                } else {
                    floatingActionButton.setTranslationZ(this.f1484i);
                    return;
                }
            }
            floatingActionButton.setElevation(0.0f);
            floatingActionButton.setTranslationZ(0.0f);
        }
    }

    @Override // H2.i
    public final void k(float f6, float f7, float f8) {
        int i6 = Build.VERSION.SDK_INT;
        FloatingActionButton floatingActionButton = this.f1494s;
        if (i6 == 21) {
            floatingActionButton.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(i.f1471A, r(f6, f8));
            stateListAnimator.addState(i.f1472B, r(f6, f7));
            stateListAnimator.addState(i.f1473C, r(f6, f7));
            stateListAnimator.addState(i.f1474D, r(f6, f7));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f6).setDuration(0L));
            if (i6 >= 22 && i6 <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(i.f1477z);
            stateListAnimator.addState(i.f1475E, animatorSet);
            stateListAnimator.addState(i.f1476F, r(0.0f, 0.0f));
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (o()) {
            q();
        }
    }

    @Override // H2.i
    public final void m(ColorStateList colorStateList) {
        Drawable drawable = this.f1480c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(N2.c.a(colorStateList));
        } else {
            super.m(colorStateList);
        }
    }

    @Override // H2.i
    public final boolean o() {
        if (!((FloatingActionButton) this.f1495t.f21401l).f16255u) {
            if (!this.f1482f || this.f1494s.getSizeDimension() >= this.f1486k) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final AnimatorSet r(float f6, float f7) {
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = {f6};
        FloatingActionButton floatingActionButton = this.f1494s;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", fArr).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f7).setDuration(100L));
        animatorSet.setInterpolator(i.f1477z);
        return animatorSet;
    }

    @Override // H2.i
    public final void h() {
    }

    @Override // H2.i
    public final void p() {
    }
}
