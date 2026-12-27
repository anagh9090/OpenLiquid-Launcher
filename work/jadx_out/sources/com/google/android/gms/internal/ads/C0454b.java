package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0454b extends VE {
    public static final int[] h1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* renamed from: i1, reason: collision with root package name */
    public static boolean f11376i1;
    public static boolean j1;

    /* renamed from: G0, reason: collision with root package name */
    public final Context f11377G0;

    /* renamed from: H0, reason: collision with root package name */
    public final BG f11378H0;

    /* renamed from: I0, reason: collision with root package name */
    public final C1066p f11379I0;

    /* renamed from: J0, reason: collision with root package name */
    public final boolean f11380J0;

    /* renamed from: K0, reason: collision with root package name */
    public final C0628f f11381K0;

    /* renamed from: L0, reason: collision with root package name */
    public final C0584e f11382L0;

    /* renamed from: M0, reason: collision with root package name */
    public boolean f11383M0;

    /* renamed from: N0, reason: collision with root package name */
    public boolean f11384N0;

    /* renamed from: O0, reason: collision with root package name */
    public I2.F f11385O0;

    /* renamed from: P0, reason: collision with root package name */
    public boolean f11386P0;

    /* renamed from: Q0, reason: collision with root package name */
    public boolean f11387Q0;

    /* renamed from: R0, reason: collision with root package name */
    public Surface f11388R0;

    /* renamed from: S0, reason: collision with root package name */
    public C0541d f11389S0;

    /* renamed from: T0, reason: collision with root package name */
    public boolean f11390T0;
    public int U0;

    /* renamed from: V0, reason: collision with root package name */
    public long f11391V0;

    /* renamed from: W0, reason: collision with root package name */
    public int f11392W0;

    /* renamed from: X0, reason: collision with root package name */
    public int f11393X0;

    /* renamed from: Y0, reason: collision with root package name */
    public int f11394Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public long f11395Z0;

    /* renamed from: a1, reason: collision with root package name */
    public int f11396a1;

    /* renamed from: b1, reason: collision with root package name */
    public long f11397b1;

    /* renamed from: c1, reason: collision with root package name */
    public C1265tg f11398c1;

    /* renamed from: d1, reason: collision with root package name */
    public C1265tg f11399d1;

    /* renamed from: e1, reason: collision with root package name */
    public boolean f11400e1;

    /* renamed from: f1, reason: collision with root package name */
    public int f11401f1;

    /* renamed from: g1, reason: collision with root package name */
    public int f11402g1;

    public C0454b(Context context, C0441an c0441an, Handler handler, WC wc) {
        super(2, c0441an, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.f11377G0 = applicationContext;
        this.f11379I0 = new C1066p(handler, wc);
        Ns ns = new Ns(applicationContext, new C0628f(applicationContext, this));
        K.W(!ns.f9508k);
        if (((AG) ns.f9512o) == null) {
            if (((C1522zG) ns.f9511n) == null) {
                ns.f9511n = new Object();
            }
            ns.f9512o = new AG((C1522zG) ns.f9511n);
        }
        CG cg = new CG(ns);
        ns.f9508k = true;
        this.f11378H0 = cg.f7463a;
        C0628f c0628f = cg.f7464b;
        K.w(c0628f);
        this.f11381K0 = c0628f;
        this.f11382L0 = new C0584e();
        this.f11380J0 = "NVIDIA".equals(AbstractC1230sp.f14160c);
        this.U0 = 1;
        this.f11398c1 = C1265tg.f14311d;
        this.f11402g1 = 0;
        this.f11399d1 = null;
        this.f11401f1 = -1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x04c3, code lost:
    
        if (r0.equals("deb") != false) goto L508;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x07a0, code lost:
    
        if (r13.equals("JSN-L21") == false) goto L516;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean t0(String str) {
        char c6;
        char c7;
        boolean z5 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C0454b.class) {
            if (!f11376i1) {
                int i6 = AbstractC1230sp.f14158a;
                char c8 = 28;
                if (i6 <= 28) {
                    String str2 = AbstractC1230sp.f14159b;
                    switch (str2.hashCode()) {
                        case -1339091551:
                            if (str2.equals("dangal")) {
                                c7 = 1;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case -1220081023:
                            if (str2.equals("dangalFHD")) {
                                c7 = 3;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case -1220066608:
                            if (str2.equals("dangalUHD")) {
                                c7 = 2;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case -1012436106:
                            if (str2.equals("oneday")) {
                                c7 = 7;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case -760312546:
                            if (str2.equals("aquaman")) {
                                c7 = 0;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case -64886864:
                            if (str2.equals("magnolia")) {
                                c7 = 4;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 3415681:
                            if (str2.equals("once")) {
                                c7 = 6;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 825323514:
                            if (str2.equals("machuca")) {
                                c7 = 5;
                                break;
                            }
                            c7 = 65535;
                            break;
                        default:
                            c7 = 65535;
                            break;
                    }
                    switch (c7) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            z5 = true;
                            break;
                    }
                    j1 = z5;
                    f11376i1 = true;
                }
                if (i6 > 27 || !"HWEML".equals(AbstractC1230sp.f14159b)) {
                    String str3 = AbstractC1230sp.f14161d;
                    switch (str3.hashCode()) {
                        case -349662828:
                            if (str3.equals("AFTJMST12")) {
                                c6 = 6;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -321033677:
                            if (str3.equals("AFTKMST12")) {
                                c6 = 7;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 2006354:
                            if (str3.equals("AFTA")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 2006367:
                            if (str3.equals("AFTN")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 2006371:
                            if (str3.equals("AFTR")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1785421873:
                            if (str3.equals("AFTEU011")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1785421876:
                            if (str3.equals("AFTEU014")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1798172390:
                            if (str3.equals("AFTSO001")) {
                                c6 = '\b';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 2119412532:
                            if (str3.equals("AFTEUFF014")) {
                                c6 = 5;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    switch (c6) {
                        default:
                            if (i6 <= 26) {
                                String str4 = AbstractC1230sp.f14159b;
                                switch (str4.hashCode()) {
                                    case -2144781245:
                                        if (str4.equals("GIONEE_SWW1609")) {
                                            c8 = '6';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -2144781185:
                                        if (str4.equals("GIONEE_SWW1627")) {
                                            c8 = '7';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -2144781160:
                                        if (str4.equals("GIONEE_SWW1631")) {
                                            c8 = '8';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -2097309513:
                                        if (str4.equals("K50a40")) {
                                            c8 = 'J';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -2022874474:
                                        if (str4.equals("CP8676_I02")) {
                                            c8 = 22;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1978993182:
                                        if (str4.equals("NX541J")) {
                                            c8 = 'Y';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1978990237:
                                        if (str4.equals("NX573J")) {
                                            c8 = 'Z';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1936688988:
                                        if (str4.equals("PGN528")) {
                                            c8 = 'e';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1936688066:
                                        if (str4.equals("PGN610")) {
                                            c8 = 'f';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1936688065:
                                        if (str4.equals("PGN611")) {
                                            c8 = 'g';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1931988508:
                                        if (str4.equals("AquaPowerM")) {
                                            c8 = '\r';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1885099851:
                                        if (str4.equals("RAIJIN")) {
                                            c8 = 't';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1696512866:
                                        if (str4.equals("XT1663")) {
                                            c8 = 137;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1680025915:
                                        if (str4.equals("ComioS1")) {
                                            c8 = 21;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1615810839:
                                        if (str4.equals("Phantom6")) {
                                            c8 = 'h';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1600724499:
                                        if (str4.equals("pacificrim")) {
                                            c8 = '_';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1554255044:
                                        if (str4.equals("vernee_M5")) {
                                            c8 = 130;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1481772737:
                                        if (str4.equals("panell_dl")) {
                                            c8 = 'a';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1481772730:
                                        if (str4.equals("panell_ds")) {
                                            c8 = 'b';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1481772729:
                                        if (str4.equals("panell_dt")) {
                                            c8 = 'c';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1320080169:
                                        if (str4.equals("GiONEE_GBL7319")) {
                                            c8 = '4';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1217592143:
                                        if (str4.equals("BRAVIA_ATV2")) {
                                            c8 = 18;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1180384755:
                                        if (str4.equals("iris60")) {
                                            c8 = 'F';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1139198265:
                                        if (str4.equals("Slate_Pro")) {
                                            c8 = 'v';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1052835013:
                                        if (str4.equals("namath")) {
                                            c8 = 'W';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -993250464:
                                        if (str4.equals("A10-70F")) {
                                            c8 = 5;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -993250458:
                                        if (str4.equals("A10-70L")) {
                                            c8 = 6;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -965403638:
                                        if (str4.equals("s905x018")) {
                                            c8 = 'x';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -958336948:
                                        if (str4.equals("ELUGA_Ray_X")) {
                                            c8 = '\"';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -879245230:
                                        if (str4.equals("tcl_eu")) {
                                            c8 = '~';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -842500323:
                                        if (str4.equals("nicklaus_f")) {
                                            c8 = 'X';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -821392978:
                                        if (str4.equals("A7000-a")) {
                                            c8 = '\t';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -797483286:
                                        if (str4.equals("SVP-DTV15")) {
                                            c8 = 'w';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -794946968:
                                        if (str4.equals("watson")) {
                                            c8 = 131;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -788334647:
                                        if (str4.equals("whyred")) {
                                            c8 = 132;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -782144577:
                                        if (str4.equals("OnePlus5T")) {
                                            c8 = '[';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -575125681:
                                        if (str4.equals("GiONEE_CBL7513")) {
                                            c8 = '3';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -521118391:
                                        if (str4.equals("GIONEE_GBL7360")) {
                                            c8 = '5';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -430914369:
                                        if (str4.equals("Pixi4-7_3G")) {
                                            c8 = 'i';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -290434366:
                                        if (str4.equals("taido_row")) {
                                            c8 = 'y';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -282781963:
                                        if (str4.equals("BLACK-1X")) {
                                            c8 = 17;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -277133239:
                                        if (str4.equals("Z12_PRO")) {
                                            c8 = 138;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -173639913:
                                        if (str4.equals("ELUGA_A3_Pro")) {
                                            c8 = 31;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -56598463:
                                        if (str4.equals("woods_fn")) {
                                            c8 = 134;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2126:
                                        if (str4.equals("C1")) {
                                            c8 = 20;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2564:
                                        if (str4.equals("Q5")) {
                                            c8 = 'q';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2715:
                                        if (str4.equals("V1")) {
                                            c8 = 127;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2719:
                                        if (str4.equals("V5")) {
                                            c8 = 129;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 3091:
                                        if (str4.equals("b5")) {
                                            c8 = 16;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 3483:
                                        if (str4.equals("mh")) {
                                            c8 = 'T';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 73405:
                                        if (str4.equals("JGZ")) {
                                            c8 = 'I';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 75537:
                                        if (str4.equals("M04")) {
                                            c8 = 'O';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 75739:
                                        if (str4.equals("M5c")) {
                                            c8 = 'P';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 76779:
                                        if (str4.equals("MX6")) {
                                            c8 = 'V';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 78669:
                                        if (str4.equals("P85")) {
                                            c8 = '^';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 79305:
                                        if (str4.equals("PLE")) {
                                            c8 = 'k';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 80618:
                                        if (str4.equals("QX1")) {
                                            c8 = 's';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 88274:
                                        if (str4.equals("Z80")) {
                                            c8 = 139;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 98846:
                                        if (str4.equals("cv1")) {
                                            c8 = 26;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 98848:
                                        if (str4.equals("cv3")) {
                                            c8 = 27;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 99329:
                                        break;
                                    case 101481:
                                        if (str4.equals("flo")) {
                                            c8 = '1';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1513190:
                                        if (str4.equals("1601")) {
                                            c8 = 0;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1514184:
                                        if (str4.equals("1713")) {
                                            c8 = 1;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1514185:
                                        if (str4.equals("1714")) {
                                            c8 = 2;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2133089:
                                        if (str4.equals("F01H")) {
                                            c8 = '$';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2133091:
                                        if (str4.equals("F01J")) {
                                            c8 = '%';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2133120:
                                        if (str4.equals("F02H")) {
                                            c8 = '&';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2133151:
                                        if (str4.equals("F03H")) {
                                            c8 = '\'';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2133182:
                                        if (str4.equals("F04H")) {
                                            c8 = '(';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2133184:
                                        if (str4.equals("F04J")) {
                                            c8 = ')';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2436959:
                                        if (str4.equals("P681")) {
                                            c8 = ']';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2463773:
                                        if (str4.equals("Q350")) {
                                            c8 = 'm';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2464648:
                                        if (str4.equals("Q427")) {
                                            c8 = 'o';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2689555:
                                        if (str4.equals("XE2X")) {
                                            c8 = 136;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 3154429:
                                        if (str4.equals("fugu")) {
                                            c8 = '2';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 3284551:
                                        if (str4.equals("kate")) {
                                            c8 = 'K';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 3351335:
                                        if (str4.equals("mido")) {
                                            c8 = 'U';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 3386211:
                                        if (str4.equals("p212")) {
                                            c8 = '\\';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 41325051:
                                        if (str4.equals("MEIZU_M5")) {
                                            c8 = 'S';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 51349633:
                                        if (str4.equals("601LV")) {
                                            c8 = 3;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 51350594:
                                        if (str4.equals("602LV")) {
                                            c8 = 4;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 55178625:
                                        if (str4.equals("Aura_Note_2")) {
                                            c8 = 15;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 61542055:
                                        if (str4.equals("A1601")) {
                                            c8 = 7;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 65355429:
                                        if (str4.equals("E5643")) {
                                            c8 = 30;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 66214468:
                                        if (str4.equals("F3111")) {
                                            c8 = '*';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 66214470:
                                        if (str4.equals("F3113")) {
                                            c8 = '+';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 66214473:
                                        if (str4.equals("F3116")) {
                                            c8 = ',';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 66215429:
                                        if (str4.equals("F3211")) {
                                            c8 = '-';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 66215431:
                                        if (str4.equals("F3213")) {
                                            c8 = '.';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 66215433:
                                        if (str4.equals("F3215")) {
                                            c8 = '/';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 66216390:
                                        if (str4.equals("F3311")) {
                                            c8 = '0';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 76402249:
                                        if (str4.equals("PRO7S")) {
                                            c8 = 'l';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 76404105:
                                        if (str4.equals("Q4260")) {
                                            c8 = 'n';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 76404911:
                                        if (str4.equals("Q4310")) {
                                            c8 = 'p';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 80963634:
                                        if (str4.equals("V23GB")) {
                                            c8 = 128;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 82882791:
                                        if (str4.equals("X3_HK")) {
                                            c8 = 135;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 98715550:
                                        if (str4.equals("i9031")) {
                                            c8 = 'C';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 101370885:
                                        if (str4.equals("l5460")) {
                                            c8 = 'L';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 102844228:
                                        if (str4.equals("le_x6")) {
                                            c8 = 'M';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 165221241:
                                        if (str4.equals("A2016a40")) {
                                            c8 = '\b';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 182191441:
                                        if (str4.equals("CPY83_I00")) {
                                            c8 = 25;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 245388979:
                                        if (str4.equals("marino_f")) {
                                            c8 = 'R';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 287431619:
                                        if (str4.equals("griffin")) {
                                            c8 = '<';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 307593612:
                                        if (str4.equals("A7010a48")) {
                                            c8 = 11;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 308517133:
                                        if (str4.equals("A7020a48")) {
                                            c8 = '\f';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 316215098:
                                        if (str4.equals("TB3-730F")) {
                                            c8 = 'z';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 316215116:
                                        if (str4.equals("TB3-730X")) {
                                            c8 = '{';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 316246811:
                                        if (str4.equals("TB3-850F")) {
                                            c8 = '|';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 316246818:
                                        if (str4.equals("TB3-850M")) {
                                            c8 = '}';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 407160593:
                                        if (str4.equals("Pixi5-10_4G")) {
                                            c8 = 'j';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 507412548:
                                        if (str4.equals("QM16XE_U")) {
                                            c8 = 'r';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 793982701:
                                        if (str4.equals("GIONEE_WBL5708")) {
                                            c8 = '9';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 794038622:
                                        if (str4.equals("GIONEE_WBL7365")) {
                                            c8 = ':';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 794040393:
                                        if (str4.equals("GIONEE_WBL7519")) {
                                            c8 = ';';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 835649806:
                                        if (str4.equals("manning")) {
                                            c8 = 'Q';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 917340916:
                                        if (str4.equals("A7000plus")) {
                                            c8 = '\n';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 958008161:
                                        if (str4.equals("j2xlteins")) {
                                            c8 = 'H';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1060579533:
                                        if (str4.equals("panell_d")) {
                                            c8 = '`';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1150207623:
                                        if (str4.equals("LS-5017")) {
                                            c8 = 'N';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1176899427:
                                        if (str4.equals("itel_S41")) {
                                            c8 = 'G';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1280332038:
                                        if (str4.equals("hwALE-H")) {
                                            c8 = '>';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1306947716:
                                        if (str4.equals("EverStar_S")) {
                                            c8 = '#';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1349174697:
                                        if (str4.equals("htc_e56ml_dtul")) {
                                            c8 = '=';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1522194893:
                                        if (str4.equals("woods_f")) {
                                            c8 = 133;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1691543273:
                                        if (str4.equals("CPH1609")) {
                                            c8 = 23;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1691544261:
                                        if (str4.equals("CPH1715")) {
                                            c8 = 24;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1709443163:
                                        if (str4.equals("iball8735_9806")) {
                                            c8 = 'D';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1865889110:
                                        if (str4.equals("santoni")) {
                                            c8 = 'u';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1906253259:
                                        if (str4.equals("PB2-670M")) {
                                            c8 = 'd';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 1977196784:
                                        if (str4.equals("Infinix-X572")) {
                                            c8 = 'E';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2006372676:
                                        if (str4.equals("BRAVIA_ATV3_4K")) {
                                            c8 = 19;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2019281702:
                                        if (str4.equals("DM-01K")) {
                                            c8 = 29;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2029784656:
                                        if (str4.equals("HWBLN-H")) {
                                            c8 = '?';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2030379515:
                                        if (str4.equals("HWCAM-H")) {
                                            c8 = '@';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2033393791:
                                        if (str4.equals("ASUS_X00AD_2")) {
                                            c8 = 14;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2047190025:
                                        if (str4.equals("ELUGA_Note")) {
                                            c8 = ' ';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2047252157:
                                        if (str4.equals("ELUGA_Prim")) {
                                            c8 = '!';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2048319463:
                                        if (str4.equals("HWVNS-H")) {
                                            c8 = 'A';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 2048855701:
                                        if (str4.equals("HWWAS-H")) {
                                            c8 = 'B';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    default:
                                        c8 = 65535;
                                        break;
                                }
                                switch (c8) {
                                    default:
                                        if (str3.hashCode() == -594534941) {
                                            break;
                                        }
                                        break;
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
                                    case '!':
                                    case '\"':
                                    case '#':
                                    case '$':
                                    case '%':
                                    case '&':
                                    case '\'':
                                    case '(':
                                    case ')':
                                    case '*':
                                    case '+':
                                    case ',':
                                    case '-':
                                    case '.':
                                    case '/':
                                    case '0':
                                    case '1':
                                    case '2':
                                    case '3':
                                    case '4':
                                    case '5':
                                    case '6':
                                    case '7':
                                    case '8':
                                    case '9':
                                    case ':':
                                    case ';':
                                    case '<':
                                    case '=':
                                    case '>':
                                    case '?':
                                    case '@':
                                    case 'A':
                                    case 'B':
                                    case 'C':
                                    case 'D':
                                    case 'E':
                                    case 'F':
                                    case 'G':
                                    case 'H':
                                    case 'I':
                                    case 'J':
                                    case 'K':
                                    case 'L':
                                    case 'M':
                                    case 'N':
                                    case 'O':
                                    case 'P':
                                    case 'Q':
                                    case 'R':
                                    case 'S':
                                    case 'T':
                                    case 'U':
                                    case 'V':
                                    case 'W':
                                    case 'X':
                                    case 'Y':
                                    case 'Z':
                                    case '[':
                                    case '\\':
                                    case ']':
                                    case '^':
                                    case '_':
                                    case '`':
                                    case 'a':
                                    case 'b':
                                    case 'c':
                                    case 'd':
                                    case 'e':
                                    case 'f':
                                    case 'g':
                                    case 'h':
                                    case 'i':
                                    case 'j':
                                    case 'k':
                                    case 'l':
                                    case 'm':
                                    case 'n':
                                    case 'o':
                                    case 'p':
                                    case 'q':
                                    case 'r':
                                    case 's':
                                    case 't':
                                    case 'u':
                                    case 'v':
                                    case 'w':
                                    case 'x':
                                    case 'y':
                                    case 'z':
                                    case '{':
                                    case '|':
                                    case '}':
                                    case '~':
                                    case 127:
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case 134:
                                    case 135:
                                    case 136:
                                    case 137:
                                    case 138:
                                    case 139:
                                        break;
                                }
                            }
                            break;
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case '\b':
                            break;
                    }
                    j1 = z5;
                    f11376i1 = true;
                }
                z5 = true;
                j1 = z5;
                f11376i1 = true;
            }
        }
        return j1;
    }

    public static List u0(Context context, A0 a02, boolean z5, boolean z6) {
        List c6;
        String str = a02.f7130m;
        if (str == null) {
            return Iu.f8795o;
        }
        if (AbstractC1230sp.f14158a >= 26 && "video/dolby-vision".equals(str) && !GG.a(context)) {
            String b2 = AbstractC0470bF.b(a02);
            if (b2 == null) {
                c6 = Iu.f8795o;
            } else {
                c6 = AbstractC0470bF.c(b2, z5, z6);
            }
            if (!c6.isEmpty()) {
                return c6;
            }
        }
        return AbstractC0470bF.d(a02, z5, z6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0075, code lost:
    
        if (r3.equals("video/av01") != false) goto L42;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x0083. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int x0(OE oe, A0 a02) {
        int i6;
        int intValue;
        int i7 = a02.f7135r;
        if (i7 != -1 && (i6 = a02.f7136s) != -1) {
            String str = a02.f7130m;
            str.getClass();
            char c6 = 2;
            if ("video/dolby-vision".equals(str)) {
                Pair a6 = AbstractC0470bF.a(a02);
                if (a6 != null && ((intValue = ((Integer) a6.first).intValue()) == 512 || intValue == 1 || intValue == 2)) {
                    str = "video/avc";
                } else {
                    str = "video/hevc";
                }
            }
            int i8 = 4;
            switch (str.hashCode()) {
                case -1664118616:
                    if (str.equals("video/3gpp")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1662735862:
                    break;
                case -1662541442:
                    if (str.equals("video/hevc")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1187890754:
                    if (str.equals("video/mp4v-es")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1331836730:
                    if (str.equals("video/avc")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1599127256:
                    if (str.equals("video/x-vnd.on2.vp8")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1599127257:
                    if (str.equals("video/x-vnd.on2.vp9")) {
                        c6 = 6;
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
                    return ((i7 * i6) * 3) / i8;
                case 4:
                    return Math.max(2097152, ((i7 * i6) * 3) / 4);
                case 5:
                    String str2 = AbstractC1230sp.f14161d;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(AbstractC1230sp.f14160c) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !oe.f9581f)))) {
                        return ((((i6 + 15) / 16) * ((i7 + 15) / 16)) * 768) / 4;
                    }
                    break;
                case 6:
                    i8 = 8;
                    return ((i7 * i6) * 3) / i8;
            }
        }
        return -1;
    }

    public static int y0(OE oe, A0 a02) {
        if (a02.f7131n != -1) {
            List list = a02.f7132o;
            int size = list.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                i6 += ((byte[]) list.get(i7)).length;
            }
            return a02.f7131n + i6;
        }
        return x0(oe, a02);
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final boolean C(OE oe) {
        if (this.f11388R0 == null && !w0(oe)) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final int J(C1110q c1110q, A0 a02) {
        boolean z5;
        boolean z6;
        int i6;
        int i7;
        int i8;
        int i9 = 1;
        int i10 = 128;
        if (!AbstractC0734ha.g(a02.f7130m)) {
            return 128;
        }
        int i11 = 0;
        if (a02.f7133p != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        Context context = this.f11377G0;
        List u02 = u0(context, a02, z5, false);
        if (z5 && u02.isEmpty()) {
            u02 = u0(context, a02, false, false);
        }
        if (!u02.isEmpty()) {
            if (a02.f7118G != 0) {
                i9 = 2;
            } else {
                OE oe = (OE) u02.get(0);
                boolean c6 = oe.c(a02);
                if (!c6) {
                    for (int i12 = 1; i12 < u02.size(); i12++) {
                        OE oe2 = (OE) u02.get(i12);
                        if (oe2.c(a02)) {
                            oe = oe2;
                            z6 = false;
                            c6 = true;
                            break;
                        }
                    }
                }
                z6 = true;
                if (true != c6) {
                    i6 = 3;
                } else {
                    i6 = 4;
                }
                if (true != oe.d(a02)) {
                    i7 = 8;
                } else {
                    i7 = 16;
                }
                if (true != oe.g) {
                    i8 = 0;
                } else {
                    i8 = 64;
                }
                if (true != z6) {
                    i10 = 0;
                }
                if (AbstractC1230sp.f14158a >= 26 && "video/dolby-vision".equals(a02.f7130m) && !GG.a(context)) {
                    i10 = 256;
                }
                if (c6) {
                    List u03 = u0(context, a02, z5, true);
                    if (!u03.isEmpty()) {
                        Pattern pattern = AbstractC0470bF.f11464a;
                        ArrayList arrayList = new ArrayList(u03);
                        Collections.sort(arrayList, new WE(new GD(a02)));
                        OE oe3 = (OE) arrayList.get(0);
                        if (oe3.c(a02) && oe3.d(a02)) {
                            i11 = 32;
                        }
                    }
                }
                return i6 | i7 | i11 | i8 | i10;
            }
        }
        return i9 | 128;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final LC K(OE oe, A0 a02, A0 a03) {
        int i6;
        int i7;
        LC a6 = oe.a(a02, a03);
        I2.F f6 = this.f11385O0;
        f6.getClass();
        int i8 = a03.f7135r;
        int i9 = f6.f1553a;
        int i10 = a6.e;
        if (i8 > i9 || a03.f7136s > f6.f1554b) {
            i10 |= 256;
        }
        if (y0(oe, a03) > f6.f1555c) {
            i10 |= 64;
        }
        if (i10 != 0) {
            i7 = i10;
            i6 = 0;
        } else {
            i6 = a6.f9155d;
            i7 = 0;
        }
        return new LC(oe.f9577a, a02, a03, i6, i7);
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final LC L(C0620es c0620es) {
        LC L5 = super.L(c0620es);
        A0 a02 = (A0) c0620es.f12061k;
        a02.getClass();
        C1066p c1066p = this.f11379I0;
        Handler handler = c1066p.f13485a;
        if (handler != null) {
            handler.post(new RunnableC1022o(c1066p, a02, L5, 0));
        }
        return L5;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final KE O(OE oe, A0 a02, float f6) {
        boolean z5;
        PD pd;
        int i6;
        boolean z6;
        int i7;
        int i8;
        Point point;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z7;
        int i13;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        A0[] a0Arr;
        int i14;
        boolean z8;
        int i15;
        boolean z9;
        Pair a6;
        int x02;
        C0541d c0541d = this.f11389S0;
        boolean z10 = oe.f9581f;
        if (c0541d != null && c0541d.f11676k != z10) {
            v0();
        }
        String str = oe.f9579c;
        A0[] a0Arr2 = this.f10597t;
        a0Arr2.getClass();
        int i16 = a02.f7135r;
        int y02 = y0(oe, a02);
        int length = a0Arr2.length;
        float f7 = a02.f7137t;
        int i17 = a02.f7135r;
        PD pd2 = a02.f7142y;
        int i18 = a02.f7136s;
        if (length == 1) {
            if (y02 != -1 && (x02 = x0(oe, a02)) != -1) {
                y02 = Math.min((int) (y02 * 1.5f), x02);
            }
            i6 = i18;
            z5 = z10;
            pd = pd2;
        } else {
            int i19 = i18;
            int i20 = 0;
            boolean z11 = false;
            while (i20 < length) {
                A0 a03 = a0Arr2[i20];
                int i21 = i20;
                if (pd2 != null && a03.f7142y == null) {
                    S s4 = new S(a03);
                    s4.f10064x = pd2;
                    a03 = new A0(s4);
                }
                if (oe.a(a02, a03).f9155d != 0) {
                    int i22 = a03.f7136s;
                    a0Arr = a0Arr2;
                    int i23 = a03.f7135r;
                    i14 = length;
                    if (i23 == -1 || i22 == -1) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z11 |= z8;
                    int max = Math.max(i16, i23);
                    i19 = Math.max(i19, i22);
                    y02 = Math.max(y02, y0(oe, a03));
                    i16 = max;
                } else {
                    a0Arr = a0Arr2;
                    i14 = length;
                }
                i20 = i21 + 1;
                a0Arr2 = a0Arr;
                length = i14;
            }
            int i24 = i19;
            if (z11) {
                AbstractC0821jb.x("Resolutions unknown. Codec max resolution: " + i16 + "x" + i24);
                if (i18 > i17) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    i7 = i18;
                } else {
                    i7 = i17;
                }
                z5 = z10;
                if (true == z6) {
                    i8 = i17;
                } else {
                    i8 = i18;
                }
                int[] iArr = h1;
                pd = pd2;
                int i25 = 0;
                while (i25 < 9) {
                    float f8 = i8;
                    int i26 = i25;
                    float f9 = i7;
                    int i27 = iArr[i26];
                    float f10 = i27;
                    if (i27 <= i7 || (i9 = (int) (f10 * (f8 / f9))) <= i8) {
                        break;
                    }
                    int i28 = AbstractC1230sp.f14158a;
                    if (true != z6) {
                        i10 = i8;
                        i11 = i27;
                    } else {
                        i10 = i8;
                        i11 = i9;
                    }
                    if (true == z6) {
                        i12 = i27;
                    } else {
                        i12 = i9;
                    }
                    MediaCodecInfo.CodecCapabilities codecCapabilities = oe.f9580d;
                    if (codecCapabilities != null && (videoCapabilities = codecCapabilities.getVideoCapabilities()) != null) {
                        point = OE.f(videoCapabilities, i11, i12);
                    } else {
                        point = null;
                    }
                    if (point != null) {
                        i13 = i7;
                        z7 = z6;
                        if (oe.e(point.x, point.y, f7)) {
                            break;
                        }
                    } else {
                        z7 = z6;
                        i13 = i7;
                    }
                    i25 = i26 + 1;
                    i8 = i10;
                    i7 = i13;
                    z6 = z7;
                }
                point = null;
                if (point != null) {
                    i16 = Math.max(i16, point.x);
                    i6 = Math.max(i24, point.y);
                    S s5 = new S(a02);
                    s5.f10057q = i16;
                    s5.f10058r = i6;
                    y02 = Math.max(y02, x0(oe, new A0(s5)));
                    AbstractC0821jb.x("Codec max resolution adjusted to: " + i16 + "x" + i6);
                }
            } else {
                z5 = z10;
                pd = pd2;
            }
            i6 = i24;
        }
        this.f11385O0 = new I2.F(i16, i6, y02, false);
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i17);
        mediaFormat.setInteger("height", i18);
        L.I(mediaFormat, a02.f7132o);
        if (f7 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f7);
        }
        L.p(mediaFormat, "rotation-degrees", a02.f7138u);
        if (pd != null) {
            PD pd3 = pd;
            L.p(mediaFormat, "color-transfer", pd3.f9706c);
            L.p(mediaFormat, "color-standard", pd3.f9704a);
            L.p(mediaFormat, "color-range", pd3.f9705b);
            byte[] bArr = pd3.f9707d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(a02.f7130m) && (a6 = AbstractC0470bF.a(a02)) != null) {
            L.p(mediaFormat, "profile", ((Integer) a6.first).intValue());
        }
        mediaFormat.setInteger("max-width", i16);
        mediaFormat.setInteger("max-height", i6);
        L.p(mediaFormat, "max-input-size", y02);
        int i29 = AbstractC1230sp.f14158a;
        if (i29 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f6 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f6);
            }
        }
        if (this.f11380J0) {
            mediaFormat.setInteger("no-post-process", 1);
            i15 = 0;
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            i15 = 0;
        }
        if (i29 >= 35) {
            mediaFormat.setInteger("importance", Math.max(i15, -this.f11401f1));
        }
        if (this.f11388R0 == null) {
            if (w0(oe)) {
                if (this.f11389S0 == null) {
                    this.f11389S0 = C0541d.b(this.f11377G0, z5);
                }
                this.f11388R0 = this.f11389S0;
            } else {
                throw new IllegalStateException();
            }
        }
        if (this.f11383M0 && !AbstractC1230sp.e(this.f11378H0.f7301a)) {
            z9 = false;
            mediaFormat.setInteger("allow-frame-drop", 0);
        } else {
            z9 = false;
        }
        if (!this.f11383M0) {
            return new KE(oe, mediaFormat, a02, this.f11388R0);
        }
        K.W(z9);
        K.w(null);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final ArrayList P(C1110q c1110q, A0 a02) {
        List u02 = u0(this.f11377G0, a02, false, false);
        Pattern pattern = AbstractC0470bF.f11464a;
        ArrayList arrayList = new ArrayList(u02);
        Collections.sort(arrayList, new WE(new GD(a02)));
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void S(YB yb) {
        if (this.f11387Q0) {
            ByteBuffer byteBuffer = yb.f11033h;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b2 = byteBuffer.get();
                short s4 = byteBuffer.getShort();
                short s5 = byteBuffer.getShort();
                byte b6 = byteBuffer.get();
                byte b7 = byteBuffer.get();
                byteBuffer.position(0);
                if (b2 == -75 && s4 == 60 && s5 == 1 && b6 == 4) {
                    if (b7 == 0 || b7 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        LE le = this.f10559P;
                        le.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        le.i(bundle);
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void T(Exception exc) {
        AbstractC0821jb.s("Video codec error", exc);
        C1066p c1066p = this.f11379I0;
        Handler handler = c1066p.f13485a;
        if (handler != null) {
            handler.post(new RunnableC0890l(c1066p, exc, 2));
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void U(long j6, long j7, String str) {
        String str2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        C1066p c1066p = this.f11379I0;
        Handler handler = c1066p.f13485a;
        if (handler != null) {
            str2 = str;
            handler.post(new RunnableC0890l(c1066p, str2, j6, j7));
        } else {
            str2 = str;
        }
        this.f11386P0 = t0(str2);
        OE oe = this.f10566W;
        oe.getClass();
        boolean z5 = false;
        if (AbstractC1230sp.f14158a >= 29 && "video/x-vnd.on2.vp9".equals(oe.f9578b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = oe.f9580d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                if (codecProfileLevelArr[i6].profile == 16384) {
                    z5 = true;
                    break;
                }
                i6++;
            }
        }
        this.f11387Q0 = z5;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void V(String str) {
        C1066p c1066p = this.f11379I0;
        Handler handler = c1066p.f13485a;
        if (handler != null) {
            handler.post(new RunnableC0890l(c1066p, str, 4));
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void W(A0 a02, MediaFormat mediaFormat) {
        boolean z5;
        int integer;
        int integer2;
        LE le = this.f10559P;
        if (le != null) {
            le.g(this.U0);
        }
        mediaFormat.getClass();
        boolean z6 = true;
        if (mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top")) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            integer = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
        } else {
            integer = mediaFormat.getInteger("width");
        }
        if (z5) {
            integer2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
        } else {
            integer2 = mediaFormat.getInteger("height");
        }
        float f6 = a02.f7139v;
        int i6 = AbstractC1230sp.f14158a;
        int i7 = a02.f7138u;
        if (i7 == 90 || i7 == 270) {
            f6 = 1.0f / f6;
            int i8 = integer2;
            integer2 = integer;
            integer = i8;
        }
        this.f11398c1 = new C1265tg(integer, f6, integer2);
        if (this.f11383M0) {
            S s4 = new S(a02);
            s4.f10057q = integer;
            s4.f10058r = integer2;
            s4.f10060t = 0;
            s4.f10061u = f6;
            A0 a03 = new A0(s4);
            BG bg = this.f11378H0;
            bg.getClass();
            K.W(false);
            bg.f7307i.f7464b.d(a03.f7137t);
            bg.f7303c = a03;
            if (!bg.e) {
                bg.c();
                bg.e = true;
                bg.f7305f = -9223372036854775807L;
                return;
            } else {
                if (bg.f7304d == -9223372036854775807L) {
                    z6 = false;
                }
                K.W(z6);
                bg.f7305f = bg.f7304d;
                return;
            }
        }
        this.f11381K0.d(a02.f7137t);
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void Y() {
        if (this.f11383M0) {
            long j6 = this.f10540A0.f10407c;
            this.f11378H0.getClass();
        } else {
            this.f11381K0.e(2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15, types: [android.view.Surface] */
    @Override // com.google.android.gms.internal.ads.InterfaceC1343vD
    public final void a(int i6, Object obj) {
        C0541d c0541d;
        Handler handler;
        C0541d c0541d2;
        C0628f c0628f = this.f11381K0;
        BG bg = this.f11378H0;
        if (i6 != 1) {
            if (i6 != 7) {
                if (i6 != 10) {
                    if (i6 != 16) {
                        if (i6 != 4) {
                            if (i6 != 5) {
                                if (i6 != 13) {
                                    if (i6 != 14) {
                                        if (i6 == 11) {
                                            this.f10557N = (C0424aD) obj;
                                            return;
                                        }
                                        return;
                                    }
                                    obj.getClass();
                                    C1054oo c1054oo = (C1054oo) obj;
                                    if (c1054oo.f13437a != 0 && c1054oo.f13438b != 0) {
                                        Surface surface = this.f11388R0;
                                        K.w(surface);
                                        CG cg = bg.f7307i;
                                        Pair pair = cg.f7470j;
                                        if (pair == null || !((Surface) pair.first).equals(surface) || !((C1054oo) cg.f7470j.second).equals(c1054oo)) {
                                            cg.f7470j = Pair.create(surface, c1054oo);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                ArrayList arrayList = bg.f7302b;
                                arrayList.clear();
                                arrayList.addAll((List) obj);
                                bg.c();
                                this.f11400e1 = true;
                                return;
                            }
                            obj.getClass();
                            int intValue = ((Integer) obj).intValue();
                            C0802j c0802j = c0628f.f12078b;
                            if (c0802j.f12568j != intValue) {
                                c0802j.f12568j = intValue;
                                c0802j.d(true);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue2 = ((Integer) obj).intValue();
                        this.U0 = intValue2;
                        LE le = this.f10559P;
                        if (le != null) {
                            le.g(intValue2);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    this.f11401f1 = ((Integer) obj).intValue();
                    LE le2 = this.f10559P;
                    if (le2 != null && AbstractC1230sp.f14158a >= 35) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("importance", Math.max(0, -this.f11401f1));
                        le2.i(bundle);
                        return;
                    }
                    return;
                }
                obj.getClass();
                int intValue3 = ((Integer) obj).intValue();
                if (this.f11402g1 != intValue3) {
                    this.f11402g1 = intValue3;
                    return;
                }
                return;
            }
            obj.getClass();
            bg.f7307i.f7468h = (XC) obj;
            return;
        }
        if (obj instanceof Surface) {
            c0541d = (Surface) obj;
        } else {
            c0541d = null;
        }
        if (c0541d == null) {
            C0541d c0541d3 = this.f11389S0;
            if (c0541d3 != null) {
                c0541d = c0541d3;
            } else {
                OE oe = this.f10566W;
                if (oe != null && w0(oe)) {
                    c0541d = C0541d.b(this.f11377G0, oe.f9581f);
                    this.f11389S0 = c0541d;
                }
            }
        }
        Surface surface2 = this.f11388R0;
        C1066p c1066p = this.f11379I0;
        if (surface2 != c0541d) {
            this.f11388R0 = c0541d;
            if (!this.f11383M0) {
                C0802j c0802j2 = c0628f.f12078b;
                c0802j2.getClass();
                if (true == (c0541d instanceof C0541d)) {
                    c0541d2 = null;
                } else {
                    c0541d2 = c0541d;
                }
                if (c0802j2.e != c0541d2) {
                    c0802j2.b();
                    c0802j2.e = c0541d2;
                    c0802j2.d(true);
                }
                c0628f.e(1);
            }
            this.f11390T0 = false;
            int i7 = this.f10593r;
            LE le3 = this.f10559P;
            C0541d c0541d4 = c0541d;
            if (le3 != null) {
                c0541d4 = c0541d;
                if (!this.f11383M0) {
                    C0541d c0541d5 = c0541d;
                    if (AbstractC1230sp.f14158a >= 23) {
                        if (c0541d != null) {
                            c0541d5 = c0541d;
                            if (!this.f11386P0) {
                                le3.o(c0541d);
                                c0541d4 = c0541d;
                            }
                        } else {
                            c0541d5 = null;
                        }
                    }
                    y();
                    u();
                    c0541d4 = c0541d5;
                }
            }
            if (c0541d4 != null && c0541d4 != this.f11389S0) {
                C1265tg c1265tg = this.f11399d1;
                if (c1265tg != null) {
                    c1066p.c(c1265tg);
                }
                if (i7 == 2) {
                    c0628f.f12083i = true;
                    c0628f.f12082h = -9223372036854775807L;
                    return;
                }
                return;
            }
            this.f11399d1 = null;
            if (this.f11383M0) {
                CG cg2 = bg.f7307i;
                cg2.getClass();
                C1054oo.f13436c.getClass();
                cg2.f7470j = null;
                return;
            }
            return;
        }
        if (c0541d != null && c0541d != this.f11389S0) {
            C1265tg c1265tg2 = this.f11399d1;
            if (c1265tg2 != null) {
                c1066p.c(c1265tg2);
            }
            Surface surface3 = this.f11388R0;
            if (surface3 != null && this.f11390T0 && (handler = c1066p.f13485a) != null) {
                handler.post(new RunnableC0978n(c1066p, surface3, SystemClock.elapsedRealtime()));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final boolean a0(long j6, long j7, LE le, ByteBuffer byteBuffer, int i6, int i7, int i8, long j8, boolean z5, boolean z6, A0 a02) {
        BG bg = this.f11378H0;
        le.getClass();
        UE ue = this.f10540A0;
        long j9 = ue.f10407c;
        int a6 = this.f11381K0.a(j8, j6, j7, ue.f10406b, z6, this.f11382L0);
        if (a6 != 4) {
            if (z5 && !z6) {
                q0(le, i6);
                return true;
            }
            Surface surface = this.f11388R0;
            C0541d c0541d = this.f11389S0;
            C0584e c0584e = this.f11382L0;
            if (surface == c0541d && !this.f11383M0) {
                if (c0584e.f11929a < 30000) {
                    q0(le, i6);
                    s0(c0584e.f11929a);
                    return true;
                }
            } else {
                if (this.f11383M0) {
                    try {
                        bg.b(j6, j7);
                        K.W(false);
                        long j10 = bg.f7305f;
                        if (j10 != -9223372036854775807L) {
                            CG cg = bg.f7307i;
                            if (cg.f7471k == 0) {
                                long j11 = cg.f7465c.f12728b;
                                if (j11 != -9223372036854775807L && j11 >= j10) {
                                    bg.c();
                                    bg.f7305f = -9223372036854775807L;
                                }
                            }
                        }
                        K.w(null);
                        throw null;
                    } catch (C1197s e) {
                        throw g0(e, e.f14046k, false, 7001);
                    }
                }
                if (a6 != 0) {
                    if (a6 != 1) {
                        if (a6 != 2) {
                            if (a6 != 3) {
                                if (a6 != 5) {
                                    throw new IllegalStateException(String.valueOf(a6));
                                }
                            } else {
                                q0(le, i6);
                                s0(c0584e.f11929a);
                                return true;
                            }
                        } else {
                            Trace.beginSection("dropVideoBuffer");
                            le.c(i6);
                            Trace.endSection();
                            r0(0, 1);
                            s0(c0584e.f11929a);
                            return true;
                        }
                    } else {
                        long j12 = c0584e.f11930b;
                        long j13 = c0584e.f11929a;
                        int i9 = AbstractC1230sp.f14158a;
                        if (j12 == this.f11397b1) {
                            q0(le, i6);
                        } else {
                            z0(le, i6, j12);
                        }
                        s0(j13);
                        this.f11397b1 = j12;
                        return true;
                    }
                } else {
                    f0();
                    long nanoTime = System.nanoTime();
                    int i10 = AbstractC1230sp.f14158a;
                    z0(le, i6, nanoTime);
                    s0(c0584e.f11929a);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void c0() {
        int i6 = AbstractC1230sp.f14158a;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void d() {
        CG cg = this.f11378H0.f7307i;
        if (cg.f7472l == 2) {
            return;
        }
        C0530cp c0530cp = cg.f7469i;
        if (c0530cp != null) {
            c0530cp.f11659a.removeCallbacksAndMessages(null);
        }
        cg.f7470j = null;
        cg.f7472l = 2;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final NE d0(IllegalStateException illegalStateException, OE oe) {
        Surface surface = this.f11388R0;
        NE ne = new NE(illegalStateException, oe);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return ne;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void e() {
        try {
            try {
                M();
                y();
                this.f11384N0 = false;
                if (this.f11389S0 != null) {
                    v0();
                }
            } finally {
                this.f10548E0 = null;
            }
        } catch (Throwable th) {
            this.f11384N0 = false;
            if (this.f11389S0 != null) {
                v0();
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void g() {
        this.f11392W0 = 0;
        f0();
        this.f11391V0 = SystemClock.elapsedRealtime();
        this.f11395Z0 = 0L;
        this.f11396a1 = 0;
        if (this.f11383M0) {
            this.f11378H0.f7307i.f7464b.b();
        } else {
            this.f11381K0.b();
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void h() {
        int i6 = this.f11392W0;
        final C1066p c1066p = this.f11379I0;
        if (i6 > 0) {
            f0();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            final long j6 = elapsedRealtime - this.f11391V0;
            final int i7 = this.f11392W0;
            Handler handler = c1066p.f13485a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1066p c1066p2 = c1066p;
                        c1066p2.getClass();
                        int i8 = AbstractC1230sp.f14158a;
                        HD hd = c1066p2.f13486b.f10780k.f11141A;
                        DD j7 = hd.j((C1389wF) hd.f8550n.f12242o);
                        hd.i(j7, 1018, new J0.n(j7, i7, j6));
                    }
                });
            }
            this.f11392W0 = 0;
            this.f11391V0 = elapsedRealtime;
        }
        int i8 = this.f11396a1;
        if (i8 != 0) {
            long j7 = this.f11395Z0;
            Handler handler2 = c1066p.f13485a;
            if (handler2 != null) {
                handler2.post(new RunnableC0890l(i8, j7, c1066p));
            }
            this.f11395Z0 = 0L;
            this.f11396a1 = 0;
        }
        if (this.f11383M0) {
            this.f11378H0.f7307i.f7464b.c();
        } else {
            this.f11381K0.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void l0() {
        C0628f c0628f = this.f11381K0;
        if (c0628f.f12080d == 0) {
            c0628f.f12080d = 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void m(float f6, float f7) {
        boolean z5;
        super.m(f6, f7);
        C0628f c0628f = this.f11381K0;
        c0628f.f12084j = f6;
        C0802j c0802j = c0628f.f12078b;
        c0802j.f12567i = f6;
        c0802j.f12571m = 0L;
        c0802j.f12574p = -1L;
        c0802j.f12572n = -1L;
        c0802j.d(false);
        if (this.f11383M0) {
            C0846k c0846k = this.f11378H0.f7307i.f7465c;
            c0846k.getClass();
            if (f6 > 0.0f) {
                z5 = true;
            } else {
                z5 = false;
            }
            K.M(z5);
            C0628f c0628f2 = (C0628f) c0846k.f12729c;
            c0628f2.f12084j = f6;
            C0802j c0802j2 = c0628f2.f12078b;
            c0802j2.f12567i = f6;
            c0802j2.f12571m = 0L;
            c0802j2.f12574p = -1L;
            c0802j2.f12572n = -1L;
            c0802j2.d(false);
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void m0() {
        C1066p c1066p = this.f11379I0;
        this.f11399d1 = null;
        if (this.f11383M0) {
            this.f11378H0.f7307i.f7464b.e(0);
        } else {
            this.f11381K0.e(0);
        }
        this.f11390T0 = false;
        try {
            super.m0();
            KC kc = this.f10610z0;
            c1066p.getClass();
            synchronized (kc) {
            }
            Handler handler = c1066p.f13485a;
            if (handler != null) {
                handler.post(new Rv(2, c1066p, kc));
            }
            c1066p.c(C1265tg.f14311d);
        } catch (Throwable th) {
            c1066p.a(this.f10610z0);
            c1066p.c(C1265tg.f14311d);
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.gms.internal.ads.KC, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.VE
    public final void n0(boolean z5, boolean z6) {
        this.f10610z0 = new Object();
        i0();
        KC kc = this.f10610z0;
        C1066p c1066p = this.f11379I0;
        Handler handler = c1066p.f13485a;
        if (handler != null) {
            handler.post(new RunnableC0890l(c1066p, kc, 3));
        }
        if (!this.f11384N0) {
            this.f11383M0 = this.f11400e1;
            this.f11384N0 = true;
        }
        if (this.f11383M0) {
            this.f11378H0.f7307i.f7464b.f12080d = z6 ? 1 : 0;
        } else {
            this.f11381K0.f12080d = z6 ? 1 : 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final String o() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void o0() {
        f0();
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void p(long j6, long j7) {
        super.p(j6, j7);
        if (this.f11383M0) {
            try {
                this.f11378H0.b(j6, j7);
            } catch (C1197s e) {
                throw g0(e, e.f14046k, false, 7001);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void p0(long j6, boolean z5) {
        this.f11378H0.a();
        long j7 = this.f10540A0.f10407c;
        super.p0(j6, z5);
        C0628f c0628f = this.f11381K0;
        C0802j c0802j = c0628f.f12078b;
        c0802j.f12571m = 0L;
        c0802j.f12574p = -1L;
        c0802j.f12572n = -1L;
        c0628f.g = -9223372036854775807L;
        c0628f.e = -9223372036854775807L;
        c0628f.e(1);
        c0628f.f12082h = -9223372036854775807L;
        if (z5) {
            c0628f.f12083i = false;
            c0628f.f12082h = -9223372036854775807L;
        }
        this.f11393X0 = 0;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final boolean q() {
        if (this.f10606x0 && !this.f11383M0) {
            return true;
        }
        return false;
    }

    public final void q0(LE le, int i6) {
        Trace.beginSection("skipVideoBuffer");
        le.c(i6);
        Trace.endSection();
        this.f10610z0.f9051f++;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final boolean r() {
        boolean z5;
        C0541d c0541d;
        boolean z6 = true;
        if (!super.r() || this.f11383M0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5 || (((c0541d = this.f11389S0) == null || this.f11388R0 != c0541d) && this.f10559P != null)) {
            C0628f c0628f = this.f11381K0;
            if (!z5 || c0628f.f12080d != 3) {
                if (c0628f.f12082h == -9223372036854775807L) {
                    return false;
                }
                if (SystemClock.elapsedRealtime() >= c0628f.f12082h) {
                    z6 = false;
                }
            }
            c0628f.f12082h = -9223372036854775807L;
        }
        return z6;
    }

    public final void r0(int i6, int i7) {
        KC kc = this.f10610z0;
        kc.f9052h += i6;
        int i8 = i6 + i7;
        kc.g += i8;
        this.f11392W0 += i8;
        int i9 = this.f11393X0 + i8;
        this.f11393X0 = i9;
        kc.f9053i = Math.max(i9, kc.f9053i);
    }

    public final void s0(long j6) {
        KC kc = this.f10610z0;
        kc.f9055k += j6;
        kc.f9056l++;
        this.f11395Z0 += j6;
        this.f11396a1++;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final float t(float f6, A0[] a0Arr) {
        float f7 = -1.0f;
        for (A0 a02 : a0Arr) {
            float f8 = a02.f7137t;
            if (f8 != -1.0f) {
                f7 = Math.max(f7, f8);
            }
        }
        if (f7 == -1.0f) {
            return -1.0f;
        }
        return f7 * f6;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void v(long j6) {
        super.v(j6);
        this.f11394Y0--;
    }

    public final void v0() {
        Surface surface = this.f11388R0;
        C0541d c0541d = this.f11389S0;
        if (surface == c0541d) {
            this.f11388R0 = null;
        }
        if (c0541d != null) {
            c0541d.release();
            this.f11389S0 = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void w() {
        this.f11394Y0++;
        int i6 = AbstractC1230sp.f14158a;
    }

    public final boolean w0(OE oe) {
        if (AbstractC1230sp.f14158a < 23 || t0(oe.f9577a)) {
            return false;
        }
        if (oe.f9581f && !C0541d.c(this.f11377G0)) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void x(A0 a02) {
        if (!this.f11383M0) {
            return;
        }
        try {
            BG bg = this.f11378H0;
            C1537zo c1537zo = this.f10591q;
            c1537zo.getClass();
            CG.a(bg.f7307i, a02, c1537zo);
            throw null;
        } catch (C1197s e) {
            throw g0(e, a02, false, 7000);
        }
    }

    @Override // com.google.android.gms.internal.ads.VE
    public final void z() {
        super.z();
        this.f11394Y0 = 0;
    }

    public final void z0(LE le, int i6, long j6) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        le.q(i6, j6);
        Trace.endSection();
        this.f10610z0.e++;
        this.f11393X0 = 0;
        if (!this.f11383M0) {
            C1265tg c1265tg = this.f11398c1;
            boolean equals = c1265tg.equals(C1265tg.f14311d);
            C1066p c1066p = this.f11379I0;
            if (!equals && !c1265tg.equals(this.f11399d1)) {
                this.f11399d1 = c1265tg;
                c1066p.c(c1265tg);
            }
            C0628f c0628f = this.f11381K0;
            int i7 = c0628f.f12080d;
            c0628f.f12080d = 3;
            c0628f.f12081f = AbstractC1230sp.u(SystemClock.elapsedRealtime());
            if (i7 != 3 && (surface = this.f11388R0) != null) {
                Handler handler = c1066p.f13485a;
                if (handler != null) {
                    handler.post(new RunnableC0978n(c1066p, surface, SystemClock.elapsedRealtime()));
                }
                this.f11390T0 = true;
            }
        }
    }
}
