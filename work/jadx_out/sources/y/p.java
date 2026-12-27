package y;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class p extends q {

    /* renamed from: k, reason: collision with root package name */
    public boolean f25102k;

    @Override // y.q
    public final boolean d(float f6, long j6, View view, v.f fVar) {
        Method method;
        p pVar;
        if (view instanceof MotionLayout) {
            float b2 = b(f6, j6, view, fVar);
            pVar = this;
            ((MotionLayout) view).setProgress(b2);
        } else {
            if (this.f25102k) {
                return false;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f25102k = true;
                method = null;
            }
            if (method != null) {
                try {
                    float b6 = b(f6, j6, view, fVar);
                    pVar = this;
                    try {
                        method.invoke(view, Float.valueOf(b6));
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                } catch (IllegalAccessException | InvocationTargetException unused3) {
                    pVar = this;
                }
            } else {
                pVar = this;
            }
        }
        return pVar.f25108h;
    }
}
