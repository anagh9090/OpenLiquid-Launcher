package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* renamed from: com.google.android.gms.internal.ads.nG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0995nG implements Comparator, Parcelable {
    public static final Parcelable.Creator<C0995nG> CREATOR = new C0351Qb(20);

    /* renamed from: k, reason: collision with root package name */
    public final ZF[] f13243k;

    /* renamed from: l, reason: collision with root package name */
    public int f13244l;

    /* renamed from: m, reason: collision with root package name */
    public final String f13245m;

    /* renamed from: n, reason: collision with root package name */
    public final int f13246n;

    public C0995nG(Parcel parcel) {
        this.f13245m = parcel.readString();
        ZF[] zfArr = (ZF[]) parcel.createTypedArray(ZF.CREATOR);
        int i6 = AbstractC1230sp.f14158a;
        this.f13243k = zfArr;
        this.f13246n = zfArr.length;
    }

    public final C0995nG b(String str) {
        if (AbstractC1230sp.c(this.f13245m, str)) {
            return this;
        }
        return new C0995nG(str, false, this.f13243k);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        ZF zf = (ZF) obj;
        ZF zf2 = (ZF) obj2;
        UUID uuid = AbstractC0598eD.f11996a;
        if (uuid.equals(zf.f11191l)) {
            if (!uuid.equals(zf2.f11191l)) {
                return 1;
            }
            return 0;
        }
        return zf.f11191l.compareTo(zf2.f11191l);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0995nG.class == obj.getClass()) {
            C0995nG c0995nG = (C0995nG) obj;
            if (AbstractC1230sp.c(this.f13245m, c0995nG.f13245m) && Arrays.equals(this.f13243k, c0995nG.f13243k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i6 = this.f13244l;
        if (i6 == 0) {
            String str = this.f13245m;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int hashCode2 = (hashCode * 31) + Arrays.hashCode(this.f13243k);
            this.f13244l = hashCode2;
            return hashCode2;
        }
        return i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f13245m);
        parcel.writeTypedArray(this.f13243k, 0);
    }

    public C0995nG(String str, boolean z5, ZF... zfArr) {
        this.f13245m = str;
        zfArr = z5 ? (ZF[]) zfArr.clone() : zfArr;
        this.f13243k = zfArr;
        this.f13246n = zfArr.length;
        Arrays.sort(zfArr, this);
    }
}
