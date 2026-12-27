package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.internal.ads.cd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ThreadFactoryC0518cd implements ThreadFactory {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11620k;

    /* renamed from: l, reason: collision with root package name */
    public final Serializable f11621l;

    public /* synthetic */ ThreadFactoryC0518cd(String str) {
        this.f11620k = 2;
        this.f11621l = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f11620k) {
            case 0:
                return new Thread(runnable, Up.j(((AtomicInteger) this.f11621l).getAndIncrement(), "AdWorker(SCION_TASK_EXECUTOR) #"));
            case 1:
                return new Thread(runnable, Up.j(((AtomicInteger) this.f11621l).getAndIncrement(), "AdWorker(NG) #"));
            default:
                return new Thread(runnable, (String) this.f11621l);
        }
    }

    public ThreadFactoryC0518cd(int i6) {
        this.f11620k = i6;
        switch (i6) {
            case 1:
                this.f11621l = new AtomicInteger(1);
                return;
            default:
                this.f11621l = new AtomicInteger(1);
                return;
        }
    }
}
