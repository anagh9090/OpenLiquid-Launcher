package t2;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import r.C2044j;

/* renamed from: t2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2129c {

    /* renamed from: a, reason: collision with root package name */
    public final C2044j f24112a = new C2044j(0);

    /* renamed from: b, reason: collision with root package name */
    public final C2044j f24113b = new C2044j(0);

    public static C2129c a(Context context, TypedArray typedArray, int i6) {
        int resourceId;
        if (typedArray.hasValue(i6) && (resourceId = typedArray.getResourceId(i6, 0)) != 0) {
            return b(context, resourceId);
        }
        return null;
    }

    public static C2129c b(Context context, int i6) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i6);
            if (loadAnimator instanceof AnimatorSet) {
                return c(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return c(arrayList);
        } catch (Exception unused) {
            Integer.toHexString(i6);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [t2.d, java.lang.Object] */
    public static C2129c c(ArrayList arrayList) {
        C2129c c2129c = new C2129c();
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            Animator animator = (Animator) arrayList.get(i6);
            if (animator instanceof ObjectAnimator) {
                ObjectAnimator objectAnimator = (ObjectAnimator) animator;
                c2129c.f24113b.put(objectAnimator.getPropertyName(), objectAnimator.getValues());
                String propertyName = objectAnimator.getPropertyName();
                long startDelay = objectAnimator.getStartDelay();
                long duration = objectAnimator.getDuration();
                TimeInterpolator interpolator = objectAnimator.getInterpolator();
                if (!(interpolator instanceof AccelerateDecelerateInterpolator) && interpolator != null) {
                    if (interpolator instanceof AccelerateInterpolator) {
                        interpolator = AbstractC2127a.f24109c;
                    } else if (interpolator instanceof DecelerateInterpolator) {
                        interpolator = AbstractC2127a.f24110d;
                    }
                } else {
                    interpolator = AbstractC2127a.f24108b;
                }
                ?? obj = new Object();
                obj.f24117d = 0;
                obj.e = 1;
                obj.f24114a = startDelay;
                obj.f24115b = duration;
                obj.f24116c = interpolator;
                obj.f24117d = objectAnimator.getRepeatCount();
                obj.e = objectAnimator.getRepeatMode();
                c2129c.f24112a.put(propertyName, obj);
            } else {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
        }
        return c2129c;
    }

    public final C2130d d(String str) {
        C2044j c2044j = this.f24112a;
        if (c2044j.get(str) != null) {
            return (C2130d) c2044j.get(str);
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2129c)) {
            return false;
        }
        return this.f24112a.equals(((C2129c) obj).f24112a);
    }

    public final int hashCode() {
        return this.f24112a.hashCode();
    }

    public final String toString() {
        return "\n" + C2129c.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f24112a + "}\n";
    }
}
