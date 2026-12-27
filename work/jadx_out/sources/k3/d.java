package k3;

import com.google.android.gms.internal.ads.C0629f0;
import com.google.android.gms.internal.ads.Up;
import f3.AbstractC1741b;
import f3.AbstractC1743d;
import f3.C1740a;

/* loaded from: classes.dex */
public final class d extends AbstractC1743d {

    /* renamed from: b, reason: collision with root package name */
    public int f22077b;

    /* renamed from: c, reason: collision with root package name */
    public long f22078c;

    /* renamed from: d, reason: collision with root package name */
    public long f22079d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public e[] f22080f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public C1868b f22081h;

    public d() {
        f();
    }

    @Override // f3.AbstractC1743d
    public final int a() {
        int e = C1740a.e(2, this.f22078c) + C1740a.c(1, this.f22077b);
        long j6 = this.f22079d;
        if (j6 != 0) {
            e += C1740a.e(3, j6);
        }
        int i6 = this.e;
        if (i6 != 0) {
            e += C1740a.c(4, i6);
        }
        e[] eVarArr = this.f22080f;
        if (eVarArr != null && eVarArr.length > 0) {
            int i7 = 0;
            while (true) {
                e[] eVarArr2 = this.f22080f;
                if (i7 >= eVarArr2.length) {
                    break;
                }
                e eVar = eVarArr2[i7];
                if (eVar != null) {
                    e = C1740a.f(5, eVar) + e;
                }
                i7++;
            }
        }
        int i8 = this.g;
        if (i8 != 1) {
            e += C1740a.c(6, i8);
        }
        C1868b c1868b = this.f22081h;
        if (c1868b != null) {
            return C1740a.f(7, c1868b) + e;
        }
        return e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x00d8, code lost:
    
        return r5;
     */
    @Override // f3.AbstractC1743d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC1743d b(C0629f0 c0629f0) {
        int length;
        while (true) {
            int i6 = c0629f0.i();
            if (i6 == 0) {
                break;
            }
            if (i6 != 8) {
                if (i6 != 16) {
                    if (i6 != 24) {
                        if (i6 != 32) {
                            if (i6 != 42) {
                                if (i6 != 48) {
                                    if (i6 != 58) {
                                        if (!c0629f0.j(i6)) {
                                            break;
                                        }
                                    } else {
                                        if (this.f22081h == null) {
                                            this.f22081h = new C1868b();
                                        }
                                        c0629f0.c(this.f22081h);
                                    }
                                } else {
                                    this.g = c0629f0.g();
                                }
                            } else {
                                int i7 = c0629f0.f12088d;
                                c0629f0.j(42);
                                int i8 = 1;
                                while (c0629f0.i() == 42) {
                                    c0629f0.j(42);
                                    i8++;
                                }
                                if (i7 <= c0629f0.f12088d) {
                                    if (i7 >= 0) {
                                        c0629f0.f12088d = i7;
                                        e[] eVarArr = this.f22080f;
                                        if (eVarArr == null) {
                                            length = 0;
                                        } else {
                                            length = eVarArr.length;
                                        }
                                        int i9 = i8 + length;
                                        e[] eVarArr2 = new e[i9];
                                        if (length != 0) {
                                            System.arraycopy(eVarArr, 0, eVarArr2, 0, length);
                                        }
                                        while (length < i9 - 1) {
                                            e eVar = new e();
                                            eVarArr2[length] = eVar;
                                            c0629f0.c(eVar);
                                            c0629f0.i();
                                            length++;
                                        }
                                        e eVar2 = new e();
                                        eVarArr2[length] = eVar2;
                                        c0629f0.c(eVar2);
                                        this.f22080f = eVarArr2;
                                    } else {
                                        throw new IllegalArgumentException(Up.j(i7, "Bad position "));
                                    }
                                } else {
                                    throw new IllegalArgumentException("Position " + i7 + " is beyond current " + c0629f0.f12088d);
                                }
                            }
                        } else {
                            this.e = c0629f0.g();
                        }
                    } else {
                        this.f22079d = c0629f0.b();
                    }
                } else {
                    this.f22078c = c0629f0.b();
                }
            } else {
                this.f22077b = c0629f0.g();
            }
        }
    }

    @Override // f3.AbstractC1743d
    public final void e(C1740a c1740a) {
        c1740a.o(1, this.f22077b);
        c1740a.p(2, this.f22078c);
        long j6 = this.f22079d;
        if (j6 != 0) {
            c1740a.p(3, j6);
        }
        int i6 = this.e;
        if (i6 != 0) {
            c1740a.o(4, i6);
        }
        e[] eVarArr = this.f22080f;
        if (eVarArr != null && eVarArr.length > 0) {
            int i7 = 0;
            while (true) {
                e[] eVarArr2 = this.f22080f;
                if (i7 >= eVarArr2.length) {
                    break;
                }
                e eVar = eVarArr2[i7];
                if (eVar != null) {
                    c1740a.q(5, eVar);
                }
                i7++;
            }
        }
        int i8 = this.g;
        if (i8 != 1) {
            c1740a.o(6, i8);
        }
        C1868b c1868b = this.f22081h;
        if (c1868b != null) {
            c1740a.q(7, c1868b);
        }
    }

    public final void f() {
        this.f22077b = 0;
        this.f22078c = 0L;
        this.f22079d = 0L;
        this.e = 0;
        if (e.f22082f == null) {
            synchronized (AbstractC1741b.f21363b) {
                try {
                    if (e.f22082f == null) {
                        e.f22082f = new e[0];
                    }
                } finally {
                }
            }
        }
        this.f22080f = e.f22082f;
        this.g = 1;
        this.f22081h = null;
        this.f21364a = -1;
    }
}
