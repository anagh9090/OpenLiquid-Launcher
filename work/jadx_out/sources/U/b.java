package U;

import B.h;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class b implements Parcelable {

    /* renamed from: k, reason: collision with root package name */
    public final Parcelable f3533k;

    /* renamed from: l, reason: collision with root package name */
    public static final a f3532l = new b();
    public static final Parcelable.Creator<b> CREATOR = new h(8);

    public b() {
        this.f3533k = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f3533k, i6);
    }

    public b(Parcelable parcelable) {
        if (parcelable != null) {
            this.f3533k = parcelable == f3532l ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public b(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f3533k = readParcelable == null ? f3532l : readParcelable;
    }
}
