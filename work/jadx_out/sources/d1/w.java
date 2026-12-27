package d1;

import java.util.ArrayList;
import java.util.List;
import t1.C2123b;

/* loaded from: classes.dex */
public final class w implements com.bumptech.glide.load.data.e, com.bumptech.glide.load.data.d {

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f21090k;

    /* renamed from: l, reason: collision with root package name */
    public final C2123b f21091l;

    /* renamed from: m, reason: collision with root package name */
    public int f21092m;

    /* renamed from: n, reason: collision with root package name */
    public com.bumptech.glide.h f21093n;

    /* renamed from: o, reason: collision with root package name */
    public com.bumptech.glide.load.data.d f21094o;

    /* renamed from: p, reason: collision with root package name */
    public List f21095p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f21096q;

    public w(ArrayList arrayList, C2123b c2123b) {
        this.f21091l = c2123b;
        if (!arrayList.isEmpty()) {
            this.f21090k = arrayList;
            this.f21092m = 0;
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        return ((com.bumptech.glide.load.data.e) this.f21090k.get(0)).a();
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        List list = this.f21095p;
        if (list != null) {
            this.f21091l.c(list);
        }
        this.f21095p = null;
        ArrayList arrayList = this.f21090k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((com.bumptech.glide.load.data.e) obj).b();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final int c() {
        return ((com.bumptech.glide.load.data.e) this.f21090k.get(0)).c();
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f21096q = true;
        ArrayList arrayList = this.f21090k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((com.bumptech.glide.load.data.e) obj).cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void d(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d dVar) {
        this.f21093n = hVar;
        this.f21094o = dVar;
        this.f21095p = (List) this.f21091l.a();
        ((com.bumptech.glide.load.data.e) this.f21090k.get(this.f21092m)).d(hVar, this);
        if (this.f21096q) {
            cancel();
        }
    }

    public final void e() {
        if (this.f21096q) {
            return;
        }
        if (this.f21092m < this.f21090k.size() - 1) {
            this.f21092m++;
            d(this.f21093n, this.f21094o);
        } else {
            s1.f.b(this.f21095p);
            this.f21094o.g(new Z0.u("Fetch failed", new ArrayList(this.f21095p)));
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void g(Exception exc) {
        List list = this.f21095p;
        s1.f.c(list, "Argument must not be null");
        list.add(exc);
        e();
    }

    @Override // com.bumptech.glide.load.data.d
    public final void h(Object obj) {
        if (obj != null) {
            this.f21094o.h(obj);
        } else {
            e();
        }
    }
}
