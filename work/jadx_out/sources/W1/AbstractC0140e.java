package W1;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;
import g2.C1767b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: W1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0140e {

    /* renamed from: x, reason: collision with root package name */
    public static final T1.d[] f3840x = new T1.d[0];

    /* renamed from: a, reason: collision with root package name */
    public volatile String f3841a;

    /* renamed from: b, reason: collision with root package name */
    public H f3842b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f3843c;

    /* renamed from: d, reason: collision with root package name */
    public final G f3844d;
    public final T1.f e;

    /* renamed from: f, reason: collision with root package name */
    public final x f3845f;
    public final Object g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f3846h;

    /* renamed from: i, reason: collision with root package name */
    public v f3847i;

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC0139d f3848j;

    /* renamed from: k, reason: collision with root package name */
    public IInterface f3849k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f3850l;

    /* renamed from: m, reason: collision with root package name */
    public z f3851m;

    /* renamed from: n, reason: collision with root package name */
    public int f3852n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC0137b f3853o;

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC0138c f3854p;

    /* renamed from: q, reason: collision with root package name */
    public final int f3855q;

    /* renamed from: r, reason: collision with root package name */
    public final String f3856r;

    /* renamed from: s, reason: collision with root package name */
    public volatile String f3857s;

    /* renamed from: t, reason: collision with root package name */
    public T1.b f3858t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f3859u;

    /* renamed from: v, reason: collision with root package name */
    public volatile C f3860v;

    /* renamed from: w, reason: collision with root package name */
    public final AtomicInteger f3861w;

    public AbstractC0140e(int i6, InterfaceC0137b interfaceC0137b, InterfaceC0138c interfaceC0138c, Context context, Looper looper) {
        this(context, looper, G.a(context), T1.f.f3189b, i6, interfaceC0137b, interfaceC0138c, null);
    }

    public static /* bridge */ /* synthetic */ boolean A(AbstractC0140e abstractC0140e, int i6, int i7, IInterface iInterface) {
        synchronized (abstractC0140e.g) {
            try {
                if (abstractC0140e.f3852n != i6) {
                    return false;
                }
                abstractC0140e.B(i7, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* bridge */ /* synthetic */ void z(AbstractC0140e abstractC0140e) {
        int i6;
        int i7;
        synchronized (abstractC0140e.g) {
            i6 = abstractC0140e.f3852n;
        }
        if (i6 == 3) {
            abstractC0140e.f3859u = true;
            i7 = 5;
        } else {
            i7 = 4;
        }
        x xVar = abstractC0140e.f3845f;
        xVar.sendMessage(xVar.obtainMessage(i7, abstractC0140e.f3861w.get(), 16));
    }

    public final void B(int i6, IInterface iInterface) {
        boolean z5;
        H h6;
        boolean z6 = false;
        if (i6 != 4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (iInterface != null) {
            z6 = true;
        }
        if (z5 == z6) {
            synchronized (this.g) {
                try {
                    this.f3852n = i6;
                    this.f3849k = iInterface;
                    if (i6 != 1) {
                        if (i6 != 2 && i6 != 3) {
                            if (i6 == 4) {
                                w.e(iInterface);
                                System.currentTimeMillis();
                            }
                        } else {
                            z zVar = this.f3851m;
                            if (zVar != null && (h6 = this.f3842b) != null) {
                                String str = h6.f3838b;
                                G g = this.f3844d;
                                w.e(str);
                                this.f3842b.getClass();
                                if (this.f3856r == null) {
                                    this.f3843c.getClass();
                                }
                                g.c(str, zVar, this.f3842b.f3837a);
                                this.f3861w.incrementAndGet();
                            }
                            z zVar2 = new z(this, this.f3861w.get());
                            this.f3851m = zVar2;
                            String w5 = w();
                            boolean x2 = x();
                            this.f3842b = new H(w5, x2);
                            if (x2 && e() < 17895000) {
                                throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f3842b.f3838b)));
                            }
                            G g5 = this.f3844d;
                            String str2 = this.f3842b.f3838b;
                            w.e(str2);
                            this.f3842b.getClass();
                            String str3 = this.f3856r;
                            if (str3 == null) {
                                str3 = this.f3843c.getClass().getName();
                            }
                            if (!g5.d(new D(str2, this.f3842b.f3837a), zVar2, str3, null)) {
                                String str4 = this.f3842b.f3838b;
                                int i7 = this.f3861w.get();
                                B b2 = new B(this, 16);
                                x xVar = this.f3845f;
                                xVar.sendMessage(xVar.obtainMessage(7, i7, -1, b2));
                            }
                        }
                    } else {
                        z zVar3 = this.f3851m;
                        if (zVar3 != null) {
                            G g6 = this.f3844d;
                            String str5 = this.f3842b.f3838b;
                            w.e(str5);
                            this.f3842b.getClass();
                            if (this.f3856r == null) {
                                this.f3843c.getClass();
                            }
                            g6.c(str5, zVar3, this.f3842b.f3837a);
                            this.f3851m = null;
                        }
                    }
                } finally {
                }
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    public final boolean a() {
        boolean z5;
        synchronized (this.g) {
            if (this.f3852n == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }

    public final void c(String str) {
        this.f3841a = str;
        k();
    }

    public final void d(j jVar, Set set) {
        Bundle s4 = s();
        String str = this.f3857s;
        int i6 = T1.f.f3188a;
        Scope[] scopeArr = C0143h.f3870y;
        Bundle bundle = new Bundle();
        int i7 = this.f3855q;
        T1.d[] dVarArr = C0143h.f3871z;
        C0143h c0143h = new C0143h(6, i7, i6, null, null, scopeArr, bundle, null, dVarArr, dVarArr, true, 0, false, str);
        c0143h.f3875n = this.f3843c.getPackageName();
        c0143h.f3878q = s4;
        if (set != null) {
            c0143h.f3877p = (Scope[]) set.toArray(new Scope[0]);
        }
        if (l()) {
            Account q5 = q();
            if (q5 == null) {
                q5 = new Account("<<default account>>", "com.google");
            }
            c0143h.f3879r = q5;
            if (jVar != null) {
                c0143h.f3876o = jVar.asBinder();
            }
        }
        c0143h.f3880s = f3840x;
        c0143h.f3881t = r();
        if (y()) {
            c0143h.f3884w = true;
        }
        try {
            try {
                synchronized (this.f3846h) {
                    try {
                        v vVar = this.f3847i;
                        if (vVar != null) {
                            vVar.O(new y(this, this.f3861w.get()), c0143h);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RemoteException | RuntimeException unused) {
                int i8 = this.f3861w.get();
                A a6 = new A(this, 8, null, null);
                x xVar = this.f3845f;
                xVar.sendMessage(xVar.obtainMessage(1, i8, -1, a6));
            }
        } catch (DeadObjectException unused2) {
            int i9 = this.f3861w.get();
            x xVar2 = this.f3845f;
            xVar2.sendMessage(xVar2.obtainMessage(6, i9, 3));
        } catch (SecurityException e) {
            throw e;
        }
    }

    public int e() {
        return T1.f.f3188a;
    }

    public final boolean f() {
        boolean z5;
        synchronized (this.g) {
            int i6 = this.f3852n;
            z5 = true;
            if (i6 != 2 && i6 != 3) {
                z5 = false;
            }
        }
        return z5;
    }

    public final T1.d[] g() {
        C c6 = this.f3860v;
        if (c6 == null) {
            return null;
        }
        return c6.f3817l;
    }

    public final void h() {
        if (a() && this.f3842b != null) {
        } else {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    public final void i(InterfaceC0139d interfaceC0139d) {
        this.f3848j = interfaceC0139d;
        B(2, null);
    }

    public final String j() {
        return this.f3841a;
    }

    public void k() {
        this.f3861w.incrementAndGet();
        synchronized (this.f3850l) {
            try {
                int size = this.f3850l.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((t) this.f3850l.get(i6)).c();
                }
                this.f3850l.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f3846h) {
            this.f3847i = null;
        }
        B(1, null);
    }

    public boolean l() {
        return false;
    }

    public final void m(I0.j jVar) {
        ((V1.o) jVar.f1536l).f3732w.f3702x.post(new A3.h(17, jVar));
    }

    public final void n() {
        int c6 = this.e.c(this.f3843c, e());
        if (c6 != 0) {
            B(1, null);
            this.f3848j = new l(this);
            int i6 = this.f3861w.get();
            x xVar = this.f3845f;
            xVar.sendMessage(xVar.obtainMessage(3, i6, c6, null));
            return;
        }
        i(new l(this));
    }

    public final void o() {
        if (a()) {
        } else {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public abstract IInterface p(IBinder iBinder);

    public Account q() {
        return null;
    }

    public T1.d[] r() {
        return f3840x;
    }

    public Bundle s() {
        return new Bundle();
    }

    public Set t() {
        return Collections.EMPTY_SET;
    }

    public final IInterface u() {
        IInterface iInterface;
        synchronized (this.g) {
            try {
                if (this.f3852n != 5) {
                    o();
                    iInterface = this.f3849k;
                    w.f(iInterface, "Client is connected but service is null");
                } else {
                    throw new DeadObjectException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String v();

    public abstract String w();

    public boolean x() {
        if (e() >= 211700000) {
            return true;
        }
        return false;
    }

    public boolean y() {
        return this instanceof C1767b;
    }

    public AbstractC0140e(Context context, Looper looper, G g, T1.f fVar, int i6, InterfaceC0137b interfaceC0137b, InterfaceC0138c interfaceC0138c, String str) {
        this.f3841a = null;
        this.g = new Object();
        this.f3846h = new Object();
        this.f3850l = new ArrayList();
        this.f3852n = 1;
        this.f3858t = null;
        this.f3859u = false;
        this.f3860v = null;
        this.f3861w = new AtomicInteger(0);
        w.f(context, "Context must not be null");
        this.f3843c = context;
        w.f(looper, "Looper must not be null");
        w.f(g, "Supervisor must not be null");
        this.f3844d = g;
        w.f(fVar, "API availability must not be null");
        this.e = fVar;
        this.f3845f = new x(this, looper);
        this.f3855q = i6;
        this.f3853o = interfaceC0137b;
        this.f3854p = interfaceC0138c;
        this.f3856r = str;
    }
}
