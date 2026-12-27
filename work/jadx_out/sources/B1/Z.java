package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.InterfaceC0247Aa;
import com.google.android.gms.internal.ads.J9;
import d2.InterfaceC1722a;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Z extends AbstractBinderC1423x5 implements InterfaceC0006a0 {
    public Z() {
        super("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        J9 j9 = null;
        InterfaceC0024j0 interfaceC0024j0 = null;
        switch (i6) {
            case 1:
                k();
                parcel2.writeNoException();
                return true;
            case 2:
                float readFloat = parcel.readFloat();
                AbstractC1467y5.b(parcel);
                s0(readFloat);
                parcel2.writeNoException();
                return true;
            case 3:
                String readString = parcel.readString();
                AbstractC1467y5.b(parcel);
                W1(readString);
                parcel2.writeNoException();
                return true;
            case 4:
                boolean f6 = AbstractC1467y5.f(parcel);
                AbstractC1467y5.b(parcel);
                x3(f6);
                parcel2.writeNoException();
                return true;
            case 5:
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                AbstractC1467y5.b(parcel);
                i2(A22, readString2);
                parcel2.writeNoException();
                return true;
            case 6:
                String readString3 = parcel.readString();
                InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                D0(A23, readString3);
                parcel2.writeNoException();
                return true;
            case 7:
                float a6 = a();
                parcel2.writeNoException();
                parcel2.writeFloat(a6);
                return true;
            case 8:
                boolean x2 = x();
                parcel2.writeNoException();
                ClassLoader classLoader = AbstractC1467y5.f15509a;
                parcel2.writeInt(x2 ? 1 : 0);
                return true;
            case 9:
                String c6 = c();
                parcel2.writeNoException();
                parcel2.writeString(c6);
                return true;
            case 10:
                String readString4 = parcel.readString();
                AbstractC1467y5.b(parcel);
                H0(readString4);
                parcel2.writeNoException();
                return true;
            case 11:
                InterfaceC0247Aa G32 = BinderC1479ya.G3(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                y2(G32);
                parcel2.writeNoException();
                return true;
            case 12:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
                    if (queryLocalInterface instanceof J9) {
                        j9 = (J9) queryLocalInterface;
                    } else {
                        j9 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.initialization.IInitializationCallback", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                y3(j9);
                parcel2.writeNoException();
                return true;
            case 13:
                List h6 = h();
                parcel2.writeNoException();
                parcel2.writeTypedList(h6);
                return true;
            case 14:
                Q0 q02 = (Q0) AbstractC1467y5.a(parcel, Q0.CREATOR);
                AbstractC1467y5.b(parcel);
                k0(q02);
                parcel2.writeNoException();
                return true;
            case 15:
                d();
                parcel2.writeNoException();
                return true;
            case 16:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
                    if (queryLocalInterface2 instanceof InterfaceC0024j0) {
                        interfaceC0024j0 = (InterfaceC0024j0) queryLocalInterface2;
                    } else {
                        interfaceC0024j0 = new AbstractC1379w5(readStrongBinder2, "com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                o3(interfaceC0024j0);
                parcel2.writeNoException();
                return true;
            case 17:
                boolean f7 = AbstractC1467y5.f(parcel);
                AbstractC1467y5.b(parcel);
                V(f7);
                parcel2.writeNoException();
                return true;
            case 18:
                String readString5 = parcel.readString();
                AbstractC1467y5.b(parcel);
                v0(readString5);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
