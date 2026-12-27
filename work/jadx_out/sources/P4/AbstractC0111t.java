package P4;

import B1.C0016f0;
import k0.AbstractC1854a;
import y4.C2258d;
import y4.InterfaceC2257c;
import y4.InterfaceC2260f;
import z4.EnumC2273a;

/* renamed from: P4.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0111t {

    /* renamed from: a, reason: collision with root package name */
    public static final C0016f0 f2647a = new C0016f0("CLOSED_EMPTY");

    /* renamed from: b, reason: collision with root package name */
    public static final C0016f0 f2648b = new C0016f0("COMPLETING_ALREADY");

    /* renamed from: c, reason: collision with root package name */
    public static final C0016f0 f2649c = new C0016f0("COMPLETING_WAITING_CHILDREN");

    /* renamed from: d, reason: collision with root package name */
    public static final C0016f0 f2650d = new C0016f0("COMPLETING_RETRY");
    public static final C0016f0 e = new C0016f0("TOO_LATE_TO_CANCEL");

    /* renamed from: f, reason: collision with root package name */
    public static final C0016f0 f2651f = new C0016f0("SEALED");
    public static final B g = new B(false);

    /* renamed from: h, reason: collision with root package name */
    public static final B f2652h = new B(true);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [y4.h] */
    public static final R4.c a(AbstractC0108p abstractC0108p) {
        InterfaceC2260f j6 = abstractC0108p.j(C0109q.f2646l);
        AbstractC0108p abstractC0108p2 = abstractC0108p;
        if (j6 == null) {
            abstractC0108p2 = c2.a.U(abstractC0108p, new P());
        }
        return new R4.c(abstractC0108p2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [P4.a, y4.c, P4.w, java.lang.Object] */
    public static C0114w b(R4.c cVar, H4.p pVar) {
        y4.h g5;
        y4.i iVar = y4.i.f25139k;
        Boolean bool = Boolean.FALSE;
        C0105m c0105m = C0105m.f2639m;
        y4.h hVar = cVar.f2970k;
        boolean booleanValue = ((Boolean) hVar.l(bool, c0105m)).booleanValue();
        boolean booleanValue2 = bool.booleanValue();
        int i6 = 2;
        if (!booleanValue && !booleanValue2) {
            g5 = hVar.g(iVar);
        } else {
            g5 = ((y4.h) hVar.l(iVar, new C0105m(i6, 1))).g(iVar);
        }
        S4.d dVar = AbstractC0117z.f2657a;
        if (g5 != dVar && g5.j(C2258d.f25138k) == null) {
            g5 = g5.g(dVar);
        }
        ?? abstractC0093a = new AbstractC0093a(g5, true);
        int a6 = u.f.a(1);
        v4.f fVar = v4.f.f24398b;
        if (a6 != 0) {
            if (a6 != 1) {
                if (a6 != 2) {
                    if (a6 == 3) {
                        try {
                            y4.h hVar2 = abstractC0093a.f2618m;
                            Object g6 = R4.a.g(hVar2, null);
                            try {
                                I4.j.a(pVar);
                                Object e4 = pVar.e(abstractC0093a, abstractC0093a);
                                if (e4 != EnumC2273a.f25177k) {
                                    abstractC0093a.d(e4);
                                    return abstractC0093a;
                                }
                            } finally {
                                R4.a.b(hVar2, g6);
                            }
                        } catch (Throwable th) {
                        }
                    } else {
                        throw new C0104l(12);
                    }
                } else {
                    com.bumptech.glide.d.D(((A4.a) pVar).a(abstractC0093a, abstractC0093a)).d(fVar);
                }
            }
            return abstractC0093a;
        }
        try {
            R4.a.c(fVar, com.bumptech.glide.d.D(((A4.a) pVar).a(abstractC0093a, abstractC0093a)));
            return abstractC0093a;
        } finally {
            abstractC0093a.d(com.bumptech.glide.e.s(th));
        }
    }

    public static final String c(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final void d(y4.h hVar, Throwable th) {
        try {
            Q4.b bVar = (Q4.b) hVar.j(C0109q.f2645k);
            if (bVar != null) {
                bVar.c(th);
            } else {
                R4.a.a(hVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                com.bumptech.glide.d.a(runtimeException, th);
                th = runtimeException;
            }
            R4.a.a(hVar, th);
        }
    }

    public static /* synthetic */ A e(M m5, Q q5, int i6) {
        boolean z5;
        boolean z6 = true;
        if ((i6 & 1) != 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if ((i6 & 2) == 0) {
            z6 = false;
        }
        return ((V) m5).v(z5, z6, q5);
    }

    public static final void f(C0096d c0096d, InterfaceC2257c interfaceC2257c, boolean z5) {
        Object f6;
        Object obj = C0096d.f2624q.get(c0096d);
        Throwable e4 = c0096d.e(obj);
        if (e4 != null) {
            f6 = com.bumptech.glide.e.s(e4);
        } else {
            f6 = c0096d.f(obj);
        }
        if (z5) {
            I4.d.c(interfaceC2257c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            R4.f fVar = (R4.f) interfaceC2257c;
            A4.c cVar = fVar.f2975o;
            y4.h hVar = cVar.f166l;
            I4.d.b(hVar);
            Object g5 = R4.a.g(hVar, fVar.f2977q);
            if (g5 != R4.a.e) {
                h(cVar, hVar);
            }
            try {
                cVar.d(f6);
                return;
            } finally {
                R4.a.b(hVar, g5);
            }
        }
        interfaceC2257c.d(f6);
    }

    public static final String g(InterfaceC2257c interfaceC2257c) {
        Object s4;
        if (interfaceC2257c instanceof R4.f) {
            return interfaceC2257c.toString();
        }
        try {
            s4 = interfaceC2257c + '@' + c(interfaceC2257c);
        } catch (Throwable th) {
            s4 = com.bumptech.glide.e.s(th);
        }
        if (v4.d.a(s4) != null) {
            s4 = interfaceC2257c.getClass().getName() + '@' + c(interfaceC2257c);
        }
        return (String) s4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [A4.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [A4.d] */
    /* JADX WARN: Type inference failed for: r1v2, types: [A4.d] */
    public static final void h(A4.c cVar, y4.h hVar) {
        if (!AbstractC1854a.v(cVar) || hVar.j(d0.f2628k) == null) {
            return;
        }
        do {
            cVar = cVar.c();
        } while (cVar != 0);
    }
}
