package B1;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.AbstractBinderC1480yb;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.C1436xb;
import com.google.android.gms.internal.ads.InterfaceC1524zb;

/* renamed from: B1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0013e extends AbstractC0033o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f397b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BinderC1479ya f398c;

    public C0013e(Context context, BinderC1479ya binderC1479ya) {
        this.f397b = context;
        this.f398c = binderC1479ya;
    }

    @Override // B1.AbstractC0033o
    public final /* bridge */ /* synthetic */ Object a() {
        return null;
    }

    @Override // B1.AbstractC0033o
    public final Object b(Q q5) {
        return q5.P2(new d2.b(this.f397b), this.f398c, 242402000);
    }

    @Override // B1.AbstractC0033o
    public final Object c() {
        IInterface abstractC1379w5;
        Context context = this.f397b;
        d2.b bVar = new d2.b(context);
        try {
            try {
                IBinder b2 = E1.k.b(context).b("com.google.android.gms.ads.DynamiteOfflineUtilsCreatorImpl");
                int i6 = AbstractBinderC1480yb.f15537k;
                if (b2 == null) {
                    abstractC1379w5 = null;
                } else {
                    IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator");
                    if (queryLocalInterface instanceof InterfaceC1524zb) {
                        abstractC1379w5 = (InterfaceC1524zb) queryLocalInterface;
                    } else {
                        abstractC1379w5 = new AbstractC1379w5(b2, "com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator", 0);
                    }
                }
                return ((C1436xb) abstractC1379w5).d3(bVar, this.f398c);
            } catch (E1.l | RemoteException | NullPointerException unused) {
                return null;
            }
        } catch (Exception e) {
            throw new Exception(e);
        }
    }
}
