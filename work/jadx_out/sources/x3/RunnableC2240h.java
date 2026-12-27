package x3;

import com.luutinhit.launcher6.util.overscroll.OverScrollLayout;

/* renamed from: x3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC2240h implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public float f25036k;

    /* renamed from: l, reason: collision with root package name */
    public float f25037l;

    /* renamed from: m, reason: collision with root package name */
    public long f25038m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ OverScrollLayout f25039n;

    public RunnableC2240h(OverScrollLayout overScrollLayout) {
        this.f25039n = overScrollLayout;
    }

    public final void a(float f6, float f7) {
        this.f25036k = f6;
        this.f25037l = f7;
        this.f25038m = System.currentTimeMillis();
        run();
    }

    @Override // java.lang.Runnable
    public final void run() {
        long currentTimeMillis = System.currentTimeMillis() - this.f25038m;
        OverScrollLayout overScrollLayout = this.f25039n;
        if (currentTimeMillis < 100) {
            overScrollLayout.mSmoothScrollBy((int) (this.f25036k * 100.0f), (int) (this.f25037l * 100.0f));
            overScrollLayout.postDelayed(this, 100L);
        } else if (currentTimeMillis > 100) {
            overScrollLayout.mSmoothScrollTo(0, 0);
        }
    }
}
