package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class E0 implements InterfaceC1032o9 {
    public static final Parcelable.Creator<E0> CREATOR = new C0(1);

    /* renamed from: k, reason: collision with root package name */
    public final int f7851k;

    /* renamed from: l, reason: collision with root package name */
    public final String f7852l;

    /* renamed from: m, reason: collision with root package name */
    public final String f7853m;

    /* renamed from: n, reason: collision with root package name */
    public final int f7854n;

    /* renamed from: o, reason: collision with root package name */
    public final int f7855o;

    /* renamed from: p, reason: collision with root package name */
    public final int f7856p;

    /* renamed from: q, reason: collision with root package name */
    public final int f7857q;

    /* renamed from: r, reason: collision with root package name */
    public final byte[] f7858r;

    public E0(int i6, String str, String str2, int i7, int i8, int i9, int i10, byte[] bArr) {
        this.f7851k = i6;
        this.f7852l = str;
        this.f7853m = str2;
        this.f7854n = i7;
        this.f7855o = i8;
        this.f7856p = i9;
        this.f7857q = i10;
        this.f7858r = bArr;
    }

    public static E0 b(C0660fo c0660fo) {
        int p5 = c0660fo.p();
        String e = AbstractC0734ha.e(c0660fo.a(c0660fo.p(), AbstractC1498yt.f15668a));
        String a6 = c0660fo.a(c0660fo.p(), AbstractC1498yt.f15670c);
        int p6 = c0660fo.p();
        int p7 = c0660fo.p();
        int p8 = c0660fo.p();
        int p9 = c0660fo.p();
        int p10 = c0660fo.p();
        byte[] bArr = new byte[p10];
        c0660fo.e(bArr, 0, p10);
        return new E0(p5, e, a6, p6, p7, p8, p9, bArr);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1032o9
    public final void a(C1338v8 c1338v8) {
        c1338v8.a(this.f7851k, this.f7858r);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && E0.class == obj.getClass()) {
            E0 e02 = (E0) obj;
            if (this.f7851k == e02.f7851k && this.f7852l.equals(e02.f7852l) && this.f7853m.equals(e02.f7853m) && this.f7854n == e02.f7854n && this.f7855o == e02.f7855o && this.f7856p == e02.f7856p && this.f7857q == e02.f7857q && Arrays.equals(this.f7858r, e02.f7858r)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7858r) + ((((((((((this.f7853m.hashCode() + ((this.f7852l.hashCode() + ((this.f7851k + 527) * 31)) * 31)) * 31) + this.f7854n) * 31) + this.f7855o) * 31) + this.f7856p) * 31) + this.f7857q) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.f7852l + ", description=" + this.f7853m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f7851k);
        parcel.writeString(this.f7852l);
        parcel.writeString(this.f7853m);
        parcel.writeInt(this.f7854n);
        parcel.writeInt(this.f7855o);
        parcel.writeInt(this.f7856p);
        parcel.writeInt(this.f7857q);
        parcel.writeByteArray(this.f7858r);
    }

    public E0(Parcel parcel) {
        this.f7851k = parcel.readInt();
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f7852l = readString;
        this.f7853m = parcel.readString();
        this.f7854n = parcel.readInt();
        this.f7855o = parcel.readInt();
        this.f7856p = parcel.readInt();
        this.f7857q = parcel.readInt();
        this.f7858r = parcel.createByteArray();
    }
}
