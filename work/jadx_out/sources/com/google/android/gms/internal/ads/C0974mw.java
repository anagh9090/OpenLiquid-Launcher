package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.mw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0974mw implements Qv, InterfaceC1531zi {

    /* renamed from: A, reason: collision with root package name */
    public static final C0974mw f13180A;

    /* renamed from: B, reason: collision with root package name */
    public static final C0974mw f13181B;

    /* renamed from: C, reason: collision with root package name */
    public static final C0974mw f13182C;

    /* renamed from: D, reason: collision with root package name */
    public static final C0974mw f13183D;

    /* renamed from: E, reason: collision with root package name */
    public static final C0974mw f13184E;

    /* renamed from: F, reason: collision with root package name */
    public static final C0974mw f13185F;

    /* renamed from: G, reason: collision with root package name */
    public static final C0974mw f13186G;

    /* renamed from: m, reason: collision with root package name */
    public static final C0974mw f13187m;

    /* renamed from: n, reason: collision with root package name */
    public static final C0974mw f13188n;

    /* renamed from: o, reason: collision with root package name */
    public static final C0974mw f13189o;

    /* renamed from: p, reason: collision with root package name */
    public static final C0974mw f13190p;

    /* renamed from: q, reason: collision with root package name */
    public static final C0974mw f13191q;

    /* renamed from: r, reason: collision with root package name */
    public static final C0974mw f13192r;

    /* renamed from: s, reason: collision with root package name */
    public static final C0974mw f13193s;

    /* renamed from: t, reason: collision with root package name */
    public static final C0974mw f13194t;

    /* renamed from: u, reason: collision with root package name */
    public static final C0974mw f13195u;

    /* renamed from: v, reason: collision with root package name */
    public static final C0974mw f13196v;

    /* renamed from: w, reason: collision with root package name */
    public static final C0974mw f13197w;

    /* renamed from: x, reason: collision with root package name */
    public static final C0974mw f13198x;

    /* renamed from: y, reason: collision with root package name */
    public static final C0974mw f13199y;

    /* renamed from: z, reason: collision with root package name */
    public static final C0974mw f13200z;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13201k;

    /* renamed from: l, reason: collision with root package name */
    public final String f13202l;

    static {
        int i6 = 0;
        f13187m = new C0974mw("ENABLED", i6);
        f13188n = new C0974mw("DISABLED", i6);
        f13189o = new C0974mw("DESTROYED", i6);
        int i7 = 1;
        f13190p = new C0974mw("TINK", i7);
        f13191q = new C0974mw("CRUNCHY", i7);
        f13192r = new C0974mw("NO_PREFIX", i7);
        int i8 = 2;
        f13193s = new C0974mw("TINK", i8);
        f13194t = new C0974mw("CRUNCHY", i8);
        f13195u = new C0974mw("NO_PREFIX", i8);
        int i9 = 3;
        f13196v = new C0974mw("TINK", i9);
        f13197w = new C0974mw("CRUNCHY", i9);
        f13198x = new C0974mw("NO_PREFIX", i9);
        int i10 = 4;
        f13199y = new C0974mw("ASSUME_AES_GCM", i10);
        f13200z = new C0974mw("ASSUME_XCHACHA20POLY1305", i10);
        f13180A = new C0974mw("ASSUME_CHACHA20POLY1305", i10);
        f13181B = new C0974mw("ASSUME_AES_CTR_HMAC", i10);
        f13182C = new C0974mw("ASSUME_AES_EAX", i10);
        f13183D = new C0974mw("ASSUME_AES_GCM_SIV", i10);
        int i11 = 5;
        f13184E = new C0974mw("TINK", i11);
        f13185F = new C0974mw("CRUNCHY", i11);
        f13186G = new C0974mw("NO_PREFIX", i11);
    }

    public /* synthetic */ C0974mw(String str, int i6) {
        this.f13201k = i6;
        this.f13202l = str;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1531zi, com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        ((Gi) obj).B(this.f13202l);
    }

    public String toString() {
        switch (this.f13201k) {
            case 0:
                return this.f13202l;
            case 1:
                return this.f13202l;
            case 2:
                return this.f13202l;
            case 3:
                return this.f13202l;
            case 4:
                return this.f13202l;
            case 5:
                return this.f13202l;
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        A1.r.f67A.g.h(this.f13202l, th);
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
    }
}
