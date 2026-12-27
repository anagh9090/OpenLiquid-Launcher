package r2;

import com.bumptech.glide.manager.w;
import com.google.android.gms.internal.ads.I1;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Object f23895a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final w f23896b = new w(8);

    /* renamed from: c, reason: collision with root package name */
    public boolean f23897c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f23898d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Exception f23899f;

    public final l a(Executor executor, InterfaceC2092a interfaceC2092a) {
        l lVar = new l();
        this.f23896b.h(new i(executor, interfaceC2092a, lVar, 0));
        l();
        return lVar;
    }

    public final l b(InterfaceC2092a interfaceC2092a) {
        T0.b bVar = h.f23887a;
        l lVar = new l();
        this.f23896b.h(new i(bVar, interfaceC2092a, lVar, 1));
        l();
        return lVar;
    }

    public final Exception c() {
        Exception exc;
        synchronized (this.f23895a) {
            exc = this.f23899f;
        }
        return exc;
    }

    public final Object d() {
        Object obj;
        synchronized (this.f23895a) {
            try {
                if (this.f23897c) {
                    if (!this.f23898d) {
                        Exception exc = this.f23899f;
                        if (exc == null) {
                            obj = this.e;
                        } else {
                            throw new RuntimeException(exc);
                        }
                    } else {
                        throw new CancellationException("Task is already canceled.");
                    }
                } else {
                    throw new IllegalStateException("Task is not yet complete");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public final boolean e() {
        boolean z5;
        synchronized (this.f23895a) {
            z5 = this.f23897c;
        }
        return z5;
    }

    public final boolean f() {
        boolean z5;
        synchronized (this.f23895a) {
            try {
                z5 = false;
                if (this.f23897c && !this.f23898d && this.f23899f == null) {
                    z5 = true;
                }
            } finally {
            }
        }
        return z5;
    }

    public final void g(Exception exc) {
        W1.w.f(exc, "Exception must not be null");
        synchronized (this.f23895a) {
            k();
            this.f23897c = true;
            this.f23899f = exc;
        }
        this.f23896b.k(this);
    }

    public final void h(Object obj) {
        synchronized (this.f23895a) {
            k();
            this.f23897c = true;
            this.e = obj;
        }
        this.f23896b.k(this);
    }

    public final void i() {
        synchronized (this.f23895a) {
            try {
                if (this.f23897c) {
                    return;
                }
                this.f23897c = true;
                this.f23898d = true;
                this.f23896b.k(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j(Object obj) {
        synchronized (this.f23895a) {
            try {
                if (this.f23897c) {
                    return false;
                }
                this.f23897c = true;
                this.e = obj;
                this.f23896b.k(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        String str;
        if (this.f23897c) {
            int i6 = I1.f8683k;
            if (e()) {
                Exception c6 = c();
                if (c6 == null) {
                    if (!f()) {
                        if (this.f23898d) {
                            str = "cancellation";
                        } else {
                            str = "unknown issue";
                        }
                    } else {
                        str = "result ".concat(String.valueOf(d()));
                    }
                } else {
                    str = "failure";
                }
                throw new IllegalStateException("Complete with: ".concat(str), c6);
            }
            throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
    }

    public final void l() {
        synchronized (this.f23895a) {
            try {
                if (!this.f23897c) {
                    return;
                }
                this.f23896b.k(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
