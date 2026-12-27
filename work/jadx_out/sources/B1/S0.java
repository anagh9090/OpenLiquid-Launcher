package B1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class S0 extends X1.a {
    public static final Parcelable.Creator<S0> CREATOR = new C0022i0(6);

    /* renamed from: k, reason: collision with root package name */
    public final boolean f330k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f331l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f332m;

    public S0(Z0.h hVar) {
        this(hVar.f4221a, hVar.f4222b, hVar.f4223c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f330k ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f331l ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 4, 4);
        parcel.writeInt(this.f332m ? 1 : 0);
        android.support.v4.media.session.i.d0(parcel, b02);
    }

    public S0(boolean z5, boolean z6, boolean z7) {
        this.f330k = z5;
        this.f331l = z6;
        this.f332m = z7;
    }
}
