package H2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.luutinhit.launcher6.BlurScreenLayout;
import r0.C2074i;

/* loaded from: classes.dex */
public final class c extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1449k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f1450l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1451m;

    public /* synthetic */ c(int i6, Object obj) {
        this.f1449k = i6;
        this.f1451m = obj;
        this.f1450l = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f1449k) {
            case 0:
                this.f1450l = true;
                return;
            case 1:
                this.f1450l = true;
                BlurScreenLayout blurScreenLayout = (BlurScreenLayout) this.f1451m;
                if (blurScreenLayout.f16542R == animator) {
                    blurScreenLayout.f16542R = null;
                    return;
                }
                return;
            default:
                this.f1450l = true;
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f1449k) {
            case 0:
                i iVar = (i) this.f1451m;
                iVar.f1493r = 0;
                iVar.f1487l = null;
                if (!this.f1450l) {
                    iVar.f1494s.a(4, false);
                    return;
                }
                return;
            case 1:
                BlurScreenLayout blurScreenLayout = (BlurScreenLayout) this.f1451m;
                if (blurScreenLayout.f16542R == animator) {
                    blurScreenLayout.f16542R = null;
                }
                if (!this.f1450l && blurScreenLayout.f16536L) {
                    blurScreenLayout.g(1.0f);
                    return;
                }
                return;
            default:
                if (this.f1450l) {
                    this.f1450l = false;
                    return;
                }
                C2074i c2074i = (C2074i) this.f1451m;
                if (((Float) c2074i.f23735J.getAnimatedValue()).floatValue() == 0.0f) {
                    c2074i.f23736K = 0;
                    c2074i.l(0);
                    return;
                } else {
                    c2074i.f23736K = 2;
                    c2074i.f23728C.invalidate();
                    return;
                }
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f1449k) {
            case 0:
                i iVar = (i) this.f1451m;
                iVar.f1494s.a(0, false);
                iVar.f1493r = 1;
                iVar.f1487l = animator;
                this.f1450l = false;
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public c(i iVar) {
        this.f1449k = 0;
        this.f1451m = iVar;
    }
}
