package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.p1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1068p1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f13490a;

    /* renamed from: b, reason: collision with root package name */
    public int f13491b;

    /* renamed from: c, reason: collision with root package name */
    public int f13492c;

    /* renamed from: d, reason: collision with root package name */
    public long f13493d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final C0660fo f13494f;
    public final C0660fo g;

    /* renamed from: h, reason: collision with root package name */
    public int f13495h;

    /* renamed from: i, reason: collision with root package name */
    public int f13496i;

    public C1068p1(C0660fo c0660fo, C0660fo c0660fo2, boolean z5) {
        this.g = c0660fo;
        this.f13494f = c0660fo2;
        this.e = z5;
        c0660fo2.i(12);
        this.f13490a = c0660fo2.x();
        c0660fo.i(12);
        this.f13496i = c0660fo.x();
        GA.c("first_chunk must be 1", c0660fo.p() == 1);
        this.f13491b = -1;
    }

    public final boolean a() {
        long C2;
        int i6 = this.f13491b + 1;
        this.f13491b = i6;
        if (i6 == this.f13490a) {
            return false;
        }
        boolean z5 = this.e;
        C0660fo c0660fo = this.f13494f;
        if (z5) {
            C2 = c0660fo.D();
        } else {
            C2 = c0660fo.C();
        }
        this.f13493d = C2;
        if (this.f13491b == this.f13495h) {
            C0660fo c0660fo2 = this.g;
            this.f13492c = c0660fo2.x();
            c0660fo2.j(4);
            int i7 = -1;
            int i8 = this.f13496i - 1;
            this.f13496i = i8;
            if (i8 > 0) {
                i7 = (-1) + c0660fo2.x();
            }
            this.f13495h = i7;
        }
        return true;
    }
}
