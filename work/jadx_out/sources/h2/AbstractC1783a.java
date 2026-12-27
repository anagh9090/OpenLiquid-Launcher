package h2;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: h2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1783a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f21619a = 0;

    static {
        AbstractC1783a.class.getClassLoader();
    }

    public static Parcelable a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }
}
