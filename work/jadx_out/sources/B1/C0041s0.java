package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;

/* renamed from: B1.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0041s0 extends AbstractC1379w5 implements InterfaceC0045u0 {
    public C0041s0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoController", 0);
    }

    @Override // B1.InterfaceC0045u0
    public final float a() {
        throw null;
    }

    @Override // B1.InterfaceC0045u0
    public final float c() {
        throw null;
    }

    @Override // B1.InterfaceC0045u0
    public final C0047v0 d() {
        C0047v0 c0047v0;
        Parcel f0 = f0(Q(), 11);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            c0047v0 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
            if (queryLocalInterface instanceof C0047v0) {
                c0047v0 = (C0047v0) queryLocalInterface;
            } else {
                c0047v0 = new C0047v0(readStrongBinder);
            }
        }
        f0.recycle();
        return c0047v0;
    }

    @Override // B1.InterfaceC0045u0
    public final float h() {
        throw null;
    }

    @Override // B1.InterfaceC0045u0
    public final void r3(C0047v0 c0047v0) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, c0047v0);
        s2(Q5, 8);
    }
}
