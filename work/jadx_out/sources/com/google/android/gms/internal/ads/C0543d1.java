package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.d1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0543d1 implements F {

    /* renamed from: e0, reason: collision with root package name */
    public static final byte[] f11683e0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] f0;

    /* renamed from: g0, reason: collision with root package name */
    public static final byte[] f11684g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final byte[] f11685h0;

    /* renamed from: i0, reason: collision with root package name */
    public static final UUID f11686i0;

    /* renamed from: j0, reason: collision with root package name */
    public static final Map f11687j0;

    /* renamed from: A, reason: collision with root package name */
    public boolean f11688A;

    /* renamed from: B, reason: collision with root package name */
    public long f11689B;

    /* renamed from: C, reason: collision with root package name */
    public long f11690C;

    /* renamed from: D, reason: collision with root package name */
    public long f11691D;

    /* renamed from: E, reason: collision with root package name */
    public E1.h f11692E;

    /* renamed from: F, reason: collision with root package name */
    public E1.h f11693F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f11694G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f11695H;

    /* renamed from: I, reason: collision with root package name */
    public int f11696I;

    /* renamed from: J, reason: collision with root package name */
    public long f11697J;

    /* renamed from: K, reason: collision with root package name */
    public long f11698K;

    /* renamed from: L, reason: collision with root package name */
    public int f11699L;

    /* renamed from: M, reason: collision with root package name */
    public int f11700M;

    /* renamed from: N, reason: collision with root package name */
    public int[] f11701N;

    /* renamed from: O, reason: collision with root package name */
    public int f11702O;

    /* renamed from: P, reason: collision with root package name */
    public int f11703P;

    /* renamed from: Q, reason: collision with root package name */
    public int f11704Q;

    /* renamed from: R, reason: collision with root package name */
    public int f11705R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f11706S;

    /* renamed from: T, reason: collision with root package name */
    public long f11707T;

    /* renamed from: U, reason: collision with root package name */
    public int f11708U;

    /* renamed from: V, reason: collision with root package name */
    public int f11709V;

    /* renamed from: W, reason: collision with root package name */
    public int f11710W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f11711X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f11712Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f11713Z;

    /* renamed from: a, reason: collision with root package name */
    public final C0456b1 f11714a;

    /* renamed from: a0, reason: collision with root package name */
    public int f11715a0;

    /* renamed from: b, reason: collision with root package name */
    public final C0586e1 f11716b;

    /* renamed from: b0, reason: collision with root package name */
    public byte f11717b0;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f11718c;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f11719c0;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11720d;

    /* renamed from: d0, reason: collision with root package name */
    public H f11721d0;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final W1 f11722f;
    public final C0660fo g;

    /* renamed from: h, reason: collision with root package name */
    public final C0660fo f11723h;

    /* renamed from: i, reason: collision with root package name */
    public final C0660fo f11724i;

    /* renamed from: j, reason: collision with root package name */
    public final C0660fo f11725j;

    /* renamed from: k, reason: collision with root package name */
    public final C0660fo f11726k;

    /* renamed from: l, reason: collision with root package name */
    public final C0660fo f11727l;

    /* renamed from: m, reason: collision with root package name */
    public final C0660fo f11728m;

    /* renamed from: n, reason: collision with root package name */
    public final C0660fo f11729n;

    /* renamed from: o, reason: collision with root package name */
    public final C0660fo f11730o;

    /* renamed from: p, reason: collision with root package name */
    public final C0660fo f11731p;

    /* renamed from: q, reason: collision with root package name */
    public ByteBuffer f11732q;

    /* renamed from: r, reason: collision with root package name */
    public long f11733r;

    /* renamed from: s, reason: collision with root package name */
    public long f11734s;

    /* renamed from: t, reason: collision with root package name */
    public long f11735t;

    /* renamed from: u, reason: collision with root package name */
    public long f11736u;

    /* renamed from: v, reason: collision with root package name */
    public long f11737v;

    /* renamed from: w, reason: collision with root package name */
    public C0499c1 f11738w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f11739x;

    /* renamed from: y, reason: collision with root package name */
    public int f11740y;

    /* renamed from: z, reason: collision with root package name */
    public long f11741z;

    static {
        int i6 = AbstractC1230sp.f14158a;
        f0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(AbstractC1498yt.f15670c);
        f11684g0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f11685h0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        f11686i0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        AbstractC1854a.r(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        AbstractC1854a.r(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        f11687j0 = Collections.unmodifiableMap(hashMap);
    }

    public C0543d1() {
        this(new C0456b1(), 2, W1.f10754h);
    }

    public static byte[] q(long j6, long j7, String str) {
        boolean z5;
        if (j6 != -9223372036854775807L) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        Locale locale = Locale.US;
        int i6 = (int) (j6 / 3600000000L);
        Integer valueOf = Integer.valueOf(i6);
        long j8 = j6 - (i6 * 3600000000L);
        int i7 = (int) (j8 / 60000000);
        Integer valueOf2 = Integer.valueOf(i7);
        long j9 = j8 - (i7 * 60000000);
        int i8 = (int) (j9 / 1000000);
        String format = String.format(locale, str, valueOf, valueOf2, Integer.valueOf(i8), Integer.valueOf((int) ((j9 - (i8 * 1000000)) / j7)));
        int i9 = AbstractC1230sp.f14158a;
        return format.getBytes(AbstractC1498yt.f15670c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x05d4, code lost:
    
        if (r0.B() == r2.getLeastSignificantBits()) goto L341;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:105:0x04be. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0a7b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x08ab  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x088b  */
    /* JADX WARN: Type inference failed for: r0v119 */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v113 */
    /* JADX WARN: Type inference failed for: r2v115 */
    /* JADX WARN: Type inference failed for: r2v173 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v95, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i6) {
        int i7;
        char c6;
        char c7;
        C0499c1 c0499c1;
        int i8;
        List list;
        int i9;
        String str;
        List singletonList;
        List list2;
        String str2;
        String str3;
        Pair pair;
        String str4;
        List singletonList2;
        int r5;
        int i10;
        S s4;
        int i11;
        int i12;
        float f6;
        PD pd;
        int i13;
        byte[] bArr;
        int i14;
        String str5;
        Gw a6;
        V m5;
        int i15;
        int i16;
        K.w(this.f11721d0);
        SparseArray sparseArray = this.f11718c;
        if (i6 != 160) {
            if (i6 != 174) {
                if (i6 != 19899) {
                    if (i6 != 25152) {
                        if (i6 != 28032) {
                            if (i6 != 357149030) {
                                if (i6 != 374648427) {
                                    if (i6 == 475249515) {
                                        if (!this.f11739x) {
                                            H h6 = this.f11721d0;
                                            E1.h hVar = this.f11692E;
                                            E1.h hVar2 = this.f11693F;
                                            if (this.f11734s != -1 && this.f11737v != -9223372036854775807L && hVar != null && (i15 = hVar.f1070k) != 0 && hVar2 != null && hVar2.f1070k == i15) {
                                                int[] iArr = new int[i15];
                                                long[] jArr = new long[i15];
                                                long[] jArr2 = new long[i15];
                                                long[] jArr3 = new long[i15];
                                                for (int i17 = 0; i17 < i15; i17++) {
                                                    jArr3[i17] = hVar.o(i17);
                                                    jArr[i17] = hVar2.o(i17) + this.f11734s;
                                                }
                                                int i18 = 0;
                                                while (true) {
                                                    i16 = i15 - 1;
                                                    if (i18 >= i16) {
                                                        break;
                                                    }
                                                    int i19 = i18 + 1;
                                                    iArr[i18] = (int) (jArr[i19] - jArr[i18]);
                                                    jArr2[i18] = jArr3[i19] - jArr3[i18];
                                                    i18 = i19;
                                                }
                                                iArr[i16] = (int) ((this.f11734s + this.f11733r) - jArr[i16]);
                                                long j6 = this.f11737v - jArr3[i16];
                                                jArr2[i16] = j6;
                                                if (j6 <= 0) {
                                                    AbstractC0821jb.x("Discarding last cue point with unexpected duration: " + j6);
                                                    iArr = Arrays.copyOf(iArr, i16);
                                                    jArr = Arrays.copyOf(jArr, i16);
                                                    jArr2 = Arrays.copyOf(jArr2, i16);
                                                    jArr3 = Arrays.copyOf(jArr3, i16);
                                                }
                                                m5 = new A(iArr, jArr, jArr2, jArr3);
                                            } else {
                                                m5 = new M(this.f11737v, 0L);
                                            }
                                            h6.t(m5);
                                            this.f11739x = true;
                                        }
                                        this.f11692E = null;
                                        this.f11693F = null;
                                        return;
                                    }
                                    return;
                                }
                                if (sparseArray.size() != 0) {
                                    this.f11721d0.q();
                                    return;
                                }
                                throw C1303ua.a(null, "No valid tracks were found");
                            }
                            if (this.f11735t == -9223372036854775807L) {
                                this.f11735t = 1000000L;
                            }
                            long j7 = this.f11736u;
                            if (j7 != -9223372036854775807L) {
                                this.f11737v = d(j7);
                                return;
                            }
                            return;
                        }
                        l(i6);
                        C0499c1 c0499c12 = this.f11738w;
                        if (c0499c12.f11574h && c0499c12.f11575i != null) {
                            throw C1303ua.a(null, "Combining encryption and compression is not supported");
                        }
                        return;
                    }
                    l(i6);
                    C0499c1 c0499c13 = this.f11738w;
                    if (c0499c13.f11574h) {
                        C0411a0 c0411a0 = c0499c13.f11576j;
                        if (c0411a0 != null) {
                            c0499c13.f11578l = new C0995nG(null, true, new ZF(AbstractC0598eD.f11996a, "video/webm", c0411a0.f11283b));
                            return;
                        }
                        throw C1303ua.a(null, "Encrypted Track found but ContentEncKeyID was not found");
                    }
                    return;
                }
                int i20 = this.f11740y;
                if (i20 != -1) {
                    long j8 = this.f11741z;
                    if (j8 != -1) {
                        if (i20 == 475249515) {
                            this.f11689B = j8;
                            return;
                        }
                        return;
                    }
                }
                throw C1303ua.a(null, "Mandatory element SeekID or SeekPosition not found");
            }
            C0499c1 c0499c14 = this.f11738w;
            K.w(c0499c14);
            String str6 = c0499c14.f11570b;
            if (str6 != null) {
                switch (str6.hashCode()) {
                    case -2095576542:
                        if (str6.equals("V_MPEG4/ISO/AP")) {
                            c6 = 6;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -2095575984:
                        if (str6.equals("V_MPEG4/ISO/SP")) {
                            c6 = 4;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1985379776:
                        if (str6.equals("A_MS/ACM")) {
                            c6 = 23;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1784763192:
                        if (str6.equals("A_TRUEHD")) {
                            c6 = 18;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1730367663:
                        if (str6.equals("A_VORBIS")) {
                            c6 = '\f';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1482641358:
                        if (str6.equals("A_MPEG/L2")) {
                            c6 = 14;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1482641357:
                        if (str6.equals("A_MPEG/L3")) {
                            c6 = 15;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1373388978:
                        if (str6.equals("V_MS/VFW/FOURCC")) {
                            c6 = '\t';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -933872740:
                        if (str6.equals("S_DVBSUB")) {
                            c6 = ' ';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -538363189:
                        if (str6.equals("V_MPEG4/ISO/ASP")) {
                            c6 = 5;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -538363109:
                        if (str6.equals("V_MPEG4/ISO/AVC")) {
                            c6 = 7;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -425012669:
                        if (str6.equals("S_VOBSUB")) {
                            c6 = 30;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -356037306:
                        if (str6.equals("A_DTS/LOSSLESS")) {
                            c6 = 21;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 62923557:
                        if (str6.equals("A_AAC")) {
                            c6 = '\r';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 62923603:
                        if (str6.equals("A_AC3")) {
                            c6 = 16;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 62927045:
                        if (str6.equals("A_DTS")) {
                            c6 = 19;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 82318131:
                        if (str6.equals("V_AV1")) {
                            c6 = 2;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 82338133:
                        if (str6.equals("V_VP8")) {
                            c6 = 0;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 82338134:
                        if (str6.equals("V_VP9")) {
                            c6 = 1;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 99146302:
                        if (str6.equals("S_HDMV/PGS")) {
                            c6 = 31;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 444813526:
                        if (str6.equals("V_THEORA")) {
                            c6 = '\n';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 542569478:
                        if (str6.equals("A_DTS/EXPRESS")) {
                            c6 = 20;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 635596514:
                        if (str6.equals("A_PCM/FLOAT/IEEE")) {
                            c6 = 26;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 725948237:
                        if (str6.equals("A_PCM/INT/BIG")) {
                            c6 = 25;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 725957860:
                        if (str6.equals("A_PCM/INT/LIT")) {
                            c6 = 24;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 738597099:
                        if (str6.equals("S_TEXT/ASS")) {
                            c6 = 28;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 855502857:
                        if (str6.equals("V_MPEGH/ISO/HEVC")) {
                            c6 = '\b';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1045209816:
                        if (str6.equals("S_TEXT/WEBVTT")) {
                            c6 = 29;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1422270023:
                        if (str6.equals("S_TEXT/UTF8")) {
                            c6 = 27;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1809237540:
                        if (str6.equals("V_MPEG2")) {
                            c6 = 3;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1950749482:
                        if (str6.equals("A_EAC3")) {
                            c6 = 17;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1950789798:
                        if (str6.equals("A_FLAC")) {
                            c6 = 22;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1951062397:
                        if (str6.equals("A_OPUS")) {
                            c6 = 11;
                            break;
                        }
                        c6 = 65535;
                        break;
                    default:
                        c6 = 65535;
                        break;
                }
                switch (c6) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case '\b':
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case C0898l7.zzm /* 21 */:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case ' ':
                        H h7 = this.f11721d0;
                        int i21 = c0499c14.f11571c;
                        String str7 = c0499c14.f11570b;
                        switch (str7.hashCode()) {
                            case -2095576542:
                                if (str7.equals("V_MPEG4/ISO/AP")) {
                                    c7 = 6;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -2095575984:
                                if (str7.equals("V_MPEG4/ISO/SP")) {
                                    c7 = 4;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -1985379776:
                                if (str7.equals("A_MS/ACM")) {
                                    c7 = 23;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -1784763192:
                                if (str7.equals("A_TRUEHD")) {
                                    c7 = 18;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -1730367663:
                                if (str7.equals("A_VORBIS")) {
                                    c7 = 11;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -1482641358:
                                if (str7.equals("A_MPEG/L2")) {
                                    c7 = 14;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -1482641357:
                                if (str7.equals("A_MPEG/L3")) {
                                    c7 = 15;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -1373388978:
                                if (str7.equals("V_MS/VFW/FOURCC")) {
                                    c7 = '\t';
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -933872740:
                                if (str7.equals("S_DVBSUB")) {
                                    c7 = ' ';
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -538363189:
                                if (str7.equals("V_MPEG4/ISO/ASP")) {
                                    c7 = 5;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -538363109:
                                if (str7.equals("V_MPEG4/ISO/AVC")) {
                                    c7 = 7;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -425012669:
                                if (str7.equals("S_VOBSUB")) {
                                    c7 = 30;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case -356037306:
                                if (str7.equals("A_DTS/LOSSLESS")) {
                                    c7 = 21;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 62923557:
                                if (str7.equals("A_AAC")) {
                                    c7 = '\r';
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 62923603:
                                if (str7.equals("A_AC3")) {
                                    c7 = 16;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 62927045:
                                if (str7.equals("A_DTS")) {
                                    c7 = 19;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 82318131:
                                if (str7.equals("V_AV1")) {
                                    c7 = 2;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 82338133:
                                if (str7.equals("V_VP8")) {
                                    c7 = 0;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 82338134:
                                if (str7.equals("V_VP9")) {
                                    c7 = 1;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 99146302:
                                if (str7.equals("S_HDMV/PGS")) {
                                    c7 = 31;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 444813526:
                                if (str7.equals("V_THEORA")) {
                                    c7 = '\n';
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 542569478:
                                if (str7.equals("A_DTS/EXPRESS")) {
                                    c7 = 20;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 635596514:
                                if (str7.equals("A_PCM/FLOAT/IEEE")) {
                                    c7 = 26;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 725948237:
                                if (str7.equals("A_PCM/INT/BIG")) {
                                    c7 = 25;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 725957860:
                                if (str7.equals("A_PCM/INT/LIT")) {
                                    c7 = 24;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 738597099:
                                if (str7.equals("S_TEXT/ASS")) {
                                    c7 = 28;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 855502857:
                                if (str7.equals("V_MPEGH/ISO/HEVC")) {
                                    c7 = '\b';
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 1045209816:
                                if (str7.equals("S_TEXT/WEBVTT")) {
                                    c7 = 29;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 1422270023:
                                if (str7.equals("S_TEXT/UTF8")) {
                                    c7 = 27;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 1809237540:
                                if (str7.equals("V_MPEG2")) {
                                    c7 = 3;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 1950749482:
                                if (str7.equals("A_EAC3")) {
                                    c7 = 17;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 1950789798:
                                if (str7.equals("A_FLAC")) {
                                    c7 = 22;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 1951062397:
                                if (str7.equals("A_OPUS")) {
                                    c7 = '\f';
                                    break;
                                }
                                c7 = 65535;
                                break;
                            default:
                                c7 = 65535;
                                break;
                        }
                        String str8 = "audio/raw";
                        switch (c7) {
                            case 0:
                                c0499c1 = c0499c14;
                                str8 = "video/x-vnd.on2.vp8";
                                i8 = -1;
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null && (a6 = Gw.a(new C0660fo(c0499c1.f11557O))) != null) {
                                    str = a6.f8498l;
                                    str8 = "video/dolby-vision";
                                }
                                boolean z5 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                    i10 = 0;
                                } else {
                                    i10 = 2;
                                }
                                int i22 = (z5 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                    s4.f10065y = c0499c1.f11558P;
                                    s4.f10066z = c0499c1.f11560R;
                                    s4.f10037A = i9;
                                    i11 = 1;
                                } else if (AbstractC0734ha.g(str8)) {
                                    if (c0499c1.f11584r == 0) {
                                        int i23 = c0499c1.f11582p;
                                        i12 = -1;
                                        if (i23 == -1) {
                                            i23 = c0499c1.f11579m;
                                        }
                                        c0499c1.f11582p = i23;
                                        int i24 = c0499c1.f11583q;
                                        if (i24 == -1) {
                                            i24 = c0499c1.f11580n;
                                        }
                                        c0499c1.f11583q = i24;
                                    } else {
                                        i12 = -1;
                                    }
                                    if (c0499c1.f11582p != i12 && (i14 = c0499c1.f11583q) != i12) {
                                        f6 = (c0499c1.f11580n * r3) / (c0499c1.f11579m * i14);
                                    } else {
                                        f6 = -1.0f;
                                    }
                                    if (c0499c1.f11591y) {
                                        if (c0499c1.f11547E == -1.0f || c0499c1.f11548F == -1.0f || c0499c1.f11549G == -1.0f || c0499c1.f11550H == -1.0f || c0499c1.f11551I == -1.0f || c0499c1.f11552J == -1.0f || c0499c1.f11553K == -1.0f || c0499c1.f11554L == -1.0f || c0499c1.f11555M == -1.0f || c0499c1.f11556N == -1.0f) {
                                            bArr = null;
                                        } else {
                                            byte[] bArr2 = new byte[25];
                                            ByteBuffer order = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
                                            order.put((byte) 0);
                                            order.putShort((short) ((c0499c1.f11547E * 50000.0f) + 0.5f));
                                            order.putShort((short) ((c0499c1.f11548F * 50000.0f) + 0.5f));
                                            order.putShort((short) ((c0499c1.f11549G * 50000.0f) + 0.5f));
                                            order.putShort((short) ((c0499c1.f11550H * 50000.0f) + 0.5f));
                                            order.putShort((short) ((c0499c1.f11551I * 50000.0f) + 0.5f));
                                            order.putShort((short) ((c0499c1.f11552J * 50000.0f) + 0.5f));
                                            order.putShort((short) ((c0499c1.f11553K * 50000.0f) + 0.5f));
                                            order.putShort((short) ((c0499c1.f11554L * 50000.0f) + 0.5f));
                                            order.putShort((short) (c0499c1.f11555M + 0.5f));
                                            order.putShort((short) (c0499c1.f11556N + 0.5f));
                                            order.putShort((short) c0499c1.f11545C);
                                            order.putShort((short) c0499c1.f11546D);
                                            bArr = bArr2;
                                        }
                                        int i25 = c0499c1.f11592z;
                                        int i26 = c0499c1.f11544B;
                                        int i27 = c0499c1.f11543A;
                                        int i28 = c0499c1.f11581o;
                                        pd = new PD(bArr, i25, i26, i27, i28, i28);
                                    } else {
                                        pd = null;
                                    }
                                    String str9 = c0499c1.f11569a;
                                    if (str9 != null) {
                                        Map map = f11687j0;
                                        if (map.containsKey(str9)) {
                                            i12 = ((Integer) map.get(c0499c1.f11569a)).intValue();
                                        }
                                    }
                                    if (c0499c1.f11585s == 0 && Float.compare(c0499c1.f11586t, 0.0f) == 0 && Float.compare(c0499c1.f11587u, 0.0f) == 0) {
                                        if (Float.compare(c0499c1.f11588v, 0.0f) == 0) {
                                            i13 = 0;
                                        } else if (Float.compare(c0499c1.f11588v, 90.0f) == 0) {
                                            i13 = 90;
                                        } else if (Float.compare(c0499c1.f11588v, -180.0f) == 0 || Float.compare(c0499c1.f11588v, 180.0f) == 0) {
                                            i13 = 180;
                                        } else if (Float.compare(c0499c1.f11588v, -90.0f) == 0) {
                                            i13 = 270;
                                        }
                                        s4.f10057q = c0499c1.f11579m;
                                        s4.f10058r = c0499c1.f11580n;
                                        s4.f10061u = f6;
                                        s4.f10060t = i13;
                                        s4.f10062v = c0499c1.f11589w;
                                        s4.f10063w = c0499c1.f11590x;
                                        s4.f10064x = pd;
                                        i11 = 2;
                                    }
                                    i13 = i12;
                                    s4.f10057q = c0499c1.f11579m;
                                    s4.f10058r = c0499c1.f11580n;
                                    s4.f10061u = f6;
                                    s4.f10060t = i13;
                                    s4.f10062v = c0499c1.f11589w;
                                    s4.f10063w = c0499c1.f11590x;
                                    s4.f10064x = pd;
                                    i11 = 2;
                                } else if ("application/x-subrip".equals(str8) || "text/x-ssa".equals(str8) || "text/vtt".equals(str8) || "application/vobsub".equals(str8) || "application/pgs".equals(str8) || "application/dvbsubs".equals(str8)) {
                                    i11 = 3;
                                } else {
                                    throw C1303ua.a(null, "Unexpected MIME type.");
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null && !f11687j0.containsKey(str5)) {
                                    s4.f10044b = c0499c1.f11569a;
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i22;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a02 = new A0(s4);
                                InterfaceC0455b0 r6 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r6;
                                r6.c(a02);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 1:
                                c0499c1 = c0499c14;
                                str8 = "video/x-vnd.on2.vp9";
                                i8 = -1;
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                    str = a6.f8498l;
                                    str8 = "video/dolby-vision";
                                    break;
                                }
                                boolean z52 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i222 = (z52 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                    s4.f10044b = c0499c1.f11569a;
                                    break;
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a022 = new A0(s4);
                                InterfaceC0455b0 r62 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r62;
                                r62.c(a022);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 2:
                                c0499c1 = c0499c14;
                                str8 = "video/av01";
                                i8 = -1;
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z522 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i2222 = (z522 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i2222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a0222 = new A0(s4);
                                InterfaceC0455b0 r622 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r622;
                                r622.c(a0222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 3:
                                c0499c1 = c0499c14;
                                str8 = "video/mpeg2";
                                i8 = -1;
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z5222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i22222 = (z5222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i22222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a02222 = new A0(s4);
                                InterfaceC0455b0 r6222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r6222;
                                r6222.c(a02222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 4:
                            case 5:
                            case 6:
                                c0499c1 = c0499c14;
                                byte[] bArr3 = c0499c1.f11577k;
                                if (bArr3 == null) {
                                    singletonList = null;
                                } else {
                                    singletonList = Collections.singletonList(bArr3);
                                }
                                str8 = "video/mp4v-es";
                                list = singletonList;
                                i8 = -1;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z52222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i222222 = (z52222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a022222 = new A0(s4);
                                InterfaceC0455b0 r62222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r62222;
                                r62222.c(a022222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 7:
                                c0499c1 = c0499c14;
                                C1285u a7 = C1285u.a(new C0660fo(c0499c1.a(c0499c1.f11570b)));
                                c0499c1.f11568Z = a7.f14378b;
                                list2 = a7.f14377a;
                                str2 = a7.f14385k;
                                str3 = "video/avc";
                                String str10 = str3;
                                list = list2;
                                str8 = str10;
                                str = str2;
                                i8 = -1;
                                i9 = -1;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z522222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i2222222 = (z522222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i2222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a0222222 = new A0(s4);
                                InterfaceC0455b0 r622222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r622222;
                                r622222.c(a0222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case '\b':
                                c0499c1 = c0499c14;
                                Q a8 = Q.a(new C0660fo(c0499c1.a(c0499c1.f11570b)));
                                c0499c1.f11568Z = a8.f9802b;
                                list2 = a8.f9801a;
                                str2 = a8.f9807i;
                                str3 = "video/hevc";
                                String str102 = str3;
                                list = list2;
                                str8 = str102;
                                str = str2;
                                i8 = -1;
                                i9 = -1;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z5222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i22222222 = (z5222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i22222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a02222222 = new A0(s4);
                                InterfaceC0455b0 r6222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r6222222;
                                r6222222.c(a02222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case '\t':
                                c0499c1 = c0499c14;
                                C0660fo c0660fo = new C0660fo(c0499c1.a(c0499c1.f11570b));
                                ?? r22 = 16;
                                try {
                                    c0660fo.j(16);
                                    long A5 = c0660fo.A();
                                    try {
                                        if (A5 == 1482049860) {
                                            pair = new Pair("video/divx", null);
                                        } else if (A5 == 859189832) {
                                            pair = new Pair("video/3gpp", null);
                                        } else {
                                            if (A5 == 826496599) {
                                                int i29 = c0660fo.f12172b + 20;
                                                byte[] bArr4 = c0660fo.f12171a;
                                                while (true) {
                                                    int length = bArr4.length;
                                                    if (i29 < length - 4) {
                                                        int i30 = i29 + 1;
                                                        if (bArr4[i29] == 0 && bArr4[i30] == 0 && bArr4[i29 + 2] == 1) {
                                                            if (bArr4[i29 + 3] == 15) {
                                                                pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr4, i29, length)));
                                                                str4 = null;
                                                            }
                                                        }
                                                        i29 = i30;
                                                    } else {
                                                        try {
                                                            throw C1303ua.a(null, "Failed to find FourCC VC1 initialization data");
                                                        } catch (ArrayIndexOutOfBoundsException unused) {
                                                            r22 = 0;
                                                            throw C1303ua.a(r22, "Error parsing FourCC private data");
                                                        }
                                                    }
                                                }
                                            } else {
                                                AbstractC0821jb.x("Unknown FourCC. Setting mimeType to video/x-unknown");
                                                str4 = null;
                                                pair = new Pair("video/x-unknown", null);
                                            }
                                            str8 = (String) pair.first;
                                            str = str4;
                                            list = (List) pair.second;
                                            i8 = -1;
                                            i9 = -1;
                                            if (c0499c1.f11557O != null) {
                                            }
                                            boolean z52222222 = c0499c1.f11565W;
                                            if (true != c0499c1.f11564V) {
                                            }
                                            int i222222222 = (z52222222 ? 1 : 0) | i10;
                                            s4 = new S();
                                            if ("audio".equals(AbstractC0734ha.h(str8))) {
                                            }
                                            str5 = c0499c1.f11569a;
                                            if (str5 != null) {
                                            }
                                            s4.a(i21);
                                            s4.b(str8);
                                            s4.f10053m = i8;
                                            s4.f10046d = c0499c1.f11566X;
                                            s4.e = i222222222;
                                            s4.f10054n = list;
                                            s4.f10049i = str;
                                            s4.f10055o = c0499c1.f11578l;
                                            A0 a022222222 = new A0(s4);
                                            InterfaceC0455b0 r62222222 = h7.r(c0499c1.f11571c, i11);
                                            c0499c1.f11567Y = r62222222;
                                            r62222222.c(a022222222);
                                            sparseArray.put(c0499c1.f11571c, c0499c1);
                                            break;
                                        }
                                        str4 = null;
                                        r22 = 0;
                                        str8 = (String) pair.first;
                                        str = str4;
                                        list = (List) pair.second;
                                        i8 = -1;
                                        i9 = -1;
                                        if (c0499c1.f11557O != null) {
                                        }
                                        boolean z522222222 = c0499c1.f11565W;
                                        if (true != c0499c1.f11564V) {
                                        }
                                        int i2222222222 = (z522222222 ? 1 : 0) | i10;
                                        s4 = new S();
                                        if ("audio".equals(AbstractC0734ha.h(str8))) {
                                        }
                                        str5 = c0499c1.f11569a;
                                        if (str5 != null) {
                                        }
                                        s4.a(i21);
                                        s4.b(str8);
                                        s4.f10053m = i8;
                                        s4.f10046d = c0499c1.f11566X;
                                        s4.e = i2222222222;
                                        s4.f10054n = list;
                                        s4.f10049i = str;
                                        s4.f10055o = c0499c1.f11578l;
                                        A0 a0222222222 = new A0(s4);
                                        InterfaceC0455b0 r622222222 = h7.r(c0499c1.f11571c, i11);
                                        c0499c1.f11567Y = r622222222;
                                        r622222222.c(a0222222222);
                                        sparseArray.put(c0499c1.f11571c, c0499c1);
                                    } catch (ArrayIndexOutOfBoundsException unused2) {
                                    }
                                } catch (ArrayIndexOutOfBoundsException unused3) {
                                    r22 = 0;
                                }
                                break;
                            case '\n':
                                c0499c1 = c0499c14;
                                str8 = "video/x-unknown";
                                i8 = -1;
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z5222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i22222222222 = (z5222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i22222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a02222222222 = new A0(s4);
                                InterfaceC0455b0 r6222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r6222222222;
                                r6222222222.c(a02222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 11:
                                c0499c1 = c0499c14;
                                byte[] a9 = c0499c1.a(str7);
                                try {
                                } catch (ArrayIndexOutOfBoundsException unused4) {
                                    a9 = 0;
                                }
                                try {
                                    if (a9[0] == 2) {
                                        int i31 = 0;
                                        int i32 = 1;
                                        while (true) {
                                            int i33 = a9[i32];
                                            i32++;
                                            int i34 = i33 & 255;
                                            if (i34 == 255) {
                                                i31 += 255;
                                            } else {
                                                int i35 = i31 + i34;
                                                int i36 = 0;
                                                while (true) {
                                                    int i37 = a9[i32];
                                                    i32++;
                                                    int i38 = i37 & 255;
                                                    if (i38 == 255) {
                                                        i36 += 255;
                                                    } else {
                                                        int i39 = i36 + i38;
                                                        if (a9[i32] == 1) {
                                                            byte[] bArr5 = new byte[i35];
                                                            System.arraycopy(a9, i32, bArr5, 0, i35);
                                                            int i40 = i32 + i35;
                                                            if (a9[i40] == 3) {
                                                                int i41 = i40 + i39;
                                                                if (a9[i41] == 5) {
                                                                    int length2 = a9.length - i41;
                                                                    byte[] bArr6 = new byte[length2];
                                                                    System.arraycopy(a9, i41, bArr6, 0, length2);
                                                                    ArrayList arrayList = new ArrayList(2);
                                                                    arrayList.add(bArr5);
                                                                    arrayList.add(bArr6);
                                                                    str8 = "audio/vorbis";
                                                                    i9 = -1;
                                                                    str = null;
                                                                    list = arrayList;
                                                                    i8 = 8192;
                                                                    if (c0499c1.f11557O != null) {
                                                                    }
                                                                    boolean z52222222222 = c0499c1.f11565W;
                                                                    if (true != c0499c1.f11564V) {
                                                                    }
                                                                    int i222222222222 = (z52222222222 ? 1 : 0) | i10;
                                                                    s4 = new S();
                                                                    if ("audio".equals(AbstractC0734ha.h(str8))) {
                                                                    }
                                                                    str5 = c0499c1.f11569a;
                                                                    if (str5 != null) {
                                                                    }
                                                                    s4.a(i21);
                                                                    s4.b(str8);
                                                                    s4.f10053m = i8;
                                                                    s4.f10046d = c0499c1.f11566X;
                                                                    s4.e = i222222222222;
                                                                    s4.f10054n = list;
                                                                    s4.f10049i = str;
                                                                    s4.f10055o = c0499c1.f11578l;
                                                                    A0 a022222222222 = new A0(s4);
                                                                    InterfaceC0455b0 r62222222222 = h7.r(c0499c1.f11571c, i11);
                                                                    c0499c1.f11567Y = r62222222222;
                                                                    r62222222222.c(a022222222222);
                                                                    sparseArray.put(c0499c1.f11571c, c0499c1);
                                                                    break;
                                                                } else {
                                                                    throw C1303ua.a(null, "Error parsing vorbis codec private");
                                                                }
                                                            } else {
                                                                throw C1303ua.a(null, "Error parsing vorbis codec private");
                                                            }
                                                        } else {
                                                            throw C1303ua.a(null, "Error parsing vorbis codec private");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        throw C1303ua.a(null, "Error parsing vorbis codec private");
                                    }
                                } catch (ArrayIndexOutOfBoundsException unused5) {
                                    throw C1303ua.a(a9, "Error parsing vorbis codec private");
                                }
                                break;
                            case '\f':
                                c0499c1 = c0499c14;
                                ArrayList arrayList2 = new ArrayList(3);
                                arrayList2.add(c0499c1.a(c0499c1.f11570b));
                                ByteBuffer allocate = ByteBuffer.allocate(8);
                                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                arrayList2.add(allocate.order(byteOrder).putLong(c0499c1.f11561S).array());
                                arrayList2.add(ByteBuffer.allocate(8).order(byteOrder).putLong(c0499c1.f11562T).array());
                                str8 = "audio/opus";
                                i9 = -1;
                                str = null;
                                list = arrayList2;
                                i8 = 5760;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z522222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i2222222222222 = (z522222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i2222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a0222222222222 = new A0(s4);
                                InterfaceC0455b0 r622222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r622222222222;
                                r622222222222.c(a0222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case '\r':
                                c0499c1 = c0499c14;
                                List singletonList3 = Collections.singletonList(c0499c1.a(str7));
                                byte[] bArr7 = c0499c1.f11577k;
                                C1241t g = AbstractC0821jb.g(new C0542d0(bArr7.length, bArr7), false);
                                c0499c1.f11560R = g.f14181b;
                                c0499c1.f11558P = g.f14182c;
                                str = g.f14180a;
                                str8 = "audio/mp4a-latm";
                                i9 = -1;
                                list = singletonList3;
                                i8 = -1;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z5222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i22222222222222 = (z5222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i22222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a02222222222222 = new A0(s4);
                                InterfaceC0455b0 r6222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r6222222222222;
                                r6222222222222.c(a02222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 14:
                                c0499c1 = c0499c14;
                                i8 = 4096;
                                str8 = "audio/mpeg-L2";
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z52222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i222222222222222 = (z52222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a022222222222222 = new A0(s4);
                                InterfaceC0455b0 r62222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r62222222222222;
                                r62222222222222.c(a022222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 15:
                                c0499c1 = c0499c14;
                                i8 = 4096;
                                str8 = "audio/mpeg";
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z522222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i2222222222222222 = (z522222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i2222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a0222222222222222 = new A0(s4);
                                InterfaceC0455b0 r622222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r622222222222222;
                                r622222222222222.c(a0222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 16:
                                c0499c1 = c0499c14;
                                str8 = "audio/ac3";
                                i8 = -1;
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z5222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i22222222222222222 = (z5222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i22222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a02222222222222222 = new A0(s4);
                                InterfaceC0455b0 r6222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r6222222222222222;
                                r6222222222222222.c(a02222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 17:
                                c0499c1 = c0499c14;
                                str8 = "audio/eac3";
                                i8 = -1;
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z52222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i222222222222222222 = (z52222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i222222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a022222222222222222 = new A0(s4);
                                InterfaceC0455b0 r62222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r62222222222222222;
                                r62222222222222222.c(a022222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 18:
                                c0499c1 = c0499c14;
                                c0499c1.f11563U = new C0498c0();
                                str8 = "audio/true-hd";
                                i8 = -1;
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z522222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i2222222222222222222 = (z522222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i2222222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a0222222222222222222 = new A0(s4);
                                InterfaceC0455b0 r622222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r622222222222222222;
                                r622222222222222222.c(a0222222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 19:
                            case 20:
                                c0499c1 = c0499c14;
                                str8 = "audio/vnd.dts";
                                i8 = -1;
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z5222222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i22222222222222222222 = (z5222222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i22222222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a02222222222222222222 = new A0(s4);
                                InterfaceC0455b0 r6222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r6222222222222222222;
                                r6222222222222222222.c(a02222222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case C0898l7.zzm /* 21 */:
                                c0499c1 = c0499c14;
                                str8 = "audio/vnd.dts.hd";
                                i8 = -1;
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z52222222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i222222222222222222222 = (z52222222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i222222222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a022222222222222222222 = new A0(s4);
                                InterfaceC0455b0 r62222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r62222222222222222222;
                                r62222222222222222222.c(a022222222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 22:
                                c0499c1 = c0499c14;
                                singletonList2 = Collections.singletonList(c0499c1.a(str7));
                                str8 = "audio/flac";
                                list = singletonList2;
                                i8 = -1;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z522222222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i2222222222222222222222 = (z522222222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i2222222222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a0222222222222222222222 = new A0(s4);
                                InterfaceC0455b0 r622222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r622222222222222222222;
                                r622222222222222222222.c(a0222222222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 23:
                                c0499c1 = c0499c14;
                                C0660fo c0660fo2 = new C0660fo(c0499c1.a(c0499c1.f11570b));
                                try {
                                    int s5 = c0660fo2.s();
                                    if (s5 != 1) {
                                        if (s5 == 65534) {
                                            c0660fo2.i(24);
                                            long B5 = c0660fo2.B();
                                            UUID uuid = f11686i0;
                                            if (B5 == uuid.getMostSignificantBits()) {
                                                break;
                                            }
                                        }
                                        AbstractC0821jb.x("Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                        str8 = "audio/x-unknown";
                                        i8 = -1;
                                        list = null;
                                        i9 = -1;
                                        str = null;
                                        if (c0499c1.f11557O != null) {
                                        }
                                        boolean z5222222222222222222222 = c0499c1.f11565W;
                                        if (true != c0499c1.f11564V) {
                                        }
                                        int i22222222222222222222222 = (z5222222222222222222222 ? 1 : 0) | i10;
                                        s4 = new S();
                                        if ("audio".equals(AbstractC0734ha.h(str8))) {
                                        }
                                        str5 = c0499c1.f11569a;
                                        if (str5 != null) {
                                        }
                                        s4.a(i21);
                                        s4.b(str8);
                                        s4.f10053m = i8;
                                        s4.f10046d = c0499c1.f11566X;
                                        s4.e = i22222222222222222222222;
                                        s4.f10054n = list;
                                        s4.f10049i = str;
                                        s4.f10055o = c0499c1.f11578l;
                                        A0 a02222222222222222222222 = new A0(s4);
                                        InterfaceC0455b0 r6222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                        c0499c1.f11567Y = r6222222222222222222222;
                                        r6222222222222222222222.c(a02222222222222222222222);
                                        sparseArray.put(c0499c1.f11571c, c0499c1);
                                        break;
                                    }
                                    r5 = AbstractC1230sp.r(c0499c1.f11559Q);
                                    if (r5 == 0) {
                                        AbstractC0821jb.x("Unsupported PCM bit depth: " + c0499c1.f11559Q + ". Setting mimeType to audio/x-unknown");
                                        str8 = "audio/x-unknown";
                                        i8 = -1;
                                        list = null;
                                        i9 = -1;
                                        str = null;
                                        if (c0499c1.f11557O != null) {
                                        }
                                        boolean z52222222222222222222222 = c0499c1.f11565W;
                                        if (true != c0499c1.f11564V) {
                                        }
                                        int i222222222222222222222222 = (z52222222222222222222222 ? 1 : 0) | i10;
                                        s4 = new S();
                                        if ("audio".equals(AbstractC0734ha.h(str8))) {
                                        }
                                        str5 = c0499c1.f11569a;
                                        if (str5 != null) {
                                        }
                                        s4.a(i21);
                                        s4.b(str8);
                                        s4.f10053m = i8;
                                        s4.f10046d = c0499c1.f11566X;
                                        s4.e = i222222222222222222222222;
                                        s4.f10054n = list;
                                        s4.f10049i = str;
                                        s4.f10055o = c0499c1.f11578l;
                                        A0 a022222222222222222222222 = new A0(s4);
                                        InterfaceC0455b0 r62222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                        c0499c1.f11567Y = r62222222222222222222222;
                                        r62222222222222222222222.c(a022222222222222222222222);
                                        sparseArray.put(c0499c1.f11571c, c0499c1);
                                    }
                                    i9 = r5;
                                    i8 = -1;
                                    list = null;
                                    str = null;
                                    if (c0499c1.f11557O != null) {
                                    }
                                    boolean z522222222222222222222222 = c0499c1.f11565W;
                                    if (true != c0499c1.f11564V) {
                                    }
                                    int i2222222222222222222222222 = (z522222222222222222222222 ? 1 : 0) | i10;
                                    s4 = new S();
                                    if ("audio".equals(AbstractC0734ha.h(str8))) {
                                    }
                                    str5 = c0499c1.f11569a;
                                    if (str5 != null) {
                                    }
                                    s4.a(i21);
                                    s4.b(str8);
                                    s4.f10053m = i8;
                                    s4.f10046d = c0499c1.f11566X;
                                    s4.e = i2222222222222222222222222;
                                    s4.f10054n = list;
                                    s4.f10049i = str;
                                    s4.f10055o = c0499c1.f11578l;
                                    A0 a0222222222222222222222222 = new A0(s4);
                                    InterfaceC0455b0 r622222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                    c0499c1.f11567Y = r622222222222222222222222;
                                    r622222222222222222222222.c(a0222222222222222222222222);
                                    sparseArray.put(c0499c1.f11571c, c0499c1);
                                } catch (ArrayIndexOutOfBoundsException unused6) {
                                    throw C1303ua.a(null, "Error parsing MS/ACM codec private");
                                }
                                break;
                            case 24:
                                c0499c1 = c0499c14;
                                r5 = AbstractC1230sp.r(c0499c1.f11559Q);
                                if (r5 == 0) {
                                    AbstractC0821jb.x("Unsupported little endian PCM bit depth: " + c0499c1.f11559Q + ". Setting mimeType to audio/x-unknown");
                                    str8 = "audio/x-unknown";
                                    i8 = -1;
                                    list = null;
                                    i9 = -1;
                                    str = null;
                                    if (c0499c1.f11557O != null) {
                                    }
                                    boolean z5222222222222222222222222 = c0499c1.f11565W;
                                    if (true != c0499c1.f11564V) {
                                    }
                                    int i22222222222222222222222222 = (z5222222222222222222222222 ? 1 : 0) | i10;
                                    s4 = new S();
                                    if ("audio".equals(AbstractC0734ha.h(str8))) {
                                    }
                                    str5 = c0499c1.f11569a;
                                    if (str5 != null) {
                                    }
                                    s4.a(i21);
                                    s4.b(str8);
                                    s4.f10053m = i8;
                                    s4.f10046d = c0499c1.f11566X;
                                    s4.e = i22222222222222222222222222;
                                    s4.f10054n = list;
                                    s4.f10049i = str;
                                    s4.f10055o = c0499c1.f11578l;
                                    A0 a02222222222222222222222222 = new A0(s4);
                                    InterfaceC0455b0 r6222222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                    c0499c1.f11567Y = r6222222222222222222222222;
                                    r6222222222222222222222222.c(a02222222222222222222222222);
                                    sparseArray.put(c0499c1.f11571c, c0499c1);
                                    break;
                                }
                                i9 = r5;
                                i8 = -1;
                                list = null;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z52222222222222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i222222222222222222222222222 = (z52222222222222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i222222222222222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a022222222222222222222222222 = new A0(s4);
                                InterfaceC0455b0 r62222222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r62222222222222222222222222;
                                r62222222222222222222222222.c(a022222222222222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 25:
                                c0499c1 = c0499c14;
                                int i42 = c0499c1.f11559Q;
                                if (i42 == 8) {
                                    i8 = -1;
                                    list = null;
                                    i9 = 3;
                                } else if (i42 == 16) {
                                    i8 = -1;
                                    list = null;
                                    i9 = 268435456;
                                } else if (i42 == 24) {
                                    i8 = -1;
                                    list = null;
                                    i9 = 1342177280;
                                } else if (i42 == 32) {
                                    i8 = -1;
                                    list = null;
                                    i9 = 1610612736;
                                } else {
                                    AbstractC0821jb.x("Unsupported big endian PCM bit depth: " + i42 + ". Setting mimeType to audio/x-unknown");
                                    str8 = "audio/x-unknown";
                                    i8 = -1;
                                    list = null;
                                    i9 = -1;
                                }
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z522222222222222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i2222222222222222222222222222 = (z522222222222222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i2222222222222222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a0222222222222222222222222222 = new A0(s4);
                                InterfaceC0455b0 r622222222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r622222222222222222222222222;
                                r622222222222222222222222222.c(a0222222222222222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 26:
                                c0499c1 = c0499c14;
                                int i43 = c0499c1.f11559Q;
                                if (i43 == 32) {
                                    i8 = -1;
                                    list = null;
                                    i9 = 4;
                                    str = null;
                                    if (c0499c1.f11557O != null) {
                                    }
                                    boolean z5222222222222222222222222222 = c0499c1.f11565W;
                                    if (true != c0499c1.f11564V) {
                                    }
                                    int i22222222222222222222222222222 = (z5222222222222222222222222222 ? 1 : 0) | i10;
                                    s4 = new S();
                                    if ("audio".equals(AbstractC0734ha.h(str8))) {
                                    }
                                    str5 = c0499c1.f11569a;
                                    if (str5 != null) {
                                    }
                                    s4.a(i21);
                                    s4.b(str8);
                                    s4.f10053m = i8;
                                    s4.f10046d = c0499c1.f11566X;
                                    s4.e = i22222222222222222222222222222;
                                    s4.f10054n = list;
                                    s4.f10049i = str;
                                    s4.f10055o = c0499c1.f11578l;
                                    A0 a02222222222222222222222222222 = new A0(s4);
                                    InterfaceC0455b0 r6222222222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                    c0499c1.f11567Y = r6222222222222222222222222222;
                                    r6222222222222222222222222222.c(a02222222222222222222222222222);
                                    sparseArray.put(c0499c1.f11571c, c0499c1);
                                    break;
                                } else {
                                    AbstractC0821jb.x("Unsupported floating point PCM bit depth: " + i43 + ". Setting mimeType to audio/x-unknown");
                                    str8 = "audio/x-unknown";
                                    i8 = -1;
                                    list = null;
                                    i9 = -1;
                                    str = null;
                                    if (c0499c1.f11557O != null) {
                                    }
                                    boolean z52222222222222222222222222222 = c0499c1.f11565W;
                                    if (true != c0499c1.f11564V) {
                                    }
                                    int i222222222222222222222222222222 = (z52222222222222222222222222222 ? 1 : 0) | i10;
                                    s4 = new S();
                                    if ("audio".equals(AbstractC0734ha.h(str8))) {
                                    }
                                    str5 = c0499c1.f11569a;
                                    if (str5 != null) {
                                    }
                                    s4.a(i21);
                                    s4.b(str8);
                                    s4.f10053m = i8;
                                    s4.f10046d = c0499c1.f11566X;
                                    s4.e = i222222222222222222222222222222;
                                    s4.f10054n = list;
                                    s4.f10049i = str;
                                    s4.f10055o = c0499c1.f11578l;
                                    A0 a022222222222222222222222222222 = new A0(s4);
                                    InterfaceC0455b0 r62222222222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                    c0499c1.f11567Y = r62222222222222222222222222222;
                                    r62222222222222222222222222222.c(a022222222222222222222222222222);
                                    sparseArray.put(c0499c1.f11571c, c0499c1);
                                }
                                break;
                            case 27:
                                c0499c1 = c0499c14;
                                str8 = "application/x-subrip";
                                i8 = -1;
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z522222222222222222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i2222222222222222222222222222222 = (z522222222222222222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i2222222222222222222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a0222222222222222222222222222222 = new A0(s4);
                                InterfaceC0455b0 r622222222222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r622222222222222222222222222222;
                                r622222222222222222222222222222.c(a0222222222222222222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 28:
                                c0499c1 = c0499c14;
                                singletonList2 = AbstractC1191ru.p(f0, c0499c1.a(c0499c1.f11570b));
                                str8 = "text/x-ssa";
                                list = singletonList2;
                                i8 = -1;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z5222222222222222222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i22222222222222222222222222222222 = (z5222222222222222222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i22222222222222222222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a02222222222222222222222222222222 = new A0(s4);
                                InterfaceC0455b0 r6222222222222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r6222222222222222222222222222222;
                                r6222222222222222222222222222222.c(a02222222222222222222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 29:
                                c0499c1 = c0499c14;
                                str8 = "text/vtt";
                                i8 = -1;
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z52222222222222222222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i222222222222222222222222222222222 = (z52222222222222222222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i222222222222222222222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a022222222222222222222222222222222 = new A0(s4);
                                InterfaceC0455b0 r62222222222222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r62222222222222222222222222222222;
                                r62222222222222222222222222222222.c(a022222222222222222222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 30:
                                c0499c1 = c0499c14;
                                singletonList2 = AbstractC1191ru.o(c0499c1.a(str7));
                                str8 = "application/vobsub";
                                list = singletonList2;
                                i8 = -1;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z522222222222222222222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i2222222222222222222222222222222222 = (z522222222222222222222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i2222222222222222222222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a0222222222222222222222222222222222 = new A0(s4);
                                InterfaceC0455b0 r622222222222222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r622222222222222222222222222222222;
                                r622222222222222222222222222222222.c(a0222222222222222222222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case 31:
                                c0499c1 = c0499c14;
                                str8 = "application/pgs";
                                i8 = -1;
                                list = null;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z5222222222222222222222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i22222222222222222222222222222222222 = (z5222222222222222222222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i22222222222222222222222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a02222222222222222222222222222222222 = new A0(s4);
                                InterfaceC0455b0 r6222222222222222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r6222222222222222222222222222222222;
                                r6222222222222222222222222222222222.c(a02222222222222222222222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            case ' ':
                                byte[] bArr8 = new byte[4];
                                c0499c1 = c0499c14;
                                System.arraycopy(c0499c1.a(str7), 0, bArr8, 0, 4);
                                singletonList2 = AbstractC1191ru.o(bArr8);
                                str8 = "application/dvbsubs";
                                list = singletonList2;
                                i8 = -1;
                                i9 = -1;
                                str = null;
                                if (c0499c1.f11557O != null) {
                                }
                                boolean z52222222222222222222222222222222222 = c0499c1.f11565W;
                                if (true != c0499c1.f11564V) {
                                }
                                int i222222222222222222222222222222222222 = (z52222222222222222222222222222222222 ? 1 : 0) | i10;
                                s4 = new S();
                                if ("audio".equals(AbstractC0734ha.h(str8))) {
                                }
                                str5 = c0499c1.f11569a;
                                if (str5 != null) {
                                }
                                s4.a(i21);
                                s4.b(str8);
                                s4.f10053m = i8;
                                s4.f10046d = c0499c1.f11566X;
                                s4.e = i222222222222222222222222222222222222;
                                s4.f10054n = list;
                                s4.f10049i = str;
                                s4.f10055o = c0499c1.f11578l;
                                A0 a022222222222222222222222222222222222 = new A0(s4);
                                InterfaceC0455b0 r62222222222222222222222222222222222 = h7.r(c0499c1.f11571c, i11);
                                c0499c1.f11567Y = r62222222222222222222222222222222222;
                                r62222222222222222222222222222222222.c(a022222222222222222222222222222222222);
                                sparseArray.put(c0499c1.f11571c, c0499c1);
                                break;
                            default:
                                throw C1303ua.a(null, "Unrecognized codec identifier.");
                        }
                }
                this.f11738w = null;
                return;
            }
            throw C1303ua.a(null, "CodecId is missing in TrackEntry element");
        }
        if (this.f11696I == 2) {
            C0499c1 c0499c15 = (C0499c1) sparseArray.get(this.f11702O);
            c0499c15.f11567Y.getClass();
            if (this.f11707T > 0 && "A_OPUS".equals(c0499c15.f11570b)) {
                byte[] array = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f11707T).array();
                this.f11731p.g(array.length, array);
            }
            int i44 = 0;
            for (int i45 = 0; i45 < this.f11700M; i45++) {
                i44 += this.f11701N[i45];
            }
            int i46 = 0;
            while (i46 < this.f11700M) {
                long j9 = this.f11697J + ((c0499c15.e * i46) / 1000);
                int i47 = this.f11704Q;
                if (i46 == 0) {
                    if (!this.f11706S) {
                        i47 |= 1;
                    }
                    i7 = 0;
                } else {
                    i7 = i46;
                }
                int i48 = this.f11701N[i7];
                int i49 = i44 - i48;
                m(c0499c15, j9, i47, i48, i49);
                i46 = i7 + 1;
                i44 = i49;
            }
            this.f11696I = 0;
        }
    }

    public final int b(B b2, C0499c1 c0499c1, int i6, boolean z5) {
        int d6;
        int d7;
        int i7;
        if ("S_TEXT/UTF8".equals(c0499c1.f11570b)) {
            p(b2, f11683e0, i6);
            int i8 = this.f11709V;
            o();
            return i8;
        }
        if ("S_TEXT/ASS".equals(c0499c1.f11570b)) {
            p(b2, f11684g0, i6);
            int i9 = this.f11709V;
            o();
            return i9;
        }
        if ("S_TEXT/WEBVTT".equals(c0499c1.f11570b)) {
            p(b2, f11685h0, i6);
            int i10 = this.f11709V;
            o();
            return i10;
        }
        InterfaceC0455b0 interfaceC0455b0 = c0499c1.f11567Y;
        boolean z6 = this.f11711X;
        boolean z7 = true;
        C0660fo c0660fo = this.f11727l;
        if (!z6) {
            boolean z8 = c0499c1.f11574h;
            C0660fo c0660fo2 = this.f11724i;
            if (z8) {
                this.f11704Q &= -1073741825;
                int i11 = 128;
                if (!this.f11712Y) {
                    b2.C(c0660fo2.f12171a, 0, 1, false);
                    this.f11708U++;
                    byte b6 = c0660fo2.f12171a[0];
                    if ((b6 & 128) != 128) {
                        this.f11717b0 = b6;
                        this.f11712Y = true;
                    } else {
                        throw C1303ua.a(null, "Extension bit is set in signal byte");
                    }
                }
                byte b7 = this.f11717b0;
                if ((b7 & 1) == 1) {
                    int i12 = b7 & 2;
                    this.f11704Q |= 1073741824;
                    if (!this.f11719c0) {
                        C0660fo c0660fo3 = this.f11729n;
                        b2.C(c0660fo3.f12171a, 0, 8, false);
                        this.f11708U += 8;
                        this.f11719c0 = true;
                        if (i12 != 2) {
                            i11 = 0;
                        }
                        c0660fo2.f12171a[0] = (byte) (i11 | 8);
                        c0660fo2.i(0);
                        interfaceC0455b0.a(c0660fo2, 1, 1);
                        this.f11709V++;
                        c0660fo3.i(0);
                        interfaceC0455b0.a(c0660fo3, 8, 1);
                        this.f11709V += 8;
                    }
                    if (i12 == 2) {
                        if (!this.f11713Z) {
                            b2.C(c0660fo2.f12171a, 0, 1, false);
                            this.f11708U++;
                            c0660fo2.i(0);
                            this.f11715a0 = c0660fo2.u();
                            this.f11713Z = true;
                        }
                        int i13 = this.f11715a0 * 4;
                        c0660fo2.f(i13);
                        b2.C(c0660fo2.f12171a, 0, i13, false);
                        this.f11708U += i13;
                        int i14 = (this.f11715a0 >> 1) + 1;
                        int i15 = (i14 * 6) + 2;
                        ByteBuffer byteBuffer = this.f11732q;
                        if (byteBuffer == null || byteBuffer.capacity() < i15) {
                            this.f11732q = ByteBuffer.allocate(i15);
                        }
                        this.f11732q.position(0);
                        this.f11732q.putShort((short) i14);
                        int i16 = 0;
                        int i17 = 0;
                        while (true) {
                            i7 = this.f11715a0;
                            if (i16 >= i7) {
                                break;
                            }
                            int x2 = c0660fo2.x();
                            int i18 = x2 - i17;
                            if (i16 % 2 == 0) {
                                this.f11732q.putShort((short) i18);
                            } else {
                                this.f11732q.putInt(i18);
                            }
                            i16++;
                            i17 = x2;
                        }
                        int i19 = (i6 - this.f11708U) - i17;
                        if ((i7 & 1) == 1) {
                            this.f11732q.putInt(i19);
                        } else {
                            this.f11732q.putShort((short) i19);
                            this.f11732q.putInt(0);
                        }
                        byte[] array = this.f11732q.array();
                        C0660fo c0660fo4 = this.f11730o;
                        c0660fo4.g(i15, array);
                        interfaceC0455b0.a(c0660fo4, i15, 1);
                        this.f11709V += i15;
                    }
                }
            } else {
                byte[] bArr = c0499c1.f11575i;
                if (bArr != null) {
                    c0660fo.g(bArr.length, bArr);
                }
            }
            if (!"A_OPUS".equals(c0499c1.f11570b) ? c0499c1.f11573f > 0 : z5) {
                this.f11704Q |= 268435456;
                this.f11731p.f(0);
                int i20 = (c0660fo.f12173c + i6) - this.f11708U;
                c0660fo2.f(4);
                byte[] bArr2 = c0660fo2.f12171a;
                bArr2[0] = (byte) ((i20 >> 24) & 255);
                bArr2[1] = (byte) ((i20 >> 16) & 255);
                bArr2[2] = (byte) ((i20 >> 8) & 255);
                bArr2[3] = (byte) (i20 & 255);
                interfaceC0455b0.a(c0660fo2, 4, 2);
                this.f11709V += 4;
            }
            this.f11711X = true;
        }
        int i21 = i6 + c0660fo.f12173c;
        if (!"V_MPEG4/ISO/AVC".equals(c0499c1.f11570b) && !"V_MPEGH/ISO/HEVC".equals(c0499c1.f11570b)) {
            if (c0499c1.f11563U != null) {
                if (c0660fo.f12173c != 0) {
                    z7 = false;
                }
                K.W(z7);
                c0499c1.f11563U.c(b2);
            }
            while (true) {
                int i22 = this.f11708U;
                if (i22 >= i21) {
                    break;
                }
                int i23 = i21 - i22;
                int n2 = c0660fo.n();
                if (n2 > 0) {
                    d7 = Math.min(i23, n2);
                    interfaceC0455b0.f(d7, c0660fo);
                } else {
                    d7 = interfaceC0455b0.d(b2, i23, false);
                }
                this.f11708U += d7;
                this.f11709V += d7;
            }
        } else {
            C0660fo c0660fo5 = this.f11723h;
            byte[] bArr3 = c0660fo5.f12171a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i24 = c0499c1.f11568Z;
            int i25 = 4 - i24;
            while (this.f11708U < i21) {
                int i26 = this.f11710W;
                if (i26 == 0) {
                    int min = Math.min(i24, c0660fo.n());
                    b2.C(bArr3, i25 + min, i24 - min, false);
                    if (min > 0) {
                        c0660fo.e(bArr3, i25, min);
                    }
                    this.f11708U += i24;
                    c0660fo5.i(0);
                    this.f11710W = c0660fo5.x();
                    C0660fo c0660fo6 = this.g;
                    c0660fo6.i(0);
                    interfaceC0455b0.f(4, c0660fo6);
                    this.f11709V += 4;
                } else {
                    int n5 = c0660fo.n();
                    if (n5 > 0) {
                        d6 = Math.min(i26, n5);
                        interfaceC0455b0.f(d6, c0660fo);
                    } else {
                        d6 = interfaceC0455b0.d(b2, i26, false);
                    }
                    this.f11708U += d6;
                    this.f11709V += d6;
                    this.f11710W -= d6;
                }
            }
        }
        if ("A_VORBIS".equals(c0499c1.f11570b)) {
            C0660fo c0660fo7 = this.f11725j;
            c0660fo7.i(0);
            interfaceC0455b0.f(4, c0660fo7);
            this.f11709V += 4;
        }
        int i27 = this.f11709V;
        o();
        return i27;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    public final long d(long j6) {
        long j7 = this.f11735t;
        if (j7 != -9223372036854775807L) {
            return AbstractC1230sp.w(j6, j7, 1000L, RoundingMode.FLOOR);
        }
        throw C1303ua.a(null, "Can't scale timecode prior to timecodeScale being set.");
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        this.f11691D = -9223372036854775807L;
        this.f11696I = 0;
        C0456b1 c0456b1 = this.f11714a;
        c0456b1.e = 0;
        c0456b1.f11404b.clear();
        C0586e1 c0586e1 = c0456b1.f11405c;
        c0586e1.f11936k = 0;
        c0586e1.f11937l = 0;
        C0586e1 c0586e12 = this.f11716b;
        c0586e12.f11936k = 0;
        c0586e12.f11937l = 0;
        o();
        int i6 = 0;
        while (true) {
            SparseArray sparseArray = this.f11718c;
            if (i6 < sparseArray.size()) {
                C0498c0 c0498c0 = ((C0499c1) sparseArray.valueAt(i6)).f11563U;
                if (c0498c0 != null) {
                    c0498c0.f11539b = false;
                    c0498c0.f11540c = 0;
                }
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

    public final void g(int i6) {
        if (this.f11692E != null && this.f11693F != null) {
            return;
        }
        throw C1303ua.a(null, "Element " + i6 + " must be in a Cues");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0975, code lost:
    
        if (r2 == 0) goto L465;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0977, code lost:
    
        r2 = ((com.google.android.gms.internal.ads.B) r37).f7257n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x097f, code lost:
    
        if (r36.f11688A == false) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x098f, code lost:
    
        if (r36.f11739x == false) goto L473;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0991, code lost:
    
        r2 = r36.f11690C;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0997, code lost:
    
        if (r2 == (-1)) goto L474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0999, code lost:
    
        r38.f8804k = r2;
        r36.f11690C = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x099d, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x099e, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0981, code lost:
    
        r36.f11690C = r2;
        r38.f8804k = r36.f11689B;
        r36.f11688A = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x098b, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x09a1, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x09a2, code lost:
    
        r1 = r36.f11718c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x09a8, code lost:
    
        if (r2 >= r1.size()) goto L482;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x09aa, code lost:
    
        r1 = (com.google.android.gms.internal.ads.C0499c1) r1.valueAt(r2);
        r1.f11567Y.getClass();
        r3 = r1.f11563U;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x09b7, code lost:
    
        if (r3 == null) goto L484;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x09b9, code lost:
    
        r3.a(r1.f11567Y, r1.f11576j);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x09c0, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x09c3, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x00d1, code lost:
    
        if (r5 == 1) goto L45;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:344:0x06db. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:70:0x00f5. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object, com.google.android.gms.internal.ads.c1] */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(G g, J j6) {
        C0586e1 c0586e1;
        boolean z5;
        long j7;
        int i6;
        boolean z6;
        boolean z7;
        String str;
        int i7;
        int i8;
        char c6;
        int i9;
        B b2;
        long j8;
        int i10;
        int i11;
        int i12;
        double longBitsToDouble;
        C0586e1 c0586e12;
        long j9;
        B b6;
        C0586e1 c0586e13;
        int i13;
        int d6;
        boolean z8 = 0;
        this.f11695H = false;
        while (!this.f11695H) {
            C0456b1 c0456b1 = this.f11714a;
            K.w(c0456b1.f11406d);
            while (true) {
                ArrayDeque arrayDeque = c0456b1.f11404b;
                C0412a1 c0412a1 = (C0412a1) arrayDeque.peek();
                if (c0412a1 != null && ((B) g).f7257n >= c0412a1.f11287b) {
                    ((C0543d1) c0456b1.f11406d.f13024l).a(((C0412a1) arrayDeque.pop()).f11286a);
                } else {
                    int i14 = c0456b1.e;
                    C0586e1 c0586e14 = c0456b1.f11405c;
                    if (i14 == 0) {
                        B b7 = (B) g;
                        long h6 = c0586e14.h(b7, true, z8, 4);
                        if (h6 == -2) {
                            b7.f7259p = z8 ? 1 : 0;
                            C0586e1 c0586e15 = c0586e14;
                            while (true) {
                                b6 = (B) g;
                                j7 = 0;
                                byte[] bArr = c0456b1.f11403a;
                                b6.D(bArr, z8 ? 1 : 0, 4, z8);
                                byte b8 = bArr[z8 ? 1 : 0];
                                int i15 = 0;
                                C0586e1 c0586e16 = c0586e15;
                                while (true) {
                                    if (i15 < 8) {
                                        int i16 = i15 + 1;
                                        C0586e1 c0586e17 = c0586e16;
                                        if ((C0586e1.f11933n[i15] & b8) != 0) {
                                            i13 = i16;
                                            c0586e13 = c0586e17;
                                        } else {
                                            i15 = i16;
                                            c0586e16 = c0586e17;
                                        }
                                    } else {
                                        c0586e13 = c0586e16;
                                        i13 = -1;
                                    }
                                }
                                if (i13 != -1 && i13 <= 4) {
                                    d6 = (int) C0586e1.d(i13, z8, bArr);
                                    Object obj = c0456b1.f11406d.f13024l;
                                    if (d6 != 357149030 && d6 != 524531317 && d6 != 475249515) {
                                        if (d6 == 374648427) {
                                            d6 = 374648427;
                                        }
                                    }
                                }
                                b6.h(1);
                                c0586e15 = c0586e13;
                            }
                            b6.h(i13);
                            j9 = d6;
                            c0586e12 = c0586e13;
                        } else {
                            c0586e12 = c0586e14;
                            j7 = 0;
                            j9 = h6;
                        }
                        z5 = true;
                        if (j9 != -1) {
                            c0456b1.f11407f = (int) j9;
                            c0456b1.e = 1;
                            c0586e1 = c0586e12;
                        }
                    } else {
                        c0586e1 = c0586e14;
                        z5 = true;
                        j7 = 0;
                    }
                    c0456b1.g = c0586e1.h((B) g, z8, z5, 8);
                    c0456b1.e = 2;
                    C0922lo c0922lo = c0456b1.f11406d;
                    int i17 = c0456b1.f11407f;
                    C0543d1 c0543d1 = (C0543d1) c0922lo.f13024l;
                    switch (i17) {
                        case 131:
                        case 136:
                        case 155:
                        case 159:
                        case 176:
                        case 179:
                        case 186:
                        case 215:
                        case 231:
                        case 238:
                        case 241:
                        case 251:
                        case 16871:
                        case 16980:
                        case 17029:
                        case 17143:
                        case 18401:
                        case 18408:
                        case 20529:
                        case 20530:
                        case 21420:
                        case 21432:
                        case 21680:
                        case 21682:
                        case 21690:
                        case 21930:
                        case 21938:
                        case 21945:
                        case 21946:
                        case 21947:
                        case 21948:
                        case 21949:
                        case 21998:
                        case 22186:
                        case 22203:
                        case 25188:
                        case 30114:
                        case 30321:
                        case 2352003:
                        case 2807729:
                            long j10 = c0456b1.g;
                            if (j10 <= 8) {
                                long a6 = c0456b1.a((B) g, (int) j10);
                                c0543d1.getClass();
                                if (i17 != 20529) {
                                    if (i17 != 20530) {
                                        switch (i17) {
                                            case 131:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11572d = (int) a6;
                                                break;
                                            case 136:
                                                if (a6 == 1) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11565W = z6;
                                                break;
                                            case 155:
                                                c0543d1.f11698K = c0543d1.d(a6);
                                                break;
                                            case 159:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11558P = (int) a6;
                                                break;
                                            case 176:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11579m = (int) a6;
                                                break;
                                            case 179:
                                                c0543d1.g(i17);
                                                E1.h hVar = c0543d1.f11692E;
                                                long d7 = c0543d1.d(a6);
                                                int i18 = hVar.f1070k;
                                                long[] jArr = (long[]) hVar.f1071l;
                                                if (i18 == jArr.length) {
                                                    hVar.f1071l = Arrays.copyOf(jArr, i18 + i18);
                                                }
                                                long[] jArr2 = (long[]) hVar.f1071l;
                                                int i19 = hVar.f1070k;
                                                hVar.f1070k = i19 + 1;
                                                jArr2[i19] = d7;
                                                break;
                                            case 186:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11580n = (int) a6;
                                                break;
                                            case 215:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11571c = (int) a6;
                                                break;
                                            case 231:
                                                c0543d1.f11691D = c0543d1.d(a6);
                                                break;
                                            case 238:
                                                c0543d1.f11705R = (int) a6;
                                                break;
                                            case 241:
                                                if (!c0543d1.f11694G) {
                                                    c0543d1.g(i17);
                                                    E1.h hVar2 = c0543d1.f11693F;
                                                    int i20 = hVar2.f1070k;
                                                    long[] jArr3 = (long[]) hVar2.f1071l;
                                                    if (i20 == jArr3.length) {
                                                        hVar2.f1071l = Arrays.copyOf(jArr3, i20 + i20);
                                                    }
                                                    long[] jArr4 = (long[]) hVar2.f1071l;
                                                    int i21 = hVar2.f1070k;
                                                    hVar2.f1070k = i21 + 1;
                                                    jArr4[i21] = a6;
                                                    c0543d1.f11694G = true;
                                                    break;
                                                }
                                                break;
                                            case 251:
                                                c0543d1.f11706S = true;
                                                break;
                                            case 16871:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.g = (int) a6;
                                                break;
                                            case 16980:
                                                if (a6 != 3) {
                                                    throw C1303ua.a(null, "ContentCompAlgo " + a6 + " not supported");
                                                }
                                                break;
                                            case 17029:
                                                if (a6 < 1 || a6 > 2) {
                                                    throw C1303ua.a(null, "DocTypeReadVersion " + a6 + " not supported");
                                                }
                                                break;
                                            case 17143:
                                                if (a6 != 1) {
                                                    throw C1303ua.a(null, "EBMLReadVersion " + a6 + " not supported");
                                                }
                                                break;
                                            case 18401:
                                                if (a6 != 5) {
                                                    throw C1303ua.a(null, "ContentEncAlgo " + a6 + " not supported");
                                                }
                                                break;
                                            case 18408:
                                                if (a6 != 1) {
                                                    throw C1303ua.a(null, "AESSettingsCipherMode " + a6 + " not supported");
                                                }
                                                break;
                                            case 21420:
                                                c0543d1.f11741z = a6 + c0543d1.f11734s;
                                                break;
                                            case 21432:
                                                int i22 = (int) a6;
                                                c0543d1.l(i17);
                                                if (i22 != 0) {
                                                    if (i22 != 1) {
                                                        if (i22 != 3) {
                                                            if (i22 == 15) {
                                                                c0543d1.f11738w.f11590x = 3;
                                                                break;
                                                            }
                                                        } else {
                                                            c0543d1.f11738w.f11590x = 1;
                                                            break;
                                                        }
                                                    } else {
                                                        c0543d1.f11738w.f11590x = 2;
                                                        break;
                                                    }
                                                } else {
                                                    i6 = 0;
                                                    c0543d1.f11738w.f11590x = 0;
                                                    c0456b1.e = i6;
                                                    break;
                                                }
                                                break;
                                            case 21680:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11582p = (int) a6;
                                                break;
                                            case 21682:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11584r = (int) a6;
                                                break;
                                            case 21690:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11583q = (int) a6;
                                                break;
                                            case 21930:
                                                if (a6 == 1) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11564V = z7;
                                                break;
                                            case 21938:
                                                c0543d1.l(i17);
                                                C0499c1 c0499c1 = c0543d1.f11738w;
                                                c0499c1.f11591y = true;
                                                c0499c1.f11581o = (int) a6;
                                                break;
                                            case 21998:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11573f = (int) a6;
                                                break;
                                            case 22186:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11561S = a6;
                                                break;
                                            case 22203:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11562T = a6;
                                                break;
                                            case 25188:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11559Q = (int) a6;
                                                break;
                                            case 30114:
                                                c0543d1.f11707T = a6;
                                                break;
                                            case 30321:
                                                int i23 = (int) a6;
                                                c0543d1.l(i17);
                                                if (i23 != 0) {
                                                    if (i23 != 1) {
                                                        if (i23 != 2) {
                                                            if (i23 == 3) {
                                                                c0543d1.f11738w.f11585s = 3;
                                                                break;
                                                            }
                                                        } else {
                                                            c0543d1.f11738w.f11585s = 2;
                                                            break;
                                                        }
                                                    } else {
                                                        c0543d1.f11738w.f11585s = 1;
                                                        break;
                                                    }
                                                } else {
                                                    i6 = 0;
                                                    c0543d1.f11738w.f11585s = 0;
                                                    c0456b1.e = i6;
                                                    break;
                                                }
                                                break;
                                            case 2352003:
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.e = (int) a6;
                                                break;
                                            case 2807729:
                                                c0543d1.f11735t = a6;
                                                break;
                                            default:
                                                switch (i17) {
                                                    case 21945:
                                                        int i24 = (int) a6;
                                                        c0543d1.l(i17);
                                                        if (i24 != 1) {
                                                            if (i24 == 2) {
                                                                c0543d1.f11738w.f11544B = 1;
                                                                break;
                                                            }
                                                        } else {
                                                            c0543d1.f11738w.f11544B = 2;
                                                            break;
                                                        }
                                                        break;
                                                    case 21946:
                                                        c0543d1.l(i17);
                                                        int b9 = PD.b((int) a6);
                                                        if (b9 != -1) {
                                                            c0543d1.f11738w.f11543A = b9;
                                                            break;
                                                        }
                                                        break;
                                                    case 21947:
                                                        c0543d1.l(i17);
                                                        c0543d1.f11738w.f11591y = true;
                                                        int a7 = PD.a((int) a6);
                                                        if (a7 != -1) {
                                                            c0543d1.f11738w.f11592z = a7;
                                                            break;
                                                        }
                                                        break;
                                                    case 21948:
                                                        c0543d1.l(i17);
                                                        c0543d1.f11738w.f11545C = (int) a6;
                                                        break;
                                                    case 21949:
                                                        c0543d1.l(i17);
                                                        c0543d1.f11738w.f11546D = (int) a6;
                                                        break;
                                                }
                                                c0456b1.e = i6;
                                                break;
                                        }
                                    } else if (a6 != 1) {
                                        throw C1303ua.a(null, "ContentEncodingScope " + a6 + " not supported");
                                    }
                                } else if (a6 != 0) {
                                    throw C1303ua.a(null, "ContentEncodingOrder " + a6 + " not supported");
                                }
                                i6 = 0;
                                c0456b1.e = i6;
                            } else {
                                throw C1303ua.a(null, "Invalid integer size: " + j10);
                            }
                            break;
                        case 134:
                        case 17026:
                        case 21358:
                        case 2274716:
                            long j11 = c0456b1.g;
                            if (j11 <= 2147483647L) {
                                int i25 = (int) j11;
                                if (i25 == 0) {
                                    str = "";
                                } else {
                                    byte[] bArr2 = new byte[i25];
                                    ((B) g).C(bArr2, 0, i25, false);
                                    while (i25 > 0) {
                                        int i26 = i25 - 1;
                                        if (bArr2[i26] == 0) {
                                            i25 = i26;
                                        } else {
                                            str = new String(bArr2, 0, i25);
                                        }
                                    }
                                    str = new String(bArr2, 0, i25);
                                }
                                c0543d1.getClass();
                                if (i17 != 134) {
                                    if (i17 != 17026) {
                                        if (i17 != 21358) {
                                            if (i17 == 2274716) {
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11566X = str;
                                            }
                                        } else {
                                            c0543d1.l(i17);
                                            c0543d1.f11738w.f11569a = str;
                                        }
                                    } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                                        throw C1303ua.a(null, "DocType " + str + " not supported");
                                    }
                                } else {
                                    c0543d1.l(i17);
                                    c0543d1.f11738w.f11570b = str;
                                }
                                c0456b1.e = 0;
                                break;
                            } else {
                                throw C1303ua.a(null, "String element size: " + j11);
                            }
                        case 160:
                        case 166:
                        case 174:
                        case 183:
                        case 187:
                        case 224:
                        case 225:
                        case 16868:
                        case 18407:
                        case 19899:
                        case 20532:
                        case 20533:
                        case 21936:
                        case 21968:
                        case 25152:
                        case 28032:
                        case 30113:
                        case 30320:
                        case 290298740:
                        case 357149030:
                        case 374648427:
                        case 408125543:
                        case 440786851:
                        case 475249515:
                        case 524531317:
                            long j12 = ((B) g).f7257n;
                            arrayDeque.push(new C0412a1(i17, c0456b1.g + j12));
                            C0922lo c0922lo2 = c0456b1.f11406d;
                            int i27 = c0456b1.f11407f;
                            long j13 = c0456b1.g;
                            C0543d1 c0543d12 = (C0543d1) c0922lo2.f13024l;
                            K.w(c0543d12.f11721d0);
                            if (i27 != 160) {
                                if (i27 != 174) {
                                    if (i27 != 187) {
                                        if (i27 != 19899) {
                                            if (i27 != 20533) {
                                                if (i27 != 21968) {
                                                    if (i27 != 408125543) {
                                                        if (i27 != 475249515) {
                                                            if (i27 == 524531317 && !c0543d12.f11739x) {
                                                                if (c0543d12.f11720d && c0543d12.f11689B != -1) {
                                                                    c0543d12.f11688A = true;
                                                                } else {
                                                                    c0543d12.f11721d0.t(new M(c0543d12.f11737v, j7));
                                                                    c0543d12.f11739x = true;
                                                                }
                                                            }
                                                        } else {
                                                            c0543d12.f11692E = new E1.h(8, false);
                                                            c0543d12.f11693F = new E1.h(8, false);
                                                        }
                                                    } else {
                                                        long j14 = c0543d12.f11734s;
                                                        if (j14 != -1 && j14 != j12) {
                                                            throw C1303ua.a(null, "Multiple Segment elements not supported");
                                                        }
                                                        c0543d12.f11734s = j12;
                                                        c0543d12.f11733r = j13;
                                                    }
                                                } else {
                                                    c0543d12.l(i27);
                                                    c0543d12.f11738w.f11591y = true;
                                                }
                                            } else {
                                                c0543d12.l(i27);
                                                c0543d12.f11738w.f11574h = true;
                                            }
                                        } else {
                                            c0543d12.f11740y = -1;
                                            c0543d12.f11741z = -1L;
                                        }
                                    } else {
                                        i7 = 0;
                                        c0543d12.f11694G = false;
                                    }
                                } else {
                                    ?? obj2 = new Object();
                                    obj2.f11579m = -1;
                                    obj2.f11580n = -1;
                                    obj2.f11581o = -1;
                                    obj2.f11582p = -1;
                                    obj2.f11583q = -1;
                                    obj2.f11584r = 0;
                                    obj2.f11585s = -1;
                                    obj2.f11586t = 0.0f;
                                    obj2.f11587u = 0.0f;
                                    obj2.f11588v = 0.0f;
                                    obj2.f11589w = null;
                                    obj2.f11590x = -1;
                                    obj2.f11591y = false;
                                    obj2.f11592z = -1;
                                    obj2.f11543A = -1;
                                    obj2.f11544B = -1;
                                    obj2.f11545C = 1000;
                                    obj2.f11546D = 200;
                                    obj2.f11547E = -1.0f;
                                    obj2.f11548F = -1.0f;
                                    obj2.f11549G = -1.0f;
                                    obj2.f11550H = -1.0f;
                                    obj2.f11551I = -1.0f;
                                    obj2.f11552J = -1.0f;
                                    obj2.f11553K = -1.0f;
                                    obj2.f11554L = -1.0f;
                                    obj2.f11555M = -1.0f;
                                    obj2.f11556N = -1.0f;
                                    obj2.f11558P = 1;
                                    obj2.f11559Q = -1;
                                    obj2.f11560R = 8000;
                                    obj2.f11561S = 0L;
                                    obj2.f11562T = 0L;
                                    obj2.f11565W = true;
                                    obj2.f11566X = "eng";
                                    c0543d12.f11738w = obj2;
                                }
                                i7 = 0;
                            } else {
                                i7 = 0;
                                c0543d12.f11706S = false;
                                c0543d12.f11707T = j7;
                            }
                            c0456b1.e = i7;
                            break;
                        case 161:
                        case 163:
                        case 165:
                        case 16877:
                        case 16981:
                        case 18402:
                        case 21419:
                        case 25506:
                        case 30322:
                            int i28 = (int) c0456b1.g;
                            SparseArray sparseArray = c0543d1.f11718c;
                            if (i17 != 161 && i17 != 163) {
                                if (i17 != 165) {
                                    if (i17 != 16877) {
                                        if (i17 != 16981) {
                                            if (i17 != 18402) {
                                                if (i17 != 21419) {
                                                    if (i17 != 25506) {
                                                        if (i17 == 30322) {
                                                            c0543d1.l(i17);
                                                            byte[] bArr3 = new byte[i28];
                                                            c0543d1.f11738w.f11589w = bArr3;
                                                            ((B) g).C(bArr3, z8 ? 1 : 0, i28, z8);
                                                        } else {
                                                            throw C1303ua.a(null, "Unexpected id: " + i17);
                                                        }
                                                    } else {
                                                        c0543d1.l(i17);
                                                        byte[] bArr4 = new byte[i28];
                                                        c0543d1.f11738w.f11577k = bArr4;
                                                        ((B) g).C(bArr4, z8 ? 1 : 0, i28, z8);
                                                    }
                                                } else {
                                                    C0660fo c0660fo = c0543d1.f11726k;
                                                    Arrays.fill(c0660fo.f12171a, z8 ? (byte) 1 : (byte) 0);
                                                    ((B) g).C(c0660fo.f12171a, 4 - i28, i28, z8);
                                                    c0660fo.i(z8 ? 1 : 0);
                                                    c0543d1.f11740y = (int) c0660fo.C();
                                                }
                                            } else {
                                                byte[] bArr5 = new byte[i28];
                                                ((B) g).C(bArr5, z8 ? 1 : 0, i28, z8);
                                                c0543d1.l(i17);
                                                c0543d1.f11738w.f11576j = new C0411a0(1, z8 ? 1 : 0, z8 ? 1 : 0, bArr5);
                                            }
                                        } else {
                                            c0543d1.l(i17);
                                            byte[] bArr6 = new byte[i28];
                                            c0543d1.f11738w.f11575i = bArr6;
                                            ((B) g).C(bArr6, z8 ? 1 : 0, i28, z8);
                                        }
                                    } else {
                                        c0543d1.l(i17);
                                        C0499c1 c0499c12 = c0543d1.f11738w;
                                        int i29 = c0499c12.g;
                                        if (i29 != 1685485123 && i29 != 1685480259) {
                                            ((B) g).h(i28);
                                        } else {
                                            byte[] bArr7 = new byte[i28];
                                            c0499c12.f11557O = bArr7;
                                            ((B) g).C(bArr7, z8 ? 1 : 0, i28, z8);
                                        }
                                    }
                                } else if (c0543d1.f11696I == 2) {
                                    C0499c1 c0499c13 = (C0499c1) sparseArray.get(c0543d1.f11702O);
                                    if (c0543d1.f11705R == 4 && "V_VP9".equals(c0499c13.f11570b)) {
                                        C0660fo c0660fo2 = c0543d1.f11731p;
                                        c0660fo2.f(i28);
                                        ((B) g).C(c0660fo2.f12171a, z8 ? 1 : 0, i28, z8);
                                    } else {
                                        ((B) g).h(i28);
                                    }
                                } else {
                                    i8 = 0;
                                    c0456b1.e = i8;
                                }
                                i8 = z8;
                                c0456b1.e = i8;
                            } else {
                                int i30 = c0543d1.f11696I;
                                C0660fo c0660fo3 = c0543d1.f11724i;
                                if (i30 == 0) {
                                    C0586e1 c0586e18 = c0543d1.f11716b;
                                    c0543d1.f11702O = (int) c0586e18.h((B) g, z8, true, 8);
                                    c0543d1.f11703P = c0586e18.f11937l;
                                    c0543d1.f11698K = -9223372036854775807L;
                                    c0543d1.f11696I = 1;
                                    c0660fo3.f(z8 ? 1 : 0);
                                }
                                C0499c1 c0499c14 = (C0499c1) sparseArray.get(c0543d1.f11702O);
                                if (c0499c14 == null) {
                                    ((B) g).h(i28 - c0543d1.f11703P);
                                    c0543d1.f11696I = z8 ? 1 : 0;
                                    i8 = z8;
                                } else {
                                    c0499c14.f11567Y.getClass();
                                    if (c0543d1.f11696I == 1) {
                                        B b10 = (B) g;
                                        c0543d1.n(b10, 3);
                                        int i31 = (c0660fo3.f12171a[2] & 6) >> 1;
                                        if (i31 == 0) {
                                            c0543d1.f11700M = 1;
                                            int[] iArr = c0543d1.f11701N;
                                            if (iArr == null) {
                                                iArr = new int[1];
                                            } else {
                                                int length = iArr.length;
                                                if (length < 1) {
                                                    iArr = new int[Math.max(length + length, 1)];
                                                }
                                            }
                                            c0543d1.f11701N = iArr;
                                            iArr[z8 ? 1 : 0] = (i28 - c0543d1.f11703P) - 3;
                                        } else {
                                            c0543d1.n(b10, 4);
                                            int i32 = (c0660fo3.f12171a[3] & 255) + 1;
                                            c0543d1.f11700M = i32;
                                            int[] iArr2 = c0543d1.f11701N;
                                            if (iArr2 == null) {
                                                iArr2 = new int[i32];
                                            } else {
                                                int length2 = iArr2.length;
                                                if (length2 < i32) {
                                                    iArr2 = new int[Math.max(length2 + length2, i32)];
                                                }
                                            }
                                            c0543d1.f11701N = iArr2;
                                            if (i31 == 2) {
                                                int i33 = (i28 - c0543d1.f11703P) - 4;
                                                int i34 = c0543d1.f11700M;
                                                Arrays.fill(iArr2, z8 ? 1 : 0, i34, i33 / i34);
                                            } else if (i31 == 1) {
                                                int i35 = 0;
                                                int i36 = 0;
                                                int i37 = 4;
                                                while (true) {
                                                    int i38 = c0543d1.f11700M - 1;
                                                    if (i35 < i38) {
                                                        c0543d1.f11701N[i35] = z8 ? 1 : 0;
                                                        while (true) {
                                                            i10 = i37 + 1;
                                                            c0543d1.n(b10, i10);
                                                            int i39 = c0660fo3.f12171a[i37] & 255;
                                                            int[] iArr3 = c0543d1.f11701N;
                                                            i11 = iArr3[i35] + i39;
                                                            iArr3[i35] = i11;
                                                            if (i39 != 255) {
                                                                break;
                                                            }
                                                            i37 = i10;
                                                        }
                                                        i36 += i11;
                                                        i35++;
                                                        i37 = i10;
                                                    } else {
                                                        c0543d1.f11701N[i38] = ((i28 - c0543d1.f11703P) - i37) - i36;
                                                    }
                                                }
                                            } else {
                                                if (i31 == 3) {
                                                    int i40 = 0;
                                                    int i41 = 0;
                                                    int i42 = 4;
                                                    int i43 = z8;
                                                    while (true) {
                                                        int i44 = c0543d1.f11700M - 1;
                                                        if (i40 < i44) {
                                                            c0543d1.f11701N[i40] = i43;
                                                            int i45 = i42 + 1;
                                                            c0543d1.n(b10, i45);
                                                            if (c0660fo3.f12171a[i42] != 0) {
                                                                int i46 = i43;
                                                                while (true) {
                                                                    if (i46 < 8) {
                                                                        int i47 = 1 << (7 - i46);
                                                                        if ((c0660fo3.f12171a[i42] & i47) != 0) {
                                                                            int i48 = i45 + i46;
                                                                            c0543d1.n(b10, i48);
                                                                            int i49 = i46;
                                                                            int i50 = c0660fo3.f12171a[i42] & 255 & (~i47);
                                                                            i9 = i40;
                                                                            b2 = b10;
                                                                            j8 = i50;
                                                                            while (i45 < i48) {
                                                                                j8 = (j8 << 8) | (c0660fo3.f12171a[i45] & 255);
                                                                                i45++;
                                                                            }
                                                                            if (i9 > 0) {
                                                                                j8 -= (1 << ((i49 * 7) + 6)) - 1;
                                                                            }
                                                                            i42 = i48;
                                                                        } else {
                                                                            i46++;
                                                                        }
                                                                    } else {
                                                                        i9 = i40;
                                                                        b2 = b10;
                                                                        i42 = i45;
                                                                        j8 = j7;
                                                                    }
                                                                }
                                                                if (j8 >= -2147483648L && j8 <= 2147483647L) {
                                                                    int[] iArr4 = c0543d1.f11701N;
                                                                    int i51 = (int) j8;
                                                                    if (i9 != 0) {
                                                                        i51 += iArr4[i9 - 1];
                                                                    }
                                                                    iArr4[i9] = i51;
                                                                    i41 += i51;
                                                                    i40 = i9 + 1;
                                                                    b10 = b2;
                                                                    i43 = 0;
                                                                }
                                                            } else {
                                                                throw C1303ua.a(null, "No valid varint length mask found");
                                                            }
                                                        } else {
                                                            c6 = 0;
                                                            c0543d1.f11701N[i44] = ((i28 - c0543d1.f11703P) - i42) - i41;
                                                        }
                                                    }
                                                    throw C1303ua.a(null, "EBML lacing sample size out of range.");
                                                }
                                                throw C1303ua.a(null, "Unexpected lacing value: 2");
                                            }
                                        }
                                        c6 = 0;
                                        byte[] bArr8 = c0660fo3.f12171a;
                                        int i52 = bArr8[c6] << 8;
                                        int i53 = bArr8[1] & 255;
                                        c0543d1.f11697J = c0543d1.d(i53 | i52) + c0543d1.f11691D;
                                        if (c0499c14.f11572d != 2) {
                                            if (i17 == 163) {
                                                if ((c0660fo3.f12171a[2] & 128) == 128) {
                                                    i12 = 1;
                                                } else {
                                                    i12 = 0;
                                                }
                                                i17 = 163;
                                            } else {
                                                i12 = 0;
                                            }
                                        } else {
                                            i12 = 1;
                                        }
                                        c0543d1.f11704Q = i12;
                                        c0543d1.f11696I = 2;
                                        c0543d1.f11699L = 0;
                                    }
                                    if (i17 == 163) {
                                        while (true) {
                                            int i54 = c0543d1.f11699L;
                                            if (i54 < c0543d1.f11700M) {
                                                c0543d1.m(c0499c14, c0543d1.f11697J + ((c0543d1.f11699L * c0499c14.e) / 1000), c0543d1.f11704Q, c0543d1.b((B) g, c0499c14, c0543d1.f11701N[i54], false), 0);
                                                c0543d1.f11699L++;
                                            } else {
                                                i8 = 0;
                                                c0543d1.f11696I = 0;
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            int i55 = c0543d1.f11699L;
                                            if (i55 < c0543d1.f11700M) {
                                                int[] iArr5 = c0543d1.f11701N;
                                                iArr5[i55] = c0543d1.b((B) g, c0499c14, iArr5[i55], true);
                                                c0543d1.f11699L++;
                                            } else {
                                                i8 = 0;
                                            }
                                        }
                                    }
                                }
                                c0456b1.e = i8;
                                break;
                            }
                            break;
                        case 181:
                        case 17545:
                        case 21969:
                        case 21970:
                        case 21971:
                        case 21972:
                        case 21973:
                        case 21974:
                        case 21975:
                        case 21976:
                        case 21977:
                        case 21978:
                        case 30323:
                        case 30324:
                        case 30325:
                            long j15 = c0456b1.g;
                            if (j15 != 4 && j15 != 8) {
                                throw C1303ua.a(null, "Invalid float size: " + j15);
                            }
                            int i56 = (int) j15;
                            long a8 = c0456b1.a((B) g, i56);
                            if (i56 == 4) {
                                longBitsToDouble = Float.intBitsToFloat((int) a8);
                            } else {
                                longBitsToDouble = Double.longBitsToDouble(a8);
                            }
                            if (i17 != 181) {
                                if (i17 != 17545) {
                                    switch (i17) {
                                        case 21969:
                                            c0543d1.l(i17);
                                            c0543d1.f11738w.f11547E = (float) longBitsToDouble;
                                            break;
                                        case 21970:
                                            c0543d1.l(i17);
                                            c0543d1.f11738w.f11548F = (float) longBitsToDouble;
                                            break;
                                        case 21971:
                                            c0543d1.l(i17);
                                            c0543d1.f11738w.f11549G = (float) longBitsToDouble;
                                            break;
                                        case 21972:
                                            c0543d1.l(i17);
                                            c0543d1.f11738w.f11550H = (float) longBitsToDouble;
                                            break;
                                        case 21973:
                                            c0543d1.l(i17);
                                            c0543d1.f11738w.f11551I = (float) longBitsToDouble;
                                            break;
                                        case 21974:
                                            c0543d1.l(i17);
                                            c0543d1.f11738w.f11552J = (float) longBitsToDouble;
                                            break;
                                        case 21975:
                                            c0543d1.l(i17);
                                            c0543d1.f11738w.f11553K = (float) longBitsToDouble;
                                            break;
                                        case 21976:
                                            c0543d1.l(i17);
                                            c0543d1.f11738w.f11554L = (float) longBitsToDouble;
                                            break;
                                        case 21977:
                                            c0543d1.l(i17);
                                            c0543d1.f11738w.f11555M = (float) longBitsToDouble;
                                            break;
                                        case 21978:
                                            c0543d1.l(i17);
                                            c0543d1.f11738w.f11556N = (float) longBitsToDouble;
                                            break;
                                        default:
                                            switch (i17) {
                                                case 30323:
                                                    c0543d1.l(i17);
                                                    c0543d1.f11738w.f11586t = (float) longBitsToDouble;
                                                    break;
                                                case 30324:
                                                    c0543d1.l(i17);
                                                    c0543d1.f11738w.f11587u = (float) longBitsToDouble;
                                                    break;
                                                case 30325:
                                                    c0543d1.l(i17);
                                                    c0543d1.f11738w.f11588v = (float) longBitsToDouble;
                                                    break;
                                                default:
                                                    c0543d1.getClass();
                                                    break;
                                            }
                                    }
                                } else {
                                    c0543d1.f11736u = (long) longBitsToDouble;
                                }
                            } else {
                                c0543d1.l(i17);
                                c0543d1.f11738w.f11560R = (int) longBitsToDouble;
                            }
                            c0456b1.e = z8 ? 1 : 0;
                            break;
                            break;
                        default:
                            ((B) g).h((int) c0456b1.g);
                            c0456b1.e = z8 ? 1 : 0;
                    }
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        this.f11721d0 = h6;
        if (this.e) {
            h6 = new Qq(h6, this.f11722f);
        }
        this.f11721d0 = h6;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return Iu.f8795o;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        E1.h hVar = new E1.h(6, false);
        B b2 = (B) g;
        long j6 = b2.f7256m;
        long j7 = 1024;
        if (j6 != -1 && j6 <= 1024) {
            j7 = j6;
        }
        C0660fo c0660fo = (C0660fo) hVar.f1071l;
        B b6 = (B) g;
        b6.D(c0660fo.f12171a, 0, 4, false);
        long C2 = c0660fo.C();
        hVar.f1070k = 4;
        while (true) {
            if (C2 != 440786851) {
                int i6 = (int) j7;
                int i7 = hVar.f1070k + 1;
                hVar.f1070k = i7;
                if (i7 == i6) {
                    break;
                }
                b6.D(c0660fo.f12171a, 0, 1, false);
                C2 = ((C2 << 8) & (-256)) | (c0660fo.f12171a[0] & 255);
            } else {
                long q5 = hVar.q(b2);
                long j8 = hVar.f1070k;
                if (q5 != Long.MIN_VALUE) {
                    long j9 = j8 + q5;
                    if (j6 == -1 || j9 < j6) {
                        while (true) {
                            long j10 = hVar.f1070k;
                            if (j10 < j9) {
                                if (hVar.q(b2) != Long.MIN_VALUE) {
                                    long q6 = hVar.q(b2);
                                    if (q6 < 0) {
                                        break;
                                    }
                                    if (q6 != 0) {
                                        int i8 = (int) q6;
                                        b6.g(i8, false);
                                        hVar.f1070k += i8;
                                    }
                                } else {
                                    break;
                                }
                            } else if (j10 == j9) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void l(int i6) {
        if (this.f11738w != null) {
            return;
        }
        throw C1303ua.a(null, "Element " + i6 + " must be in a TrackEntry");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ce A[EDGE_INSN: B:50:0x00ce->B:49:0x00ce BREAK  A[LOOP:0: B:42:0x00bd->B:46:0x00cb], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(C0499c1 c0499c1, long j6, int i6, int i7, int i8) {
        char c6;
        byte[] q5;
        int i9;
        int i10;
        int i11;
        C0498c0 c0498c0 = c0499c1.f11563U;
        if (c0498c0 != null) {
            c0498c0.b(c0499c1.f11567Y, j6, i6, i7, i8, c0499c1.f11576j);
        } else {
            if ("S_TEXT/UTF8".equals(c0499c1.f11570b) || "S_TEXT/ASS".equals(c0499c1.f11570b) || "S_TEXT/WEBVTT".equals(c0499c1.f11570b)) {
                if (this.f11700M > 1) {
                    AbstractC0821jb.x("Skipping subtitle sample in laced block.");
                } else {
                    long j7 = this.f11698K;
                    if (j7 == -9223372036854775807L) {
                        AbstractC0821jb.x("Skipping subtitle sample with no duration.");
                    } else {
                        String str = c0499c1.f11570b;
                        C0660fo c0660fo = this.f11728m;
                        byte[] bArr = c0660fo.f12171a;
                        int hashCode = str.hashCode();
                        if (hashCode != 738597099) {
                            if (hashCode != 1045209816) {
                                if (hashCode == 1422270023 && str.equals("S_TEXT/UTF8")) {
                                    c6 = 0;
                                    if (c6 == 0) {
                                        if (c6 != 1) {
                                            if (c6 == 2) {
                                                q5 = q(j7, 1000L, "%02d:%02d:%02d.%03d");
                                                i9 = 25;
                                            } else {
                                                throw new IllegalArgumentException();
                                            }
                                        } else {
                                            q5 = q(j7, 10000L, "%01d:%02d:%02d:%02d");
                                            i9 = 21;
                                        }
                                    } else {
                                        q5 = q(j7, 1000L, "%02d:%02d:%02d,%03d");
                                        i9 = 19;
                                    }
                                    System.arraycopy(q5, 0, bArr, i9, q5.length);
                                    i10 = c0660fo.f12172b;
                                    while (true) {
                                        if (i10 >= c0660fo.f12173c) {
                                            break;
                                        }
                                        if (c0660fo.f12171a[i10] == 0) {
                                            c0660fo.h(i10);
                                            break;
                                        }
                                        i10++;
                                    }
                                    c0499c1.f11567Y.f(c0660fo.f12173c, c0660fo);
                                    i11 = i7 + c0660fo.f12173c;
                                    if ((i6 & 268435456) != 0) {
                                        int i12 = this.f11700M;
                                        C0660fo c0660fo2 = this.f11731p;
                                        if (i12 > 1) {
                                            c0660fo2.f(0);
                                        } else {
                                            int i13 = c0660fo2.f12173c;
                                            c0499c1.f11567Y.a(c0660fo2, i13, 2);
                                            i11 += i13;
                                        }
                                    }
                                    c0499c1.f11567Y.e(j6, i6, i11, i8, c0499c1.f11576j);
                                }
                                c6 = 65535;
                                if (c6 == 0) {
                                }
                                System.arraycopy(q5, 0, bArr, i9, q5.length);
                                i10 = c0660fo.f12172b;
                                while (true) {
                                    if (i10 >= c0660fo.f12173c) {
                                    }
                                    i10++;
                                }
                                c0499c1.f11567Y.f(c0660fo.f12173c, c0660fo);
                                i11 = i7 + c0660fo.f12173c;
                                if ((i6 & 268435456) != 0) {
                                }
                                c0499c1.f11567Y.e(j6, i6, i11, i8, c0499c1.f11576j);
                            } else {
                                if (str.equals("S_TEXT/WEBVTT")) {
                                    c6 = 2;
                                    if (c6 == 0) {
                                    }
                                    System.arraycopy(q5, 0, bArr, i9, q5.length);
                                    i10 = c0660fo.f12172b;
                                    while (true) {
                                        if (i10 >= c0660fo.f12173c) {
                                        }
                                        i10++;
                                    }
                                    c0499c1.f11567Y.f(c0660fo.f12173c, c0660fo);
                                    i11 = i7 + c0660fo.f12173c;
                                    if ((i6 & 268435456) != 0) {
                                    }
                                    c0499c1.f11567Y.e(j6, i6, i11, i8, c0499c1.f11576j);
                                }
                                c6 = 65535;
                                if (c6 == 0) {
                                }
                                System.arraycopy(q5, 0, bArr, i9, q5.length);
                                i10 = c0660fo.f12172b;
                                while (true) {
                                    if (i10 >= c0660fo.f12173c) {
                                    }
                                    i10++;
                                }
                                c0499c1.f11567Y.f(c0660fo.f12173c, c0660fo);
                                i11 = i7 + c0660fo.f12173c;
                                if ((i6 & 268435456) != 0) {
                                }
                                c0499c1.f11567Y.e(j6, i6, i11, i8, c0499c1.f11576j);
                            }
                        } else {
                            if (str.equals("S_TEXT/ASS")) {
                                c6 = 1;
                                if (c6 == 0) {
                                }
                                System.arraycopy(q5, 0, bArr, i9, q5.length);
                                i10 = c0660fo.f12172b;
                                while (true) {
                                    if (i10 >= c0660fo.f12173c) {
                                    }
                                    i10++;
                                }
                                c0499c1.f11567Y.f(c0660fo.f12173c, c0660fo);
                                i11 = i7 + c0660fo.f12173c;
                                if ((i6 & 268435456) != 0) {
                                }
                                c0499c1.f11567Y.e(j6, i6, i11, i8, c0499c1.f11576j);
                            }
                            c6 = 65535;
                            if (c6 == 0) {
                            }
                            System.arraycopy(q5, 0, bArr, i9, q5.length);
                            i10 = c0660fo.f12172b;
                            while (true) {
                                if (i10 >= c0660fo.f12173c) {
                                }
                                i10++;
                            }
                            c0499c1.f11567Y.f(c0660fo.f12173c, c0660fo);
                            i11 = i7 + c0660fo.f12173c;
                            if ((i6 & 268435456) != 0) {
                            }
                            c0499c1.f11567Y.e(j6, i6, i11, i8, c0499c1.f11576j);
                        }
                    }
                }
            }
            i11 = i7;
            if ((i6 & 268435456) != 0) {
            }
            c0499c1.f11567Y.e(j6, i6, i11, i8, c0499c1.f11576j);
        }
        this.f11695H = true;
    }

    public final void n(B b2, int i6) {
        C0660fo c0660fo = this.f11724i;
        if (c0660fo.f12173c >= i6) {
            return;
        }
        byte[] bArr = c0660fo.f12171a;
        if (bArr.length < i6) {
            int length = bArr.length;
            c0660fo.d(Math.max(length + length, i6));
        }
        byte[] bArr2 = c0660fo.f12171a;
        int i7 = c0660fo.f12173c;
        b2.C(bArr2, i7, i6 - i7, false);
        c0660fo.h(i6);
    }

    public final void o() {
        this.f11708U = 0;
        this.f11709V = 0;
        this.f11710W = 0;
        this.f11711X = false;
        this.f11712Y = false;
        this.f11713Z = false;
        this.f11715a0 = 0;
        this.f11717b0 = (byte) 0;
        this.f11719c0 = false;
        this.f11727l.f(0);
    }

    public final void p(B b2, byte[] bArr, int i6) {
        int length = bArr.length;
        int i7 = length + i6;
        C0660fo c0660fo = this.f11728m;
        byte[] bArr2 = c0660fo.f12171a;
        if (bArr2.length < i7) {
            byte[] copyOf = Arrays.copyOf(bArr, i7 + i6);
            c0660fo.g(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, length);
        }
        b2.C(c0660fo.f12171a, length, i6, false);
        c0660fo.i(0);
        c0660fo.h(i7);
    }

    public C0543d1(C0456b1 c0456b1, int i6, W1 w1) {
        this.f11734s = -1L;
        this.f11735t = -9223372036854775807L;
        this.f11736u = -9223372036854775807L;
        this.f11737v = -9223372036854775807L;
        this.f11689B = -1L;
        this.f11690C = -1L;
        this.f11691D = -9223372036854775807L;
        this.f11714a = c0456b1;
        c0456b1.f11406d = new C0922lo(2, this);
        this.f11722f = w1;
        this.f11720d = true;
        this.e = (i6 & 2) == 0;
        this.f11716b = new C0586e1(0);
        this.f11718c = new SparseArray();
        this.f11724i = new C0660fo(4);
        this.f11725j = new C0660fo(ByteBuffer.allocate(4).putInt(-1).array());
        this.f11726k = new C0660fo(4);
        this.g = new C0660fo(AbstractC0821jb.f12643I);
        this.f11723h = new C0660fo(4);
        this.f11727l = new C0660fo();
        this.f11728m = new C0660fo();
        this.f11729n = new C0660fo(8);
        this.f11730o = new C0660fo();
        this.f11731p = new C0660fo();
        this.f11701N = new int[1];
    }
}
