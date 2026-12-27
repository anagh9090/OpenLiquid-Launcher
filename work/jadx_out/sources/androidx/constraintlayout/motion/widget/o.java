package androidx.constraintlayout.motion.widget;

import android.view.animation.Interpolator;
import v.C2162e;

/* loaded from: classes.dex */
public final class o implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5515a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2162e f5516b;

    public /* synthetic */ o(C2162e c2162e, int i6) {
        this.f5515a = i6;
        this.f5516b = c2162e;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        switch (this.f5515a) {
            case 0:
                return (float) this.f5516b.a(f6);
            case 1:
                return (float) this.f5516b.a(f6);
            default:
                return (float) this.f5516b.a(f6);
        }
    }
}
