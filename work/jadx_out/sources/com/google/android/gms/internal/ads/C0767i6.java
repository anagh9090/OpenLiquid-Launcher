package com.google.android.gms.internal.ads;

import W1.InterfaceC0137b;
import W1.InterfaceC0138c;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* renamed from: com.google.android.gms.internal.ads.i6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0767i6 extends A1.b {

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ int f12458y = 1;

    public /* synthetic */ C0767i6(int i6, InterfaceC0137b interfaceC0137b, InterfaceC0138c interfaceC0138c, Context context, Looper looper) {
        super(i6, interfaceC0137b, interfaceC0138c, context, looper);
    }

    public boolean C() {
        T1.d[] g = g();
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14446G1)).booleanValue() && a2.b.c(g, u1.p.f24284a)) {
            return true;
        }
        return false;
    }

    @Override // W1.AbstractC0140e
    public final IInterface p(IBinder iBinder) {
        switch (this.f12458y) {
            case 0:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.cache.ICacheService");
                if (queryLocalInterface instanceof C0853k6) {
                    return (C0853k6) queryLocalInterface;
                }
                return new AbstractC1379w5(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService", 0);
            case 1:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
                if (queryLocalInterface2 instanceof B9) {
                    return (B9) queryLocalInterface2;
                }
                return new AbstractC1379w5(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService", 0);
            default:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface3 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdRequestService");
                if (queryLocalInterface3 instanceof InterfaceC0474bc) {
                    return (InterfaceC0474bc) queryLocalInterface3;
                }
                return new AbstractC1379w5(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService", 0);
        }
    }

    @Override // W1.AbstractC0140e
    public T1.d[] r() {
        switch (this.f12458y) {
            case 0:
                return u1.p.f24285b;
            default:
                return super.r();
        }
    }

    @Override // W1.AbstractC0140e
    public final String v() {
        switch (this.f12458y) {
            case 0:
                return "com.google.android.gms.ads.internal.cache.ICacheService";
            case 1:
                return "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService";
            default:
                return "com.google.android.gms.ads.internal.request.IAdRequestService";
        }
    }

    @Override // W1.AbstractC0140e
    public final String w() {
        switch (this.f12458y) {
            case 0:
                return "com.google.android.gms.ads.service.CACHE";
            case 1:
                return "com.google.android.gms.ads.service.HTTP";
            default:
                return "com.google.android.gms.ads.service.START";
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0767i6(Context context, Looper looper, InterfaceC0137b interfaceC0137b, InterfaceC0138c interfaceC0138c) {
        super(123, interfaceC0137b, interfaceC0138c, r0 == null ? context : r0, looper);
        int i6 = AbstractC1173rc.f13958a;
        Context applicationContext = context.getApplicationContext();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0767i6(Context context, Looper looper, AbstractC0702gm abstractC0702gm, AbstractC0702gm abstractC0702gm2) {
        super(8, abstractC0702gm, abstractC0702gm2, r0 == null ? context : r0, looper);
        int i6 = AbstractC1173rc.f13958a;
        Context applicationContext = context.getApplicationContext();
    }
}
