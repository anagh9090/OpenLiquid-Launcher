package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.z1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1507z1 implements F {

    /* renamed from: H, reason: collision with root package name */
    public static final byte[] f15686H = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: I, reason: collision with root package name */
    public static final A0 f15687I;

    /* renamed from: A, reason: collision with root package name */
    public int f15688A;

    /* renamed from: B, reason: collision with root package name */
    public int f15689B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f15690C;

    /* renamed from: D, reason: collision with root package name */
    public H f15691D;

    /* renamed from: E, reason: collision with root package name */
    public InterfaceC0455b0[] f15692E;

    /* renamed from: F, reason: collision with root package name */
    public InterfaceC0455b0[] f15693F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f15694G;

    /* renamed from: a, reason: collision with root package name */
    public final W1 f15695a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15696b;

    /* renamed from: c, reason: collision with root package name */
    public final List f15697c;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f15700h;

    /* renamed from: i, reason: collision with root package name */
    public final C0660fo f15701i;

    /* renamed from: n, reason: collision with root package name */
    public Iu f15706n;

    /* renamed from: o, reason: collision with root package name */
    public int f15707o;

    /* renamed from: p, reason: collision with root package name */
    public int f15708p;

    /* renamed from: q, reason: collision with root package name */
    public long f15709q;

    /* renamed from: r, reason: collision with root package name */
    public int f15710r;

    /* renamed from: s, reason: collision with root package name */
    public C0660fo f15711s;

    /* renamed from: t, reason: collision with root package name */
    public long f15712t;

    /* renamed from: u, reason: collision with root package name */
    public int f15713u;

    /* renamed from: v, reason: collision with root package name */
    public long f15714v;

    /* renamed from: w, reason: collision with root package name */
    public long f15715w;

    /* renamed from: x, reason: collision with root package name */
    public long f15716x;

    /* renamed from: y, reason: collision with root package name */
    public C1463y1 f15717y;

    /* renamed from: z, reason: collision with root package name */
    public int f15718z;

    /* renamed from: j, reason: collision with root package name */
    public final C1049oj f15702j = new C1049oj(2);

    /* renamed from: k, reason: collision with root package name */
    public final C0660fo f15703k = new C0660fo(16);
    public final C0660fo e = new C0660fo(AbstractC0821jb.f12643I);

    /* renamed from: f, reason: collision with root package name */
    public final C0660fo f15699f = new C0660fo(5);
    public final C0660fo g = new C0660fo();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayDeque f15704l = new ArrayDeque();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayDeque f15705m = new ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f15698d = new SparseArray();

    static {
        S s4 = new S();
        s4.b("application/x-emsg");
        f15687I = new A0(s4);
    }

    public C1507z1(W1 w1, int i6, AbstractC1191ru abstractC1191ru) {
        this.f15695a = w1;
        this.f15696b = i6;
        this.f15697c = Collections.unmodifiableList(abstractC1191ru);
        byte[] bArr = new byte[16];
        this.f15700h = bArr;
        this.f15701i = new C0660fo(bArr);
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        this.f15706n = Iu.f8795o;
        this.f15715w = -9223372036854775807L;
        this.f15714v = -9223372036854775807L;
        this.f15716x = -9223372036854775807L;
        this.f15691D = H.g;
        this.f15692E = new InterfaceC0455b0[0];
        this.f15693F = new InterfaceC0455b0[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0995nG a(ArrayList arrayList) {
        int i6;
        UUID uuid;
        O4 o42;
        UUID uuid2;
        int size = arrayList.size();
        int i7 = 0;
        ArrayList arrayList2 = null;
        while (i7 < size) {
            C0980n1 c0980n1 = (C0980n1) arrayList.get(i7);
            if (c0980n1.f13330b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = c0980n1.f13214c.f12171a;
                C0660fo c0660fo = new C0660fo(bArr);
                if (c0660fo.f12173c >= 32) {
                    c0660fo.i(0);
                    int n2 = c0660fo.n();
                    int p5 = c0660fo.p();
                    if (p5 != n2) {
                        AbstractC0821jb.x("Advertised atom size (" + p5 + ") does not match buffer size: " + n2);
                    } else {
                        int p6 = c0660fo.p();
                        if (p6 != 1886614376) {
                            AbstractC1854a.t("Atom type is not pssh: ", p6);
                        } else {
                            int h6 = AbstractC1024o1.h(c0660fo.p());
                            if (h6 > 1) {
                                AbstractC1854a.t("Unsupported pssh version: ", h6);
                            } else {
                                UUID uuid3 = new UUID(c0660fo.B(), c0660fo.B());
                                if (h6 == 1) {
                                    int x2 = c0660fo.x();
                                    UUID[] uuidArr = new UUID[x2];
                                    int i8 = 0;
                                    while (i8 < x2) {
                                        uuidArr[i8] = new UUID(c0660fo.B(), c0660fo.B());
                                        i8++;
                                        i7 = i7;
                                    }
                                }
                                i6 = i7;
                                uuid = null;
                                int x5 = c0660fo.x();
                                int n5 = c0660fo.n();
                                if (x5 != n5) {
                                    AbstractC0821jb.x("Atom data size (" + x5 + ") does not match the bytes left: " + n5);
                                    o42 = null;
                                } else {
                                    c0660fo.e(new byte[x5], 0, x5);
                                    o42 = new O4(4, uuid3);
                                }
                                if (o42 != null) {
                                    uuid2 = uuid;
                                } else {
                                    uuid2 = (UUID) o42.f9559l;
                                }
                                if (uuid2 != null) {
                                    AbstractC0821jb.x("Skipped pssh atom (failed to extract uuid)");
                                } else {
                                    arrayList2.add(new ZF(uuid2, "video/mp4", bArr));
                                }
                            }
                        }
                    }
                }
                i6 = i7;
                o42 = null;
                uuid = null;
                if (o42 != null) {
                }
                if (uuid2 != null) {
                }
            } else {
                i6 = i7;
            }
            i7 = i6 + 1;
        }
        if (arrayList2 == null) {
            return null;
        }
        return new C0995nG(null, false, (ZF[]) arrayList2.toArray(new ZF[0]));
    }

    public static void d(C0660fo c0660fo, int i6, G1 g12) {
        boolean z5;
        c0660fo.i(i6 + 8);
        int p5 = c0660fo.p();
        if ((p5 & 1) == 0) {
            if ((p5 & 2) != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            int x2 = c0660fo.x();
            if (x2 == 0) {
                Arrays.fill(g12.f8253l, 0, g12.e, false);
                return;
            }
            int i7 = g12.e;
            if (x2 == i7) {
                Arrays.fill(g12.f8253l, 0, x2, z5);
                int n2 = c0660fo.n();
                C0660fo c0660fo2 = g12.f8255n;
                c0660fo2.f(n2);
                g12.f8252k = true;
                g12.f8256o = true;
                c0660fo.e(c0660fo2.f12171a, 0, c0660fo2.f12173c);
                c0660fo2.i(0);
                g12.f8256o = false;
                return;
            }
            throw C1303ua.a(null, "Senc sample count " + x2 + " is different from fragment sample count" + i7);
        }
        throw C1303ua.b("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public final void b() {
        this.f15707o = 0;
        this.f15710r = 0;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        SparseArray sparseArray = this.f15698d;
        int size = sparseArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((C1463y1) sparseArray.valueAt(i6)).c();
        }
        this.f15705m.clear();
        this.f15713u = 0;
        this.f15714v = j7;
        this.f15704l.clear();
        b();
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02b8, code lost:
    
        if (r4.f8249h.length >= r14) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02ba, code lost:
    
        r14 = (r14 * 125) / 100;
        r4.f8249h = new int[r14];
        r4.f8250i = new long[r14];
        r4.f8251j = new boolean[r14];
        r4.f8253l = new boolean[r14];
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02ce, code lost:
    
        r2 = 0;
        r7 = 0;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02d1, code lost:
    
        r26 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02d3, code lost:
    
        if (r2 >= r9) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x02d5, code lost:
    
        r14 = (com.google.android.gms.internal.ads.C0980n1) r5.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02dd, code lost:
    
        if (r14.f13330b != r15) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02df, code lost:
    
        r28 = r7 + 1;
        r14 = r14.f13214c;
        r14.i(8);
        r13 = r14.p();
        r15 = r12.f15490d;
        r29 = r2;
        r2 = r4.f8244a;
        r30 = com.google.android.gms.internal.ads.AbstractC1230sp.f14158a;
        r30 = r3;
        r4.g[r7] = r14.x();
        r3 = r4.f8248f;
        r31 = r6;
        r32 = r7;
        r6 = r4.f8245b;
        r3[r32] = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x030e, code lost:
    
        if ((r13 & 1) == 0) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0310, code lost:
    
        r3[r32] = r6 + r14.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x031f, code lost:
    
        if ((r13 & 4) == 0) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0321, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0324, code lost:
    
        r6 = r2.f14929d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0326, code lost:
    
        if (r3 == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0328, code lost:
    
        r6 = r14.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x032c, code lost:
    
        r7 = r13 & 256;
        r33 = r3;
        r3 = r13 & 512;
        r3 = r13 & 1024;
        r13 = r13 & 2048;
        r15 = r15.f8504a;
        r3 = r15.f7864h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x033e, code lost:
    
        if (r3 == null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0340, code lost:
    
        r36 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0346, code lost:
    
        if (r3.length != 1) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0348, code lost:
    
        r3 = r15.f7865i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x034a, code lost:
    
        if (r3 != null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0350, code lost:
    
        r38 = r3[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0356, code lost:
    
        if (r38 != 0) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0358, code lost:
    
        r37 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0377, code lost:
    
        r26 = r3[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x037d, code lost:
    
        r6 = r4.f8249h;
        r7 = r4.f8250i;
        r13 = r4.f8251j;
        r3 = r4.g[r32] + r10;
        r6 = r4.f8257p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0390, code lost:
    
        if (r10 >= r3) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0392, code lost:
    
        if (r37 == 0) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0394, code lost:
    
        r32 = r3;
        r3 = r14.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x039e, code lost:
    
        r41 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x03a8, code lost:
    
        if (r3 < 0) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x03aa, code lost:
    
        if (r3 == 0) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x03ac, code lost:
    
        r42 = r10;
        r10 = r14.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x03bb, code lost:
    
        if (r10 < 0) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x03bd, code lost:
    
        if (r3 == 0) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x03bf, code lost:
    
        r9 = r14.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03d1, code lost:
    
        if (r13 == 0) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x03d3, code lost:
    
        r43 = r2;
        r2 = r14.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x03dd, code lost:
    
        r45 = r13;
        r44 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03e6, code lost:
    
        r13 = com.google.android.gms.internal.ads.AbstractC1230sp.w((r2 + r6) - r26, 1000000, r15.f7861c, java.math.RoundingMode.FLOOR);
        r7[r42] = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x03fb, code lost:
    
        if (r4.f8258q != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03fd, code lost:
    
        r7[r42] = r13 + r12.f15490d.f8509h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0407, code lost:
    
        r6[r42] = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x040f, code lost:
    
        if (((r9 >> 16) & 1) != 0) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0411, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0414, code lost:
    
        r45[r42] = r2;
        r6 = r6 + r3;
        r10 = r42 + 1;
        r3 = r32;
        r9 = r41;
        r2 = r43;
        r14 = r44;
        r13 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0413, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x03e2, code lost:
    
        r43 = r2;
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x03c4, code lost:
    
        if (r42 != 0) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x03c6, code lost:
    
        if (r33 == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x03c8, code lost:
    
        r9 = r36;
        r42 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x03cd, code lost:
    
        r42 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x03cf, code lost:
    
        r9 = r2.f14929d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0437, code lost:
    
        throw com.google.android.gms.internal.ads.C1303ua.a(null, "Unexpected negative value: " + r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x03b7, code lost:
    
        r42 = r10;
        r10 = r2.f14928c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0449, code lost:
    
        throw com.google.android.gms.internal.ads.C1303ua.a(null, "Unexpected negative value: " + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x03a1, code lost:
    
        r32 = r3;
        r3 = r2.f14927b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x044a, code lost:
    
        r41 = r9;
        r4.f8257p = r6;
        r7 = r28;
        r10 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0462, code lost:
    
        r2 = r29 + 1;
        r3 = r30;
        r6 = r31;
        r9 = r41;
        r15 = 1953658222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x035b, code lost:
    
        r37 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0374, code lost:
    
        if (com.google.android.gms.internal.ads.AbstractC1230sp.w(r38 + r3[0], 1000000, r15.f7862d, java.math.RoundingMode.FLOOR) >= r15.e) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x034c, code lost:
    
        r37 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x037a, code lost:
    
        r36 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0323, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0457, code lost:
    
        r29 = r2;
        r30 = r3;
        r31 = r6;
        r41 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x046f, code lost:
    
        r30 = r3;
        r31 = r6;
        r2 = r12.f15490d;
        r3 = r4.f8244a;
        r3.getClass();
        r2 = r2.f8504a.f7867k[r3.f14926a];
        r3 = r8.k(1935763834);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0489, code lost:
    
        if (r3 == null) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x048b, code lost:
    
        r2.getClass();
        r3 = r3.f13214c;
        r3.i(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x049b, code lost:
    
        if ((r3.p() & 1) != 1) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x049d, code lost:
    
        r3.j(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x04a0, code lost:
    
        r6 = r3.u();
        r7 = r3.x();
        r9 = r4.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x04aa, code lost:
    
        if (r7 > r9) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x04ac, code lost:
    
        r9 = r2.f7951d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x04ae, code lost:
    
        if (r6 != 0) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x04b0, code lost:
    
        r6 = r4.f8253l;
        r10 = 0;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x04b4, code lost:
    
        if (r13 >= r7) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x04b6, code lost:
    
        r12 = r3.u();
        r10 = r10 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x04bb, code lost:
    
        if (r12 <= r9) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x04bd, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x04c0, code lost:
    
        r6[r13] = r12;
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04bf, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x04c7, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x04d6, code lost:
    
        java.util.Arrays.fill(r4.f8253l, r7, r4.e, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x04dd, code lost:
    
        if (r10 <= 0) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x04df, code lost:
    
        r4.f8255n.f(r10);
        r4.f8252k = true;
        r4.f8256o = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x04c9, code lost:
    
        if (r6 <= r9) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x04cb, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x04ce, code lost:
    
        r10 = r6 * r7;
        r13 = false;
        java.util.Arrays.fill(r4.f8253l, 0, r7, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x04cd, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0505, code lost:
    
        throw com.google.android.gms.internal.ads.C1303ua.a(null, "Saiz sample count " + r7 + " is greater than fragment sample count" + r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0506, code lost:
    
        r3 = r8.k(1935763823);
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x050d, code lost:
    
        if (r3 == null) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x050f, code lost:
    
        r3 = r3.f13214c;
        r3.i(8);
        r6 = r3.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x051d, code lost:
    
        if ((r6 & 1) != 1) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x051f, code lost:
    
        r3.j(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0522, code lost:
    
        r7 = r3.x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0526, code lost:
    
        if (r7 != 1) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0528, code lost:
    
        r6 = com.google.android.gms.internal.ads.AbstractC1024o1.h(r6);
        r9 = r4.f8246c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x052e, code lost:
    
        if (r6 != 0) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0530, code lost:
    
        r6 = r3.C();
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0539, code lost:
    
        r4.f8246c = r9 + r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0535, code lost:
    
        r6 = r3.D();
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0551, code lost:
    
        throw com.google.android.gms.internal.ads.C1303ua.a(null, "Unexpected saio entry count: " + r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x053c, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0552, code lost:
    
        r6 = r8.k(1936027235);
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0559, code lost:
    
        if (r6 == null) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x055b, code lost:
    
        d(r6.f13214c, 0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0561, code lost:
    
        if (r2 == null) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0563, code lost:
    
        r34 = r2.f7949b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x056a, code lost:
    
        r2 = null;
        r6 = null;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0571, code lost:
    
        if (r7 >= r5.size()) goto L349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0573, code lost:
    
        r8 = (com.google.android.gms.internal.ads.C0980n1) r5.get(r7);
        r9 = r8.f13214c;
        r8 = r8.f13330b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0583, code lost:
    
        if (r8 != 1935828848) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0585, code lost:
    
        r9.i(12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x058e, code lost:
    
        if (r9.p() != 1936025959) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0590, code lost:
    
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05a5, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0598, code lost:
    
        if (r8 != 1936158820) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x059a, code lost:
    
        r9.i(12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x05a1, code lost:
    
        if (r9.p() != 1936025959) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x05a3, code lost:
    
        r6 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x05aa, code lost:
    
        if (r2 == null) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x05ac, code lost:
    
        if (r6 != null) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x05b2, code lost:
    
        r2.i(8);
        r7 = com.google.android.gms.internal.ads.AbstractC1024o1.h(r2.p());
        r2.j(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x05c3, code lost:
    
        if (r7 != 1) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x05c5, code lost:
    
        r2.j(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x05cc, code lost:
    
        if (r2.p() != 1) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x05ce, code lost:
    
        r6.i(8);
        r2 = com.google.android.gms.internal.ads.AbstractC1024o1.h(r6.p());
        r6.j(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x05dc, code lost:
    
        if (r2 != 1) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x05e4, code lost:
    
        if (r6.C() == 0) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x05fd, code lost:
    
        if (r6.C() != 1) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x05ff, code lost:
    
        r6.j(1);
        r2 = r6.u();
        r37 = (r2 & 240) >> 4;
        r38 = r2 & 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0611, code lost:
    
        if (r6.u() != 1) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0613, code lost:
    
        r35 = r6.u();
        r7 = new byte[16];
        r6.e(r7, 0, 16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x061f, code lost:
    
        if (r35 != 0) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0621, code lost:
    
        r2 = r6.u();
        r3 = new byte[r2];
        r6.e(r3, 0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x062a, code lost:
    
        r4.f8252k = true;
        r4.f8254m = new com.google.android.gms.internal.ads.F1(true, r34, r35, r7, r37, r38, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x064a, code lost:
    
        r2 = r5.size();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x064f, code lost:
    
        if (r3 >= r2) goto L350;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0651, code lost:
    
        r6 = (com.google.android.gms.internal.ads.C0980n1) r5.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x065c, code lost:
    
        if (r6.f13330b != 1970628964) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x065e, code lost:
    
        r6 = r6.f13214c;
        r6.i(8);
        r7 = r54.f15700h;
        r6.e(r7, 0, 16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x0673, code lost:
    
        if (java.util.Arrays.equals(r7, com.google.android.gms.internal.ads.C1507z1.f15686H) == false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0675, code lost:
    
        d(r6, 16, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0681, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x0684, code lost:
    
        r6 = r31 + 1;
        r2 = r25;
        r3 = r30;
        r5 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0642, code lost:
    
        throw com.google.android.gms.internal.ads.C1303ua.b("Entry count in sgpd != 1 (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x05ee, code lost:
    
        throw com.google.android.gms.internal.ads.C1303ua.b("Variable length description in sgpd found (unsupported)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x05f0, code lost:
    
        if (r2 < 2) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x05f2, code lost:
    
        r6.j(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0649, code lost:
    
        throw com.google.android.gms.internal.ads.C1303ua.b("Entry count in sbgp != 1 (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0568, code lost:
    
        r34 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0258, code lost:
    
        r9 = r5.C();
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0261, code lost:
    
        r4.f8257p = r9;
        r4.f8258q = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x01cb, code lost:
    
        r13 = r10 & 1;
        r14 = r12.f15488b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x01d3, code lost:
    
        if (r13 == 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x01d5, code lost:
    
        r4 = r9.D();
        r14.f8245b = r4;
        r14.f8246c = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x01dd, code lost:
    
        r4 = r12.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x01e1, code lost:
    
        if ((r10 & 2) == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x01e3, code lost:
    
        r5 = r9.p() - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x01ee, code lost:
    
        if ((r10 & 8) == 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x01f0, code lost:
    
        r13 = r9.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x01fb, code lost:
    
        if ((r10 & 16) == 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x01fd, code lost:
    
        r15 = r9.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0208, code lost:
    
        if ((r10 & 32) == 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x020a, code lost:
    
        r4 = r9.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0211, code lost:
    
        r14.f8244a = new com.google.android.gms.internal.ads.C1331v1(r5, r13, r15, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x020f, code lost:
    
        r4 = r4.f14929d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0204, code lost:
    
        r15 = r4.f14928c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x01f7, code lost:
    
        r13 = r4.f14927b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x01ea, code lost:
    
        r5 = r4.f14926a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x021a, code lost:
    
        r25 = r2;
        r30 = r3;
        r31 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0695, code lost:
    
        r2 = a(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x06a1, code lost:
    
        if (r2 == null) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x06a3, code lost:
    
        r4 = r10.size();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x06a8, code lost:
    
        if (r5 >= r4) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x06aa, code lost:
    
        r6 = (com.google.android.gms.internal.ads.C1463y1) r10.valueAt(r5);
        r7 = r6.f15490d;
        r9 = r6.f15488b.f8244a;
        r11 = com.google.android.gms.internal.ads.AbstractC1230sp.f14158a;
        r7 = r7.f8504a.f7867k[r9.f14926a];
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x06c0, code lost:
    
        if (r7 == null) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x06c2, code lost:
    
        r7 = r7.f7949b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x06c6, code lost:
    
        r7 = r2.b(r7);
        r9 = r6.f15490d.f8504a.f7863f;
        r9.getClass();
        r11 = new com.google.android.gms.internal.ads.S(r9);
        r11.f10055o = r7;
        r6.f15487a.c(new com.google.android.gms.internal.ads.A0(r11));
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x06c5, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x06f2, code lost:
    
        if (r54.f15714v == (-9223372036854775807L)) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x06f4, code lost:
    
        r2 = r10.size();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x06f9, code lost:
    
        if (r3 >= r2) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x06fb, code lost:
    
        r6 = (com.google.android.gms.internal.ads.C1463y1) r10.valueAt(r3);
        r11 = r54.f15714v;
        r7 = r6.f15491f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0705, code lost:
    
        r9 = r6.f15488b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0709, code lost:
    
        if (r7 >= r9.e) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0711, code lost:
    
        if (r9.f8250i[r7] > r11) goto L356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0717, code lost:
    
        if (r9.f8251j[r7] == false) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0719, code lost:
    
        r6.f15493i = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x071b, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0721, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0727, code lost:
    
        r54.f15714v = -9223372036854775807L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x074c, code lost:
    
        b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x074f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0192, code lost:
    
        if (r8 != 1836019558) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x073d, code lost:
    
        if (r7.isEmpty() != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x073f, code lost:
    
        ((com.google.android.gms.internal.ads.C0936m1) r7.peek()).e.add(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0194, code lost:
    
        r2 = r9.e;
        r3 = r2.size();
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x019b, code lost:
    
        if (r6 >= r3) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x019d, code lost:
    
        r8 = (com.google.android.gms.internal.ads.C0936m1) r2.get(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01a8, code lost:
    
        if (r8.f13330b != 1953653094) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01aa, code lost:
    
        r9 = r8.k(1952868452);
        r9.getClass();
        r9 = r9.f13214c;
        r9.i(r5);
        r10 = r9.p();
        r12 = (com.google.android.gms.internal.ads.C1463y1) r10.get(r9.p());
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01c7, code lost:
    
        if (r12 != null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01c9, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0218, code lost:
    
        if (r12 != null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x022d, code lost:
    
        r4 = r12.f15488b;
        r9 = r4.f8257p;
        r5 = r4.f8258q;
        r12.c();
        r12.f15496l = true;
        r13 = r8.k(1952867444);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0240, code lost:
    
        if (r13 == null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0242, code lost:
    
        r5 = r13.f13214c;
        r5.i(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0251, code lost:
    
        if (com.google.android.gms.internal.ads.AbstractC1024o1.h(r5.p()) != 1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0253, code lost:
    
        r9 = r5.D();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x025c, code lost:
    
        r4.f8257p = r9;
        r4.f8258q = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0265, code lost:
    
        r5 = r8.f13061d;
        r9 = r5.size();
        r10 = 0;
        r13 = 0;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x026e, code lost:
    
        r15 = 1953658222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0271, code lost:
    
        if (r13 >= r9) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0273, code lost:
    
        r7 = (com.google.android.gms.internal.ads.C0980n1) r5.get(r13);
        r25 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x027f, code lost:
    
        if (r7.f13330b != 1953658222) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0281, code lost:
    
        r2 = r7.f13214c;
        r2.i(12);
        r2 = r2.x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x028c, code lost:
    
        if (r2 <= 0) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x028e, code lost:
    
        r14 = r14 + r2;
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0296, code lost:
    
        r13 = r13 + 1;
        r2 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x029b, code lost:
    
        r25 = r2;
        r12.f15492h = 0;
        r12.g = 0;
        r12.f15491f = 0;
        r4.f8247d = r10;
        r4.e = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02ab, code lost:
    
        if (r4.g.length >= r10) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02ad, code lost:
    
        r4.f8248f = new long[r10];
        r4.g = new int[r10];
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(long j6) {
        C1331v1 c1331v1;
        boolean z5;
        C1331v1 c1331v12;
        long D5;
        loop0: while (true) {
            int i6 = 0;
            int i7 = 8;
            while (true) {
                ArrayDeque arrayDeque = this.f15704l;
                if (arrayDeque.isEmpty() || ((C0936m1) arrayDeque.peek()).f13060c != j6) {
                    break loop0;
                }
                C0936m1 c0936m1 = (C0936m1) arrayDeque.pop();
                int i8 = c0936m1.f13330b;
                SparseArray sparseArray = this.f15698d;
                ArrayList arrayList = c0936m1.f13061d;
                int i9 = 12;
                if (i8 != 1836019574) {
                    break;
                }
                C0995nG a6 = a(arrayList);
                C0936m1 j7 = c0936m1.j(1836475768);
                j7.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList2 = j7.f13061d;
                int size = arrayList2.size();
                int i10 = 0;
                long j8 = -9223372036854775807L;
                while (i10 < size) {
                    C0980n1 c0980n1 = (C0980n1) arrayList2.get(i10);
                    int i11 = c0980n1.f13330b;
                    C0660fo c0660fo = c0980n1.f13214c;
                    if (i11 == 1953654136) {
                        c0660fo.i(i9);
                        Pair create = Pair.create(Integer.valueOf(c0660fo.p()), new C1331v1(c0660fo.p() - 1, c0660fo.p(), c0660fo.p(), c0660fo.p()));
                        sparseArray2.put(((Integer) create.first).intValue(), (C1331v1) create.second);
                    } else if (i11 == 1835362404) {
                        c0660fo.i(8);
                        if (AbstractC1024o1.h(c0660fo.p()) == 0) {
                            D5 = c0660fo.C();
                        } else {
                            D5 = c0660fo.D();
                        }
                        j8 = D5;
                    }
                    i10++;
                    i9 = 12;
                }
                ArrayList b2 = AbstractC1287u1.b(c0936m1, new P(), j8, a6, false, false, new C1375w1(i6));
                int size2 = b2.size();
                if (sparseArray.size() == 0) {
                    for (int i12 = 0; i12 < size2; i12++) {
                        H1 h1 = (H1) b2.get(i12);
                        E1 e12 = h1.f8504a;
                        InterfaceC0455b0 r5 = this.f15691D.r(i12, e12.f7860b);
                        int size3 = sparseArray2.size();
                        int i13 = e12.f7859a;
                        if (size3 == 1) {
                            c1331v1 = (C1331v1) sparseArray2.valueAt(0);
                        } else {
                            c1331v1 = (C1331v1) sparseArray2.get(i13);
                            c1331v1.getClass();
                        }
                        sparseArray.put(i13, new C1463y1(r5, h1, c1331v1));
                        this.f15715w = Math.max(this.f15715w, e12.e);
                    }
                    this.f15691D.q();
                } else {
                    if (sparseArray.size() == size2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    K.W(z5);
                    for (int i14 = 0; i14 < size2; i14++) {
                        H1 h12 = (H1) b2.get(i14);
                        E1 e13 = h12.f8504a;
                        C1463y1 c1463y1 = (C1463y1) sparseArray.get(e13.f7859a);
                        if (sparseArray2.size() == 1) {
                            c1331v12 = (C1331v1) sparseArray2.valueAt(0);
                        } else {
                            c1331v12 = (C1331v1) sparseArray2.get(e13.f7859a);
                            c1331v12.getClass();
                        }
                        c1463y1.f15490d = h12;
                        c1463y1.e = c1331v12;
                        c1463y1.f15487a.c(h12.f8504a.f7863f);
                        c1463y1.c();
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0309, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x011b, code lost:
    
        if (r2.f15490d.f8504a.g != 1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x011d, code lost:
    
        r34.f15718z = r4 - 8;
        ((com.google.android.gms.internal.ads.B) r35).h(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0137, code lost:
    
        if ("audio/ac4".equals(r2.f15490d.f8504a.f7863f.f7130m) == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0139, code lost:
    
        r34.f15688A = r2.a(r34.f15718z, 7);
        r4 = r34.f15718z;
        r8 = r34.f15701i;
        com.google.android.gms.internal.ads.AbstractC0821jb.i(r4, r8);
        r2.f15487a.f(7, r8);
        r4 = r34.f15688A + 7;
        r34.f15688A = r4;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x015e, code lost:
    
        r34.f15718z += r4;
        r34.f15707o = 4;
        r34.f15689B = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0155, code lost:
    
        r7 = 0;
        r4 = r2.a(r34.f15718z, 0);
        r34.f15688A = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x00d1, code lost:
    
        r4 = r6.f8249h[r2.f15491f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0168, code lost:
    
        r4 = r2.f15490d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x016c, code lost:
    
        if (r2.f15496l != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x016e, code lost:
    
        r8 = r4.f8508f[r2.f15491f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x017c, code lost:
    
        r4 = r4.f8504a;
        r7 = r4.f7866j;
        r10 = r2.f15487a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0182, code lost:
    
        if (r7 != 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0184, code lost:
    
        r4 = r34.f15688A;
        r5 = r34.f15718z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0188, code lost:
    
        if (r4 >= r5) goto L424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x018a, code lost:
    
        r34.f15688A += r10.d(r35, r5 - r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0288, code lost:
    
        if (r2.f15496l != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x028a, code lost:
    
        r6 = r2.f15490d.g[r2.f15491f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02a2, code lost:
    
        if (r2.b() == null) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02a4, code lost:
    
        r6 = r6 | 1073741824;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02a7, code lost:
    
        r23 = r6;
        r0 = r2.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02ad, code lost:
    
        if (r0 == null) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02af, code lost:
    
        r26 = r0.f7950c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02b6, code lost:
    
        r21 = r8;
        r10.e(r21, r23, r34.f15718z, 0, r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02c7, code lost:
    
        if (r12.isEmpty() != false) goto L425;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02c9, code lost:
    
        r0 = (com.google.android.gms.internal.ads.C1419x1) r12.removeFirst();
        r34.f15713u -= r0.f15258c;
        r3 = r0.f15257b;
        r4 = r0.f15256a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02da, code lost:
    
        if (r3 == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02dc, code lost:
    
        r4 = r4 + r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02de, code lost:
    
        r28 = r4;
        r3 = r34.f15692E;
        r4 = r3.length;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02e4, code lost:
    
        if (r5 >= r4) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02e6, code lost:
    
        r3[r5].e(r28, 1, r0.f15258c, r34.f15713u, null);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02fe, code lost:
    
        if (r2.d() != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0300, code lost:
    
        r34.f15717y = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02b4, code lost:
    
        r26 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0299, code lost:
    
        if (r6.f8251j[r2.f15491f] == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x029b, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x029d, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0196, code lost:
    
        r14 = r34.f15699f;
        r15 = r14.f12171a;
        r15[0] = 0;
        r15[1] = 0;
        r15[r36] = 0;
        r13 = r7 + 1;
        r7 = 4 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01ad, code lost:
    
        if (r34.f15688A >= r34.f15718z) goto L430;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01af, code lost:
    
        r3 = r34.f15689B;
        r5 = r4.f7863f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01b5, code lost:
    
        if (r3 != 0) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01b7, code lost:
    
        r21 = r4;
        ((com.google.android.gms.internal.ads.B) r35).C(r15, r7, r13, false);
        r14.i(0);
        r3 = r14.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01c7, code lost:
    
        if (r3 <= 0) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x01c9, code lost:
    
        r34.f15689B = r3 - 1;
        r3 = r34.e;
        r3.i(0);
        r10.f(4, r3);
        r10.f(1, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x01dd, code lost:
    
        if (r34.f15693F.length <= 0) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x01df, code lost:
    
        r3 = r5.f7130m;
        r5 = r15[4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x01e9, code lost:
    
        if ("video/avc".equals(r3) == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01eb, code lost:
    
        r36 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x01f0, code lost:
    
        if ((r5 & 31) == 6) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x01f3, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x020f, code lost:
    
        r34.f15690C = r3;
        r34.f15688A += 5;
        r34.f15718z += r36;
        r7 = r36;
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x01fc, code lost:
    
        if ("video/hevc".equals(r3) == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0206, code lost:
    
        if (((r5 & 126) >> 1) != 39) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0209, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x01f5, code lost:
    
        r36 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x020b, code lost:
    
        r36 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x022b, code lost:
    
        throw com.google.android.gms.internal.ads.C1303ua.a(null, "Invalid NAL length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x022c, code lost:
    
        r21 = r4;
        r36 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0233, code lost:
    
        if (r34.f15690C == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0235, code lost:
    
        r4 = r34.g;
        r4.f(r3);
        r22 = r13;
        r23 = r14;
        ((com.google.android.gms.internal.ads.B) r35).C(r4.f12171a, 0, r34.f15689B, false);
        r10.f(r34.f15689B, r4);
        r3 = r34.f15689B;
        r7 = com.google.android.gms.internal.ads.AbstractC0821jb.f(r4.f12173c, r4.f12171a);
        r4.i("video/hevc".equals(r5.f7130m) ? 1 : 0);
        r4.h(r7);
        com.google.android.gms.internal.ads.AbstractC0821jb.c(r8, r4, r34.f15693F);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0273, code lost:
    
        r34.f15688A += r3;
        r34.f15689B -= r3;
        r7 = r36;
        r4 = r21;
        r13 = r22;
        r14 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x026a, code lost:
    
        r22 = r13;
        r23 = r14;
        r3 = r10.d(r35, r3, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0175, code lost:
    
        r8 = r6.f8250i[r2.f15491f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00bd, code lost:
    
        r4 = r34.f15707o;
        r6 = r2.f15488b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00c2, code lost:
    
        if (r4 != 3) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00c6, code lost:
    
        if (r2.f15496l != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00c8, code lost:
    
        r4 = r2.f15490d.f8507d[r2.f15491f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00d7, code lost:
    
        r34.f15718z = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00dd, code lost:
    
        if (r2.f15491f >= r2.f15493i) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00df, code lost:
    
        ((com.google.android.gms.internal.ads.B) r35).h(r4);
        r0 = r2.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00e8, code lost:
    
        if (r0 != null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00eb, code lost:
    
        r4 = r6.f8255n;
        r0 = r0.f7951d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00ef, code lost:
    
        if (r0 == 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00f1, code lost:
    
        r4.j(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00f4, code lost:
    
        r0 = r2.f15491f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00f8, code lost:
    
        if (r6.f8252k == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00fe, code lost:
    
        if (r6.f8253l[r0] == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0100, code lost:
    
        r4.j(r4.y() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x010d, code lost:
    
        if (r2.d() != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x010f, code lost:
    
        r34.f15717y = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0305, code lost:
    
        r34.f15707o = 3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(G g, J j6) {
        String F4;
        String F5;
        long j7;
        long w5;
        long C2;
        long j8;
        long j9;
        long j10;
        long D5;
        long D6;
        char c6;
        long j11;
        long j12;
        loop0: while (true) {
            while (true) {
                int i6 = this.f15707o;
                ArrayDeque arrayDeque = this.f15704l;
                SparseArray sparseArray = this.f15698d;
                if (i6 != 0) {
                    ArrayDeque arrayDeque2 = this.f15705m;
                    if (i6 != 1) {
                        long j13 = Long.MAX_VALUE;
                        if (i6 != 2) {
                            C1463y1 c1463y1 = this.f15717y;
                            if (c1463y1 == null) {
                                int size = sparseArray.size();
                                long j14 = Long.MAX_VALUE;
                                C1463y1 c1463y12 = null;
                                for (int i7 = 0; i7 < size; i7++) {
                                    C1463y1 c1463y13 = (C1463y1) sparseArray.valueAt(i7);
                                    boolean z5 = c1463y13.f15496l;
                                    if (z5 || c1463y13.f15491f != c1463y13.f15490d.f8505b) {
                                        G1 g12 = c1463y13.f15488b;
                                        if (!z5 || c1463y13.f15492h != g12.f8247d) {
                                            if (!z5) {
                                                j12 = c1463y13.f15490d.f8506c[c1463y13.f15491f];
                                            } else {
                                                j12 = g12.f8248f[c1463y13.f15492h];
                                            }
                                            if (j12 < j14) {
                                                c1463y12 = c1463y13;
                                                j14 = j12;
                                            }
                                        }
                                    }
                                }
                                c6 = 2;
                                if (c1463y12 == null) {
                                    int i8 = (int) (this.f15712t - ((B) g).f7257n);
                                    if (i8 >= 0) {
                                        ((B) g).h(i8);
                                        b();
                                    } else {
                                        throw C1303ua.a(null, "Offset to end of mdat was negative.");
                                    }
                                } else {
                                    if (!c1463y12.f15496l) {
                                        j11 = c1463y12.f15490d.f8506c[c1463y12.f15491f];
                                    } else {
                                        j11 = c1463y12.f15488b.f8248f[c1463y12.f15492h];
                                    }
                                    int i9 = (int) (j11 - ((B) g).f7257n);
                                    if (i9 < 0) {
                                        AbstractC0821jb.x("Ignoring negative offset to sample data.");
                                        i9 = 0;
                                    }
                                    ((B) g).h(i9);
                                    this.f15717y = c1463y12;
                                    c1463y1 = c1463y12;
                                }
                            } else {
                                c6 = 2;
                                break loop0;
                            }
                        } else {
                            int size2 = sparseArray.size();
                            C1463y1 c1463y14 = null;
                            for (int i10 = 0; i10 < size2; i10++) {
                                G1 g13 = ((C1463y1) sparseArray.valueAt(i10)).f15488b;
                                if (g13.f8256o) {
                                    long j15 = g13.f8246c;
                                    if (j15 < j13) {
                                        c1463y14 = (C1463y1) sparseArray.valueAt(i10);
                                        j13 = j15;
                                    }
                                }
                            }
                            if (c1463y14 == null) {
                                this.f15707o = 3;
                            } else {
                                int i11 = (int) (j13 - ((B) g).f7257n);
                                if (i11 >= 0) {
                                    B b2 = (B) g;
                                    b2.h(i11);
                                    G1 g14 = c1463y14.f15488b;
                                    C0660fo c0660fo = g14.f8255n;
                                    b2.C(c0660fo.f12171a, 0, c0660fo.f12173c, false);
                                    g14.f8255n.i(0);
                                    g14.f8256o = false;
                                } else {
                                    throw C1303ua.a(null, "Offset to encryption data was negative.");
                                }
                            }
                        }
                    } else {
                        int i12 = ((int) this.f15709q) - this.f15710r;
                        C0660fo c0660fo2 = this.f15711s;
                        if (c0660fo2 != null) {
                            ((B) g).C(c0660fo2.f12171a, 8, i12, false);
                            int i13 = this.f15708p;
                            C0980n1 c0980n1 = new C0980n1(i13, c0660fo2);
                            long j16 = ((B) g).f7257n;
                            if (!arrayDeque.isEmpty()) {
                                ((C0936m1) arrayDeque.peek()).f13061d.add(c0980n1);
                            } else if (i13 == 1936286840) {
                                c0660fo2.i(8);
                                int h6 = AbstractC1024o1.h(c0660fo2.p());
                                c0660fo2.j(4);
                                long C5 = c0660fo2.C();
                                if (h6 == 0) {
                                    D5 = c0660fo2.C();
                                    D6 = c0660fo2.C();
                                } else {
                                    D5 = c0660fo2.D();
                                    D6 = c0660fo2.D();
                                }
                                long j17 = D6 + j16;
                                long j18 = D5;
                                long w6 = AbstractC1230sp.w(j18, 1000000L, C5, RoundingMode.FLOOR);
                                c0660fo2.j(2);
                                int y5 = c0660fo2.y();
                                int[] iArr = new int[y5];
                                long[] jArr = new long[y5];
                                long[] jArr2 = new long[y5];
                                long[] jArr3 = new long[y5];
                                long j19 = w6;
                                long j20 = j17;
                                int i14 = 0;
                                while (i14 < y5) {
                                    int p5 = c0660fo2.p();
                                    if ((p5 & Integer.MIN_VALUE) == 0) {
                                        long C6 = c0660fo2.C();
                                        iArr[i14] = p5 & Integer.MAX_VALUE;
                                        jArr[i14] = j20;
                                        jArr3[i14] = j19;
                                        j18 += C6;
                                        j19 = AbstractC1230sp.w(j18, 1000000L, C5, RoundingMode.FLOOR);
                                        jArr2[i14] = j19 - jArr3[i14];
                                        c0660fo2.j(4);
                                        j20 += iArr[i14];
                                        i14++;
                                        w6 = w6;
                                    } else {
                                        throw C1303ua.a(null, "Unhandled indirect reference");
                                    }
                                }
                                Pair create = Pair.create(Long.valueOf(w6), new A(iArr, jArr, jArr2, jArr3));
                                this.f15716x = ((Long) create.first).longValue();
                                this.f15691D.t((V) create.second);
                                this.f15694G = true;
                            } else if (i13 == 1701671783 && this.f15692E.length != 0) {
                                c0660fo2.i(8);
                                int h7 = AbstractC1024o1.h(c0660fo2.p());
                                if (h7 != 0) {
                                    if (h7 != 1) {
                                        AbstractC1854a.t("Skipping unsupported emsg version: ", h7);
                                    } else {
                                        long C7 = c0660fo2.C();
                                        long D7 = c0660fo2.D();
                                        RoundingMode roundingMode = RoundingMode.FLOOR;
                                        j9 = AbstractC1230sp.w(D7, 1000000L, C7, roundingMode);
                                        long w7 = AbstractC1230sp.w(c0660fo2.C(), 1000L, C7, roundingMode);
                                        long C8 = c0660fo2.C();
                                        F4 = c0660fo2.F();
                                        F4.getClass();
                                        F5 = c0660fo2.F();
                                        F5.getClass();
                                        j10 = -9223372036854775807L;
                                        C2 = C8;
                                        w5 = w7;
                                        j8 = -9223372036854775807L;
                                    }
                                } else {
                                    F4 = c0660fo2.F();
                                    F4.getClass();
                                    F5 = c0660fo2.F();
                                    F5.getClass();
                                    long C9 = c0660fo2.C();
                                    long C10 = c0660fo2.C();
                                    RoundingMode roundingMode2 = RoundingMode.FLOOR;
                                    long w8 = AbstractC1230sp.w(C10, 1000000L, C9, roundingMode2);
                                    long j21 = this.f15716x;
                                    if (j21 != -9223372036854775807L) {
                                        j7 = j21 + w8;
                                    } else {
                                        j7 = -9223372036854775807L;
                                    }
                                    w5 = AbstractC1230sp.w(c0660fo2.C(), 1000L, C9, roundingMode2);
                                    C2 = c0660fo2.C();
                                    long j22 = j7;
                                    j8 = w8;
                                    j9 = j22;
                                    j10 = -9223372036854775807L;
                                }
                                byte[] bArr = new byte[c0660fo2.n()];
                                c0660fo2.e(bArr, 0, c0660fo2.n());
                                C1049oj c1049oj = this.f15702j;
                                ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) c1049oj.f13419l;
                                byteArrayOutputStream.reset();
                                DataOutputStream dataOutputStream = (DataOutputStream) c1049oj.f13420m;
                                try {
                                    dataOutputStream.writeBytes(F4);
                                    dataOutputStream.writeByte(0);
                                    dataOutputStream.writeBytes(F5);
                                    dataOutputStream.writeByte(0);
                                    dataOutputStream.writeLong(w5);
                                    dataOutputStream.writeLong(C2);
                                    dataOutputStream.write(bArr);
                                    dataOutputStream.flush();
                                    C0660fo c0660fo3 = new C0660fo(byteArrayOutputStream.toByteArray());
                                    int n2 = c0660fo3.n();
                                    for (InterfaceC0455b0 interfaceC0455b0 : this.f15692E) {
                                        c0660fo3.i(0);
                                        interfaceC0455b0.f(n2, c0660fo3);
                                    }
                                    if (j9 == j10) {
                                        arrayDeque2.addLast(new C1419x1(n2, j8, true));
                                        this.f15713u += n2;
                                    } else if (!arrayDeque2.isEmpty()) {
                                        arrayDeque2.addLast(new C1419x1(n2, j9, false));
                                        this.f15713u += n2;
                                    } else {
                                        for (InterfaceC0455b0 interfaceC0455b02 : this.f15692E) {
                                            interfaceC0455b02.e(j9, 1, n2, 0, null);
                                        }
                                    }
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        } else {
                            ((B) g).h(i12);
                        }
                        g(((B) g).f7257n);
                    }
                } else {
                    int i15 = this.f15710r;
                    C0660fo c0660fo4 = this.f15703k;
                    if (i15 == 0) {
                        if (!((B) g).C(c0660fo4.f12171a, 0, 8, true)) {
                            return -1;
                        }
                        this.f15710r = 8;
                        c0660fo4.i(0);
                        this.f15709q = c0660fo4.C();
                        this.f15708p = c0660fo4.p();
                    }
                    long j23 = this.f15709q;
                    if (j23 == 1) {
                        ((B) g).C(c0660fo4.f12171a, 8, 8, false);
                        this.f15710r += 8;
                        this.f15709q = c0660fo4.D();
                    } else if (j23 == 0) {
                        long j24 = ((B) g).f7256m;
                        if (j24 == -1) {
                            if (!arrayDeque.isEmpty()) {
                                j24 = ((C0936m1) arrayDeque.peek()).f13060c;
                            } else {
                                j24 = -1;
                            }
                        }
                        if (j24 != -1) {
                            this.f15709q = (j24 - ((B) g).f7257n) + this.f15710r;
                        }
                    }
                    long j25 = this.f15709q;
                    long j26 = this.f15710r;
                    if (j25 >= j26) {
                        long j27 = ((B) g).f7257n - j26;
                        int i16 = this.f15708p;
                        if ((i16 == 1836019558 || i16 == 1835295092) && !this.f15694G) {
                            this.f15691D.t(new M(this.f15715w, j27));
                            this.f15694G = true;
                        }
                        if (this.f15708p == 1836019558) {
                            int size3 = sparseArray.size();
                            for (int i17 = 0; i17 < size3; i17++) {
                                G1 g15 = ((C1463y1) sparseArray.valueAt(i17)).f15488b;
                                g15.f8246c = j27;
                                g15.f8245b = j27;
                            }
                        }
                        int i18 = this.f15708p;
                        if (i18 == 1835295092) {
                            this.f15717y = null;
                            this.f15712t = j27 + this.f15709q;
                            this.f15707o = 2;
                        } else if (i18 != 1836019574 && i18 != 1953653099 && i18 != 1835297121 && i18 != 1835626086 && i18 != 1937007212 && i18 != 1836019558 && i18 != 1953653094 && i18 != 1836475768 && i18 != 1701082227) {
                            if (i18 != 1751411826 && i18 != 1835296868 && i18 != 1836476516 && i18 != 1936286840 && i18 != 1937011556 && i18 != 1937011827 && i18 != 1668576371 && i18 != 1937011555 && i18 != 1937011578 && i18 != 1937013298 && i18 != 1937007471 && i18 != 1668232756 && i18 != 1937011571 && i18 != 1952867444 && i18 != 1952868452 && i18 != 1953196132 && i18 != 1953654136 && i18 != 1953658222 && i18 != 1886614376 && i18 != 1935763834 && i18 != 1935763823 && i18 != 1936027235 && i18 != 1970628964 && i18 != 1935828848 && i18 != 1936158820 && i18 != 1701606260 && i18 != 1835362404 && i18 != 1701671783) {
                                if (this.f15709q <= 2147483647L) {
                                    this.f15711s = null;
                                    this.f15707o = 1;
                                } else {
                                    throw C1303ua.b("Skipping atom with length > 2147483647 (unsupported).");
                                }
                            } else if (this.f15710r == 8) {
                                if (this.f15709q <= 2147483647L) {
                                    C0660fo c0660fo5 = new C0660fo((int) this.f15709q);
                                    System.arraycopy(c0660fo4.f12171a, 0, c0660fo5.f12171a, 0, 8);
                                    this.f15711s = c0660fo5;
                                    this.f15707o = 1;
                                } else {
                                    throw C1303ua.b("Leaf atom with length > 2147483647 (unsupported).");
                                }
                            } else {
                                throw C1303ua.b("Leaf atom defines extended atom size (unsupported).");
                            }
                        } else {
                            long j28 = (((B) g).f7257n + this.f15709q) - 8;
                            arrayDeque.push(new C0936m1(i18, j28));
                            if (this.f15709q == this.f15710r) {
                                g(j28);
                            } else {
                                b();
                            }
                        }
                    } else {
                        throw C1303ua.b("Atom size less than header length (unsupported).");
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        if ((this.f15696b & 32) == 0) {
            h6 = new Qq(h6, this.f15695a);
        }
        this.f15691D = h6;
        b();
        InterfaceC0455b0[] interfaceC0455b0Arr = new InterfaceC0455b0[2];
        this.f15692E = interfaceC0455b0Arr;
        int i6 = 0;
        InterfaceC0455b0[] interfaceC0455b0Arr2 = (InterfaceC0455b0[]) AbstractC1230sp.h(0, interfaceC0455b0Arr);
        this.f15692E = interfaceC0455b0Arr2;
        for (InterfaceC0455b0 interfaceC0455b0 : interfaceC0455b0Arr2) {
            interfaceC0455b0.c(f15687I);
        }
        List list = this.f15697c;
        this.f15693F = new InterfaceC0455b0[list.size()];
        int i7 = 100;
        while (i6 < this.f15693F.length) {
            int i8 = i7 + 1;
            InterfaceC0455b0 r5 = this.f15691D.r(i7, 3);
            r5.c((A0) list.get(i6));
            this.f15693F[i6] = r5;
            i6++;
            i7 = i8;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ List j() {
        return this.f15706n;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        Iu iu;
        Z d6 = GA.d(g, true, false);
        if (d6 != null) {
            iu = AbstractC1191ru.o(d6);
        } else {
            C1104pu c1104pu = AbstractC1191ru.f14031l;
            iu = Iu.f8795o;
        }
        this.f15706n = iu;
        if (d6 == null) {
            return true;
        }
        return false;
    }
}
