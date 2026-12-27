package B1;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.widget.FrameLayout;
import com.google.android.gms.internal.ads.A8;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.B8;
import com.google.android.gms.internal.ads.C0363Sb;
import com.google.android.gms.internal.ads.C8;
import com.google.android.gms.internal.ads.D8;
import com.google.android.gms.internal.ads.E8;
import com.google.android.gms.internal.ads.F8;
import com.google.android.gms.internal.ads.InterfaceC0369Tb;

/* renamed from: B1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0027l extends AbstractC0033o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J1.e f422b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f423c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f424d;
    public final /* synthetic */ C0031n e;

    public C0027l(C0031n c0031n, J1.e eVar, FrameLayout frameLayout, Context context) {
        this.f422b = eVar;
        this.f423c = frameLayout;
        this.f424d = context;
        this.e = c0031n;
    }

    @Override // B1.AbstractC0033o
    public final Object a() {
        C0031n.H(this.f424d, "native_ad_view_delegate");
        return new B8();
    }

    @Override // B1.AbstractC0033o
    public final Object b(Q q5) {
        return q5.E3(new d2.b(this.f422b), new d2.b(this.f423c));
    }

    @Override // B1.AbstractC0033o
    public final Object c() {
        IInterface d8;
        Object a8;
        Context context = this.f424d;
        AbstractC1293u7.a(context);
        boolean booleanValue = ((Boolean) r.f441d.f444c.a(AbstractC1293u7.K9)).booleanValue();
        FrameLayout frameLayout = this.f423c;
        J1.e eVar = this.f422b;
        C0031n c0031n = this.e;
        if (booleanValue) {
            try {
                d2.b bVar = new d2.b(context);
                d2.b bVar2 = new d2.b(eVar);
                d2.b bVar3 = new d2.b(frameLayout);
                try {
                    IBinder b2 = E1.k.b(context).b("com.google.android.gms.ads.ChimeraNativeAdViewDelegateCreatorImpl");
                    int i6 = E8.f7880k;
                    if (b2 == null) {
                        d8 = null;
                    } else {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
                        if (queryLocalInterface instanceof F8) {
                            d8 = (F8) queryLocalInterface;
                        } else {
                            d8 = new D8(b2);
                        }
                    }
                    D8 d82 = (D8) d8;
                    Parcel Q5 = d82.Q();
                    AbstractC1467y5.e(Q5, bVar);
                    AbstractC1467y5.e(Q5, bVar2);
                    AbstractC1467y5.e(Q5, bVar3);
                    Q5.writeInt(242402000);
                    Parcel f0 = d82.f0(Q5, 1);
                    IBinder readStrongBinder = f0.readStrongBinder();
                    f0.recycle();
                    int i7 = B8.f7294k;
                    if (readStrongBinder == null) {
                        return null;
                    }
                    IInterface queryLocalInterface2 = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
                    if (queryLocalInterface2 instanceof C8) {
                        return (C8) queryLocalInterface2;
                    }
                    return new A8(readStrongBinder);
                } catch (Exception e) {
                    throw new Exception(e);
                }
            } catch (E1.l | RemoteException | NullPointerException e4) {
                InterfaceC0369Tb b6 = C0363Sb.b(context);
                c0031n.getClass();
                b6.c("ClientApiBroker.createNativeAdViewDelegate", e4);
                return null;
            }
        }
        I0 i02 = (I0) c0031n.f432o;
        try {
            d2.b bVar4 = new d2.b(context);
            d2.b bVar5 = new d2.b(eVar);
            d2.b bVar6 = new d2.b(frameLayout);
            D8 d83 = (D8) ((F8) i02.f(context));
            Parcel Q6 = d83.Q();
            AbstractC1467y5.e(Q6, bVar4);
            AbstractC1467y5.e(Q6, bVar5);
            AbstractC1467y5.e(Q6, bVar6);
            Q6.writeInt(242402000);
            Parcel f02 = d83.f0(Q6, 1);
            IBinder readStrongBinder2 = f02.readStrongBinder();
            f02.recycle();
            if (readStrongBinder2 == null) {
                return null;
            }
            IInterface queryLocalInterface3 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
            if (queryLocalInterface3 instanceof C8) {
                a8 = (C8) queryLocalInterface3;
            } else {
                a8 = new A8(readStrongBinder2);
            }
            return a8;
        } catch (RemoteException | d2.c unused) {
            E1.k.j(5);
            return null;
        }
    }
}
