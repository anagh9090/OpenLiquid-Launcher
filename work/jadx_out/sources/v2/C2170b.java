package v2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
import q2.f;

/* renamed from: v2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2170b implements Parcelable {
    public static final Parcelable.Creator<C2170b> CREATOR = new f(4);

    /* renamed from: A, reason: collision with root package name */
    public Integer f24362A;

    /* renamed from: B, reason: collision with root package name */
    public Integer f24363B;

    /* renamed from: k, reason: collision with root package name */
    public int f24364k;

    /* renamed from: l, reason: collision with root package name */
    public Integer f24365l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f24366m;

    /* renamed from: q, reason: collision with root package name */
    public Locale f24370q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f24371r;

    /* renamed from: s, reason: collision with root package name */
    public int f24372s;

    /* renamed from: t, reason: collision with root package name */
    public int f24373t;

    /* renamed from: u, reason: collision with root package name */
    public Integer f24374u;

    /* renamed from: w, reason: collision with root package name */
    public Integer f24376w;

    /* renamed from: x, reason: collision with root package name */
    public Integer f24377x;

    /* renamed from: y, reason: collision with root package name */
    public Integer f24378y;

    /* renamed from: z, reason: collision with root package name */
    public Integer f24379z;

    /* renamed from: n, reason: collision with root package name */
    public int f24367n = 255;

    /* renamed from: o, reason: collision with root package name */
    public int f24368o = -2;

    /* renamed from: p, reason: collision with root package name */
    public int f24369p = -2;

    /* renamed from: v, reason: collision with root package name */
    public Boolean f24375v = Boolean.TRUE;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        String charSequence;
        parcel.writeInt(this.f24364k);
        parcel.writeSerializable(this.f24365l);
        parcel.writeSerializable(this.f24366m);
        parcel.writeInt(this.f24367n);
        parcel.writeInt(this.f24368o);
        parcel.writeInt(this.f24369p);
        CharSequence charSequence2 = this.f24371r;
        if (charSequence2 == null) {
            charSequence = null;
        } else {
            charSequence = charSequence2.toString();
        }
        parcel.writeString(charSequence);
        parcel.writeInt(this.f24372s);
        parcel.writeSerializable(this.f24374u);
        parcel.writeSerializable(this.f24376w);
        parcel.writeSerializable(this.f24377x);
        parcel.writeSerializable(this.f24378y);
        parcel.writeSerializable(this.f24379z);
        parcel.writeSerializable(this.f24362A);
        parcel.writeSerializable(this.f24363B);
        parcel.writeSerializable(this.f24375v);
        parcel.writeSerializable(this.f24370q);
    }
}
