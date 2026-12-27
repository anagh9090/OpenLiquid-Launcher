package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.AdActivity;
import com.google.android.gms.internal.ads.AbstractBinderC0255Bb;
import com.google.android.gms.internal.ads.AbstractBinderC0276Eb;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.C0248Ab;
import com.google.android.gms.internal.ads.C0269Db;
import com.google.android.gms.internal.ads.C0363Sb;
import com.google.android.gms.internal.ads.InterfaceC0262Cb;
import com.google.android.gms.internal.ads.InterfaceC0283Fb;
import com.google.android.gms.internal.ads.InterfaceC0369Tb;

/* renamed from: B1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0007b extends AbstractC0033o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdActivity f390b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0031n f391c;

    public C0007b(C0031n c0031n, AdActivity adActivity) {
        this.f390b = adActivity;
        this.f391c = c0031n;
    }

    @Override // B1.AbstractC0033o
    public final /* bridge */ /* synthetic */ Object a() {
        C0031n.H(this.f390b, "ad_overlay");
        return null;
    }

    @Override // B1.AbstractC0033o
    public final Object b(Q q5) {
        return q5.Y(new d2.b(this.f390b));
    }

    @Override // B1.AbstractC0033o
    public final Object c() {
        IInterface c0269Db;
        Object c0248Ab;
        AdActivity adActivity = this.f390b;
        AbstractC1293u7.a(adActivity);
        boolean booleanValue = ((Boolean) r.f441d.f444c.a(AbstractC1293u7.K9)).booleanValue();
        C0031n c0031n = this.f391c;
        if (booleanValue) {
            try {
                d2.b bVar = new d2.b(adActivity);
                try {
                    IBinder b2 = E1.k.b(adActivity).b("com.google.android.gms.ads.ChimeraAdOverlayCreatorImpl");
                    int i6 = AbstractBinderC0276Eb.f7896k;
                    if (b2 == null) {
                        c0269Db = null;
                    } else {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
                        if (queryLocalInterface instanceof InterfaceC0283Fb) {
                            c0269Db = (InterfaceC0283Fb) queryLocalInterface;
                        } else {
                            c0269Db = new C0269Db(b2);
                        }
                    }
                    C0269Db c0269Db2 = (C0269Db) c0269Db;
                    Parcel Q5 = c0269Db2.Q();
                    AbstractC1467y5.e(Q5, bVar);
                    Parcel f0 = c0269Db2.f0(Q5, 1);
                    IBinder readStrongBinder = f0.readStrongBinder();
                    f0.recycle();
                    int i7 = AbstractBinderC0255Bb.f7308k;
                    if (readStrongBinder == null) {
                        return null;
                    }
                    IInterface queryLocalInterface2 = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
                    if (queryLocalInterface2 instanceof InterfaceC0262Cb) {
                        return (InterfaceC0262Cb) queryLocalInterface2;
                    }
                    return new C0248Ab(readStrongBinder);
                } catch (Exception e) {
                    throw new Exception(e);
                }
            } catch (E1.l | RemoteException | NullPointerException e4) {
                InterfaceC0369Tb b6 = C0363Sb.b(adActivity.getApplicationContext());
                c0031n.getClass();
                b6.c("ClientApiBroker.createAdOverlay", e4);
                return null;
            }
        }
        I0 i02 = (I0) c0031n.f433p;
        try {
            d2.b bVar2 = new d2.b(adActivity);
            C0269Db c0269Db3 = (C0269Db) ((InterfaceC0283Fb) i02.f(adActivity));
            Parcel Q6 = c0269Db3.Q();
            AbstractC1467y5.e(Q6, bVar2);
            Parcel f02 = c0269Db3.f0(Q6, 1);
            IBinder readStrongBinder2 = f02.readStrongBinder();
            f02.recycle();
            if (readStrongBinder2 == null) {
                return null;
            }
            IInterface queryLocalInterface3 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
            if (queryLocalInterface3 instanceof InterfaceC0262Cb) {
                c0248Ab = (InterfaceC0262Cb) queryLocalInterface3;
            } else {
                c0248Ab = new C0248Ab(readStrongBinder2);
            }
            return c0248Ab;
        } catch (RemoteException unused) {
            E1.k.j(5);
            return null;
        } catch (d2.c unused2) {
            E1.k.j(5);
            return null;
        }
    }
}
