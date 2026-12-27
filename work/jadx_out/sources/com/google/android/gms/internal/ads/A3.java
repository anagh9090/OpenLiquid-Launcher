package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class A3 implements Executor {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7151k;

    /* renamed from: l, reason: collision with root package name */
    public final Handler f7152l;

    public /* synthetic */ A3(Handler handler, int i6) {
        this.f7151k = i6;
        this.f7152l = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f7151k) {
            case 0:
                this.f7152l.post(runnable);
                return;
            case 1:
                this.f7152l.post(runnable);
                return;
            case 2:
                this.f7152l.post(runnable);
                return;
            default:
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    try {
                        runnable.run();
                        return;
                    } catch (Throwable th) {
                        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                        if (A1.r.f67A.g.e != null) {
                            try {
                                ((Boolean) AbstractC0593e8.f11988b.t()).booleanValue();
                            } catch (IllegalStateException unused) {
                            }
                        }
                        throw th;
                    }
                }
                ((com.google.android.gms.ads.internal.util.F) this.f7152l).post(runnable);
                return;
        }
    }

    public A3() {
        this.f7151k = 3;
        this.f7152l = new Xs(Looper.getMainLooper(), 0);
    }
}
