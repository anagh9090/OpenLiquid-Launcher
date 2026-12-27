package B1;

import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.Q9;

/* loaded from: classes.dex */
public final class U0 extends AbstractBinderC1423x5 implements InterfaceC0054z {

    /* renamed from: k, reason: collision with root package name */
    public final u1.p f334k;

    /* renamed from: l, reason: collision with root package name */
    public final Q9 f335l;

    public U0(u1.p pVar, Q9 q9) {
        super("com.google.android.gms.ads.internal.client.IAdLoadCallback");
        this.f334k = pVar;
        this.f335l = q9;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            A0 a02 = (A0) AbstractC1467y5.a(parcel, A0.CREATOR);
            AbstractC1467y5.b(parcel);
            I0(a02);
        } else {
            r();
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // B1.InterfaceC0054z
    public final void I0(A0 a02) {
        u1.p pVar = this.f334k;
        if (pVar != null) {
            pVar.c(a02.c());
        }
    }

    @Override // B1.InterfaceC0054z
    public final void r() {
        Q9 q9;
        u1.p pVar = this.f334k;
        if (pVar != null && (q9 = this.f335l) != null) {
            pVar.f(q9);
        }
    }
}
