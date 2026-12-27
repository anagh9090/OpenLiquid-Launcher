package com.luutinhit.weather.network;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import com.luutinhit.launcherios.LauncherIOSApplication;
import com.luutinhit.launcherios.activity.u;
import d1.C1708b;
import java.util.concurrent.atomic.AtomicBoolean;
import m2.AbstractC1950b;
import m2.C1949a;
import t4.AbstractC2142f;
import w3.j0;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: n, reason: collision with root package name */
    public static volatile Location f20923n;

    /* renamed from: a, reason: collision with root package name */
    public volatile LocationManager f20924a;

    /* renamed from: b, reason: collision with root package name */
    public volatile u f20925b;

    /* renamed from: c, reason: collision with root package name */
    public volatile h f20926c;
    public volatile e g;

    /* renamed from: h, reason: collision with root package name */
    public volatile f f20929h;

    /* renamed from: d, reason: collision with root package name */
    public boolean f20927d = false;
    public boolean e = false;

    /* renamed from: f, reason: collision with root package name */
    public final Handler f20928f = new Handler(Looper.getMainLooper());

    /* renamed from: i, reason: collision with root package name */
    public i f20930i = null;

    /* renamed from: j, reason: collision with root package name */
    public final AtomicBoolean f20931j = new AtomicBoolean(false);

    /* renamed from: k, reason: collision with root package name */
    public final Object f20932k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public final g f20933l = new g(this, 0);

    /* renamed from: m, reason: collision with root package name */
    public final g f20934m = new g(this, 1);

    public static Location d(Context context) {
        Location location = null;
        if (!j0.y(context)) {
            return null;
        }
        Location location2 = f20923n;
        if (f(location2)) {
            location = location2;
        }
        try {
            LocationManager locationManager = (LocationManager) context.getApplicationContext().getSystemService("location");
            if (locationManager != null) {
                Location[] locationArr = {j(locationManager, "gps"), j(locationManager, "network"), j(locationManager, "passive")};
                for (int i6 = 0; i6 < 3; i6++) {
                    Location location3 = locationArr[i6];
                    if (location3 != null) {
                        location2 = h(location2, location3);
                        if (f(location3)) {
                            location = h(location, location3);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (location != null) {
            return location;
        }
        return location2;
    }

    public static Location e(Context context, long j6) {
        Location location = null;
        if (!j0.y(context)) {
            return null;
        }
        try {
            LocationManager locationManager = (LocationManager) context.getApplicationContext().getSystemService("location");
            if (locationManager != null) {
                Location j7 = j(locationManager, "passive");
                Location j8 = j(locationManager, "network");
                Location j9 = j(locationManager, "gps");
                if (g(j7, j6)) {
                    location = j7;
                }
                if (g(j8, j6)) {
                    location = h(location, j8);
                }
                if (g(j9, j6)) {
                    location = h(location, j9);
                }
            }
        } catch (Throwable unused) {
        }
        Location location2 = f20923n;
        if (g(location2, j6)) {
            return h(location, location2);
        }
        return location;
    }

    public static boolean f(Location location) {
        if (location != null) {
            if (location.hasAccuracy() && location.getAccuracy() > 1500.0f) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean g(Location location, long j6) {
        if (location != null && location.getTime() > 0) {
            long currentTimeMillis = System.currentTimeMillis() - location.getTime();
            if (currentTimeMillis >= 0 && currentTimeMillis <= j6) {
                return f(location);
            }
            return false;
        }
        return false;
    }

    public static Location h(Location location, Location location2) {
        if (location == null) {
            return location2;
        }
        if (location2 == null || location.getTime() >= location2.getTime()) {
            return location;
        }
        return location2;
    }

    public static Location j(LocationManager locationManager, String str) {
        try {
            return locationManager.getLastKnownLocation(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void a(Location location, i iVar) {
        if (this.f20931j.compareAndSet(false, true)) {
            if (location != null) {
                f20923n = location;
            }
            e eVar = this.g;
            if (eVar != null) {
                this.f20928f.removeCallbacks(eVar);
                this.g = null;
            }
            f fVar = this.f20929h;
            if (fVar != null) {
                this.f20928f.removeCallbacks(fVar);
                this.f20929h = null;
            }
            B3.l lVar = new B3.l(18, this);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                AbstractC2142f.f24195b.b(lVar);
            } else {
                lVar.run();
            }
            h hVar = this.f20926c;
            this.f20926c = null;
            if (hVar != null) {
                hVar.gotLocation(location, iVar);
            }
        }
    }

    public final void b(Context context, h hVar) {
        this.f20926c = hVar;
        this.f20931j.set(false);
        this.f20930i = null;
        Context applicationContext = context.getApplicationContext();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            AbstractC2142f.f24195b.b(new e(this, applicationContext, 0));
        } else {
            c(applicationContext);
        }
    }

    public final void c(Context context) {
        boolean y5 = j0.y(context);
        i iVar = i.f20919k;
        if (!y5) {
            a(null, iVar);
            return;
        }
        if (this.f20924a == null) {
            this.f20924a = (LocationManager) context.getSystemService("location");
        }
        LocationManager locationManager = this.f20924a;
        i iVar2 = i.f20920l;
        if (locationManager == null) {
            a(null, iVar2);
            return;
        }
        Location e = e(context, 120000L);
        if (e != null) {
            System.currentTimeMillis();
            e.getTime();
            a(e, null);
            return;
        }
        try {
            this.f20927d = this.f20924a.isProviderEnabled("gps");
        } catch (Throwable unused) {
            this.f20930i = iVar2;
        }
        try {
            this.e = this.f20924a.isProviderEnabled("network");
        } catch (Throwable unused2) {
            this.f20930i = iVar2;
        }
        this.g = new e(this, context, 1);
        this.f20928f.postDelayed(this.g, 10000L);
        if (!LauncherIOSApplication.b(context)) {
            try {
                C1949a a6 = AbstractC1950b.a(context);
                V1.l b2 = V1.l.b();
                b2.f3712d = new C1708b(10, a6);
                b2.f3711c = 2414;
                r2.l b6 = a6.b(0, b2.a());
                I3.l lVar = new I3.l(this, context, a6);
                b6.getClass();
                b6.f23896b.h(new r2.i(r2.h.f23887a, lVar));
                b6.l();
                return;
            } catch (SecurityException unused3) {
                this.f20930i = iVar;
                a(null, iVar);
                return;
            } catch (Throwable th) {
                th.getMessage();
                i(context);
                return;
            }
        }
        i(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Context context) {
        boolean z5;
        boolean z6;
        if (!this.f20931j.get()) {
            LocationManager locationManager = this.f20924a;
            if (locationManager == null) {
                a(null, i.f20920l);
                return;
            }
            boolean z7 = true;
            boolean z8 = false;
            if (this.e) {
                synchronized (this.f20932k) {
                    if (this.f20931j.get()) {
                        return;
                    }
                    try {
                        try {
                            locationManager.requestLocationUpdates("network", 0L, 0.0f, this.f20934m, Looper.getMainLooper());
                            z6 = true;
                        } catch (Throwable th) {
                            th.getMessage();
                            z6 = false;
                            z5 = z6;
                            if (!z5) {
                            }
                            if (!z5) {
                                synchronized (this.f20932k) {
                                }
                            }
                            if (!z5) {
                            }
                        }
                    } catch (SecurityException unused) {
                        this.f20930i = i.f20919k;
                        z6 = false;
                        z5 = z6;
                        if (!z5) {
                        }
                        if (!z5) {
                        }
                        if (!z5) {
                        }
                    }
                    z5 = z6;
                }
            } else {
                z5 = false;
            }
            if (!z5 && this.f20927d && !this.f20931j.get()) {
                f fVar = this.f20929h;
                if (fVar != null) {
                    this.f20928f.removeCallbacks(fVar);
                }
                f fVar2 = new f(this, z8, 0);
                this.f20929h = fVar2;
                this.f20928f.postDelayed(fVar2, 2500L);
            } else if (!z5 && this.f20927d) {
                synchronized (this.f20932k) {
                    if (!this.f20931j.get()) {
                        try {
                            try {
                                locationManager.requestLocationUpdates("gps", 0L, 0.0f, this.f20933l, Looper.getMainLooper());
                            } catch (Throwable th2) {
                                th2.getMessage();
                                z7 = z5;
                                z5 = z7;
                                if (!z5) {
                                }
                            }
                        } catch (SecurityException unused2) {
                            this.f20930i = i.f20919k;
                            z7 = z5;
                            z5 = z7;
                            if (!z5) {
                            }
                        }
                        z5 = z7;
                    } else {
                        return;
                    }
                }
            }
            if (!z5) {
                Location d6 = d(context);
                if (d6 != null) {
                    a(d6, null);
                    return;
                }
                i iVar = this.f20930i;
                if (iVar == null) {
                    iVar = i.f20920l;
                }
                a(null, iVar);
            }
        }
    }
}
