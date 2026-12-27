package B1;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: B1.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0049w0 extends X1.a {
    public static final Parcelable.Creator<C0049w0> CREATOR = new C0022i0(1);

    /* renamed from: k, reason: collision with root package name */
    public final int f446k;

    public C0049w0(int i6) {
        this.f446k = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f446k);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
