package r0;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class X extends U.b {
    public static final Parcelable.Creator<X> CREATOR = new B.h(12);

    /* renamed from: m, reason: collision with root package name */
    public Parcelable f23629m;

    public X(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f23629m = parcel.readParcelable(classLoader == null ? AbstractC2057L.class.getClassLoader() : classLoader);
    }

    @Override // U.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeParcelable(this.f23629m, 0);
    }
}
