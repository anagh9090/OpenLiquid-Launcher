package z0;

import P4.C0104l;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import android.support.v4.media.session.i;
import com.google.android.renderscript.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: z0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2264a {

    /* renamed from: d, reason: collision with root package name */
    public static volatile C2264a f25147d;
    public static final Object e = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final Context f25150c;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f25149b = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f25148a = new HashMap();

    public C2264a(Context context) {
        this.f25150c = context.getApplicationContext();
    }

    public static C2264a c(Context context) {
        if (f25147d == null) {
            synchronized (e) {
                try {
                    if (f25147d == null) {
                        f25147d = new C2264a(context);
                    }
                } finally {
                }
            }
        }
        return f25147d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f25150c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = this.f25149b;
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (InterfaceC2265b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e4) {
                throw new C0104l(14, e4);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object obj;
        if (i.r()) {
            try {
                i.a(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (!hashSet.contains(cls)) {
            HashMap hashMap = this.f25148a;
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                try {
                    InterfaceC2265b interfaceC2265b = (InterfaceC2265b) cls.getDeclaredConstructor(null).newInstance(null);
                    List<Class> a6 = interfaceC2265b.a();
                    if (!a6.isEmpty()) {
                        for (Class cls2 : a6) {
                            if (!hashMap.containsKey(cls2)) {
                                b(cls2, hashSet);
                            }
                        }
                    }
                    obj = interfaceC2265b.b(this.f25150c);
                    hashSet.remove(cls);
                    hashMap.put(cls, obj);
                } catch (Throwable th2) {
                    throw new C0104l(14, th2);
                }
            } else {
                obj = hashMap.get(cls);
            }
            Trace.endSection();
            return obj;
        }
        throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
    }
}
