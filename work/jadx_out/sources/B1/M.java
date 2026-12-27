package B1;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;

/* loaded from: classes.dex */
public final class M extends AbstractC1379w5 implements O {
    public M(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAppEventListener", 0);
    }

    @Override // B1.O
    public final void X1(String str, String str2) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        Q5.writeString(str2);
        s2(Q5, 1);
    }
}
