package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1467y5;

/* loaded from: classes.dex */
public final class P0 extends AbstractBinderC1423x5 implements InterfaceC0030m0 {
    public P0() {
        super("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
    }

    public static InterfaceC0030m0 G3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
        if (queryLocalInterface instanceof InterfaceC0030m0) {
            return (InterfaceC0030m0) queryLocalInterface;
        }
        return new C0028l0(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            parcel2.writeNoException();
            ClassLoader classLoader = AbstractC1467y5.f15509a;
            parcel2.writeInt(1);
            return true;
        }
        AbstractC1467y5.b(parcel);
        parcel2.writeNoException();
        return true;
    }

    @Override // B1.InterfaceC0030m0
    public final boolean c() {
        return true;
    }

    @Override // B1.InterfaceC0030m0
    public final void G0(Z0 z02) {
    }
}
