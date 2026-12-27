package com.google.android.material.transformation;

import B0.i;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import com.bumptech.glide.d;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import t2.C2130d;

@Deprecated
/* loaded from: classes.dex */
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c, reason: collision with root package name */
    public final C2130d f16471c;

    /* renamed from: d, reason: collision with root package name */
    public final C2130d f16472d;

    public FabTransformationScrimBehavior() {
        this.f16471c = new C2130d(75L);
        this.f16472d = new C2130d(0L);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, B.c
    public final boolean b(View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }

    @Override // B.c
    public final boolean r(View view, MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet t(View view, View view2, boolean z5, boolean z6) {
        C2130d c2130d;
        ObjectAnimator ofFloat;
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        if (z5) {
            c2130d = this.f16471c;
        } else {
            c2130d = this.f16472d;
        }
        if (z5) {
            if (!z6) {
                view2.setAlpha(0.0f);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 1.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 0.0f);
        }
        c2130d.a(ofFloat);
        arrayList.add(ofFloat);
        AnimatorSet animatorSet = new AnimatorSet();
        d.L(animatorSet, arrayList);
        animatorSet.addListener(new i(view2, z5));
        return animatorSet;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16471c = new C2130d(75L);
        this.f16472d = new C2130d(0L);
    }
}
