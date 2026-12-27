package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0185b implements Parcelable {
    public static final Parcelable.Creator<C0185b> CREATOR = new android.support.v4.media.session.h(6);

    /* renamed from: k, reason: collision with root package name */
    public final int[] f6110k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f6111l;

    /* renamed from: m, reason: collision with root package name */
    public final int[] f6112m;

    /* renamed from: n, reason: collision with root package name */
    public final int[] f6113n;

    /* renamed from: o, reason: collision with root package name */
    public final int f6114o;

    /* renamed from: p, reason: collision with root package name */
    public final String f6115p;

    /* renamed from: q, reason: collision with root package name */
    public final int f6116q;

    /* renamed from: r, reason: collision with root package name */
    public final int f6117r;

    /* renamed from: s, reason: collision with root package name */
    public final CharSequence f6118s;

    /* renamed from: t, reason: collision with root package name */
    public final int f6119t;

    /* renamed from: u, reason: collision with root package name */
    public final CharSequence f6120u;

    /* renamed from: v, reason: collision with root package name */
    public final ArrayList f6121v;

    /* renamed from: w, reason: collision with root package name */
    public final ArrayList f6122w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f6123x;

    public C0185b(C0184a c0184a) {
        int size = c0184a.f6094a.size();
        this.f6110k = new int[size * 5];
        if (c0184a.g) {
            this.f6111l = new ArrayList(size);
            this.f6112m = new int[size];
            this.f6113n = new int[size];
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                I i8 = (I) c0184a.f6094a.get(i7);
                int i9 = i6 + 1;
                this.f6110k[i6] = i8.f6075a;
                ArrayList arrayList = this.f6111l;
                o oVar = i8.f6076b;
                arrayList.add(oVar != null ? oVar.f6202p : null);
                int[] iArr = this.f6110k;
                iArr[i9] = i8.f6077c;
                iArr[i6 + 2] = i8.f6078d;
                int i10 = i6 + 4;
                iArr[i6 + 3] = i8.e;
                i6 += 5;
                iArr[i10] = i8.f6079f;
                this.f6112m[i7] = i8.g.ordinal();
                this.f6113n[i7] = i8.f6080h.ordinal();
            }
            this.f6114o = c0184a.f6098f;
            this.f6115p = c0184a.f6099h;
            this.f6116q = c0184a.f6109r;
            this.f6117r = c0184a.f6100i;
            this.f6118s = c0184a.f6101j;
            this.f6119t = c0184a.f6102k;
            this.f6120u = c0184a.f6103l;
            this.f6121v = c0184a.f6104m;
            this.f6122w = c0184a.f6105n;
            this.f6123x = c0184a.f6106o;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeIntArray(this.f6110k);
        parcel.writeStringList(this.f6111l);
        parcel.writeIntArray(this.f6112m);
        parcel.writeIntArray(this.f6113n);
        parcel.writeInt(this.f6114o);
        parcel.writeString(this.f6115p);
        parcel.writeInt(this.f6116q);
        parcel.writeInt(this.f6117r);
        TextUtils.writeToParcel(this.f6118s, parcel, 0);
        parcel.writeInt(this.f6119t);
        TextUtils.writeToParcel(this.f6120u, parcel, 0);
        parcel.writeStringList(this.f6121v);
        parcel.writeStringList(this.f6122w);
        parcel.writeInt(this.f6123x ? 1 : 0);
    }

    public C0185b(Parcel parcel) {
        this.f6110k = parcel.createIntArray();
        this.f6111l = parcel.createStringArrayList();
        this.f6112m = parcel.createIntArray();
        this.f6113n = parcel.createIntArray();
        this.f6114o = parcel.readInt();
        this.f6115p = parcel.readString();
        this.f6116q = parcel.readInt();
        this.f6117r = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f6118s = (CharSequence) creator.createFromParcel(parcel);
        this.f6119t = parcel.readInt();
        this.f6120u = (CharSequence) creator.createFromParcel(parcel);
        this.f6121v = parcel.createStringArrayList();
        this.f6122w = parcel.createStringArrayList();
        this.f6123x = parcel.readInt() != 0;
    }
}
