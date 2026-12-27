package B1;

import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1467y5;

/* renamed from: B1.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0020h0 extends AbstractBinderC1423x5 implements InterfaceC0024j0 {
    public AbstractBinderC0020h0() {
        super("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            A0 a02 = (A0) AbstractC1467y5.a(parcel, A0.CREATOR);
            AbstractC1467y5.b(parcel);
            c3(a02);
            parcel2.writeNoException();
            return true;
        }
        return false;
    }
}
