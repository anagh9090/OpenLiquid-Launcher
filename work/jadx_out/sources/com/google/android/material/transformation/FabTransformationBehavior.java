package com.google.android.material.transformation;

import B.f;
import O.I;
import O.S;
import V2.b;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.manager.d;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import m2.h;
import t2.AbstractC2127a;
import t2.C2128b;
import t2.C2129c;
import t2.C2130d;

@Deprecated
/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c, reason: collision with root package name */
    public final Rect f16467c;

    /* renamed from: d, reason: collision with root package name */
    public final RectF f16468d;
    public final RectF e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f16469f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f16470h;

    public FabTransformationBehavior() {
        this.f16467c = new Rect();
        this.f16468d = new RectF();
        this.e = new RectF();
        this.f16469f = new int[2];
    }

    public static Pair u(float f6, float f7, boolean z5, h hVar) {
        C2130d d6;
        C2130d d7;
        if (f6 != 0.0f && f7 != 0.0f) {
            if ((z5 && f7 < 0.0f) || (!z5 && f7 > 0.0f)) {
                d6 = ((C2129c) hVar.f22687l).d("translationXCurveUpwards");
                d7 = ((C2129c) hVar.f22687l).d("translationYCurveUpwards");
            } else {
                d6 = ((C2129c) hVar.f22687l).d("translationXCurveDownwards");
                d7 = ((C2129c) hVar.f22687l).d("translationYCurveDownwards");
            }
        } else {
            d6 = ((C2129c) hVar.f22687l).d("translationXLinear");
            d7 = ((C2129c) hVar.f22687l).d("translationYLinear");
        }
        return new Pair(d6, d7);
    }

    public static float x(h hVar, C2130d c2130d, float f6) {
        long j6 = c2130d.f24114a;
        C2130d d6 = ((C2129c) hVar.f22687l).d("expansion");
        return AbstractC2127a.a(f6, 0.0f, c2130d.b().getInterpolation(((float) (((d6.f24114a + d6.f24115b) + 17) - j6)) / ((float) c2130d.f24115b)));
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, B.c
    public final boolean b(View view, View view2) {
        if (view.getVisibility() != 8) {
            if (view2 instanceof FloatingActionButton) {
                int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
                if (expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    @Override // B.c
    public final void c(f fVar) {
        if (fVar.f180h == 0) {
            fVar.f180h = 80;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet t(View view, View view2, boolean z5, boolean z6) {
        ObjectAnimator ofFloat;
        char c6;
        float f6;
        ObjectAnimator ofFloat2;
        ObjectAnimator ofFloat3;
        ViewGroup viewGroup;
        ObjectAnimator ofFloat4;
        h z7 = z(view2.getContext(), z5);
        if (z5) {
            this.g = view.getTranslationX();
            this.f16470h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        WeakHashMap weakHashMap = S.f2213a;
        float e = I.e(view2) - I.e(view);
        if (z5) {
            if (!z6) {
                view2.setTranslationZ(-e);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -e);
        }
        ((C2129c) z7.f22687l).d("elevation").a(ofFloat);
        arrayList.add(ofFloat);
        RectF rectF = this.f16468d;
        float v5 = v(view, view2, (d) z7.f22688m);
        float w5 = w(view, view2, (d) z7.f22688m);
        Pair u4 = u(v5, w5, z5, z7);
        C2130d c2130d = (C2130d) u4.first;
        C2130d c2130d2 = (C2130d) u4.second;
        if (z5) {
            if (!z6) {
                view2.setTranslationX(-v5);
                view2.setTranslationY(-w5);
            }
            c6 = 0;
            ofFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            f6 = 0.0f;
            ofFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float x2 = x(z7, c2130d, -v5);
            float x5 = x(z7, c2130d2, -w5);
            Rect rect = this.f16467c;
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            RectF rectF2 = this.e;
            y(view2, rectF2);
            rectF2.offset(x2, x5);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
        } else {
            c6 = 0;
            f6 = 0.0f;
            ofFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -v5);
            ofFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -w5);
        }
        c2130d.a(ofFloat2);
        c2130d2.a(ofFloat3);
        arrayList.add(ofFloat2);
        arrayList.add(ofFloat3);
        rectF.width();
        rectF.height();
        float v6 = v(view, view2, (d) z7.f22688m);
        float w6 = w(view, view2, (d) z7.f22688m);
        Pair u5 = u(v6, w6, z5, z7);
        C2130d c2130d3 = (C2130d) u5.first;
        C2130d c2130d4 = (C2130d) u5.second;
        Property property = View.TRANSLATION_X;
        if (!z5) {
            v6 = this.g;
        }
        float[] fArr = new float[1];
        fArr[c6] = v6;
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        if (!z5) {
            w6 = this.f16470h;
        }
        float[] fArr2 = new float[1];
        fArr2[c6] = w6;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        c2130d3.a(ofFloat5);
        c2130d4.a(ofFloat6);
        arrayList.add(ofFloat5);
        arrayList.add(ofFloat6);
        if (view2 instanceof ViewGroup) {
            View findViewById = view2.findViewById(R.id.mtrl_child_content_container);
            if (findViewById != null) {
                if (findViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) findViewById;
                } else {
                    viewGroup = null;
                }
            } else {
                viewGroup = (ViewGroup) view2;
            }
            if (viewGroup != null) {
                if (z5) {
                    if (!z6) {
                        C2128b.f24111a.set(viewGroup, Float.valueOf(f6));
                    }
                    C2128b c2128b = C2128b.f24111a;
                    float[] fArr3 = new float[1];
                    fArr3[c6] = 1.0f;
                    ofFloat4 = ObjectAnimator.ofFloat(viewGroup, c2128b, fArr3);
                } else {
                    C2128b c2128b2 = C2128b.f24111a;
                    float[] fArr4 = new float[1];
                    fArr4[c6] = f6;
                    ofFloat4 = ObjectAnimator.ofFloat(viewGroup, c2128b2, fArr4);
                }
                ((C2129c) z7.f22687l).d("contentFade").a(ofFloat4);
                arrayList.add(ofFloat4);
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        com.bumptech.glide.d.L(animatorSet, arrayList);
        animatorSet.addListener(new b(z5, view2, view));
        int size = arrayList2.size();
        for (int i6 = 0; i6 < size; i6++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i6));
        }
        return animatorSet;
    }

    public final float v(View view, View view2, d dVar) {
        RectF rectF = this.f16468d;
        RectF rectF2 = this.e;
        y(view, rectF);
        rectF.offset(this.g, this.f16470h);
        y(view2, rectF2);
        dVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float w(View view, View view2, d dVar) {
        RectF rectF = this.f16468d;
        RectF rectF2 = this.e;
        y(view, rectF);
        rectF.offset(this.g, this.f16470h);
        y(view2, rectF2);
        dVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final void y(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f16469f);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract h z(Context context, boolean z5);

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16467c = new Rect();
        this.f16468d = new RectF();
        this.e = new RectF();
        this.f16469f = new int[2];
    }
}
