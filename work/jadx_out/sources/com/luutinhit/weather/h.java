package com.luutinhit.weather;

import W1.w;
import android.app.PendingIntent;
import android.content.IntentSender;
import androidx.fragment.app.FragmentActivity;
import j4.InterfaceC1844b;
import w3.j0;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements InterfaceC1844b, r2.c {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20881k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WeatherFragment f20882l;

    public /* synthetic */ h(WeatherFragment weatherFragment, int i6) {
        this.f20881k = i6;
        this.f20882l = weatherFragment;
    }

    @Override // r2.c
    public void H(Exception exc) {
        boolean z5;
        FragmentActivity d6;
        J4.b bVar = WeatherFragment.f20814Y0;
        WeatherFragment weatherFragment = this.f20882l;
        weatherFragment.getClass();
        exc.getMessage();
        if (exc instanceof U1.j) {
            boolean z6 = false;
            if (weatherFragment.f6173D != null && weatherFragment.f6208v) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 && (d6 = weatherFragment.d()) != null && !d6.isFinishing() && !d6.isDestroyed()) {
                try {
                    PendingIntent pendingIntent = ((U1.j) exc).f3535k.f7102m;
                    if (pendingIntent != null) {
                        z6 = true;
                    }
                    if (z6) {
                        w.e(pendingIntent);
                        d6.startIntentSenderForResult(pendingIntent.getIntentSender(), 33, null, 0, 0, 0);
                    }
                } catch (IntentSender.SendIntentException unused) {
                }
            }
        }
    }

    @Override // j4.InterfaceC1844b
    public void f(Object obj) {
        X3.k kVar;
        FragmentActivity d6;
        FragmentActivity d7;
        WeatherFragment weatherFragment = this.f20882l;
        switch (this.f20881k) {
            case 0:
                n nVar = (n) obj;
                J4.b bVar = WeatherFragment.f20814Y0;
                if (weatherFragment.g0()) {
                    weatherFragment.X(nVar);
                    return;
                }
                return;
            case 1:
                n nVar2 = (n) obj;
                J4.b bVar2 = WeatherFragment.f20814Y0;
                if (weatherFragment.g0()) {
                    weatherFragment.X(nVar2);
                    return;
                }
                return;
            case 2:
                J4.b bVar3 = WeatherFragment.f20814Y0;
                weatherFragment.getClass();
                ((Throwable) obj).getMessage();
                return;
            case 3:
                l lVar = (l) obj;
                J4.b bVar4 = WeatherFragment.f20814Y0;
                if (weatherFragment.g0() && lVar != null && weatherFragment.g0() && (kVar = weatherFragment.f20818C0) != null) {
                    kVar.s(lVar.f20892a, true);
                    return;
                }
                return;
            case 4:
            default:
                Boolean bool = (Boolean) obj;
                J4.b bVar5 = WeatherFragment.f20814Y0;
                if (weatherFragment.g0()) {
                    if (bool.booleanValue()) {
                        weatherFragment.c0();
                    }
                    if (!weatherFragment.f20825J0 && (d7 = weatherFragment.d()) != null && !d7.isFinishing() && !d7.isDestroyed()) {
                        weatherFragment.f20825J0 = true;
                        j0.C(d7);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Boolean bool2 = (Boolean) obj;
                J4.b bVar6 = WeatherFragment.f20814Y0;
                if (weatherFragment.g0()) {
                    if (bool2.booleanValue()) {
                        weatherFragment.c0();
                    }
                    if (!weatherFragment.f20825J0 && (d6 = weatherFragment.d()) != null && !d6.isFinishing() && !d6.isDestroyed()) {
                        weatherFragment.f20825J0 = true;
                        j0.C(d6);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
