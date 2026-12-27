package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.C1119q8;
import com.google.android.gms.internal.ads.N8;
import com.google.android.gms.internal.ads.P8;
import com.google.android.gms.internal.ads.T8;

/* loaded from: classes.dex */
public final class D extends AbstractC1379w5 implements F {
    public D(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoaderBuilder", 0);
    }

    @Override // B1.F
    public final void H2(T8 t8) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, t8);
        s2(Q5, 10);
    }

    @Override // B1.F
    public final void S2(InterfaceC0050x interfaceC0050x) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC0050x);
        s2(Q5, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [B1.C] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // B1.F
    public final C a() {
        ?? abstractC1379w5;
        Parcel f0 = f0(Q(), 1);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            abstractC1379w5 = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoader");
            if (queryLocalInterface instanceof C) {
                abstractC1379w5 = (C) queryLocalInterface;
            } else {
                abstractC1379w5 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.client.IAdLoader", 0);
            }
        }
        f0.recycle();
        return abstractC1379w5;
    }

    @Override // B1.F
    public final void g3(String str, P8 p8, N8 n8) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        AbstractC1467y5.e(Q5, p8);
        AbstractC1467y5.e(Q5, n8);
        s2(Q5, 5);
    }

    @Override // B1.F
    public final void h3(C1119q8 c1119q8) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, c1119q8);
        s2(Q5, 6);
    }
}
