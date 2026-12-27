package Q1;

import A1.j;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.i;

/* loaded from: classes.dex */
public final class c extends X1.a {
    public static final Parcelable.Creator<c> CREATOR = new j(9);

    /* renamed from: k, reason: collision with root package name */
    public final String f2703k;

    /* renamed from: l, reason: collision with root package name */
    public final int f2704l;

    public c(String str, int i6) {
        this.f2703k = str;
        this.f2704l = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = i.b0(parcel, 20293);
        i.W(parcel, 1, this.f2703k);
        i.f0(parcel, 2, 4);
        parcel.writeInt(this.f2704l);
        i.d0(parcel, b02);
    }
}
