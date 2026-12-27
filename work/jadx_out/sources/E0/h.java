package E0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.Up;

/* loaded from: classes.dex */
public final class h extends U.b {
    public static final Parcelable.Creator<h> CREATOR = new B.h(1);

    /* renamed from: m, reason: collision with root package name */
    public int f1047m;

    /* renamed from: n, reason: collision with root package name */
    public Parcelable f1048n;

    /* renamed from: o, reason: collision with root package name */
    public final ClassLoader f1049o;

    public h(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        classLoader = classLoader == null ? h.class.getClassLoader() : classLoader;
        this.f1047m = parcel.readInt();
        this.f1048n = parcel.readParcelable(classLoader);
        this.f1049o = classLoader;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentPager.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" position=");
        return Up.p(sb, this.f1047m, "}");
    }

    @Override // U.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f1047m);
        parcel.writeParcelable(this.f1048n, i6);
    }
}
