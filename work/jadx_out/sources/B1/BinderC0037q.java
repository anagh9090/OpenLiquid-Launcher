package B1;

import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;

/* renamed from: B1.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0037q extends AbstractBinderC1423x5 implements InterfaceC0044u {

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC0005a f440k;

    public BinderC0037q(InterfaceC0005a interfaceC0005a) {
        super("com.google.android.gms.ads.internal.client.IAdClickListener");
        this.f440k = interfaceC0005a;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            b();
            parcel2.writeNoException();
            return true;
        }
        return false;
    }

    @Override // B1.InterfaceC0044u
    public final void b() {
        this.f440k.y();
    }
}
