package D0;

import android.os.Parcel;
import android.util.SparseIntArray;
import com.google.android.gms.internal.ads.Up;
import r.C2039e;
import r.C2044j;

/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: d, reason: collision with root package name */
    public final SparseIntArray f817d;
    public final Parcel e;

    /* renamed from: f, reason: collision with root package name */
    public final int f818f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final String f819h;

    /* renamed from: i, reason: collision with root package name */
    public int f820i;

    /* renamed from: j, reason: collision with root package name */
    public int f821j;

    /* renamed from: k, reason: collision with root package name */
    public int f822k;

    /* JADX WARN: Type inference failed for: r5v0, types: [r.e, r.j] */
    /* JADX WARN: Type inference failed for: r6v0, types: [r.e, r.j] */
    /* JADX WARN: Type inference failed for: r7v0, types: [r.e, r.j] */
    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C2044j(0), new C2044j(0), new C2044j(0));
    }

    @Override // D0.a
    public final b a() {
        Parcel parcel = this.e;
        int dataPosition = parcel.dataPosition();
        int i6 = this.f821j;
        if (i6 == this.f818f) {
            i6 = this.g;
        }
        return new b(parcel, dataPosition, i6, Up.q(new StringBuilder(), this.f819h, "  "), this.f814a, this.f815b, this.f816c);
    }

    @Override // D0.a
    public final boolean e(int i6) {
        while (this.f821j < this.g) {
            int i7 = this.f822k;
            if (i7 != i6) {
                if (String.valueOf(i7).compareTo(String.valueOf(i6)) <= 0) {
                    int i8 = this.f821j;
                    Parcel parcel = this.e;
                    parcel.setDataPosition(i8);
                    int readInt = parcel.readInt();
                    this.f822k = parcel.readInt();
                    this.f821j += readInt;
                } else {
                    return false;
                }
            } else {
                return true;
            }
        }
        if (this.f822k == i6) {
            return true;
        }
        return false;
    }

    @Override // D0.a
    public final void i(int i6) {
        int i7 = this.f820i;
        SparseIntArray sparseIntArray = this.f817d;
        Parcel parcel = this.e;
        if (i7 >= 0) {
            int i8 = sparseIntArray.get(i7);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i8);
            parcel.writeInt(dataPosition - i8);
            parcel.setDataPosition(dataPosition);
        }
        this.f820i = i6;
        sparseIntArray.put(i6, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i6);
    }

    public b(Parcel parcel, int i6, int i7, String str, C2039e c2039e, C2039e c2039e2, C2039e c2039e3) {
        super(c2039e, c2039e2, c2039e3);
        this.f817d = new SparseIntArray();
        this.f820i = -1;
        this.f822k = -1;
        this.e = parcel;
        this.f818f = i6;
        this.g = i7;
        this.f821j = i6;
        this.f819h = str;
    }
}
