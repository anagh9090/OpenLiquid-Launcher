package R4;

import P4.AbstractC0103k;
import P4.AbstractC0108p;
import P4.AbstractC0111t;
import P4.AbstractC0116y;
import P4.C0102j;
import P4.E;
import P4.b0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k0.AbstractC1854a;
import w4.C2209f;
import y4.InterfaceC2257c;

/* loaded from: classes.dex */
public final class f extends AbstractC0116y implements A4.d, InterfaceC2257c {

    /* renamed from: r, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2973r = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* renamed from: n, reason: collision with root package name */
    public final AbstractC0108p f2974n;

    /* renamed from: o, reason: collision with root package name */
    public final A4.c f2975o;

    /* renamed from: p, reason: collision with root package name */
    public Object f2976p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f2977q;

    public f(AbstractC0108p abstractC0108p, A4.c cVar) {
        super(-1);
        this.f2974n = abstractC0108p;
        this.f2975o = cVar;
        this.f2976p = a.f2966b;
        y4.h hVar = cVar.f166l;
        I4.d.b(hVar);
        this.f2977q = a.f(hVar);
    }

    @Override // P4.AbstractC0116y
    public final void a(Object obj, CancellationException cancellationException) {
        if (!(obj instanceof AbstractC0103k)) {
            return;
        }
        ((AbstractC0103k) obj).getClass();
        throw null;
    }

    @Override // A4.d
    public final A4.d c() {
        A4.c cVar = this.f2975o;
        if (AbstractC1854a.v(cVar)) {
            return cVar;
        }
        return null;
    }

    @Override // y4.InterfaceC2257c
    public final void d(Object obj) {
        Object c0102j;
        A4.c cVar = this.f2975o;
        y4.h hVar = cVar.f166l;
        I4.d.b(hVar);
        Throwable a6 = v4.d.a(obj);
        if (a6 == null) {
            c0102j = obj;
        } else {
            c0102j = new C0102j(a6, false);
        }
        AbstractC0108p abstractC0108p = this.f2974n;
        if (abstractC0108p.y()) {
            this.f2976p = c0102j;
            this.f2656m = 0;
            abstractC0108p.c(hVar, this);
            return;
        }
        E a7 = b0.a();
        if (a7.f2592m >= 4294967296L) {
            this.f2976p = c0102j;
            this.f2656m = 0;
            C2209f c2209f = a7.f2594o;
            if (c2209f == null) {
                c2209f = new C2209f();
                a7.f2594o = c2209f;
            }
            c2209f.addLast(this);
            return;
        }
        a7.B(true);
        try {
            y4.h hVar2 = cVar.f166l;
            I4.d.b(hVar2);
            Object g = a.g(hVar2, this.f2977q);
            try {
                cVar.d(obj);
                do {
                } while (a7.C());
            } finally {
                a.b(hVar2, g);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // y4.InterfaceC2257c
    public final y4.h getContext() {
        y4.h hVar = this.f2975o.f166l;
        I4.d.b(hVar);
        return hVar;
    }

    @Override // P4.AbstractC0116y
    public final Object h() {
        Object obj = this.f2976p;
        this.f2976p = a.f2966b;
        return obj;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f2974n + ", " + AbstractC0111t.g(this.f2975o) + ']';
    }

    @Override // P4.AbstractC0116y
    public final InterfaceC2257c b() {
        return this;
    }
}
