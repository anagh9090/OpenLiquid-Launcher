package q2;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.h;
import android.support.v4.media.session.i;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d extends X1.a {
    public static final Parcelable.Creator<d> CREATOR = new h(29);

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f23480k;

    /* renamed from: l, reason: collision with root package name */
    public final String f23481l;

    public d(String str, ArrayList arrayList) {
        this.f23480k = arrayList;
        this.f23481l = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = i.b0(parcel, 20293);
        i.Y(parcel, 1, this.f23480k);
        i.W(parcel, 2, this.f23481l);
        i.d0(parcel, b02);
    }
}
