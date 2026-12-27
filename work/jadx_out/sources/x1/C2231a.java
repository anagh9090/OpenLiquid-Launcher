package x1;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.i;

/* renamed from: x1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2231a extends X1.a {
    public static final Parcelable.Creator<C2231a> CREATOR = new q2.f(6);

    /* renamed from: k, reason: collision with root package name */
    public final boolean f25018k;

    /* renamed from: l, reason: collision with root package name */
    public final IBinder f25019l;

    public C2231a(boolean z5, IBinder iBinder) {
        this.f25018k = z5;
        this.f25019l = iBinder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = i.b0(parcel, 20293);
        i.f0(parcel, 1, 4);
        parcel.writeInt(this.f25018k ? 1 : 0);
        i.U(parcel, 2, this.f25019l);
        i.d0(parcel, b02);
    }
}
