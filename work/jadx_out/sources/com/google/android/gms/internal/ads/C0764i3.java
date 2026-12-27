package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.i3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0764i3 implements F {

    /* renamed from: a, reason: collision with root package name */
    public final List f12444a;

    /* renamed from: b, reason: collision with root package name */
    public final C0660fo f12445b = new C0660fo(0, new byte[9400]);

    /* renamed from: c, reason: collision with root package name */
    public final SparseIntArray f12446c;

    /* renamed from: d, reason: collision with root package name */
    public final O4 f12447d;
    public final C1110q e;

    /* renamed from: f, reason: collision with root package name */
    public final SparseArray f12448f;
    public final SparseBooleanArray g;

    /* renamed from: h, reason: collision with root package name */
    public final SparseBooleanArray f12449h;

    /* renamed from: i, reason: collision with root package name */
    public final C0501c3 f12450i;

    /* renamed from: j, reason: collision with root package name */
    public C1154r0 f12451j;

    /* renamed from: k, reason: collision with root package name */
    public H f12452k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f12453l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12454m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f12455n;

    /* renamed from: o, reason: collision with root package name */
    public int f12456o;

    public C0764i3(C1110q c1110q, C1055op c1055op, O4 o42) {
        this.f12447d = o42;
        this.e = c1110q;
        this.f12444a = Collections.singletonList(c1055op);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.g = sparseBooleanArray;
        this.f12449h = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f12448f = sparseArray;
        this.f12446c = new SparseIntArray();
        this.f12450i = new C0501c3(1);
        this.f12452k = H.g;
        this.f12456o = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f12448f.put(sparseArray2.keyAt(i6), (InterfaceC0894l3) sparseArray2.valueAt(i6));
        }
        this.f12448f.put(0, new C0676g3(new C0339Ob(this)));
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        C1154r0 c1154r0;
        List list = this.f12444a;
        int size = list.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            C1055op c1055op = (C1055op) list.get(i7);
            if (c1055op.e() != -9223372036854775807L) {
                long d6 = c1055op.d();
                if (d6 != -9223372036854775807L) {
                    if (d6 != 0) {
                        if (d6 == j7) {
                        }
                    }
                }
            }
            c1055op.f(j7);
        }
        if (j7 != 0 && (c1154r0 = this.f12451j) != null) {
            c1154r0.b(j7);
        }
        this.f12445b.f(0);
        this.f12446c.clear();
        while (true) {
            SparseArray sparseArray = this.f12448f;
            if (i6 < sparseArray.size()) {
                ((InterfaceC0894l3) sparseArray.valueAt(i6)).f();
                i6++;
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x0295, code lost:
    
        if (r4 == false) goto L157;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(G g, J j6) {
        ?? r15;
        int i6;
        InterfaceC0894l3 interfaceC0894l3;
        int i7;
        long j7;
        long j8;
        long j9;
        long j10 = ((B) g).f7256m;
        if (this.f12453l) {
            C0501c3 c0501c3 = this.f12450i;
            if (j10 != -1 && !c0501c3.f11599c) {
                int i8 = this.f12456o;
                if (i8 <= 0) {
                    c0501c3.b((B) g);
                    return 0;
                }
                boolean z5 = c0501c3.e;
                C0660fo c0660fo = c0501c3.f11598b;
                if (!z5) {
                    B b2 = (B) g;
                    long j11 = b2.f7256m;
                    int min = (int) Math.min(112800L, j11);
                    long j12 = j11 - min;
                    if (b2.f7257n != j12) {
                        j6.f8804k = j12;
                        return 1;
                    }
                    c0660fo.f(min);
                    b2.f7259p = 0;
                    ((B) g).D(c0660fo.f12171a, 0, min, false);
                    int i9 = c0660fo.f12172b;
                    int i10 = c0660fo.f12173c;
                    int i11 = i10 - 188;
                    while (true) {
                        if (i11 >= i9) {
                            byte[] bArr = c0660fo.f12171a;
                            int i12 = -4;
                            int i13 = 0;
                            while (true) {
                                if (i12 > 4) {
                                    break;
                                }
                                int i14 = (i12 * 188) + i11;
                                if (i14 < i9 || i14 >= i10 || bArr[i14] != 71) {
                                    i13 = 0;
                                } else {
                                    i13++;
                                    if (i13 == 5) {
                                        long y5 = L.y(c0660fo, i11, i8);
                                        if (y5 != -9223372036854775807L) {
                                            j9 = y5;
                                            break;
                                        }
                                    }
                                }
                                i12++;
                            }
                            i11--;
                        } else {
                            j9 = -9223372036854775807L;
                            break;
                        }
                    }
                    c0501c3.g = j9;
                    c0501c3.e = true;
                    return 0;
                }
                if (c0501c3.g == -9223372036854775807L) {
                    c0501c3.b((B) g);
                    return 0;
                }
                if (!c0501c3.f11600d) {
                    B b6 = (B) g;
                    int min2 = (int) Math.min(112800L, b6.f7256m);
                    if (b6.f7257n != 0) {
                        j6.f8804k = 0L;
                        return 1;
                    }
                    c0660fo.f(min2);
                    b6.f7259p = 0;
                    ((B) g).D(c0660fo.f12171a, 0, min2, false);
                    int i15 = c0660fo.f12172b;
                    int i16 = c0660fo.f12173c;
                    while (true) {
                        if (i15 < i16) {
                            if (c0660fo.f12171a[i15] == 71) {
                                j8 = L.y(c0660fo, i15, i8);
                                if (j8 != -9223372036854775807L) {
                                    break;
                                }
                            }
                            i15++;
                        } else {
                            j8 = -9223372036854775807L;
                            break;
                        }
                    }
                    c0501c3.f11601f = j8;
                    c0501c3.f11600d = true;
                    return 0;
                }
                long j13 = c0501c3.f11601f;
                if (j13 == -9223372036854775807L) {
                    c0501c3.b((B) g);
                    return 0;
                }
                C1055op c1055op = c0501c3.f11597a;
                c0501c3.f11602h = c1055op.c(c0501c3.g) - c1055op.b(j13);
                c0501c3.b((B) g);
                return 0;
            }
            if (!this.f12454m) {
                this.f12454m = true;
                long j14 = c0501c3.f11602h;
                if (j14 != -9223372036854775807L) {
                    j7 = 0;
                    C1154r0 c1154r0 = new C1154r0(new C1110q(10), new O3(this.f12456o, c0501c3.f11597a), j14, j14 + 1, 0L, j10, 188L, 940);
                    this.f12451j = c1154r0;
                    this.f12452k.t(c1154r0.f13915a);
                } else {
                    j7 = 0;
                    this.f12452k.t(new M(j14, 0L));
                }
            } else {
                j7 = 0;
            }
            if (this.f12455n) {
                this.f12455n = false;
                e(j7, j7);
                if (((B) g).f7257n != j7) {
                    j6.f8804k = j7;
                    return 1;
                }
            }
            r15 = 1;
            r15 = 1;
            C1154r0 c1154r02 = this.f12451j;
            if (c1154r02 != null && c1154r02.f13917c != null) {
                return c1154r02.a((B) g, j6);
            }
        } else {
            r15 = 1;
        }
        C0660fo c0660fo2 = this.f12445b;
        byte[] bArr2 = c0660fo2.f12171a;
        if (9400 - c0660fo2.f12172b < 188) {
            int n2 = c0660fo2.n();
            if (n2 > 0) {
                System.arraycopy(bArr2, c0660fo2.f12172b, bArr2, 0, n2);
            }
            c0660fo2.g(n2, bArr2);
        }
        while (true) {
            int n5 = c0660fo2.n();
            SparseArray sparseArray = this.f12448f;
            if (n5 < 188) {
                int i17 = c0660fo2.f12173c;
                int e = ((B) g).e(bArr2, i17, 9400 - i17);
                if (e == -1) {
                    for (int i18 = 0; i18 < sparseArray.size(); i18++) {
                        InterfaceC0894l3 interfaceC0894l32 = (InterfaceC0894l3) sparseArray.valueAt(i18);
                        if (interfaceC0894l32 instanceof C0458b3) {
                            C0458b3 c0458b3 = (C0458b3) interfaceC0894l32;
                            if (c0458b3.f11416c == 3 && c0458b3.f11421j == -1) {
                                c0458b3.b(r15, new C0660fo());
                            }
                        }
                    }
                    return -1;
                }
                c0660fo2.h(i17 + e);
            } else {
                int i19 = c0660fo2.f12172b;
                int i20 = c0660fo2.f12173c;
                byte[] bArr3 = c0660fo2.f12171a;
                while (i19 < i20 && bArr3[i19] != 71) {
                    i19++;
                }
                c0660fo2.i(i19);
                int i21 = i19 + 188;
                int i22 = c0660fo2.f12173c;
                if (i21 > i22) {
                    return 0;
                }
                int p5 = c0660fo2.p();
                if ((8388608 & p5) != 0) {
                    c0660fo2.i(i21);
                    return 0;
                }
                if ((4194304 & p5) != 0) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                int i23 = p5 & 32;
                int i24 = (p5 >> 8) & 8191;
                if ((p5 & 16) != 0) {
                    interfaceC0894l3 = (InterfaceC0894l3) sparseArray.get(i24);
                } else {
                    interfaceC0894l3 = null;
                }
                if (interfaceC0894l3 == null) {
                    c0660fo2.i(i21);
                    return 0;
                }
                int i25 = p5 & 15;
                SparseIntArray sparseIntArray = this.f12446c;
                int i26 = sparseIntArray.get(i24, i25 - 1);
                sparseIntArray.put(i24, i25);
                if (i26 == i25) {
                    c0660fo2.i(i21);
                    return 0;
                }
                if (i25 != ((i26 + r15) & 15)) {
                    interfaceC0894l3.f();
                }
                if (i23 != 0) {
                    int u4 = c0660fo2.u();
                    if ((c0660fo2.u() & 64) != 0) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    i6 |= i7;
                    c0660fo2.j(u4 - 1);
                }
                boolean z6 = this.f12453l;
                if (z6 || !this.f12449h.get(i24, false)) {
                    c0660fo2.h(i21);
                    interfaceC0894l3.b(i6, c0660fo2);
                    c0660fo2.h(i22);
                }
                if (this.f12453l && j10 != -1) {
                    this.f12455n = r15;
                }
                c0660fo2.i(i21);
                return 0;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        this.f12452k = new Qq(h6, this.e);
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return Iu.f8795o;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r2 = r2 + 1;
     */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(G g) {
        byte[] bArr = this.f12445b.f12171a;
        B b2 = (B) g;
        b2.D(bArr, 0, 940, false);
        int i6 = 0;
        while (i6 < 188) {
            for (int i7 = 0; i7 < 5; i7++) {
                if (bArr[(i7 * 188) + i6] != 71) {
                    break;
                }
            }
            b2.h(i6);
            return true;
        }
        return false;
    }
}
