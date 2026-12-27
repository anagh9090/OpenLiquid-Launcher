package B1;

import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1467y5;

/* renamed from: B1.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0040s extends AbstractBinderC1423x5 implements U {

    /* renamed from: k, reason: collision with root package name */
    public final u1.p f445k;

    public BinderC0040s(u1.p pVar) {
        super("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
        this.f445k = pVar;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 != 5) {
                            return false;
                        }
                        b();
                    } else {
                        a();
                    }
                } else {
                    r();
                }
            } else {
                c();
            }
        } else {
            A0 a02 = (A0) AbstractC1467y5.a(parcel, A0.CREATOR);
            AbstractC1467y5.b(parcel);
            d0(a02);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // B1.U
    public final void a() {
        u1.p pVar = this.f445k;
        if (pVar != null) {
            pVar.e();
        }
    }

    @Override // B1.U
    public final void b() {
        u1.p pVar = this.f445k;
        if (pVar != null) {
            pVar.a();
        }
    }

    @Override // B1.U
    public final void c() {
        u1.p pVar = this.f445k;
        if (pVar != null) {
            pVar.g();
        }
    }

    @Override // B1.U
    public final void d0(A0 a02) {
        u1.p pVar = this.f445k;
        if (pVar != null) {
            a02.getClass();
            pVar.d();
        }
    }

    @Override // B1.U
    public final void r() {
        u1.p pVar = this.f445k;
        if (pVar != null) {
            pVar.b();
        }
    }
}
