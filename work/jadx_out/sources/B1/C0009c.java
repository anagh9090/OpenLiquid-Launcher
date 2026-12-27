package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.OutOfContextTestingActivity;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.C0363Sb;

/* renamed from: B1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0009c extends AbstractC0033o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OutOfContextTestingActivity f393b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BinderC1479ya f394c;

    public C0009c(OutOfContextTestingActivity outOfContextTestingActivity, BinderC1479ya binderC1479ya) {
        this.f393b = outOfContextTestingActivity;
        this.f394c = binderC1479ya;
    }

    @Override // B1.AbstractC0033o
    public final /* bridge */ /* synthetic */ Object a() {
        C0031n.H(this.f393b, "out_of_context_tester");
        return null;
    }

    @Override // B1.AbstractC0033o
    public final Object b(Q q5) {
        OutOfContextTestingActivity outOfContextTestingActivity = this.f393b;
        d2.b bVar = new d2.b(outOfContextTestingActivity);
        AbstractC1293u7.a(outOfContextTestingActivity);
        if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.x8)).booleanValue()) {
            return q5.f3(bVar, this.f394c, 242402000);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B1.AbstractC0033o
    public final Object c() {
        C0036p0 c0036p0;
        OutOfContextTestingActivity outOfContextTestingActivity = this.f393b;
        d2.b bVar = new d2.b(outOfContextTestingActivity);
        AbstractC1293u7.a(outOfContextTestingActivity);
        if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.x8)).booleanValue()) {
            try {
                try {
                    IBinder b2 = E1.k.b(outOfContextTestingActivity).b("com.google.android.gms.ads.DynamiteOutOfContextTesterCreatorImpl");
                    if (b2 == null) {
                        c0036p0 = 0;
                    } else {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator");
                        if (queryLocalInterface instanceof C0036p0) {
                            c0036p0 = (C0036p0) queryLocalInterface;
                        } else {
                            c0036p0 = new AbstractC1379w5(b2, "com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator", 0);
                        }
                    }
                    return c0036p0.d3(bVar, this.f394c);
                } catch (Exception e) {
                    throw new Exception(e);
                }
            } catch (E1.l e4) {
                e = e4;
                C0363Sb.b(outOfContextTestingActivity).c("ClientApiBroker.getOutOfContextTester", e);
                return null;
            } catch (RemoteException e6) {
                e = e6;
                C0363Sb.b(outOfContextTestingActivity).c("ClientApiBroker.getOutOfContextTester", e);
                return null;
            } catch (NullPointerException e7) {
                e = e7;
                C0363Sb.b(outOfContextTestingActivity).c("ClientApiBroker.getOutOfContextTester", e);
                return null;
            }
        }
        return null;
    }
}
