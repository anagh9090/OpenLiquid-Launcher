package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.o8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1031o8 extends AbstractBinderC1423x5 implements InterfaceC1470y8 {

    /* renamed from: k, reason: collision with root package name */
    public final Drawable f13343k;

    /* renamed from: l, reason: collision with root package name */
    public final Uri f13344l;

    /* renamed from: m, reason: collision with root package name */
    public final double f13345m;

    /* renamed from: n, reason: collision with root package name */
    public final int f13346n;

    /* renamed from: o, reason: collision with root package name */
    public final int f13347o;

    public BinderC1031o8(Drawable drawable, Uri uri, double d6, int i6, int i7) {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        this.f13343k = drawable;
        this.f13344l = uri;
        this.f13345m = d6;
        this.f13346n = i6;
        this.f13347o = i7;
    }

    public static InterfaceC1470y8 G3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        if (queryLocalInterface instanceof InterfaceC1470y8) {
            return (InterfaceC1470y8) queryLocalInterface;
        }
        return new C1426x8(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 != 5) {
                            return false;
                        }
                        parcel2.writeNoException();
                        parcel2.writeInt(this.f13347o);
                        return true;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(this.f13346n);
                    return true;
                }
                parcel2.writeNoException();
                parcel2.writeDouble(this.f13345m);
                return true;
            }
            parcel2.writeNoException();
            AbstractC1467y5.d(parcel2, this.f13344l);
            return true;
        }
        InterfaceC1722a c6 = c();
        parcel2.writeNoException();
        AbstractC1467y5.e(parcel2, c6);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1470y8
    public final Uri a() {
        return this.f13344l;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1470y8
    public final InterfaceC1722a c() {
        return new d2.b(this.f13343k);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1470y8
    public final double e() {
        return this.f13345m;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1470y8
    public final int f() {
        return this.f13347o;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1470y8
    public final int j() {
        return this.f13346n;
    }
}
