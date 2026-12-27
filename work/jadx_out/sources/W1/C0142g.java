package W1;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: W1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0142g extends X1.a {
    public static final Parcelable.Creator<C0142g> CREATOR = new A1.j(23);

    /* renamed from: k, reason: collision with root package name */
    public final m f3864k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f3865l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3866m;

    /* renamed from: n, reason: collision with root package name */
    public final int[] f3867n;

    /* renamed from: o, reason: collision with root package name */
    public final int f3868o;

    /* renamed from: p, reason: collision with root package name */
    public final int[] f3869p;

    public C0142g(m mVar, boolean z5, boolean z6, int[] iArr, int i6, int[] iArr2) {
        this.f3864k = mVar;
        this.f3865l = z5;
        this.f3866m = z6;
        this.f3867n = iArr;
        this.f3868o = i6;
        this.f3869p = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.V(parcel, 1, this.f3864k, i6);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f3865l ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f3866m ? 1 : 0);
        int[] iArr = this.f3867n;
        if (iArr != null) {
            int b03 = android.support.v4.media.session.i.b0(parcel, 4);
            parcel.writeIntArray(iArr);
            android.support.v4.media.session.i.d0(parcel, b03);
        }
        android.support.v4.media.session.i.f0(parcel, 5, 4);
        parcel.writeInt(this.f3868o);
        int[] iArr2 = this.f3869p;
        if (iArr2 != null) {
            int b04 = android.support.v4.media.session.i.b0(parcel, 6);
            parcel.writeIntArray(iArr2);
            android.support.v4.media.session.i.d0(parcel, b04);
        }
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
