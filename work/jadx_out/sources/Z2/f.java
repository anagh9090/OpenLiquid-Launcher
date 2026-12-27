package Z2;

import a3.C0165c;
import com.google.gson.reflect.TypeToken;
import e3.C1732a;
import e3.C1733b;
import java.util.List;

/* loaded from: classes.dex */
public final class f extends X2.j {

    /* renamed from: a, reason: collision with root package name */
    public X2.j f4342a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f4343b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4344c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ D1.m f4345d;
    public final /* synthetic */ TypeToken e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f4346f;

    public f(g gVar, boolean z5, boolean z6, D1.m mVar, TypeToken typeToken) {
        this.f4346f = gVar;
        this.f4343b = z5;
        this.f4344c = z6;
        this.f4345d = mVar;
        this.e = typeToken;
    }

    @Override // X2.j
    public final Object a(C1732a c1732a) {
        if (this.f4343b) {
            c1732a.T();
            return null;
        }
        X2.j jVar = this.f4342a;
        if (jVar == null) {
            TypeToken typeToken = this.e;
            D1.m mVar = this.f4345d;
            List<X2.k> list = (List) mVar.f878q;
            X2.k kVar = this.f4346f;
            if (!list.contains(kVar)) {
                kVar = (C0165c) mVar.f877p;
            }
            boolean z5 = false;
            for (X2.k kVar2 : list) {
                if (!z5) {
                    if (kVar2 == kVar) {
                        z5 = true;
                    }
                } else {
                    X2.j a6 = kVar2.a(mVar, typeToken);
                    if (a6 != null) {
                        this.f4342a = a6;
                        jVar = a6;
                    }
                }
            }
            throw new IllegalArgumentException("GSON cannot serialize " + typeToken);
        }
        return jVar.a(c1732a);
    }

    @Override // X2.j
    public final void b(C1733b c1733b, Object obj) {
        if (this.f4344c) {
            c1733b.A();
            return;
        }
        X2.j jVar = this.f4342a;
        if (jVar == null) {
            TypeToken typeToken = this.e;
            D1.m mVar = this.f4345d;
            List<X2.k> list = (List) mVar.f878q;
            X2.k kVar = this.f4346f;
            if (!list.contains(kVar)) {
                kVar = (C0165c) mVar.f877p;
            }
            boolean z5 = false;
            for (X2.k kVar2 : list) {
                if (!z5) {
                    if (kVar2 == kVar) {
                        z5 = true;
                    }
                } else {
                    X2.j a6 = kVar2.a(mVar, typeToken);
                    if (a6 != null) {
                        this.f4342a = a6;
                        jVar = a6;
                    }
                }
            }
            throw new IllegalArgumentException("GSON cannot serialize " + typeToken);
        }
        jVar.b(c1733b, obj);
    }
}
