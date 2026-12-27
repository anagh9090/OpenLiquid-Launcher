package A1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class i extends X1.a {
    public static final Parcelable.Creator<i> CREATOR = new j(0);

    /* renamed from: k, reason: collision with root package name */
    public final boolean f34k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f35l;

    /* renamed from: m, reason: collision with root package name */
    public final String f36m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f37n;

    /* renamed from: o, reason: collision with root package name */
    public final float f38o;

    /* renamed from: p, reason: collision with root package name */
    public final int f39p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f40q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f41r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f42s;

    public i(boolean z5, boolean z6, String str, boolean z7, float f6, int i6, boolean z8, boolean z9, boolean z10) {
        this.f34k = z5;
        this.f35l = z6;
        this.f36m = str;
        this.f37n = z7;
        this.f38o = f6;
        this.f39p = i6;
        this.f40q = z8;
        this.f41r = z9;
        this.f42s = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f34k ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f35l ? 1 : 0);
        android.support.v4.media.session.i.W(parcel, 4, this.f36m);
        android.support.v4.media.session.i.f0(parcel, 5, 4);
        parcel.writeInt(this.f37n ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 6, 4);
        parcel.writeFloat(this.f38o);
        android.support.v4.media.session.i.f0(parcel, 7, 4);
        parcel.writeInt(this.f39p);
        android.support.v4.media.session.i.f0(parcel, 8, 4);
        parcel.writeInt(this.f40q ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 9, 4);
        parcel.writeInt(this.f41r ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 10, 4);
        parcel.writeInt(this.f42s ? 1 : 0);
        android.support.v4.media.session.i.d0(parcel, b02);
    }

    public i(boolean z5, boolean z6, boolean z7, float f6, boolean z8, boolean z9, boolean z10) {
        this(z5, z6, null, z7, f6, -1, z8, z9, z10);
    }
}
