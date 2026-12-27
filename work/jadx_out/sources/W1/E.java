package W1;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class E implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f3824a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public int f3825b = 2;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3826c;

    /* renamed from: d, reason: collision with root package name */
    public IBinder f3827d;
    public final D e;

    /* renamed from: f, reason: collision with root package name */
    public ComponentName f3828f;
    public final /* synthetic */ G g;

    public E(G g, D d6) {
        this.g = g;
        this.e = d6;
    }

    public final void a(String str, Executor executor) {
        Z1.a aVar;
        Context context;
        StrictMode.VmPolicy.Builder permitUnsafeIntentLaunch;
        this.f3825b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            permitUnsafeIntentLaunch = new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch();
            StrictMode.setVmPolicy(permitUnsafeIntentLaunch.build());
        }
        try {
            G g = this.g;
            aVar = g.f3835d;
            context = g.f3833b;
        } catch (Throwable th) {
            th = th;
        }
        try {
            boolean c6 = aVar.c(context, str, this.e.a(context), this, 4225, executor);
            this.f3826c = c6;
            if (c6) {
                this.g.f3834c.sendMessageDelayed(this.g.f3834c.obtainMessage(1, this.e), this.g.f3836f);
            } else {
                this.f3825b = 2;
                try {
                    G g5 = this.g;
                    g5.f3835d.b(g5.f3833b, this);
                } catch (IllegalArgumentException unused) {
                }
            }
            StrictMode.setVmPolicy(vmPolicy);
        } catch (Throwable th2) {
            th = th2;
            Throwable th3 = th;
            StrictMode.setVmPolicy(vmPolicy);
            throw th3;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.g.f3832a) {
            try {
                this.g.f3834c.removeMessages(1, this.e);
                this.f3827d = iBinder;
                this.f3828f = componentName;
                Iterator it = this.f3824a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f3825b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.g.f3832a) {
            try {
                this.g.f3834c.removeMessages(1, this.e);
                this.f3827d = null;
                this.f3828f = componentName;
                Iterator it = this.f3824a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f3825b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
