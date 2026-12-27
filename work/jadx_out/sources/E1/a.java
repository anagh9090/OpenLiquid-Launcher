package E1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.Up;

/* loaded from: classes.dex */
public final class a extends X1.a {
    public static final Parcelable.Creator<a> CREATOR = new A1.j(5);

    /* renamed from: k, reason: collision with root package name */
    public final String f1050k;

    /* renamed from: l, reason: collision with root package name */
    public final int f1051l;

    /* renamed from: m, reason: collision with root package name */
    public final int f1052m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f1053n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f1054o;

    public a(String str, int i6, int i7, boolean z5, boolean z6) {
        this.f1050k = str;
        this.f1051l = i6;
        this.f1052m = i7;
        this.f1053n = z5;
        this.f1054o = z6;
    }

    public static a b() {
        return new a(12451000, 12451000, true, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 2, this.f1050k);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f1051l);
        android.support.v4.media.session.i.f0(parcel, 4, 4);
        parcel.writeInt(this.f1052m);
        android.support.v4.media.session.i.f0(parcel, 5, 4);
        parcel.writeInt(this.f1053n ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 6, 4);
        parcel.writeInt(this.f1054o ? 1 : 0);
        android.support.v4.media.session.i.d0(parcel, b02);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a(int i6, int i7, boolean z5, boolean z6) {
        this(r1.toString(), i6, i7, z5, z6);
        String str;
        if (z5) {
            str = "0";
        } else {
            str = "1";
        }
        StringBuilder r5 = Up.r("afma-sdk-a-v", i6, ".", i7, ".");
        r5.append(str);
    }
}
