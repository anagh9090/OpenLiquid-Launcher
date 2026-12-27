package com.luutinhit.launcher6;

/* renamed from: com.luutinhit.launcher6.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1666x implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19592k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ BlurScreenLayout f19593l;

    public /* synthetic */ RunnableC1666x(BlurScreenLayout blurScreenLayout, int i6) {
        this.f19592k = i6;
        this.f19593l = blurScreenLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BlurScreenLayout blurScreenLayout = this.f19593l;
        switch (this.f19592k) {
            case 0:
                BlurScreenLayout.b(blurScreenLayout);
                return;
            case 1:
                Boolean bool = BlurScreenLayout.f16524T;
                blurScreenLayout.A(true);
                return;
            default:
                BlurScreenLayout.a(blurScreenLayout);
                return;
        }
    }
}
