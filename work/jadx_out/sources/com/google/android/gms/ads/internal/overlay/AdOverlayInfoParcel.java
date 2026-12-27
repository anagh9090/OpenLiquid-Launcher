package com.google.android.gms.ads.internal.overlay;

import A1.i;
import A1.j;
import B1.InterfaceC0005a;
import B1.r;
import D1.c;
import X1.a;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0318Ke;
import com.google.android.gms.internal.ads.C0354Qe;
import com.google.android.gms.internal.ads.C0699gj;
import com.google.android.gms.internal.ads.InterfaceC0306Ie;
import com.google.android.gms.internal.ads.InterfaceC0638f9;
import com.google.android.gms.internal.ads.InterfaceC0682g9;
import com.google.android.gms.internal.ads.InterfaceC1392wb;
import com.google.android.gms.internal.ads.Lh;
import com.google.android.gms.internal.ads.Ql;
import com.google.android.gms.internal.ads.Ri;
import com.google.android.gms.internal.ads.Vm;
import d2.b;

/* loaded from: classes.dex */
public final class AdOverlayInfoParcel extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new j(4);

    /* renamed from: A, reason: collision with root package name */
    public final String f6926A;

    /* renamed from: B, reason: collision with root package name */
    public final String f6927B;

    /* renamed from: C, reason: collision with root package name */
    public final String f6928C;

    /* renamed from: D, reason: collision with root package name */
    public final Lh f6929D;

    /* renamed from: E, reason: collision with root package name */
    public final Ri f6930E;

    /* renamed from: F, reason: collision with root package name */
    public final InterfaceC1392wb f6931F;

    /* renamed from: G, reason: collision with root package name */
    public final boolean f6932G;

    /* renamed from: k, reason: collision with root package name */
    public final c f6933k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC0005a f6934l;

    /* renamed from: m, reason: collision with root package name */
    public final D1.j f6935m;

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0306Ie f6936n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC0682g9 f6937o;

    /* renamed from: p, reason: collision with root package name */
    public final String f6938p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f6939q;

    /* renamed from: r, reason: collision with root package name */
    public final String f6940r;

    /* renamed from: s, reason: collision with root package name */
    public final D1.a f6941s;

    /* renamed from: t, reason: collision with root package name */
    public final int f6942t;

    /* renamed from: u, reason: collision with root package name */
    public final int f6943u;

    /* renamed from: v, reason: collision with root package name */
    public final String f6944v;

    /* renamed from: w, reason: collision with root package name */
    public final E1.a f6945w;

    /* renamed from: x, reason: collision with root package name */
    public final String f6946x;

    /* renamed from: y, reason: collision with root package name */
    public final i f6947y;

    /* renamed from: z, reason: collision with root package name */
    public final InterfaceC0638f9 f6948z;

    public AdOverlayInfoParcel(InterfaceC0005a interfaceC0005a, D1.j jVar, D1.a aVar, C0354Qe c0354Qe, boolean z5, int i6, E1.a aVar2, Ri ri, Vm vm) {
        this.f6933k = null;
        this.f6934l = interfaceC0005a;
        this.f6935m = jVar;
        this.f6936n = c0354Qe;
        this.f6948z = null;
        this.f6937o = null;
        this.f6938p = null;
        this.f6939q = z5;
        this.f6940r = null;
        this.f6941s = aVar;
        this.f6942t = i6;
        this.f6943u = 2;
        this.f6944v = null;
        this.f6945w = aVar2;
        this.f6946x = null;
        this.f6947y = null;
        this.f6926A = null;
        this.f6927B = null;
        this.f6928C = null;
        this.f6929D = null;
        this.f6930E = ri;
        this.f6931F = vm;
        this.f6932G = false;
    }

    public static AdOverlayInfoParcel b(Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            return (AdOverlayInfoParcel) bundleExtra.getParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.V(parcel, 2, this.f6933k, i6);
        android.support.v4.media.session.i.U(parcel, 3, new b(this.f6934l));
        android.support.v4.media.session.i.U(parcel, 4, new b(this.f6935m));
        android.support.v4.media.session.i.U(parcel, 5, new b(this.f6936n));
        android.support.v4.media.session.i.U(parcel, 6, new b(this.f6937o));
        android.support.v4.media.session.i.W(parcel, 7, this.f6938p);
        android.support.v4.media.session.i.f0(parcel, 8, 4);
        parcel.writeInt(this.f6939q ? 1 : 0);
        android.support.v4.media.session.i.W(parcel, 9, this.f6940r);
        android.support.v4.media.session.i.U(parcel, 10, new b(this.f6941s));
        android.support.v4.media.session.i.f0(parcel, 11, 4);
        parcel.writeInt(this.f6942t);
        android.support.v4.media.session.i.f0(parcel, 12, 4);
        parcel.writeInt(this.f6943u);
        android.support.v4.media.session.i.W(parcel, 13, this.f6944v);
        android.support.v4.media.session.i.V(parcel, 14, this.f6945w, i6);
        android.support.v4.media.session.i.W(parcel, 16, this.f6946x);
        android.support.v4.media.session.i.V(parcel, 17, this.f6947y, i6);
        android.support.v4.media.session.i.U(parcel, 18, new b(this.f6948z));
        android.support.v4.media.session.i.W(parcel, 19, this.f6926A);
        android.support.v4.media.session.i.W(parcel, 24, this.f6927B);
        android.support.v4.media.session.i.W(parcel, 25, this.f6928C);
        android.support.v4.media.session.i.U(parcel, 26, new b(this.f6929D));
        android.support.v4.media.session.i.U(parcel, 27, new b(this.f6930E));
        android.support.v4.media.session.i.U(parcel, 28, new b(this.f6931F));
        android.support.v4.media.session.i.f0(parcel, 29, 4);
        parcel.writeInt(this.f6932G ? 1 : 0);
        android.support.v4.media.session.i.d0(parcel, b02);
    }

    public AdOverlayInfoParcel(InterfaceC0005a interfaceC0005a, C0318Ke c0318Ke, InterfaceC0638f9 interfaceC0638f9, InterfaceC0682g9 interfaceC0682g9, D1.a aVar, C0354Qe c0354Qe, boolean z5, int i6, String str, E1.a aVar2, Ri ri, Vm vm, boolean z6) {
        this.f6933k = null;
        this.f6934l = interfaceC0005a;
        this.f6935m = c0318Ke;
        this.f6936n = c0354Qe;
        this.f6948z = interfaceC0638f9;
        this.f6937o = interfaceC0682g9;
        this.f6938p = null;
        this.f6939q = z5;
        this.f6940r = null;
        this.f6941s = aVar;
        this.f6942t = i6;
        this.f6943u = 3;
        this.f6944v = str;
        this.f6945w = aVar2;
        this.f6946x = null;
        this.f6947y = null;
        this.f6926A = null;
        this.f6927B = null;
        this.f6928C = null;
        this.f6929D = null;
        this.f6930E = ri;
        this.f6931F = vm;
        this.f6932G = z6;
    }

    public AdOverlayInfoParcel(InterfaceC0005a interfaceC0005a, C0318Ke c0318Ke, InterfaceC0638f9 interfaceC0638f9, InterfaceC0682g9 interfaceC0682g9, D1.a aVar, C0354Qe c0354Qe, boolean z5, int i6, String str, String str2, E1.a aVar2, Ri ri, Vm vm) {
        this.f6933k = null;
        this.f6934l = interfaceC0005a;
        this.f6935m = c0318Ke;
        this.f6936n = c0354Qe;
        this.f6948z = interfaceC0638f9;
        this.f6937o = interfaceC0682g9;
        this.f6938p = str2;
        this.f6939q = z5;
        this.f6940r = str;
        this.f6941s = aVar;
        this.f6942t = i6;
        this.f6943u = 3;
        this.f6944v = null;
        this.f6945w = aVar2;
        this.f6946x = null;
        this.f6947y = null;
        this.f6926A = null;
        this.f6927B = null;
        this.f6928C = null;
        this.f6929D = null;
        this.f6930E = ri;
        this.f6931F = vm;
        this.f6932G = false;
    }

    public AdOverlayInfoParcel(c cVar, InterfaceC0005a interfaceC0005a, D1.j jVar, D1.a aVar, E1.a aVar2, C0354Qe c0354Qe, Ri ri) {
        this.f6933k = cVar;
        this.f6934l = interfaceC0005a;
        this.f6935m = jVar;
        this.f6936n = c0354Qe;
        this.f6948z = null;
        this.f6937o = null;
        this.f6938p = null;
        this.f6939q = false;
        this.f6940r = null;
        this.f6941s = aVar;
        this.f6942t = -1;
        this.f6943u = 4;
        this.f6944v = null;
        this.f6945w = aVar2;
        this.f6946x = null;
        this.f6947y = null;
        this.f6926A = null;
        this.f6927B = null;
        this.f6928C = null;
        this.f6929D = null;
        this.f6930E = ri;
        this.f6931F = null;
        this.f6932G = false;
    }

    public AdOverlayInfoParcel(c cVar, IBinder iBinder, IBinder iBinder2, IBinder iBinder3, IBinder iBinder4, String str, boolean z5, String str2, IBinder iBinder5, int i6, int i7, String str3, E1.a aVar, String str4, i iVar, IBinder iBinder6, String str5, String str6, String str7, IBinder iBinder7, IBinder iBinder8, IBinder iBinder9, boolean z6) {
        this.f6933k = cVar;
        this.f6934l = (InterfaceC0005a) b.U2(b.A2(iBinder));
        this.f6935m = (D1.j) b.U2(b.A2(iBinder2));
        this.f6936n = (InterfaceC0306Ie) b.U2(b.A2(iBinder3));
        this.f6948z = (InterfaceC0638f9) b.U2(b.A2(iBinder6));
        this.f6937o = (InterfaceC0682g9) b.U2(b.A2(iBinder4));
        this.f6938p = str;
        this.f6939q = z5;
        this.f6940r = str2;
        this.f6941s = (D1.a) b.U2(b.A2(iBinder5));
        this.f6942t = i6;
        this.f6943u = i7;
        this.f6944v = str3;
        this.f6945w = aVar;
        this.f6946x = str4;
        this.f6947y = iVar;
        this.f6926A = str5;
        this.f6927B = str6;
        this.f6928C = str7;
        this.f6929D = (Lh) b.U2(b.A2(iBinder7));
        this.f6930E = (Ri) b.U2(b.A2(iBinder8));
        this.f6931F = (InterfaceC1392wb) b.U2(b.A2(iBinder9));
        this.f6932G = z6;
    }

    public AdOverlayInfoParcel(C0354Qe c0354Qe, E1.a aVar, String str, String str2, InterfaceC1392wb interfaceC1392wb) {
        this.f6933k = null;
        this.f6934l = null;
        this.f6935m = null;
        this.f6936n = c0354Qe;
        this.f6948z = null;
        this.f6937o = null;
        this.f6938p = null;
        this.f6939q = false;
        this.f6940r = null;
        this.f6941s = null;
        this.f6942t = 14;
        this.f6943u = 5;
        this.f6944v = null;
        this.f6945w = aVar;
        this.f6946x = null;
        this.f6947y = null;
        this.f6926A = str;
        this.f6927B = str2;
        this.f6928C = null;
        this.f6929D = null;
        this.f6930E = null;
        this.f6931F = interfaceC1392wb;
        this.f6932G = false;
    }

    public AdOverlayInfoParcel(C0699gj c0699gj, InterfaceC0306Ie interfaceC0306Ie, int i6, E1.a aVar, String str, i iVar, String str2, String str3, String str4, Lh lh, Vm vm) {
        this.f6933k = null;
        this.f6934l = null;
        this.f6935m = c0699gj;
        this.f6936n = interfaceC0306Ie;
        this.f6948z = null;
        this.f6937o = null;
        this.f6939q = false;
        if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.f14411A0)).booleanValue()) {
            this.f6938p = null;
            this.f6940r = null;
        } else {
            this.f6938p = str2;
            this.f6940r = str3;
        }
        this.f6941s = null;
        this.f6942t = i6;
        this.f6943u = 1;
        this.f6944v = null;
        this.f6945w = aVar;
        this.f6946x = str;
        this.f6947y = iVar;
        this.f6926A = null;
        this.f6927B = null;
        this.f6928C = str4;
        this.f6929D = lh;
        this.f6930E = null;
        this.f6931F = vm;
        this.f6932G = false;
    }

    public AdOverlayInfoParcel(Ql ql, C0354Qe c0354Qe, E1.a aVar) {
        this.f6935m = ql;
        this.f6936n = c0354Qe;
        this.f6942t = 1;
        this.f6945w = aVar;
        this.f6933k = null;
        this.f6934l = null;
        this.f6948z = null;
        this.f6937o = null;
        this.f6938p = null;
        this.f6939q = false;
        this.f6940r = null;
        this.f6941s = null;
        this.f6943u = 1;
        this.f6944v = null;
        this.f6946x = null;
        this.f6947y = null;
        this.f6926A = null;
        this.f6927B = null;
        this.f6928C = null;
        this.f6929D = null;
        this.f6930E = null;
        this.f6931F = null;
        this.f6932G = false;
    }
}
