package a1;

import android.util.Log;
import android.webkit.WebView;
import com.google.android.gms.internal.ads.AbstractC0821jb;
import com.google.android.gms.internal.ads.C0528cn;
import com.google.android.gms.internal.ads.C0805j2;
import com.google.android.gms.internal.ads.Ei;
import com.google.android.gms.internal.ads.Ns;
import com.google.android.gms.internal.ads.Or;
import com.google.android.gms.internal.ads.Pr;
import com.google.android.gms.internal.ads.Qr;
import com.google.android.gms.internal.ads.Si;
import com.google.android.gms.internal.ads.Tr;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.UUID;
import k0.AbstractC1854a;

/* renamed from: a1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0156f {

    /* renamed from: a, reason: collision with root package name */
    public final int f4583a;

    /* renamed from: b, reason: collision with root package name */
    public int f4584b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4585c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f4586d;
    public final Object e;

    /* renamed from: f, reason: collision with root package name */
    public final Serializable f4587f;

    public /* synthetic */ C0156f(int i6, int i7, WebView webView, String str, String str2, String str3) {
        this.f4585c = str;
        this.f4583a = i6;
        this.f4586d = str2;
        this.e = webView;
        this.f4587f = str3;
        this.f4584b = i7;
    }

    public synchronized void a() {
        c(0);
    }

    public void b(int i6, Class cls) {
        NavigableMap g = g(cls);
        Integer num = (Integer) g.get(Integer.valueOf(i6));
        if (num != null) {
            if (num.intValue() == 1) {
                g.remove(Integer.valueOf(i6));
                return;
            } else {
                g.put(Integer.valueOf(i6), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i6 + ", this: " + this);
    }

    public void c(int i6) {
        while (this.f4584b > i6) {
            Object U5 = ((g2.g) this.f4585c).U();
            s1.f.b(U5);
            C0152b e = e(U5.getClass());
            this.f4584b -= e.b() * e.a(U5);
            b(e.a(U5), U5.getClass());
            if (Log.isLoggable(e.c(), 2)) {
                e.a(U5);
            }
        }
    }

    public synchronized Object d(int i6, Class cls) {
        C0154d c0154d;
        int i7;
        try {
            Integer num = (Integer) g(cls).ceilingKey(Integer.valueOf(i6));
            if (num == null || ((i7 = this.f4584b) != 0 && this.f4583a / i7 < 2 && num.intValue() > i6 * 8)) {
                C0155e c0155e = (C0155e) this.f4586d;
                InterfaceC0158h interfaceC0158h = (InterfaceC0158h) ((ArrayDeque) c0155e.f811k).poll();
                if (interfaceC0158h == null) {
                    interfaceC0158h = c0155e.f();
                }
                c0154d = (C0154d) interfaceC0158h;
                c0154d.f4580b = i6;
                c0154d.f4581c = cls;
            }
            C0155e c0155e2 = (C0155e) this.f4586d;
            int intValue = num.intValue();
            InterfaceC0158h interfaceC0158h2 = (InterfaceC0158h) ((ArrayDeque) c0155e2.f811k).poll();
            if (interfaceC0158h2 == null) {
                interfaceC0158h2 = c0155e2.f();
            }
            c0154d = (C0154d) interfaceC0158h2;
            c0154d.f4580b = intValue;
            c0154d.f4581c = cls;
        } catch (Throwable th) {
            throw th;
        }
        return f(c0154d, cls);
    }

    public C0152b e(Class cls) {
        C0152b c0152b;
        HashMap hashMap = (HashMap) this.f4587f;
        C0152b c0152b2 = (C0152b) hashMap.get(cls);
        if (c0152b2 == null) {
            if (cls.equals(int[].class)) {
                c0152b = new C0152b(1);
            } else if (cls.equals(byte[].class)) {
                c0152b = new C0152b(0);
            } else {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            hashMap.put(cls, c0152b);
            return c0152b;
        }
        return c0152b2;
    }

    public Object f(C0154d c0154d, Class cls) {
        C0152b e = e(cls);
        Object D5 = ((g2.g) this.f4585c).D(c0154d);
        if (D5 != null) {
            this.f4584b -= e.b() * e.a(D5);
            b(e.a(D5), cls);
        }
        if (D5 == null) {
            Log.isLoggable(e.c(), 2);
            int i6 = c0154d.f4580b;
            switch (e.f4574a) {
                case 0:
                    return new byte[i6];
                default:
                    return new int[i6];
            }
        }
        return D5;
    }

    public NavigableMap g(Class cls) {
        HashMap hashMap = (HashMap) this.e;
        NavigableMap navigableMap = (NavigableMap) hashMap.get(cls);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            hashMap.put(cls, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    public synchronized void h(Object obj) {
        Class<?> cls = obj.getClass();
        C0152b e = e(cls);
        int a6 = e.a(obj);
        int b2 = e.b() * a6;
        if (b2 <= this.f4583a / 2) {
            C0155e c0155e = (C0155e) this.f4586d;
            InterfaceC0158h interfaceC0158h = (InterfaceC0158h) ((ArrayDeque) c0155e.f811k).poll();
            if (interfaceC0158h == null) {
                interfaceC0158h = c0155e.f();
            }
            C0154d c0154d = (C0154d) interfaceC0158h;
            c0154d.f4580b = a6;
            c0154d.f4581c = cls;
            ((g2.g) this.f4585c).S(c0154d, obj);
            NavigableMap g = g(cls);
            Integer num = (Integer) g.get(Integer.valueOf(c0154d.f4580b));
            Integer valueOf = Integer.valueOf(c0154d.f4580b);
            int i6 = 1;
            if (num != null) {
                i6 = 1 + num.intValue();
            }
            g.put(valueOf, Integer.valueOf(i6));
            this.f4584b += b2;
            c(this.f4583a);
        }
    }

    public synchronized void i(int i6) {
        try {
            if (i6 >= 40) {
                a();
            } else if (i6 >= 20 || i6 == 15) {
                c(this.f4583a / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public Object j() {
        Ei a6 = Ei.a("Google", (String) this.f4585c);
        Tr n2 = Si.n("javascript");
        int i6 = this.f4583a;
        Qr j6 = Si.j(AbstractC1854a.f(i6));
        Tr tr = Tr.f10349n;
        if (n2 == tr) {
            E1.k.h("Omid html session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (j6 == null) {
            E1.k.h("Omid html session error; Unable to parse creative type: ".concat(AbstractC1854a.w(i6)));
            return null;
        }
        String str = (String) this.f4586d;
        Tr n5 = Si.n(str);
        if (j6 == Qr.f9906o && n5 == tr) {
            E1.k.h("Omid html session error; Video events owner unknown for video creative: ".concat(String.valueOf(str)));
            return null;
        }
        C0805j2 c0805j2 = new C0805j2(a6, (WebView) this.e, (String) this.f4587f, "", Or.f9659l);
        Ns a7 = Ns.a(j6, Si.m(AbstractC1854a.g(this.f4584b)), n2, n5, true);
        if (AbstractC0821jb.f12649O.f11932l) {
            return new C0528cn(new Pr(a7, c0805j2, UUID.randomUUID().toString()), c0805j2);
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    public C0156f(int i6) {
        this.f4585c = new g2.g(12);
        this.f4586d = new C0155e(0);
        this.e = new HashMap();
        this.f4587f = new HashMap();
        this.f4583a = i6;
    }
}
