package B1;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.InterfaceC0247Aa;

/* loaded from: classes.dex */
public final class K extends AbstractC1379w5 {
    public K(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManagerCreator", 0);
    }

    public final IBinder d3(d2.b bVar, Y0 y02, String str, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, bVar);
        AbstractC1467y5.c(Q5, y02);
        Q5.writeString(str);
        AbstractC1467y5.e(Q5, interfaceC0247Aa);
        Q5.writeInt(242402000);
        Q5.writeInt(i6);
        Parcel f0 = f0(Q5, 2);
        IBinder readStrongBinder = f0.readStrongBinder();
        f0.recycle();
        return readStrongBinder;
    }
}
