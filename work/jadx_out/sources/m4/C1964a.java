package m4;

import android.support.v4.media.session.i;
import com.bumptech.glide.d;
import f4.b;
import f4.f;
import h4.C1796c;
import h4.InterfaceC1795b;
import i4.C1837b;
import j4.InterfaceC1843a;
import j4.InterfaceC1844b;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import k4.EnumC1870a;

/* renamed from: m4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1964a extends AtomicReference implements f4.a, InterfaceC1795b, InterfaceC1844b, f, b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23105k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f23106l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f23107m;

    public /* synthetic */ C1964a(InterfaceC1844b interfaceC1844b, Object obj, int i6) {
        this.f23105k = i6;
        this.f23106l = interfaceC1844b;
        this.f23107m = obj;
    }

    @Override // f4.f
    public void a(Object obj) {
        switch (this.f23105k) {
            case 1:
                lazySet(EnumC1870a.f22095k);
                try {
                    ((InterfaceC1844b) this.f23106l).f(obj);
                    return;
                } catch (Throwable th) {
                    d.h0(th);
                    i.w(th);
                    return;
                }
            default:
                ((b) this.f23107m).a(obj);
                return;
        }
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        switch (this.f23105k) {
            case 0:
                EnumC1870a.a(this);
                return;
            case 1:
                EnumC1870a.a(this);
                return;
            default:
                EnumC1870a.a(this);
                C1796c c1796c = (C1796c) this.f23106l;
                c1796c.getClass();
                EnumC1870a.a(c1796c);
                return;
        }
    }

    @Override // f4.a, f4.f
    public final void c(InterfaceC1795b interfaceC1795b) {
        switch (this.f23105k) {
            case 0:
                EnumC1870a.f(this, interfaceC1795b);
                return;
            case 1:
                EnumC1870a.f(this, interfaceC1795b);
                return;
            default:
                EnumC1870a.f(this, interfaceC1795b);
                return;
        }
    }

    @Override // f4.a, f4.b
    public void d() {
        switch (this.f23105k) {
            case 0:
                try {
                    ((InterfaceC1843a) this.f23107m).run();
                } catch (Throwable th) {
                    d.h0(th);
                    i.w(th);
                }
                lazySet(EnumC1870a.f22095k);
                return;
            default:
                ((b) this.f23107m).d();
                return;
        }
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        switch (this.f23105k) {
            case 0:
                if (get() == EnumC1870a.f22095k) {
                    return true;
                }
                return false;
            case 1:
                if (get() == EnumC1870a.f22095k) {
                    return true;
                }
                return false;
            default:
                return EnumC1870a.c((InterfaceC1795b) get());
        }
    }

    @Override // j4.InterfaceC1844b
    public void f(Object obj) {
        Throwable th = (Throwable) obj;
        String str = "The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + th;
        if (th == null) {
            th = new NullPointerException();
        }
        i.w(new RuntimeException(str, th));
    }

    @Override // f4.a, f4.f
    public final void onError(Throwable th) {
        EnumC1870a enumC1870a = EnumC1870a.f22095k;
        Object obj = this.f23107m;
        switch (this.f23105k) {
            case 0:
                try {
                    ((InterfaceC1844b) this.f23106l).f(th);
                } catch (Throwable th2) {
                    d.h0(th2);
                    i.w(th2);
                }
                lazySet(enumC1870a);
                return;
            case 1:
                lazySet(enumC1870a);
                try {
                    ((InterfaceC1844b) obj).f(th);
                    return;
                } catch (Throwable th3) {
                    d.h0(th3);
                    i.w(new C1837b(Arrays.asList(th, th3)));
                    return;
                }
            default:
                ((b) obj).onError(th);
                return;
        }
    }

    public C1964a(b bVar) {
        this.f23105k = 2;
        this.f23107m = bVar;
        this.f23106l = new C1796c();
    }
}
