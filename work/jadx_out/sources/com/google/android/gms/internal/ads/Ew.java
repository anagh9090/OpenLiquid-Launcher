package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import q3.C2030b;

/* loaded from: classes.dex */
public final /* synthetic */ class Ew {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7941a;

    public /* synthetic */ Ew(int i6) {
        this.f7941a = i6;
    }

    public final At a(AbstractC1193rw abstractC1193rw, Integer num) {
        switch (this.f7941a) {
            case 0:
                Hw hw = (Hw) abstractC1193rw;
                Zx zx = Fw.f8230a;
                int i6 = hw.f8669a;
                if (i6 != 16 && i6 != 32) {
                    throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
                }
                C2030b c2030b = new C2030b(9);
                c2030b.f23487k = hw;
                c2030b.f23490n = num;
                c2030b.f23488l = C1103pt.x(i6);
                c2030b.f23489m = C1103pt.x(hw.f8670b);
                return c2030b.u();
            case 1:
                Lw lw = (Lw) abstractC1193rw;
                Zx zx2 = Jw.f8964a;
                int i7 = lw.f9262a;
                if (i7 != 24) {
                    Bt bt = new Bt(2);
                    bt.f7414b = lw;
                    bt.f7416d = num;
                    bt.f7415c = C1103pt.x(i7);
                    return bt.e();
                }
                throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
            case 2:
                Ow ow = (Ow) abstractC1193rw;
                Zx zx3 = Nw.f9524a;
                int i8 = ow.f9675a;
                if (i8 != 24) {
                    Bt bt2 = new Bt(3);
                    bt2.f7414b = ow;
                    bt2.f7416d = num;
                    bt2.f7415c = C1103pt.x(i8);
                    return bt2.f();
                }
                throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
            case 3:
                Sw sw = (Sw) abstractC1193rw;
                Bt bt3 = new Bt(4);
                bt3.f7414b = sw;
                bt3.f7416d = num;
                bt3.f7415c = C1103pt.x(sw.f10254a);
                return bt3.g();
            case 4:
                Zx zx4 = Uw.f10481a;
                return Tw.d0(((Vw) abstractC1193rw).f10745a, C1103pt.x(32), num);
            case 5:
                return Yw.d0((Zw) abstractC1193rw, num);
            case 6:
                return C0495bx.d0((C0581dx) abstractC1193rw, num);
            case 7:
                Zx zx5 = AbstractC0757hx.f12409a;
                return C0713gx.d0(((C0799ix) abstractC1193rw).f12558a, C1103pt.x(32), num);
            case 8:
                Nx nx = Nx.f9528b;
                C0800iy c0800iy = ((Kx) abstractC1193rw).f9128a;
                Bx bx = Bx.f7429d;
                Bz bz = c0800iy.f12560b;
                Hx c6 = bx.c(bz.C());
                if (((Boolean) bx.f7431b.get(bz.C())).booleanValue()) {
                    AbstractC1296uA B5 = bz.B();
                    c6.getClass();
                    Az x2 = Bz.x();
                    x2.h(c6.f8674a);
                    x2.i(B5);
                    x2.f(Uz.RAW);
                    Bz bz2 = (Bz) x2.b();
                    C0800iy c0800iy2 = new C0800iy(bz2, AbstractC1108py.a(bz2.C()));
                    Tx tx = Tx.f10359b;
                    InterfaceC0888ky c7 = tx.c(Nx.f9528b.a(tx.b(c0800iy2), null));
                    C1504yz x5 = C1548zz.x();
                    C0758hy c0758hy = (C0758hy) c7;
                    x5.e();
                    C1548zz.C((C1548zz) x5.f8546l, c0758hy.f12413a);
                    x5.e();
                    C1548zz.D((C1548zz) x5.f8546l, c0758hy.f12415c);
                    x5.e();
                    C1548zz.E((C1548zz) x5.f8546l, c0758hy.f12416d);
                    C1548zz c1548zz = (C1548zz) x5.b();
                    return new Jx(C0758hy.a(c1548zz.B(), c1548zz.A(), c1548zz.y(), bz.A(), num));
                }
                throw new GeneralSecurityException("Creating new keys is not allowed.");
            case 9:
                C1239sy c1239sy = (C1239sy) abstractC1193rw;
                int i9 = c1239sy.f14177a;
                if (i9 == 32) {
                    Bt bt4 = new Bt(6);
                    bt4.f7414b = c1239sy;
                    bt4.f7415c = C1103pt.x(i9);
                    bt4.f7416d = num;
                    return bt4.h();
                }
                throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
            default:
                C1547zy c1547zy = (C1547zy) abstractC1193rw;
                Bt bt5 = new Bt(8);
                bt5.f7414b = c1547zy;
                bt5.f7415c = C1103pt.x(c1547zy.f16009a);
                bt5.f7416d = num;
                return bt5.j();
        }
    }
}
