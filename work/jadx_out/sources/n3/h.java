package n3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.S1;

/* loaded from: classes.dex */
public final class h extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23145k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f23146l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ j f23147m;

    public /* synthetic */ h(j jVar, boolean z5, int i6) {
        this.f23145k = i6;
        this.f23147m = jVar;
        this.f23146l = z5;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f23145k) {
            case 0:
                j jVar = this.f23147m;
                jVar.h1 = null;
                jVar.f23202v1 = true;
                jVar.f23205z1 = 1.0f;
                jVar.f23193l1 = true;
                jVar.t0();
                DragLayer.LayoutParams layoutParams = (DragLayer.LayoutParams) jVar.getLayoutParams();
                int i6 = jVar.f23171V0;
                if (layoutParams != null) {
                    layoutParams.f16728b = jVar.f23170U1;
                    layoutParams.f16729c = jVar.f23172V1;
                    ((FrameLayout.LayoutParams) layoutParams).width = i6;
                    ((FrameLayout.LayoutParams) layoutParams).height = jVar.f23173W0;
                }
                if (jVar.getLeft() != jVar.f23170U1 || jVar.getTop() != jVar.f23172V1 || jVar.getRight() != jVar.f23170U1 + i6 || jVar.getBottom() != jVar.f23172V1 + jVar.f23173W0) {
                    int i7 = jVar.f23170U1;
                    int i8 = jVar.f23172V1;
                    jVar.layout(i7, i8, i6 + i7, jVar.f23173W0 + i8);
                }
                jVar.setVisibility(0);
                jVar.setAlpha(1.0f);
                g gVar = jVar.f23183b1;
                if (gVar != null) {
                    gVar.setScaleX(1.0f);
                    jVar.f23183b1.setScaleY(1.0f);
                    jVar.f23183b1.setAlpha(1.0f);
                }
                jVar.u0();
                if (jVar.B()) {
                    jVar.setMotionLodEnabled(false);
                }
                if (this.f23146l) {
                    S1.e(0, jVar);
                }
                jVar.q();
                return;
            default:
                j jVar2 = this.f23147m;
                jVar2.h1 = null;
                if (this.f23146l) {
                    S1.e(0, jVar2);
                }
                jVar2.q0();
                return;
        }
    }
}
