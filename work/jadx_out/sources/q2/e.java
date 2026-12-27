package q2;

import W1.s;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.i;

/* loaded from: classes.dex */
public final class e extends X1.a {
    public static final Parcelable.Creator<e> CREATOR = new f(0);

    /* renamed from: k, reason: collision with root package name */
    public final int f23482k;

    /* renamed from: l, reason: collision with root package name */
    public final T1.b f23483l;

    /* renamed from: m, reason: collision with root package name */
    public final s f23484m;

    public e(int i6, T1.b bVar, s sVar) {
        this.f23482k = i6;
        this.f23483l = bVar;
        this.f23484m = sVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = i.b0(parcel, 20293);
        i.f0(parcel, 1, 4);
        parcel.writeInt(this.f23482k);
        i.V(parcel, 2, this.f23483l, i6);
        i.V(parcel, 3, this.f23484m, i6);
        i.d0(parcel, b02);
    }
}
