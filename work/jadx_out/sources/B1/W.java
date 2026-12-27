package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.InterfaceC0247Aa;

/* loaded from: classes.dex */
public abstract class W extends AbstractBinderC1423x5 implements X {
    /* JADX WARN: Type inference failed for: r1v1, types: [B1.X, com.google.android.gms.internal.ads.w5] */
    public static X asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.ILiteSdkInfo");
        if (queryLocalInterface instanceof X) {
            return (X) queryLocalInterface;
        }
        return new AbstractC1379w5(iBinder, "com.google.android.gms.ads.internal.client.ILiteSdkInfo", 0);
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            InterfaceC0247Aa adapterCreator = getAdapterCreator();
            parcel2.writeNoException();
            AbstractC1467y5.e(parcel2, adapterCreator);
            return true;
        }
        H0 liteSdkVersion = getLiteSdkVersion();
        parcel2.writeNoException();
        AbstractC1467y5.d(parcel2, liteSdkVersion);
        return true;
    }
}
