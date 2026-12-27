package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.Pb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0345Pb extends X1.a {
    public static final Parcelable.Creator<C0345Pb> CREATOR = new C0351Qb(0);

    /* renamed from: k, reason: collision with root package name */
    public final View f9712k;

    /* renamed from: l, reason: collision with root package name */
    public final Map f9713l;

    public C0345Pb(IBinder iBinder, IBinder iBinder2) {
        this.f9712k = (View) d2.b.U2(d2.b.A2(iBinder));
        this.f9713l = (Map) d2.b.U2(d2.b.A2(iBinder2));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.U(parcel, 1, new d2.b(this.f9712k));
        android.support.v4.media.session.i.U(parcel, 2, new d2.b(this.f9713l));
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
