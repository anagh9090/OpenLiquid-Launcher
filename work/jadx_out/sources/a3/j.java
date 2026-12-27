package a3;

import P4.C0104l;
import c3.AbstractC0230c;
import e3.C1732a;
import e3.C1733b;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public abstract class j extends X2.j {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f4639a;

    public j(LinkedHashMap linkedHashMap) {
        this.f4639a = linkedHashMap;
    }

    @Override // X2.j
    public final Object a(C1732a c1732a) {
        if (c1732a.N() == 9) {
            c1732a.J();
            return null;
        }
        Object c6 = c();
        try {
            c1732a.c();
            while (c1732a.A()) {
                C0171i c0171i = (C0171i) this.f4639a.get(c1732a.H());
                if (c0171i != null && c0171i.e) {
                    e(c6, c1732a, c0171i);
                }
                c1732a.T();
            }
            c1732a.p();
            return d(c6);
        } catch (IllegalAccessException e) {
            com.bumptech.glide.d dVar = AbstractC0230c.f6734a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        } catch (IllegalStateException e4) {
            throw new C0104l(2, e4);
        }
    }

    @Override // X2.j
    public final void b(C1733b c1733b, Object obj) {
        if (obj == null) {
            c1733b.A();
            return;
        }
        c1733b.g();
        try {
            Iterator it = this.f4639a.values().iterator();
            while (it.hasNext()) {
                ((C0171i) it.next()).a(c1733b, obj);
            }
            c1733b.p();
        } catch (IllegalAccessException e) {
            com.bumptech.glide.d dVar = AbstractC0230c.f6734a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        }
    }

    public abstract Object c();

    public abstract Object d(Object obj);

    public abstract void e(Object obj, C1732a c1732a, C0171i c0171i);
}
