package R2;

import B.h;
import U.b;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import r.C2044j;

/* loaded from: classes.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new h(6);

    /* renamed from: m, reason: collision with root package name */
    public final C2044j f2911m;

    public a(Parcelable parcelable) {
        super(parcelable);
        this.f2911m = new C2044j(0);
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f2911m + "}";
    }

    @Override // U.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        C2044j c2044j = this.f2911m;
        int i7 = c2044j.f23575m;
        parcel.writeInt(i7);
        String[] strArr = new String[i7];
        Bundle[] bundleArr = new Bundle[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            strArr[i8] = (String) c2044j.f(i8);
            bundleArr[i8] = (Bundle) c2044j.j(i8);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f2911m = new C2044j(readInt);
        for (int i6 = 0; i6 < readInt; i6++) {
            this.f2911m.put(strArr[i6], bundleArr[i6]);
        }
    }
}
