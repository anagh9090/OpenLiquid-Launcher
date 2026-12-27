package G0;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* loaded from: classes.dex */
public final class m extends View.BaseSavedState {
    public static final Parcelable.Creator<m> CREATOR = new B.h(2);

    /* renamed from: k, reason: collision with root package name */
    public int f1272k;

    /* renamed from: l, reason: collision with root package name */
    public int f1273l;

    /* renamed from: m, reason: collision with root package name */
    public Parcelable f1274m;

    public m(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f1272k = parcel.readInt();
        this.f1273l = parcel.readInt();
        this.f1274m = parcel.readParcelable(classLoader);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f1272k);
        parcel.writeInt(this.f1273l);
        parcel.writeParcelable(this.f1274m, i6);
    }
}
