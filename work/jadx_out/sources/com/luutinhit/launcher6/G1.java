package com.luutinhit.launcher6;

/* loaded from: classes.dex */
public final class G1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f16929k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Launcher f16930l;

    public G1(Launcher launcher, long j6) {
        this.f16930l = launcher;
        this.f16929k = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Workspace workspace = this.f16930l.mWorkspace;
        workspace.o0(workspace.T0(this.f16929k), 950);
    }
}
