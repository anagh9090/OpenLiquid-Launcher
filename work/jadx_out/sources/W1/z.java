package W1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public final class z implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final int f3933a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0140e f3934b;

    public z(AbstractC0140e abstractC0140e, int i6) {
        this.f3934b = abstractC0140e;
        this.f3933a = i6;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        v vVar;
        AbstractC0140e abstractC0140e = this.f3934b;
        if (iBinder == null) {
            AbstractC0140e.z(abstractC0140e);
            return;
        }
        synchronized (abstractC0140e.f3846h) {
            try {
                AbstractC0140e abstractC0140e2 = this.f3934b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                if (queryLocalInterface != null && (queryLocalInterface instanceof v)) {
                    vVar = (v) queryLocalInterface;
                } else {
                    vVar = new v(iBinder);
                }
                abstractC0140e2.f3847i = vVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC0140e abstractC0140e3 = this.f3934b;
        int i6 = this.f3933a;
        abstractC0140e3.getClass();
        B b2 = new B(abstractC0140e3, 0);
        x xVar = abstractC0140e3.f3845f;
        xVar.sendMessage(xVar.obtainMessage(7, i6, -1, b2));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC0140e abstractC0140e;
        synchronized (this.f3934b.f3846h) {
            abstractC0140e = this.f3934b;
            abstractC0140e.f3847i = null;
        }
        int i6 = this.f3933a;
        x xVar = abstractC0140e.f3845f;
        xVar.sendMessage(xVar.obtainMessage(6, i6, 1));
    }
}
