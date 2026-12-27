package com.google.android.material.transformation;

import B0.l;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* renamed from: b, reason: collision with root package name */
    public AnimatorSet f16466b;

    public ExpandableTransformationBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    public void s(View view, View view2, boolean z5, boolean z6) {
        boolean z7;
        AnimatorSet animatorSet = this.f16466b;
        if (animatorSet != null) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7) {
            animatorSet.cancel();
        }
        AnimatorSet t5 = t(view, view2, z5, z7);
        this.f16466b = t5;
        t5.addListener(new l(6, this));
        this.f16466b.start();
        if (!z6) {
            this.f16466b.end();
        }
    }

    public abstract AnimatorSet t(View view, View view2, boolean z5, boolean z6);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
