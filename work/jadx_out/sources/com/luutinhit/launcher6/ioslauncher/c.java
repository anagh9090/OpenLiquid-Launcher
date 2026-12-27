package com.luutinhit.launcher6.ioslauncher;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18386k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ IOSLauncher f18387l;

    public /* synthetic */ c(IOSLauncher iOSLauncher, int i6) {
        this.f18386k = i6;
        this.f18387l = iOSLauncher;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18386k) {
            case 0:
                IOSLauncher.o0(this.f18387l);
                return;
            case 1:
                IOSLauncher.k0(this.f18387l);
                return;
            case 2:
                IOSLauncher.q0(this.f18387l);
                return;
            default:
                IOSLauncher.i0(this.f18387l);
                return;
        }
    }
}
