package W1;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: W1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0141f extends X1.a {
    public static final Parcelable.Creator<C0141f> CREATOR = new A1.j(16);

    /* renamed from: k, reason: collision with root package name */
    public final int f3862k;

    /* renamed from: l, reason: collision with root package name */
    public final String f3863l;

    public C0141f(int i6, String str) {
        this.f3862k = i6;
        this.f3863l = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0141f)) {
            return false;
        }
        C0141f c0141f = (C0141f) obj;
        if (c0141f.f3862k == this.f3862k && w.g(c0141f.f3863l, this.f3863l)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3862k;
    }

    public final String toString() {
        String str = this.f3863l;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
        sb.append(this.f3862k);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f3862k);
        android.support.v4.media.session.i.W(parcel, 2, this.f3863l);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
