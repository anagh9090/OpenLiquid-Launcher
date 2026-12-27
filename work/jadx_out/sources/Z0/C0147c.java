package Z0;

import java.io.File;
import java.util.List;

/* renamed from: Z0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0147c implements f, com.bumptech.glide.load.data.d {

    /* renamed from: k, reason: collision with root package name */
    public final List f4194k;

    /* renamed from: l, reason: collision with root package name */
    public final g f4195l;

    /* renamed from: m, reason: collision with root package name */
    public final e f4196m;

    /* renamed from: n, reason: collision with root package name */
    public int f4197n = -1;

    /* renamed from: o, reason: collision with root package name */
    public X0.f f4198o;

    /* renamed from: p, reason: collision with root package name */
    public List f4199p;

    /* renamed from: q, reason: collision with root package name */
    public int f4200q;

    /* renamed from: r, reason: collision with root package name */
    public volatile d1.r f4201r;

    /* renamed from: s, reason: collision with root package name */
    public File f4202s;

    public C0147c(List list, g gVar, e eVar) {
        this.f4194k = list;
        this.f4195l = gVar;
        this.f4196m = eVar;
    }

    @Override // Z0.f
    public final boolean b() {
        while (true) {
            List list = this.f4199p;
            boolean z5 = false;
            if (list != null && this.f4200q < list.size()) {
                this.f4201r = null;
                while (!z5 && this.f4200q < this.f4199p.size()) {
                    List list2 = this.f4199p;
                    int i6 = this.f4200q;
                    this.f4200q = i6 + 1;
                    d1.s sVar = (d1.s) list2.get(i6);
                    File file = this.f4202s;
                    g gVar = this.f4195l;
                    this.f4201r = sVar.a(file, gVar.e, gVar.f4209f, gVar.f4211i);
                    if (this.f4201r != null && this.f4195l.c(this.f4201r.f21086c.a()) != null) {
                        this.f4201r.f21086c.d(this.f4195l.f4217o, this);
                        z5 = true;
                    }
                }
                return z5;
            }
            int i7 = this.f4197n + 1;
            this.f4197n = i7;
            if (i7 >= this.f4194k.size()) {
                return false;
            }
            X0.f fVar = (X0.f) this.f4194k.get(this.f4197n);
            g gVar2 = this.f4195l;
            File i8 = gVar2.f4210h.a().i(new d(fVar, gVar2.f4216n));
            this.f4202s = i8;
            if (i8 != null) {
                this.f4198o = fVar;
                this.f4199p = this.f4195l.f4207c.b().g(i8);
                this.f4200q = 0;
            }
        }
    }

    @Override // Z0.f
    public final void cancel() {
        d1.r rVar = this.f4201r;
        if (rVar != null) {
            rVar.f21086c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void g(Exception exc) {
        this.f4196m.c(this.f4198o, exc, this.f4201r.f21086c, 3);
    }

    @Override // com.bumptech.glide.load.data.d
    public final void h(Object obj) {
        this.f4196m.a(this.f4198o, obj, this.f4201r.f21086c, 3, this.f4198o);
    }
}
