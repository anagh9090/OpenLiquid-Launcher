package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* renamed from: com.google.android.gms.internal.ads.yh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1486yh implements InterfaceC0609eh {

    /* renamed from: b, reason: collision with root package name */
    public int f15605b;

    /* renamed from: c, reason: collision with root package name */
    public float f15606c;

    /* renamed from: d, reason: collision with root package name */
    public float f15607d;
    public Ig e;

    /* renamed from: f, reason: collision with root package name */
    public Ig f15608f;
    public Ig g;

    /* renamed from: h, reason: collision with root package name */
    public Ig f15609h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f15610i;

    /* renamed from: j, reason: collision with root package name */
    public C1135qh f15611j;

    /* renamed from: k, reason: collision with root package name */
    public ByteBuffer f15612k;

    /* renamed from: l, reason: collision with root package name */
    public ShortBuffer f15613l;

    /* renamed from: m, reason: collision with root package name */
    public ByteBuffer f15614m;

    /* renamed from: n, reason: collision with root package name */
    public long f15615n;

    /* renamed from: o, reason: collision with root package name */
    public long f15616o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f15617p;

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final Ig a(Ig ig) {
        if (ig.f8740c == 2) {
            int i6 = this.f15605b;
            if (i6 == -1) {
                i6 = ig.f8738a;
            }
            this.e = ig;
            Ig ig2 = new Ig(i6, ig.f8739b, 2);
            this.f15608f = ig2;
            this.f15610i = true;
            return ig2;
        }
        throw new Vg(ig);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final void b(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        C1135qh c1135qh = this.f15611j;
        c1135qh.getClass();
        ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
        int remaining = byteBuffer.remaining();
        this.f15615n += remaining;
        int remaining2 = asShortBuffer.remaining();
        int i6 = c1135qh.f13849b;
        int i7 = remaining2 / i6;
        int i8 = i7 * i6;
        short[] f6 = c1135qh.f(c1135qh.f13855j, c1135qh.f13856k, i7);
        c1135qh.f13855j = f6;
        asShortBuffer.get(f6, c1135qh.f13856k * i6, (i8 + i8) / 2);
        c1135qh.f13856k += i7;
        c1135qh.e();
        byteBuffer.position(byteBuffer.position() + remaining);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final void c() {
        this.f15606c = 1.0f;
        this.f15607d = 1.0f;
        Ig ig = Ig.e;
        this.e = ig;
        this.f15608f = ig;
        this.g = ig;
        this.f15609h = ig;
        ByteBuffer byteBuffer = InterfaceC0609eh.f12033a;
        this.f15612k = byteBuffer;
        this.f15613l = byteBuffer.asShortBuffer();
        this.f15614m = byteBuffer;
        this.f15605b = -1;
        this.f15610i = false;
        this.f15611j = null;
        this.f15615n = 0L;
        this.f15616o = 0L;
        this.f15617p = false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final ByteBuffer e() {
        C1135qh c1135qh = this.f15611j;
        if (c1135qh != null) {
            int i6 = c1135qh.f13858m;
            int i7 = c1135qh.f13849b;
            int i8 = i6 * i7;
            int i9 = i8 + i8;
            if (i9 > 0) {
                if (this.f15612k.capacity() < i9) {
                    ByteBuffer order = ByteBuffer.allocateDirect(i9).order(ByteOrder.nativeOrder());
                    this.f15612k = order;
                    this.f15613l = order.asShortBuffer();
                } else {
                    this.f15612k.clear();
                    this.f15613l.clear();
                }
                ShortBuffer shortBuffer = this.f15613l;
                int min = Math.min(shortBuffer.remaining() / i7, c1135qh.f13858m);
                int i10 = min * i7;
                shortBuffer.put(c1135qh.f13857l, 0, i10);
                int i11 = c1135qh.f13858m - min;
                c1135qh.f13858m = i11;
                short[] sArr = c1135qh.f13857l;
                System.arraycopy(sArr, i10, sArr, 0, i11 * i7);
                this.f15616o += i9;
                this.f15612k.limit(i9);
                this.f15614m = this.f15612k;
            }
        }
        ByteBuffer byteBuffer = this.f15614m;
        this.f15614m = InterfaceC0609eh.f12033a;
        return byteBuffer;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final void f() {
        if (h()) {
            Ig ig = this.e;
            this.g = ig;
            Ig ig2 = this.f15608f;
            this.f15609h = ig2;
            if (this.f15610i) {
                int i6 = ig.f8738a;
                this.f15611j = new C1135qh(this.f15606c, this.f15607d, i6, ig.f8739b, ig2.f8738a);
            } else {
                C1135qh c1135qh = this.f15611j;
                if (c1135qh != null) {
                    c1135qh.f13856k = 0;
                    c1135qh.f13858m = 0;
                    c1135qh.f13860o = 0;
                    c1135qh.f13861p = 0;
                    c1135qh.f13862q = 0;
                    c1135qh.f13863r = 0;
                    c1135qh.f13864s = 0;
                    c1135qh.f13865t = 0;
                    c1135qh.f13866u = 0;
                    c1135qh.f13867v = 0;
                }
            }
        }
        this.f15614m = InterfaceC0609eh.f12033a;
        this.f15615n = 0L;
        this.f15616o = 0L;
        this.f15617p = false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final boolean g() {
        if (this.f15617p) {
            C1135qh c1135qh = this.f15611j;
            if (c1135qh != null) {
                int i6 = c1135qh.f13858m * c1135qh.f13849b;
                if (i6 + i6 == 0) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final boolean h() {
        if (this.f15608f.f8738a == -1) {
            return false;
        }
        if (Math.abs(this.f15606c - 1.0f) < 1.0E-4f && Math.abs(this.f15607d - 1.0f) < 1.0E-4f && this.f15608f.f8738a == this.e.f8738a) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final void j() {
        C1135qh c1135qh = this.f15611j;
        if (c1135qh != null) {
            int i6 = c1135qh.f13856k;
            int i7 = c1135qh.f13858m;
            float f6 = c1135qh.f13860o;
            float f7 = c1135qh.f13850c;
            float f8 = c1135qh.f13851d;
            int i8 = i7 + ((int) ((((i6 / (f7 / f8)) + f6) / (c1135qh.e * f8)) + 0.5f));
            int i9 = c1135qh.f13853h;
            int i10 = i9 + i9;
            c1135qh.f13855j = c1135qh.f(c1135qh.f13855j, i6, i10 + i6);
            int i11 = 0;
            while (true) {
                int i12 = c1135qh.f13849b;
                if (i11 >= i10 * i12) {
                    break;
                }
                c1135qh.f13855j[(i12 * i6) + i11] = 0;
                i11++;
            }
            c1135qh.f13856k += i10;
            c1135qh.e();
            if (c1135qh.f13858m > i8) {
                c1135qh.f13858m = i8;
            }
            c1135qh.f13856k = 0;
            c1135qh.f13863r = 0;
            c1135qh.f13860o = 0;
        }
        this.f15617p = true;
    }
}
