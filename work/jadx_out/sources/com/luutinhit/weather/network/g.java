package com.luutinhit.weather.network;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class g implements LocationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20917a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f20918b;

    public /* synthetic */ g(j jVar, int i6) {
        this.f20917a = i6;
        this.f20918b = jVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.f20917a) {
            case 0:
                this.f20918b.a(location, null);
                return;
            default:
                this.f20918b.a(location, null);
                return;
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        int i6 = this.f20917a;
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        int i6 = this.f20917a;
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i6, Bundle bundle) {
        int i7 = this.f20917a;
    }

    private final void a(String str) {
    }

    private final void b(String str) {
    }

    private final void c(String str) {
    }

    private final void d(String str) {
    }

    private final void e(String str, int i6, Bundle bundle) {
    }

    private final void f(String str, int i6, Bundle bundle) {
    }
}
