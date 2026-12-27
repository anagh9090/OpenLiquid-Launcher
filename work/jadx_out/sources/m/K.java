package m;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* loaded from: classes.dex */
public final class K extends View.BaseSavedState {
    public static final Parcelable.Creator<K> CREATOR = new android.support.v4.media.session.h(19);

    /* renamed from: k, reason: collision with root package name */
    public boolean f22398k;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeByte(this.f22398k ? (byte) 1 : (byte) 0);
    }
}
