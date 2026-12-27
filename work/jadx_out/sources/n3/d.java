package n3;

import android.animation.ValueAnimator;
import android.os.Build;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.S1;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23139k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ j f23140l;

    public /* synthetic */ d(j jVar, int i6) {
        this.f23139k = i6;
        this.f23140l = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        int i6 = 0;
        j jVar = this.f23140l;
        int i7 = 1;
        switch (this.f23139k) {
            case 0:
                Launcher launcher = jVar.f23163Q0;
                if (launcher != null) {
                    launcher.cancelShakingAnimation();
                    launcher.openWidgetView(true, true);
                    return;
                }
                return;
            default:
                if (jVar.f23161P0 && jVar.getParent() != null && jVar.v0()) {
                    jVar.o0();
                    boolean B5 = jVar.B();
                    boolean z6 = !B5;
                    if (!B5) {
                        S1.e(2, jVar);
                    }
                    jVar.f23202v1 = false;
                    jVar.w1 = false;
                    jVar.f23203x1 = true;
                    jVar.f23204y1 = false;
                    jVar.f23205z1 = 0.0f;
                    jVar.f23148A1 = 0.0f;
                    jVar.n0();
                    if (jVar.B()) {
                        jVar.setMotionLodEnabled(true);
                    }
                    if (!jVar.m1 && jVar.B() && Build.VERSION.SDK_INT >= 33) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        jVar.l0(1.0f, 1.0f, 1.0f);
                        jVar.f23193l1 = false;
                        jVar.setVisibility(0);
                        jVar.setAlpha(0.004f);
                    } else {
                        jVar.l0(0.0f, 0.0f, 0.0f);
                        jVar.setVisibility(0);
                        jVar.setAlpha(0.0f);
                    }
                    long max = Math.max(1L, Math.round(538.0f));
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.setDuration(max);
                    ofFloat.setInterpolator(null);
                    ofFloat.addUpdateListener(new e(jVar, 1));
                    ofFloat.addListener(new h(jVar, z6, i6));
                    jVar.h1 = ofFloat;
                    if (!jVar.m1) {
                        jVar.m1 = true;
                        com.luutinhit.launcherios.themestudio.n nVar = new com.luutinhit.launcherios.themestudio.n(jVar, ofFloat, z5, i7);
                        jVar.f23194n1 = nVar;
                        jVar.postOnAnimation(nVar);
                        return;
                    }
                    ofFloat.start();
                    return;
                }
                jVar.q0();
                return;
        }
    }
}
