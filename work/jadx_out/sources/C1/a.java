package C1;

import A1.j;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.i;

/* loaded from: classes.dex */
public final class a extends X1.a {
    public static final Parcelable.Creator<a> CREATOR = new j(1);

    /* renamed from: k, reason: collision with root package name */
    public final String f734k;

    /* renamed from: l, reason: collision with root package name */
    public final String f735l;

    /* renamed from: m, reason: collision with root package name */
    public final String f736m;

    public a(String str, String str2, String str3) {
        this.f734k = str;
        this.f735l = str2;
        this.f736m = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = i.b0(parcel, 20293);
        i.W(parcel, 1, this.f734k);
        i.W(parcel, 2, this.f735l);
        i.W(parcel, 3, this.f736m);
        i.d0(parcel, b02);
    }
}
