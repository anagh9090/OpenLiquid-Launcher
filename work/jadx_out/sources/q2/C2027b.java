package q2;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.h;
import android.support.v4.media.session.i;

/* renamed from: q2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2027b extends X1.a {
    public static final Parcelable.Creator<C2027b> CREATOR = new h(28);

    /* renamed from: k, reason: collision with root package name */
    public final int f23477k;

    /* renamed from: l, reason: collision with root package name */
    public final int f23478l;

    /* renamed from: m, reason: collision with root package name */
    public final Intent f23479m;

    public C2027b(int i6, int i7, Intent intent) {
        this.f23477k = i6;
        this.f23478l = i7;
        this.f23479m = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = i.b0(parcel, 20293);
        i.f0(parcel, 1, 4);
        parcel.writeInt(this.f23477k);
        i.f0(parcel, 2, 4);
        parcel.writeInt(this.f23478l);
        i.V(parcel, 3, this.f23479m, i6);
        i.d0(parcel, b02);
    }
}
