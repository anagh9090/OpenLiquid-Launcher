package com.luutinhit.launcher6;

/* renamed from: com.luutinhit.launcher6.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1662w implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19358k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ BlurScreenLayout f19359l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f19360m;

    public /* synthetic */ RunnableC1662w(BlurScreenLayout blurScreenLayout, float f6, int i6) {
        this.f19358k = i6;
        this.f19359l = blurScreenLayout;
        this.f19360m = f6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f6 = this.f19360m;
        BlurScreenLayout blurScreenLayout = this.f19359l;
        switch (this.f19358k) {
            case 0:
                Boolean bool = BlurScreenLayout.f16524T;
                blurScreenLayout.e(f6);
                return;
            case 1:
                Boolean bool2 = BlurScreenLayout.f16524T;
                blurScreenLayout.h(f6);
                return;
            default:
                Boolean bool3 = BlurScreenLayout.f16524T;
                blurScreenLayout.f(f6);
                return;
        }
    }
}
