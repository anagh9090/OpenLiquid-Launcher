package a3;

import P4.C0104l;
import c3.AbstractC0230c;
import e3.C1732a;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class k extends j {

    /* renamed from: b, reason: collision with root package name */
    public final Z2.n f4640b;

    public k(Z2.n nVar, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.f4640b = nVar;
    }

    @Override // a3.j
    public final Object c() {
        return this.f4640b.v();
    }

    @Override // a3.j
    public final void e(Object obj, C1732a c1732a, C0171i c0171i) {
        Object a6 = c0171i.f4634h.a(c1732a);
        if (a6 == null && c0171i.f4637k) {
            return;
        }
        Field field = c0171i.f4630b;
        if (!c0171i.f4638l) {
            field.set(obj, a6);
            return;
        }
        throw new C0104l("Cannot set value of 'static final' " + AbstractC0230c.d(field, false), 2);
    }

    @Override // a3.j
    public final Object d(Object obj) {
        return obj;
    }
}
