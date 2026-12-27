package androidx.constraintlayout.motion.widget;

import android.view.View;

/* loaded from: classes.dex */
public final class r implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f5549k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f5550l;

    public /* synthetic */ r(int i6, View view) {
        this.f5549k = i6;
        this.f5550l = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar;
        x xVar2;
        switch (this.f5549k) {
            case 0:
                xVar = ((MotionLayout) this.f5550l).mStateCache;
                xVar.a();
                return;
            case 1:
                ((MotionLayout) this.f5550l).mInRotation = false;
                return;
            case 2:
                xVar2 = ((MotionLayout) this.f5550l).mStateCache;
                xVar2.a();
                return;
            default:
                this.f5550l.setNestedScrollingEnabled(true);
                return;
        }
    }
}
