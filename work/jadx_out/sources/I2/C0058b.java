package I2;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: I2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0058b extends U.b {
    public static final Parcelable.Creator<C0058b> CREATOR = new B.h(3);

    /* renamed from: m, reason: collision with root package name */
    public boolean f1562m;

    public C0058b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f1562m = parcel.readInt() == 1;
    }

    @Override // U.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f1562m ? 1 : 0);
    }
}
