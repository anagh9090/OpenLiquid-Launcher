package B1;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;

/* renamed from: B1.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0028l0 extends AbstractC1379w5 implements InterfaceC0030m0 {
    public C0028l0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOnPaidEventListener", 0);
    }

    @Override // B1.InterfaceC0030m0
    public final void G0(Z0 z02) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, z02);
        s2(Q5, 1);
    }

    @Override // B1.InterfaceC0030m0
    public final boolean c() {
        boolean z5;
        Parcel f0 = f0(Q(), 2);
        ClassLoader classLoader = AbstractC1467y5.f15509a;
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }
}
