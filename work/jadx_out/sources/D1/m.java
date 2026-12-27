package D1;

import B1.r;
import P4.C0104l;
import V1.C0133b;
import V1.C0135d;
import W1.InterfaceC0139d;
import W1.w;
import a3.C0164b;
import a3.C0165c;
import a3.C0166d;
import a3.C0169g;
import a3.C0170h;
import a3.q;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1366vt;
import com.google.android.gms.internal.ads.C0363Sb;
import com.google.android.gms.internal.ads.C0927lt;
import com.google.android.gms.internal.ads.C0971mt;
import com.google.android.gms.internal.ads.C1015nt;
import com.google.android.gms.internal.ads.C1103pt;
import com.google.android.gms.internal.ads.C1190rt;
import com.google.android.gms.internal.ads.Gw;
import com.google.android.gms.internal.ads.InterfaceC0306Ie;
import com.google.android.gms.internal.ads.RunnableC1022o;
import com.google.android.gms.internal.ads.RunnableC1278tt;
import com.google.gson.reflect.TypeToken;
import d3.AbstractC1724b;
import e3.C1732a;
import e3.C1733b;
import e3.C1734c;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes.dex */
public final class m implements InterfaceC0139d {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f872k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f873l;

    /* renamed from: m, reason: collision with root package name */
    public Object f874m;

    /* renamed from: n, reason: collision with root package name */
    public Object f875n;

    /* renamed from: o, reason: collision with root package name */
    public Object f876o;

    /* renamed from: p, reason: collision with root package name */
    public Object f877p;

    /* renamed from: q, reason: collision with root package name */
    public Object f878q;

    public /* synthetic */ m(int i6, boolean z5) {
        this.f872k = i6;
    }

    public static void c(double d6) {
        if (!Double.isNaN(d6) && !Double.isInfinite(d6)) {
            return;
        }
        throw new IllegalArgumentException(d6 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }

    @Override // W1.InterfaceC0139d
    public void a(T1.b bVar) {
        ((C0135d) this.f878q).f3702x.post(new A1.d(this, bVar, 20, false));
    }

    public boolean b(Method method, Class cls) {
        StringBuilder sb = (StringBuilder) this.f877p;
        sb.setLength(0);
        sb.append(method.getName());
        sb.append('>');
        sb.append(cls.getName());
        String sb2 = sb.toString();
        Class<?> declaringClass = method.getDeclaringClass();
        HashMap hashMap = (HashMap) this.f876o;
        Class cls2 = (Class) hashMap.put(sb2, declaringClass);
        if (cls2 != null && !cls2.isAssignableFrom(declaringClass)) {
            hashMap.put(sb2, cls2);
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(Reader reader, TypeToken typeToken) {
        Object obj;
        C1732a c1732a = new C1732a(reader);
        boolean z5 = true;
        c1732a.f21299l = true;
        try {
            try {
                try {
                    try {
                        c1732a.N();
                        try {
                            obj = e(typeToken).a(c1732a);
                        } catch (EOFException e) {
                            e = e;
                            z5 = false;
                            if (z5) {
                                c1732a.f21299l = false;
                                obj = null;
                                if (obj != null) {
                                }
                                return obj;
                            }
                            throw new C0104l(2, e);
                        }
                    } catch (IOException e4) {
                        throw new C0104l(2, e4);
                    }
                } catch (AssertionError e6) {
                    throw new AssertionError("AssertionError (GSON 2.10.1): " + e6.getMessage(), e6);
                } catch (IllegalStateException e7) {
                    throw new C0104l(2, e7);
                }
            } finally {
                c1732a.f21299l = false;
            }
        } catch (EOFException e8) {
            e = e8;
        }
        if (obj != null) {
            try {
                if (c1732a.N() != 10) {
                    throw new C0104l("JSON document was not fully consumed.", 2);
                }
            } catch (C1734c e9) {
                throw new C0104l(2, e9);
            } catch (IOException e10) {
                throw new C0104l(2, e10);
            }
        }
        return obj;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X2.c, java.lang.Object] */
    public X2.j e(TypeToken typeToken) {
        boolean z5;
        Objects.requireNonNull(typeToken, "type must not be null");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f875n;
        X2.j jVar = (X2.j) concurrentHashMap.get(typeToken);
        if (jVar != null) {
            return jVar;
        }
        ThreadLocal threadLocal = (ThreadLocal) this.f874m;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z5 = true;
        } else {
            X2.j jVar2 = (X2.j) map.get(typeToken);
            if (jVar2 != null) {
                return jVar2;
            }
            z5 = false;
        }
        try {
            ?? obj = new Object();
            X2.j jVar3 = null;
            obj.f4049a = null;
            map.put(typeToken, obj);
            Iterator it = ((List) this.f878q).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                jVar3 = ((X2.k) it.next()).a(this, typeToken);
                if (jVar3 != null) {
                    if (obj.f4049a == null) {
                        obj.f4049a = jVar3;
                        map.put(typeToken, jVar3);
                    } else {
                        throw new AssertionError("Delegate is already set");
                    }
                }
            }
            if (z5) {
                threadLocal.remove();
            }
            if (jVar3 != null) {
                if (z5) {
                    concurrentHashMap.putAll(map);
                }
                return jVar3;
            }
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + typeToken);
        } catch (Throwable th) {
            if (z5) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    public C1733b f(Writer writer) {
        C1733b c1733b = new C1733b(writer);
        c1733b.f21321p = this.f873l;
        c1733b.f21320o = false;
        c1733b.f21323r = false;
        return c1733b;
    }

    public String g(Object obj) {
        if (obj == null) {
            StringWriter stringWriter = new StringWriter();
            try {
                h(f(stringWriter));
                return stringWriter.toString();
            } catch (IOException e) {
                throw new C0104l(2, e);
            }
        }
        Class cls = obj.getClass();
        StringWriter stringWriter2 = new StringWriter();
        try {
            i(obj, cls, f(stringWriter2));
            return stringWriter2.toString();
        } catch (IOException e4) {
            throw new C0104l(2, e4);
        }
    }

    public void h(C1733b c1733b) {
        X2.g gVar = X2.g.f4051k;
        boolean z5 = c1733b.f21320o;
        c1733b.f21320o = true;
        boolean z6 = c1733b.f21321p;
        c1733b.f21321p = this.f873l;
        boolean z7 = c1733b.f21323r;
        c1733b.f21323r = false;
        try {
            try {
                a3.n nVar = q.f4656a;
                C0169g.d(c1733b, gVar);
                c1733b.f21320o = z5;
                c1733b.f21321p = z6;
                c1733b.f21323r = z7;
            } catch (IOException e) {
                throw new C0104l(2, e);
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e4.getMessage(), e4);
            }
        } catch (Throwable th) {
            c1733b.f21320o = z5;
            c1733b.f21321p = z6;
            c1733b.f21323r = z7;
            throw th;
        }
    }

    public void i(Object obj, Class cls, C1733b c1733b) {
        X2.j e = e(TypeToken.get((Type) cls));
        boolean z5 = c1733b.f21320o;
        c1733b.f21320o = true;
        boolean z6 = c1733b.f21321p;
        c1733b.f21321p = this.f873l;
        boolean z7 = c1733b.f21323r;
        c1733b.f21323r = false;
        try {
            try {
                try {
                    e.b(c1733b, obj);
                } catch (IOException e4) {
                    throw new C0104l(2, e4);
                }
            } catch (AssertionError e6) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e6.getMessage(), e6);
            }
        } finally {
            c1733b.f21320o = z5;
            c1733b.f21321p = z6;
            c1733b.f21323r = z7;
        }
    }

    public void j(T1.b bVar) {
        V1.o oVar = (V1.o) ((C0135d) this.f878q).f3698t.get((C0133b) this.f875n);
        if (oVar != null) {
            w.a(oVar.f3732w.f3702x);
            U1.c cVar = oVar.f3721l;
            String name = cVar.getClass().getName();
            String valueOf = String.valueOf(bVar);
            StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
            sb.append("onSignInFailed for ");
            sb.append(name);
            sb.append(" with ");
            sb.append(valueOf);
            cVar.c(sb.toString());
            oVar.l(bVar, null);
        }
    }

    public void k(String str, HashMap hashMap) {
        AbstractC0257Bd.e.execute(new B3.g(this, str, hashMap, 1, false));
    }

    public void l(String str, String str2) {
        E.k(str);
        if (((InterfaceC0306Ie) this.f876o) != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("message", str);
            hashMap.put("action", str2);
            k("onError", hashMap);
        }
    }

    public void m(InterfaceC0306Ie interfaceC0306Ie, C0927lt c0927lt) {
        int i6 = 1;
        if (interfaceC0306Ie == null) {
            l("adWebview missing", "onLMDShow");
            return;
        }
        this.f876o = interfaceC0306Ie;
        if (!this.f873l && !n(interfaceC0306Ie.getContext())) {
            l("LMDOverlay not bound", "on_play_store_bind");
            return;
        }
        boolean booleanValue = ((Boolean) r.f441d.f444c.a(AbstractC1293u7.za)).booleanValue();
        String str = c0927lt.f13042b;
        if (booleanValue) {
            this.f875n = str;
        }
        if (((I0.j) this.f878q) == null) {
            this.f878q = new I0.j(3, this);
        }
        C1103pt c1103pt = (C1103pt) this.f877p;
        if (c1103pt != null) {
            I0.j jVar = (I0.j) this.f878q;
            Gw gw = C1190rt.f14027c;
            C1190rt c1190rt = (C1190rt) c1103pt.f13715l;
            C0363Sb c0363Sb = c1190rt.f14029a;
            if (c0363Sb == null) {
                gw.b("error: %s", "Play Store not found.");
            } else if (str == null) {
                gw.b("Failed to convert OverlayDisplayShowRequest when to create a new session: appId cannot be null.", new Object[0]);
                jVar.l(new C0971mt(8160, null));
            } else {
                c0363Sb.m(new RunnableC1278tt(c0363Sb, new RunnableC1022o(c1190rt, c0927lt, jVar, 8), i6));
            }
        }
    }

    public synchronized boolean n(Context context) {
        if (!AbstractC1366vt.a(context)) {
            return false;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            this.f877p = new C1103pt(0, new C1190rt(context));
        } catch (NullPointerException e) {
            E.k("Error connecting LMD Overlay service");
            A1.r.f67A.g.i("LastMileDeliveryOverlay.bindLastMileDeliveryService", e);
        }
        if (((C1103pt) this.f877p) == null) {
            this.f873l = false;
            return false;
        }
        if (((I0.j) this.f878q) == null) {
            this.f878q = new I0.j(3, this);
        }
        this.f873l = true;
        return true;
    }

    public C1015nt o() {
        String str;
        String str2 = null;
        if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.za)).booleanValue() && !TextUtils.isEmpty((String) this.f875n)) {
            str = (String) this.f875n;
        } else {
            String str3 = (String) this.f874m;
            if (str3 != null) {
                str2 = str3;
                str = null;
            } else {
                l("Missing session token and/or appId", "onLMDupdate");
                str = null;
            }
        }
        return new C1015nt(str2, str);
    }

    public String toString() {
        switch (this.f872k) {
            case 2:
                return "{serializeNulls:false,factories:" + ((List) this.f878q) + ",instanceCreators:" + ((P2.e) this.f876o) + "}";
            default:
                return super.toString();
        }
    }

    public m(C0135d c0135d, U1.c cVar, C0133b c0133b) {
        this.f872k = 1;
        this.f878q = c0135d;
        this.f876o = null;
        this.f877p = null;
        this.f873l = false;
        this.f874m = cVar;
        this.f875n = c0133b;
    }

    public m(int i6) {
        this.f872k = i6;
        switch (i6) {
            case 4:
                this.f874m = new ArrayList();
                this.f875n = new HashMap();
                this.f876o = new HashMap();
                this.f877p = new StringBuilder(128);
                return;
            default:
                Z2.g gVar = Z2.g.f4347m;
                Map map = Collections.EMPTY_MAP;
                List list = Collections.EMPTY_LIST;
                this.f874m = new ThreadLocal();
                this.f875n = new ConcurrentHashMap();
                P2.e eVar = new P2.e(21);
                this.f876o = eVar;
                this.f873l = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(q.f4679z);
                arrayList.add(C0170h.f4627b);
                arrayList.add(gVar);
                arrayList.addAll(list);
                arrayList.add(q.f4669p);
                arrayList.add(q.g);
                arrayList.add(q.f4659d);
                arrayList.add(q.e);
                arrayList.add(q.f4660f);
                C0169g c0169g = q.f4664k;
                arrayList.add(new a3.o(Long.TYPE, Long.class, c0169g));
                arrayList.add(new a3.o(Double.TYPE, Double.class, new X2.a(0)));
                arrayList.add(new a3.o(Float.TYPE, Float.class, new X2.a(1)));
                arrayList.add(C0169g.f4625b);
                arrayList.add(q.f4661h);
                arrayList.add(q.f4662i);
                arrayList.add(new a3.n(AtomicLong.class, new X2.b(new X2.b(c0169g, 0), 2), 0));
                arrayList.add(new a3.n(AtomicLongArray.class, new X2.b(new X2.b(c0169g, 1), 2), 0));
                arrayList.add(q.f4663j);
                arrayList.add(q.f4665l);
                arrayList.add(q.f4670q);
                arrayList.add(q.f4671r);
                arrayList.add(new a3.n(BigDecimal.class, q.f4666m, 0));
                arrayList.add(new a3.n(BigInteger.class, q.f4667n, 0));
                arrayList.add(new a3.n(Z2.i.class, q.f4668o, 0));
                arrayList.add(q.f4672s);
                arrayList.add(q.f4673t);
                arrayList.add(q.f4675v);
                arrayList.add(q.f4676w);
                arrayList.add(q.f4678y);
                arrayList.add(q.f4674u);
                arrayList.add(q.f4657b);
                arrayList.add(C0166d.f4617b);
                arrayList.add(q.f4677x);
                if (AbstractC1724b.f21111a) {
                    arrayList.add(AbstractC1724b.f21113c);
                    arrayList.add(AbstractC1724b.f21112b);
                    arrayList.add(AbstractC1724b.f21114d);
                }
                arrayList.add(C0164b.f4611d);
                arrayList.add(q.f4656a);
                arrayList.add(new C0165c(eVar, 0));
                arrayList.add(new C0165c(eVar, 2));
                C0165c c0165c = new C0165c(eVar, 1);
                this.f877p = c0165c;
                arrayList.add(c0165c);
                arrayList.add(q.f4655A);
                arrayList.add(new a3.n(eVar, gVar, c0165c));
                this.f878q = Collections.unmodifiableList(arrayList);
                return;
        }
    }
}
