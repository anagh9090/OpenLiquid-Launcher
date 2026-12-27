package com.bumptech.glide;

import d1.C1708b;
import d1.s;
import d1.t;
import d1.u;
import d1.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import n1.C1971a;
import t1.C2123b;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final v f6795a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.media.j f6796b;

    /* renamed from: c, reason: collision with root package name */
    public final g2.g f6797c;

    /* renamed from: d, reason: collision with root package name */
    public final T4.o f6798d;
    public final com.bumptech.glide.load.data.i e;

    /* renamed from: f, reason: collision with root package name */
    public final T4.o f6799f;
    public final C1708b g;

    /* renamed from: h, reason: collision with root package name */
    public final m2.h f6800h = new m2.h(26);

    /* renamed from: i, reason: collision with root package name */
    public final n1.b f6801i = new n1.b();

    /* renamed from: j, reason: collision with root package name */
    public final C2123b f6802j;

    public j() {
        C2123b c2123b = new C2123b(new N.c(20), new com.bumptech.glide.manager.d(21), new com.bumptech.glide.manager.e(21));
        this.f6802j = c2123b;
        this.f6795a = new v(c2123b);
        this.f6796b = new androidx.media.j(14);
        this.f6797c = new g2.g(26);
        this.f6798d = new T4.o(2);
        this.e = new com.bumptech.glide.load.data.i();
        this.f6799f = new T4.o(1);
        this.g = new C1708b(11);
        List asList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(asList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = asList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        g2.g gVar = this.f6797c;
        synchronized (gVar) {
            try {
                ArrayList arrayList2 = new ArrayList((ArrayList) gVar.f21504l);
                ((ArrayList) gVar.f21504l).clear();
                int size = arrayList.size();
                int i6 = 0;
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    ((ArrayList) gVar.f21504l).add((String) obj);
                }
                int size2 = arrayList2.size();
                while (i6 < size2) {
                    Object obj2 = arrayList2.get(i6);
                    i6++;
                    String str = (String) obj2;
                    if (!arrayList.contains(str)) {
                        ((ArrayList) gVar.f21504l).add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Class cls, X0.b bVar) {
        androidx.media.j jVar = this.f6796b;
        synchronized (jVar) {
            ((ArrayList) jVar.f6352l).add(new C1971a(cls, bVar));
        }
    }

    public final void b(Class cls, X0.l lVar) {
        T4.o oVar = this.f6798d;
        synchronized (oVar) {
            oVar.f3443a.add(new n1.d(cls, lVar));
        }
    }

    public final void c(Class cls, Class cls2, t tVar) {
        v vVar = this.f6795a;
        synchronized (vVar) {
            vVar.f21088a.a(cls, cls2, tVar);
            vVar.f21089b.f4322a.clear();
        }
    }

    public final void d(String str, Class cls, Class cls2, X0.k kVar) {
        g2.g gVar = this.f6797c;
        synchronized (gVar) {
            gVar.F(str).add(new n1.c(cls, cls2, kVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList e(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList;
        boolean z5;
        Class cls4 = cls;
        ArrayList arrayList2 = new ArrayList();
        ArrayList I5 = this.f6797c.I(cls4, cls2);
        int size = I5.size();
        int i6 = 0;
        while (i6 < size) {
            int i7 = i6 + 1;
            Class cls5 = (Class) I5.get(i6);
            ArrayList d6 = this.f6799f.d(cls5, cls3);
            int size2 = d6.size();
            int i8 = 0;
            while (i8 < size2) {
                int i9 = i8 + 1;
                Class cls6 = (Class) d6.get(i8);
                g2.g gVar = this.f6797c;
                synchronized (gVar) {
                    arrayList = new ArrayList();
                    ArrayList arrayList3 = (ArrayList) gVar.f21504l;
                    int size3 = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj = arrayList3.get(i10);
                        i10++;
                        ArrayList arrayList4 = arrayList3;
                        String str = (String) obj;
                        int i11 = size3;
                        List list = (List) ((HashMap) gVar.f21505m).get(str);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                n1.c cVar = (n1.c) it.next();
                                Iterator it2 = it;
                                if (cVar.f23121a.isAssignableFrom(cls4) && cls5.isAssignableFrom(cVar.f23122b)) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    arrayList.add(cVar.f23123c);
                                }
                                it = it2;
                            }
                        }
                        size3 = i11;
                        arrayList3 = arrayList4;
                    }
                }
                arrayList2.add(new Z0.j(cls4, cls5, cls6, arrayList, this.f6799f.c(cls5, cls6), this.f6802j));
                cls4 = cls;
                i8 = i9;
            }
            cls4 = cls;
            i6 = i7;
        }
        return arrayList2;
    }

    public final ArrayList f() {
        ArrayList arrayList;
        C1708b c1708b = this.g;
        synchronized (c1708b) {
            arrayList = (ArrayList) c1708b.f21053l;
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new RuntimeException("Failed to find image header parser.");
    }

    public final List g(Object obj) {
        List list;
        v vVar = this.f6795a;
        vVar.getClass();
        Class<?> cls = obj.getClass();
        synchronized (vVar) {
            u uVar = (u) vVar.f21089b.f4322a.get(cls);
            if (uVar == null) {
                list = null;
            } else {
                list = uVar.f21087a;
            }
            if (list == null) {
                list = Collections.unmodifiableList(vVar.f21088a.c(cls));
                if (((u) vVar.f21089b.f4322a.put(cls, new u(list))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (!list.isEmpty()) {
            int size = list.size();
            List list2 = Collections.EMPTY_LIST;
            boolean z5 = true;
            for (int i6 = 0; i6 < size; i6++) {
                s sVar = (s) list.get(i6);
                if (sVar.b(obj)) {
                    if (z5) {
                        list2 = new ArrayList(size - i6);
                        z5 = false;
                    }
                    list2.add(sVar);
                }
            }
            if (!list2.isEmpty()) {
                return list2;
            }
            throw new RuntimeException("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + obj);
        }
        throw new RuntimeException("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
    }

    public final com.bumptech.glide.load.data.g h(Object obj) {
        com.bumptech.glide.load.data.g b2;
        com.bumptech.glide.load.data.i iVar = this.e;
        synchronized (iVar) {
            try {
                s1.f.b(obj);
                com.bumptech.glide.load.data.f fVar = (com.bumptech.glide.load.data.f) ((HashMap) iVar.f6831l).get(obj.getClass());
                if (fVar == null) {
                    Iterator it = ((HashMap) iVar.f6831l).values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        com.bumptech.glide.load.data.f fVar2 = (com.bumptech.glide.load.data.f) it.next();
                        if (fVar2.a().isAssignableFrom(obj.getClass())) {
                            fVar = fVar2;
                            break;
                        }
                    }
                }
                if (fVar == null) {
                    fVar = com.bumptech.glide.load.data.i.f6829m;
                }
                b2 = fVar.b(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return b2;
    }

    public final void i(X0.e eVar) {
        C1708b c1708b = this.g;
        synchronized (c1708b) {
            ((ArrayList) c1708b.f21053l).add(eVar);
        }
    }

    public final void j(com.bumptech.glide.load.data.f fVar) {
        com.bumptech.glide.load.data.i iVar = this.e;
        synchronized (iVar) {
            ((HashMap) iVar.f6831l).put(fVar.a(), fVar);
        }
    }

    public final void k(Class cls, Class cls2, l1.a aVar) {
        T4.o oVar = this.f6799f;
        synchronized (oVar) {
            oVar.f3443a.add(new l1.b(cls, cls2, aVar));
        }
    }
}
