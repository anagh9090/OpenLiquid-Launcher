package K1;

import B1.C0031n;
import android.os.Binder;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.C0250Ad;
import com.google.android.gms.internal.ads.C0571dm;
import com.google.android.gms.internal.ads.C0910lc;
import com.google.android.gms.internal.ads.CallableC0808j5;
import com.google.android.gms.internal.ads.Gv;
import com.google.android.gms.internal.ads.Ov;
import com.google.android.gms.internal.ads.Wv;
import com.google.android.gms.internal.ads.Xl;
import com.google.android.gms.internal.ads.Zl;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class l implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final Wv f1954a;

    /* renamed from: b, reason: collision with root package name */
    public final C0031n f1955b;

    public l(Wv wv, C0031n c0031n) {
        this.f1954a = wv;
        this.f1955b = c0031n;
    }

    @Override // com.google.android.gms.internal.ads.Gv
    public final W2.a k(Object obj) {
        W2.a d6;
        C0910lc c0910lc = (C0910lc) obj;
        C0031n c0031n = this.f1955b;
        String str = c0910lc.f12933n;
        J j6 = A1.r.f67A.f70c;
        if (J.c(str)) {
            d6 = At.N(new Xl(1));
        } else {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.K6)).booleanValue()) {
                d6 = ((C0250Ad) c0031n.f431n).c(new CallableC0808j5(6, c0031n, c0910lc));
            } else {
                d6 = ((C0571dm) c0031n.f432o).d(c0910lc);
            }
        }
        return At.Z(At.L((Ov) At.a0(Ov.r(d6), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.f14527U4)).intValue(), TimeUnit.SECONDS, (ScheduledExecutorService) c0031n.f429l), Throwable.class, new Zl(c0031n, c0910lc, Binder.getCallingUid(), 1), (C0250Ad) c0031n.f430m), new e(2, c0910lc), this.f1954a);
    }
}
