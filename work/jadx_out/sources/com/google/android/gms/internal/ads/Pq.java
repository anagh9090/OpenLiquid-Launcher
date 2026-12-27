package com.google.android.gms.internal.ads;

import a2.C0162a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class Pq implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9785a;

    public /* synthetic */ Pq(int i6) {
        this.f9785a = i6;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, com.google.android.gms.internal.ads.Uq] */
    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        Wv c0250Ad;
        Wv wv;
        switch (this.f9785a) {
            case 0:
                return new Nq();
            case 1:
                return C0162a.f4604a;
            case 2:
                ?? obj = new Object();
                obj.f10472a = null;
                return obj;
            case 3:
                return new C0663fr();
            case 4:
                C0250Ad c0250Ad2 = AbstractC0257Bd.e;
                Ct.C(c0250Ad2);
                return c0250Ad2;
            case 5:
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                if (unconfigurableExecutorService instanceof Wv) {
                    wv = (Wv) unconfigurableExecutorService;
                } else {
                    if (unconfigurableExecutorService instanceof ScheduledExecutorService) {
                        c0250Ad = new ScheduledExecutorServiceC0450aw((ScheduledExecutorService) unconfigurableExecutorService);
                    } else {
                        c0250Ad = new C0250Ad(unconfigurableExecutorService);
                    }
                    wv = c0250Ad;
                }
                Ct.C(wv);
                return wv;
            case 6:
                C0250Ad c0250Ad3 = AbstractC0257Bd.e;
                Ct.C(c0250Ad3);
                return c0250Ad3;
            default:
                return new ThreadFactoryC0518cd(1);
        }
    }
}
