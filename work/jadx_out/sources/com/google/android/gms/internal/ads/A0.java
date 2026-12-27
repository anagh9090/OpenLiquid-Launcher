package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class A0 {

    /* renamed from: A, reason: collision with root package name */
    public final int f7112A;

    /* renamed from: B, reason: collision with root package name */
    public final int f7113B;

    /* renamed from: C, reason: collision with root package name */
    public final int f7114C;

    /* renamed from: D, reason: collision with root package name */
    public final int f7115D;

    /* renamed from: E, reason: collision with root package name */
    public final int f7116E;

    /* renamed from: F, reason: collision with root package name */
    public final int f7117F;

    /* renamed from: G, reason: collision with root package name */
    public final int f7118G;

    /* renamed from: H, reason: collision with root package name */
    public int f7119H;

    /* renamed from: a, reason: collision with root package name */
    public final String f7120a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7121b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC1191ru f7122c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7123d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f7124f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f7125h;

    /* renamed from: i, reason: collision with root package name */
    public final int f7126i;

    /* renamed from: j, reason: collision with root package name */
    public final String f7127j;

    /* renamed from: k, reason: collision with root package name */
    public final C1471y9 f7128k;

    /* renamed from: l, reason: collision with root package name */
    public final String f7129l;

    /* renamed from: m, reason: collision with root package name */
    public final String f7130m;

    /* renamed from: n, reason: collision with root package name */
    public final int f7131n;

    /* renamed from: o, reason: collision with root package name */
    public final List f7132o;

    /* renamed from: p, reason: collision with root package name */
    public final C0995nG f7133p;

    /* renamed from: q, reason: collision with root package name */
    public final long f7134q;

    /* renamed from: r, reason: collision with root package name */
    public final int f7135r;

    /* renamed from: s, reason: collision with root package name */
    public final int f7136s;

    /* renamed from: t, reason: collision with root package name */
    public final float f7137t;

    /* renamed from: u, reason: collision with root package name */
    public final int f7138u;

    /* renamed from: v, reason: collision with root package name */
    public final float f7139v;

    /* renamed from: w, reason: collision with root package name */
    public final byte[] f7140w;

    /* renamed from: x, reason: collision with root package name */
    public final int f7141x;

    /* renamed from: y, reason: collision with root package name */
    public final PD f7142y;

    /* renamed from: z, reason: collision with root package name */
    public final int f7143z;

    static {
        new A0(new S());
        Integer.toString(0, 36);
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
        Integer.toString(32, 36);
    }

    public A0(S s4) {
        boolean z5;
        String str;
        this.f7120a = s4.f10043a;
        String a6 = AbstractC1230sp.a(s4.f10046d);
        this.f7123d = a6;
        if (s4.f10045c.isEmpty() && s4.f10044b != null) {
            this.f7122c = AbstractC1191ru.o(new X1(a6, s4.f10044b));
            this.f7121b = s4.f10044b;
        } else if (!s4.f10045c.isEmpty() && s4.f10044b == null) {
            AbstractC1191ru abstractC1191ru = s4.f10045c;
            this.f7122c = abstractC1191ru;
            Iterator it = abstractC1191ru.iterator();
            while (true) {
                C1104pu c1104pu = (C1104pu) it;
                if (c1104pu.hasNext()) {
                    X1 x12 = (X1) c1104pu.next();
                    if (TextUtils.equals(x12.f10886a, a6)) {
                        str = x12.f10887b;
                        break;
                    }
                } else {
                    str = ((X1) abstractC1191ru.get(0)).f10887b;
                    break;
                }
            }
            this.f7121b = str;
        } else {
            if (!s4.f10045c.isEmpty() || s4.f10044b != null) {
                for (int i6 = 0; i6 < s4.f10045c.size(); i6++) {
                    if (!((X1) s4.f10045c.get(i6)).f10887b.equals(s4.f10044b)) {
                    }
                }
                z5 = false;
                K.W(z5);
                this.f7122c = s4.f10045c;
                this.f7121b = s4.f10044b;
            }
            z5 = true;
            K.W(z5);
            this.f7122c = s4.f10045c;
            this.f7121b = s4.f10044b;
        }
        this.e = s4.e;
        this.f7124f = s4.f10047f;
        int i7 = s4.g;
        this.g = i7;
        int i8 = s4.f10048h;
        this.f7125h = i8;
        this.f7126i = i8 != -1 ? i8 : i7;
        this.f7127j = s4.f10049i;
        this.f7128k = s4.f10050j;
        this.f7129l = s4.f10051k;
        this.f7130m = s4.f10052l;
        this.f7131n = s4.f10053m;
        List list = s4.f10054n;
        this.f7132o = list == null ? Collections.EMPTY_LIST : list;
        C0995nG c0995nG = s4.f10055o;
        this.f7133p = c0995nG;
        this.f7134q = s4.f10056p;
        this.f7135r = s4.f10057q;
        this.f7136s = s4.f10058r;
        this.f7137t = s4.f10059s;
        int i9 = s4.f10060t;
        this.f7138u = i9 == -1 ? 0 : i9;
        float f6 = s4.f10061u;
        this.f7139v = f6 == -1.0f ? 1.0f : f6;
        this.f7140w = s4.f10062v;
        this.f7141x = s4.f10063w;
        this.f7142y = s4.f10064x;
        this.f7143z = s4.f10065y;
        this.f7112A = s4.f10066z;
        this.f7113B = s4.f10037A;
        int i10 = s4.f10038B;
        this.f7114C = i10 == -1 ? 0 : i10;
        int i11 = s4.f10039C;
        this.f7115D = i11 != -1 ? i11 : 0;
        this.f7116E = s4.f10040D;
        this.f7117F = s4.f10041E;
        int i12 = s4.f10042F;
        if (i12 == 0 && c0995nG != null) {
            this.f7118G = 1;
        } else {
            this.f7118G = i12;
        }
    }

    public final boolean a(A0 a02) {
        List list = this.f7132o;
        if (list.size() != a02.f7132o.size()) {
            return false;
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            if (!Arrays.equals((byte[]) list.get(i6), (byte[]) a02.f7132o.get(i6))) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        int i6;
        if (this != obj) {
            if (obj != null && A0.class == obj.getClass()) {
                A0 a02 = (A0) obj;
                int i7 = this.f7119H;
                if ((i7 == 0 || (i6 = a02.f7119H) == 0 || i7 == i6) && this.e == a02.e && this.f7124f == a02.f7124f && this.g == a02.g && this.f7125h == a02.f7125h && this.f7131n == a02.f7131n && this.f7134q == a02.f7134q && this.f7135r == a02.f7135r && this.f7136s == a02.f7136s && this.f7138u == a02.f7138u && this.f7141x == a02.f7141x && this.f7143z == a02.f7143z && this.f7112A == a02.f7112A && this.f7113B == a02.f7113B && this.f7114C == a02.f7114C && this.f7115D == a02.f7115D && this.f7116E == a02.f7116E && this.f7118G == a02.f7118G && Float.compare(this.f7137t, a02.f7137t) == 0 && Float.compare(this.f7139v, a02.f7139v) == 0 && AbstractC1230sp.c(this.f7120a, a02.f7120a) && AbstractC1230sp.c(this.f7121b, a02.f7121b) && this.f7122c.equals(a02.f7122c) && AbstractC1230sp.c(this.f7127j, a02.f7127j) && AbstractC1230sp.c(this.f7129l, a02.f7129l) && AbstractC1230sp.c(this.f7130m, a02.f7130m) && AbstractC1230sp.c(this.f7123d, a02.f7123d) && Arrays.equals(this.f7140w, a02.f7140w) && AbstractC1230sp.c(this.f7128k, a02.f7128k) && AbstractC1230sp.c(this.f7142y, a02.f7142y) && AbstractC1230sp.c(this.f7133p, a02.f7133p) && a(a02)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int i6 = this.f7119H;
        if (i6 == 0) {
            int i7 = 0;
            String str = this.f7120a;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            String str2 = this.f7121b;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int hashCode7 = this.f7122c.hashCode() + ((((hashCode + 527) * 31) + hashCode2) * 31);
            String str3 = this.f7123d;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i8 = ((((((((((hashCode7 * 31) + hashCode3) * 31) + this.e) * 31) + this.f7124f) * 31) + this.g) * 31) + this.f7125h) * 31;
            String str4 = this.f7127j;
            if (str4 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str4.hashCode();
            }
            int i9 = (i8 + hashCode4) * 31;
            C1471y9 c1471y9 = this.f7128k;
            if (c1471y9 == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = c1471y9.hashCode();
            }
            int i10 = (i9 + hashCode5) * 31;
            String str5 = this.f7129l;
            if (str5 == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = str5.hashCode();
            }
            int i11 = (i10 + hashCode6) * 31;
            String str6 = this.f7130m;
            if (str6 != null) {
                i7 = str6.hashCode();
            }
            int floatToIntBits = ((((((((((((((((((((Float.floatToIntBits(this.f7139v) + ((((Float.floatToIntBits(this.f7137t) + ((((((((((i11 + i7) * 31) + this.f7131n) * 31) + ((int) this.f7134q)) * 31) + this.f7135r) * 31) + this.f7136s) * 31)) * 31) + this.f7138u) * 31)) * 31) + this.f7141x) * 31) + this.f7143z) * 31) + this.f7112A) * 31) + this.f7113B) * 31) + this.f7114C) * 31) + this.f7115D) * 31) + this.f7116E) * 31) - 1) * 31) - 1) * 31) + this.f7118G;
            this.f7119H = floatToIntBits;
            return floatToIntBits;
        }
        return i6;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f7142y);
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.f7120a);
        sb.append(", ");
        sb.append(this.f7121b);
        sb.append(", ");
        sb.append(this.f7129l);
        sb.append(", ");
        sb.append(this.f7130m);
        sb.append(", ");
        sb.append(this.f7127j);
        sb.append(", ");
        sb.append(this.f7126i);
        sb.append(", ");
        sb.append(this.f7123d);
        sb.append(", [");
        sb.append(this.f7135r);
        sb.append(", ");
        sb.append(this.f7136s);
        sb.append(", ");
        sb.append(this.f7137t);
        sb.append(", ");
        sb.append(valueOf);
        sb.append("], [");
        sb.append(this.f7143z);
        sb.append(", ");
        return Up.p(sb, this.f7112A, "])");
    }
}
