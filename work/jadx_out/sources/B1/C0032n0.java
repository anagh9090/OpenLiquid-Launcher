package B1;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import d2.InterfaceC1722a;

/* renamed from: B1.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0032n0 extends AbstractC1379w5 implements InterfaceC0034o0 {
    public C0032n0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOutOfContextTester", 0);
    }

    @Override // B1.InterfaceC0034o0
    public final void G1(String str, InterfaceC1722a interfaceC1722a, InterfaceC1722a interfaceC1722a2) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC1722a2);
        s2(Q5, 1);
    }
}
