package T2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import m.P;

/* loaded from: classes.dex */
public final class r extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3259k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ TextView f3260l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f3261m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ TextView f3262n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ t f3263o;

    public r(t tVar, int i6, TextView textView, int i7, TextView textView2) {
        this.f3263o = tVar;
        this.f3259k = i6;
        this.f3260l = textView;
        this.f3261m = i7;
        this.f3262n = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        P p5;
        int i6 = this.f3259k;
        t tVar = this.f3263o;
        tVar.f3270h = i6;
        tVar.f3269f = null;
        TextView textView = this.f3260l;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f3261m == 1 && (p5 = tVar.f3274l) != null) {
                p5.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f3262n;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f3262n;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }
}
