package B1;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.fragment.app.AbstractC0189f;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0269Db;
import com.google.android.gms.internal.ads.C0363Sb;
import com.google.android.gms.internal.ads.D8;
import com.google.android.gms.internal.ads.F8;
import com.google.android.gms.internal.ads.InterfaceC0247Aa;
import com.google.android.gms.internal.ads.InterfaceC0283Fb;

/* loaded from: classes.dex */
public final class I0 extends AbstractC0189f {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f320m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I0(String str, int i6) {
        super(str);
        this.f320m = i6;
    }

    @Override // androidx.fragment.app.AbstractC0189f
    public final /* synthetic */ Object e(IBinder iBinder) {
        switch (this.f320m) {
            case 0:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
                if (queryLocalInterface instanceof C0008b0) {
                    return (C0008b0) queryLocalInterface;
                }
                return new C0008b0(iBinder);
            case 1:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
                if (queryLocalInterface2 instanceof G) {
                    return (G) queryLocalInterface2;
                }
                return new G(iBinder);
            case 2:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface3 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                if (queryLocalInterface3 instanceof K) {
                    return (K) queryLocalInterface3;
                }
                return new K(iBinder);
            case 3:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface4 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
                if (queryLocalInterface4 instanceof F8) {
                    return (F8) queryLocalInterface4;
                }
                return new D8(iBinder);
            default:
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface5 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
                if (queryLocalInterface5 instanceof InterfaceC0283Fb) {
                    return (InterfaceC0283Fb) queryLocalInterface5;
                }
                return new C0269Db(iBinder);
        }
    }

    public J l(Context context, Y0 y02, String str, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        K k5;
        Y0 y03;
        String str2;
        InterfaceC0247Aa interfaceC0247Aa2;
        int i7;
        AbstractC1293u7.a(context);
        if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.K9)).booleanValue()) {
            try {
                d2.b bVar = new d2.b(context);
                try {
                    IBinder b2 = E1.k.b(context).b("com.google.android.gms.ads.ChimeraAdManagerCreatorImpl");
                    if (b2 == null) {
                        y03 = y02;
                        str2 = str;
                        interfaceC0247Aa2 = interfaceC0247Aa;
                        i7 = i6;
                        k5 = null;
                    } else {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                        if (queryLocalInterface instanceof K) {
                            k5 = (K) queryLocalInterface;
                        } else {
                            k5 = new K(b2);
                        }
                        y03 = y02;
                        str2 = str;
                        interfaceC0247Aa2 = interfaceC0247Aa;
                        i7 = i6;
                    }
                    IBinder d32 = k5.d3(bVar, y03, str2, interfaceC0247Aa2, i7);
                    if (d32 != null) {
                        IInterface queryLocalInterface2 = d32.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                        if (queryLocalInterface2 instanceof J) {
                            return (J) queryLocalInterface2;
                        }
                        return new H(d32);
                    }
                } catch (Exception e) {
                    throw new Exception(e);
                }
            } catch (E1.l e4) {
                e = e4;
                Exception exc = e;
                C0363Sb.b(context).c("AdManagerCreator.newAdManagerByDynamiteLoader", exc);
                E1.k.i("#007 Could not call remote method.", exc);
                return null;
            } catch (RemoteException e6) {
                e = e6;
                Exception exc2 = e;
                C0363Sb.b(context).c("AdManagerCreator.newAdManagerByDynamiteLoader", exc2);
                E1.k.i("#007 Could not call remote method.", exc2);
                return null;
            } catch (NullPointerException e7) {
                e = e7;
                Exception exc22 = e;
                C0363Sb.b(context).c("AdManagerCreator.newAdManagerByDynamiteLoader", exc22);
                E1.k.i("#007 Could not call remote method.", exc22);
                return null;
            }
        } else {
            try {
                IBinder d33 = ((K) f(context)).d3(new d2.b(context), y02, str, interfaceC0247Aa, i6);
                if (d33 != null) {
                    IInterface queryLocalInterface3 = d33.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                    if (queryLocalInterface3 instanceof J) {
                        return (J) queryLocalInterface3;
                    }
                    return new H(d33);
                }
            } catch (RemoteException | d2.c unused) {
                E1.k.j(3);
            }
        }
        return null;
    }
}
