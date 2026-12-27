package B1;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;

/* renamed from: B1.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0046v extends AbstractC1379w5 implements InterfaceC0050x {
    public C0046v(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdListener", 0);
    }

    @Override // B1.InterfaceC0050x
    public final void D(int i6) {
        Parcel Q5 = Q();
        Q5.writeInt(i6);
        s2(Q5, 2);
    }

    @Override // B1.InterfaceC0050x
    public final void d() {
        s2(Q(), 4);
    }

    @Override // B1.InterfaceC0050x
    public final void g() {
        s2(Q(), 3);
    }

    @Override // B1.InterfaceC0050x
    public final void h() {
        s2(Q(), 7);
    }

    @Override // B1.InterfaceC0050x
    public final void i() {
        s2(Q(), 5);
    }

    @Override // B1.InterfaceC0050x
    public final void j() {
        s2(Q(), 1);
    }

    @Override // B1.InterfaceC0050x
    public final void k() {
        s2(Q(), 9);
    }

    @Override // B1.InterfaceC0050x
    public final void q(A0 a02) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, a02);
        s2(Q5, 8);
    }

    @Override // B1.InterfaceC0050x
    public final void r() {
        s2(Q(), 6);
    }
}
