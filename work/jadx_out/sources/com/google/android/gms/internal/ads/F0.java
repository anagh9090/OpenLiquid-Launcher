package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class F0 implements InterfaceC1032o9 {
    public static final Parcelable.Creator<F0> CREATOR = new C0(2);

    /* renamed from: k, reason: collision with root package name */
    public final String f7946k;

    /* renamed from: l, reason: collision with root package name */
    public final String f7947l;

    public F0(Parcel parcel) {
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f7946k = readString;
        this.f7947l = parcel.readString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.ads.InterfaceC1032o9
    public final void a(C1338v8 c1338v8) {
        char c6;
        String str = this.f7946k;
        switch (str.hashCode()) {
            case 62359119:
                if (str.equals("ALBUM")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        String str2 = this.f7947l;
        if (c6 != 0) {
            if (c6 != 1) {
                if (c6 != 2) {
                    if (c6 != 3) {
                        if (c6 != 4) {
                            return;
                        }
                        c1338v8.e = str2;
                        return;
                    }
                    c1338v8.f14947d = str2;
                    return;
                }
                c1338v8.f14946c = str2;
                return;
            }
            c1338v8.f14945b = str2;
            return;
        }
        c1338v8.f14944a = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            F0 f0 = (F0) obj;
            if (this.f7946k.equals(f0.f7946k) && this.f7947l.equals(f0.f7947l)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7947l.hashCode() + ((this.f7946k.hashCode() + 527) * 31);
    }

    public final String toString() {
        return "VC: " + this.f7946k + "=" + this.f7947l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f7946k);
        parcel.writeString(this.f7947l);
    }

    public F0(String str, String str2) {
        this.f7946k = L.E(str);
        this.f7947l = str2;
    }
}
