package B1;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.C0363Sb;
import com.google.android.gms.internal.ads.InterfaceC0369Tb;

/* renamed from: B1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0023j extends AbstractC0033o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f417b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f418c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BinderC1479ya f419d;
    public final /* synthetic */ C0031n e;

    public C0023j(C0031n c0031n, Context context, String str, BinderC1479ya binderC1479ya) {
        this.f417b = context;
        this.f418c = str;
        this.f419d = binderC1479ya;
        this.e = c0031n;
    }

    @Override // B1.AbstractC0033o
    public final Object a() {
        C0031n.H(this.f417b, "native_ad");
        return new E();
    }

    @Override // B1.AbstractC0033o
    public final Object b(Q q5) {
        return q5.a2(new d2.b(this.f417b), this.f418c, this.f419d, 242402000);
    }

    @Override // B1.AbstractC0033o
    public final Object c() {
        G g;
        Object d6;
        Context context = this.f417b;
        AbstractC1293u7.a(context);
        boolean booleanValue = ((Boolean) r.f441d.f444c.a(AbstractC1293u7.K9)).booleanValue();
        BinderC1479ya binderC1479ya = this.f419d;
        String str = this.f418c;
        C0031n c0031n = this.e;
        if (booleanValue) {
            try {
                d2.b bVar = new d2.b(context);
                try {
                    IBinder b2 = E1.k.b(context).b("com.google.android.gms.ads.ChimeraAdLoaderBuilderCreatorImpl");
                    if (b2 == null) {
                        g = null;
                    } else {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
                        if (queryLocalInterface instanceof G) {
                            g = (G) queryLocalInterface;
                        } else {
                            g = new G(b2);
                        }
                    }
                    Parcel Q5 = g.Q();
                    AbstractC1467y5.e(Q5, bVar);
                    Q5.writeString(str);
                    AbstractC1467y5.e(Q5, binderC1479ya);
                    Q5.writeInt(242402000);
                    Parcel f0 = g.f0(Q5, 1);
                    IBinder readStrongBinder = f0.readStrongBinder();
                    f0.recycle();
                    if (readStrongBinder == null) {
                        return null;
                    }
                    IInterface queryLocalInterface2 = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
                    if (queryLocalInterface2 instanceof F) {
                        return (F) queryLocalInterface2;
                    }
                    return new D(readStrongBinder);
                } catch (Exception e) {
                    throw new Exception(e);
                }
            } catch (E1.l e4) {
                e = e4;
                InterfaceC0369Tb b6 = C0363Sb.b(context);
                c0031n.getClass();
                b6.c("ClientApiBroker.createAdLoaderBuilder", e);
                return null;
            } catch (RemoteException e6) {
                e = e6;
                InterfaceC0369Tb b62 = C0363Sb.b(context);
                c0031n.getClass();
                b62.c("ClientApiBroker.createAdLoaderBuilder", e);
                return null;
            } catch (NullPointerException e7) {
                e = e7;
                InterfaceC0369Tb b622 = C0363Sb.b(context);
                c0031n.getClass();
                b622.c("ClientApiBroker.createAdLoaderBuilder", e);
                return null;
            }
        }
        I0 i02 = (I0) c0031n.f430m;
        try {
            d2.b bVar2 = new d2.b(context);
            G g5 = (G) i02.f(context);
            Parcel Q6 = g5.Q();
            AbstractC1467y5.e(Q6, bVar2);
            Q6.writeString(str);
            AbstractC1467y5.e(Q6, binderC1479ya);
            Q6.writeInt(242402000);
            Parcel f02 = g5.f0(Q6, 1);
            IBinder readStrongBinder2 = f02.readStrongBinder();
            f02.recycle();
            if (readStrongBinder2 == null) {
                return null;
            }
            IInterface queryLocalInterface3 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            if (queryLocalInterface3 instanceof F) {
                d6 = (F) queryLocalInterface3;
            } else {
                d6 = new D(readStrongBinder2);
            }
            return d6;
        } catch (RemoteException | d2.c unused) {
            E1.k.j(5);
            return null;
        }
    }
}
