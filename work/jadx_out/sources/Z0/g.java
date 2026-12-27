package Z0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n1.C1971a;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4205a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f4206b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.g f4207c;

    /* renamed from: d, reason: collision with root package name */
    public Object f4208d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f4209f;
    public Class g;

    /* renamed from: h, reason: collision with root package name */
    public l f4210h;

    /* renamed from: i, reason: collision with root package name */
    public X0.i f4211i;

    /* renamed from: j, reason: collision with root package name */
    public s1.c f4212j;

    /* renamed from: k, reason: collision with root package name */
    public Class f4213k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f4214l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4215m;

    /* renamed from: n, reason: collision with root package name */
    public X0.f f4216n;

    /* renamed from: o, reason: collision with root package name */
    public com.bumptech.glide.h f4217o;

    /* renamed from: p, reason: collision with root package name */
    public k f4218p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f4219q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f4220r;

    public final ArrayList a() {
        boolean z5 = this.f4215m;
        ArrayList arrayList = this.f4206b;
        if (!z5) {
            this.f4215m = true;
            arrayList.clear();
            ArrayList b2 = b();
            int size = b2.size();
            for (int i6 = 0; i6 < size; i6++) {
                d1.r rVar = (d1.r) b2.get(i6);
                if (!arrayList.contains(rVar.f21084a)) {
                    arrayList.add(rVar.f21084a);
                }
                int i7 = 0;
                while (true) {
                    List list = rVar.f21085b;
                    if (i7 < list.size()) {
                        if (!arrayList.contains(list.get(i7))) {
                            arrayList.add(list.get(i7));
                        }
                        i7++;
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z5 = this.f4214l;
        ArrayList arrayList = this.f4205a;
        if (!z5) {
            this.f4214l = true;
            arrayList.clear();
            List g = this.f4207c.b().g(this.f4208d);
            int size = g.size();
            for (int i6 = 0; i6 < size; i6++) {
                d1.r a6 = ((d1.s) g.get(i6)).a(this.f4208d, this.e, this.f4209f, this.f4211i);
                if (a6 != null) {
                    arrayList.add(a6);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final x c(Class cls) {
        x xVar;
        Class cls2;
        com.bumptech.glide.j b2 = this.f4207c.b();
        Class cls3 = this.g;
        Class cls4 = this.f4213k;
        n1.b bVar = b2.f6801i;
        s1.k kVar = (s1.k) bVar.f23120b.getAndSet(null);
        s1.k kVar2 = kVar;
        if (kVar == null) {
            kVar2 = new Object();
        }
        kVar2.f23990a = cls;
        kVar2.f23991b = cls3;
        kVar2.f23992c = cls4;
        synchronized (bVar.f23119a) {
            xVar = (x) bVar.f23119a.get(kVar2);
        }
        bVar.f23120b.set(kVar2);
        b2.f6801i.getClass();
        if (n1.b.f23118c.equals(xVar)) {
            return null;
        }
        if (xVar == null) {
            x xVar2 = null;
            ArrayList e = b2.e(cls, cls3, cls4);
            if (e.isEmpty()) {
                cls2 = cls;
            } else {
                cls2 = cls;
                xVar2 = new x(cls2, cls3, cls4, e, b2.f6802j);
            }
            x xVar3 = xVar2;
            b2.f6801i.a(cls2, cls3, cls4, xVar3);
            return xVar3;
        }
        return xVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        r1 = r5.f23117b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final X0.b d(Object obj) {
        X0.b bVar;
        androidx.media.j jVar = this.f4207c.b().f6796b;
        Class<?> cls = obj.getClass();
        synchronized (jVar) {
            ArrayList arrayList = (ArrayList) jVar.f6352l;
            int size = arrayList.size();
            int i6 = 0;
            while (true) {
                if (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    C1971a c1971a = (C1971a) obj2;
                    if (c1971a.f23116a.isAssignableFrom(cls)) {
                        break;
                    }
                } else {
                    bVar = null;
                    break;
                }
            }
        }
        if (bVar != null) {
            return bVar;
        }
        throw new RuntimeException("Failed to find source encoder for data class: " + obj.getClass());
    }

    public final X0.m e(Class cls) {
        X0.m mVar = (X0.m) this.f4212j.get(cls);
        if (mVar == null) {
            Iterator it = ((Z2.k) this.f4212j.entrySet()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    mVar = (X0.m) entry.getValue();
                    break;
                }
            }
        }
        if (mVar == null) {
            if (this.f4212j.isEmpty() && this.f4219q) {
                throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
            }
            return f1.d.f21357b;
        }
        return mVar;
    }
}
