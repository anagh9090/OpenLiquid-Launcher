package androidx.appcompat.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public BroadcastReceiver f4929a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f4930b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4931c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f4932d;
    public final Object e;

    public r(u uVar) {
        this.f4930b = uVar;
    }

    public final void a() {
        BroadcastReceiver broadcastReceiver = this.f4929a;
        if (broadcastReceiver != null) {
            try {
                this.f4930b.f4986n.unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException unused) {
            }
            this.f4929a = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d6  */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object, androidx.appcompat.app.y] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b() {
        Location location;
        boolean z5;
        long j6;
        switch (this.f4931c) {
            case 0:
                if (((PowerManager) this.e).isPowerSaveMode()) {
                    return 2;
                }
                return 1;
            default:
                g2.e eVar = (g2.e) this.e;
                z zVar = (z) eVar.f21499n;
                if (zVar.f5015b > System.currentTimeMillis()) {
                    z5 = zVar.f5014a;
                } else {
                    Context context = (Context) eVar.f21497l;
                    int e = com.bumptech.glide.e.e(context, "android.permission.ACCESS_COARSE_LOCATION");
                    Location location2 = null;
                    LocationManager locationManager = (LocationManager) eVar.f21498m;
                    if (e == 0) {
                        if (locationManager.isProviderEnabled("network")) {
                            location = locationManager.getLastKnownLocation("network");
                            if (com.bumptech.glide.e.e(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                                try {
                                    if (locationManager.isProviderEnabled("gps")) {
                                        location2 = locationManager.getLastKnownLocation("gps");
                                    }
                                } catch (Exception unused) {
                                }
                            }
                            if (location2 != null || location == null ? location2 != null : location2.getTime() > location.getTime()) {
                                location = location2;
                            }
                            z5 = false;
                            if (location == null) {
                                long currentTimeMillis = System.currentTimeMillis();
                                if (y.f5010d == null) {
                                    y.f5010d = new Object();
                                }
                                y yVar = y.f5010d;
                                yVar.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                                yVar.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                                if (yVar.f5013c == 1) {
                                    z5 = true;
                                }
                                long j7 = yVar.f5012b;
                                long j8 = yVar.f5011a;
                                yVar.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                                long j9 = yVar.f5012b;
                                if (j7 != -1 && j8 != -1) {
                                    if (currentTimeMillis > j8) {
                                        j7 = j9;
                                    } else if (currentTimeMillis > j7) {
                                        j7 = j8;
                                    }
                                    j6 = j7 + 60000;
                                } else {
                                    j6 = currentTimeMillis + 43200000;
                                }
                                zVar.f5014a = z5;
                                zVar.f5015b = j6;
                            } else {
                                int i6 = Calendar.getInstance().get(11);
                                if (i6 < 6 || i6 >= 22) {
                                    z5 = true;
                                }
                            }
                        }
                    }
                    location = null;
                    if (com.bumptech.glide.e.e(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    }
                    if (location2 != null) {
                    }
                    location = location2;
                    z5 = false;
                    if (location == null) {
                    }
                }
                if (!z5) {
                    return 1;
                }
                return 2;
        }
    }

    public final void c() {
        IntentFilter intentFilter;
        a();
        switch (this.f4931c) {
            case 0:
                intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                break;
            default:
                intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.TIME_SET");
                intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter.addAction("android.intent.action.TIME_TICK");
                break;
        }
        if (intentFilter.countActions() == 0) {
            return;
        }
        if (this.f4929a == null) {
            this.f4929a = new BroadcastReceiver() { // from class: androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager$1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    r rVar = r.this;
                    switch (rVar.f4931c) {
                        case 0:
                            rVar.f4932d.i(true);
                            return;
                        default:
                            rVar.f4932d.i(true);
                            return;
                    }
                }
            };
        }
        this.f4930b.f4986n.registerReceiver(this.f4929a, intentFilter);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(u uVar, g2.e eVar) {
        this(uVar);
        this.f4931c = 1;
        this.f4932d = uVar;
        this.e = eVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(u uVar, Context context) {
        this(uVar);
        this.f4931c = 0;
        this.f4932d = uVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
