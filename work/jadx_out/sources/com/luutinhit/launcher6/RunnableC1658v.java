package com.luutinhit.launcher6;

/* renamed from: com.luutinhit.launcher6.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1658v implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19334k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ BlurScreenLayout f19335l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f19336m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C f19337n;

    public /* synthetic */ RunnableC1658v(BlurScreenLayout blurScreenLayout, int i6, C c6, int i7) {
        this.f19334k = i7;
        this.f19335l = blurScreenLayout;
        this.f19336m = i6;
        this.f19337n = c6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6 = this.f19336m;
        BlurScreenLayout blurScreenLayout = this.f19335l;
        C c6 = this.f19337n;
        switch (this.f19334k) {
            case 0:
                Boolean bool = BlurScreenLayout.f16524T;
                blurScreenLayout.f16547n.post(new RunnableC1646s(blurScreenLayout, i6, blurScreenLayout.i(i6, 2, c6, false), 1));
                return;
            default:
                Boolean bool2 = BlurScreenLayout.f16524T;
                blurScreenLayout.f16547n.post(new RunnableC1646s(blurScreenLayout, i6, blurScreenLayout.i(i6, 0, c6, false), 0));
                return;
        }
    }
}
