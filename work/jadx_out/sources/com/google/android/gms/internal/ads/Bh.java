package com.google.android.gms.internal.ads;

import B1.C0038q0;
import B1.InterfaceC0039r0;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class Bh extends AbstractBinderC1423x5 implements InterfaceC0039r0 {

    /* renamed from: k, reason: collision with root package name */
    public final String f7342k;

    /* renamed from: l, reason: collision with root package name */
    public final String f7343l;

    /* renamed from: m, reason: collision with root package name */
    public final String f7344m;

    /* renamed from: n, reason: collision with root package name */
    public final String f7345n;

    /* renamed from: o, reason: collision with root package name */
    public final List f7346o;

    /* renamed from: p, reason: collision with root package name */
    public final long f7347p;

    /* renamed from: q, reason: collision with root package name */
    public final String f7348q;

    /* renamed from: r, reason: collision with root package name */
    public final C0833jn f7349r;

    /* renamed from: s, reason: collision with root package name */
    public final Bundle f7350s;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) != false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bh(C1539zq c1539zq, String str, C0833jn c0833jn, Bq bq, String str2) {
        super("com.google.android.gms.ads.internal.client.IResponseInfo");
        String str3;
        String str4;
        String str5;
        String str6 = null;
        if (c1539zq == null) {
            str3 = null;
        } else {
            str3 = c1539zq.f15946b0;
        }
        this.f7343l = str3;
        this.f7344m = str2;
        if (bq == null) {
            str4 = null;
        } else {
            str4 = bq.f7398b;
        }
        this.f7345n = str4;
        if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
            try {
                str6 = c1539zq.f15982v.getString("class_name");
            } catch (JSONException unused) {
            }
        }
        this.f7342k = str6 != null ? str6 : str;
        this.f7346o = c0833jn.f12706a;
        this.f7349r = c0833jn;
        A1.r.f67A.f75j.getClass();
        this.f7347p = System.currentTimeMillis() / 1000;
        C1161r7 c1161r7 = AbstractC1293u7.f6;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && bq != null) {
            this.f7350s = bq.f7405k;
        } else {
            this.f7350s = new Bundle();
        }
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.p8)).booleanValue() && bq != null) {
            str5 = bq.f7403i;
        }
        str5 = "";
        this.f7348q = str5;
    }

    public static InterfaceC0039r0 G3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
        if (queryLocalInterface instanceof InterfaceC0039r0) {
            return (InterfaceC0039r0) queryLocalInterface;
        }
        return new C0038q0(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 1:
                parcel2.writeNoException();
                parcel2.writeString(this.f7342k);
                return true;
            case 2:
                parcel2.writeNoException();
                parcel2.writeString(this.f7343l);
                return true;
            case 3:
                parcel2.writeNoException();
                parcel2.writeTypedList(this.f7346o);
                return true;
            case 4:
                B1.a1 c6 = c();
                parcel2.writeNoException();
                AbstractC1467y5.d(parcel2, c6);
                return true;
            case 5:
                parcel2.writeNoException();
                AbstractC1467y5.d(parcel2, this.f7350s);
                return true;
            case 6:
                parcel2.writeNoException();
                parcel2.writeString(this.f7344m);
                return true;
            default:
                return false;
        }
    }

    @Override // B1.InterfaceC0039r0
    public final Bundle a() {
        return this.f7350s;
    }

    @Override // B1.InterfaceC0039r0
    public final B1.a1 c() {
        C0833jn c0833jn = this.f7349r;
        if (c0833jn != null) {
            return c0833jn.f12710f;
        }
        return null;
    }

    @Override // B1.InterfaceC0039r0
    public final String d() {
        return this.f7343l;
    }

    @Override // B1.InterfaceC0039r0
    public final String g() {
        return this.f7344m;
    }

    @Override // B1.InterfaceC0039r0
    public final String h() {
        return this.f7342k;
    }

    @Override // B1.InterfaceC0039r0
    public final List i() {
        return this.f7346o;
    }
}
