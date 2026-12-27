package j2;

import android.os.Parcel;
import i2.AbstractBinderC1824a;

/* loaded from: classes.dex */
public abstract class c extends AbstractBinderC1824a implements d {
    public c() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", 1);
    }

    @Override // i2.AbstractBinderC1824a
    public final boolean v2(Parcel parcel, int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            f();
            return true;
        }
        p3((a) j.a(parcel, a.CREATOR));
        return true;
    }
}
