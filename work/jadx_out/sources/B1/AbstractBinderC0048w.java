package B1;

import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1467y5;

/* renamed from: B1.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0048w extends AbstractBinderC1423x5 implements InterfaceC0050x {
    public AbstractBinderC0048w() {
        super("com.google.android.gms.ads.internal.client.IAdListener");
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 1:
                j();
                break;
            case 2:
                int readInt = parcel.readInt();
                AbstractC1467y5.b(parcel);
                D(readInt);
                break;
            case 3:
                break;
            case 4:
                d();
                break;
            case 5:
                i();
                break;
            case 6:
                r();
                break;
            case 7:
                h();
                break;
            case 8:
                A0 a02 = (A0) AbstractC1467y5.a(parcel, A0.CREATOR);
                AbstractC1467y5.b(parcel);
                q(a02);
                break;
            case 9:
                k();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
