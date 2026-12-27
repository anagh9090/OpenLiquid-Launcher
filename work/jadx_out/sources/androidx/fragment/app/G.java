package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class G implements Parcelable {
    public static final Parcelable.Creator<G> CREATOR = new android.support.v4.media.session.h(9);

    /* renamed from: k, reason: collision with root package name */
    public final String f6058k;

    /* renamed from: l, reason: collision with root package name */
    public final String f6059l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f6060m;

    /* renamed from: n, reason: collision with root package name */
    public final int f6061n;

    /* renamed from: o, reason: collision with root package name */
    public final int f6062o;

    /* renamed from: p, reason: collision with root package name */
    public final String f6063p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f6064q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f6065r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f6066s;

    /* renamed from: t, reason: collision with root package name */
    public final Bundle f6067t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f6068u;

    /* renamed from: v, reason: collision with root package name */
    public final int f6069v;

    /* renamed from: w, reason: collision with root package name */
    public Bundle f6070w;

    public G(o oVar) {
        this.f6058k = oVar.getClass().getName();
        this.f6059l = oVar.f6202p;
        this.f6060m = oVar.f6210x;
        this.f6061n = oVar.f6176G;
        this.f6062o = oVar.f6177H;
        this.f6063p = oVar.f6178I;
        this.f6064q = oVar.f6181L;
        this.f6065r = oVar.f6209w;
        this.f6066s = oVar.f6180K;
        this.f6067t = oVar.f6203q;
        this.f6068u = oVar.f6179J;
        this.f6069v = oVar.f6191V.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f6058k);
        sb.append(" (");
        sb.append(this.f6059l);
        sb.append(")}:");
        if (this.f6060m) {
            sb.append(" fromLayout");
        }
        int i6 = this.f6062o;
        if (i6 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i6));
        }
        String str = this.f6063p;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f6064q) {
            sb.append(" retainInstance");
        }
        if (this.f6065r) {
            sb.append(" removing");
        }
        if (this.f6066s) {
            sb.append(" detached");
        }
        if (this.f6068u) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f6058k);
        parcel.writeString(this.f6059l);
        parcel.writeInt(this.f6060m ? 1 : 0);
        parcel.writeInt(this.f6061n);
        parcel.writeInt(this.f6062o);
        parcel.writeString(this.f6063p);
        parcel.writeInt(this.f6064q ? 1 : 0);
        parcel.writeInt(this.f6065r ? 1 : 0);
        parcel.writeInt(this.f6066s ? 1 : 0);
        parcel.writeBundle(this.f6067t);
        parcel.writeInt(this.f6068u ? 1 : 0);
        parcel.writeBundle(this.f6070w);
        parcel.writeInt(this.f6069v);
    }

    public G(Parcel parcel) {
        this.f6058k = parcel.readString();
        this.f6059l = parcel.readString();
        this.f6060m = parcel.readInt() != 0;
        this.f6061n = parcel.readInt();
        this.f6062o = parcel.readInt();
        this.f6063p = parcel.readString();
        this.f6064q = parcel.readInt() != 0;
        this.f6065r = parcel.readInt() != 0;
        this.f6066s = parcel.readInt() != 0;
        this.f6067t = parcel.readBundle();
        this.f6068u = parcel.readInt() != 0;
        this.f6070w = parcel.readBundle();
        this.f6069v = parcel.readInt();
    }
}
