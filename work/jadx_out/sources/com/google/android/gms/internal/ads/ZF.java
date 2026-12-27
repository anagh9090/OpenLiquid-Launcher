package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.UUID;

/* loaded from: classes.dex */
public final class ZF implements Parcelable {
    public static final Parcelable.Creator<ZF> CREATOR = new C0351Qb(21);

    /* renamed from: k, reason: collision with root package name */
    public int f11190k;

    /* renamed from: l, reason: collision with root package name */
    public final UUID f11191l;

    /* renamed from: m, reason: collision with root package name */
    public final String f11192m;

    /* renamed from: n, reason: collision with root package name */
    public final String f11193n;

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f11194o;

    public ZF(Parcel parcel) {
        this.f11191l = new UUID(parcel.readLong(), parcel.readLong());
        this.f11192m = parcel.readString();
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f11193n = readString;
        this.f11194o = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ZF)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ZF zf = (ZF) obj;
        if (!AbstractC1230sp.c(this.f11192m, zf.f11192m) || !AbstractC1230sp.c(this.f11193n, zf.f11193n) || !AbstractC1230sp.c(this.f11191l, zf.f11191l) || !Arrays.equals(this.f11194o, zf.f11194o)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int i6 = this.f11190k;
        if (i6 == 0) {
            int hashCode2 = this.f11191l.hashCode() * 31;
            String str = this.f11192m;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int hashCode3 = Arrays.hashCode(this.f11194o) + ((this.f11193n.hashCode() + ((hashCode2 + hashCode) * 31)) * 31);
            this.f11190k = hashCode3;
            return hashCode3;
        }
        return i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        UUID uuid = this.f11191l;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.f11192m);
        parcel.writeString(this.f11193n);
        parcel.writeByteArray(this.f11194o);
    }

    public ZF(UUID uuid, String str, byte[] bArr) {
        uuid.getClass();
        this.f11191l = uuid;
        this.f11192m = null;
        this.f11193n = AbstractC0734ha.e(str);
        this.f11194o = bArr;
    }
}
