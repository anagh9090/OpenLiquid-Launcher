package h0;

/* renamed from: h0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1780a {

    /* renamed from: a, reason: collision with root package name */
    public final int f21588a;

    /* renamed from: b, reason: collision with root package name */
    public int f21589b;

    /* renamed from: c, reason: collision with root package name */
    public int f21590c;

    /* renamed from: d, reason: collision with root package name */
    public int f21591d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f21592f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f21593h;

    /* renamed from: i, reason: collision with root package name */
    public int f21594i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C1781b f21595j;

    public C1780a(C1781b c1781b, int i6, int i7) {
        this.f21595j = c1781b;
        this.f21588a = i6;
        this.f21589b = i7;
        a();
    }

    public final void a() {
        C1781b c1781b = this.f21595j;
        int[] iArr = c1781b.f21597a;
        int[] iArr2 = c1781b.f21598b;
        int i6 = Integer.MAX_VALUE;
        int i7 = Integer.MAX_VALUE;
        int i8 = Integer.MAX_VALUE;
        int i9 = Integer.MIN_VALUE;
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MIN_VALUE;
        int i12 = 0;
        for (int i13 = this.f21588a; i13 <= this.f21589b; i13++) {
            int i14 = iArr[i13];
            i12 += iArr2[i14];
            int i15 = (i14 >> 10) & 31;
            int i16 = (i14 >> 5) & 31;
            int i17 = i14 & 31;
            if (i15 > i9) {
                i9 = i15;
            }
            if (i15 < i6) {
                i6 = i15;
            }
            if (i16 > i10) {
                i10 = i16;
            }
            if (i16 < i7) {
                i7 = i16;
            }
            if (i17 > i11) {
                i11 = i17;
            }
            if (i17 < i8) {
                i8 = i17;
            }
        }
        this.f21591d = i6;
        this.e = i9;
        this.f21592f = i7;
        this.g = i10;
        this.f21593h = i8;
        this.f21594i = i11;
        this.f21590c = i12;
    }

    public final int b() {
        return ((this.f21594i - this.f21593h) + 1) * ((this.g - this.f21592f) + 1) * ((this.e - this.f21591d) + 1);
    }
}
