package m2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: m2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1951c extends X1.a {

    @RecentlyNonNull
    public static final Parcelable.Creator<C1951c> CREATOR = new android.support.v4.media.session.h(24);

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f22673k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f22674l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f22675m;

    /* renamed from: n, reason: collision with root package name */
    public final m f22676n;

    public C1951c(ArrayList arrayList, boolean z5, boolean z6, m mVar) {
        this.f22673k = arrayList;
        this.f22674l = z5;
        this.f22675m = z6;
        this.f22676n = mVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.a0(parcel, 1, Collections.unmodifiableList(this.f22673k));
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f22674l ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f22675m ? 1 : 0);
        android.support.v4.media.session.i.V(parcel, 5, this.f22676n, i6);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
