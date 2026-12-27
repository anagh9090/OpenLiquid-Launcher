package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* renamed from: com.google.android.gms.internal.ads.m3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0938m3 implements InterfaceC0982n3 {

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f13069m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f13070n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* renamed from: a, reason: collision with root package name */
    public final H f13071a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0455b0 f13072b;

    /* renamed from: c, reason: collision with root package name */
    public final C1243t1 f13073c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13074d;
    public final byte[] e;

    /* renamed from: f, reason: collision with root package name */
    public final C0660fo f13075f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final A0 f13076h;

    /* renamed from: i, reason: collision with root package name */
    public int f13077i;

    /* renamed from: j, reason: collision with root package name */
    public long f13078j;

    /* renamed from: k, reason: collision with root package name */
    public int f13079k;

    /* renamed from: l, reason: collision with root package name */
    public long f13080l;

    public C0938m3(H h6, InterfaceC0455b0 interfaceC0455b0, C1243t1 c1243t1) {
        this.f13071a = h6;
        this.f13072b = interfaceC0455b0;
        this.f13073c = c1243t1;
        int i6 = c1243t1.f14188l;
        int max = Math.max(1, i6 / 10);
        this.g = max;
        C0660fo c0660fo = new C0660fo((byte[]) c1243t1.f14191o);
        c0660fo.s();
        int s4 = c0660fo.s();
        this.f13074d = s4;
        int i7 = c1243t1.f14187k;
        int i8 = c1243t1.f14189m;
        int i9 = (((i8 - (i7 * 4)) * 8) / (c1243t1.f14190n * i7)) + 1;
        if (s4 == i9) {
            int i10 = AbstractC1230sp.f14158a;
            int i11 = ((max + s4) - 1) / s4;
            this.e = new byte[i11 * i8];
            this.f13075f = new C0660fo((s4 + s4) * i7 * i11);
            int i12 = ((i8 * i6) * 8) / s4;
            S s5 = new S();
            s5.b("audio/raw");
            s5.g = i12;
            s5.f10048h = i12;
            s5.f10053m = (max + max) * i7;
            s5.f10065y = i7;
            s5.f10066z = i6;
            s5.f10037A = 2;
            this.f13076h = new A0(s5);
            return;
        }
        throw C1303ua.a(null, "Expected frames per block: " + i9 + "; got: " + s4);
    }

    public final void a(int i6) {
        C1243t1 c1243t1 = this.f13073c;
        long w5 = this.f13078j + AbstractC1230sp.w(this.f13080l, 1000000L, c1243t1.f14188l, RoundingMode.FLOOR);
        int i7 = (i6 + i6) * c1243t1.f14187k;
        this.f13072b.e(w5, 1, i7, this.f13079k - i7, null);
        this.f13080l += i6;
        this.f13079k -= i7;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0982n3
    public final void b(long j6) {
        this.f13077i = 0;
        this.f13078j = j6;
        this.f13079k = 0;
        this.f13080l = 0L;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0982n3
    public final void e(int i6, long j6) {
        this.f13071a.t(new C1157r3(this.f13073c, this.f13074d, i6, j6));
        this.f13072b.c(this.f13076h);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0047 A[ADDED_TO_REGION, EDGE_INSN: B:49:0x0047->B:14:0x0047 BREAK  A[LOOP:0: B:5:0x0026->B:11:0x0041], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x003e -> B:3:0x0023). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.ads.InterfaceC0982n3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(com.google.android.gms.internal.ads.B r25, long r26) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0938m3.f(com.google.android.gms.internal.ads.B, long):boolean");
    }
}
