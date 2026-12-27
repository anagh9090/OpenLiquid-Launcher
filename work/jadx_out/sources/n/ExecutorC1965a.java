package n;

import java.util.concurrent.Executor;

/* renamed from: n.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ExecutorC1965a implements Executor {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23108k;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f23108k) {
            case 0:
                C1966b.o0().f23111o.f23113p.execute(runnable);
                return;
            default:
                runnable.run();
                return;
        }
    }
}
