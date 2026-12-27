package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import k0.AbstractC1854a;
import n.C1966b;
import o.C1974a;
import o.C1975b;
import o.C1976c;
import o.C1977d;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6291a;

    /* renamed from: b, reason: collision with root package name */
    public C1974a f6292b;

    /* renamed from: c, reason: collision with root package name */
    public EnumC0210m f6293c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f6294d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6295f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f6296h;

    public t(r rVar) {
        new AtomicReference();
        this.f6291a = true;
        this.f6292b = new C1974a();
        this.f6293c = EnumC0210m.f6283l;
        this.f6296h = new ArrayList();
        this.f6294d = new WeakReference(rVar);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.lifecycle.s, java.lang.Object] */
    public final void a(q qVar) {
        p reflectiveGenericLifecycleObserver;
        Object obj;
        r rVar;
        EnumC0209l enumC0209l;
        ArrayList arrayList = this.f6296h;
        c("addObserver");
        EnumC0210m enumC0210m = this.f6293c;
        EnumC0210m enumC0210m2 = EnumC0210m.f6282k;
        if (enumC0210m != enumC0210m2) {
            enumC0210m2 = EnumC0210m.f6283l;
        }
        ?? obj2 = new Object();
        HashMap hashMap = u.f6297a;
        boolean z5 = qVar instanceof p;
        boolean z6 = qVar instanceof InterfaceC0201d;
        boolean z7 = false;
        if (z5 && z6) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((InterfaceC0201d) qVar, (p) qVar);
        } else if (z6) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((InterfaceC0201d) qVar, null);
        } else if (z5) {
            reflectiveGenericLifecycleObserver = (p) qVar;
        } else {
            Class<?> cls = qVar.getClass();
            if (u.c(cls) == 2) {
                Object obj3 = u.f6298b.get(cls);
                I4.d.b(obj3);
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    InterfaceC0204g[] interfaceC0204gArr = new InterfaceC0204g[size];
                    if (size <= 0) {
                        reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(interfaceC0204gArr);
                    } else {
                        u.a((Constructor) list.get(0), qVar);
                        throw null;
                    }
                } else {
                    u.a((Constructor) list.get(0), qVar);
                    throw null;
                }
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(qVar);
            }
        }
        obj2.f6290b = reflectiveGenericLifecycleObserver;
        obj2.f6289a = enumC0210m2;
        C1974a c1974a = this.f6292b;
        C1976c c6 = c1974a.c(qVar);
        if (c6 != null) {
            obj = c6.f23237l;
        } else {
            HashMap hashMap2 = c1974a.f23232o;
            C1976c c1976c = new C1976c(qVar, obj2);
            c1974a.f23246n++;
            C1976c c1976c2 = c1974a.f23244l;
            if (c1976c2 == null) {
                c1974a.f23243k = c1976c;
                c1974a.f23244l = c1976c;
            } else {
                c1976c2.f23238m = c1976c;
                c1976c.f23239n = c1976c2;
                c1974a.f23244l = c1976c;
            }
            hashMap2.put(qVar, c1976c);
            obj = null;
        }
        if (((s) obj) != null || (rVar = (r) this.f6294d.get()) == null) {
            return;
        }
        if (this.e != 0 || this.f6295f) {
            z7 = true;
        }
        EnumC0210m b2 = b(qVar);
        this.e++;
        while (obj2.f6289a.compareTo(b2) < 0 && this.f6292b.f23232o.containsKey(qVar)) {
            arrayList.add(obj2.f6289a);
            C0207j c0207j = EnumC0209l.Companion;
            EnumC0210m enumC0210m3 = obj2.f6289a;
            c0207j.getClass();
            I4.d.e(enumC0210m3, "state");
            int ordinal = enumC0210m3.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        enumC0209l = null;
                    } else {
                        enumC0209l = EnumC0209l.ON_RESUME;
                    }
                } else {
                    enumC0209l = EnumC0209l.ON_START;
                }
            } else {
                enumC0209l = EnumC0209l.ON_CREATE;
            }
            if (enumC0209l != null) {
                obj2.a(rVar, enumC0209l);
                arrayList.remove(arrayList.size() - 1);
                b2 = b(qVar);
            } else {
                throw new IllegalStateException("no event up from " + obj2.f6289a);
            }
        }
        if (!z7) {
            h();
        }
        this.e--;
    }

    public final EnumC0210m b(q qVar) {
        C1976c c1976c;
        EnumC0210m enumC0210m;
        HashMap hashMap = this.f6292b.f23232o;
        EnumC0210m enumC0210m2 = null;
        if (hashMap.containsKey(qVar)) {
            c1976c = ((C1976c) hashMap.get(qVar)).f23239n;
        } else {
            c1976c = null;
        }
        if (c1976c != null) {
            enumC0210m = ((s) c1976c.f23237l).f6289a;
        } else {
            enumC0210m = null;
        }
        ArrayList arrayList = this.f6296h;
        if (!arrayList.isEmpty()) {
            enumC0210m2 = (EnumC0210m) arrayList.get(arrayList.size() - 1);
        }
        EnumC0210m enumC0210m3 = this.f6293c;
        I4.d.e(enumC0210m3, "state1");
        if (enumC0210m == null || enumC0210m.compareTo(enumC0210m3) >= 0) {
            enumC0210m = enumC0210m3;
        }
        if (enumC0210m2 != null && enumC0210m2.compareTo(enumC0210m) < 0) {
            return enumC0210m2;
        }
        return enumC0210m;
    }

    public final void c(String str) {
        if (this.f6291a) {
            C1966b.o0().f23111o.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            } else {
                throw new IllegalStateException(AbstractC1854a.o("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void d(EnumC0209l enumC0209l) {
        I4.d.e(enumC0209l, "event");
        c("handleLifecycleEvent");
        e(enumC0209l.a());
    }

    public final void e(EnumC0210m enumC0210m) {
        EnumC0210m enumC0210m2 = this.f6293c;
        if (enumC0210m2 != enumC0210m) {
            EnumC0210m enumC0210m3 = EnumC0210m.f6283l;
            EnumC0210m enumC0210m4 = EnumC0210m.f6282k;
            if (enumC0210m2 == enumC0210m3 && enumC0210m == enumC0210m4) {
                throw new IllegalStateException(("no event down from " + this.f6293c + " in component " + this.f6294d.get()).toString());
            }
            this.f6293c = enumC0210m;
            if (!this.f6295f && this.e == 0) {
                this.f6295f = true;
                h();
                this.f6295f = false;
                if (this.f6293c == enumC0210m4) {
                    this.f6292b = new C1974a();
                    return;
                }
                return;
            }
            this.g = true;
        }
    }

    public final void f(q qVar) {
        I4.d.e(qVar, "observer");
        c("removeObserver");
        this.f6292b.d(qVar);
    }

    public final void g() {
        EnumC0210m enumC0210m = EnumC0210m.f6284m;
        c("setCurrentState");
        e(enumC0210m);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r12.g = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        EnumC0209l enumC0209l;
        EnumC0209l enumC0209l2;
        r rVar = (r) this.f6294d.get();
        if (rVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            C1974a c1974a = this.f6292b;
            if (c1974a.f23246n != 0) {
                C1976c c1976c = c1974a.f23243k;
                I4.d.b(c1976c);
                EnumC0210m enumC0210m = ((s) c1976c.f23237l).f6289a;
                C1976c c1976c2 = this.f6292b.f23244l;
                I4.d.b(c1976c2);
                EnumC0210m enumC0210m2 = ((s) c1976c2.f23237l).f6289a;
                if (enumC0210m == enumC0210m2 && this.f6293c == enumC0210m2) {
                    break;
                }
                this.g = false;
                EnumC0210m enumC0210m3 = this.f6293c;
                C1976c c1976c3 = this.f6292b.f23243k;
                I4.d.b(c1976c3);
                if (enumC0210m3.compareTo(((s) c1976c3.f23237l).f6289a) < 0) {
                    C1974a c1974a2 = this.f6292b;
                    C1975b c1975b = new C1975b(c1974a2.f23244l, c1974a2.f23243k, 1);
                    c1974a2.f23245m.put(c1975b, Boolean.FALSE);
                    while (c1975b.hasNext() && !this.g) {
                        Map.Entry entry = (Map.Entry) c1975b.next();
                        I4.d.d(entry, "next()");
                        q qVar = (q) entry.getKey();
                        s sVar = (s) entry.getValue();
                        while (sVar.f6289a.compareTo(this.f6293c) > 0 && !this.g && this.f6292b.f23232o.containsKey(qVar)) {
                            C0207j c0207j = EnumC0209l.Companion;
                            EnumC0210m enumC0210m4 = sVar.f6289a;
                            c0207j.getClass();
                            I4.d.e(enumC0210m4, "state");
                            int ordinal = enumC0210m4.ordinal();
                            if (ordinal != 2) {
                                if (ordinal != 3) {
                                    if (ordinal != 4) {
                                        enumC0209l2 = null;
                                    } else {
                                        enumC0209l2 = EnumC0209l.ON_PAUSE;
                                    }
                                } else {
                                    enumC0209l2 = EnumC0209l.ON_STOP;
                                }
                            } else {
                                enumC0209l2 = EnumC0209l.ON_DESTROY;
                            }
                            if (enumC0209l2 != null) {
                                this.f6296h.add(enumC0209l2.a());
                                sVar.a(rVar, enumC0209l2);
                                ArrayList arrayList = this.f6296h;
                                arrayList.remove(arrayList.size() - 1);
                            } else {
                                throw new IllegalStateException("no event down from " + sVar.f6289a);
                            }
                        }
                    }
                }
                C1976c c1976c4 = this.f6292b.f23244l;
                if (!this.g && c1976c4 != null && this.f6293c.compareTo(((s) c1976c4.f23237l).f6289a) > 0) {
                    C1974a c1974a3 = this.f6292b;
                    c1974a3.getClass();
                    C1977d c1977d = new C1977d(c1974a3);
                    c1974a3.f23245m.put(c1977d, Boolean.FALSE);
                    while (c1977d.hasNext() && !this.g) {
                        Map.Entry entry2 = (Map.Entry) c1977d.next();
                        q qVar2 = (q) entry2.getKey();
                        s sVar2 = (s) entry2.getValue();
                        while (sVar2.f6289a.compareTo(this.f6293c) < 0 && !this.g && this.f6292b.f23232o.containsKey(qVar2)) {
                            this.f6296h.add(sVar2.f6289a);
                            C0207j c0207j2 = EnumC0209l.Companion;
                            EnumC0210m enumC0210m5 = sVar2.f6289a;
                            c0207j2.getClass();
                            I4.d.e(enumC0210m5, "state");
                            int ordinal2 = enumC0210m5.ordinal();
                            if (ordinal2 != 1) {
                                if (ordinal2 != 2) {
                                    if (ordinal2 != 3) {
                                        enumC0209l = null;
                                    } else {
                                        enumC0209l = EnumC0209l.ON_RESUME;
                                    }
                                } else {
                                    enumC0209l = EnumC0209l.ON_START;
                                }
                            } else {
                                enumC0209l = EnumC0209l.ON_CREATE;
                            }
                            if (enumC0209l != null) {
                                sVar2.a(rVar, enumC0209l);
                                ArrayList arrayList2 = this.f6296h;
                                arrayList2.remove(arrayList2.size() - 1);
                            } else {
                                throw new IllegalStateException("no event up from " + sVar2.f6289a);
                            }
                        }
                    }
                }
            } else {
                break;
            }
        }
    }
}
