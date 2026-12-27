package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Ub, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0375Ub extends AbstractBinderC1423x5 {
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            A1.r.f67A.g.i("FlagsAccessedBeforeInitialized", new Exception("Flags were accessed before initialized."));
            parcel2.writeNoException();
            return true;
        }
        return false;
    }
}
