package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.dd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0562dd {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f11839a = new AtomicReference(null);

    /* renamed from: b, reason: collision with root package name */
    public final Object f11840b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public String f11841c = null;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f11842d = new AtomicBoolean(false);
    public final AtomicInteger e = new AtomicInteger(-1);

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference f11843f = new AtomicReference(null);
    public final AtomicReference g = new AtomicReference(null);

    /* renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f11844h = new ConcurrentHashMap(9);

    /* renamed from: i, reason: collision with root package name */
    public final Object f11845i;

    public C0562dd() {
        new AtomicReference(null);
        new ArrayBlockingQueue(20);
        this.f11845i = new Object();
    }

    public static final boolean h(Context context) {
        C1161r7 c1161r7 = AbstractC1293u7.f14571c0;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            int a6 = e2.d.a(context, ModuleDescriptor.MODULE_ID);
            C1161r7 c1161r72 = AbstractC1293u7.f14578d0;
            SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
            if (a6 >= ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).intValue()) {
                if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14584e0)).booleanValue()) {
                    try {
                        context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                        return false;
                    } catch (ClassNotFoundException unused) {
                        return true;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final String a(Context context) {
        Object i6;
        if (g(context) && (i6 = i(context, "generateEventId")) != null) {
            return i6.toString();
        }
        return null;
    }

    public final String b(Context context) {
        if (g(context)) {
            C1161r7 c1161r7 = AbstractC1293u7.f14558a0;
            B1.r rVar = B1.r.f441d;
            long longValue = ((Long) rVar.f444c.a(c1161r7)).longValue();
            if (longValue < 0) {
                return (String) i(context, "getAppInstanceId");
            }
            AtomicReference atomicReference = this.f11839a;
            if (atomicReference.get() == null) {
                C1161r7 c1161r72 = AbstractC1293u7.f14565b0;
                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).intValue(), ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).intValue(), 1L, TimeUnit.MINUTES, new LinkedBlockingQueue(), new ThreadFactoryC0518cd(0));
                while (!atomicReference.compareAndSet(null, threadPoolExecutor) && (atomicReference.get() == null || atomicReference.get() == null)) {
                }
            }
            try {
                return (String) ((ExecutorService) atomicReference.get()).submit(new CallableC0808j5(2, this, context)).get(longValue, TimeUnit.MILLISECONDS);
            } catch (TimeoutException unused) {
                return "TIME_OUT";
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    public final String c(Context context) {
        if (!g(context)) {
            return null;
        }
        synchronized (this.f11840b) {
            try {
                String str = this.f11841c;
                if (str != null) {
                    return str;
                }
                String str2 = (String) i(context, "getGmpAppId");
                this.f11841c = str2;
                return str2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Context context, String str, Map map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            for (String str2 : map.keySet()) {
                bundle.putString(str2, (String) map.get(str2));
            }
        }
        l(context, "_ac", str, bundle);
    }

    public final void e(Context context, String str, Map map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            for (String str2 : map.keySet()) {
                bundle.putString(str2, (String) map.get(str2));
            }
        }
        l(context, "_ai", str, bundle);
    }

    public final void f(Context context, String str, String str2, String str3, int i6) {
        if (!g(context)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str2);
        bundle.putString("reward_type", str3);
        bundle.putInt("reward_value", i6);
        l(context, "_ar", str, bundle);
        com.google.android.gms.ads.internal.util.E.k("Log a Firebase reward video event, reward type: " + str3 + ", reward value: " + i6);
    }

    public final boolean g(Context context) {
        int c6;
        C1161r7 c1161r7 = AbstractC1293u7.f14523U;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && !this.f11842d.get()) {
            if (!((Boolean) rVar.f444c.a(AbstractC1293u7.f0)).booleanValue()) {
                AtomicInteger atomicInteger = this.e;
                if (atomicInteger.get() == -1) {
                    E1.f fVar = C0035p.f435f.f436a;
                    T1.f fVar2 = T1.f.f3189b;
                    if (fVar2.c(context, 12451000) == 0 || ((c6 = fVar2.c(context, 12451000)) != 0 && c6 != 2)) {
                        atomicInteger.set(1);
                    } else {
                        E1.k.h("Google Play Service is out of date, the Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires updated Google Play Service.");
                        atomicInteger.set(0);
                    }
                }
                if (atomicInteger.get() == 1) {
                }
            }
            return true;
        }
        return false;
    }

    public final Object i(Context context, String str) {
        AtomicReference atomicReference = this.f11843f;
        if (!n(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
            return null;
        }
        try {
            return j(context, str).invoke(atomicReference.get(), null);
        } catch (Exception unused) {
            m(str, true);
            return null;
        }
    }

    public final Method j(Context context, String str) {
        ConcurrentHashMap concurrentHashMap = this.f11844h;
        Method method = (Method) concurrentHashMap.get(str);
        if (method != null) {
            return method;
        }
        try {
            Method declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str, null);
            concurrentHashMap.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception unused) {
            m(str, false);
            return null;
        }
    }

    public final void k(Context context, String str, String str2) {
        AtomicReference atomicReference = this.f11843f;
        if (n(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
            ConcurrentHashMap concurrentHashMap = this.f11844h;
            Method method = (Method) concurrentHashMap.get(str2);
            if (method == null) {
                try {
                    method = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str2, String.class);
                    concurrentHashMap.put(str2, method);
                } catch (Exception unused) {
                    m(str2, false);
                    method = null;
                }
            }
            try {
                method.invoke(atomicReference.get(), str);
                com.google.android.gms.ads.internal.util.E.k("Invoke Firebase method " + str2 + ", Ad Unit Id: " + str);
            } catch (Exception unused2) {
                m(str2, false);
            }
        }
    }

    public final void l(Context context, String str, String str2, Bundle bundle) {
        if (g(context)) {
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putLong("_aeid", Long.parseLong(str2));
            } catch (NullPointerException | NumberFormatException unused) {
                "Invalid event ID: ".concat(String.valueOf(str2));
                E1.k.f();
            }
            if ("_ac".equals(str)) {
                bundle2.putInt("_r", 1);
            }
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            AtomicReference atomicReference = this.f11843f;
            if (n(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
                ConcurrentHashMap concurrentHashMap = this.f11844h;
                Method method = (Method) concurrentHashMap.get("logEventInternal");
                if (method == null) {
                    try {
                        method = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod("logEventInternal", String.class, String.class, Bundle.class);
                        concurrentHashMap.put("logEventInternal", method);
                    } catch (Exception unused2) {
                        m("logEventInternal", true);
                        method = null;
                    }
                }
                try {
                    method.invoke(atomicReference.get(), "am", str, bundle2);
                } catch (Exception unused3) {
                    m("logEventInternal", true);
                }
            }
        }
    }

    public final void m(String str, boolean z5) {
        AtomicBoolean atomicBoolean = this.f11842d;
        if (!atomicBoolean.get()) {
            E1.k.h("Invoke Firebase method " + str + " error.");
            if (z5) {
                E1.k.h("The Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires the latest Firebase SDK jar, but Firebase SDK is either missing or out of date");
                atomicBoolean.set(true);
            }
        }
    }

    public final boolean n(Context context, String str, AtomicReference atomicReference, boolean z5) {
        if (atomicReference.get() == null) {
            try {
                Object invoke = context.getClassLoader().loadClass(str).getDeclaredMethod("getInstance", Context.class).invoke(null, context);
                while (!atomicReference.compareAndSet(null, invoke) && (atomicReference.get() == null || atomicReference.get() == null)) {
                }
            } catch (Exception unused) {
                m("getInstance", z5);
                return false;
            }
        }
        return true;
    }
}
