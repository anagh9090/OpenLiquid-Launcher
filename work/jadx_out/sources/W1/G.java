package W1;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.internal.ads.Xs;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class G {
    public static final Object g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public static G f3830h;

    /* renamed from: i, reason: collision with root package name */
    public static HandlerThread f3831i;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f3832a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Context f3833b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Xs f3834c;

    /* renamed from: d, reason: collision with root package name */
    public final Z1.a f3835d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final long f3836f;

    public G(Context context, Looper looper) {
        F f6 = new F(this);
        this.f3833b = context.getApplicationContext();
        Xs xs = new Xs(looper, f6, 2);
        Looper.getMainLooper();
        this.f3834c = xs;
        this.f3835d = Z1.a.a();
        this.e = 5000L;
        this.f3836f = 300000L;
    }

    public static G a(Context context) {
        synchronized (g) {
            try {
                if (f3830h == null) {
                    f3830h = new G(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f3830h;
    }

    public static HandlerThread b() {
        synchronized (g) {
            try {
                HandlerThread handlerThread = f3831i;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                f3831i = handlerThread2;
                handlerThread2.start();
                return f3831i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(String str, ServiceConnection serviceConnection, boolean z5) {
        D d6 = new D(str, z5);
        w.f(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f3832a) {
            try {
                E e = (E) this.f3832a.get(d6);
                if (e != null) {
                    if (e.f3824a.containsKey(serviceConnection)) {
                        e.f3824a.remove(serviceConnection);
                        if (e.f3824a.isEmpty()) {
                            this.f3834c.sendMessageDelayed(this.f3834c.obtainMessage(0, d6), this.e);
                        }
                    } else {
                        throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(d6.toString()));
                    }
                } else {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(d6.toString()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(D d6, z zVar, String str, Executor executor) {
        boolean z5;
        synchronized (this.f3832a) {
            try {
                E e = (E) this.f3832a.get(d6);
                if (executor == null) {
                    executor = null;
                }
                if (e == null) {
                    e = new E(this, d6);
                    e.f3824a.put(zVar, zVar);
                    e.a(str, executor);
                    this.f3832a.put(d6, e);
                } else {
                    this.f3834c.removeMessages(0, d6);
                    if (!e.f3824a.containsKey(zVar)) {
                        e.f3824a.put(zVar, zVar);
                        int i6 = e.f3825b;
                        if (i6 != 1) {
                            if (i6 == 2) {
                                e.a(str, executor);
                            }
                        } else {
                            zVar.onServiceConnected(e.f3828f, e.f3827d);
                        }
                    } else {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(d6.toString()));
                    }
                }
                z5 = e.f3826c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z5;
    }
}
