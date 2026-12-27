package B0;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
public class x extends com.bumptech.glide.e {
    public static boolean e = true;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f286f = true;
    public static boolean g = true;

    public float a0(View view) {
        float transitionAlpha;
        if (e) {
            try {
                transitionAlpha = view.getTransitionAlpha();
                return transitionAlpha;
            } catch (NoSuchMethodError unused) {
                e = false;
            }
        }
        return view.getAlpha();
    }

    public void b0(View view, float f6) {
        if (e) {
            try {
                view.setTransitionAlpha(f6);
                return;
            } catch (NoSuchMethodError unused) {
                e = false;
            }
        }
        view.setAlpha(f6);
    }

    public void c0(View view, Matrix matrix) {
        if (f286f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f286f = false;
            }
        }
    }

    public void d0(View view, Matrix matrix) {
        if (g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                g = false;
            }
        }
    }
}
