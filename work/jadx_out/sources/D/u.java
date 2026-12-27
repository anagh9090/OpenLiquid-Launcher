package D;

import a1.InterfaceC0158h;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import d1.C1702B;
import d1.C1710d;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import m3.C1956d;

/* loaded from: classes.dex */
public abstract class u implements d1.t {

    /* renamed from: k, reason: collision with root package name */
    public Object f811k;

    public u(int i6) {
        switch (i6) {
            case 2:
                this.f811k = new A3.h(29, this);
                return;
            case 3:
                this.f811k = new LinkedHashMap();
                return;
            default:
                char[] cArr = s1.m.f23994a;
                this.f811k = new ArrayDeque(20);
                return;
        }
    }

    public abstract void a(C1956d c1956d);

    public abstract String b();

    public void c(InterfaceC0158h interfaceC0158h) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f811k;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(interfaceC0158h);
        }
    }

    public abstract void d();

    public W2.a e() {
        return AbstractC0257Bd.f7309a.a((A3.h) this.f811k);
    }

    @Override // d1.t
    public d1.s w(d1.y yVar) {
        return new C1710d(2, (C1702B) this.f811k);
    }

    public u(C1702B c1702b) {
        this.f811k = c1702b;
    }
}
