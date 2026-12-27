package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class L2 implements M2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9136a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9137b;

    /* renamed from: c, reason: collision with root package name */
    public long f9138c;

    /* renamed from: d, reason: collision with root package name */
    public int f9139d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f9140f;
    public Object g;

    public L2() {
        this.f9136a = 1;
        this.f9140f = new C0660fo(10);
        this.f9138c = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void a() {
        switch (this.f9136a) {
            case 0:
                this.f9137b = false;
                this.f9138c = -9223372036854775807L;
                return;
            default:
                this.f9137b = false;
                this.f9138c = -9223372036854775807L;
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void c(C0660fo c0660fo) {
        boolean z5;
        boolean z6;
        switch (this.f9136a) {
            case 0:
                if (this.f9137b) {
                    int i6 = 0;
                    if (this.f9139d == 2) {
                        if (c0660fo.n() == 0) {
                            z6 = false;
                        } else {
                            if (c0660fo.u() != 32) {
                                this.f9137b = false;
                            }
                            this.f9139d--;
                            z6 = this.f9137b;
                        }
                        if (!z6) {
                            return;
                        }
                    }
                    if (this.f9139d == 1) {
                        if (c0660fo.n() == 0) {
                            z5 = false;
                        } else {
                            if (c0660fo.u() != 0) {
                                this.f9137b = false;
                            }
                            this.f9139d--;
                            z5 = this.f9137b;
                        }
                        if (!z5) {
                            return;
                        }
                    }
                    int i7 = c0660fo.f12172b;
                    int n2 = c0660fo.n();
                    while (true) {
                        InterfaceC0455b0[] interfaceC0455b0Arr = (InterfaceC0455b0[]) this.g;
                        if (i6 < interfaceC0455b0Arr.length) {
                            InterfaceC0455b0 interfaceC0455b0 = interfaceC0455b0Arr[i6];
                            c0660fo.i(i7);
                            interfaceC0455b0.f(n2, c0660fo);
                            i6++;
                        } else {
                            this.e += n2;
                            return;
                        }
                    }
                } else {
                    return;
                }
            default:
                K.w((InterfaceC0455b0) this.g);
                if (this.f9137b) {
                    int n5 = c0660fo.n();
                    int i8 = this.e;
                    if (i8 < 10) {
                        int min = Math.min(n5, 10 - i8);
                        byte[] bArr = c0660fo.f12171a;
                        int i9 = c0660fo.f12172b;
                        C0660fo c0660fo2 = (C0660fo) this.f9140f;
                        System.arraycopy(bArr, i9, c0660fo2.f12171a, this.e, min);
                        if (this.e + min == 10) {
                            c0660fo2.i(0);
                            if (c0660fo2.u() == 73 && c0660fo2.u() == 68 && c0660fo2.u() == 51) {
                                c0660fo2.j(3);
                                this.f9139d = c0660fo2.t() + 10;
                            } else {
                                AbstractC0821jb.x("Discarding invalid ID3 tag");
                                this.f9137b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(n5, this.f9139d - this.e);
                    ((InterfaceC0455b0) this.g).f(min2, c0660fo);
                    this.e += min2;
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void d(boolean z5) {
        boolean z6;
        int i6;
        boolean z7;
        switch (this.f9136a) {
            case 0:
                if (this.f9137b) {
                    if (this.f9138c != -9223372036854775807L) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    K.W(z6);
                    int i7 = 0;
                    while (true) {
                        InterfaceC0455b0[] interfaceC0455b0Arr = (InterfaceC0455b0[]) this.g;
                        if (i7 < interfaceC0455b0Arr.length) {
                            interfaceC0455b0Arr[i7].e(this.f9138c, 1, this.e, 0, null);
                            i7++;
                        } else {
                            this.f9137b = false;
                            return;
                        }
                    }
                } else {
                    return;
                }
            default:
                K.w((InterfaceC0455b0) this.g);
                if (this.f9137b && (i6 = this.f9139d) != 0 && this.e == i6) {
                    if (this.f9138c != -9223372036854775807L) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    K.W(z7);
                    ((InterfaceC0455b0) this.g).e(this.f9138c, 1, this.f9139d, 0, null);
                    this.f9137b = false;
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void e(H h6, C0850k3 c0850k3) {
        switch (this.f9136a) {
            case 0:
                int i6 = 0;
                while (true) {
                    InterfaceC0455b0[] interfaceC0455b0Arr = (InterfaceC0455b0[]) this.g;
                    if (i6 < interfaceC0455b0Arr.length) {
                        C0806j3 c0806j3 = (C0806j3) ((List) this.f9140f).get(i6);
                        c0850k3.b();
                        c0850k3.c();
                        InterfaceC0455b0 r5 = h6.r(c0850k3.f12752c, 3);
                        S s4 = new S();
                        c0850k3.c();
                        s4.f10043a = (String) c0850k3.e;
                        s4.b("application/dvbsubs");
                        s4.f10054n = Collections.singletonList(c0806j3.f12590b);
                        s4.f10046d = c0806j3.f12589a;
                        r5.c(new A0(s4));
                        interfaceC0455b0Arr[i6] = r5;
                        i6++;
                    } else {
                        return;
                    }
                }
            default:
                c0850k3.b();
                c0850k3.c();
                InterfaceC0455b0 r6 = h6.r(c0850k3.f12752c, 5);
                this.g = r6;
                S s5 = new S();
                c0850k3.c();
                s5.f10043a = (String) c0850k3.e;
                s5.b("application/id3");
                r6.c(new A0(s5));
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void f(int i6, long j6) {
        switch (this.f9136a) {
            case 0:
                if ((i6 & 4) != 0) {
                    this.f9137b = true;
                    this.f9138c = j6;
                    this.e = 0;
                    this.f9139d = 2;
                    return;
                }
                return;
            default:
                if ((i6 & 4) != 0) {
                    this.f9137b = true;
                    this.f9138c = j6;
                    this.f9139d = 0;
                    this.e = 0;
                    return;
                }
                return;
        }
    }

    public L2(List list) {
        this.f9136a = 0;
        this.f9140f = list;
        this.g = new InterfaceC0455b0[list.size()];
        this.f9138c = -9223372036854775807L;
    }
}
