package B1;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.C0363Sb;
import com.google.android.gms.internal.ads.InterfaceC0369Tb;

/* renamed from: B1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0025k extends AbstractC0033o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f420b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0031n f421c;

    public C0025k(C0031n c0031n, Context context) {
        this.f420b = context;
        this.f421c = c0031n;
    }

    @Override // B1.AbstractC0033o
    public final Object a() {
        C0031n.H(this.f420b, "mobile_ads_settings");
        return new Z();
    }

    @Override // B1.AbstractC0033o
    public final Object b(Q q5) {
        return q5.X(new d2.b(this.f420b), 242402000);
    }

    @Override // B1.AbstractC0033o
    public final Object c() {
        C0008b0 c0008b0;
        Object y5;
        Context context = this.f420b;
        AbstractC1293u7.a(context);
        boolean booleanValue = ((Boolean) r.f441d.f444c.a(AbstractC1293u7.K9)).booleanValue();
        C0031n c0031n = this.f421c;
        if (booleanValue) {
            try {
                d2.b bVar = new d2.b(context);
                try {
                    IBinder b2 = E1.k.b(context).b("com.google.android.gms.ads.ChimeraMobileAdsSettingManagerCreatorImpl");
                    if (b2 == null) {
                        c0008b0 = null;
                    } else {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
                        if (queryLocalInterface instanceof C0008b0) {
                            c0008b0 = (C0008b0) queryLocalInterface;
                        } else {
                            c0008b0 = new C0008b0(b2);
                        }
                    }
                    Parcel Q5 = c0008b0.Q();
                    AbstractC1467y5.e(Q5, bVar);
                    Q5.writeInt(242402000);
                    Parcel f0 = c0008b0.f0(Q5, 1);
                    IBinder readStrongBinder = f0.readStrongBinder();
                    f0.recycle();
                    if (readStrongBinder == null) {
                        return null;
                    }
                    IInterface queryLocalInterface2 = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
                    if (queryLocalInterface2 instanceof InterfaceC0006a0) {
                        return (InterfaceC0006a0) queryLocalInterface2;
                    }
                    return new Y(readStrongBinder);
                } catch (Exception e) {
                    throw new Exception(e);
                }
            } catch (E1.l e4) {
                e = e4;
                InterfaceC0369Tb b6 = C0363Sb.b(context);
                c0031n.getClass();
                b6.c("ClientApiBroker.getMobileAdsSettingsManager", e);
                return null;
            } catch (RemoteException e6) {
                e = e6;
                InterfaceC0369Tb b62 = C0363Sb.b(context);
                c0031n.getClass();
                b62.c("ClientApiBroker.getMobileAdsSettingsManager", e);
                return null;
            } catch (NullPointerException e7) {
                e = e7;
                InterfaceC0369Tb b622 = C0363Sb.b(context);
                c0031n.getClass();
                b622.c("ClientApiBroker.getMobileAdsSettingsManager", e);
                return null;
            }
        }
        I0 i02 = (I0) c0031n.f431n;
        try {
            d2.b bVar2 = new d2.b(context);
            C0008b0 c0008b02 = (C0008b0) i02.f(context);
            Parcel Q6 = c0008b02.Q();
            AbstractC1467y5.e(Q6, bVar2);
            Q6.writeInt(242402000);
            Parcel f02 = c0008b02.f0(Q6, 1);
            IBinder readStrongBinder2 = f02.readStrongBinder();
            f02.recycle();
            if (readStrongBinder2 == null) {
                return null;
            }
            IInterface queryLocalInterface3 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            if (queryLocalInterface3 instanceof InterfaceC0006a0) {
                y5 = (InterfaceC0006a0) queryLocalInterface3;
            } else {
                y5 = new Y(readStrongBinder2);
            }
            return y5;
        } catch (RemoteException | d2.c unused) {
            E1.k.j(5);
            return null;
        }
    }
}
