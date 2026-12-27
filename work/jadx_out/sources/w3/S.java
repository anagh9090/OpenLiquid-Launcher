package w3;

import android.animation.ValueAnimator;
import android.view.View;
import com.luutinhit.launcherios.searchview.SearchViewLayout;

/* loaded from: classes.dex */
public final /* synthetic */ class S implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f24694k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f24695l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f24696m;

    public /* synthetic */ S(Object obj, View view, int i6) {
        this.f24694k = i6;
        this.f24695l = obj;
        this.f24696m = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f24694k) {
            case 0:
                W w5 = (W) this.f24695l;
                boolean z5 = w5.f24716n;
                SearchViewLayout searchViewLayout = (SearchViewLayout) this.f24696m;
                if (z5) {
                    w5.g(searchViewLayout.getAlpha());
                    return;
                } else {
                    w5.f24714l.showFolderBlurBackground(searchViewLayout.getAlpha());
                    return;
                }
            case 1:
                W w6 = (W) this.f24695l;
                w6.getClass();
                float alpha = ((SearchViewLayout) this.f24696m).getAlpha();
                if (w6.f24716n) {
                    w6.g(alpha);
                    return;
                } else {
                    w6.f24714l.showFolderBlurBackground(alpha);
                    return;
                }
            default:
                ((View) ((androidx.appcompat.app.C) ((I0.j) this.f24695l).f1536l).f4857l.getParent()).invalidate();
                return;
        }
    }
}
