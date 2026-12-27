package W1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.AbstractC1379w5;

/* loaded from: classes.dex */
public final class s extends X1.a {
    public static final Parcelable.Creator<s> CREATOR = new A1.j(20);

    /* renamed from: k, reason: collision with root package name */
    public final int f3916k;

    /* renamed from: l, reason: collision with root package name */
    public final IBinder f3917l;

    /* renamed from: m, reason: collision with root package name */
    public final T1.b f3918m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f3919n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f3920o;

    public s(int i6, IBinder iBinder, T1.b bVar, boolean z5, boolean z6) {
        this.f3916k = i6;
        this.f3917l = iBinder;
        this.f3918m = bVar;
        this.f3919n = z5;
        this.f3920o = z6;
    }

    public final boolean equals(Object obj) {
        Object abstractC1379w5;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof s) {
                    s sVar = (s) obj;
                    if (this.f3918m.equals(sVar.f3918m)) {
                        Object obj2 = null;
                        IBinder iBinder = this.f3917l;
                        if (iBinder == null) {
                            abstractC1379w5 = null;
                        } else {
                            int i6 = AbstractBinderC0136a.f3839l;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof j) {
                                abstractC1379w5 = (j) queryLocalInterface;
                            } else {
                                abstractC1379w5 = new AbstractC1379w5(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 2);
                            }
                        }
                        IBinder iBinder2 = sVar.f3917l;
                        if (iBinder2 != null) {
                            int i7 = AbstractBinderC0136a.f3839l;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof j) {
                                obj2 = (j) queryLocalInterface2;
                            } else {
                                obj2 = new AbstractC1379w5(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 2);
                            }
                        }
                        if (w.g(abstractC1379w5, obj2)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f3916k);
        android.support.v4.media.session.i.U(parcel, 2, this.f3917l);
        android.support.v4.media.session.i.V(parcel, 3, this.f3918m, i6);
        android.support.v4.media.session.i.f0(parcel, 4, 4);
        parcel.writeInt(this.f3919n ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 5, 4);
        parcel.writeInt(this.f3920o ? 1 : 0);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
