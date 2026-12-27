package com.google.android.gms.internal.ads;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class V4 implements ThreadFactory {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10510k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicInteger f10511l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f10512m;

    public V4() {
        this.f10510k = 0;
        this.f10512m = Executors.defaultThreadFactory();
        this.f10511l = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f10510k) {
            case 0:
                AtomicInteger atomicInteger = this.f10511l;
                Thread newThread = ((ThreadFactory) this.f10512m).newThread(runnable);
                newThread.setName("gads-" + atomicInteger.getAndIncrement());
                return newThread;
            default:
                return new Thread(runnable, "AdWorker(" + ((String) this.f10512m) + ") #" + this.f10511l.getAndIncrement());
        }
    }

    public V4(String str) {
        this.f10510k = 1;
        this.f10512m = str;
        this.f10511l = new AtomicInteger(1);
    }
}
