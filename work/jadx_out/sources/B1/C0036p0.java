package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.BinderC1479ya;

/* renamed from: B1.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0036p0 extends AbstractC1379w5 {
    public final InterfaceC0034o0 d3(d2.b bVar, BinderC1479ya binderC1479ya) {
        InterfaceC0034o0 c0032n0;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, bVar);
        AbstractC1467y5.e(Q5, binderC1479ya);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 1);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            c0032n0 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
            if (queryLocalInterface instanceof InterfaceC0034o0) {
                c0032n0 = (InterfaceC0034o0) queryLocalInterface;
            } else {
                c0032n0 = new C0032n0(readStrongBinder);
            }
        }
        f0.recycle();
        return c0032n0;
    }
}
