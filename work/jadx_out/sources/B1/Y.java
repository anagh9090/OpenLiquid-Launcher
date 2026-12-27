package B1;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.F9;
import com.google.android.gms.internal.ads.InterfaceC0247Aa;
import com.google.android.gms.internal.ads.J9;
import d2.InterfaceC1722a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class Y extends AbstractC1379w5 implements InterfaceC0006a0 {
    public Y(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IMobileAdsSettingManager", 0);
    }

    @Override // B1.InterfaceC0006a0
    public final void D0(InterfaceC1722a interfaceC1722a, String str) {
        Parcel Q5 = Q();
        Q5.writeString(null);
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 6);
    }

    @Override // B1.InterfaceC0006a0
    public final List h() {
        Parcel f0 = f0(Q(), 13);
        ArrayList createTypedArrayList = f0.createTypedArrayList(F9.CREATOR);
        f0.recycle();
        return createTypedArrayList;
    }

    @Override // B1.InterfaceC0006a0
    public final void k() {
        s2(Q(), 1);
    }

    @Override // B1.InterfaceC0006a0
    public final void k0(Q0 q02) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, q02);
        s2(Q5, 14);
    }

    @Override // B1.InterfaceC0006a0
    public final void v0(String str) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        s2(Q5, 18);
    }

    @Override // B1.InterfaceC0006a0
    public final void y2(InterfaceC0247Aa interfaceC0247Aa) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC0247Aa);
        s2(Q5, 11);
    }

    @Override // B1.InterfaceC0006a0
    public final void y3(J9 j9) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, j9);
        s2(Q5, 12);
    }
}
