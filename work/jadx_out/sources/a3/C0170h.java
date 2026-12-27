package a3;

import com.google.android.gms.internal.ads.Up;
import com.google.gson.reflect.TypeToken;
import e3.C1732a;
import e3.C1733b;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: a3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0170h extends X2.j {

    /* renamed from: b, reason: collision with root package name */
    public static final C0163a f4627b = new C0163a(2);

    /* renamed from: a, reason: collision with root package name */
    public final D1.m f4628a;

    public C0170h(D1.m mVar) {
        this.f4628a = mVar;
    }

    @Override // X2.j
    public final Object a(C1732a c1732a) {
        Object arrayList;
        String str;
        Serializable arrayList2;
        boolean z5;
        int N5 = c1732a.N();
        int a6 = u.f.a(N5);
        if (a6 != 0) {
            if (a6 != 2) {
                arrayList = null;
            } else {
                c1732a.c();
                arrayList = new Z2.m(true);
            }
        } else {
            c1732a.a();
            arrayList = new ArrayList();
        }
        if (arrayList == null) {
            return c(c1732a, N5);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c1732a.A()) {
                if (arrayList instanceof Map) {
                    str = c1732a.H();
                } else {
                    str = null;
                }
                int N6 = c1732a.N();
                int a7 = u.f.a(N6);
                if (a7 != 0) {
                    if (a7 != 2) {
                        arrayList2 = null;
                    } else {
                        c1732a.c();
                        arrayList2 = new Z2.m(true);
                    }
                } else {
                    c1732a.a();
                    arrayList2 = new ArrayList();
                }
                if (arrayList2 != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (arrayList2 == null) {
                    arrayList2 = c(c1732a, N6);
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(str, arrayList2);
                }
                if (z5) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    c1732a.l();
                } else {
                    c1732a.p();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }

    @Override // X2.j
    public final void b(C1733b c1733b, Object obj) {
        if (obj == null) {
            c1733b.A();
            return;
        }
        Class<?> cls = obj.getClass();
        D1.m mVar = this.f4628a;
        mVar.getClass();
        X2.j e = mVar.e(TypeToken.get((Class) cls));
        if (e instanceof C0170h) {
            c1733b.g();
            c1733b.p();
        } else {
            e.b(c1733b, obj);
        }
    }

    public final Serializable c(C1732a c1732a, int i6) {
        int a6 = u.f.a(i6);
        if (a6 != 5) {
            if (a6 != 6) {
                if (a6 != 7) {
                    if (a6 == 8) {
                        c1732a.J();
                        return null;
                    }
                    throw new IllegalStateException("Unexpected token: ".concat(Up.v(i6)));
                }
                return Boolean.valueOf(c1732a.D());
            }
            return Double.valueOf(c1732a.E());
        }
        return c1732a.L();
    }
}
