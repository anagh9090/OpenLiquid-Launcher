package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.InterfaceC0417a6;
import d2.InterfaceC1722a;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class H extends AbstractC1379w5 implements J {
    public H(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManager", 0);
    }

    @Override // B1.J
    public final void C() {
        s2(Q(), 6);
    }

    @Override // B1.J
    public final void C1(InterfaceC0050x interfaceC0050x) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC0050x);
        s2(Q5, 7);
    }

    @Override // B1.J
    public final void D2(S0 s02) {
        throw null;
    }

    @Override // B1.J
    public final void D3(O o5) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, o5);
        s2(Q5, 8);
    }

    @Override // B1.J
    public final void M2(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 44);
    }

    @Override // B1.J
    public final void Q1(InterfaceC0044u interfaceC0044u) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC0044u);
        s2(Q5, 20);
    }

    @Override // B1.J
    public final boolean W2(V0 v02) {
        boolean z5;
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, v02);
        Parcel f0 = f0(Q5, 4);
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }

    @Override // B1.J
    public final void Y1(boolean z5) {
        Parcel Q5 = Q();
        ClassLoader classLoader = AbstractC1467y5.f15509a;
        Q5.writeInt(z5 ? 1 : 0);
        s2(Q5, 34);
    }

    @Override // B1.J
    public final void b2(b1 b1Var) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, b1Var);
        s2(Q5, 39);
    }

    @Override // B1.J
    public final Y0 h() {
        Parcel f0 = f0(Q(), 12);
        Y0 y02 = (Y0) AbstractC1467y5.a(f0, Y0.CREATOR);
        f0.recycle();
        return y02;
    }

    @Override // B1.J
    public final InterfaceC0039r0 k() {
        InterfaceC0039r0 c0038q0;
        Parcel f0 = f0(Q(), 41);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            c0038q0 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            if (queryLocalInterface instanceof InterfaceC0039r0) {
                c0038q0 = (InterfaceC0039r0) queryLocalInterface;
            } else {
                c0038q0 = new C0038q0(readStrongBinder);
            }
        }
        f0.recycle();
        return c0038q0;
    }

    @Override // B1.J
    public final void k3(InterfaceC0417a6 interfaceC0417a6) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC0417a6);
        s2(Q5, 40);
    }

    @Override // B1.J
    public final InterfaceC0045u0 l() {
        InterfaceC0045u0 c0041s0;
        Parcel f0 = f0(Q(), 26);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            c0041s0 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
            if (queryLocalInterface instanceof InterfaceC0045u0) {
                c0041s0 = (InterfaceC0045u0) queryLocalInterface;
            } else {
                c0041s0 = new C0041s0(readStrongBinder);
            }
        }
        f0.recycle();
        return c0041s0;
    }

    @Override // B1.J
    public final void l1() {
        s2(Q(), 5);
    }

    @Override // B1.J
    public final InterfaceC1722a m() {
        return AbstractC1854a.k(f0(Q(), 1));
    }

    @Override // B1.J
    public final void o1(U u4) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, u4);
        s2(Q5, 45);
    }

    @Override // B1.J
    public final void p2(V0 v02, InterfaceC0054z interfaceC0054z) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, v02);
        AbstractC1467y5.e(Q5, interfaceC0054z);
        s2(Q5, 43);
    }

    @Override // B1.J
    public final String s() {
        Parcel f0 = f0(Q(), 31);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // B1.J
    public final void t3(boolean z5) {
        Parcel Q5 = Q();
        ClassLoader classLoader = AbstractC1467y5.f15509a;
        Q5.writeInt(0);
        s2(Q5, 22);
    }

    @Override // B1.J
    public final void u0(InterfaceC0030m0 interfaceC0030m0) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC0030m0);
        s2(Q5, 42);
    }

    @Override // B1.J
    public final void u1(Y0 y02) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, y02);
        s2(Q5, 13);
    }

    @Override // B1.J
    public final void z() {
        s2(Q(), 2);
    }
}
