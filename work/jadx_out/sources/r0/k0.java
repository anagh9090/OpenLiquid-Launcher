package r0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class k0 implements Parcelable {
    public static final Parcelable.Creator<k0> CREATOR = new q2.f(2);

    /* renamed from: k, reason: collision with root package name */
    public int f23770k;

    /* renamed from: l, reason: collision with root package name */
    public int f23771l;

    /* renamed from: m, reason: collision with root package name */
    public int[] f23772m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f23773n;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f23770k + ", mGapDir=" + this.f23771l + ", mHasUnwantedGapAfter=" + this.f23773n + ", mGapPerSpan=" + Arrays.toString(this.f23772m) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f23770k);
        parcel.writeInt(this.f23771l);
        parcel.writeInt(this.f23773n ? 1 : 0);
        int[] iArr = this.f23772m;
        if (iArr != null && iArr.length > 0) {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f23772m);
        } else {
            parcel.writeInt(0);
        }
    }
}
