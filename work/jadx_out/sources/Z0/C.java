package Z0;

import android.os.SystemClock;
import android.util.Log;
import b1.InterfaceC0214a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public final class C implements f, e {

    /* renamed from: k, reason: collision with root package name */
    public final g f4184k;

    /* renamed from: l, reason: collision with root package name */
    public final i f4185l;

    /* renamed from: m, reason: collision with root package name */
    public volatile int f4186m;

    /* renamed from: n, reason: collision with root package name */
    public volatile C0147c f4187n;

    /* renamed from: o, reason: collision with root package name */
    public volatile Object f4188o;

    /* renamed from: p, reason: collision with root package name */
    public volatile d1.r f4189p;

    /* renamed from: q, reason: collision with root package name */
    public volatile d f4190q;

    public C(g gVar, i iVar) {
        this.f4184k = gVar;
        this.f4185l = iVar;
    }

    @Override // Z0.e
    public final void a(X0.f fVar, Object obj, com.bumptech.glide.load.data.e eVar, int i6, X0.f fVar2) {
        this.f4185l.a(fVar, obj, eVar, this.f4189p.f21086c.c(), fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if (d(r0) == false) goto L13;
     */
    @Override // Z0.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b() {
        if (this.f4188o != null) {
            Object obj = this.f4188o;
            this.f4188o = null;
            try {
            } catch (IOException unused) {
                Log.isLoggable("SourceGenerator", 3);
            }
        }
        if (this.f4187n == null || !this.f4187n.b()) {
            this.f4187n = null;
            this.f4189p = null;
            boolean z5 = false;
            while (!z5 && this.f4186m < this.f4184k.b().size()) {
                ArrayList b2 = this.f4184k.b();
                int i6 = this.f4186m;
                this.f4186m = i6 + 1;
                this.f4189p = (d1.r) b2.get(i6);
                if (this.f4189p != null && (this.f4184k.f4218p.a(this.f4189p.f21086c.c()) || this.f4184k.c(this.f4189p.f21086c.a()) != null)) {
                    this.f4189p.f21086c.d(this.f4184k.f4217o, new m2.h(13, this, this.f4189p));
                    z5 = true;
                }
            }
            return z5;
        }
        return true;
    }

    @Override // Z0.e
    public final void c(X0.f fVar, Exception exc, com.bumptech.glide.load.data.e eVar, int i6) {
        this.f4185l.c(fVar, exc, eVar, this.f4189p.f21086c.c());
    }

    @Override // Z0.f
    public final void cancel() {
        d1.r rVar = this.f4189p;
        if (rVar != null) {
            rVar.f21086c.cancel();
        }
    }

    public final boolean d(Object obj) {
        Throwable th;
        int i6 = s1.h.f23986a;
        SystemClock.elapsedRealtimeNanos();
        boolean z5 = false;
        try {
            com.bumptech.glide.load.data.g h6 = this.f4184k.f4207c.b().h(obj);
            Object a6 = h6.a();
            X0.b d6 = this.f4184k.d(a6);
            g2.e eVar = new g2.e(d6, a6, this.f4184k.f4211i, 11);
            X0.f fVar = this.f4189p.f21084a;
            g gVar = this.f4184k;
            d dVar = new d(fVar, gVar.f4216n);
            InterfaceC0214a a7 = gVar.f4210h.a();
            a7.e(dVar, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                dVar.toString();
                obj.toString();
                d6.toString();
                SystemClock.elapsedRealtimeNanos();
            }
            if (a7.i(dVar) != null) {
                this.f4190q = dVar;
                this.f4187n = new C0147c(Collections.singletonList(this.f4189p.f21084a), this.f4184k, this);
                this.f4189p.f21086c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.f4190q);
                obj.toString();
            }
            try {
                this.f4185l.a(this.f4189p.f21084a, h6.a(), this.f4189p.f21086c, this.f4189p.f21086c.c(), this.f4189p.f21084a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z5 = true;
                if (!z5) {
                    this.f4189p.f21086c.b();
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
