package com.bumptech.glide;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import com.bumptech.glide.manager.w;
import com.luutinhit.launcher6.leftpage.widgets.e0;
import i1.C1823b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import p1.C2003a;
import r.C2039e;

/* loaded from: classes.dex */
public class l extends o1.a {

    /* renamed from: B, reason: collision with root package name */
    public final Context f6805B;

    /* renamed from: C, reason: collision with root package name */
    public final o f6806C;

    /* renamed from: D, reason: collision with root package name */
    public final Class f6807D;

    /* renamed from: E, reason: collision with root package name */
    public final g f6808E;

    /* renamed from: F, reason: collision with root package name */
    public p f6809F;

    /* renamed from: G, reason: collision with root package name */
    public Object f6810G;

    /* renamed from: H, reason: collision with root package name */
    public ArrayList f6811H;

    /* renamed from: I, reason: collision with root package name */
    public l f6812I;

    /* renamed from: J, reason: collision with root package name */
    public l f6813J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f6814K = true;

    /* renamed from: L, reason: collision with root package name */
    public boolean f6815L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f6816M;

    static {
    }

    public l(c cVar, o oVar, Class cls, Context context) {
        o1.e eVar;
        this.f6806C = oVar;
        this.f6807D = cls;
        this.f6805B = context;
        C2039e c2039e = oVar.f6893k.f6757m.f6786f;
        p pVar = (p) c2039e.get(cls);
        if (pVar == null) {
            Iterator it = ((Z2.k) c2039e.entrySet()).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    pVar = (p) entry.getValue();
                }
            }
        }
        this.f6809F = pVar == null ? g.f6781k : pVar;
        this.f6808E = cVar.f6757m;
        Iterator it2 = oVar.f6901s.iterator();
        while (it2.hasNext()) {
            M((e0) it2.next());
        }
        synchronized (oVar) {
            eVar = oVar.f6902t;
        }
        a(eVar);
    }

    public l M(e0 e0Var) {
        if (this.f23273y) {
            return clone().M(e0Var);
        }
        if (e0Var != null) {
            if (this.f6811H == null) {
                this.f6811H = new ArrayList();
            }
            this.f6811H.add(e0Var);
        }
        C();
        return this;
    }

    @Override // o1.a
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public l a(o1.a aVar) {
        s1.f.b(aVar);
        return (l) super.a(aVar);
    }

    public final l O(l lVar) {
        PackageInfo packageInfo;
        String uuid;
        Context context = this.f6805B;
        l lVar2 = (l) lVar.G(context.getTheme());
        ConcurrentHashMap concurrentHashMap = r1.b.f23883a;
        String packageName = context.getPackageName();
        ConcurrentHashMap concurrentHashMap2 = r1.b.f23883a;
        X0.f fVar = (X0.f) concurrentHashMap2.get(packageName);
        if (fVar == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                context.getPackageName();
                packageInfo = null;
            }
            if (packageInfo != null) {
                uuid = String.valueOf(packageInfo.versionCode);
            } else {
                uuid = UUID.randomUUID().toString();
            }
            r1.d dVar = new r1.d(uuid);
            X0.f fVar2 = (X0.f) concurrentHashMap2.putIfAbsent(packageName, dVar);
            if (fVar2 == null) {
                fVar = dVar;
            } else {
                fVar = fVar2;
            }
        }
        return (l) lVar2.E(new r1.a(context.getResources().getConfiguration().uiMode & 48, fVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final o1.c P(Object obj, p1.f fVar, o1.d dVar, p pVar, h hVar, int i6, int i7, o1.a aVar) {
        o1.d dVar2;
        o1.d dVar3;
        o1.a aVar2;
        o1.f fVar2;
        p pVar2;
        h hVar2;
        if (this.f6813J != null) {
            dVar3 = new o1.b(obj, dVar);
            dVar2 = dVar3;
        } else {
            dVar2 = null;
            dVar3 = dVar;
        }
        l lVar = this.f6812I;
        if (lVar != null) {
            if (!this.f6816M) {
                p pVar3 = lVar.f6809F;
                if (lVar.f6814K) {
                    pVar2 = pVar;
                } else {
                    pVar2 = pVar3;
                }
                if (o1.a.r(lVar.f23259k, 8)) {
                    hVar2 = this.f6812I.f23261m;
                } else {
                    int ordinal = hVar.ordinal();
                    if (ordinal != 0 && ordinal != 1) {
                        if (ordinal != 2) {
                            if (ordinal == 3) {
                                hVar2 = h.f6792m;
                            } else {
                                throw new IllegalArgumentException("unknown priority: " + this.f23261m);
                            }
                        } else {
                            hVar2 = h.f6791l;
                        }
                    } else {
                        hVar2 = h.f6790k;
                    }
                }
                h hVar3 = hVar2;
                l lVar2 = this.f6812I;
                int i8 = lVar2.f23265q;
                int i9 = lVar2.f23264p;
                if (s1.m.i(i6, i7)) {
                    l lVar3 = this.f6812I;
                    if (!s1.m.i(lVar3.f23265q, lVar3.f23264p)) {
                        i8 = aVar.f23265q;
                        i9 = aVar.f23264p;
                    }
                }
                int i10 = i9;
                int i11 = i8;
                o1.g gVar = new o1.g(obj, dVar3);
                Object obj2 = this.f6810G;
                ArrayList arrayList = this.f6811H;
                o1.g gVar2 = gVar;
                g gVar3 = this.f6808E;
                o1.f fVar3 = new o1.f(this.f6805B, gVar3, obj, obj2, this.f6807D, aVar, i6, i7, hVar, fVar, arrayList, gVar2, gVar3.g, pVar.f6903k);
                this.f6816M = true;
                l lVar4 = this.f6812I;
                o1.c P5 = lVar4.P(obj, fVar, gVar2, pVar2, hVar3, i11, i10, lVar4);
                this.f6816M = false;
                gVar2.f23306c = fVar3;
                gVar2.f23307d = P5;
                aVar2 = aVar;
                fVar2 = gVar2;
            } else {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
        } else {
            Object obj3 = this.f6810G;
            ArrayList arrayList2 = this.f6811H;
            g gVar4 = this.f6808E;
            aVar2 = aVar;
            fVar2 = new o1.f(this.f6805B, gVar4, obj, obj3, this.f6807D, aVar2, i6, i7, hVar, fVar, arrayList2, dVar3, gVar4.g, pVar.f6903k);
        }
        if (dVar2 == null) {
            return fVar2;
        }
        l lVar5 = this.f6813J;
        int i12 = lVar5.f23265q;
        int i13 = lVar5.f23264p;
        if (s1.m.i(i6, i7)) {
            l lVar6 = this.f6813J;
            if (!s1.m.i(lVar6.f23265q, lVar6.f23264p)) {
                i12 = aVar2.f23265q;
                i13 = aVar2.f23264p;
            }
        }
        int i14 = i13;
        l lVar7 = this.f6813J;
        o1.b bVar = dVar2;
        o1.c P6 = lVar7.P(obj, fVar, bVar, lVar7.f6809F, lVar7.f23261m, i12, i14, lVar7);
        bVar.f23277c = fVar2;
        bVar.f23278d = P6;
        return bVar;
    }

    @Override // o1.a
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public l clone() {
        l lVar = (l) super.clone();
        lVar.f6809F = lVar.f6809F.clone();
        if (lVar.f6811H != null) {
            lVar.f6811H = new ArrayList(lVar.f6811H);
        }
        l lVar2 = lVar.f6812I;
        if (lVar2 != null) {
            lVar.f6812I = lVar2.clone();
        }
        l lVar3 = lVar.f6813J;
        if (lVar3 != null) {
            lVar.f6813J = lVar3.clone();
        }
        return lVar;
    }

    public l R(l lVar) {
        if (this.f23273y) {
            return clone().R(lVar);
        }
        this.f6813J = lVar;
        C();
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(ImageView imageView) {
        o1.a aVar;
        Class cls;
        C2003a c2003a;
        s1.m.a();
        s1.f.b(imageView);
        if (!o1.a.r(this.f23259k, 2048) && imageView.getScaleType() != null) {
            switch (k.f6803a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVar = clone().t();
                    break;
                case 2:
                    aVar = clone().u();
                    break;
                case 3:
                case 4:
                case 5:
                    aVar = clone().v();
                    break;
                case 6:
                    aVar = clone().u();
                    break;
            }
            this.f6808E.f6784c.getClass();
            cls = this.f6807D;
            if (!Bitmap.class.equals(cls)) {
                c2003a = new C2003a(imageView, 0);
            } else if (Drawable.class.isAssignableFrom(cls)) {
                c2003a = new C2003a(imageView, 1);
            } else {
                throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
            }
            T(c2003a, aVar);
        }
        aVar = this;
        this.f6808E.f6784c.getClass();
        cls = this.f6807D;
        if (!Bitmap.class.equals(cls)) {
        }
        T(c2003a, aVar);
    }

    public final void T(p1.f fVar, o1.a aVar) {
        s1.f.b(fVar);
        if (this.f6815L) {
            o1.c P5 = P(new Object(), fVar, null, this.f6809F, aVar.f23261m, aVar.f23265q, aVar.f23264p, aVar);
            o1.c i6 = fVar.i();
            if (P5.d(i6) && (aVar.f23263o || !i6.j())) {
                s1.f.c(i6, "Argument must not be null");
                if (!i6.isRunning()) {
                    i6.g();
                    return;
                }
                return;
            }
            this.f6806C.o(fVar);
            fVar.c(P5);
            o oVar = this.f6806C;
            synchronized (oVar) {
                oVar.f6898p.f6889k.add(fVar);
                w wVar = oVar.f6896n;
                ((Set) wVar.f6888n).add(P5);
                if (!wVar.f6887m) {
                    P5.g();
                } else {
                    P5.clear();
                    Log.isLoggable("RequestTracker", 2);
                    ((HashSet) wVar.f6886l).add(P5);
                }
            }
            return;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    public l U(e0 e0Var) {
        if (this.f23273y) {
            return clone().U(e0Var);
        }
        this.f6811H = null;
        return M(e0Var);
    }

    public l V(W0.d dVar) {
        return Z(dVar);
    }

    public l W(Uri uri) {
        l Z5 = Z(uri);
        if (uri != null && "android.resource".equals(uri.getScheme())) {
            return O(Z5);
        }
        return Z5;
    }

    public l X(Integer num) {
        return O(Z(num));
    }

    public l Y(String str) {
        return Z(str);
    }

    public final l Z(Object obj) {
        if (this.f23273y) {
            return clone().Z(obj);
        }
        this.f6810G = obj;
        this.f6815L = true;
        C();
        return this;
    }

    public l a0(C1823b c1823b) {
        if (this.f23273y) {
            return clone().a0(c1823b);
        }
        this.f6809F = c1823b;
        this.f6814K = false;
        C();
        return this;
    }

    @Override // o1.a
    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (super.equals(lVar)) {
                if (Objects.equals(this.f6807D, lVar.f6807D) && this.f6809F.equals(lVar.f6809F) && Objects.equals(this.f6810G, lVar.f6810G) && Objects.equals(this.f6811H, lVar.f6811H) && Objects.equals(this.f6812I, lVar.f6812I) && Objects.equals(this.f6813J, lVar.f6813J) && this.f6814K == lVar.f6814K && this.f6815L == lVar.f6815L) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // o1.a
    public final int hashCode() {
        return s1.m.g(this.f6815L ? 1 : 0, s1.m.g(this.f6814K ? 1 : 0, s1.m.h(s1.m.h(s1.m.h(s1.m.h(s1.m.h(s1.m.h(s1.m.h(super.hashCode(), this.f6807D), this.f6809F), this.f6810G), this.f6811H), this.f6812I), this.f6813J), null)));
    }
}
