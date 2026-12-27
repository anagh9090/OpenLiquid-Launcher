package u;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class g implements Comparable {

    /* renamed from: k, reason: collision with root package name */
    public boolean f24227k;

    /* renamed from: o, reason: collision with root package name */
    public float f24231o;

    /* renamed from: v, reason: collision with root package name */
    public int f24238v;

    /* renamed from: l, reason: collision with root package name */
    public int f24228l = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f24229m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f24230n = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f24232p = false;

    /* renamed from: q, reason: collision with root package name */
    public final float[] f24233q = new float[9];

    /* renamed from: r, reason: collision with root package name */
    public final float[] f24234r = new float[9];

    /* renamed from: s, reason: collision with root package name */
    public C2144b[] f24235s = new C2144b[16];

    /* renamed from: t, reason: collision with root package name */
    public int f24236t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f24237u = 0;

    public g(int i6) {
        this.f24238v = i6;
    }

    public final void a(C2144b c2144b) {
        int i6 = 0;
        while (true) {
            int i7 = this.f24236t;
            if (i6 < i7) {
                if (this.f24235s[i6] == c2144b) {
                    return;
                } else {
                    i6++;
                }
            } else {
                C2144b[] c2144bArr = this.f24235s;
                if (i7 >= c2144bArr.length) {
                    this.f24235s = (C2144b[]) Arrays.copyOf(c2144bArr, c2144bArr.length * 2);
                }
                C2144b[] c2144bArr2 = this.f24235s;
                int i8 = this.f24236t;
                c2144bArr2[i8] = c2144b;
                this.f24236t = i8 + 1;
                return;
            }
        }
    }

    public final void b(C2144b c2144b) {
        int i6 = this.f24236t;
        int i7 = 0;
        while (i7 < i6) {
            if (this.f24235s[i7] == c2144b) {
                while (i7 < i6 - 1) {
                    C2144b[] c2144bArr = this.f24235s;
                    int i8 = i7 + 1;
                    c2144bArr[i7] = c2144bArr[i8];
                    i7 = i8;
                }
                this.f24236t--;
                return;
            }
            i7++;
        }
    }

    public final void c() {
        this.f24238v = 5;
        this.f24230n = 0;
        this.f24228l = -1;
        this.f24229m = -1;
        this.f24231o = 0.0f;
        this.f24232p = false;
        int i6 = this.f24236t;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f24235s[i7] = null;
        }
        this.f24236t = 0;
        this.f24237u = 0;
        this.f24227k = false;
        Arrays.fill(this.f24234r, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f24228l - ((g) obj).f24228l;
    }

    public final void d(c cVar, float f6) {
        this.f24231o = f6;
        this.f24232p = true;
        int i6 = this.f24236t;
        this.f24229m = -1;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f24235s[i7].h(cVar, this, false);
        }
        this.f24236t = 0;
    }

    public final void e(c cVar, C2144b c2144b) {
        int i6 = this.f24236t;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f24235s[i7].i(cVar, c2144b, false);
        }
        this.f24236t = 0;
    }

    public final String toString() {
        return "" + this.f24228l;
    }
}
