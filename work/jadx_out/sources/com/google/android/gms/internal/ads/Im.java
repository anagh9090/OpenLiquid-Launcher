package com.google.android.gms.internal.ads;

import h4.InterfaceC1795b;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class Im {

    /* renamed from: a, reason: collision with root package name */
    public int f8762a;

    /* renamed from: b, reason: collision with root package name */
    public int f8763b;

    /* renamed from: c, reason: collision with root package name */
    public int f8764c;

    /* renamed from: d, reason: collision with root package name */
    public Object f8765d;

    public Im() {
        this.f8764c = 0;
        this.f8765d = new C1083pG[100];
    }

    public static final void t(int i6) {
        if ((i6 & 3) == 0) {
        } else {
            throw TA.d();
        }
    }

    public static final void u(int i6) {
        if ((i6 & 7) == 0) {
        } else {
            throw TA.d();
        }
    }

    public void A(QA qa) {
        int r5;
        int i6 = this.f8762a & 7;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (i6 != 0) {
            if (i6 == 2) {
                int j6 = abstractC1370vx.j() + abstractC1370vx.s();
                do {
                    qa.add(Boolean.valueOf(abstractC1370vx.b()));
                } while (abstractC1370vx.j() < j6);
                r(j6);
                return;
            }
            throw TA.a();
        }
        do {
            qa.add(Boolean.valueOf(abstractC1370vx.b()));
            if (!abstractC1370vx.a()) {
                r5 = abstractC1370vx.r();
            } else {
                return;
            }
        } while (r5 == this.f8762a);
        this.f8764c = r5;
    }

    public void B(QA qa) {
        int r5;
        if ((this.f8762a & 7) != 2) {
            throw TA.a();
        }
        do {
            qa.add(z());
            AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
            if (abstractC1370vx.a()) {
                return;
            } else {
                r5 = abstractC1370vx.r();
            }
        } while (r5 == this.f8762a);
        this.f8764c = r5;
    }

    public void C(QA qa) {
        int r5;
        int i6 = this.f8762a & 7;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (i6 != 1) {
            if (i6 == 2) {
                int s4 = abstractC1370vx.s();
                u(s4);
                int j6 = abstractC1370vx.j() + s4;
                do {
                    qa.add(Double.valueOf(abstractC1370vx.f()));
                } while (abstractC1370vx.j() < j6);
                return;
            }
            throw TA.a();
        }
        do {
            qa.add(Double.valueOf(abstractC1370vx.f()));
            if (!abstractC1370vx.a()) {
                r5 = abstractC1370vx.r();
            } else {
                return;
            }
        } while (r5 == this.f8762a);
        this.f8764c = r5;
    }

    public void D(QA qa) {
        int r5;
        int i6;
        boolean z5 = qa instanceof KA;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (z5) {
            KA ka = (KA) qa;
            int i7 = this.f8762a & 7;
            if (i7 != 0) {
                if (i7 == 2) {
                    int j6 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        ka.e(abstractC1370vx.m());
                    } while (abstractC1370vx.j() < j6);
                    r(j6);
                    return;
                }
                throw TA.a();
            }
            do {
                ka.e(abstractC1370vx.m());
                if (!abstractC1370vx.a()) {
                    i6 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (i6 == this.f8762a);
        } else {
            int i8 = this.f8762a & 7;
            if (i8 != 0) {
                if (i8 == 2) {
                    int j7 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        qa.add(Integer.valueOf(abstractC1370vx.m()));
                    } while (abstractC1370vx.j() < j7);
                    r(j7);
                    return;
                }
                throw TA.a();
            }
            do {
                qa.add(Integer.valueOf(abstractC1370vx.m()));
                if (!abstractC1370vx.a()) {
                    r5 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (r5 == this.f8762a);
            i6 = r5;
        }
        this.f8764c = i6;
    }

    public void E(QA qa) {
        int r5;
        int i6;
        boolean z5 = qa instanceof KA;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (z5) {
            KA ka = (KA) qa;
            int i7 = this.f8762a & 7;
            if (i7 != 2) {
                if (i7 != 5) {
                    throw TA.a();
                }
                do {
                    ka.e(abstractC1370vx.n());
                    if (!abstractC1370vx.a()) {
                        i6 = abstractC1370vx.r();
                    } else {
                        return;
                    }
                } while (i6 == this.f8762a);
            } else {
                int s4 = abstractC1370vx.s();
                t(s4);
                int j6 = abstractC1370vx.j() + s4;
                do {
                    ka.e(abstractC1370vx.n());
                } while (abstractC1370vx.j() < j6);
                return;
            }
        } else {
            int i8 = this.f8762a & 7;
            if (i8 != 2) {
                if (i8 != 5) {
                    throw TA.a();
                }
                do {
                    qa.add(Integer.valueOf(abstractC1370vx.n()));
                    if (!abstractC1370vx.a()) {
                        r5 = abstractC1370vx.r();
                    } else {
                        return;
                    }
                } while (r5 == this.f8762a);
                i6 = r5;
            } else {
                int s5 = abstractC1370vx.s();
                t(s5);
                int j7 = abstractC1370vx.j() + s5;
                do {
                    qa.add(Integer.valueOf(abstractC1370vx.n()));
                } while (abstractC1370vx.j() < j7);
                return;
            }
        }
        this.f8764c = i6;
    }

    public void a(InterfaceC1795b interfaceC1795b) {
        Object obj;
        Object obj2;
        Object[] objArr = (Object[]) this.f8765d;
        int i6 = this.f8762a;
        int hashCode = interfaceC1795b.hashCode() * (-1640531527);
        int i7 = (hashCode ^ (hashCode >>> 16)) & i6;
        Object obj3 = objArr[i7];
        if (obj3 != null) {
            if (obj3.equals(interfaceC1795b)) {
                return;
            }
            do {
                i7 = (i7 + 1) & i6;
                obj2 = objArr[i7];
                if (obj2 == null) {
                }
            } while (!obj2.equals(interfaceC1795b));
            return;
        }
        objArr[i7] = interfaceC1795b;
        int i8 = this.f8763b + 1;
        this.f8763b = i8;
        if (i8 >= this.f8764c) {
            Object[] objArr2 = (Object[]) this.f8765d;
            int length = objArr2.length;
            int i9 = length << 1;
            int i10 = i9 - 1;
            Object[] objArr3 = new Object[i9];
            while (true) {
                int i11 = i8 - 1;
                if (i8 == 0) {
                    this.f8762a = i10;
                    this.f8764c = (int) (i9 * 0.75f);
                    this.f8765d = objArr3;
                    return;
                }
                do {
                    length--;
                    obj = objArr2[length];
                } while (obj == null);
                int hashCode2 = obj.hashCode() * (-1640531527);
                int i12 = (hashCode2 ^ (hashCode2 >>> 16)) & i10;
                if (objArr3[i12] == null) {
                    objArr3[i12] = objArr2[length];
                    i8 = i11;
                }
                do {
                    i12 = (i12 + 1) & i10;
                } while (objArr3[i12] != null);
                objArr3[i12] = objArr2[length];
                i8 = i11;
            }
        }
    }

    public void b(int i6, int i7, Object[] objArr) {
        int i8;
        Object obj;
        this.f8763b--;
        while (true) {
            int i9 = i6 + 1;
            while (true) {
                i8 = i9 & i7;
                obj = objArr[i8];
                if (obj == null) {
                    objArr[i6] = null;
                    return;
                }
                int hashCode = obj.hashCode() * (-1640531527);
                int i10 = (hashCode ^ (hashCode >>> 16)) & i7;
                if (i6 <= i8) {
                    if (i6 < i10 && i10 <= i8) {
                        i9 = i8 + 1;
                    }
                } else {
                    if (i6 >= i10 && i10 > i8) {
                        break;
                    }
                    i9 = i8 + 1;
                }
            }
            objArr[i6] = obj;
            i6 = i8;
        }
    }

    public void c(QA qa) {
        int r5;
        int i6;
        boolean z5 = qa instanceof YA;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (z5) {
            YA ya = (YA) qa;
            int i7 = this.f8762a & 7;
            if (i7 != 1) {
                if (i7 == 2) {
                    int s4 = abstractC1370vx.s();
                    u(s4);
                    int j6 = abstractC1370vx.j() + s4;
                    do {
                        ya.e(abstractC1370vx.t());
                    } while (abstractC1370vx.j() < j6);
                    return;
                }
                throw TA.a();
            }
            do {
                ya.e(abstractC1370vx.t());
                if (!abstractC1370vx.a()) {
                    i6 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (i6 == this.f8762a);
        } else {
            int i8 = this.f8762a & 7;
            if (i8 != 1) {
                if (i8 == 2) {
                    int s5 = abstractC1370vx.s();
                    u(s5);
                    int j7 = abstractC1370vx.j() + s5;
                    do {
                        qa.add(Long.valueOf(abstractC1370vx.t()));
                    } while (abstractC1370vx.j() < j7);
                    return;
                }
                throw TA.a();
            }
            do {
                qa.add(Long.valueOf(abstractC1370vx.t()));
                if (!abstractC1370vx.a()) {
                    r5 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (r5 == this.f8762a);
            i6 = r5;
        }
        this.f8764c = i6;
    }

    public void d(QA qa) {
        int r5;
        int i6 = this.f8762a & 7;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (i6 != 2) {
            if (i6 != 5) {
                throw TA.a();
            }
            do {
                qa.add(Float.valueOf(abstractC1370vx.h()));
                if (!abstractC1370vx.a()) {
                    r5 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (r5 == this.f8762a);
            this.f8764c = r5;
            return;
        }
        int s4 = abstractC1370vx.s();
        t(s4);
        int j6 = abstractC1370vx.j() + s4;
        do {
            qa.add(Float.valueOf(abstractC1370vx.h()));
        } while (abstractC1370vx.j() < j6);
    }

    public void e(QA qa, InterfaceC1122qB interfaceC1122qB, CA ca) {
        int r5;
        int i6 = this.f8762a;
        if ((i6 & 7) != 3) {
            throw TA.a();
        }
        do {
            JA a6 = interfaceC1122qB.a();
            p(a6, interfaceC1122qB, ca);
            interfaceC1122qB.b(a6);
            qa.add(a6);
            AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
            if (!abstractC1370vx.a() && this.f8764c == 0) {
                r5 = abstractC1370vx.r();
            } else {
                return;
            }
        } while (r5 == i6);
        this.f8764c = r5;
    }

    public void f(QA qa) {
        int r5;
        int i6;
        boolean z5 = qa instanceof KA;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (z5) {
            KA ka = (KA) qa;
            int i7 = this.f8762a & 7;
            if (i7 != 0) {
                if (i7 == 2) {
                    int j6 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        ka.e(abstractC1370vx.o());
                    } while (abstractC1370vx.j() < j6);
                    r(j6);
                    return;
                }
                throw TA.a();
            }
            do {
                ka.e(abstractC1370vx.o());
                if (!abstractC1370vx.a()) {
                    i6 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (i6 == this.f8762a);
        } else {
            int i8 = this.f8762a & 7;
            if (i8 != 0) {
                if (i8 == 2) {
                    int j7 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        qa.add(Integer.valueOf(abstractC1370vx.o()));
                    } while (abstractC1370vx.j() < j7);
                    r(j7);
                    return;
                }
                throw TA.a();
            }
            do {
                qa.add(Integer.valueOf(abstractC1370vx.o()));
                if (!abstractC1370vx.a()) {
                    r5 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (r5 == this.f8762a);
            i6 = r5;
        }
        this.f8764c = i6;
    }

    public void g(QA qa) {
        int r5;
        int i6;
        boolean z5 = qa instanceof YA;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (z5) {
            YA ya = (YA) qa;
            int i7 = this.f8762a & 7;
            if (i7 != 0) {
                if (i7 == 2) {
                    int j6 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        ya.e(abstractC1370vx.u());
                    } while (abstractC1370vx.j() < j6);
                    r(j6);
                    return;
                }
                throw TA.a();
            }
            do {
                ya.e(abstractC1370vx.u());
                if (!abstractC1370vx.a()) {
                    i6 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (i6 == this.f8762a);
        } else {
            int i8 = this.f8762a & 7;
            if (i8 != 0) {
                if (i8 == 2) {
                    int j7 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        qa.add(Long.valueOf(abstractC1370vx.u()));
                    } while (abstractC1370vx.j() < j7);
                    r(j7);
                    return;
                }
                throw TA.a();
            }
            do {
                qa.add(Long.valueOf(abstractC1370vx.u()));
                if (!abstractC1370vx.a()) {
                    r5 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (r5 == this.f8762a);
            i6 = r5;
        }
        this.f8764c = i6;
    }

    public void h(QA qa, InterfaceC1122qB interfaceC1122qB, CA ca) {
        int r5;
        int i6 = this.f8762a;
        if ((i6 & 7) != 2) {
            throw TA.a();
        }
        do {
            JA a6 = interfaceC1122qB.a();
            q(a6, interfaceC1122qB, ca);
            interfaceC1122qB.b(a6);
            qa.add(a6);
            AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
            if (!abstractC1370vx.a() && this.f8764c == 0) {
                r5 = abstractC1370vx.r();
            } else {
                return;
            }
        } while (r5 == i6);
        this.f8764c = r5;
    }

    public void i(QA qa) {
        int r5;
        int i6;
        boolean z5 = qa instanceof KA;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (z5) {
            KA ka = (KA) qa;
            int i7 = this.f8762a & 7;
            if (i7 != 2) {
                if (i7 != 5) {
                    throw TA.a();
                }
                do {
                    ka.e(abstractC1370vx.p());
                    if (!abstractC1370vx.a()) {
                        i6 = abstractC1370vx.r();
                    } else {
                        return;
                    }
                } while (i6 == this.f8762a);
            } else {
                int s4 = abstractC1370vx.s();
                t(s4);
                int j6 = abstractC1370vx.j() + s4;
                do {
                    ka.e(abstractC1370vx.p());
                } while (abstractC1370vx.j() < j6);
                return;
            }
        } else {
            int i8 = this.f8762a & 7;
            if (i8 != 2) {
                if (i8 != 5) {
                    throw TA.a();
                }
                do {
                    qa.add(Integer.valueOf(abstractC1370vx.p()));
                    if (!abstractC1370vx.a()) {
                        r5 = abstractC1370vx.r();
                    } else {
                        return;
                    }
                } while (r5 == this.f8762a);
                i6 = r5;
            } else {
                int s5 = abstractC1370vx.s();
                t(s5);
                int j7 = abstractC1370vx.j() + s5;
                do {
                    qa.add(Integer.valueOf(abstractC1370vx.p()));
                } while (abstractC1370vx.j() < j7);
                return;
            }
        }
        this.f8764c = i6;
    }

    public void j(QA qa) {
        int r5;
        int i6;
        boolean z5 = qa instanceof YA;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (z5) {
            YA ya = (YA) qa;
            int i7 = this.f8762a & 7;
            if (i7 != 1) {
                if (i7 == 2) {
                    int s4 = abstractC1370vx.s();
                    u(s4);
                    int j6 = abstractC1370vx.j() + s4;
                    do {
                        ya.e(abstractC1370vx.v());
                    } while (abstractC1370vx.j() < j6);
                    return;
                }
                throw TA.a();
            }
            do {
                ya.e(abstractC1370vx.v());
                if (!abstractC1370vx.a()) {
                    i6 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (i6 == this.f8762a);
        } else {
            int i8 = this.f8762a & 7;
            if (i8 != 1) {
                if (i8 == 2) {
                    int s5 = abstractC1370vx.s();
                    u(s5);
                    int j7 = abstractC1370vx.j() + s5;
                    do {
                        qa.add(Long.valueOf(abstractC1370vx.v()));
                    } while (abstractC1370vx.j() < j7);
                    return;
                }
                throw TA.a();
            }
            do {
                qa.add(Long.valueOf(abstractC1370vx.v()));
                if (!abstractC1370vx.a()) {
                    r5 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (r5 == this.f8762a);
            i6 = r5;
        }
        this.f8764c = i6;
    }

    public void k(QA qa) {
        int r5;
        int i6;
        boolean z5 = qa instanceof KA;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (z5) {
            KA ka = (KA) qa;
            int i7 = this.f8762a & 7;
            if (i7 != 0) {
                if (i7 == 2) {
                    int j6 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        ka.e(abstractC1370vx.q());
                    } while (abstractC1370vx.j() < j6);
                    r(j6);
                    return;
                }
                throw TA.a();
            }
            do {
                ka.e(abstractC1370vx.q());
                if (!abstractC1370vx.a()) {
                    i6 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (i6 == this.f8762a);
        } else {
            int i8 = this.f8762a & 7;
            if (i8 != 0) {
                if (i8 == 2) {
                    int j7 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        qa.add(Integer.valueOf(abstractC1370vx.q()));
                    } while (abstractC1370vx.j() < j7);
                    r(j7);
                    return;
                }
                throw TA.a();
            }
            do {
                qa.add(Integer.valueOf(abstractC1370vx.q()));
                if (!abstractC1370vx.a()) {
                    r5 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (r5 == this.f8762a);
            i6 = r5;
        }
        this.f8764c = i6;
    }

    public void l(QA qa) {
        int r5;
        int i6;
        boolean z5 = qa instanceof YA;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (z5) {
            YA ya = (YA) qa;
            int i7 = this.f8762a & 7;
            if (i7 != 0) {
                if (i7 == 2) {
                    int j6 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        ya.e(abstractC1370vx.w());
                    } while (abstractC1370vx.j() < j6);
                    r(j6);
                    return;
                }
                throw TA.a();
            }
            do {
                ya.e(abstractC1370vx.w());
                if (!abstractC1370vx.a()) {
                    i6 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (i6 == this.f8762a);
        } else {
            int i8 = this.f8762a & 7;
            if (i8 != 0) {
                if (i8 == 2) {
                    int j7 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        qa.add(Long.valueOf(abstractC1370vx.w()));
                    } while (abstractC1370vx.j() < j7);
                    r(j7);
                    return;
                }
                throw TA.a();
            }
            do {
                qa.add(Long.valueOf(abstractC1370vx.w()));
                if (!abstractC1370vx.a()) {
                    r5 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (r5 == this.f8762a);
            i6 = r5;
        }
        this.f8764c = i6;
    }

    public void m(QA qa, boolean z5) {
        String z6;
        int r5;
        if ((this.f8762a & 7) != 2) {
            throw TA.a();
        }
        do {
            AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
            if (z5) {
                s(2);
                z6 = abstractC1370vx.A();
            } else {
                s(2);
                z6 = abstractC1370vx.z();
            }
            qa.add(z6);
            if (abstractC1370vx.a()) {
                return;
            } else {
                r5 = abstractC1370vx.r();
            }
        } while (r5 == this.f8762a);
        this.f8764c = r5;
    }

    public void n(QA qa) {
        int r5;
        int i6;
        boolean z5 = qa instanceof KA;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (z5) {
            KA ka = (KA) qa;
            int i7 = this.f8762a & 7;
            if (i7 != 0) {
                if (i7 == 2) {
                    int j6 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        ka.e(abstractC1370vx.s());
                    } while (abstractC1370vx.j() < j6);
                    r(j6);
                    return;
                }
                throw TA.a();
            }
            do {
                ka.e(abstractC1370vx.s());
                if (!abstractC1370vx.a()) {
                    i6 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (i6 == this.f8762a);
        } else {
            int i8 = this.f8762a & 7;
            if (i8 != 0) {
                if (i8 == 2) {
                    int j7 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        qa.add(Integer.valueOf(abstractC1370vx.s()));
                    } while (abstractC1370vx.j() < j7);
                    r(j7);
                    return;
                }
                throw TA.a();
            }
            do {
                qa.add(Integer.valueOf(abstractC1370vx.s()));
                if (!abstractC1370vx.a()) {
                    r5 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (r5 == this.f8762a);
            i6 = r5;
        }
        this.f8764c = i6;
    }

    public void o(QA qa) {
        int r5;
        int i6;
        boolean z5 = qa instanceof YA;
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        if (z5) {
            YA ya = (YA) qa;
            int i7 = this.f8762a & 7;
            if (i7 != 0) {
                if (i7 == 2) {
                    int j6 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        ya.e(abstractC1370vx.x());
                    } while (abstractC1370vx.j() < j6);
                    r(j6);
                    return;
                }
                throw TA.a();
            }
            do {
                ya.e(abstractC1370vx.x());
                if (!abstractC1370vx.a()) {
                    i6 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (i6 == this.f8762a);
        } else {
            int i8 = this.f8762a & 7;
            if (i8 != 0) {
                if (i8 == 2) {
                    int j7 = abstractC1370vx.j() + abstractC1370vx.s();
                    do {
                        qa.add(Long.valueOf(abstractC1370vx.x()));
                    } while (abstractC1370vx.j() < j7);
                    r(j7);
                    return;
                }
                throw TA.a();
            }
            do {
                qa.add(Long.valueOf(abstractC1370vx.x()));
                if (!abstractC1370vx.a()) {
                    r5 = abstractC1370vx.r();
                } else {
                    return;
                }
            } while (r5 == this.f8762a);
            i6 = r5;
        }
        this.f8764c = i6;
    }

    public void p(Object obj, InterfaceC1122qB interfaceC1122qB, CA ca) {
        int i6 = this.f8763b;
        this.f8763b = ((this.f8762a >>> 3) << 3) | 4;
        try {
            interfaceC1122qB.d(obj, this, ca);
            if (this.f8762a == this.f8763b) {
            } else {
                throw TA.d();
            }
        } finally {
            this.f8763b = i6;
        }
    }

    public void q(Object obj, InterfaceC1122qB interfaceC1122qB, CA ca) {
        AbstractC1370vx abstractC1370vx = (AbstractC1370vx) this.f8765d;
        int s4 = abstractC1370vx.s();
        if (abstractC1370vx.f15083a < 100) {
            int l2 = abstractC1370vx.l(s4);
            abstractC1370vx.f15083a++;
            interfaceC1122qB.d(obj, this, ca);
            abstractC1370vx.B();
            abstractC1370vx.f15083a--;
            abstractC1370vx.C(l2);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public void r(int i6) {
        if (((AbstractC1370vx) this.f8765d).j() == i6) {
        } else {
            throw TA.e();
        }
    }

    public void s(int i6) {
        if ((this.f8762a & 7) == i6) {
        } else {
            throw TA.a();
        }
    }

    public long v() {
        int i6 = this.f8763b;
        if (i6 != 0) {
            int i7 = this.f8762a;
            long j6 = ((long[]) this.f8765d)[i7];
            this.f8762a = (i7 + 1) & this.f8764c;
            this.f8763b = i6 - 1;
            return j6;
        }
        throw new NoSuchElementException();
    }

    public int w() {
        int i6 = this.f8764c;
        if (i6 != 0) {
            this.f8762a = i6;
            this.f8764c = 0;
        } else {
            i6 = ((AbstractC1370vx) this.f8765d).r();
            this.f8762a = i6;
        }
        if (i6 != 0 && i6 != this.f8763b) {
            return i6 >>> 3;
        }
        return Integer.MAX_VALUE;
    }

    public synchronized void x(int i6) {
        int i7 = this.f8762a;
        this.f8762a = i6;
        if (i6 < i7) {
            y();
        }
    }

    public synchronized void y() {
        int i6 = this.f8762a;
        int i7 = AbstractC1230sp.f14158a;
        int max = Math.max(0, ((i6 + 65535) / 65536) - this.f8763b);
        int i8 = this.f8764c;
        if (max >= i8) {
            return;
        }
        Arrays.fill((C1083pG[]) this.f8765d, max, i8, (Object) null);
        this.f8764c = max;
    }

    public AbstractC1296uA z() {
        s(2);
        return ((AbstractC1370vx) this.f8765d).y();
    }

    public Im(AbstractC1370vx abstractC1370vx) {
        this.f8764c = 0;
        Charset charset = RA.f9955a;
        if (abstractC1370vx == null) {
            throw new NullPointerException("input");
        }
        this.f8765d = abstractC1370vx;
        abstractC1370vx.f15084b = this;
    }

    public Im(int i6, int i7, int i8, String str) {
        this.f8762a = i6;
        this.f8765d = str;
        this.f8763b = i7;
        this.f8764c = i8;
    }
}
