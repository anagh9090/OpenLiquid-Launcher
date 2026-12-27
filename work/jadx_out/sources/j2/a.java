package j2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class a extends X1.a {
    public static final Parcelable.Creator<a> CREATOR = new android.support.v4.media.session.h(15);

    /* renamed from: k, reason: collision with root package name */
    public final Status f21871k;

    public a(Status status) {
        this.f21871k = status;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.V(parcel, 1, this.f21871k, i6);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
