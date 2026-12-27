package r0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l0 implements Parcelable {
    public static final Parcelable.Creator<l0> CREATOR = new q2.f(3);

    /* renamed from: k, reason: collision with root package name */
    public int f23774k;

    /* renamed from: l, reason: collision with root package name */
    public int f23775l;

    /* renamed from: m, reason: collision with root package name */
    public int f23776m;

    /* renamed from: n, reason: collision with root package name */
    public int[] f23777n;

    /* renamed from: o, reason: collision with root package name */
    public int f23778o;

    /* renamed from: p, reason: collision with root package name */
    public int[] f23779p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f23780q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f23781r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f23782s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f23783t;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f23774k);
        parcel.writeInt(this.f23775l);
        parcel.writeInt(this.f23776m);
        if (this.f23776m > 0) {
            parcel.writeIntArray(this.f23777n);
        }
        parcel.writeInt(this.f23778o);
        if (this.f23778o > 0) {
            parcel.writeIntArray(this.f23779p);
        }
        parcel.writeInt(this.f23781r ? 1 : 0);
        parcel.writeInt(this.f23782s ? 1 : 0);
        parcel.writeInt(this.f23783t ? 1 : 0);
        parcel.writeList(this.f23780q);
    }
}
