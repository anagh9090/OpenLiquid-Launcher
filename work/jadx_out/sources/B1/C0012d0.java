package B1;

import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;

/* renamed from: B1.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0012d0 extends AbstractC1379w5 implements InterfaceC0014e0 {
    @Override // B1.InterfaceC0014e0
    public final String a() {
        Parcel f0 = f0(Q(), 1);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // B1.InterfaceC0014e0
    public final String c() {
        Parcel f0 = f0(Q(), 2);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }
}
