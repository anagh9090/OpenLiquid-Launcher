package d4;

import B3.t;
import android.location.Geocoder;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class l implements Geocoder.GeocodeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f21190a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f21191b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f21192c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f21193d;

    public l(Handler handler, t tVar, AtomicBoolean atomicBoolean, j jVar) {
        this.f21190a = handler;
        this.f21191b = tVar;
        this.f21192c = atomicBoolean;
        this.f21193d = jVar;
    }

    @Override // android.location.Geocoder.GeocodeListener
    public final void onError(String str) {
        this.f21190a.removeCallbacks(this.f21191b);
        if (this.f21192c.compareAndSet(false, true)) {
            this.f21193d.a(null);
        }
    }

    @Override // android.location.Geocoder.GeocodeListener
    public final void onGeocode(List list) {
        this.f21190a.removeCallbacks(this.f21191b);
        if (this.f21192c.compareAndSet(false, true)) {
            this.f21193d.a(list);
        }
    }
}
