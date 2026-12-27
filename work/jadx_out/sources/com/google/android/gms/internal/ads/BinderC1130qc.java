package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.qc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1130qc extends AbstractBinderC1423x5 {

    /* renamed from: k, reason: collision with root package name */
    public final String f13831k;

    /* renamed from: l, reason: collision with root package name */
    public final int f13832l;

    public BinderC1130qc(String str, int i6) {
        super("com.google.android.gms.ads.internal.reward.client.IRewardItem");
        this.f13831k = str;
        this.f13832l = i6;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.f13832l);
            return true;
        }
        parcel2.writeNoException();
        parcel2.writeString(this.f13831k);
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof BinderC1130qc)) {
            BinderC1130qc binderC1130qc = (BinderC1130qc) obj;
            if (W1.w.g(this.f13831k, binderC1130qc.f13831k) && W1.w.g(Integer.valueOf(this.f13832l), Integer.valueOf(binderC1130qc.f13832l))) {
                return true;
            }
        }
        return false;
    }
}
