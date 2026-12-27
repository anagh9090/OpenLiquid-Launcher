package D3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.luutinhit.launcher6.core.LiquidGlassView;
import java.util.List;
import w3.F;

/* loaded from: classes.dex */
public final class p extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public boolean f941k = false;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f942l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Runnable f943m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ s f944n;

    public p(s sVar, float f6, Runnable runnable) {
        this.f944n = sVar;
        this.f942l = f6;
        this.f943m = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f941k = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        List list;
        if (!this.f941k) {
            s sVar = this.f944n;
            float f6 = this.f942l;
            sVar.b(f6);
            F f7 = sVar.f968H;
            if (f7 != null) {
                if (f6 > 0.5f) {
                    f7.b(1.0f);
                } else {
                    if (f7.g != 1.0f) {
                        f7.g = 1.0f;
                        f7.a(1.0f);
                    }
                    f7.c();
                }
                f7.f24576o = false;
                f7.f24577p = false;
                f7.f24575n = false;
                f7.f24569h = null;
                f7.f24570i = null;
                f7.f24571j = null;
                f7.f24572k = null;
            }
            LiquidGlassView liquidGlassView = sVar.f1008v;
            if (liquidGlassView != null && liquidGlassView.B()) {
                sVar.f1008v.b0();
            }
            if (f6 > 0.5f && (list = sVar.f987d0) != null && !sVar.f967G) {
                String str = sVar.f988e0;
                String str2 = sVar.f0;
                sVar.f987d0 = null;
                sVar.f988e0 = null;
                sVar.f0 = null;
                sVar.c(str, str2, list);
            }
            this.f943m.run();
        }
    }
}
