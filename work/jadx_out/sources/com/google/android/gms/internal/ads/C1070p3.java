package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.p3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1070p3 implements F {

    /* renamed from: a, reason: collision with root package name */
    public H f13505a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0455b0 f13506b;

    /* renamed from: c, reason: collision with root package name */
    public int f13507c;

    /* renamed from: d, reason: collision with root package name */
    public long f13508d;
    public InterfaceC0982n3 e;

    /* renamed from: f, reason: collision with root package name */
    public int f13509f;
    public long g;

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        int i6;
        if (j6 == 0) {
            i6 = 0;
        } else {
            i6 = 4;
        }
        this.f13507c = i6;
        InterfaceC0982n3 interfaceC0982n3 = this.e;
        if (interfaceC0982n3 != null) {
            interfaceC0982n3.b(j7);
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x017e, code lost:
    
        if (r15 != 65534) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a8  */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(G g, J j6) {
        boolean z5;
        boolean z6;
        byte[] bArr;
        int r5;
        K.w(this.f13506b);
        int i6 = AbstractC1230sp.f14158a;
        int i7 = this.f13507c;
        boolean z7 = true;
        if (i7 != 0) {
            long j7 = -1;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        if (this.g == -1) {
                            z7 = false;
                        }
                        K.W(z7);
                        long j8 = this.g - ((B) g).f7257n;
                        InterfaceC0982n3 interfaceC0982n3 = this.e;
                        interfaceC0982n3.getClass();
                        if (!interfaceC0982n3.f((B) g, j8)) {
                            return 0;
                        }
                        return -1;
                    }
                    ((B) g).f7259p = 0;
                    B b2 = (B) g;
                    C1114q3 J2 = K.J(1684108385, b2, new C0660fo(8));
                    ((B) g).h(8);
                    Pair create = Pair.create(Long.valueOf(b2.f7257n), Long.valueOf(J2.f13751b));
                    this.f13509f = ((Long) create.first).intValue();
                    long longValue = ((Long) create.second).longValue();
                    long j9 = this.f13508d;
                    if (j9 != -1 && longValue == 4294967295L) {
                        longValue = j9;
                    }
                    long j10 = this.f13509f + longValue;
                    this.g = j10;
                    long j11 = b2.f7256m;
                    if (j11 != -1 && j10 > j11) {
                        AbstractC0821jb.x("Data exceeds input length: " + j10 + ", " + j11);
                        this.g = j11;
                        j10 = j11;
                    }
                    InterfaceC0982n3 interfaceC0982n32 = this.e;
                    interfaceC0982n32.getClass();
                    interfaceC0982n32.e(this.f13509f, j10);
                    this.f13507c = 4;
                    return 0;
                }
                C0660fo c0660fo = new C0660fo(16);
                B b6 = (B) g;
                long j12 = K.J(1718449184, b6, c0660fo).f13751b;
                if (j12 >= 16) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                K.W(z6);
                B b7 = (B) g;
                b7.D(c0660fo.f12171a, 0, 16, false);
                c0660fo.i(0);
                int s4 = c0660fo.s();
                int s5 = c0660fo.s();
                int r6 = c0660fo.r();
                c0660fo.r();
                int s6 = c0660fo.s();
                int s7 = c0660fo.s();
                int i8 = ((int) j12) - 16;
                if (i8 > 0) {
                    bArr = new byte[i8];
                    b7.D(bArr, 0, i8, false);
                } else {
                    bArr = AbstractC1230sp.f14162f;
                }
                byte[] bArr2 = bArr;
                b6.h((int) (b6.a() - b6.f7257n));
                C1243t1 c1243t1 = new C1243t1(bArr2, s4, s5, r6, s6, s7);
                if (s4 == 17) {
                    this.e = new C0938m3(this.f13505a, this.f13506b, c1243t1);
                } else if (s4 == 6) {
                    this.e = new C1026o3(this.f13505a, this.f13506b, c1243t1, "audio/g711-alaw", -1);
                } else if (s4 == 7) {
                    this.e = new C1026o3(this.f13505a, this.f13506b, c1243t1, "audio/g711-mlaw", -1);
                } else {
                    if (s4 != 1) {
                        if (s4 == 3) {
                            if (s7 == 32) {
                                r5 = 4;
                                if (r5 != 0) {
                                    this.e = new C1026o3(this.f13505a, this.f13506b, c1243t1, "audio/raw", r5);
                                } else {
                                    throw C1303ua.b("Unsupported WAV format type: " + s4);
                                }
                            }
                        }
                        r5 = 0;
                        if (r5 != 0) {
                        }
                    }
                    r5 = AbstractC1230sp.r(s7);
                    if (r5 != 0) {
                    }
                }
                this.f13507c = 3;
                return 0;
            }
            C0660fo c0660fo2 = new C0660fo(8);
            B b8 = (B) g;
            C1114q3 a6 = C1114q3.a(b8, c0660fo2);
            if (a6.f13750a != 1685272116) {
                b8.f7259p = 0;
            } else {
                B b9 = (B) g;
                b9.g(8, false);
                c0660fo2.i(0);
                b9.D(c0660fo2.f12171a, 0, 8, false);
                j7 = c0660fo2.z();
                b9.h(((int) a6.f13751b) + 8);
            }
            this.f13508d = j7;
            this.f13507c = 2;
            return 0;
        }
        if (((B) g).f7257n == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        int i9 = this.f13509f;
        if (i9 != -1) {
            ((B) g).h(i9);
            this.f13507c = 4;
            return 0;
        }
        B b10 = (B) g;
        if (K.E(b10)) {
            ((B) g).h((int) (b10.a() - b10.f7257n));
            this.f13507c = 1;
            return 0;
        }
        throw C1303ua.a(null, "Unsupported or unrecognized wav file type.");
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        this.f13505a = h6;
        this.f13506b = h6.r(0, 1);
        h6.q();
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return Iu.f8795o;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        return K.E((B) g);
    }
}
