package B0;

import O.S;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class i extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f235k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f236l;

    /* renamed from: m, reason: collision with root package name */
    public final View f237m;

    public i(View view, boolean z5) {
        this.f235k = 1;
        this.f236l = z5;
        this.f237m = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f235k) {
            case 0:
                x xVar = w.f284a;
                View view = this.f237m;
                xVar.b0(view, 1.0f);
                if (this.f236l) {
                    view.setLayerType(0, null);
                    return;
                }
                return;
            default:
                if (!this.f236l) {
                    this.f237m.setVisibility(4);
                    return;
                }
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.f237m;
        switch (this.f235k) {
            case 0:
                WeakHashMap weakHashMap = S.f2213a;
                if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
                    this.f236l = true;
                    view.setLayerType(2, null);
                    return;
                }
                return;
            default:
                if (this.f236l) {
                    view.setVisibility(0);
                    return;
                }
                return;
        }
    }

    public i(View view) {
        this.f235k = 0;
        this.f236l = false;
        this.f237m = view;
    }
}
