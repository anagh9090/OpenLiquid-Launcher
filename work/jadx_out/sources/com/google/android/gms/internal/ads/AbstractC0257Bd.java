package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.Bd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0257Bd {

    /* renamed from: a, reason: collision with root package name */
    public static final C0250Ad f7309a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0250Ad f7310b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0250Ad f7311c;

    /* renamed from: d, reason: collision with root package name */
    public static final C1526zd f7312d;
    public static final C0250Ad e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0250Ad f7313f;

    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.concurrent.ScheduledThreadPoolExecutor, com.google.android.gms.internal.ads.zd] */
    static {
        ThreadPoolExecutor threadPoolExecutor;
        C1161r7 c1161r7 = AbstractC1293u7.oa;
        B1.r rVar = B1.r.f441d;
        if (rVar.f444c.b(c1161r7) != null) {
            SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
            if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.b(c1161r7)).booleanValue()) {
                C1161r7 c1161r72 = AbstractC1293u7.pa;
                if (sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.b(c1161r72) != null) {
                    C1161r7 c1161r73 = AbstractC1293u7.qa;
                    if (sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.b(c1161r73) != null) {
                        threadPoolExecutor = new ThreadPoolExecutor(((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.b(c1161r72)).intValue(), ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.b(c1161r72)).intValue(), 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new V4("Default"));
                        threadPoolExecutor.allowCoreThreadTimeOut(((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.b(c1161r73)).booleanValue());
                        f7309a = new C0250Ad((Executor) threadPoolExecutor);
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(5, 5, 10L, timeUnit, new LinkedBlockingQueue(), new V4("Loader"));
                        threadPoolExecutor2.allowCoreThreadTimeOut(true);
                        f7310b = new C0250Ad((Executor) threadPoolExecutor2);
                        ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new V4("Activeview"));
                        threadPoolExecutor3.allowCoreThreadTimeOut(true);
                        f7311c = new C0250Ad((Executor) threadPoolExecutor3);
                        f7312d = new ScheduledThreadPoolExecutor(3, new V4("Schedule"));
                        e = new C0250Ad(new A3());
                        f7313f = new C0250Ad(Lv.f9260k);
                    }
                }
            }
        }
        threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new V4("Default"));
        f7309a = new C0250Ad((Executor) threadPoolExecutor);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor22 = new ThreadPoolExecutor(5, 5, 10L, timeUnit2, new LinkedBlockingQueue(), new V4("Loader"));
        threadPoolExecutor22.allowCoreThreadTimeOut(true);
        f7310b = new C0250Ad((Executor) threadPoolExecutor22);
        ThreadPoolExecutor threadPoolExecutor32 = new ThreadPoolExecutor(1, 1, 10L, timeUnit2, new LinkedBlockingQueue(), new V4("Activeview"));
        threadPoolExecutor32.allowCoreThreadTimeOut(true);
        f7311c = new C0250Ad((Executor) threadPoolExecutor32);
        f7312d = new ScheduledThreadPoolExecutor(3, new V4("Schedule"));
        e = new C0250Ad(new A3());
        f7313f = new C0250Ad(Lv.f9260k);
    }
}
