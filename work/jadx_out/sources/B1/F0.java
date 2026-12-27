package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1379w5;

/* loaded from: classes.dex */
public final class F0 extends AbstractBinderC1423x5 implements InterfaceC0014e0 {

    /* renamed from: k, reason: collision with root package name */
    public final String f314k;

    /* renamed from: l, reason: collision with root package name */
    public final String f315l;

    public F0(String str, String str2) {
        super("com.google.android.gms.ads.internal.client.IMuteThisAdReason");
        this.f314k = str;
        this.f315l = str2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [B1.e0, com.google.android.gms.internal.ads.w5] */
    public static InterfaceC0014e0 G3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdReason");
        if (queryLocalInterface instanceof InterfaceC0014e0) {
            return (InterfaceC0014e0) queryLocalInterface;
        }
        return new AbstractC1379w5(iBinder, "com.google.android.gms.ads.internal.client.IMuteThisAdReason", 0);
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeString(this.f315l);
            return true;
        }
        parcel2.writeNoException();
        parcel2.writeString(this.f314k);
        return true;
    }

    @Override // B1.InterfaceC0014e0
    public final String a() {
        return this.f314k;
    }

    @Override // B1.InterfaceC0014e0
    public final String c() {
        return this.f315l;
    }
}
