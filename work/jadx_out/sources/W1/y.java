package W1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import i2.AbstractBinderC1824a;
import i2.AbstractC1825b;

/* loaded from: classes.dex */
public final class y extends AbstractBinderC1824a {

    /* renamed from: l, reason: collision with root package name */
    public AbstractC0140e f3931l;

    /* renamed from: m, reason: collision with root package name */
    public final int f3932m;

    public y(AbstractC0140e abstractC0140e, int i6) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 0);
        this.f3931l = abstractC0140e;
        this.f3932m = i6;
    }

    @Override // i2.AbstractBinderC1824a
    public final boolean s2(int i6, Parcel parcel, Parcel parcel2) {
        m mVar;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                int readInt = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                C c6 = (C) AbstractC1825b.a(parcel, C.CREATOR);
                AbstractC1825b.b(parcel);
                AbstractC0140e abstractC0140e = this.f3931l;
                w.f(abstractC0140e, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
                w.e(c6);
                abstractC0140e.f3860v = c6;
                if (abstractC0140e.y()) {
                    C0142g c0142g = c6.f3819n;
                    l b2 = l.b();
                    if (c0142g == null) {
                        mVar = null;
                    } else {
                        mVar = c0142g.f3864k;
                    }
                    synchronized (b2) {
                        if (mVar == null) {
                            mVar = l.f3897m;
                        } else {
                            m mVar2 = (m) b2.f3898k;
                            if (mVar2 != null) {
                                if (mVar2.f3899k < mVar.f3899k) {
                                }
                            }
                        }
                        b2.f3898k = mVar;
                    }
                }
                Bundle bundle = c6.f3816k;
                w.f(this.f3931l, "onPostInitComplete can be called only once per call to getRemoteService");
                AbstractC0140e abstractC0140e2 = this.f3931l;
                abstractC0140e2.getClass();
                A a6 = new A(abstractC0140e2, readInt, readStrongBinder, bundle);
                x xVar = abstractC0140e2.f3845f;
                xVar.sendMessage(xVar.obtainMessage(1, this.f3932m, -1, a6));
                this.f3931l = null;
            } else {
                parcel.readInt();
                AbstractC1825b.b(parcel);
                new Exception();
            }
        } else {
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            Bundle bundle2 = (Bundle) AbstractC1825b.a(parcel, Bundle.CREATOR);
            AbstractC1825b.b(parcel);
            w.f(this.f3931l, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC0140e abstractC0140e3 = this.f3931l;
            abstractC0140e3.getClass();
            A a7 = new A(abstractC0140e3, readInt2, readStrongBinder2, bundle2);
            x xVar2 = abstractC0140e3.f3845f;
            xVar2.sendMessage(xVar2.obtainMessage(1, this.f3932m, -1, a7));
            this.f3931l = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
