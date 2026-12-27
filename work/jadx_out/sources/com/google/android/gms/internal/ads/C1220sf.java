package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.sf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1220sf {

    /* renamed from: a, reason: collision with root package name */
    public final int f14108a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14109b;

    /* renamed from: c, reason: collision with root package name */
    public final Iu f14110c;

    /* renamed from: d, reason: collision with root package name */
    public final Iu f14111d;
    public final Iu e;

    /* renamed from: f, reason: collision with root package name */
    public final C0408Ze f14112f;
    public final Iu g;

    /* renamed from: h, reason: collision with root package name */
    public final int f14113h;

    /* renamed from: i, reason: collision with root package name */
    public final Nu f14114i;

    /* renamed from: j, reason: collision with root package name */
    public final AbstractC1323uu f14115j;

    static {
        new C1220sf(new C0913lf());
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
        Integer.toString(31, 36);
    }

    public C1220sf(C0913lf c0913lf) {
        this.f14108a = c0913lf.f12954a;
        this.f14109b = c0913lf.f12955b;
        this.f14110c = c0913lf.f12956c;
        this.f14111d = c0913lf.f12957d;
        this.e = c0913lf.e;
        this.f14112f = c0913lf.f12958f;
        this.g = c0913lf.g;
        this.f14113h = c0913lf.f12959h;
        this.f14114i = Nu.a(c0913lf.f12960i);
        Object[] array = c0913lf.f12961j.toArray();
        this.f14115j = AbstractC1323uu.o(array.length, array);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C1220sf c1220sf = (C1220sf) obj;
                if (this.f14108a == c1220sf.f14108a && this.f14109b == c1220sf.f14109b && this.f14110c.equals(c1220sf.f14110c) && this.f14111d.equals(c1220sf.f14111d) && this.e.equals(c1220sf.e) && this.f14112f.equals(c1220sf.f14112f) && this.g.equals(c1220sf.g) && this.f14113h == c1220sf.f14113h) {
                    Nu nu = this.f14114i;
                    nu.getClass();
                    if (At.x(c1220sf.f14114i, nu) && this.f14115j.equals(c1220sf.f14115j)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f14115j.hashCode() + ((this.f14114i.hashCode() + ((((this.g.hashCode() + ((((this.e.hashCode() + ((((((this.f14111d.hashCode() + ((this.f14110c.hashCode() + ((((1871669920 + this.f14108a) * 31) + this.f14109b) * 31)) * 961)) * 961) + Integer.MAX_VALUE) * 31) + Integer.MAX_VALUE) * 31)) * 31) + 29791) * 31)) * 31) + this.f14113h) * 887503681)) * 31);
    }
}
