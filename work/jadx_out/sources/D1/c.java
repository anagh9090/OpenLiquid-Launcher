package D1;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class c extends X1.a {
    public static final Parcelable.Creator<c> CREATOR = new A1.j(3);

    /* renamed from: k, reason: collision with root package name */
    public final String f847k;

    /* renamed from: l, reason: collision with root package name */
    public final String f848l;

    /* renamed from: m, reason: collision with root package name */
    public final String f849m;

    /* renamed from: n, reason: collision with root package name */
    public final String f850n;

    /* renamed from: o, reason: collision with root package name */
    public final String f851o;

    /* renamed from: p, reason: collision with root package name */
    public final String f852p;

    /* renamed from: q, reason: collision with root package name */
    public final String f853q;

    /* renamed from: r, reason: collision with root package name */
    public final Intent f854r;

    /* renamed from: s, reason: collision with root package name */
    public final n f855s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f856t;

    public c(String str, String str2, String str3, String str4, String str5, String str6, String str7, Intent intent, IBinder iBinder, boolean z5) {
        this.f847k = str;
        this.f848l = str2;
        this.f849m = str3;
        this.f850n = str4;
        this.f851o = str5;
        this.f852p = str6;
        this.f853q = str7;
        this.f854r = intent;
        this.f855s = (n) d2.b.U2(d2.b.A2(iBinder));
        this.f856t = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 2, this.f847k);
        android.support.v4.media.session.i.W(parcel, 3, this.f848l);
        android.support.v4.media.session.i.W(parcel, 4, this.f849m);
        android.support.v4.media.session.i.W(parcel, 5, this.f850n);
        android.support.v4.media.session.i.W(parcel, 6, this.f851o);
        android.support.v4.media.session.i.W(parcel, 7, this.f852p);
        android.support.v4.media.session.i.W(parcel, 8, this.f853q);
        android.support.v4.media.session.i.V(parcel, 9, this.f854r, i6);
        android.support.v4.media.session.i.U(parcel, 10, new d2.b(this.f855s));
        android.support.v4.media.session.i.f0(parcel, 11, 4);
        parcel.writeInt(this.f856t ? 1 : 0);
        android.support.v4.media.session.i.d0(parcel, b02);
    }

    public c(Intent intent, n nVar) {
        this(null, null, null, null, null, null, null, intent, new d2.b(nVar), false);
    }

    public c(String str, String str2, String str3, String str4, String str5, String str6, String str7, n nVar) {
        this(str, str2, str3, str4, str5, str6, str7, null, new d2.b(nVar), false);
    }
}
