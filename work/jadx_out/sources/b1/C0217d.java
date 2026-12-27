package b1;

import W4.h;
import X0.i;
import android.util.Log;
import com.google.android.gms.internal.ads.C0690ga;
import com.google.android.gms.internal.ads.V9;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: b1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0217d implements InterfaceC0214a {

    /* renamed from: k, reason: collision with root package name */
    public final long f6677k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f6678l;

    /* renamed from: m, reason: collision with root package name */
    public final Serializable f6679m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f6680n;

    /* renamed from: o, reason: collision with root package name */
    public Object f6681o;

    public /* synthetic */ C0217d(h hVar, ArrayList arrayList, long j6, C0690ga c0690ga, V9 v9) {
        this.f6678l = hVar;
        this.f6679m = arrayList;
        this.f6677k = j6;
        this.f6680n = c0690ga;
        this.f6681o = v9;
    }

    public synchronized V0.d a() {
        try {
            if (((V0.d) this.f6681o) == null) {
                this.f6681o = V0.d.z((File) this.f6679m, this.f6677k);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (V0.d) this.f6681o;
    }

    @Override // b1.InterfaceC0214a
    public void e(X0.f fVar, g2.e eVar) {
        C0215b c0215b;
        V0.d a6;
        boolean z5;
        String T5 = ((m2.h) this.f6678l).T(fVar);
        g2.g gVar = (g2.g) this.f6680n;
        synchronized (gVar) {
            try {
                c0215b = (C0215b) ((HashMap) gVar.f21504l).get(T5);
                if (c0215b == null) {
                    c0215b = ((C0216c) gVar.f21505m).a();
                    ((HashMap) gVar.f21504l).put(T5, c0215b);
                }
                c0215b.f6675b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        c0215b.f6674a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(fVar);
            }
            try {
                a6 = a();
            } catch (IOException unused) {
                Log.isLoggable("DiskLruCacheWrapper", 5);
            }
            if (a6.p(T5) != null) {
                return;
            }
            V0.b j6 = a6.j(T5);
            if (j6 != null) {
                try {
                    if (((X0.b) eVar.f21497l).e(eVar.f21498m, j6.d(), (i) eVar.f21499n)) {
                        V0.d.a((V0.d) j6.f3639n, j6, true);
                        j6.f3636k = true;
                    }
                    if (!z5) {
                        try {
                            j6.c();
                        } catch (IOException unused2) {
                        }
                    }
                    return;
                } finally {
                    if (!j6.f3636k) {
                        try {
                            j6.c();
                        } catch (IOException unused3) {
                        }
                    }
                }
            }
            throw new IllegalStateException("Had two simultaneous puts for: ".concat(T5));
        } finally {
            ((g2.g) this.f6680n).T(T5);
        }
    }

    @Override // b1.InterfaceC0214a
    public File i(X0.f fVar) {
        String T5 = ((m2.h) this.f6678l).T(fVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(fVar);
        }
        try {
            f5.h p5 = a().p(T5);
            if (p5 != null) {
                return ((File[]) p5.f21401l)[0];
            }
            return null;
        } catch (IOException unused) {
            Log.isLoggable("DiskLruCacheWrapper", 5);
            return null;
        }
    }

    public C0217d(File file) {
        this.f6680n = new g2.g(15);
        this.f6679m = file;
        this.f6677k = 262144000L;
        this.f6678l = new m2.h(17);
    }
}
