package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import u1.C2153i;

/* loaded from: classes.dex */
public final class A0 extends X1.a {
    public static final Parcelable.Creator<A0> CREATOR = new C0022i0(3);

    /* renamed from: k, reason: collision with root package name */
    public final int f289k;

    /* renamed from: l, reason: collision with root package name */
    public final String f290l;

    /* renamed from: m, reason: collision with root package name */
    public final String f291m;

    /* renamed from: n, reason: collision with root package name */
    public A0 f292n;

    /* renamed from: o, reason: collision with root package name */
    public IBinder f293o;

    public A0(int i6, String str, String str2, A0 a02, IBinder iBinder) {
        this.f289k = i6;
        this.f290l = str;
        this.f291m = str2;
        this.f292n = a02;
        this.f293o = iBinder;
    }

    public final D1.g b() {
        A0 a02 = this.f292n;
        D1.g gVar = null;
        if (a02 != null) {
            gVar = new D1.g(a02.f289k, a02.f290l, a02.f291m, null);
        }
        return new D1.g(this.f289k, this.f290l, this.f291m, gVar);
    }

    public final C2153i c() {
        D1.g gVar;
        InterfaceC0039r0 c0038q0;
        A0 a02 = this.f292n;
        u1.m mVar = null;
        if (a02 == null) {
            gVar = null;
        } else {
            gVar = new D1.g(a02.f289k, a02.f290l, a02.f291m, null);
        }
        IBinder iBinder = this.f293o;
        if (iBinder == null) {
            c0038q0 = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            if (queryLocalInterface instanceof InterfaceC0039r0) {
                c0038q0 = (InterfaceC0039r0) queryLocalInterface;
            } else {
                c0038q0 = new C0038q0(iBinder);
            }
        }
        if (c0038q0 != null) {
            mVar = new u1.m(c0038q0);
        }
        return new C2153i(this.f289k, this.f290l, this.f291m, gVar, mVar);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f289k);
        android.support.v4.media.session.i.W(parcel, 2, this.f290l);
        android.support.v4.media.session.i.W(parcel, 3, this.f291m);
        android.support.v4.media.session.i.V(parcel, 4, this.f292n, i6);
        android.support.v4.media.session.i.U(parcel, 5, this.f293o);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
