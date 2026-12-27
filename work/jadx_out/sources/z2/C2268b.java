package z2;

import B.h;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: z2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2268b extends U.b {
    public static final Parcelable.Creator<C2268b> CREATOR = new h(14);

    /* renamed from: m, reason: collision with root package name */
    public boolean f25151m;

    public C2268b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            C2268b.class.getClassLoader();
        }
        this.f25151m = parcel.readInt() == 1;
    }

    @Override // U.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f25151m ? 1 : 0);
    }
}
