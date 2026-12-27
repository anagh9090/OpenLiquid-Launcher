package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.content.SharedPreferences;
import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.openweathermodel.HourlyResponse;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import n.ExecutorC1965a;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1600c implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18838k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f18839l;

    public /* synthetic */ RunnableC1600c(Context context, int i6) {
        this.f18838k = i6;
        this.f18839l = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.f18838k) {
            case 0:
                AppSuggestionsWidget.f18485t1 = null;
                AppSuggestionsWidget.S0(this.f18839l);
                return;
            case 1:
                Context context = this.f18839l;
                int i6 = 0;
                try {
                    CurrentResponse currentResponse = (CurrentResponse) com.luutinhit.weather.network.n.A(new File(context.getFilesDir(), "current_weather.json"), CurrentResponse.class);
                    if (currentResponse != null) {
                        com.luutinhit.weather.network.n.I(context, com.luutinhit.weather.network.n.g(context), currentResponse, com.luutinhit.weather.network.n.k(context));
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    try {
                        HourlyResponse hourlyResponse = (HourlyResponse) com.luutinhit.weather.network.n.A(new File(context.getFilesDir(), "hourly_weather.json"), HourlyResponse.class);
                        if (hourlyResponse != null) {
                            com.luutinhit.weather.network.n.K(context, hourlyResponse);
                            z5 = true;
                        }
                        if (z5) {
                            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("weather_shared_cache_meta", 0);
                            sharedPreferences.edit().putLong("cache_version", sharedPreferences.getLong("cache_version", 0L) + 1).apply();
                        }
                        synchronized (com.luutinhit.weather.network.n.f20964E) {
                            com.luutinhit.weather.network.n.f20963D = true;
                            ArrayList arrayList3 = com.luutinhit.weather.network.n.f20965F;
                            arrayList2 = new ArrayList(arrayList3);
                            arrayList3.clear();
                        }
                        if (z5) {
                            int size = arrayList2.size();
                            while (i6 < size) {
                                Object obj = arrayList2.get(i6);
                                i6++;
                                try {
                                    ((Runnable) obj).run();
                                } catch (Throwable unused) {
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            th.getMessage();
                            synchronized (com.luutinhit.weather.network.n.f20964E) {
                                com.luutinhit.weather.network.n.f20963D = true;
                                ArrayList arrayList4 = com.luutinhit.weather.network.n.f20965F;
                                arrayList = new ArrayList(arrayList4);
                                arrayList4.clear();
                            }
                            if (z5) {
                                int size2 = arrayList.size();
                                while (i6 < size2) {
                                    Object obj2 = arrayList.get(i6);
                                    i6++;
                                    try {
                                        ((Runnable) obj2).run();
                                    } catch (Throwable unused2) {
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            synchronized (com.luutinhit.weather.network.n.f20964E) {
                                com.luutinhit.weather.network.n.f20963D = true;
                                ArrayList arrayList5 = com.luutinhit.weather.network.n.f20965F;
                                ArrayList arrayList6 = new ArrayList(arrayList5);
                                arrayList5.clear();
                                if (z5) {
                                    int size3 = arrayList6.size();
                                    while (i6 < size3) {
                                        Object obj3 = arrayList6.get(i6);
                                        i6++;
                                        try {
                                            ((Runnable) obj3).run();
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                }
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z5 = false;
                }
            case 2:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new RunnableC1600c(this.f18839l, 3));
                return;
            default:
                p0.c.t(this.f18839l, new ExecutorC1965a(1), p0.c.f23398a, false);
                return;
        }
    }
}
