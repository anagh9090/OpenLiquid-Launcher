package T1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class d extends X1.a {
    public static final Parcelable.Creator<d> CREATOR = new A1.j(13);

    /* renamed from: k, reason: collision with root package name */
    public final String f3183k;

    /* renamed from: l, reason: collision with root package name */
    public final int f3184l;

    /* renamed from: m, reason: collision with root package name */
    public final long f3185m;

    public d(int i6, long j6, String str) {
        this.f3183k = str;
        this.f3184l = i6;
        this.f3185m = j6;
    }

    public final long b() {
        long j6 = this.f3185m;
        if (j6 == -1) {
            return this.f3184l;
        }
        return j6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = this.f3183k;
            if (((str != null && str.equals(dVar.f3183k)) || (str == null && dVar.f3183k == null)) && b() == dVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3183k, Long.valueOf(b())});
    }

    public final String toString() {
        m2.h hVar = new m2.h(this);
        hVar.b(this.f3183k, "name");
        hVar.b(Long.valueOf(b()), "version");
        return hVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 1, this.f3183k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f3184l);
        long b2 = b();
        android.support.v4.media.session.i.f0(parcel, 3, 8);
        parcel.writeLong(b2);
        android.support.v4.media.session.i.d0(parcel, b02);
    }

    public d(String str) {
        this.f3183k = str;
        this.f3185m = 1L;
        this.f3184l = -1;
    }
}
