package B;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

/* loaded from: classes.dex */
public final class i extends U.b {
    public static final Parcelable.Creator<i> CREATOR = new h(0);

    /* renamed from: m, reason: collision with root package name */
    public SparseArray f192m;

    public i(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        int[] iArr = new int[readInt];
        parcel.readIntArray(iArr);
        Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
        this.f192m = new SparseArray(readInt);
        for (int i6 = 0; i6 < readInt; i6++) {
            this.f192m.append(iArr[i6], readParcelableArray[i6]);
        }
    }

    @Override // U.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int i7;
        super.writeToParcel(parcel, i6);
        SparseArray sparseArray = this.f192m;
        if (sparseArray != null) {
            i7 = sparseArray.size();
        } else {
            i7 = 0;
        }
        parcel.writeInt(i7);
        int[] iArr = new int[i7];
        Parcelable[] parcelableArr = new Parcelable[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            iArr[i8] = this.f192m.keyAt(i8);
            parcelableArr[i8] = (Parcelable) this.f192m.valueAt(i8);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i6);
    }
}
