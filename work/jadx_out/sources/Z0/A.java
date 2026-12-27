package Z0;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import r.C2039e;

/* loaded from: classes.dex */
public final class A implements f, com.bumptech.glide.load.data.d {

    /* renamed from: k, reason: collision with root package name */
    public final i f4167k;

    /* renamed from: l, reason: collision with root package name */
    public final g f4168l;

    /* renamed from: m, reason: collision with root package name */
    public int f4169m;

    /* renamed from: n, reason: collision with root package name */
    public int f4170n = -1;

    /* renamed from: o, reason: collision with root package name */
    public X0.f f4171o;

    /* renamed from: p, reason: collision with root package name */
    public List f4172p;

    /* renamed from: q, reason: collision with root package name */
    public int f4173q;

    /* renamed from: r, reason: collision with root package name */
    public volatile d1.r f4174r;

    /* renamed from: s, reason: collision with root package name */
    public File f4175s;

    /* renamed from: t, reason: collision with root package name */
    public B f4176t;

    public A(g gVar, i iVar) {
        this.f4168l = gVar;
        this.f4167k = iVar;
    }

    @Override // Z0.f
    public final boolean b() {
        List list;
        boolean z5;
        List list2;
        ArrayList a6 = this.f4168l.a();
        if (a6.isEmpty()) {
            return false;
        }
        g gVar = this.f4168l;
        com.bumptech.glide.j b2 = gVar.f4207c.b();
        Class<?> cls = gVar.f4208d.getClass();
        Class cls2 = gVar.g;
        Class cls3 = gVar.f4213k;
        m2.h hVar = b2.f6800h;
        s1.k kVar = (s1.k) ((AtomicReference) hVar.f22687l).getAndSet(null);
        if (kVar == null) {
            kVar = new s1.k(cls, cls2, cls3);
        } else {
            kVar.f23990a = cls;
            kVar.f23991b = cls2;
            kVar.f23992c = cls3;
        }
        synchronized (((C2039e) hVar.f22688m)) {
            list = (List) ((C2039e) hVar.f22688m).get(kVar);
        }
        ((AtomicReference) hVar.f22687l).set(kVar);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList a7 = b2.f6795a.a(cls);
            int size = a7.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = a7.get(i6);
                i6++;
                ArrayList I5 = b2.f6797c.I((Class) obj, cls2);
                int size2 = I5.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = I5.get(i7);
                    i7++;
                    Class cls4 = (Class) obj2;
                    if (!b2.f6799f.d(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            z5 = false;
            b2.f6800h.a0(cls, cls2, cls3, Collections.unmodifiableList(arrayList));
            list2 = arrayList;
        } else {
            z5 = false;
            list2 = list;
        }
        if (list2.isEmpty()) {
            if (!File.class.equals(this.f4168l.f4213k)) {
                throw new IllegalStateException("Failed to find any load path from " + this.f4168l.f4208d.getClass() + " to " + this.f4168l.f4213k);
            }
            return z5;
        }
        while (true) {
            List list3 = this.f4172p;
            if (list3 != null && this.f4173q < list3.size()) {
                this.f4174r = null;
                boolean z6 = false;
                while (!z6 && this.f4173q < this.f4172p.size()) {
                    List list4 = this.f4172p;
                    int i8 = this.f4173q;
                    this.f4173q = i8 + 1;
                    d1.s sVar = (d1.s) list4.get(i8);
                    File file = this.f4175s;
                    g gVar2 = this.f4168l;
                    this.f4174r = sVar.a(file, gVar2.e, gVar2.f4209f, gVar2.f4211i);
                    if (this.f4174r != null && this.f4168l.c(this.f4174r.f21086c.a()) != null) {
                        this.f4174r.f21086c.d(this.f4168l.f4217o, this);
                        z6 = true;
                    }
                }
                return z6;
            }
            int i9 = this.f4170n + 1;
            this.f4170n = i9;
            if (i9 >= list2.size()) {
                int i10 = this.f4169m + 1;
                this.f4169m = i10;
                if (i10 >= a6.size()) {
                    return z5;
                }
                this.f4170n = 0;
            }
            X0.f fVar = (X0.f) a6.get(this.f4169m);
            Class cls5 = (Class) list2.get(this.f4170n);
            X0.m e = this.f4168l.e(cls5);
            g gVar3 = this.f4168l;
            this.f4176t = new B(gVar3.f4207c.f6782a, fVar, gVar3.f4216n, gVar3.e, gVar3.f4209f, e, cls5, gVar3.f4211i);
            File i11 = gVar3.f4210h.a().i(this.f4176t);
            this.f4175s = i11;
            if (i11 != null) {
                this.f4171o = fVar;
                this.f4172p = this.f4168l.f4207c.b().g(i11);
                this.f4173q = 0;
            }
            z5 = false;
        }
    }

    @Override // Z0.f
    public final void cancel() {
        d1.r rVar = this.f4174r;
        if (rVar != null) {
            rVar.f21086c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void g(Exception exc) {
        this.f4167k.c(this.f4176t, exc, this.f4174r.f21086c, 4);
    }

    @Override // com.bumptech.glide.load.data.d
    public final void h(Object obj) {
        this.f4167k.a(this.f4171o, obj, this.f4174r.f21086c, 4, this.f4176t);
    }
}
