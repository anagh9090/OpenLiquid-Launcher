package Q3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class d extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2727k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f2728l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ e f2729m;

    public /* synthetic */ d(e eVar, boolean z5, int i6) {
        this.f2727k = i6;
        this.f2729m = eVar;
        this.f2728l = z5;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2727k) {
            case 0:
                e eVar = this.f2729m;
                if (eVar.f2756x == animator) {
                    eVar.f2756x = null;
                }
                TextView textView = eVar.f2748p;
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -2;
                    textView.setLayoutParams(layoutParams);
                }
                if (!this.f2728l) {
                    textView.setVisibility(8);
                    textView.setAlpha(0.0f);
                } else {
                    textView.setAlpha(1.0f);
                }
                eVar.f2737c.post(new B3.l(1, eVar));
                return;
            default:
                e eVar2 = this.f2729m;
                if (eVar2.f2758z == animator) {
                    eVar2.f2758z = null;
                }
                TextView textView2 = eVar2.f2755w;
                ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = -2;
                    textView2.setLayoutParams(layoutParams2);
                }
                if (!this.f2728l) {
                    textView2.setVisibility(8);
                    textView2.setAlpha(0.0f);
                } else {
                    textView2.setAlpha(1.0f);
                }
                eVar2.f2737c.post(new B3.l(1, eVar2));
                return;
        }
    }
}
