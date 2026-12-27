package K1;

import android.content.Context;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.C0250Ad;
import com.google.android.gms.internal.ads.C0739hf;
import com.google.android.gms.internal.ads.C0957mf;
import com.google.android.gms.internal.ads.C1007nl;
import com.google.android.gms.internal.ads.C1430xC;
import com.google.android.gms.internal.ads.CC;
import com.google.android.gms.internal.ads.Ct;
import com.google.android.gms.internal.ads.InterfaceC1474yC;

/* loaded from: classes.dex */
public final class v implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1988a;

    /* renamed from: b, reason: collision with root package name */
    public final C0739hf f1989b;

    /* renamed from: c, reason: collision with root package name */
    public final CC f1990c;

    public /* synthetic */ v(C0739hf c0739hf, CC cc, int i6) {
        this.f1988a = i6;
        this.f1989b = c0739hf;
        this.f1990c = cc;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f1988a) {
            case 0:
                Context a6 = this.f1989b.a();
                C1007nl c1007nl = (C1007nl) ((C1430xC) this.f1990c).e();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new s(a6, c1007nl, c0250Ad);
            default:
                return new g2.e((Context) this.f1989b.e(), (E1.a) ((C0957mf) this.f1990c).e());
        }
    }
}
