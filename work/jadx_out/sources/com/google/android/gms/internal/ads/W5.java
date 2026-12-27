package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class W5 extends AbstractBinderC1423x5 implements InterfaceC0548d6 {
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1 && i6 != 2) {
            if (i6 != 3) {
                if (i6 != 4 && i6 != 5) {
                    return false;
                }
            } else {
                AbstractC1467y5.b(parcel);
            }
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0548d6
    public final void a() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0548d6
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0548d6
    public final void b() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0548d6
    public final void r() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0548d6
    public final void d0(B1.A0 a02) {
    }
}
