package a3;

import P4.C0104l;
import e3.C1732a;
import e3.C1733b;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: a3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0164b extends X2.j {

    /* renamed from: d, reason: collision with root package name */
    public static final C0163a f4611d = new C0163a(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4612a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4613b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4614c;

    public C0164b(D1.m mVar, X2.j jVar, Class cls) {
        this.f4613b = new m(mVar, jVar, cls);
        this.f4614c = cls;
    }

    @Override // X2.j
    public final Object a(C1732a c1732a) {
        switch (this.f4612a) {
            case 0:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                c1732a.a();
                while (c1732a.A()) {
                    arrayList.add(((X2.j) ((m) this.f4613b).f4646c).a(c1732a));
                }
                c1732a.l();
                int size = arrayList.size();
                Class cls = (Class) this.f4614c;
                if (cls.isPrimitive()) {
                    Object newInstance = Array.newInstance((Class<?>) cls, size);
                    for (int i6 = 0; i6 < size; i6++) {
                        Array.set(newInstance, i6, arrayList.get(i6));
                    }
                    return newInstance;
                }
                return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
            case 1:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                Collection collection = (Collection) ((Z2.n) this.f4614c).v();
                c1732a.a();
                while (c1732a.A()) {
                    collection.add(((X2.j) ((m) this.f4613b).f4646c).a(c1732a));
                }
                c1732a.l();
                return collection;
            default:
                Object a6 = ((X2.j) ((n) this.f4613b).f4650m).a(c1732a);
                if (a6 != null) {
                    Class cls2 = (Class) this.f4614c;
                    if (!cls2.isInstance(a6)) {
                        throw new C0104l("Expected a " + cls2.getName() + " but was " + a6.getClass().getName() + "; at path " + c1732a.z(true), 2);
                    }
                }
                return a6;
        }
    }

    @Override // X2.j
    public final void b(C1733b c1733b, Object obj) {
        switch (this.f4612a) {
            case 0:
                if (obj == null) {
                    c1733b.A();
                    return;
                }
                c1733b.c();
                int length = Array.getLength(obj);
                for (int i6 = 0; i6 < length; i6++) {
                    ((m) this.f4613b).b(c1733b, Array.get(obj, i6));
                }
                c1733b.l();
                return;
            case 1:
                Collection collection = (Collection) obj;
                if (collection == null) {
                    c1733b.A();
                    return;
                }
                c1733b.c();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    ((m) this.f4613b).b(c1733b, it.next());
                }
                c1733b.l();
                return;
            default:
                ((X2.j) ((n) this.f4613b).f4650m).b(c1733b, obj);
                return;
        }
    }

    public C0164b(D1.m mVar, Type type, X2.j jVar, Z2.n nVar) {
        this.f4613b = new m(mVar, jVar, type);
        this.f4614c = nVar;
    }

    public C0164b(n nVar, Class cls) {
        this.f4613b = nVar;
        this.f4614c = cls;
    }
}
