package W1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes.dex */
public final class n extends X1.a {
    public static final Parcelable.Creator<n> CREATOR = new A1.j(17);

    /* renamed from: k, reason: collision with root package name */
    public final int f3904k;

    /* renamed from: l, reason: collision with root package name */
    public List f3905l;

    public n(int i6, List list) {
        this.f3904k = i6;
        this.f3905l = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f3904k);
        android.support.v4.media.session.i.a0(parcel, 2, this.f3905l);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
