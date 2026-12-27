package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class J5 {

    /* renamed from: a, reason: collision with root package name */
    public final int f8833a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8834b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8835c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8836d;
    public final E1.h e;

    /* renamed from: f, reason: collision with root package name */
    public final C0586e1 f8837f;

    /* renamed from: n, reason: collision with root package name */
    public int f8844n;
    public final Object g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f8838h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f8839i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f8840j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public int f8841k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f8842l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f8843m = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f8845o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f8846p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f8847q = "";

    /* JADX WARN: Type inference failed for: r2v1, types: [E1.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, com.google.android.gms.internal.ads.e1] */
    public J5(int i6, int i7, int i8, int i9, int i10, int i11, int i12, boolean z5) {
        this.f8833a = i6;
        this.f8834b = i7;
        this.f8835c = i8;
        this.f8836d = z5;
        ?? obj = new Object();
        obj.f1071l = new AbstractC1429xB(2);
        obj.f1070k = i9;
        this.e = obj;
        ?? obj2 = new Object();
        obj2.f11936k = i10;
        i11 = (i11 > 64 || i11 < 0) ? 64 : i11;
        if (i12 <= 0) {
            obj2.f11937l = 1;
        } else {
            obj2.f11937l = i12;
        }
        obj2.f11938m = new S5(i11);
        this.f8837f = obj2;
    }

    public static final String g(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            sb.append((String) arrayList.get(i6));
            sb.append(' ');
            i6++;
            if (sb.length() > 100) {
                break;
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        String sb2 = sb.toString();
        if (sb2.length() < 100) {
            return sb2;
        }
        return sb2.substring(0, 100);
    }

    public final void a() {
        synchronized (this.g) {
            this.f8844n -= 100;
        }
    }

    public final void b(String str, boolean z5, float f6, float f7, float f8, float f9) {
        f(str, z5, f6, f7, f8, f9);
        synchronized (this.g) {
            try {
                if (this.f8843m < 0) {
                    E1.k.d("ActivityContent: negative number of WebViews.");
                }
                c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.g) {
            try {
                int i6 = this.f8841k;
                int i7 = this.f8842l;
                boolean z5 = this.f8836d;
                int i8 = this.f8834b;
                if (!z5) {
                    i8 = (i7 * i8) + (i6 * this.f8833a);
                }
                if (i8 > this.f8844n) {
                    this.f8844n = i8;
                    A1.r rVar = A1.r.f67A;
                    if (!rVar.g.d().o()) {
                        this.f8845o = this.e.n(this.f8838h);
                        this.f8846p = this.e.n(this.f8839i);
                    }
                    if (!rVar.g.d().p()) {
                        this.f8847q = this.f8837f.a(this.f8839i, this.f8840j);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.g) {
            try {
                int i6 = this.f8841k;
                int i7 = this.f8842l;
                boolean z5 = this.f8836d;
                int i8 = this.f8834b;
                if (!z5) {
                    i8 = (i7 * i8) + (i6 * this.f8833a);
                }
                if (i8 > this.f8844n) {
                    this.f8844n = i8;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e() {
        boolean z5;
        synchronized (this.g) {
            if (this.f8843m == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof J5)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        String str = ((J5) obj).f8845o;
        if (str == null || !str.equals(this.f8845o)) {
            return false;
        }
        return true;
    }

    public final void f(String str, boolean z5, float f6, float f7, float f8, float f9) {
        if (str != null) {
            if (str.length() >= this.f8835c) {
                synchronized (this.g) {
                    try {
                        this.f8838h.add(str);
                        this.f8841k += str.length();
                        if (z5) {
                            this.f8839i.add(str);
                            this.f8840j.add(new O5(f6, f7, f8, f9, this.f8839i.size() - 1));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final int hashCode() {
        return this.f8845o.hashCode();
    }

    public final String toString() {
        ArrayList arrayList = this.f8838h;
        int i6 = this.f8842l;
        int i7 = this.f8844n;
        int i8 = this.f8841k;
        String g = g(arrayList);
        String g5 = g(this.f8839i);
        String str = this.f8845o;
        String str2 = this.f8846p;
        String str3 = this.f8847q;
        StringBuilder r5 = Up.r("ActivityContent fetchId: ", i6, " score:", i7, " total_length:");
        r5.append(i8);
        r5.append("\n text: ");
        r5.append(g);
        r5.append("\n viewableText");
        r5.append(g5);
        r5.append("\n signture: ");
        r5.append(str);
        r5.append("\n viewableSignture: ");
        r5.append(str2);
        r5.append("\n viewableSignatureForVertical: ");
        r5.append(str3);
        return r5.toString();
    }
}
