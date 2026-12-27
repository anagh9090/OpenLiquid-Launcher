package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1467y5;

/* renamed from: B1.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0043t0 extends AbstractBinderC1423x5 implements InterfaceC0045u0 {
    public AbstractBinderC0043t0() {
        super("com.google.android.gms.ads.internal.client.IVideoController");
    }

    public static InterfaceC0045u0 G3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
        if (queryLocalInterface instanceof InterfaceC0045u0) {
            return (InterfaceC0045u0) queryLocalInterface;
        }
        return new C0041s0(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        C0047v0 c0047v0;
        switch (i6) {
            case 1:
                l();
                parcel2.writeNoException();
                return true;
            case 2:
                k();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean f6 = AbstractC1467y5.f(parcel);
                AbstractC1467y5.b(parcel);
                V(f6);
                parcel2.writeNoException();
                return true;
            case 4:
                boolean u4 = u();
                parcel2.writeNoException();
                ClassLoader classLoader = AbstractC1467y5.f15509a;
                parcel2.writeInt(u4 ? 1 : 0);
                return true;
            case 5:
                int g = g();
                parcel2.writeNoException();
                parcel2.writeInt(g);
                return true;
            case 6:
                float h6 = h();
                parcel2.writeNoException();
                parcel2.writeFloat(h6);
                return true;
            case 7:
                float c6 = c();
                parcel2.writeNoException();
                parcel2.writeFloat(c6);
                return true;
            case 8:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    c0047v0 = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
                    if (queryLocalInterface instanceof C0047v0) {
                        c0047v0 = (C0047v0) queryLocalInterface;
                    } else {
                        c0047v0 = new C0047v0(readStrongBinder);
                    }
                }
                AbstractC1467y5.b(parcel);
                r3(c0047v0);
                parcel2.writeNoException();
                return true;
            case 9:
                float a6 = a();
                parcel2.writeNoException();
                parcel2.writeFloat(a6);
                return true;
            case 10:
                boolean p5 = p();
                parcel2.writeNoException();
                ClassLoader classLoader2 = AbstractC1467y5.f15509a;
                parcel2.writeInt(p5 ? 1 : 0);
                return true;
            case 11:
                C0047v0 d6 = d();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, d6);
                return true;
            case 12:
                boolean n2 = n();
                parcel2.writeNoException();
                ClassLoader classLoader3 = AbstractC1467y5.f15509a;
                parcel2.writeInt(n2 ? 1 : 0);
                return true;
            case 13:
                m();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
