package x1;

import Z0.h;
import com.google.android.gms.internal.ads.C1255tD;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public boolean f25020a;

    /* renamed from: b, reason: collision with root package name */
    public int f25021b;

    /* renamed from: c, reason: collision with root package name */
    public int f25022c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f25023d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public Object f25024f;
    public boolean g;

    public c() {
        this.f25020a = false;
        this.f25021b = -1;
        this.f25022c = 0;
        this.f25023d = false;
        this.e = 1;
        this.g = false;
    }

    public void a(int i6) {
        boolean z5 = true;
        if (1 != ((this.f25020a ? 1 : 0) | i6)) {
            z5 = false;
        }
        this.f25020a = z5;
        this.f25021b += i6;
    }

    public c(C1255tD c1255tD) {
        this.f25024f = c1255tD;
    }

    public /* synthetic */ c(c cVar) {
        this.f25020a = cVar.f25020a;
        this.f25021b = cVar.f25021b;
        this.f25022c = cVar.f25022c;
        this.f25023d = cVar.f25023d;
        this.e = cVar.e;
        this.f25024f = (h) cVar.f25024f;
        this.g = cVar.g;
    }
}
