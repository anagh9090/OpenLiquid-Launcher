package k3;

import com.google.android.gms.internal.ads.C0629f0;
import f3.AbstractC1743d;
import f3.C1740a;
import java.util.Arrays;

/* renamed from: k3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1869c extends AbstractC1743d {

    /* renamed from: b, reason: collision with root package name */
    public long f22059b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f22060c = 0;

    /* renamed from: d, reason: collision with root package name */
    public String f22061d = "";
    public int e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f22062f = 0;
    public int g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f22063h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f22064i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f22065j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f22066k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f22067l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f22068m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f22069n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f22070o = "";

    /* renamed from: p, reason: collision with root package name */
    public int f22071p = 0;

    /* renamed from: q, reason: collision with root package name */
    public String f22072q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f22073r = "";

    /* renamed from: s, reason: collision with root package name */
    public byte[] f22074s = f3.e.f21365a;

    /* renamed from: t, reason: collision with root package name */
    public int f22075t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f22076u = 0;

    public C1869c() {
        this.f21364a = -1;
    }

    @Override // f3.AbstractC1743d
    public final int a() {
        int c6 = C1740a.c(2, this.f22060c) + C1740a.e(1, this.f22059b);
        if (!this.f22061d.equals("")) {
            c6 += C1740a.h(3, this.f22061d);
        }
        int i6 = this.e;
        if (i6 != 0) {
            c6 += C1740a.c(4, i6);
        }
        int i7 = this.f22062f;
        if (i7 != 0) {
            c6 += C1740a.c(5, i7);
        }
        int i8 = this.g;
        if (i8 != 0) {
            c6 += C1740a.c(6, i8);
        }
        int i9 = this.f22063h;
        if (i9 != 0) {
            c6 += C1740a.c(7, i9);
        }
        int i10 = this.f22064i;
        if (i10 != 0) {
            c6 += C1740a.c(8, i10);
        }
        int i11 = this.f22065j;
        if (i11 != 0) {
            c6 += C1740a.c(9, i11);
        }
        int i12 = this.f22066k;
        if (i12 != 0) {
            c6 += C1740a.c(10, i12);
        }
        int i13 = this.f22067l;
        if (i13 != 0) {
            c6 += C1740a.c(11, i13);
        }
        if (!this.f22068m.equals("")) {
            c6 += C1740a.h(12, this.f22068m);
        }
        if (!this.f22069n.equals("")) {
            c6 += C1740a.h(13, this.f22069n);
        }
        if (!this.f22070o.equals("")) {
            c6 += C1740a.h(14, this.f22070o);
        }
        int i14 = this.f22071p;
        if (i14 != 0) {
            c6 += C1740a.c(15, i14);
        }
        if (!this.f22072q.equals("")) {
            c6 += C1740a.h(16, this.f22072q);
        }
        if (!this.f22073r.equals("")) {
            c6 += C1740a.h(17, this.f22073r);
        }
        if (!Arrays.equals(this.f22074s, f3.e.f21365a)) {
            byte[] bArr = this.f22074s;
            c6 += C1740a.g(bArr.length) + bArr.length + C1740a.i(18);
        }
        int i15 = this.f22075t;
        if (i15 != 0) {
            c6 += C1740a.c(19, i15);
        }
        int i16 = this.f22076u;
        if (i16 != 0) {
            return C1740a.c(20, i16) + c6;
        }
        return c6;
    }

    @Override // f3.AbstractC1743d
    public final AbstractC1743d b(C0629f0 c0629f0) {
        while (true) {
            int i6 = c0629f0.i();
            switch (i6) {
                case 0:
                    break;
                case 8:
                    this.f22059b = c0629f0.b();
                    break;
                case 16:
                    this.f22060c = c0629f0.g();
                    break;
                case 26:
                    this.f22061d = c0629f0.h();
                    break;
                case 32:
                    this.e = c0629f0.g();
                    break;
                case 40:
                    this.f22062f = c0629f0.g();
                    break;
                case 48:
                    this.g = c0629f0.g();
                    break;
                case 56:
                    this.f22063h = c0629f0.g();
                    break;
                case 64:
                    this.f22064i = c0629f0.g();
                    break;
                case 72:
                    this.f22065j = c0629f0.g();
                    break;
                case 80:
                    this.f22066k = c0629f0.g();
                    break;
                case 88:
                    this.f22067l = c0629f0.g();
                    break;
                case 98:
                    this.f22068m = c0629f0.h();
                    break;
                case 106:
                    this.f22069n = c0629f0.h();
                    break;
                case 114:
                    this.f22070o = c0629f0.h();
                    break;
                case 120:
                    this.f22071p = c0629f0.g();
                    break;
                case 130:
                    this.f22072q = c0629f0.h();
                    break;
                case 138:
                    this.f22073r = c0629f0.h();
                    break;
                case 146:
                    this.f22074s = c0629f0.a();
                    break;
                case 152:
                    int g = c0629f0.g();
                    switch (g) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.f22075t = g;
                            break;
                    }
                case 160:
                    this.f22076u = c0629f0.g();
                    break;
                default:
                    if (!c0629f0.j(i6)) {
                        break;
                    } else {
                        break;
                    }
            }
        }
        return this;
    }

    @Override // f3.AbstractC1743d
    public final void e(C1740a c1740a) {
        c1740a.p(1, this.f22059b);
        c1740a.o(2, this.f22060c);
        if (!this.f22061d.equals("")) {
            c1740a.u(3, this.f22061d);
        }
        int i6 = this.e;
        if (i6 != 0) {
            c1740a.o(4, i6);
        }
        int i7 = this.f22062f;
        if (i7 != 0) {
            c1740a.o(5, i7);
        }
        int i8 = this.g;
        if (i8 != 0) {
            c1740a.o(6, i8);
        }
        int i9 = this.f22063h;
        if (i9 != 0) {
            c1740a.o(7, i9);
        }
        int i10 = this.f22064i;
        if (i10 != 0) {
            c1740a.o(8, i10);
        }
        int i11 = this.f22065j;
        if (i11 != 0) {
            c1740a.o(9, i11);
        }
        int i12 = this.f22066k;
        if (i12 != 0) {
            c1740a.o(10, i12);
        }
        int i13 = this.f22067l;
        if (i13 != 0) {
            c1740a.o(11, i13);
        }
        if (!this.f22068m.equals("")) {
            c1740a.u(12, this.f22068m);
        }
        if (!this.f22069n.equals("")) {
            c1740a.u(13, this.f22069n);
        }
        if (!this.f22070o.equals("")) {
            c1740a.u(14, this.f22070o);
        }
        int i14 = this.f22071p;
        if (i14 != 0) {
            c1740a.o(15, i14);
        }
        if (!this.f22072q.equals("")) {
            c1740a.u(16, this.f22072q);
        }
        if (!this.f22073r.equals("")) {
            c1740a.u(17, this.f22073r);
        }
        if (!Arrays.equals(this.f22074s, f3.e.f21365a)) {
            c1740a.m(18, this.f22074s);
        }
        int i15 = this.f22075t;
        if (i15 != 0) {
            c1740a.o(19, i15);
        }
        int i16 = this.f22076u;
        if (i16 != 0) {
            c1740a.o(20, i16);
        }
    }
}
