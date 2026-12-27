package j2;

import A1.p;
import V1.o;
import W1.AbstractC0144i;
import W1.w;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import java.util.HashMap;
import m2.AbstractC1950b;
import m2.l;
import q3.C2030b;

/* loaded from: classes.dex */
public final class h extends AbstractC0144i {

    /* renamed from: A, reason: collision with root package name */
    public final C2030b f21875A;

    /* renamed from: z, reason: collision with root package name */
    public final String f21876z;

    /* JADX WARN: Type inference failed for: r9v3, types: [q3.b, java.lang.Object] */
    public h(Context context, Looper looper, o oVar, o oVar2, p pVar) {
        super(context, looper, 23, pVar, oVar, oVar2);
        androidx.media.j jVar = new androidx.media.j(11, this);
        this.f21876z = "locationServices";
        ?? obj = new Object();
        obj.f23488l = new HashMap();
        obj.f23489m = new HashMap();
        obj.f23490n = new HashMap();
        obj.f23487k = jVar;
        this.f21875A = obj;
    }

    public final void C(V1.g gVar, m2.i iVar) {
        IInterface abstractC1379w5;
        IInterface bVar;
        IBinder asBinder;
        C2030b c2030b = this.f21875A;
        ((h) ((androidx.media.j) c2030b.f23487k).f6352l).o();
        w.f(gVar, "Invalid null listener key");
        synchronized (((HashMap) c2030b.f23490n)) {
            try {
                f fVar = (f) ((HashMap) c2030b.f23490n).remove(gVar);
                if (fVar != null) {
                    fVar.f();
                    e s4 = ((androidx.media.j) c2030b.f23487k).s();
                    int i6 = f.f21872m;
                    IInterface queryLocalInterface = fVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                    if (queryLocalInterface instanceof l) {
                        abstractC1379w5 = (l) queryLocalInterface;
                    } else {
                        abstractC1379w5 = new AbstractC1379w5(fVar, "com.google.android.gms.location.ILocationCallback", 3);
                    }
                    IInterface queryLocalInterface2 = iVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                    if (queryLocalInterface2 instanceof d) {
                        bVar = (d) queryLocalInterface2;
                    } else {
                        bVar = new b(iVar);
                    }
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(s4.f15111m);
                    int i7 = j.f21889a;
                    obtain.writeInt(1);
                    int b02 = android.support.v4.media.session.i.b0(obtain, 20293);
                    android.support.v4.media.session.i.f0(obtain, 1, 4);
                    obtain.writeInt(2);
                    IBinder iBinder = null;
                    if (abstractC1379w5 == null) {
                        asBinder = null;
                    } else {
                        asBinder = abstractC1379w5.asBinder();
                    }
                    android.support.v4.media.session.i.U(obtain, 5, asBinder);
                    if (bVar != null) {
                        iBinder = bVar.asBinder();
                    }
                    android.support.v4.media.session.i.U(obtain, 6, iBinder);
                    android.support.v4.media.session.i.d0(obtain, b02);
                    s4.U2(obtain, 59);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // W1.AbstractC0140e, U1.c
    public final int e() {
        return 11717000;
    }

    @Override // W1.AbstractC0140e, U1.c
    public final void k() {
        synchronized (this.f21875A) {
            if (a()) {
                try {
                    this.f21875A.y();
                    this.f21875A.getClass();
                } catch (Exception unused) {
                }
            }
            super.k();
        }
    }

    @Override // W1.AbstractC0140e
    public final IInterface p(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        if (queryLocalInterface instanceof e) {
            return (e) queryLocalInterface;
        }
        return new AbstractC1379w5(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", 3);
    }

    @Override // W1.AbstractC0140e
    public final T1.d[] r() {
        return AbstractC1950b.f22672d;
    }

    @Override // W1.AbstractC0140e
    public final Bundle s() {
        Bundle bundle = new Bundle();
        bundle.putString("client_name", this.f21876z);
        return bundle;
    }

    @Override // W1.AbstractC0140e
    public final String v() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // W1.AbstractC0140e
    public final String w() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // W1.AbstractC0140e
    public final boolean y() {
        return true;
    }
}
