package T2;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class B extends U.b {
    public static final Parcelable.Creator<B> CREATOR = new B.h(7);

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f3212m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f3213n;

    /* renamed from: o, reason: collision with root package name */
    public CharSequence f3214o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f3215p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f3216q;

    public B(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f3212m = (CharSequence) creator.createFromParcel(parcel);
        this.f3213n = parcel.readInt() == 1;
        this.f3214o = (CharSequence) creator.createFromParcel(parcel);
        this.f3215p = (CharSequence) creator.createFromParcel(parcel);
        this.f3216q = (CharSequence) creator.createFromParcel(parcel);
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f3212m) + " hint=" + ((Object) this.f3214o) + " helperText=" + ((Object) this.f3215p) + " placeholderText=" + ((Object) this.f3216q) + "}";
    }

    @Override // U.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        TextUtils.writeToParcel(this.f3212m, parcel, i6);
        parcel.writeInt(this.f3213n ? 1 : 0);
        TextUtils.writeToParcel(this.f3214o, parcel, i6);
        TextUtils.writeToParcel(this.f3215p, parcel, i6);
        TextUtils.writeToParcel(this.f3216q, parcel, i6);
    }
}
