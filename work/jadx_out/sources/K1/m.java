package K1;

import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.C0250Ad;
import com.google.android.gms.internal.ads.C0400Yc;
import com.google.android.gms.internal.ads.C0739hf;
import com.google.android.gms.internal.ads.Ct;
import com.google.android.gms.internal.ads.InterfaceC1474yC;

/* loaded from: classes.dex */
public final class m implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1956a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1474yC f1957b;

    public /* synthetic */ m(InterfaceC1474yC interfaceC1474yC, int i6) {
        this.f1956a = i6;
        this.f1957b = interfaceC1474yC;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f1956a) {
            case 0:
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new l(c0250Ad, ((C0400Yc) this.f1957b).a());
            default:
                return new com.google.android.gms.ads.internal.util.A(((C0739hf) this.f1957b).a());
        }
    }
}
