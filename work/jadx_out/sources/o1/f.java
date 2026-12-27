package o1;

import X0.i;
import Z0.k;
import Z0.m;
import Z0.q;
import Z0.u;
import Z0.z;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.h;
import com.luutinhit.launcher6.leftpage.widgets.e0;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import q1.InterfaceC2025d;
import r2.j;
import t1.C2126e;

/* loaded from: classes.dex */
public final class f implements c, p1.e {

    /* renamed from: z, reason: collision with root package name */
    public static final boolean f23280z = Log.isLoggable("GlideRequest", 2);

    /* renamed from: a, reason: collision with root package name */
    public final C2126e f23281a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f23282b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f23283c;

    /* renamed from: d, reason: collision with root package name */
    public final com.bumptech.glide.g f23284d;
    public final Object e;

    /* renamed from: f, reason: collision with root package name */
    public final Class f23285f;
    public final a g;

    /* renamed from: h, reason: collision with root package name */
    public final int f23286h;

    /* renamed from: i, reason: collision with root package name */
    public final int f23287i;

    /* renamed from: j, reason: collision with root package name */
    public final h f23288j;

    /* renamed from: k, reason: collision with root package name */
    public final p1.f f23289k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f23290l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC2025d f23291m;

    /* renamed from: n, reason: collision with root package name */
    public final j f23292n;

    /* renamed from: o, reason: collision with root package name */
    public z f23293o;

    /* renamed from: p, reason: collision with root package name */
    public g2.e f23294p;

    /* renamed from: q, reason: collision with root package name */
    public volatile m f23295q;

    /* renamed from: r, reason: collision with root package name */
    public Drawable f23296r;

    /* renamed from: s, reason: collision with root package name */
    public Drawable f23297s;

    /* renamed from: t, reason: collision with root package name */
    public Drawable f23298t;

    /* renamed from: u, reason: collision with root package name */
    public int f23299u;

    /* renamed from: v, reason: collision with root package name */
    public int f23300v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f23301w;

    /* renamed from: x, reason: collision with root package name */
    public final RuntimeException f23302x;

    /* renamed from: y, reason: collision with root package name */
    public int f23303y;

    /* JADX WARN: Type inference failed for: r0v1, types: [t1.e, java.lang.Object] */
    public f(Context context, com.bumptech.glide.g gVar, Object obj, Object obj2, Class cls, a aVar, int i6, int i7, h hVar, p1.f fVar, ArrayList arrayList, d dVar, m mVar, InterfaceC2025d interfaceC2025d) {
        j jVar = s1.f.f23984a;
        if (f23280z) {
            String.valueOf(hashCode());
        }
        this.f23281a = new Object();
        this.f23282b = obj;
        this.f23284d = gVar;
        this.e = obj2;
        this.f23285f = cls;
        this.g = aVar;
        this.f23286h = i6;
        this.f23287i = i7;
        this.f23288j = hVar;
        this.f23289k = fVar;
        this.f23290l = arrayList;
        this.f23283c = dVar;
        this.f23295q = mVar;
        this.f23291m = interfaceC2025d;
        this.f23292n = jVar;
        this.f23303y = 1;
        if (this.f23302x == null && ((Map) gVar.f6787h.f1536l).containsKey(com.bumptech.glide.e.class)) {
            this.f23302x = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // o1.c
    public final boolean a() {
        boolean z5;
        synchronized (this.f23282b) {
            if (this.f23303y == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }

    public final void b() {
        if (!this.f23301w) {
            this.f23281a.a();
            this.f23289k.g(this);
            g2.e eVar = this.f23294p;
            if (eVar != null) {
                synchronized (((m) eVar.f21499n)) {
                    ((q) eVar.f21497l).j((f) eVar.f21498m);
                }
                this.f23294p = null;
                return;
            }
            return;
        }
        throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
    }

    @Override // o1.c
    public final boolean c() {
        boolean z5;
        synchronized (this.f23282b) {
            if (this.f23303y == 6) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, o1.d] */
    @Override // o1.c
    public final void clear() {
        synchronized (this.f23282b) {
            try {
                if (!this.f23301w) {
                    this.f23281a.a();
                    if (this.f23303y == 6) {
                        return;
                    }
                    b();
                    z zVar = this.f23293o;
                    if (zVar != null) {
                        this.f23293o = null;
                    } else {
                        zVar = null;
                    }
                    ?? r32 = this.f23283c;
                    if (r32 == 0 || r32.h(this)) {
                        this.f23289k.j(e());
                    }
                    this.f23303y = 6;
                    if (zVar != null) {
                        this.f23295q.getClass();
                        m.f(zVar);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o1.c
    public final boolean d(c cVar) {
        int i6;
        int i7;
        Object obj;
        Class cls;
        a aVar;
        h hVar;
        int i8;
        int i9;
        int i10;
        Object obj2;
        Class cls2;
        a aVar2;
        h hVar2;
        int i11;
        boolean equals;
        boolean q5;
        if (!(cVar instanceof f)) {
            return false;
        }
        synchronized (this.f23282b) {
            try {
                i6 = this.f23286h;
                i7 = this.f23287i;
                obj = this.e;
                cls = this.f23285f;
                aVar = this.g;
                hVar = this.f23288j;
                ArrayList arrayList = this.f23290l;
                if (arrayList != null) {
                    i8 = arrayList.size();
                } else {
                    i8 = 0;
                }
            } finally {
            }
        }
        f fVar = (f) cVar;
        synchronized (fVar.f23282b) {
            try {
                i9 = fVar.f23286h;
                i10 = fVar.f23287i;
                obj2 = fVar.e;
                cls2 = fVar.f23285f;
                aVar2 = fVar.g;
                hVar2 = fVar.f23288j;
                ArrayList arrayList2 = fVar.f23290l;
                if (arrayList2 != null) {
                    i11 = arrayList2.size();
                } else {
                    i11 = 0;
                }
            } finally {
            }
        }
        if (i6 != i9 || i7 != i10) {
            return false;
        }
        char[] cArr = s1.m.f23994a;
        if (obj == null) {
            if (obj2 == null) {
                equals = true;
            } else {
                equals = false;
            }
        } else {
            equals = obj.equals(obj2);
        }
        if (!equals || !cls.equals(cls2)) {
            return false;
        }
        if (aVar == null) {
            if (aVar2 == null) {
                q5 = true;
            } else {
                q5 = false;
            }
        } else {
            q5 = aVar.q(aVar2);
        }
        if (!q5 || hVar != hVar2 || i8 != i11) {
            return false;
        }
        return true;
    }

    public final Drawable e() {
        if (this.f23297s == null) {
            this.f23297s = this.g.f23262n;
        }
        return this.f23297s;
    }

    @Override // o1.c
    public final void f() {
        synchronized (this.f23282b) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x009c, code lost:
    
        r9.f23289k.h(e());
     */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, o1.d] */
    @Override // o1.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        boolean z5 = true;
        synchronized (this.f23282b) {
            try {
                if (!this.f23301w) {
                    this.f23281a.a();
                    int i6 = s1.h.f23986a;
                    SystemClock.elapsedRealtimeNanos();
                    int i7 = 3;
                    if (this.e == null) {
                        if (s1.m.i(this.f23286h, this.f23287i)) {
                            this.f23299u = this.f23286h;
                            this.f23300v = this.f23287i;
                        }
                        if (this.f23298t == null) {
                            this.g.getClass();
                            this.f23298t = null;
                        }
                        if (this.f23298t == null) {
                            i7 = 5;
                        }
                        h(new u("Received null model"), i7);
                        return;
                    }
                    int i8 = this.f23303y;
                    if (i8 != 2) {
                        if (i8 == 4) {
                            i(this.f23293o, 5, false);
                            return;
                        }
                        ArrayList arrayList = this.f23290l;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            int i9 = 0;
                            while (i9 < size) {
                                Object obj = arrayList.get(i9);
                                i9++;
                            }
                        }
                        this.f23303y = 3;
                        if (s1.m.i(this.f23286h, this.f23287i)) {
                            l(this.f23286h, this.f23287i);
                        } else {
                            this.f23289k.f(this);
                        }
                        int i10 = this.f23303y;
                        if (i10 == 2 || i10 == 3) {
                            ?? r22 = this.f23283c;
                            if (r22 != 0 && !r22.k(this)) {
                                z5 = false;
                            }
                        }
                        if (f23280z) {
                            SystemClock.elapsedRealtimeNanos();
                        }
                        return;
                    }
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, o1.d] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, o1.d] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object, o1.d] */
    public final void h(u uVar, int i6) {
        boolean z5;
        Drawable drawable;
        this.f23281a.a();
        synchronized (this.f23282b) {
            try {
                uVar.getClass();
                int i7 = this.f23284d.f6788i;
                if (i7 <= i6) {
                    Objects.toString(this.e);
                    if (i7 <= 4) {
                        ArrayList arrayList = new ArrayList();
                        u.a(uVar, arrayList);
                        int size = arrayList.size();
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8 + 1;
                            i8 = i9;
                        }
                    }
                }
                this.f23294p = null;
                this.f23303y = 5;
                ?? r9 = this.f23283c;
                if (r9 != 0) {
                    r9.i(this);
                }
                boolean z6 = true;
                this.f23301w = true;
                try {
                    ArrayList arrayList2 = this.f23290l;
                    if (arrayList2 != null) {
                        int size2 = arrayList2.size();
                        z5 = false;
                        int i10 = 0;
                        while (i10 < size2) {
                            Object obj = arrayList2.get(i10);
                            i10++;
                            e0 e0Var = (e0) obj;
                            ?? r6 = this.f23283c;
                            if (r6 != 0) {
                                r6.e().a();
                            }
                            e0Var.a();
                            z5 = true;
                        }
                    } else {
                        z5 = false;
                    }
                    if (!z5) {
                        ?? r12 = this.f23283c;
                        if (r12 != 0 && !r12.k(this)) {
                            z6 = false;
                        }
                        if (this.e == null) {
                            if (this.f23298t == null) {
                                this.g.getClass();
                                this.f23298t = null;
                            }
                            drawable = this.f23298t;
                        } else {
                            drawable = null;
                        }
                        if (drawable == null) {
                            if (this.f23296r == null) {
                                this.g.getClass();
                                this.f23296r = null;
                            }
                            drawable = this.f23296r;
                        }
                        if (drawable == null) {
                            drawable = e();
                        }
                        this.f23289k.d(drawable);
                    }
                } finally {
                    this.f23301w = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r9v14, types: [java.lang.Object, o1.d] */
    public final void i(z zVar, int i6, boolean z5) {
        Object obj;
        String str;
        this.f23281a.a();
        z zVar2 = null;
        try {
            synchronized (this.f23282b) {
                try {
                    this.f23294p = null;
                    if (zVar == null) {
                        h(new u("Expected to receive a Resource<R> with an object of " + this.f23285f + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj2 = zVar.get();
                    try {
                        if (obj2 != null && this.f23285f.isAssignableFrom(obj2.getClass())) {
                            ?? r9 = this.f23283c;
                            if (r9 != 0 && !r9.b(this)) {
                                this.f23293o = null;
                                this.f23303y = 4;
                                this.f23295q.getClass();
                                m.f(zVar);
                            }
                            k(zVar, obj2, i6);
                            return;
                        }
                        this.f23293o = null;
                        StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                        sb.append(this.f23285f);
                        sb.append(" but instead got ");
                        if (obj2 != null) {
                            obj = obj2.getClass();
                        } else {
                            obj = "";
                        }
                        sb.append(obj);
                        sb.append("{");
                        sb.append(obj2);
                        sb.append("} inside Resource{");
                        sb.append(zVar);
                        sb.append("}.");
                        if (obj2 != null) {
                            str = "";
                        } else {
                            str = " To indicate failure return a null Resource object, rather than a Resource object containing null data.";
                        }
                        sb.append(str);
                        h(new u(sb.toString()), 5);
                        this.f23295q.getClass();
                        m.f(zVar);
                    } catch (Throwable th) {
                        zVar2 = zVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (zVar2 != null) {
                this.f23295q.getClass();
                m.f(zVar2);
            }
            throw th3;
        }
    }

    @Override // o1.c
    public final boolean isRunning() {
        boolean z5;
        synchronized (this.f23282b) {
            int i6 = this.f23303y;
            if (i6 != 2 && i6 != 3) {
                z5 = false;
            }
            z5 = true;
        }
        return z5;
    }

    @Override // o1.c
    public final boolean j() {
        boolean z5;
        synchronized (this.f23282b) {
            if (this.f23303y == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o1.d] */
    public final void k(z zVar, Object obj, int i6) {
        ?? r12 = this.f23283c;
        if (r12 != 0) {
            r12.e().a();
        }
        this.f23303y = 4;
        this.f23293o = zVar;
        if (this.f23284d.f6788i <= 3) {
            Objects.toString(this.e);
            int i7 = s1.h.f23986a;
            SystemClock.elapsedRealtimeNanos();
        }
        if (r12 != 0) {
            r12.l(this);
        }
        this.f23301w = true;
        try {
            ArrayList arrayList = this.f23290l;
            if (arrayList != null) {
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj2 = arrayList.get(i8);
                    i8++;
                    ((e0) obj2).b(obj);
                }
            }
            this.f23289k.e(obj, this.f23291m.j(i6));
            this.f23301w = false;
        } catch (Throwable th) {
            this.f23301w = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(int i6, int i7) {
        int round;
        f fVar = this;
        int i8 = i6;
        fVar.f23281a.a();
        Object obj = fVar.f23282b;
        synchronized (obj) {
            try {
                try {
                    boolean z5 = f23280z;
                    if (z5) {
                        int i9 = s1.h.f23986a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    if (fVar.f23303y == 3) {
                        fVar.f23303y = 2;
                        fVar.g.getClass();
                        if (i8 != Integer.MIN_VALUE) {
                            i8 = Math.round(i8 * 1.0f);
                        }
                        fVar.f23299u = i8;
                        if (i7 == Integer.MIN_VALUE) {
                            round = i7;
                        } else {
                            round = Math.round(1.0f * i7);
                        }
                        fVar.f23300v = round;
                        if (z5) {
                            int i10 = s1.h.f23986a;
                            SystemClock.elapsedRealtimeNanos();
                        }
                        m mVar = fVar.f23295q;
                        try {
                            com.bumptech.glide.g gVar = fVar.f23284d;
                            Object obj2 = fVar.e;
                            a aVar = fVar.g;
                            try {
                                X0.f fVar2 = aVar.f23266r;
                                int i11 = fVar.f23299u;
                                try {
                                    int i12 = fVar.f23300v;
                                    Class cls = aVar.f23270v;
                                    try {
                                        Class cls2 = fVar.f23285f;
                                        h hVar = fVar.f23288j;
                                        try {
                                            k kVar = aVar.f23260l;
                                            s1.c cVar = aVar.f23269u;
                                            try {
                                                boolean z6 = aVar.f23267s;
                                                boolean z7 = aVar.f23274z;
                                                try {
                                                    i iVar = aVar.f23268t;
                                                    boolean z8 = aVar.f23263o;
                                                    boolean z9 = aVar.f23258A;
                                                    j jVar = fVar.f23292n;
                                                    fVar = obj;
                                                    try {
                                                        fVar.f23294p = mVar.a(gVar, obj2, fVar2, i11, i12, cls, cls2, hVar, kVar, cVar, z6, z7, iVar, z8, z9, fVar, jVar);
                                                        if (fVar.f23303y != 2) {
                                                            fVar.f23294p = null;
                                                        }
                                                        if (z5) {
                                                            int i13 = s1.h.f23986a;
                                                            SystemClock.elapsedRealtimeNanos();
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    fVar = obj;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                fVar = obj;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            fVar = obj;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        fVar = obj;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    fVar = obj;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                fVar = obj;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            fVar = obj;
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    fVar = obj;
                }
            } catch (Throwable th10) {
                th = th10;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.f23282b) {
            obj = this.e;
            cls = this.f23285f;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
