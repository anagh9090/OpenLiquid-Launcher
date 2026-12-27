package T4;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class v extends E {
    public static final t e = t.a("multipart/mixed");

    /* renamed from: f, reason: collision with root package name */
    public static final t f3466f;
    public static final byte[] g;

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f3467h;

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f3468i;

    /* renamed from: a, reason: collision with root package name */
    public final d5.i f3469a;

    /* renamed from: b, reason: collision with root package name */
    public final t f3470b;

    /* renamed from: c, reason: collision with root package name */
    public final List f3471c;

    /* renamed from: d, reason: collision with root package name */
    public long f3472d = -1;

    static {
        t.a("multipart/alternative");
        t.a("multipart/digest");
        t.a("multipart/parallel");
        f3466f = t.a("multipart/form-data");
        g = new byte[]{58, 32};
        f3467h = new byte[]{13, 10};
        f3468i = new byte[]{45, 45};
    }

    public v(d5.i iVar, t tVar, ArrayList arrayList) {
        this.f3469a = iVar;
        this.f3470b = t.a(tVar + "; boundary=" + iVar.l());
        this.f3471c = U4.b.j(arrayList);
    }

    @Override // T4.E
    public final long a() {
        long j6 = this.f3472d;
        if (j6 != -1) {
            return j6;
        }
        long d6 = d(null, true);
        this.f3472d = d6;
        return d6;
    }

    @Override // T4.E
    public final t b() {
        return this.f3470b;
    }

    @Override // T4.E
    public final void c(d5.g gVar) {
        d(gVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long d(d5.g gVar, boolean z5) {
        d5.f fVar;
        d5.g gVar2;
        if (z5) {
            Object obj = new Object();
            fVar = obj;
            gVar2 = obj;
        } else {
            fVar = null;
            gVar2 = gVar;
        }
        List list = this.f3471c;
        int size = list.size();
        long j6 = 0;
        int i6 = 0;
        while (true) {
            d5.i iVar = this.f3469a;
            byte[] bArr = f3468i;
            byte[] bArr2 = f3467h;
            if (i6 < size) {
                u uVar = (u) list.get(i6);
                p pVar = uVar.f3464a;
                gVar2.k(bArr);
                gVar2.e(iVar);
                gVar2.k(bArr2);
                int g5 = pVar.g();
                for (int i7 = 0; i7 < g5; i7++) {
                    gVar2.s(pVar.d(i7)).k(g).s(pVar.h(i7)).k(bArr2);
                }
                E e4 = uVar.f3465b;
                t b2 = e4.b();
                if (b2 != null) {
                    gVar2.s("Content-Type: ").s(b2.f3461a).k(bArr2);
                }
                long a6 = e4.a();
                if (a6 != -1) {
                    gVar2.s("Content-Length: ").u(a6).k(bArr2);
                } else if (z5) {
                    fVar.a();
                    return -1L;
                }
                gVar2.k(bArr2);
                if (z5) {
                    j6 += a6;
                } else {
                    e4.c(gVar2);
                }
                gVar2.k(bArr2);
                i6++;
            } else {
                gVar2.k(bArr);
                gVar2.e(iVar);
                gVar2.k(bArr);
                gVar2.k(bArr2);
                if (z5) {
                    long j7 = j6 + fVar.f21220l;
                    fVar.a();
                    return j7;
                }
                return j6;
            }
        }
    }
}
