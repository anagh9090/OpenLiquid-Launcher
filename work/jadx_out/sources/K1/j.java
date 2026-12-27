package K1;

import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.C0250Ad;
import com.google.android.gms.internal.ads.C1007nl;
import com.google.android.gms.internal.ads.C1430xC;
import com.google.android.gms.internal.ads.Ct;
import com.google.android.gms.internal.ads.InterfaceC1474yC;
import com.google.android.gms.internal.ads.Oi;

/* loaded from: classes.dex */
public final class j implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1948a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f1949b;

    public /* synthetic */ j(C1430xC c1430xC, int i6) {
        this.f1948a = i6;
        this.f1949b = c1430xC;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final /* bridge */ /* synthetic */ Object e() {
        switch (this.f1948a) {
            case 0:
                z zVar = (z) this.f1949b.e();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new Oi(zVar, c0250Ad);
            default:
                return new y((C1007nl) this.f1949b.e());
        }
    }
}
