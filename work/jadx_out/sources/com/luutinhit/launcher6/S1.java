package com.luutinhit.launcher6;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class S1 {

    /* renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f17335a = new WeakHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final R1 f17336b = new Object();

    public static ObjectAnimator a(View view, String str, float... fArr) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.setTarget(view);
        objectAnimator.setPropertyName(str);
        objectAnimator.setFloatValues(fArr);
        objectAnimator.addListener(f17336b);
        new C1663w0(objectAnimator, view);
        return objectAnimator;
    }

    public static ValueAnimator b(float... fArr) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setFloatValues(fArr);
        valueAnimator.addListener(f17336b);
        return valueAnimator;
    }

    public static ObjectAnimator c(View view, PropertyValuesHolder... propertyValuesHolderArr) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.setTarget(view);
        objectAnimator.setValues(propertyValuesHolderArr);
        objectAnimator.addListener(f17336b);
        new C1663w0(objectAnimator, view);
        return objectAnimator;
    }

    public static void d(View view) {
        boolean z5;
        if (view != null) {
            try {
                if (f3.f18258k) {
                    if (f3.f18259l) {
                        z5 = view.isAttachedToWindow();
                    } else if (view.getKeyDispatcherState() != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5 && view.getWidth() > 0 && view.getHeight() > 0) {
                        view.buildLayer();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void e(int i6, View view) {
        if (view != null) {
            try {
                if (view.getLayerType() != i6) {
                    view.setLayerType(i6, null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
