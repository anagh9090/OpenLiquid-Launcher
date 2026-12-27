package a3;

import P4.C0104l;
import com.google.android.gms.internal.ads.Up;
import e3.C1732a;
import e3.C1733b;
import java.lang.reflect.Type;
import java.util.Map;

/* renamed from: a3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0167e extends X2.j {

    /* renamed from: a, reason: collision with root package name */
    public final m f4619a;

    /* renamed from: b, reason: collision with root package name */
    public final m f4620b;

    /* renamed from: c, reason: collision with root package name */
    public final Z2.n f4621c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0165c f4622d;

    public C0167e(C0165c c0165c, D1.m mVar, Type type, X2.j jVar, Type type2, X2.j jVar2, Z2.n nVar) {
        this.f4622d = c0165c;
        this.f4619a = new m(mVar, jVar, type);
        this.f4620b = new m(mVar, jVar2, type2);
        this.f4621c = nVar;
    }

    @Override // X2.j
    public final Object a(C1732a c1732a) {
        int N5 = c1732a.N();
        if (N5 == 9) {
            c1732a.J();
            return null;
        }
        Map map = (Map) this.f4621c.v();
        m mVar = this.f4620b;
        m mVar2 = this.f4619a;
        X2.j jVar = (X2.j) mVar.f4646c;
        X2.j jVar2 = (X2.j) mVar2.f4646c;
        if (N5 == 1) {
            c1732a.a();
            while (c1732a.A()) {
                c1732a.a();
                Object a6 = jVar2.a(c1732a);
                if (map.put(a6, jVar.a(c1732a)) == null) {
                    c1732a.l();
                } else {
                    throw new C0104l("duplicate key: " + a6, 2);
                }
            }
            c1732a.l();
            return map;
        }
        c1732a.c();
        while (c1732a.A()) {
            com.bumptech.glide.manager.d.f6851l.getClass();
            int i6 = c1732a.f21305r;
            if (i6 == 0) {
                i6 = c1732a.j();
            }
            if (i6 == 13) {
                c1732a.f21305r = 9;
            } else if (i6 == 12) {
                c1732a.f21305r = 8;
            } else if (i6 == 14) {
                c1732a.f21305r = 10;
            } else {
                throw new IllegalStateException("Expected a name but was " + Up.v(c1732a.N()) + c1732a.C());
            }
            Object a7 = jVar2.a(c1732a);
            if (map.put(a7, jVar.a(c1732a)) != null) {
                throw new C0104l("duplicate key: " + a7, 2);
            }
        }
        c1732a.p();
        return map;
    }

    @Override // X2.j
    public final void b(C1733b c1733b, Object obj) {
        Map map = (Map) obj;
        if (map == null) {
            c1733b.A();
            return;
        }
        this.f4622d.getClass();
        m mVar = this.f4620b;
        c1733b.g();
        for (Map.Entry entry : map.entrySet()) {
            c1733b.y(String.valueOf(entry.getKey()));
            mVar.b(c1733b, entry.getValue());
        }
        c1733b.p();
    }
}
