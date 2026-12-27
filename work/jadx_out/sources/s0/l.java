package s0;

import android.app.ActivityManager;
import android.content.Context;
import com.google.android.gms.internal.ads.Up;
import d1.C1708b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import n.C1966b;
import n.ExecutorC1965a;
import t0.AbstractC2121a;
import w0.InterfaceC2174a;
import w4.q;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Context f23940a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f23941b;

    /* renamed from: c, reason: collision with root package name */
    public final String f23942c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f23943d;
    public final ArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f23944f;
    public Executor g;

    /* renamed from: h, reason: collision with root package name */
    public Executor f23945h;

    /* renamed from: i, reason: collision with root package name */
    public K0.f f23946i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f23947j;

    /* renamed from: k, reason: collision with root package name */
    public int f23948k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f23949l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f23950m;

    /* renamed from: n, reason: collision with root package name */
    public final long f23951n;

    /* renamed from: o, reason: collision with root package name */
    public final C1708b f23952o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedHashSet f23953p;

    /* renamed from: q, reason: collision with root package name */
    public HashSet f23954q;

    public l(Context context, Class cls, String str) {
        I4.d.e(context, "context");
        this.f23940a = context;
        this.f23941b = cls;
        this.f23942c = str;
        this.f23943d = new ArrayList();
        this.e = new ArrayList();
        this.f23944f = new ArrayList();
        this.f23948k = 1;
        this.f23949l = true;
        this.f23951n = -1L;
        this.f23952o = new C1708b(18);
        this.f23953p = new LinkedHashSet();
    }

    public final void a(AbstractC2121a... abstractC2121aArr) {
        if (this.f23954q == null) {
            this.f23954q = new HashSet();
        }
        for (AbstractC2121a abstractC2121a : abstractC2121aArr) {
            HashSet hashSet = this.f23954q;
            I4.d.b(hashSet);
            hashSet.add(Integer.valueOf(abstractC2121a.f24100a));
            HashSet hashSet2 = this.f23954q;
            I4.d.b(hashSet2);
            hashSet2.add(Integer.valueOf(abstractC2121a.f24101b));
        }
        this.f23952o.a((AbstractC2121a[]) Arrays.copyOf(abstractC2121aArr, abstractC2121aArr.length));
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0198 A[LOOP:1: B:57:0x0164->B:69:0x0198, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m b() {
        String str;
        boolean z5;
        boolean z6;
        boolean z7;
        ActivityManager activityManager;
        Executor executor = this.g;
        if (executor == null && this.f23945h == null) {
            ExecutorC1965a executorC1965a = C1966b.f23110q;
            this.f23945h = executorC1965a;
            this.g = executorC1965a;
        } else if (executor != null && this.f23945h == null) {
            this.f23945h = executor;
        } else if (executor == null) {
            this.g = this.f23945h;
        }
        HashSet hashSet = this.f23954q;
        LinkedHashSet linkedHashSet = this.f23953p;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(intValue))) {
                    throw new IllegalArgumentException(Up.j(intValue, "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ").toString());
                }
            }
        }
        InterfaceC2174a interfaceC2174a = this.f23946i;
        if (interfaceC2174a == null) {
            interfaceC2174a = new com.bumptech.glide.manager.e(23);
        }
        InterfaceC2174a interfaceC2174a2 = interfaceC2174a;
        if (this.f23951n > 0) {
            if (this.f23942c != null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
        }
        ArrayList arrayList = this.f23943d;
        boolean z8 = this.f23947j;
        int i6 = this.f23948k;
        if (i6 != 0) {
            Context context = this.f23940a;
            I4.d.e(context, "context");
            if (i6 == 1) {
                Object systemService = context.getSystemService("activity");
                if (systemService instanceof ActivityManager) {
                    activityManager = (ActivityManager) systemService;
                } else {
                    activityManager = null;
                }
                if (activityManager != null && !activityManager.isLowRamDevice()) {
                    i6 = 3;
                } else {
                    i6 = 2;
                }
            }
            Executor executor2 = this.g;
            if (executor2 != null) {
                Executor executor3 = this.f23945h;
                if (executor3 != null) {
                    C2100b c2100b = new C2100b(context, this.f23942c, interfaceC2174a2, this.f23952o, arrayList, z8, i6, executor2, executor3, this.f23949l, this.f23950m, linkedHashSet, this.e, this.f23944f);
                    Class cls = this.f23941b;
                    Package r6 = cls.getPackage();
                    I4.d.b(r6);
                    String name = r6.getName();
                    String canonicalName = cls.getCanonicalName();
                    I4.d.b(canonicalName);
                    I4.d.d(name, "fullPackage");
                    if (name.length() != 0) {
                        canonicalName = canonicalName.substring(name.length() + 1);
                        I4.d.d(canonicalName, "this as java.lang.String).substring(startIndex)");
                    }
                    String replace = canonicalName.replace('.', '_');
                    I4.d.d(replace, "replace(...)");
                    String concat = replace.concat("_Impl");
                    try {
                        if (name.length() == 0) {
                            str = concat;
                        } else {
                            str = name + '.' + concat;
                        }
                        Class<?> cls2 = Class.forName(str, true, cls.getClassLoader());
                        I4.d.c(cls2, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
                        m mVar = (m) cls2.getDeclaredConstructor(null).newInstance(null);
                        mVar.getClass();
                        mVar.f23957c = mVar.e(c2100b);
                        Set h6 = mVar.h();
                        BitSet bitSet = new BitSet();
                        Iterator it2 = h6.iterator();
                        while (true) {
                            boolean hasNext = it2.hasNext();
                            LinkedHashMap linkedHashMap = mVar.g;
                            ArrayList arrayList2 = c2100b.f23923n;
                            if (hasNext) {
                                Class cls3 = (Class) it2.next();
                                int size = arrayList2.size() - 1;
                                if (size >= 0) {
                                    while (true) {
                                        int i7 = size - 1;
                                        if (cls3.isAssignableFrom(arrayList2.get(size).getClass())) {
                                            bitSet.set(size);
                                            break;
                                        }
                                        if (i7 < 0) {
                                            break;
                                        }
                                        size = i7;
                                    }
                                    if (size < 0) {
                                        linkedHashMap.put(cls3, arrayList2.get(size));
                                    } else {
                                        throw new IllegalArgumentException(("A required auto migration spec (" + cls3.getCanonicalName() + ") is missing in the database configuration.").toString());
                                    }
                                }
                                size = -1;
                                if (size < 0) {
                                }
                            } else {
                                int size2 = arrayList2.size() - 1;
                                if (size2 >= 0) {
                                    while (true) {
                                        int i8 = size2 - 1;
                                        if (bitSet.get(size2)) {
                                            if (i8 < 0) {
                                                break;
                                            }
                                            size2 = i8;
                                        } else {
                                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                                        }
                                    }
                                }
                                for (AbstractC2121a abstractC2121a : mVar.f(linkedHashMap)) {
                                    int i9 = abstractC2121a.f24100a;
                                    C1708b c1708b = c2100b.f23915d;
                                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) c1708b.f21053l;
                                    if (linkedHashMap2.containsKey(Integer.valueOf(i9))) {
                                        Map map = (Map) linkedHashMap2.get(Integer.valueOf(i9));
                                        if (map == null) {
                                            map = q.f24946k;
                                        }
                                        z7 = map.containsKey(Integer.valueOf(abstractC2121a.f24101b));
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z7) {
                                        c1708b.a(abstractC2121a);
                                    }
                                }
                                if (c2100b.g == 3) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                mVar.g().setWriteAheadLoggingEnabled(z5);
                                mVar.f23959f = c2100b.e;
                                mVar.f23956b = c2100b.f23917h;
                                I4.d.e(c2100b.f23918i, "executor");
                                new ArrayDeque();
                                mVar.e = c2100b.f23916f;
                                Map i10 = mVar.i();
                                BitSet bitSet2 = new BitSet();
                                Iterator it3 = i10.entrySet().iterator();
                                while (true) {
                                    boolean hasNext2 = it3.hasNext();
                                    ArrayList arrayList3 = c2100b.f23922m;
                                    if (hasNext2) {
                                        Map.Entry entry = (Map.Entry) it3.next();
                                        Class cls4 = (Class) entry.getKey();
                                        for (Class cls5 : (List) entry.getValue()) {
                                            int size3 = arrayList3.size() - 1;
                                            if (size3 >= 0) {
                                                while (true) {
                                                    int i11 = size3 - 1;
                                                    if (cls5.isAssignableFrom(arrayList3.get(size3).getClass())) {
                                                        bitSet2.set(size3);
                                                        break;
                                                    }
                                                    if (i11 < 0) {
                                                        break;
                                                    }
                                                    size3 = i11;
                                                }
                                            }
                                            size3 = -1;
                                            if (size3 >= 0) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            if (z6) {
                                                mVar.f23962j.put(cls5, arrayList3.get(size3));
                                            } else {
                                                throw new IllegalArgumentException(("A required type converter (" + cls5 + ") for " + cls4.getCanonicalName() + " is missing in the database configuration.").toString());
                                            }
                                        }
                                    } else {
                                        int size4 = arrayList3.size() - 1;
                                        if (size4 >= 0) {
                                            while (true) {
                                                int i12 = size4 - 1;
                                                if (bitSet2.get(size4)) {
                                                    if (i12 < 0) {
                                                        break;
                                                    }
                                                    size4 = i12;
                                                } else {
                                                    throw new IllegalArgumentException("Unexpected type converter " + arrayList3.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                                }
                                            }
                                        }
                                        return mVar;
                                    }
                                }
                            }
                        }
                    } catch (ClassNotFoundException unused) {
                        throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + concat + " does not exist");
                    } catch (IllegalAccessException unused2) {
                        throw new RuntimeException("Cannot access the constructor " + cls.getCanonicalName());
                    } catch (InstantiationException unused3) {
                        throw new RuntimeException("Failed to create an instance of " + cls.getCanonicalName());
                    }
                } else {
                    throw new IllegalArgumentException("Required value was null.");
                }
            } else {
                throw new IllegalArgumentException("Required value was null.");
            }
        } else {
            throw null;
        }
    }
}
