package B1;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.AbstractBinderC0999nd;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.C0955md;
import com.google.android.gms.internal.ads.InterfaceC1043od;

/* renamed from: B1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0011d extends AbstractC0033o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f395b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BinderC1479ya f396c;

    public C0011d(Context context, BinderC1479ya binderC1479ya) {
        this.f395b = context;
        this.f396c = binderC1479ya;
    }

    @Override // B1.AbstractC0033o
    public final /* bridge */ /* synthetic */ Object a() {
        return null;
    }

    @Override // B1.AbstractC0033o
    public final Object b(Q q5) {
        return q5.A3(new d2.b(this.f395b), this.f396c, 242402000);
    }

    @Override // B1.AbstractC0033o
    public final Object c() {
        IInterface abstractC1379w5;
        Context context = this.f395b;
        d2.b bVar = new d2.b(context);
        try {
            try {
                IBinder b2 = E1.k.b(context).b("com.google.android.gms.ads.DynamiteSignalGeneratorCreatorImpl");
                int i6 = AbstractBinderC0999nd.f13264k;
                if (b2 == null) {
                    abstractC1379w5 = null;
                } else {
                    IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator");
                    if (queryLocalInterface instanceof InterfaceC1043od) {
                        abstractC1379w5 = (InterfaceC1043od) queryLocalInterface;
                    } else {
                        abstractC1379w5 = new AbstractC1379w5(b2, "com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator", 0);
                    }
                }
                return ((C0955md) abstractC1379w5).d3(bVar, this.f396c);
            } catch (E1.l | RemoteException | NullPointerException unused) {
                return null;
            }
        } catch (Exception e) {
            throw new Exception(e);
        }
    }
}
