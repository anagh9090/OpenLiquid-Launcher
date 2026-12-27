package B0;

import O.Y;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.luutinhit.launcher6.B0;
import com.luutinhit.launcher6.C1554b;
import com.luutinhit.launcher6.D1;
import com.luutinhit.launcher6.FolderIcon;
import com.luutinhit.launcher6.SearchDropTargetBar;
import com.luutinhit.launcher6.V2;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.weather.WeatherActivity;
import r.C2039e;

/* loaded from: classes.dex */
public final class k extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f240k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f241l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f242m;

    public /* synthetic */ k(int i6, Object obj, Object obj2) {
        this.f240k = i6;
        this.f242m = obj;
        this.f241l = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f240k) {
            case 2:
                ((Y) this.f241l).b();
                return;
            case 7:
                ((WeatherActivity) this.f242m).f20802X.remove((ValueAnimator) this.f241l);
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f240k) {
            case 0:
                ((C2039e) this.f241l).remove(animator);
                ((o) this.f242m).f267w.remove(animator);
                return;
            case 1:
                super.onAnimationEnd(animator);
                int i6 = ((D3.d) this.f242m).f900S0;
                View view = (View) this.f241l;
                if (i6 == 0) {
                    view.setVisibility(8);
                    view.setAlpha(0.0f);
                    return;
                } else {
                    view.setAlpha(1.0f);
                    return;
                }
            case 2:
                ((Y) this.f241l).a();
                return;
            case 3:
                ((FolderIcon) this.f242m).f16897b1 = false;
                B0 b02 = (B0) this.f241l;
                if (b02 != null) {
                    b02.run();
                    return;
                }
                return;
            case 4:
                C1554b.a((View) this.f241l, ((SearchDropTargetBar) this.f242m).f17349p);
                return;
            case 5:
                ((V2) this.f242m).h((View) this.f241l);
                return;
            case 6:
                D1 d12 = ((Workspace) this.f242m).f17459J0;
                if (d12 != null) {
                    d12.run();
                }
                Runnable runnable = (Runnable) this.f241l;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                ((WeatherActivity) this.f242m).f20802X.remove((ValueAnimator) this.f241l);
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f240k) {
            case 0:
                ((o) this.f242m).f267w.add(animator);
                return;
            case 1:
            default:
                super.onAnimationStart(animator);
                return;
            case 2:
                ((Y) this.f241l).c();
                return;
            case 3:
                ((FolderIcon) this.f242m).f16897b1 = true;
                return;
            case 4:
                ((View) this.f241l).setVisibility(0);
                return;
        }
    }

    public k(SearchDropTargetBar searchDropTargetBar, View view) {
        this.f240k = 4;
        this.f242m = searchDropTargetBar;
        this.f241l = view;
    }

    public k(Y y5, View view) {
        this.f240k = 2;
        this.f241l = y5;
        this.f242m = view;
    }
}
