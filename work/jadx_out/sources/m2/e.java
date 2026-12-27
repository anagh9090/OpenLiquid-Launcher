package m2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class e extends X1.a {

    @RecentlyNonNull
    public static final Parcelable.Creator<e> CREATOR = new android.support.v4.media.session.h(25);

    /* renamed from: k, reason: collision with root package name */
    public final Status f22677k;

    /* renamed from: l, reason: collision with root package name */
    public final f f22678l;

    public e(Status status, f fVar) {
        this.f22677k = status;
        this.f22678l = fVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.V(parcel, 1, this.f22677k, i6);
        android.support.v4.media.session.i.V(parcel, 2, this.f22678l, i6);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
