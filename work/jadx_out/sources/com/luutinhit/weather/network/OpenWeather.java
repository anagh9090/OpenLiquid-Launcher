package com.luutinhit.weather.network;

import B3.t;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.android.gms.internal.ads.Up;
import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.openweathermodel.DailyResponse;
import com.luutinhit.weather.model.openweathermodel.HourlyResponse;
import com.luutinhit.weather.network.n;
import com.luutinhit.weather.network.o;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import t4.AbstractC2142f;
import w3.j0;

@Keep
/* loaded from: classes.dex */
public class OpenWeather {
    private static final OpenWeather mInstance = new OpenWeather();
    private final d4.m mRepository = d4.m.f21194m;

    public static OpenWeather getInstance() {
        return mInstance;
    }

    public static String read(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                FileInputStream openFileInput = context.openFileInput(str);
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(openFileInput, StandardCharsets.UTF_8);
                    try {
                        BufferedReader bufferedReader = new BufferedReader(inputStreamReader, 4096);
                        try {
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                sb.append(readLine);
                            }
                            String sb2 = sb.toString();
                            bufferedReader.close();
                            inputStreamReader.close();
                            if (openFileInput != null) {
                                openFileInput.close();
                            }
                            return sb2;
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            inputStreamReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public void checkLocationChangeOnUnlock(Context context) {
        d4.m mVar = this.mRepository;
        if (context != null) {
            if (mVar.k()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j6 = mVar.f21204l;
                if (j6 > 0 && elapsedRealtime - j6 < 600000) {
                    return;
                }
                mVar.f21204l = elapsedRealtime;
                AbstractC2142f.f24195b.b(new t(23, mVar, context.getApplicationContext()));
                return;
            }
            return;
        }
        mVar.getClass();
    }

    public d getUnit() {
        return this.mRepository.f21195a;
    }

    public boolean hasListeners() {
        return this.mRepository.k();
    }

    public void notifyCrossProcessCurrent(String str, CurrentResponse currentResponse) {
        this.mRepository.b(str, currentResponse, null);
    }

    public void notifyCrossProcessDaily(String str, DailyResponse dailyResponse) {
        d4.m mVar = this.mRepository;
        mVar.f21196b.post(new t(mVar, str, dailyResponse, 22));
    }

    public void notifyCrossProcessHourly(String str, HourlyResponse hourlyResponse) {
        d4.m mVar = this.mRepository;
        mVar.f21196b.post(new t(mVar, str, hourlyResponse, 24));
    }

    public void registerListener(o oVar) {
        this.mRepository.o(oVar);
    }

    public void requestWeather(Context context, final boolean z5, final o oVar) {
        d dVar;
        String str;
        m m5;
        final d4.m mVar = this.mRepository;
        mVar.getClass();
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        if (oVar != null) {
            mVar.o(oVar);
        }
        final boolean v5 = n.v(applicationContext);
        if (v5) {
            dVar = d.f20909l;
        } else {
            dVar = d.f20908k;
        }
        mVar.f21195a = dVar;
        if (v5) {
            str = "C";
        } else {
            str = "F";
        }
        final String str2 = str;
        final String e = n.e();
        final String o5 = Up.o(str2, "|", e);
        if (!z5 && (m5 = n.m(applicationContext)) != null && oVar != null) {
            mVar.c(oVar, m5);
        } else {
            AbstractC2142f.f24195b.b(new Runnable() { // from class: d4.h
                /* JADX WARN: Removed duplicated region for block: B:51:0x00db  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    com.luutinhit.weather.network.j jVar;
                    double[] dArr;
                    final m mVar2 = m.this;
                    final boolean z6 = z5;
                    final Context context2 = applicationContext;
                    final String str3 = str2;
                    final String str4 = e;
                    o oVar2 = oVar;
                    String str5 = o5;
                    final boolean z7 = v5;
                    mVar2.getClass();
                    if (!z6) {
                        long l2 = n.l(context2);
                        if (n.t(context2, 1, str3, str4, l2, 0.0d, 0.0d) && n.t(context2, 2, str3, str4, l2, 0.0d, 0.0d) && n.t(context2, 3, str3, str4, l2, 0.0d, 0.0d)) {
                            com.luutinhit.weather.network.m x2 = n.x(context2);
                            if (x2.f20956b != null && x2.f20957c != null && x2.f20958d != null) {
                                if (oVar2 != null) {
                                    mVar2.c(oVar2, x2);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    if (com.luutinhit.weather.network.c.c(context2) && !AbstractC1725a.b(context2)) {
                        synchronized (mVar2.f21198d) {
                            try {
                                if (mVar2.l(str5)) {
                                    mVar2.f21199f = true;
                                    return;
                                }
                                mVar2.e = true;
                                mVar2.f21199f = false;
                                mVar2.g = SystemClock.elapsedRealtime();
                                mVar2.f21200h = str5;
                                int i6 = mVar2.f21203k + 1;
                                mVar2.f21203k = i6;
                                if (!z6) {
                                    Object obj = n.f20967a;
                                    SharedPreferences o6 = n.o(context2.getApplicationContext());
                                    long j6 = o6.getLong("cached_loc_ts", 0L);
                                    long currentTimeMillis = System.currentTimeMillis();
                                    if (j6 > 0) {
                                        long j7 = currentTimeMillis - j6;
                                        if (j7 >= 0 && j7 <= 120000 && o6.contains("cached_lat") && o6.contains("cached_lon")) {
                                            double longBitsToDouble = Double.longBitsToDouble(o6.getLong("cached_lat", 0L));
                                            double longBitsToDouble2 = Double.longBitsToDouble(o6.getLong("cached_lon", 0L));
                                            if (longBitsToDouble != 0.0d || longBitsToDouble2 != 0.0d) {
                                                dArr = new double[]{longBitsToDouble, longBitsToDouble2};
                                                if (dArr != null) {
                                                    mVar2.p(context2, dArr[0], dArr[1], false, z7, str3, str4, i6);
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                    dArr = null;
                                    if (dArr != null) {
                                    }
                                }
                                final int i7 = i6;
                                if (!j0.y(context2)) {
                                    mVar2.i(context2, z7, str3, str4, i7, com.luutinhit.weather.network.i.f20919k, false, z6, null);
                                    return;
                                }
                                try {
                                    jVar = new com.luutinhit.weather.network.j();
                                    try {
                                    } catch (Throwable th) {
                                        th = th;
                                        mVar2 = mVar2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                try {
                                    com.luutinhit.weather.network.h hVar = new com.luutinhit.weather.network.h() { // from class: d4.d
                                        @Override // com.luutinhit.weather.network.h
                                        public final void gotLocation(final Location location, final com.luutinhit.weather.network.i iVar) {
                                            final m mVar3 = m.this;
                                            mVar3.getClass();
                                            f4.e eVar = AbstractC2142f.f24195b;
                                            final String str6 = str3;
                                            final String str7 = str4;
                                            final int i8 = i7;
                                            final Context context3 = context2;
                                            final boolean z8 = z6;
                                            final boolean z9 = z7;
                                            eVar.b(new Runnable() { // from class: d4.f
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    m mVar4 = m.this;
                                                    int i9 = i8;
                                                    if (!mVar4.m(i9)) {
                                                        mVar4.h(i9);
                                                        return;
                                                    }
                                                    Location location2 = location;
                                                    Context context4 = context3;
                                                    boolean z10 = z8;
                                                    boolean z11 = z9;
                                                    String str8 = str6;
                                                    String str9 = str7;
                                                    if (location2 != null) {
                                                        double latitude = location2.getLatitude();
                                                        double longitude = location2.getLongitude();
                                                        mVar4.p(context4, latitude, longitude, z10, z11, str8, str9, i9);
                                                        n.H(context4, latitude, longitude);
                                                        return;
                                                    }
                                                    mVar4.i(context4, z11, str8, str9, i9, iVar, false, z10, null);
                                                }
                                            });
                                        }
                                    };
                                    mVar2 = mVar2;
                                    i7 = i7;
                                    context2 = context2;
                                    jVar.b(context2, hVar);
                                    return;
                                } catch (Throwable th3) {
                                    th = th3;
                                    mVar2 = mVar2;
                                    i7 = i7;
                                    context2 = context2;
                                    th.getMessage();
                                    mVar2.h(i7);
                                    mVar2.e(context2, th);
                                    return;
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                    if (oVar2 != null) {
                        mVar2.d(context2, oVar2);
                    }
                }
            });
        }
    }

    public void requestWeatherSmartRefresh(Context context, final o oVar) {
        d dVar;
        String str;
        final d4.m mVar = this.mRepository;
        mVar.getClass();
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        if (oVar != null) {
            mVar.o(oVar);
        }
        final boolean v5 = n.v(applicationContext);
        if (v5) {
            dVar = d.f20909l;
        } else {
            dVar = d.f20908k;
        }
        mVar.f21195a = dVar;
        if (v5) {
            str = "C";
        } else {
            str = "F";
        }
        final String str2 = str;
        final String e = n.e();
        final String o5 = Up.o(str2, "|", e);
        AbstractC2142f.f24195b.b(new Runnable() { // from class: d4.i
            @Override // java.lang.Runnable
            public final void run() {
                com.luutinhit.weather.network.j jVar;
                final m mVar2 = m.this;
                final Context context2 = applicationContext;
                final o oVar2 = oVar;
                String str3 = o5;
                final boolean z5 = v5;
                final String str4 = str2;
                final String str5 = e;
                mVar2.getClass();
                if (com.luutinhit.weather.network.c.c(context2) && !AbstractC1725a.b(context2)) {
                    synchronized (mVar2.f21198d) {
                        try {
                            if (mVar2.l(str3)) {
                                mVar2.f21199f = true;
                                return;
                            }
                            mVar2.e = true;
                            mVar2.f21199f = false;
                            mVar2.g = SystemClock.elapsedRealtime();
                            mVar2.f21200h = str3;
                            int i6 = mVar2.f21203k + 1;
                            mVar2.f21203k = i6;
                            if (!j0.y(context2)) {
                                mVar2.i(context2, z5, str4, str5, i6, com.luutinhit.weather.network.i.f20919k, true, false, oVar2);
                                return;
                            }
                            final int i7 = i6;
                            try {
                                jVar = new com.luutinhit.weather.network.j();
                            } catch (Throwable th) {
                                th = th;
                            }
                            try {
                                com.luutinhit.weather.network.h hVar = new com.luutinhit.weather.network.h() { // from class: d4.c
                                    @Override // com.luutinhit.weather.network.h
                                    public final void gotLocation(final Location location, final com.luutinhit.weather.network.i iVar) {
                                        final m mVar3 = m.this;
                                        mVar3.getClass();
                                        f4.e eVar = AbstractC2142f.f24195b;
                                        final String str6 = str4;
                                        final String str7 = str5;
                                        final o oVar3 = oVar2;
                                        final int i8 = i7;
                                        final Context context3 = context2;
                                        final boolean z6 = z5;
                                        eVar.b(new Runnable() { // from class: d4.e
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                m mVar4 = m.this;
                                                int i9 = i8;
                                                if (!mVar4.m(i9)) {
                                                    mVar4.h(i9);
                                                    return;
                                                }
                                                Location location2 = location;
                                                Context context4 = context3;
                                                boolean z7 = z6;
                                                String str8 = str6;
                                                String str9 = str7;
                                                o oVar4 = oVar3;
                                                if (location2 != null) {
                                                    double latitude = location2.getLatitude();
                                                    double longitude = location2.getLongitude();
                                                    mVar4.j(context4, latitude, longitude, z7, str8, str9, i9, oVar4);
                                                    n.H(context4, latitude, longitude);
                                                    return;
                                                }
                                                mVar4.i(context4, z7, str8, str9, i9, iVar, true, false, oVar4);
                                            }
                                        });
                                    }
                                };
                                i7 = i7;
                                context2 = context2;
                                jVar.b(context2, hVar);
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                i7 = i7;
                                context2 = context2;
                                th.getMessage();
                                mVar2.h(i7);
                                mVar2.e(context2, th);
                                return;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                if (oVar2 != null) {
                    mVar2.d(context2, oVar2);
                }
            }
        });
    }

    public void setUnit(d dVar) {
        d4.m mVar = this.mRepository;
        if (dVar != null) {
            mVar.f21195a = dVar;
        } else {
            mVar.getClass();
        }
    }

    public void unregisterListener(o oVar) {
        d4.m mVar = this.mRepository;
        if (oVar == null) {
            mVar.getClass();
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = mVar.f21197c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            o oVar2 = (o) weakReference.get();
            if (oVar2 == null || oVar2 == oVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    public static OpenWeather getInstance(int i6) {
        return mInstance;
    }

    public static OpenWeather getInstance(int i6, boolean z5) {
        return mInstance;
    }
}
