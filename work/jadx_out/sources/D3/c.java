package D3;

import android.animation.ValueAnimator;
import android.view.View;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.M0;

/* loaded from: classes.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f894k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f895l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f896m;

    public /* synthetic */ c(int i6, int i7, Object obj) {
        this.f894k = i7;
        this.f896m = obj;
        this.f895l = i6;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f894k) {
            case 0:
                View view = (View) this.f896m;
                try {
                    int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    view.getLayoutParams().height = intValue;
                    view.setAlpha(intValue / this.f895l);
                    view.requestLayout();
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
            default:
                float floatValue = (((1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.2f) + 1.0f) * this.f895l;
                M0 m02 = (M0) this.f896m;
                m02.f17176d = floatValue;
                CellLayout cellLayout = m02.f17175c;
                if (cellLayout != null) {
                    cellLayout.invalidate();
                    return;
                }
                return;
        }
    }
}
