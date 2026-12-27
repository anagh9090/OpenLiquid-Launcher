package r2;

import java.util.concurrent.Executor;
import s1.m;

/* loaded from: classes.dex */
public final class j implements Executor {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23893k;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f23893k) {
            case 0:
                runnable.run();
                return;
            case 1:
                m.f().post(runnable);
                return;
            default:
                runnable.run();
                return;
        }
    }
}
