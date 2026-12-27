package f5;

import P4.C0104l;
import android.os.Looper;
import com.google.android.gms.internal.ads.Up;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.android.AndroidComponentsImpl;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: q, reason: collision with root package name */
    public static volatile d f21377q;

    /* renamed from: r, reason: collision with root package name */
    public static final e f21378r;

    /* renamed from: s, reason: collision with root package name */
    public static final HashMap f21379s;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f21380a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f21381b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f21382c;

    /* renamed from: d, reason: collision with root package name */
    public final J4.b f21383d = new J4.b(15);
    public final com.bumptech.glide.manager.e e;

    /* renamed from: f, reason: collision with root package name */
    public final f f21384f;
    public final a g;

    /* renamed from: h, reason: collision with root package name */
    public final A1.d f21385h;

    /* renamed from: i, reason: collision with root package name */
    public final m f21386i;

    /* renamed from: j, reason: collision with root package name */
    public final ExecutorService f21387j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f21388k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f21389l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f21390m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f21391n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f21392o;

    /* renamed from: p, reason: collision with root package name */
    public final g f21393p;

    /* JADX WARN: Type inference failed for: r0v0, types: [f5.e, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.f21395a = e.f21394b;
        f21378r = obj;
        f21379s = new HashMap();
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [f5.m, java.lang.Object] */
    public d() {
        g eVar;
        boolean z5;
        com.bumptech.glide.manager.e eVar2;
        e eVar3 = f21378r;
        eVar3.getClass();
        AndroidComponentsImpl androidComponentsImpl = AndroidComponentsImpl.f23357c;
        if (androidComponentsImpl != null) {
            eVar = androidComponentsImpl.f23358a;
        } else {
            eVar = new com.bumptech.glide.manager.e(9);
        }
        this.f21393p = eVar;
        this.f21380a = new HashMap();
        this.f21381b = new HashMap();
        this.f21382c = new ConcurrentHashMap();
        if (androidComponentsImpl != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            eVar2 = androidComponentsImpl.f23359b;
        } else {
            eVar2 = null;
        }
        this.e = eVar2;
        this.f21384f = eVar2 != null ? new f(this, Looper.getMainLooper()) : null;
        this.g = new a(this);
        this.f21385h = new A1.d(this);
        this.f21386i = new Object();
        this.f21388k = true;
        this.f21389l = true;
        this.f21390m = true;
        this.f21391n = true;
        this.f21392o = true;
        this.f21387j = eVar3.f21395a;
    }

    public static void a(ArrayList arrayList, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!arrayList.contains(cls)) {
                arrayList.add(cls);
                a(arrayList, cls.getInterfaces());
            }
        }
    }

    public static d b() {
        d dVar;
        d dVar2 = f21377q;
        if (dVar2 == null) {
            synchronized (d.class) {
                try {
                    dVar = f21377q;
                    if (dVar == null) {
                        dVar = new d();
                        f21377q = dVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return dVar;
        }
        return dVar2;
    }

    public final void c(i iVar) {
        Object obj = iVar.f21403a;
        n nVar = iVar.f21404b;
        iVar.f21403a = null;
        iVar.f21404b = null;
        iVar.f21405c = null;
        ArrayList arrayList = i.f21402d;
        synchronized (arrayList) {
            if (arrayList.size() < 10000) {
                arrayList.add(iVar);
            }
        }
        if (nVar.f21418c) {
            d(nVar, obj);
        }
    }

    public final void d(n nVar, Object obj) {
        try {
            nVar.f21417b.f21409a.invoke(nVar.f21416a, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            boolean z5 = obj instanceof k;
            boolean z6 = this.f21388k;
            g gVar = this.f21393p;
            if (z5) {
                if (z6) {
                    Level level = Level.SEVERE;
                    gVar.t(level, "SubscriberExceptionEvent subscriber " + nVar.f21416a.getClass() + " threw an exception", cause);
                    k kVar = (k) obj;
                    gVar.t(level, "Initial event " + kVar.f21407b + " caused exception in " + kVar.f21408c, kVar.f21406a);
                    return;
                }
                return;
            }
            if (z6) {
                gVar.t(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + nVar.f21416a.getClass(), cause);
            }
            if (this.f21390m) {
                e(new k(cause, obj, nVar.f21416a));
            }
        }
    }

    public final void e(Object obj) {
        boolean z5;
        c cVar = (c) this.f21383d.get();
        ArrayList arrayList = cVar.f21373a;
        arrayList.add(obj);
        if (!cVar.f21374b) {
            if (this.e != null && Looper.getMainLooper() != Looper.myLooper()) {
                z5 = false;
            } else {
                z5 = true;
            }
            cVar.f21375c = z5;
            cVar.f21374b = true;
            while (!arrayList.isEmpty()) {
                try {
                    f(arrayList.remove(0), cVar);
                } finally {
                    cVar.f21374b = false;
                    cVar.f21375c = false;
                }
            }
        }
    }

    public final void f(Object obj, c cVar) {
        boolean g;
        List list;
        Class<?> cls = obj.getClass();
        if (this.f21392o) {
            HashMap hashMap = f21379s;
            synchronized (hashMap) {
                try {
                    List list2 = (List) hashMap.get(cls);
                    list = list2;
                    if (list2 == null) {
                        ArrayList arrayList = new ArrayList();
                        for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                            arrayList.add(cls2);
                            a(arrayList, cls2.getInterfaces());
                        }
                        f21379s.put(cls, arrayList);
                        list = arrayList;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = list.size();
            g = false;
            for (int i6 = 0; i6 < size; i6++) {
                g |= g(obj, cVar, (Class) list.get(i6));
            }
        } else {
            g = g(obj, cVar, cls);
        }
        if (!g) {
            if (this.f21389l) {
                this.f21393p.b(Level.FINE, "No subscribers registered for event " + cls);
            }
            if (this.f21391n && cls != h.class && cls != k.class) {
                e(new h(0, obj));
            }
        }
    }

    public final boolean g(Object obj, c cVar, Class cls) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f21380a.get(cls);
        }
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                n nVar = (n) it.next();
                cVar.f21376d = obj;
                h(nVar, obj, cVar.f21375c);
            }
            return true;
        }
        return false;
    }

    public final void h(n nVar, Object obj, boolean z5) {
        int i6 = b.f21372a[nVar.f21417b.f21410b.ordinal()];
        if (i6 != 1) {
            f fVar = this.f21384f;
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 == 5) {
                            A1.d dVar = this.f21385h;
                            dVar.getClass();
                            ((g2.g) dVar.f11l).B(i.a(nVar, obj));
                            ((d) dVar.f12m).f21387j.execute(dVar);
                            return;
                        }
                        throw new IllegalStateException("Unknown thread mode: " + nVar.f21417b.f21410b);
                    }
                    if (z5) {
                        a aVar = this.g;
                        aVar.getClass();
                        i a6 = i.a(nVar, obj);
                        synchronized (aVar) {
                            try {
                                aVar.f21369k.B(a6);
                                if (!aVar.f21371m) {
                                    aVar.f21371m = true;
                                    aVar.f21370l.f21387j.execute(aVar);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return;
                    }
                    d(nVar, obj);
                    return;
                }
                if (fVar != null) {
                    fVar.a(nVar, obj);
                    return;
                } else {
                    d(nVar, obj);
                    return;
                }
            }
            if (z5) {
                d(nVar, obj);
                return;
            } else {
                fVar.a(nVar, obj);
                return;
            }
        }
        d(nVar, obj);
    }

    public final void i(Object obj) {
        Method[] methods;
        j jVar;
        boolean b2;
        boolean z5 = true;
        if (com.bumptech.glide.e.K()) {
            try {
                AndroidComponentsImpl androidComponentsImpl = AndroidComponentsImpl.f23357c;
            } catch (ClassNotFoundException unused) {
                throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
            }
        }
        Class<?> cls = obj.getClass();
        this.f21386i.getClass();
        ConcurrentHashMap concurrentHashMap = m.f21414a;
        List list = (List) concurrentHashMap.get(cls);
        List list2 = list;
        if (list == null) {
            D1.m b6 = m.b();
            b6.f878q = cls;
            b6.f873l = false;
            while (true) {
                Class cls2 = (Class) b6.f878q;
                if (cls2 != null) {
                    try {
                        try {
                            methods = cls2.getDeclaredMethods();
                        } catch (LinkageError e) {
                            throw new C0104l(8, Up.n("Could not inspect methods of ".concat(((Class) b6.f878q).getName()), ". Please make this class visible to EventBus annotation processor to avoid reflection."), e);
                        }
                    } catch (Throwable unused2) {
                        methods = ((Class) b6.f878q).getMethods();
                        b6.f873l = z5;
                    }
                    int length = methods.length;
                    int i6 = 0;
                    while (i6 < length) {
                        Method method = methods[i6];
                        int modifiers = method.getModifiers();
                        if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            if (parameterTypes.length == z5 && (jVar = (j) method.getAnnotation(j.class)) != null) {
                                Class<?> cls3 = parameterTypes[0];
                                HashMap hashMap = (HashMap) b6.f875n;
                                Object put = hashMap.put(cls3, method);
                                if (put == null) {
                                    b2 = true;
                                } else {
                                    if (put instanceof Method) {
                                        if (b6.b((Method) put, cls3)) {
                                            hashMap.put(cls3, b6);
                                        } else {
                                            throw new IllegalStateException();
                                        }
                                    }
                                    b2 = b6.b(method, cls3);
                                }
                                if (b2) {
                                    ((ArrayList) b6.f874m).add(new l(method, cls3, jVar.threadMode(), jVar.priority(), jVar.sticky()));
                                    i6++;
                                    z5 = true;
                                }
                            }
                        }
                        i6++;
                        z5 = true;
                    }
                    if (b6.f873l) {
                        b6.f878q = null;
                    } else {
                        Class superclass = ((Class) b6.f878q).getSuperclass();
                        b6.f878q = superclass;
                        String name = superclass.getName();
                        if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                            b6.f878q = null;
                        }
                    }
                    z5 = true;
                } else {
                    ArrayList a6 = m.a(b6);
                    if (!a6.isEmpty()) {
                        concurrentHashMap.put(cls, a6);
                        list2 = a6;
                    } else {
                        throw new C0104l("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation", 8);
                    }
                }
            }
        }
        synchronized (this) {
            try {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    j(obj, (l) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(Object obj, l lVar) {
        Object value;
        boolean z5;
        Class cls = lVar.f21411c;
        n nVar = new n(obj, lVar);
        HashMap hashMap = this.f21380a;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) hashMap.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            hashMap.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(nVar)) {
            throw new C0104l("Subscriber " + obj.getClass() + " already registered to event " + cls, 8);
        }
        int size = copyOnWriteArrayList.size();
        boolean z6 = false;
        for (int i6 = 0; i6 <= size; i6++) {
            if (i6 != size) {
                if (lVar.f21412d <= ((n) copyOnWriteArrayList.get(i6)).f21417b.f21412d) {
                }
            }
            copyOnWriteArrayList.add(i6, nVar);
            break;
        }
        HashMap hashMap2 = this.f21381b;
        List list = (List) hashMap2.get(obj);
        if (list == null) {
            list = new ArrayList();
            hashMap2.put(obj, list);
        }
        list.add(cls);
        if (lVar.e) {
            ConcurrentHashMap concurrentHashMap = this.f21382c;
            com.bumptech.glide.manager.e eVar = this.e;
            if (this.f21392o) {
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    if (cls.isAssignableFrom((Class) entry.getKey()) && (value = entry.getValue()) != null) {
                        if (eVar != null && Looper.getMainLooper() != Looper.myLooper()) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        h(nVar, value, z5);
                    }
                }
                return;
            }
            Object obj2 = concurrentHashMap.get(cls);
            if (obj2 != null) {
                if (eVar == null || Looper.getMainLooper() == Looper.myLooper()) {
                    z6 = true;
                }
                h(nVar, obj2, z6);
            }
        }
    }

    public final synchronized void k(Object obj) {
        try {
            List list = (List) this.f21381b.get(obj);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    List list2 = (List) this.f21380a.get((Class) it.next());
                    if (list2 != null) {
                        int size = list2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            n nVar = (n) list2.get(i6);
                            if (nVar.f21416a == obj) {
                                nVar.f21418c = false;
                                list2.remove(i6);
                                i6--;
                                size--;
                            }
                            i6++;
                        }
                    }
                }
                this.f21381b.remove(obj);
            } else {
                this.f21393p.b(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String toString() {
        return "EventBus[indexCount=0, eventInheritance=" + this.f21392o + "]";
    }
}
