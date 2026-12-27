package W1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class A extends t {
    public final IBinder g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractC0140e f3815h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(AbstractC0140e abstractC0140e, int i6, IBinder iBinder, Bundle bundle) {
        super(abstractC0140e, i6, bundle);
        this.f3815h = abstractC0140e;
        this.g = iBinder;
    }

    @Override // W1.t
    public final void a(T1.b bVar) {
        InterfaceC0138c interfaceC0138c = this.f3815h.f3854p;
        if (interfaceC0138c != null) {
            interfaceC0138c.f0(bVar);
        }
        System.currentTimeMillis();
    }

    @Override // W1.t
    public final boolean b() {
        IInterface p5;
        IBinder iBinder = this.g;
        try {
            w.e(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC0140e abstractC0140e = this.f3815h;
            if (abstractC0140e.v().equals(interfaceDescriptor) && (p5 = abstractC0140e.p(iBinder)) != null) {
                if (AbstractC0140e.A(abstractC0140e, 2, 4, p5) || AbstractC0140e.A(abstractC0140e, 3, 4, p5)) {
                    abstractC0140e.f3858t = null;
                    InterfaceC0137b interfaceC0137b = abstractC0140e.f3853o;
                    if (interfaceC0137b != null) {
                        interfaceC0137b.Q();
                        return true;
                    }
                    return true;
                }
                return false;
            }
            return false;
        } catch (RemoteException unused) {
            return false;
        }
    }
}
