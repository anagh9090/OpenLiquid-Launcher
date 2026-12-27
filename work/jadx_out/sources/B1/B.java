package B1;

import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1467y5;

/* loaded from: classes.dex */
public abstract class B extends AbstractBinderC1423x5 implements C {
    public B() {
        super("com.google.android.gms.ads.internal.client.IAdLoader");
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
                        V0 v02 = (V0) AbstractC1467y5.a(parcel, V0.CREATOR);
                        int readInt = parcel.readInt();
                        AbstractC1467y5.b(parcel);
                        V1(v02, readInt);
                        parcel2.writeNoException();
                        return true;
                    }
                    String c6 = c();
                    parcel2.writeNoException();
                    parcel2.writeString(c6);
                    return true;
                }
                boolean d6 = d();
                parcel2.writeNoException();
                ClassLoader classLoader = AbstractC1467y5.f15509a;
                parcel2.writeInt(d6 ? 1 : 0);
                return true;
            }
            String a6 = a();
            parcel2.writeNoException();
            parcel2.writeString(a6);
            return true;
        }
        V0 v03 = (V0) AbstractC1467y5.a(parcel, V0.CREATOR);
        AbstractC1467y5.b(parcel);
        u3(v03);
        parcel2.writeNoException();
        return true;
    }
}
