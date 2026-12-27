package Z0;

import android.os.SystemClock;
import android.util.Log;
import b1.C0218e;
import com.google.android.gms.internal.ads.C0431ad;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import m.Q0;
import t1.C2123b;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f4265h = Log.isLoggable("Engine", 2);

    /* renamed from: a, reason: collision with root package name */
    public final w f4266a;

    /* renamed from: b, reason: collision with root package name */
    public final T1.j f4267b;

    /* renamed from: c, reason: collision with root package name */
    public final C0218e f4268c;

    /* renamed from: d, reason: collision with root package name */
    public final Q0 f4269d;
    public final M.f e;

    /* renamed from: f, reason: collision with root package name */
    public final G.d f4270f;
    public final C0431ad g;

    public m(C0218e c0218e, androidx.media.j jVar, c1.e eVar, c1.e eVar2, c1.e eVar3, c1.e eVar4) {
        this.f4268c = c0218e;
        l lVar = new l(jVar);
        C0431ad c0431ad = new C0431ad(3);
        this.g = c0431ad;
        synchronized (this) {
            try {
                try {
                    synchronized (c0431ad) {
                        try {
                            c0431ad.f11335o = this;
                        } catch (Throwable th) {
                            th = th;
                            while (true) {
                                try {
                                    break;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            throw th;
                        }
                    }
                    this.f4267b = new T1.j(15);
                    this.f4266a = new w(0);
                    this.f4269d = new Q0(eVar, eVar2, eVar3, eVar4, this, this);
                    this.f4270f = new G.d(lVar);
                    this.e = new M.f(1);
                    c0218e.f6682n = this;
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        }
    }

    public static void f(z zVar) {
        if (zVar instanceof s) {
            ((s) zVar).b();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    public final g2.e a(com.bumptech.glide.g gVar, Object obj, X0.f fVar, int i6, int i7, Class cls, Class cls2, com.bumptech.glide.h hVar, k kVar, s1.c cVar, boolean z5, boolean z6, X0.i iVar, boolean z7, boolean z8, o1.f fVar2, r2.j jVar) {
        long j6;
        if (f4265h) {
            int i8 = s1.h.f23986a;
            j6 = SystemClock.elapsedRealtimeNanos();
        } else {
            j6 = 0;
        }
        this.f4267b.getClass();
        r rVar = new r(obj, fVar, i6, i7, cVar, cls, cls2, iVar);
        synchronized (this) {
            try {
                s c6 = c(rVar, z7, j6);
                if (c6 == null) {
                    return g(gVar, obj, fVar, i6, i7, cls, cls2, hVar, kVar, cVar, z5, z6, iVar, z7, z8, fVar2, jVar, rVar, j6);
                }
                fVar2.i(c6, 5, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final s b(r rVar) {
        s sVar;
        Object obj;
        m mVar;
        r rVar2;
        C0218e c0218e = this.f4268c;
        synchronized (c0218e) {
            try {
                s1.i iVar = (s1.i) ((LinkedHashMap) c0218e.f7073m).remove(rVar);
                sVar = null;
                if (iVar == null) {
                    obj = null;
                } else {
                    c0218e.f7072l -= iVar.f23988b;
                    obj = iVar.f23987a;
                }
            } catch (Throwable th) {
                th = th;
                while (true) {
                    try {
                        break;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                throw th;
            }
        }
        z zVar = (z) obj;
        if (zVar != null) {
            if (zVar instanceof s) {
                sVar = (s) zVar;
            } else {
                mVar = this;
                rVar2 = rVar;
                sVar = new s(zVar, true, true, rVar2, mVar);
                if (sVar != null) {
                    sVar.a();
                    mVar.g.a(rVar2, sVar);
                }
                return sVar;
            }
        }
        mVar = this;
        rVar2 = rVar;
        if (sVar != null) {
        }
        return sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final s c(r rVar, boolean z5, long j6) {
        s sVar;
        if (z5) {
            C0431ad c0431ad = this.g;
            synchronized (c0431ad) {
                C0145a c0145a = (C0145a) ((HashMap) c0431ad.f11333m).get(rVar);
                if (c0145a == null) {
                    sVar = null;
                } else {
                    sVar = (s) c0145a.get();
                    if (sVar == null) {
                        c0431ad.b(c0145a);
                    }
                }
            }
            if (sVar != null) {
                sVar.a();
            }
            if (sVar != null) {
                if (f4265h) {
                    int i6 = s1.h.f23986a;
                    SystemClock.elapsedRealtimeNanos();
                    Objects.toString(rVar);
                }
                return sVar;
            }
            s b2 = b(rVar);
            if (b2 != null) {
                if (f4265h) {
                    int i7 = s1.h.f23986a;
                    SystemClock.elapsedRealtimeNanos();
                    Objects.toString(rVar);
                }
                return b2;
            }
        }
        return null;
    }

    public final synchronized void d(q qVar, r rVar, s sVar) {
        if (sVar != null) {
            try {
                if (sVar.f4307k) {
                    this.g.a(rVar, sVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        w wVar = this.f4266a;
        wVar.getClass();
        qVar.getClass();
        HashMap hashMap = wVar.f4322a;
        if (qVar.equals(hashMap.get(rVar))) {
            hashMap.remove(rVar);
        }
    }

    public final void e(r rVar, s sVar) {
        C0431ad c0431ad = this.g;
        synchronized (c0431ad) {
            C0145a c0145a = (C0145a) ((HashMap) c0431ad.f11333m).remove(rVar);
            if (c0145a != null) {
                c0145a.f4193c = null;
                c0145a.clear();
            }
        }
        if (sVar.f4307k) {
        } else {
            this.e.c(sVar, false);
        }
    }

    public final g2.e g(com.bumptech.glide.g gVar, Object obj, X0.f fVar, int i6, int i7, Class cls, Class cls2, com.bumptech.glide.h hVar, k kVar, s1.c cVar, boolean z5, boolean z6, X0.i iVar, boolean z7, boolean z8, o1.f fVar2, r2.j jVar, r rVar, long j6) {
        q qVar = (q) this.f4266a.f4322a.get(rVar);
        if (qVar != null) {
            qVar.a(fVar2, jVar);
            if (f4265h) {
                int i8 = s1.h.f23986a;
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(rVar);
            }
            return new g2.e(this, fVar2, qVar);
        }
        q qVar2 = (q) ((C2123b) this.f4269d.g).a();
        synchronized (qVar2) {
            qVar2.f4294u = rVar;
            qVar2.f4295v = z7;
            qVar2.f4296w = z8;
        }
        G.d dVar = this.f4270f;
        i iVar2 = (i) ((C2123b) dVar.f1220d).a();
        int i9 = dVar.f1218b;
        dVar.f1218b = i9 + 1;
        g gVar2 = iVar2.f4238k;
        gVar2.f4207c = gVar;
        gVar2.f4208d = obj;
        gVar2.f4216n = fVar;
        gVar2.e = i6;
        gVar2.f4209f = i7;
        gVar2.f4218p = kVar;
        gVar2.g = cls;
        gVar2.f4210h = iVar2.f4241n;
        gVar2.f4213k = cls2;
        gVar2.f4217o = hVar;
        gVar2.f4211i = iVar;
        gVar2.f4212j = cVar;
        gVar2.f4219q = z5;
        gVar2.f4220r = z6;
        iVar2.f4245r = gVar;
        iVar2.f4246s = fVar;
        iVar2.f4247t = hVar;
        iVar2.f4248u = rVar;
        iVar2.f4249v = i6;
        iVar2.f4250w = i7;
        iVar2.f4251x = kVar;
        iVar2.f4252y = iVar;
        iVar2.f4253z = qVar2;
        iVar2.f4224A = i9;
        iVar2.f4236M = 1;
        iVar2.f4225B = obj;
        w wVar = this.f4266a;
        wVar.getClass();
        wVar.f4322a.put(rVar, qVar2);
        qVar2.a(fVar2, jVar);
        qVar2.k(iVar2);
        if (f4265h) {
            int i10 = s1.h.f23986a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(rVar);
        }
        return new g2.e(this, fVar2, qVar2);
    }
}
