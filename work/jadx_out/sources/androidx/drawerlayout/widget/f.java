package androidx.drawerlayout.widget;

import B.h;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class f extends U.b {
    public static final Parcelable.Creator<f> CREATOR = new h(9);

    /* renamed from: m, reason: collision with root package name */
    public int f5942m;

    /* renamed from: n, reason: collision with root package name */
    public int f5943n;

    /* renamed from: o, reason: collision with root package name */
    public int f5944o;

    /* renamed from: p, reason: collision with root package name */
    public int f5945p;

    /* renamed from: q, reason: collision with root package name */
    public int f5946q;

    public f(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f5942m = 0;
        this.f5942m = parcel.readInt();
        this.f5943n = parcel.readInt();
        this.f5944o = parcel.readInt();
        this.f5945p = parcel.readInt();
        this.f5946q = parcel.readInt();
    }

    @Override // U.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f5942m);
        parcel.writeInt(this.f5943n);
        parcel.writeInt(this.f5944o);
        parcel.writeInt(this.f5945p);
        parcel.writeInt(this.f5946q);
    }
}
