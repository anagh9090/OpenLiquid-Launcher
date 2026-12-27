package w3;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

/* loaded from: classes.dex */
public final class Z extends SparseArray implements Parcelable {
    public static final Parcelable.Creator<Z> CREATOR = new q2.f(5);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int size = size();
        parcel.writeInt(size);
        for (int i7 = 0; i7 < size; i7++) {
            parcel.writeInt(keyAt(i7));
            parcel.writeParcelable((Parcelable) valueAt(i7), 0);
        }
    }
}
