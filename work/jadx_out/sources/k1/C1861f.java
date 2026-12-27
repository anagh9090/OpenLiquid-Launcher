package k1;

import X0.m;
import Z0.k;
import a1.InterfaceC0151a;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.l;
import com.bumptech.glide.o;
import java.util.ArrayList;

/* renamed from: k1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1861f {

    /* renamed from: a, reason: collision with root package name */
    public final W0.d f21977a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f21978b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f21979c;

    /* renamed from: d, reason: collision with root package name */
    public final o f21980d;
    public final InterfaceC0151a e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f21981f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public l f21982h;

    /* renamed from: i, reason: collision with root package name */
    public C1859d f21983i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f21984j;

    /* renamed from: k, reason: collision with root package name */
    public C1859d f21985k;

    /* renamed from: l, reason: collision with root package name */
    public Bitmap f21986l;

    /* renamed from: m, reason: collision with root package name */
    public C1859d f21987m;

    /* renamed from: n, reason: collision with root package name */
    public int f21988n;

    /* renamed from: o, reason: collision with root package name */
    public int f21989o;

    /* renamed from: p, reason: collision with root package name */
    public int f21990p;

    public C1861f(com.bumptech.glide.c cVar, W0.d dVar, int i6, int i7, Bitmap bitmap) {
        f1.d dVar2 = f1.d.f21357b;
        InterfaceC0151a interfaceC0151a = cVar.f6755k;
        com.bumptech.glide.g gVar = cVar.f6757m;
        o g = com.bumptech.glide.c.g(gVar.getBaseContext());
        l a6 = com.bumptech.glide.c.g(gVar.getBaseContext()).l().a(((o1.e) ((o1.e) ((o1.e) new o1.a().i(k.f4259c)).L()).F(true)).x(i6, i7));
        this.f21979c = new ArrayList();
        this.f21980d = g;
        Handler handler = new Handler(Looper.getMainLooper(), new K3.b(3, this));
        this.e = interfaceC0151a;
        this.f21978b = handler;
        this.f21982h = a6;
        this.f21977a = dVar;
        c(dVar2, bitmap);
    }

    public final void a() {
        int i6;
        int i7;
        if (this.f21981f && !this.g) {
            C1859d c1859d = this.f21987m;
            if (c1859d != null) {
                this.f21987m = null;
                b(c1859d);
                return;
            }
            this.g = true;
            W0.d dVar = this.f21977a;
            W0.b bVar = dVar.f3806l;
            int i8 = bVar.f3786c;
            if (i8 > 0 && (i7 = dVar.f3805k) >= 0) {
                if (i7 >= 0 && i7 < i8) {
                    i6 = ((W0.a) bVar.e.get(i7)).f3781i;
                } else {
                    i6 = -1;
                }
            } else {
                i6 = 0;
            }
            long uptimeMillis = SystemClock.uptimeMillis() + i6;
            int i9 = (dVar.f3805k + 1) % dVar.f3806l.f3786c;
            dVar.f3805k = i9;
            this.f21985k = new C1859d(this.f21978b, i9, uptimeMillis);
            l V5 = this.f21982h.a((o1.e) new o1.a().E(new r1.d(Double.valueOf(Math.random())))).V(dVar);
            V5.T(this.f21985k, V5);
        }
    }

    public final void b(C1859d c1859d) {
        int i6;
        this.g = false;
        boolean z5 = this.f21984j;
        Handler handler = this.f21978b;
        if (z5) {
            handler.obtainMessage(2, c1859d).sendToTarget();
            return;
        }
        if (!this.f21981f) {
            this.f21987m = c1859d;
            return;
        }
        if (c1859d.f21976q != null) {
            Bitmap bitmap = this.f21986l;
            if (bitmap != null) {
                this.e.c(bitmap);
                this.f21986l = null;
            }
            C1859d c1859d2 = this.f21983i;
            this.f21983i = c1859d;
            ArrayList arrayList = this.f21979c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C1857b c1857b = (C1857b) ((InterfaceC1860e) arrayList.get(size));
                Object callback = c1857b.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    c1857b.stop();
                    c1857b.invalidateSelf();
                } else {
                    c1857b.invalidateSelf();
                    C1859d c1859d3 = ((C1861f) c1857b.f21962k.f671b).f21983i;
                    if (c1859d3 != null) {
                        i6 = c1859d3.f21974o;
                    } else {
                        i6 = -1;
                    }
                    if (i6 == r5.f21977a.f3806l.f3786c - 1) {
                        c1857b.f21967p++;
                    }
                    int i7 = c1857b.f21968q;
                    if (i7 != -1 && c1857b.f21967p >= i7) {
                        c1857b.stop();
                    }
                }
            }
            if (c1859d2 != null) {
                handler.obtainMessage(2, c1859d2).sendToTarget();
            }
        }
        a();
    }

    public final void c(m mVar, Bitmap bitmap) {
        s1.f.c(mVar, "Argument must not be null");
        s1.f.c(bitmap, "Argument must not be null");
        this.f21986l = bitmap;
        this.f21982h = this.f21982h.a(new o1.a().H(mVar, true));
        this.f21988n = s1.m.c(bitmap);
        this.f21989o = bitmap.getWidth();
        this.f21990p = bitmap.getHeight();
    }
}
