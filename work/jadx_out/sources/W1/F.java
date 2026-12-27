package W1;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;

/* loaded from: classes.dex */
public final class F implements Handler.Callback {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ G f3829k;

    public /* synthetic */ F(G g) {
        this.f3829k = g;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i6 = message.what;
        if (i6 != 0) {
            if (i6 != 1) {
                return false;
            }
            synchronized (this.f3829k.f3832a) {
                try {
                    D d6 = (D) message.obj;
                    E e = (E) this.f3829k.f3832a.get(d6);
                    if (e != null && e.f3825b == 3) {
                        String.valueOf(d6);
                        new Exception();
                        ComponentName componentName = e.f3828f;
                        if (componentName == null) {
                            d6.getClass();
                            componentName = null;
                        }
                        if (componentName == null) {
                            String str = d6.f3822b;
                            w.e(str);
                            componentName = new ComponentName(str, "unknown");
                        }
                        e.onServiceDisconnected(componentName);
                    }
                } finally {
                }
            }
            return true;
        }
        synchronized (this.f3829k.f3832a) {
            try {
                D d7 = (D) message.obj;
                E e4 = (E) this.f3829k.f3832a.get(d7);
                if (e4 != null && e4.f3824a.isEmpty()) {
                    if (e4.f3826c) {
                        e4.g.f3834c.removeMessages(1, e4.e);
                        G g = e4.g;
                        g.f3835d.b(g.f3833b, e4);
                        e4.f3826c = false;
                        e4.f3825b = 2;
                    }
                    this.f3829k.f3832a.remove(d7);
                }
            } finally {
            }
        }
        return true;
    }
}
