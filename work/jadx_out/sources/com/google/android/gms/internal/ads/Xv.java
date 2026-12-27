package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class Xv implements Executor {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Executor f10977k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Mv f10978l;

    public Xv(Executor executor, Mv mv) {
        this.f10977k = executor;
        this.f10978l = mv;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.f10977k.execute(runnable);
        } catch (RejectedExecutionException e) {
            this.f10978l.g(e);
        }
    }
}
