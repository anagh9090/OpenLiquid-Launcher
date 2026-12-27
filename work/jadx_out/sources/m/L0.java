package m;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class L0 extends U.b {
    public static final Parcelable.Creator<L0> CREATOR = new B.h(11);

    /* renamed from: m, reason: collision with root package name */
    public int f22399m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f22400n;

    public L0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        boolean z5;
        this.f22399m = parcel.readInt();
        if (parcel.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f22400n = z5;
    }

    @Override // U.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f22399m);
        parcel.writeInt(this.f22400n ? 1 : 0);
    }
}
