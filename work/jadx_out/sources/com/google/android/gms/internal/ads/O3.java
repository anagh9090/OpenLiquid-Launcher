package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class O3 implements InterfaceC1505z, Ul {

    /* renamed from: o, reason: collision with root package name */
    public static final B2 f9552o = new B2(2);

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9553k;

    /* renamed from: l, reason: collision with root package name */
    public int f9554l;

    /* renamed from: m, reason: collision with root package name */
    public Object f9555m;

    /* renamed from: n, reason: collision with root package name */
    public Object f9556n;

    public /* synthetic */ O3(int i6, C0866kc c0866kc, C0866kc c0866kc2) {
        this.f9553k = 8;
        this.f9554l = i6;
        this.f9555m = c0866kc;
        this.f9556n = c0866kc2;
    }

    public static O3 g(String str, long j6) {
        return new O3(2, Long.valueOf(j6), str);
    }

    public static O3 m(String str, String str2) {
        return new O3(4, str2, str);
    }

    private final synchronized void q() {
        while (this.f9554l > 4096) {
            byte[] bArr = (byte[]) ((ArrayList) this.f9555m).remove(0);
            ((ArrayList) this.f9556n).remove(bArr);
            this.f9554l -= bArr.length;
        }
    }

    private final synchronized void r() {
        ((ExecutorService) ((com.bumptech.glide.manager.w) this.f9556n).f6886l).execute(new G4(7, this));
    }

    public static O3 s(String str, boolean z5) {
        return new O3(1, Boolean.valueOf(z5), str);
    }

    public int a() {
        int i6 = this.f9554l;
        if (i6 != 2) {
            if (i6 != 3) {
                return 0;
            }
            return 512;
        }
        return 2048;
    }

    public Object b(int i6) {
        SparseArray sparseArray;
        if (this.f9554l == -1) {
            this.f9554l = 0;
        }
        while (true) {
            int i7 = this.f9554l;
            sparseArray = (SparseArray) this.f9555m;
            if (i7 > 0 && i6 < sparseArray.keyAt(i7)) {
                this.f9554l--;
            }
        }
        while (this.f9554l < sparseArray.size() - 1 && i6 >= sparseArray.keyAt(this.f9554l + 1)) {
            this.f9554l++;
        }
        return sparseArray.valueAt(this.f9554l);
    }

    public void c(Object obj, Object obj2) {
        int i6 = this.f9554l + 1;
        Object[] objArr = (Object[]) this.f9555m;
        int length = objArr.length;
        int i7 = i6 + i6;
        if (i7 > length) {
            this.f9555m = Arrays.copyOf(objArr, AbstractC0928lu.d(length, i7));
        }
        Ct.D(obj, obj2);
        Object[] objArr2 = (Object[]) this.f9555m;
        int i8 = this.f9554l;
        int i9 = i8 + i8;
        objArr2[i9] = obj;
        objArr2[i9 + 1] = obj2;
        this.f9554l = i8 + 1;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1505z
    public C1461y d(B b2, long j6) {
        long j7;
        switch (this.f9553k) {
            case 1:
                int i6 = ((N) this.f9555m).f9399c;
                long j8 = b2.f7257n;
                long l2 = l(b2);
                long a6 = b2.a();
                b2.g(Math.max(6, i6), false);
                long l5 = l(b2);
                long a7 = b2.a();
                if (l2 <= j6 && l5 > j6) {
                    return new C1461y(0, -9223372036854775807L, a6);
                }
                if (l5 <= j6) {
                    return new C1461y(-2, l5, a7);
                }
                return new C1461y(-1, l2, j8);
            default:
                long j9 = b2.f7257n;
                int min = (int) Math.min(112800L, b2.f7256m - j9);
                C0660fo c0660fo = (C0660fo) this.f9556n;
                c0660fo.f(min);
                b2.D(c0660fo.f12171a, 0, min, false);
                int i7 = c0660fo.f12173c;
                long j10 = -1;
                long j11 = -1;
                long j12 = -9223372036854775807L;
                while (true) {
                    if (c0660fo.n() >= 188) {
                        byte[] bArr = c0660fo.f12171a;
                        int i8 = c0660fo.f12172b;
                        while (true) {
                            if (i8 < i7) {
                                j7 = -9223372036854775807L;
                                if (bArr[i8] != 71) {
                                    i8++;
                                }
                            } else {
                                j7 = -9223372036854775807L;
                            }
                        }
                        int i9 = i8 + 188;
                        if (i9 <= i7) {
                            long y5 = L.y(c0660fo, i8, this.f9554l);
                            if (y5 != j7) {
                                long b6 = ((C1055op) this.f9555m).b(y5);
                                if (b6 > j6) {
                                    if (j12 == j7) {
                                        return new C1461y(-1, b6, j9);
                                    }
                                    return new C1461y(0, -9223372036854775807L, j9 + j11);
                                }
                                j11 = i8;
                                if (100000 + b6 > j6) {
                                    return new C1461y(0, -9223372036854775807L, j9 + j11);
                                }
                                j12 = b6;
                            }
                            c0660fo.i(i9);
                            j10 = i9;
                        }
                    } else {
                        j7 = -9223372036854775807L;
                    }
                }
                if (j12 != j7) {
                    return new C1461y(-2, j12, j9 + j10);
                }
                return C1461y.f15475d;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1505z
    public void e() {
        switch (this.f9553k) {
            case 1:
                return;
            default:
                byte[] bArr = AbstractC1230sp.f14162f;
                int length = bArr.length;
                ((C0660fo) this.f9556n).g(0, bArr);
                return;
        }
    }

    public synchronized void f(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if (length <= 4096) {
                ((ArrayList) this.f9555m).add(bArr);
                int binarySearch = Collections.binarySearch((ArrayList) this.f9556n, bArr, f9552o);
                if (binarySearch < 0) {
                    binarySearch = (-binarySearch) - 1;
                }
                ((ArrayList) this.f9556n).add(binarySearch, bArr);
                this.f9554l += length;
                o();
            }
        }
    }

    public void h(J5 j52) {
        synchronized (this.f9555m) {
            try {
                if (((LinkedList) this.f9556n).size() >= 10) {
                    E1.k.d("Queue is full, current size = " + ((LinkedList) this.f9556n).size());
                    ((LinkedList) this.f9556n).remove(0);
                }
                int i6 = this.f9554l;
                this.f9554l = i6 + 1;
                j52.f8842l = i6;
                j52.d();
                ((LinkedList) this.f9556n).add(j52);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized byte[] i(int i6) {
        for (int i7 = 0; i7 < ((ArrayList) this.f9556n).size(); i7++) {
            byte[] bArr = (byte[]) ((ArrayList) this.f9556n).get(i7);
            int length = bArr.length;
            if (length >= i6) {
                this.f9554l -= length;
                ((ArrayList) this.f9556n).remove(i7);
                ((ArrayList) this.f9555m).remove(bArr);
                return bArr;
            }
        }
        return new byte[i6];
    }

    @Override // com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        HD hd = (HD) obj;
        int i6 = ZC.f11140g0;
        C0866kc c0866kc = (C0866kc) this.f9555m;
        C0866kc c0866kc2 = (C0866kc) this.f9556n;
        int i7 = this.f9554l;
        if (i7 == 1) {
            hd.f8555s = false;
            i7 = 1;
        }
        BD bd = hd.f8553q;
        bd.getClass();
        C0679g6 c0679g6 = hd.f8550n;
        c0679g6.f12241n = C0679g6.w(bd, (AbstractC1191ru) c0679g6.f12239l, (C1389wF) c0679g6.f12242o, (C0292Gd) c0679g6.f12238k);
        DD e = hd.e();
        hd.i(e, 11, new J0.n(e, i7, c0866kc, c0866kc2));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00af A[LOOP:1: B:10:0x0055->B:18:0x00af, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bf A[EDGE_INSN: B:19:0x00bf->B:20:0x00bf BREAK  A[LOOP:1: B:10:0x0055->B:18:0x00af], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long l(B b2) {
        long j6;
        J j7;
        N n2;
        long j8;
        boolean z5;
        C0660fo c0660fo;
        int i6;
        int i7;
        byte[] bArr;
        int i8;
        int min;
        while (true) {
            long a6 = b2.a();
            j6 = b2.f7256m;
            long j9 = -6;
            long j10 = j6 - 6;
            j7 = (J) this.f9556n;
            n2 = (N) this.f9555m;
            if (a6 < j10) {
                long a7 = b2.a();
                byte[] bArr2 = new byte[2];
                b2.D(bArr2, 0, 2, false);
                int i9 = ((bArr2[0] & 255) << 8) | (bArr2[1] & 255);
                int i10 = this.f9554l;
                if (i9 != i10) {
                    b2.f7259p = 0;
                    b2.g((int) (a7 - b2.f7257n), false);
                    z5 = false;
                } else {
                    C0660fo c0660fo2 = new C0660fo(16);
                    System.arraycopy(bArr2, 0, c0660fo2.f12171a, 0, 2);
                    byte[] bArr3 = c0660fo2.f12171a;
                    int i11 = 0;
                    while (true) {
                        if (i11 < 14) {
                            int i12 = 2 + i11;
                            C0660fo c0660fo3 = c0660fo2;
                            int i13 = 14 - i11;
                            b2.l(i13);
                            j8 = j9;
                            int i14 = b2.f7260q;
                            byte[] bArr4 = bArr3;
                            int i15 = b2.f7259p;
                            int i16 = i14 - i15;
                            if (i16 == 0) {
                                int i17 = i10;
                                i7 = i11;
                                i8 = i12;
                                int k5 = b2.k(b2.f7258o, i15, i13, 0, true);
                                if (k5 == -1) {
                                    bArr = bArr4;
                                    c0660fo = c0660fo3;
                                    i6 = i17;
                                    min = -1;
                                    if (min != -1) {
                                        break;
                                    }
                                    i11 = min + i7;
                                    byte[] bArr5 = bArr;
                                    c0660fo2 = c0660fo;
                                    bArr3 = bArr5;
                                    i10 = i6;
                                    j9 = j8;
                                } else {
                                    b2.f7260q += k5;
                                    min = k5;
                                    bArr = bArr4;
                                    c0660fo = c0660fo3;
                                    i6 = i17;
                                }
                            } else {
                                bArr = bArr4;
                                i7 = i11;
                                i8 = i12;
                                i6 = i10;
                                c0660fo = c0660fo3;
                                min = Math.min(i13, i16);
                            }
                            System.arraycopy(b2.f7258o, b2.f7259p, bArr, i8, min);
                            b2.f7259p += min;
                            if (min != -1) {
                            }
                        } else {
                            c0660fo = c0660fo2;
                            i6 = i10;
                            j8 = j9;
                            i7 = i11;
                            break;
                        }
                    }
                    c0660fo.h(i7);
                    z5 = false;
                    b2.f7259p = 0;
                    b2.g((int) (a7 - b2.f7257n), false);
                    if (K.F(c0660fo, n2, i6, j7)) {
                        break;
                    }
                }
                b2.g(1, z5);
            } else {
                j8 = -6;
                z5 = false;
                break;
            }
        }
        if (b2.a() >= j6 + j8) {
            b2.g((int) (j6 - b2.a()), z5);
            return n2.f9404j;
        }
        return j7.f8804k;
    }

    public Nu n() {
        C1235su c1235su = (C1235su) this.f9556n;
        if (c1235su == null) {
            Nu c6 = Nu.c(this.f9554l, (Object[]) this.f9555m, this);
            C1235su c1235su2 = (C1235su) this.f9556n;
            if (c1235su2 == null) {
                return c6;
            }
            throw c1235su2.a();
        }
        throw c1235su.a();
    }

    public synchronized void o() {
        switch (this.f9553k) {
            case 0:
                q();
                return;
            default:
                r();
                return;
        }
    }

    public void p(J5 j52) {
        synchronized (this.f9555m) {
            try {
                Iterator it = ((LinkedList) this.f9556n).iterator();
                while (it.hasNext()) {
                    J5 j53 = (J5) it.next();
                    A1.r rVar = A1.r.f67A;
                    if (!rVar.g.d().o()) {
                        if (!j52.equals(j53) && j53.f8845o.equals(j52.f8845o)) {
                            it.remove();
                            return;
                        }
                    } else if (!rVar.g.d().p() && !j52.equals(j53) && j53.f8847q.equals(j52.f8847q)) {
                        it.remove();
                        return;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object t() {
        C1205s7 c1205s7 = (C1205s7) AbstractC0855k8.f12756a.get();
        Object obj = this.f9556n;
        if (c1205s7 == null) {
            if (AbstractC0855k8.f12757b.get() == null) {
                return obj;
            }
            throw new ClassCastException();
        }
        int i6 = this.f9554l - 1;
        String str = (String) this.f9555m;
        SharedPreferences sharedPreferences = c1205s7.f14069a;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    return sharedPreferences.getString(str, (String) obj);
                }
                try {
                    return Double.valueOf(sharedPreferences.getFloat(str, (float) r1));
                } catch (ClassCastException unused) {
                    return Double.valueOf(sharedPreferences.getString(str, String.valueOf(((Double) obj).doubleValue())));
                }
            }
            try {
                return Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue()));
            } catch (ClassCastException unused2) {
                return Long.valueOf(sharedPreferences.getInt(str, (int) r1));
            }
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        try {
            return Boolean.valueOf(sharedPreferences.getBoolean(str, booleanValue));
        } catch (ClassCastException unused3) {
            return Boolean.valueOf(sharedPreferences.getString(str, String.valueOf(booleanValue)));
        }
    }

    public O3(int i6, Object obj, String str) {
        this.f9553k = 6;
        this.f9555m = str;
        this.f9556n = obj;
        this.f9554l = i6;
    }

    public /* synthetic */ O3(com.bumptech.glide.manager.w wVar, byte[] bArr) {
        this.f9553k = 5;
        this.f9556n = wVar;
        this.f9555m = bArr;
    }

    public O3(N n2, int i6) {
        this.f9553k = 1;
        this.f9555m = n2;
        this.f9554l = i6;
        this.f9556n = new Object();
    }

    public O3(int i6, byte b2) {
        this.f9553k = i6;
        switch (i6) {
            case 4:
                this.f9555m = new Object();
                this.f9556n = new LinkedList();
                return;
            default:
                this.f9555m = new ArrayList();
                this.f9556n = new ArrayList(64);
                this.f9554l = 0;
                return;
        }
    }

    public O3(int i6, C1055op c1055op) {
        this.f9553k = 2;
        this.f9554l = i6;
        this.f9555m = c1055op;
        this.f9556n = new C0660fo();
    }

    public O3(int i6, String str, int i7, ArrayList arrayList, byte[] bArr) {
        this.f9553k = 3;
        this.f9554l = i7;
        this.f9555m = arrayList == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList);
        this.f9556n = bArr;
    }

    public O3(int i6) {
        this.f9553k = 7;
        this.f9555m = new Object[i6 + i6];
        this.f9554l = 0;
    }

    public O3(C0512cE c0512cE) {
        this.f9553k = 9;
        this.f9555m = new SparseArray();
        this.f9556n = c0512cE;
        this.f9554l = -1;
    }

    private final /* synthetic */ void j() {
    }
}
