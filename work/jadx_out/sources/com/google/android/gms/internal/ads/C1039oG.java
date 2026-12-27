package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.oG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1039oG implements InterfaceC0632f3 {

    /* renamed from: k, reason: collision with root package name */
    public int f13366k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f13367l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f13368m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f13369n;

    /* renamed from: o, reason: collision with root package name */
    public Object f13370o;

    public C1039oG(C0629f0 c0629f0, C0922lo c0922lo, byte[] bArr, C0585e0[] c0585e0Arr, int i6) {
        this.f13367l = c0629f0;
        this.f13368m = c0922lo;
        this.f13369n = bArr;
        this.f13370o = c0585e0Arr;
        this.f13366k = i6;
    }

    public boolean b(C1039oG c1039oG, int i6) {
        if (c1039oG == null || !AbstractC1230sp.c(((C1519zD[]) this.f13367l)[i6], ((C1519zD[]) c1039oG.f13367l)[i6]) || !AbstractC1230sp.c(((InterfaceC0951mG[]) this.f13368m)[i6], ((InterfaceC0951mG[]) c1039oG.f13368m)[i6])) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:109:0x01ff. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:110:0x0202. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:137:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c8  */
    @Override // com.google.android.gms.internal.ads.InterfaceC0632f3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(C0660fo c0660fo) {
        InterfaceC0894l3 c0458b3;
        InterfaceC0894l3 c0458b32;
        int i6;
        C0542d0 c0542d0;
        if (c0660fo.u() == 2) {
            C0764i3 c0764i3 = (C0764i3) this.f13370o;
            int i7 = 0;
            C1055op c1055op = (C1055op) c0764i3.f12444a.get(0);
            if ((c0660fo.u() & 128) != 0) {
                c0660fo.j(1);
                int y5 = c0660fo.y();
                int i8 = 3;
                c0660fo.j(3);
                C0542d0 c0542d02 = (C0542d0) this.f13367l;
                c0660fo.e(c0542d02.f11680b, 0, 2);
                c0542d02.r(0);
                c0542d02.t(3);
                int i9 = 13;
                c0764i3.f12456o = c0542d02.f(13);
                c0660fo.e(c0542d02.f11680b, 0, 2);
                c0542d02.r(0);
                int i10 = 4;
                c0542d02.t(4);
                int i11 = 12;
                c0660fo.j(c0542d02.f(12));
                SparseArray sparseArray = (SparseArray) this.f13368m;
                sparseArray.clear();
                SparseIntArray sparseIntArray = (SparseIntArray) this.f13369n;
                sparseIntArray.clear();
                int n2 = c0660fo.n();
                while (true) {
                    SparseBooleanArray sparseBooleanArray = c0764i3.g;
                    if (n2 > 0) {
                        int i12 = 5;
                        c0660fo.e(c0542d02.f11680b, i7, 5);
                        c0542d02.r(i7);
                        int f6 = c0542d02.f(8);
                        c0542d02.t(i8);
                        int f7 = c0542d02.f(i9);
                        c0542d02.t(i10);
                        int f8 = c0542d02.f(i11);
                        int i13 = c0660fo.f12172b;
                        int i14 = i13 + f8;
                        String str = null;
                        ArrayList arrayList = null;
                        int i15 = -1;
                        int i16 = 0;
                        while (c0660fo.f12172b < i14) {
                            int u4 = c0660fo.u();
                            int u5 = c0660fo.f12172b + c0660fo.u();
                            if (u5 > i14) {
                                C0542d0 c0542d03 = c0542d02;
                                c0660fo.i(i14);
                                O3 o32 = new O3(i15, str, i16, arrayList, Arrays.copyOfRange(c0660fo.f12171a, i13, i14));
                                String str2 = str;
                                if (f6 != 6 || f6 == 5) {
                                    f6 = i15;
                                }
                                n2 -= f8 + 5;
                                if (sparseBooleanArray.get(f7)) {
                                    O4 o42 = c0764i3.f12447d;
                                    if (f6 != 2) {
                                        if (f6 != 3 && f6 != 4) {
                                            if (f6 != 21) {
                                                if (f6 != 27) {
                                                    if (f6 != 36) {
                                                        if (f6 != 45) {
                                                            if (f6 != 89) {
                                                                if (f6 != 172) {
                                                                    if (f6 != 257) {
                                                                        if (f6 != 128) {
                                                                            if (f6 != 129) {
                                                                                if (f6 != 138) {
                                                                                    if (f6 != 139) {
                                                                                        switch (f6) {
                                                                                            case 15:
                                                                                                c0458b32 = new C0458b3(new J2(o32.a(), str2, false));
                                                                                                break;
                                                                                            case 16:
                                                                                                c0458b3 = new C0458b3(new R2(new C0720h3(1, o42.n(o32))));
                                                                                                break;
                                                                                            case 17:
                                                                                                c0458b3 = new C0458b3(new W2(str2, o32.a()));
                                                                                                break;
                                                                                            default:
                                                                                                switch (f6) {
                                                                                                    case 134:
                                                                                                        c0458b3 = new C0676g3(new Qq("application/x-scte35"));
                                                                                                        break;
                                                                                                    case 135:
                                                                                                        break;
                                                                                                    case 136:
                                                                                                        break;
                                                                                                    default:
                                                                                                        c0458b3 = null;
                                                                                                        break;
                                                                                                }
                                                                                        }
                                                                                    } else {
                                                                                        c0458b32 = new C0458b3(new K2(str2, o32.a(), 5408));
                                                                                    }
                                                                                }
                                                                                c0458b32 = new C0458b3(new K2(str2, o32.a(), 4096));
                                                                            }
                                                                            c0458b32 = new C0458b3(new H2(str2, o32.a(), 0));
                                                                        }
                                                                    } else {
                                                                        c0458b3 = new C0676g3(new Qq("application/vnd.dvb.ait"));
                                                                    }
                                                                } else {
                                                                    c0458b32 = new C0458b3(new H2(str2, o32.a(), 1));
                                                                }
                                                            } else {
                                                                c0458b3 = new C0458b3(new L2((List) o32.f9555m));
                                                            }
                                                        } else {
                                                            c0458b3 = new C0458b3(new Y2());
                                                        }
                                                    } else {
                                                        c0458b3 = new C0458b3(new V2(new C0720h3(0, o42.n(o32))));
                                                    }
                                                } else {
                                                    c0458b3 = new C0458b3(new T2(new C0720h3(0, o42.n(o32))));
                                                }
                                            } else {
                                                c0458b3 = new C0458b3(new L2());
                                            }
                                            sparseIntArray.put(f7, f7);
                                            sparseArray.put(f7, c0458b3);
                                        } else {
                                            c0458b32 = new C0458b3(new X2(str2, o32.a()));
                                        }
                                        c0458b3 = c0458b32;
                                        sparseIntArray.put(f7, f7);
                                        sparseArray.put(f7, c0458b3);
                                    }
                                    c0458b3 = new C0458b3(new O2(new C0720h3(1, o42.n(o32))));
                                    sparseIntArray.put(f7, f7);
                                    sparseArray.put(f7, c0458b3);
                                }
                                c0542d02 = c0542d03;
                                i7 = 0;
                                i8 = 3;
                                i9 = 13;
                                i10 = 4;
                                i11 = 12;
                            } else {
                                if (u4 == i12) {
                                    long C2 = c0660fo.C();
                                    if (C2 != 1094921523) {
                                        if (C2 != 1161904947) {
                                            if (C2 != 1094921524) {
                                                if (C2 == 1212503619) {
                                                    i6 = u5;
                                                    c0542d0 = c0542d02;
                                                    i15 = 36;
                                                }
                                                i6 = u5;
                                                c0542d0 = c0542d02;
                                            }
                                            i6 = u5;
                                            c0542d0 = c0542d02;
                                            i15 = 172;
                                        }
                                        i6 = u5;
                                        c0542d0 = c0542d02;
                                        i15 = 135;
                                    }
                                    i6 = u5;
                                    c0542d0 = c0542d02;
                                    i15 = 129;
                                } else {
                                    if (u4 != 106) {
                                        if (u4 != 122) {
                                            if (u4 == 127) {
                                                int u6 = c0660fo.u();
                                                if (u6 != 21) {
                                                    if (u6 == 14) {
                                                        i6 = u5;
                                                        c0542d0 = c0542d02;
                                                        i15 = 136;
                                                    } else {
                                                        if (u6 == 33) {
                                                            i6 = u5;
                                                            c0542d0 = c0542d02;
                                                            i15 = 139;
                                                        }
                                                        i6 = u5;
                                                        c0542d0 = c0542d02;
                                                    }
                                                }
                                                i6 = u5;
                                                c0542d0 = c0542d02;
                                                i15 = 172;
                                            } else if (u4 == 123) {
                                                i6 = u5;
                                                c0542d0 = c0542d02;
                                                i15 = 138;
                                            } else if (u4 == 10) {
                                                str = c0660fo.a(3, AbstractC1498yt.f15670c).trim();
                                                i16 = c0660fo.u();
                                                i6 = u5;
                                                c0542d0 = c0542d02;
                                            } else if (u4 == 89) {
                                                ArrayList arrayList2 = new ArrayList();
                                                while (c0660fo.f12172b < u5) {
                                                    int i17 = u5;
                                                    String trim = c0660fo.a(3, AbstractC1498yt.f15670c).trim();
                                                    c0660fo.u();
                                                    C0542d0 c0542d04 = c0542d02;
                                                    byte[] bArr = new byte[4];
                                                    c0660fo.e(bArr, 0, 4);
                                                    arrayList2.add(new C0806j3(trim, bArr));
                                                    u5 = i17;
                                                    c0542d02 = c0542d04;
                                                }
                                                i6 = u5;
                                                c0542d0 = c0542d02;
                                                arrayList = arrayList2;
                                                i15 = 89;
                                            } else {
                                                i6 = u5;
                                                c0542d0 = c0542d02;
                                                if (u4 == 111) {
                                                    i15 = 257;
                                                }
                                            }
                                        }
                                        i6 = u5;
                                        c0542d0 = c0542d02;
                                        i15 = 135;
                                    }
                                    i6 = u5;
                                    c0542d0 = c0542d02;
                                    i15 = 129;
                                }
                                c0660fo.j(i6 - c0660fo.f12172b);
                                i12 = 5;
                                c0542d02 = c0542d0;
                            }
                        }
                        C0542d0 c0542d032 = c0542d02;
                        c0660fo.i(i14);
                        O3 o322 = new O3(i15, str, i16, arrayList, Arrays.copyOfRange(c0660fo.f12171a, i13, i14));
                        String str22 = str;
                        if (f6 != 6) {
                        }
                        f6 = i15;
                        n2 -= f8 + 5;
                        if (sparseBooleanArray.get(f7)) {
                        }
                        c0542d02 = c0542d032;
                        i7 = 0;
                        i8 = 3;
                        i9 = 13;
                        i10 = 4;
                        i11 = 12;
                    } else {
                        int size = sparseIntArray.size();
                        int i18 = 0;
                        while (true) {
                            SparseArray sparseArray2 = c0764i3.f12448f;
                            if (i18 < size) {
                                int keyAt = sparseIntArray.keyAt(i18);
                                int valueAt = sparseIntArray.valueAt(i18);
                                sparseBooleanArray.put(keyAt, true);
                                c0764i3.f12449h.put(valueAt, true);
                                InterfaceC0894l3 interfaceC0894l3 = (InterfaceC0894l3) sparseArray.valueAt(i18);
                                if (interfaceC0894l3 != null) {
                                    interfaceC0894l3.a(c1055op, c0764i3.f12452k, new C0850k3(y5, keyAt, 8192));
                                    sparseArray2.put(valueAt, interfaceC0894l3);
                                }
                                i18++;
                            } else {
                                sparseArray2.remove(this.f13366k);
                                c0764i3.f12452k.q();
                                c0764i3.f12453l = true;
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean d(int i6) {
        if (((C1519zD[]) this.f13367l)[i6] != null) {
            return true;
        }
        return false;
    }

    public synchronized void e(C0574dq c0574dq) {
        ((ArrayDeque) this.f13369n).add(c0574dq);
    }

    public synchronized void f() {
        InterfaceC0489br interfaceC0489br;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.E5)).booleanValue() && !A1.r.f67A.g.d().y().f14103j) {
            ((ArrayDeque) this.f13369n).clear();
            return;
        }
        if (g()) {
            while (!((ArrayDeque) this.f13369n).isEmpty()) {
                C0574dq c0574dq = (C0574dq) ((ArrayDeque) this.f13369n).pollFirst();
                if (c0574dq == null || ((interfaceC0489br = c0574dq.g) != null && ((Qq) this.f13367l).F(interfaceC0489br))) {
                    Vr vr = new Vr((Qq) this.f13367l, (Yi) this.f13368m, c0574dq);
                    this.f13370o = vr;
                    vr.b(new C1049oj(this, c0574dq, 26, false));
                    return;
                }
            }
        }
    }

    public synchronized boolean g() {
        if (((Vr) this.f13370o) == null) {
            return true;
        }
        return false;
    }

    public C1039oG(C0764i3 c0764i3, int i6) {
        this.f13370o = c0764i3;
        this.f13367l = new C0542d0(5, new byte[5]);
        this.f13368m = new SparseArray();
        this.f13369n = new SparseIntArray();
        this.f13366k = i6;
    }

    public C1039oG(Qq qq, Uq uq, Yi yi) {
        this.f13366k = 1;
        this.f13367l = qq;
        this.f13368m = yi;
        this.f13369n = new ArrayDeque();
        uq.f10472a = new Yi(24, this);
    }

    public C1039oG(C1519zD[] c1519zDArr, InterfaceC0951mG[] interfaceC0951mGArr, C0280Ef c0280Ef, C0031n c0031n) {
        this.f13367l = c1519zDArr;
        this.f13368m = (InterfaceC0951mG[]) interfaceC0951mGArr.clone();
        this.f13369n = c0280Ef;
        this.f13370o = c0031n;
        this.f13366k = c1519zDArr.length;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0632f3
    public void a(C1055op c1055op, H h6, C0850k3 c0850k3) {
    }
}
