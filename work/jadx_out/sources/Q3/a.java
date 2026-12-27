package Q3;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.TextView;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2716k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e f2717l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f2718m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2719n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f2720o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f2721p;

    public /* synthetic */ a(e eVar, int i6, int i7, float f6, float f7, int i8) {
        this.f2716k = i8;
        this.f2717l = eVar;
        this.f2718m = i6;
        this.f2719n = i7;
        this.f2720o = f6;
        this.f2721p = f7;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f2716k) {
            case 0:
                e eVar = this.f2717l;
                eVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = eVar.f2755w;
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = Math.round(((this.f2719n - r3) * floatValue) + this.f2718m);
                    textView.setLayoutParams(layoutParams);
                }
                float f6 = this.f2721p;
                float f7 = this.f2720o;
                textView.setAlpha(((f6 - f7) * floatValue) + f7);
                eVar.f();
                return;
            default:
                e eVar2 = this.f2717l;
                eVar2.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView2 = eVar2.f2748p;
                ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = Math.round(((this.f2719n - r3) * floatValue2) + this.f2718m);
                    textView2.setLayoutParams(layoutParams2);
                }
                float f8 = this.f2721p;
                float f9 = this.f2720o;
                textView2.setAlpha(((f8 - f9) * floatValue2) + f9);
                eVar2.f();
                return;
        }
    }
}
