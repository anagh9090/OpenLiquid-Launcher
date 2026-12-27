package B1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import java.util.ArrayList;
import java.util.List;

/* renamed from: B1.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0038q0 extends AbstractC1379w5 implements InterfaceC0039r0 {
    public C0038q0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IResponseInfo", 0);
    }

    @Override // B1.InterfaceC0039r0
    public final Bundle a() {
        Parcel f0 = f0(Q(), 5);
        Bundle bundle = (Bundle) AbstractC1467y5.a(f0, Bundle.CREATOR);
        f0.recycle();
        return bundle;
    }

    @Override // B1.InterfaceC0039r0
    public final a1 c() {
        Parcel f0 = f0(Q(), 4);
        a1 a1Var = (a1) AbstractC1467y5.a(f0, a1.CREATOR);
        f0.recycle();
        return a1Var;
    }

    @Override // B1.InterfaceC0039r0
    public final String d() {
        Parcel f0 = f0(Q(), 2);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // B1.InterfaceC0039r0
    public final String g() {
        Parcel f0 = f0(Q(), 6);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // B1.InterfaceC0039r0
    public final String h() {
        Parcel f0 = f0(Q(), 1);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // B1.InterfaceC0039r0
    public final List i() {
        Parcel f0 = f0(Q(), 3);
        ArrayList createTypedArrayList = f0.createTypedArrayList(a1.CREATOR);
        f0.recycle();
        return createTypedArrayList;
    }
}
