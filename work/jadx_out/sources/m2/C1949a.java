package m2;

import V1.C0135d;
import V1.v;
import V1.z;
import W1.w;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.Xs;
import com.google.android.gms.location.LocationRequest;
import d1.C1708b;

/* renamed from: m2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1949a extends U1.f {
    public r2.l c(C1708b c1708b) {
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.f16035s = true;
        locationRequest.b(102);
        LocationRequest.c(0L);
        locationRequest.f16028l = 0L;
        if (!locationRequest.f16030n) {
            locationRequest.f16029m = (long) (0 / 6.0d);
        }
        LocationRequest.c(0L);
        locationRequest.f16030n = true;
        locationRequest.f16029m = 0L;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j6 = Long.MAX_VALUE;
        if (30000 <= Long.MAX_VALUE - elapsedRealtime) {
            j6 = 30000 + elapsedRealtime;
        }
        locationRequest.f16031o = j6;
        if (j6 < 0) {
            locationRequest.f16031o = 0L;
        }
        j2.i iVar = new j2.i(locationRequest, j2.i.f21877v, null, false, false, false, null, false, false, null, Long.MAX_VALUE);
        iVar.f21886s = true;
        long j7 = locationRequest.f16028l;
        long j8 = locationRequest.f16034r;
        if (j8 < j7) {
            j8 = j7;
        }
        if (j8 <= j7) {
            iVar.f21888u = 10000L;
            g2.e eVar = new g2.e(this, c1708b, iVar, 28);
            V1.l b2 = V1.l.b();
            b2.f3712d = eVar;
            b2.f3709a = new T1.d[]{AbstractC1950b.f22671c};
            b2.f3711c = 2415;
            r2.l b6 = b(0, b2.a());
            if (c1708b != null) {
                r2.g gVar = new r2.g(c1708b);
                b6.b(new C1708b(9, gVar));
                return gVar.f23886a;
            }
            return b6;
        }
        long j9 = locationRequest.f16028l;
        long j10 = locationRequest.f16034r;
        if (j10 < j9) {
            j10 = j9;
        }
        StringBuilder sb = new StringBuilder(120);
        sb.append("could not set max age when location batching is requested, interval=");
        sb.append(j9);
        sb.append("maxWaitTime=");
        sb.append(j10);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7, types: [r2.a, java.lang.Object] */
    public void d(h hVar) {
        String simpleName = h.class.getSimpleName();
        w.f(hVar, "Listener must not be null");
        if (!TextUtils.isEmpty(simpleName)) {
            V1.g gVar = new V1.g(hVar, simpleName);
            C0135d c0135d = this.f3545r;
            c0135d.getClass();
            r2.g gVar2 = new r2.g();
            c0135d.f(gVar2, 0, this);
            z zVar = new z(gVar, gVar2);
            Xs xs = c0135d.f3702x;
            xs.sendMessage(xs.obtainMessage(13, new v(zVar, c0135d.f3697s.get(), this)));
            ?? obj = new Object();
            r2.l lVar = gVar2.f23886a;
            lVar.getClass();
            lVar.a(r2.h.f23887a, obj);
            return;
        }
        throw new IllegalArgumentException("Listener type must not be empty");
    }
}
