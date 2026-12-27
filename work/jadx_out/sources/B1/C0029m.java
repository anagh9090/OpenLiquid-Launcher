package B1;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.AbstractBinderC0263Cc;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.C0256Bc;
import com.google.android.gms.internal.ads.C0298Hc;
import com.google.android.gms.internal.ads.InterfaceC0270Dc;

/* renamed from: B1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0029m extends AbstractC0033o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f425b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f426c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BinderC1479ya f427d;

    public C0029m(Context context, String str, BinderC1479ya binderC1479ya) {
        this.f425b = context;
        this.f426c = str;
        this.f427d = binderC1479ya;
    }

    @Override // B1.AbstractC0033o
    public final Object a() {
        C0031n.H(this.f425b, "rewarded");
        return new AbstractBinderC0263Cc();
    }

    @Override // B1.AbstractC0033o
    public final Object b(Q q5) {
        return q5.S1(new d2.b(this.f425b), this.f426c, this.f427d, 242402000);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B1.AbstractC0033o
    public final Object c() {
        C0298Hc c0298Hc;
        IBinder d32;
        String str = this.f426c;
        BinderC1479ya binderC1479ya = this.f427d;
        Context context = this.f425b;
        d2.b bVar = new d2.b(context);
        try {
            try {
                IBinder b2 = E1.k.b(context).b("com.google.android.gms.ads.rewarded.ChimeraRewardedAdCreatorImpl");
                if (b2 == null) {
                    c0298Hc = 0;
                } else {
                    IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator");
                    if (queryLocalInterface instanceof C0298Hc) {
                        c0298Hc = (C0298Hc) queryLocalInterface;
                    } else {
                        c0298Hc = new AbstractC1379w5(b2, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator", 0);
                    }
                }
                d32 = c0298Hc.d3(bVar, str, binderC1479ya);
            } catch (Exception e) {
                throw new Exception(e);
            }
        } catch (E1.l e4) {
            e = e4;
            E1.k.i("#007 Could not call remote method.", e);
            return null;
        } catch (RemoteException e6) {
            e = e6;
            E1.k.i("#007 Could not call remote method.", e);
            return null;
        }
        if (d32 == null) {
            return null;
        }
        IInterface queryLocalInterface2 = d32.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
        if (queryLocalInterface2 instanceof InterfaceC0270Dc) {
            return (InterfaceC0270Dc) queryLocalInterface2;
        }
        return new C0256Bc(d32);
    }
}
