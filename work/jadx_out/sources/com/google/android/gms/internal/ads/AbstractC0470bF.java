package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.bF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0470bF {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f11464a = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f11465b = new HashMap();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x046f, code lost:
    
        if (r1.equals("L90") != false) goto L329;
     */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair a(A0 a02) {
        char c6;
        int parseInt;
        int parseInt2;
        int i6;
        int i7;
        int i8;
        int i9;
        Integer num;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Integer num2;
        Integer num3;
        String str = a02.f7127j;
        if (str == null) {
            return null;
        }
        String[] split = str.split("\\.");
        boolean equals = "video/dolby-vision".equals(a02.f7130m);
        Pattern pattern = f11464a;
        int i15 = 3;
        int i16 = 4;
        String str2 = a02.f7127j;
        if (equals) {
            if (split.length < 3) {
                AbstractC1854a.u(str2, "Ignoring malformed Dolby Vision codec string: ");
                return null;
            }
            Matcher matcher = pattern.matcher(split[1]);
            if (!matcher.matches()) {
                AbstractC1854a.u(str2, "Ignoring malformed Dolby Vision codec string: ");
                return null;
            }
            String group = matcher.group(1);
            if (group == null) {
                num2 = null;
                i13 = 8;
                i14 = 2;
            } else {
                i13 = 8;
                int hashCode = group.hashCode();
                i14 = 2;
                if (hashCode != 1567) {
                    switch (hashCode) {
                        case 1536:
                            if (group.equals("00")) {
                                num2 = 1;
                                break;
                            }
                            num2 = null;
                            break;
                        case 1537:
                            if (group.equals("01")) {
                                num2 = 2;
                                break;
                            }
                            num2 = null;
                            break;
                        case 1538:
                            if (group.equals("02")) {
                                num2 = 4;
                                break;
                            }
                            num2 = null;
                            break;
                        case 1539:
                            if (group.equals("03")) {
                                num2 = 8;
                                break;
                            }
                            num2 = null;
                            break;
                        case 1540:
                            if (group.equals("04")) {
                                num2 = 16;
                                break;
                            }
                            num2 = null;
                            break;
                        case 1541:
                            if (group.equals("05")) {
                                num2 = 32;
                                break;
                            }
                            num2 = null;
                            break;
                        case 1542:
                            if (group.equals("06")) {
                                num2 = 64;
                                break;
                            }
                            num2 = null;
                            break;
                        case 1543:
                            if (group.equals("07")) {
                                num2 = 128;
                                break;
                            }
                            num2 = null;
                            break;
                        case 1544:
                            if (group.equals("08")) {
                                num2 = 256;
                                break;
                            }
                            num2 = null;
                            break;
                        case 1545:
                            if (group.equals("09")) {
                                num2 = 512;
                                break;
                            }
                            num2 = null;
                            break;
                        default:
                            num2 = null;
                            break;
                    }
                } else {
                    if (group.equals("10")) {
                        num2 = 1024;
                    }
                    num2 = null;
                }
            }
            if (num2 == null) {
                AbstractC1854a.u(group, "Unknown Dolby Vision profile string: ");
                return null;
            }
            String str3 = split[i14];
            if (str3 != null) {
                int hashCode2 = str3.hashCode();
                switch (hashCode2) {
                    case 1537:
                        if (str3.equals("01")) {
                            num3 = 1;
                            break;
                        }
                        break;
                    case 1538:
                        if (str3.equals("02")) {
                            num3 = Integer.valueOf(i14);
                            break;
                        }
                        break;
                    case 1539:
                        if (str3.equals("03")) {
                            num3 = 4;
                            break;
                        }
                        break;
                    case 1540:
                        if (str3.equals("04")) {
                            num3 = Integer.valueOf(i13);
                            break;
                        }
                        break;
                    case 1541:
                        if (str3.equals("05")) {
                            num3 = 16;
                            break;
                        }
                        break;
                    case 1542:
                        if (str3.equals("06")) {
                            num3 = 32;
                            break;
                        }
                        break;
                    case 1543:
                        if (str3.equals("07")) {
                            num3 = 64;
                            break;
                        }
                        break;
                    case 1544:
                        if (str3.equals("08")) {
                            num3 = 128;
                            break;
                        }
                        break;
                    case 1545:
                        if (str3.equals("09")) {
                            num3 = 256;
                            break;
                        }
                        break;
                    default:
                        switch (hashCode2) {
                            case 1567:
                                if (str3.equals("10")) {
                                    num3 = 512;
                                    break;
                                }
                                break;
                            case 1568:
                                if (str3.equals("11")) {
                                    num3 = 1024;
                                    break;
                                }
                                break;
                            case 1569:
                                if (str3.equals("12")) {
                                    num3 = 2048;
                                    break;
                                }
                                break;
                            case 1570:
                                if (str3.equals("13")) {
                                    num3 = 4096;
                                    break;
                                }
                                break;
                        }
                }
                if (num3 != null) {
                    AbstractC1854a.u(str3, "Unknown Dolby Vision level string: ");
                    return null;
                }
                return new Pair(num2, num3);
            }
            num3 = null;
            if (num3 != null) {
            }
        } else {
            String str4 = split[0];
            switch (str4.hashCode()) {
                case 3004662:
                    if (str4.equals("av01")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3006243:
                    if (str4.equals("avc1")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3006244:
                    if (str4.equals("avc2")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3199032:
                    if (str4.equals("hev1")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3214780:
                    if (str4.equals("hvc1")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3356560:
                    if (str4.equals("mp4a")) {
                        c6 = 6;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3624515:
                    if (str4.equals("vp09")) {
                        c6 = 2;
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
                    int length = split.length;
                    if (length < 2) {
                        AbstractC1854a.u(str2, "Ignoring malformed AVC codec string: ");
                        return null;
                    }
                    try {
                        if (split[1].length() == 6) {
                            parseInt = Integer.parseInt(split[1].substring(0, 2), 16);
                            parseInt2 = Integer.parseInt(split[1].substring(4), 16);
                        } else if (length >= 3) {
                            parseInt = Integer.parseInt(split[1]);
                            parseInt2 = Integer.parseInt(split[2]);
                        } else {
                            AbstractC0821jb.x("Ignoring malformed AVC codec string: " + str2);
                            return null;
                        }
                        if (parseInt != 66) {
                            if (parseInt != 77) {
                                if (parseInt != 88) {
                                    if (parseInt != 100) {
                                        if (parseInt != 110) {
                                            if (parseInt != 122) {
                                                if (parseInt != 244) {
                                                    i6 = -1;
                                                } else {
                                                    i6 = 64;
                                                }
                                            } else {
                                                i6 = 32;
                                            }
                                        } else {
                                            i6 = 16;
                                        }
                                    } else {
                                        i6 = 8;
                                    }
                                } else {
                                    i6 = 4;
                                }
                            } else {
                                i6 = 2;
                            }
                        } else {
                            i6 = 1;
                        }
                        if (i6 == -1) {
                            AbstractC1854a.t("Unknown AVC profile: ", parseInt);
                            return null;
                        }
                        switch (parseInt2) {
                            case 10:
                                i16 = 1;
                                break;
                            case 11:
                                break;
                            case 12:
                                i16 = 8;
                                break;
                            case 13:
                                i16 = 16;
                                break;
                            default:
                                switch (parseInt2) {
                                    case 20:
                                        i16 = 32;
                                        break;
                                    case C0898l7.zzm /* 21 */:
                                        i16 = 64;
                                        break;
                                    case 22:
                                        i16 = 128;
                                        break;
                                    default:
                                        switch (parseInt2) {
                                            case 30:
                                                i16 = 256;
                                                break;
                                            case 31:
                                                i16 = 512;
                                                break;
                                            case 32:
                                                i16 = 1024;
                                                break;
                                            default:
                                                switch (parseInt2) {
                                                    case 40:
                                                        i16 = 2048;
                                                        break;
                                                    case 41:
                                                        i16 = 4096;
                                                        break;
                                                    case 42:
                                                        i16 = 8192;
                                                        break;
                                                    default:
                                                        switch (parseInt2) {
                                                            case 50:
                                                                i16 = 16384;
                                                                break;
                                                            case 51:
                                                                i16 = 32768;
                                                                break;
                                                            case 52:
                                                                i16 = 65536;
                                                                break;
                                                            default:
                                                                i16 = -1;
                                                                break;
                                                        }
                                                }
                                        }
                                }
                        }
                        if (i16 == -1) {
                            AbstractC1854a.t("Unknown AVC level: ", parseInt2);
                            return null;
                        }
                        return new Pair(Integer.valueOf(i6), Integer.valueOf(i16));
                    } catch (NumberFormatException unused) {
                        AbstractC1854a.u(str2, "Ignoring malformed AVC codec string: ");
                        return null;
                    }
                case 2:
                    if (split.length < 3) {
                        AbstractC1854a.u(str2, "Ignoring malformed VP9 codec string: ");
                        return null;
                    }
                    try {
                        int parseInt3 = Integer.parseInt(split[1]);
                        int parseInt4 = Integer.parseInt(split[2]);
                        if (parseInt3 != 0) {
                            if (parseInt3 != 1) {
                                if (parseInt3 != 2) {
                                    if (parseInt3 != 3) {
                                        i7 = -1;
                                    } else {
                                        i7 = 8;
                                    }
                                } else {
                                    i7 = 4;
                                }
                            } else {
                                i7 = 2;
                            }
                        } else {
                            i7 = 1;
                        }
                        if (i7 == -1) {
                            AbstractC1854a.t("Unknown VP9 profile: ", parseInt3);
                            return null;
                        }
                        if (parseInt4 != 10) {
                            if (parseInt4 != 11) {
                                if (parseInt4 != 20) {
                                    if (parseInt4 != 21) {
                                        if (parseInt4 != 30) {
                                            if (parseInt4 != 31) {
                                                if (parseInt4 != 40) {
                                                    if (parseInt4 != 41) {
                                                        if (parseInt4 != 50) {
                                                            if (parseInt4 != 51) {
                                                                switch (parseInt4) {
                                                                    case 60:
                                                                        i8 = 2048;
                                                                        break;
                                                                    case 61:
                                                                        i8 = 4096;
                                                                        break;
                                                                    case 62:
                                                                        i8 = 8192;
                                                                        break;
                                                                    default:
                                                                        i8 = -1;
                                                                        break;
                                                                }
                                                            } else {
                                                                i8 = 512;
                                                            }
                                                        } else {
                                                            i8 = 256;
                                                        }
                                                    } else {
                                                        i8 = 128;
                                                    }
                                                } else {
                                                    i8 = 64;
                                                }
                                            } else {
                                                i8 = 32;
                                            }
                                        } else {
                                            i8 = 16;
                                        }
                                    } else {
                                        i8 = 8;
                                    }
                                } else {
                                    i8 = 4;
                                }
                            } else {
                                i8 = 2;
                            }
                        } else {
                            i8 = 1;
                        }
                        if (i8 == -1) {
                            AbstractC1854a.t("Unknown VP9 level: ", parseInt4);
                            return null;
                        }
                        return new Pair(Integer.valueOf(i7), Integer.valueOf(i8));
                    } catch (NumberFormatException unused2) {
                        AbstractC1854a.u(str2, "Ignoring malformed VP9 codec string: ");
                        return null;
                    }
                case 3:
                case 4:
                    if (split.length < 4) {
                        AbstractC1854a.u(str2, "Ignoring malformed HEVC codec string: ");
                        return null;
                    }
                    Matcher matcher2 = pattern.matcher(split[1]);
                    if (!matcher2.matches()) {
                        AbstractC1854a.u(str2, "Ignoring malformed HEVC codec string: ");
                        return null;
                    }
                    String group2 = matcher2.group(1);
                    if ("1".equals(group2)) {
                        i9 = 1;
                    } else if ("2".equals(group2)) {
                        PD pd = a02.f7142y;
                        if (pd != null && pd.f9706c == 6) {
                            i9 = 4096;
                        } else {
                            i9 = 2;
                        }
                    } else {
                        AbstractC1854a.u(group2, "Unknown HEVC profile string: ");
                        return null;
                    }
                    String str5 = split[3];
                    if (str5 != null) {
                        switch (str5.hashCode()) {
                            case 70821:
                                if (str5.equals("H30")) {
                                    i15 = 13;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 70914:
                                if (str5.equals("H60")) {
                                    i15 = 14;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 70917:
                                if (str5.equals("H63")) {
                                    i15 = 15;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 71007:
                                if (str5.equals("H90")) {
                                    i15 = 16;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 71010:
                                if (str5.equals("H93")) {
                                    i15 = 17;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 74665:
                                if (str5.equals("L30")) {
                                    i15 = 0;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 74758:
                                if (str5.equals("L60")) {
                                    i15 = 1;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 74761:
                                if (str5.equals("L63")) {
                                    i15 = 2;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 74851:
                                break;
                            case 74854:
                                if (str5.equals("L93")) {
                                    i15 = 4;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2193639:
                                if (str5.equals("H120")) {
                                    i15 = 18;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2193642:
                                if (str5.equals("H123")) {
                                    i15 = 19;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2193732:
                                if (str5.equals("H150")) {
                                    i15 = 20;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2193735:
                                if (str5.equals("H153")) {
                                    i15 = 21;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2193738:
                                if (str5.equals("H156")) {
                                    i15 = 22;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2193825:
                                if (str5.equals("H180")) {
                                    i15 = 23;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2193828:
                                if (str5.equals("H183")) {
                                    i15 = 24;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2193831:
                                if (str5.equals("H186")) {
                                    i15 = 25;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2312803:
                                if (str5.equals("L120")) {
                                    i15 = 5;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2312806:
                                if (str5.equals("L123")) {
                                    i15 = 6;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2312896:
                                if (str5.equals("L150")) {
                                    i15 = 7;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2312899:
                                if (str5.equals("L153")) {
                                    i15 = 8;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2312902:
                                if (str5.equals("L156")) {
                                    i15 = 9;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2312989:
                                if (str5.equals("L180")) {
                                    i15 = 10;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2312992:
                                if (str5.equals("L183")) {
                                    i15 = 11;
                                    break;
                                }
                                i15 = -1;
                                break;
                            case 2312995:
                                if (str5.equals("L186")) {
                                    i15 = 12;
                                    break;
                                }
                                i15 = -1;
                                break;
                            default:
                                i15 = -1;
                                break;
                        }
                        switch (i15) {
                            case 0:
                                num = 1;
                                break;
                            case 1:
                                num = 4;
                                break;
                            case 2:
                                num = 16;
                                break;
                            case 3:
                                num = 64;
                                break;
                            case 4:
                                num = 256;
                                break;
                            case 5:
                                num = 1024;
                                break;
                            case 6:
                                num = 4096;
                                break;
                            case 7:
                                num = 16384;
                                break;
                            case 8:
                                num = 65536;
                                break;
                            case 9:
                                num = 262144;
                                break;
                            case 10:
                                num = 1048576;
                                break;
                            case 11:
                                num = 4194304;
                                break;
                            case 12:
                                num = 16777216;
                                break;
                            case 13:
                                num = 2;
                                break;
                            case 14:
                                num = 8;
                                break;
                            case 15:
                                num = 32;
                                break;
                            case 16:
                                num = 128;
                                break;
                            case 17:
                                num = 512;
                                break;
                            case 18:
                                num = 2048;
                                break;
                            case 19:
                                num = 8192;
                                break;
                            case 20:
                                num = 32768;
                                break;
                            case C0898l7.zzm /* 21 */:
                                num = 131072;
                                break;
                            case 22:
                                num = 524288;
                                break;
                            case 23:
                                num = 2097152;
                                break;
                            case 24:
                                num = 8388608;
                                break;
                            case 25:
                                num = 33554432;
                                break;
                        }
                        if (num != null) {
                            AbstractC1854a.u(str5, "Unknown HEVC level string: ");
                            return null;
                        }
                        return new Pair(Integer.valueOf(i9), num);
                    }
                    num = null;
                    if (num != null) {
                    }
                    break;
                case 5:
                    if (split.length < 4) {
                        AbstractC1854a.u(str2, "Ignoring malformed AV1 codec string: ");
                        return null;
                    }
                    try {
                        int parseInt5 = Integer.parseInt(split[1]);
                        int parseInt6 = Integer.parseInt(split[2].substring(0, 2));
                        int parseInt7 = Integer.parseInt(split[3]);
                        if (parseInt5 != 0) {
                            AbstractC1854a.t("Unknown AV1 profile: ", parseInt5);
                            return null;
                        }
                        if (parseInt7 != 8) {
                            if (parseInt7 != 10) {
                                AbstractC1854a.t("Unknown AV1 bit depth: ", parseInt7);
                                return null;
                            }
                            PD pd2 = a02.f7142y;
                            if (pd2 != null && (pd2.f9707d != null || (i12 = pd2.f9706c) == 7 || i12 == 6)) {
                                i10 = 4096;
                            } else {
                                i10 = 2;
                            }
                        } else {
                            i10 = 1;
                        }
                        switch (parseInt6) {
                            case 0:
                                i11 = 1;
                                break;
                            case 1:
                                i11 = 2;
                                break;
                            case 2:
                                i11 = 4;
                                break;
                            case 3:
                                i11 = 8;
                                break;
                            case 4:
                                i11 = 16;
                                break;
                            case 5:
                                i11 = 32;
                                break;
                            case 6:
                                i11 = 64;
                                break;
                            case 7:
                                i11 = 128;
                                break;
                            case 8:
                                i11 = 256;
                                break;
                            case 9:
                                i11 = 512;
                                break;
                            case 10:
                                i11 = 1024;
                                break;
                            case 11:
                                i11 = 2048;
                                break;
                            case 12:
                                i11 = 4096;
                                break;
                            case 13:
                                i11 = 8192;
                                break;
                            case 14:
                                i11 = 16384;
                                break;
                            case 15:
                                i11 = 32768;
                                break;
                            case 16:
                                i11 = 65536;
                                break;
                            case 17:
                                i11 = 131072;
                                break;
                            case 18:
                                i11 = 262144;
                                break;
                            case 19:
                                i11 = 524288;
                                break;
                            case 20:
                                i11 = 1048576;
                                break;
                            case C0898l7.zzm /* 21 */:
                                i11 = 2097152;
                                break;
                            case 22:
                                i11 = 4194304;
                                break;
                            case 23:
                                i11 = 8388608;
                                break;
                            default:
                                i11 = -1;
                                break;
                        }
                        if (i11 == -1) {
                            AbstractC1854a.t("Unknown AV1 level: ", parseInt6);
                            return null;
                        }
                        return new Pair(Integer.valueOf(i10), Integer.valueOf(i11));
                    } catch (NumberFormatException unused3) {
                        AbstractC1854a.u(str2, "Ignoring malformed AV1 codec string: ");
                        return null;
                    }
                case 6:
                    if (split.length != 3) {
                        AbstractC1854a.u(str2, "Ignoring malformed MP4A codec string: ");
                        return null;
                    }
                    try {
                        if (!"audio/mp4a-latm".equals(AbstractC0734ha.d(Integer.parseInt(split[1], 16)))) {
                            return null;
                        }
                        int parseInt8 = Integer.parseInt(split[2]);
                        if (parseInt8 != 17) {
                            if (parseInt8 != 20) {
                                if (parseInt8 != 23) {
                                    if (parseInt8 != 29) {
                                        if (parseInt8 != 39) {
                                            if (parseInt8 != 42) {
                                                switch (parseInt8) {
                                                    case 1:
                                                        i15 = 1;
                                                        break;
                                                    case 2:
                                                        i15 = 2;
                                                        break;
                                                    case 3:
                                                        break;
                                                    case 4:
                                                        i15 = 4;
                                                        break;
                                                    case 5:
                                                        i15 = 5;
                                                        break;
                                                    case 6:
                                                        i15 = 6;
                                                        break;
                                                    default:
                                                        i15 = -1;
                                                        break;
                                                }
                                            } else {
                                                i15 = 42;
                                            }
                                        } else {
                                            i15 = 39;
                                        }
                                    } else {
                                        i15 = 29;
                                    }
                                } else {
                                    i15 = 23;
                                }
                            } else {
                                i15 = 20;
                            }
                        } else {
                            i15 = 17;
                        }
                        if (i15 == -1) {
                            return null;
                        }
                        return new Pair(Integer.valueOf(i15), 0);
                    } catch (NumberFormatException unused4) {
                        AbstractC1854a.u(str2, "Ignoring malformed MP4A codec string: ");
                        return null;
                    }
                default:
                    return null;
            }
        }
    }

    public static String b(A0 a02) {
        Pair a6;
        if ("audio/eac3-joc".equals(a02.f7130m)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(a02.f7130m) && (a6 = a(a02)) != null) {
            int intValue = ((Integer) a6.first).intValue();
            if (intValue != 16 && intValue != 256) {
                if (intValue == 512) {
                    return "video/avc";
                }
                if (intValue == 1024) {
                    return "video/av01";
                }
                return null;
            }
            return "video/hevc";
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r12v13, types: [com.google.android.gms.internal.ads.aF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object, com.google.android.gms.internal.ads.ZE] */
    /* JADX WARN: Type inference failed for: r6v3, types: [E1.h, java.lang.Object, com.google.android.gms.internal.ads.ZE] */
    public static synchronized List c(String str, boolean z5, boolean z6) {
        int i6;
        synchronized (AbstractC0470bF.class) {
            try {
                XE xe = new XE(str, z5, z6);
                HashMap hashMap = f11465b;
                List list = (List) hashMap.get(xe);
                if (list != null) {
                    return list;
                }
                int i7 = AbstractC1230sp.f14158a;
                ?? obj = new Object();
                if (z5 || z6) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                obj.f1070k = i6;
                ArrayList e = e(xe, obj);
                if (z5 && e.isEmpty() && AbstractC1230sp.f14158a <= 23) {
                    e = e(xe, new Object());
                    if (!e.isEmpty()) {
                        AbstractC0821jb.x("MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((OE) e.get(0)).f9577a);
                    }
                }
                if ("audio/raw".equals(str)) {
                    if (AbstractC1230sp.f14158a < 26 && AbstractC1230sp.f14159b.equals("R9") && e.size() == 1 && ((OE) e.get(0)).f9577a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                        e.add(OE.b("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, false));
                    }
                    Collections.sort(e, new WE(new Object()));
                }
                if (AbstractC1230sp.f14158a < 32 && e.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((OE) e.get(0)).f9577a)) {
                    e.add((OE) e.remove(0));
                }
                AbstractC1191ru m5 = AbstractC1191ru.m(e);
                hashMap.put(xe, m5);
                return m5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.ou, com.google.android.gms.internal.ads.lu] */
    public static Iu d(A0 a02, boolean z5, boolean z6) {
        Iterable c6;
        List c7 = c(a02.f7130m, z5, z6);
        String b2 = b(a02);
        if (b2 == null) {
            c6 = Iu.f8795o;
        } else {
            c6 = c(b2, z5, z6);
        }
        ?? abstractC0928lu = new AbstractC0928lu(4);
        abstractC0928lu.c(c7);
        abstractC0928lu.c(c6);
        return abstractC0928lu.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if ("SCV31".equals(r11) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (r9 != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0185 A[Catch: Exception -> 0x0169, TryCatch #0 {Exception -> 0x0169, blocks: (B:61:0x013c, B:65:0x0147, B:69:0x0159, B:71:0x015f, B:72:0x0178, B:74:0x0181, B:77:0x01aa, B:107:0x0185, B:109:0x0195, B:111:0x019d, B:112:0x016d), top: B:60:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016d A[Catch: Exception -> 0x0169, TryCatch #0 {Exception -> 0x0169, blocks: (B:61:0x013c, B:65:0x0147, B:69:0x0159, B:71:0x015f, B:72:0x0178, B:74:0x0181, B:77:0x01aa, B:107:0x0185, B:109:0x0195, B:111:0x019d, B:112:0x016d), top: B:60:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015f A[Catch: Exception -> 0x0169, TryCatch #0 {Exception -> 0x0169, blocks: (B:61:0x013c, B:65:0x0147, B:69:0x0159, B:71:0x015f, B:72:0x0178, B:74:0x0181, B:77:0x01aa, B:107:0x0185, B:109:0x0195, B:111:0x019d, B:112:0x016d), top: B:60:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0181 A[Catch: Exception -> 0x0169, TryCatch #0 {Exception -> 0x0169, blocks: (B:61:0x013c, B:65:0x0147, B:69:0x0159, B:71:0x015f, B:72:0x0178, B:74:0x0181, B:77:0x01aa, B:107:0x0185, B:109:0x0195, B:111:0x019d, B:112:0x016d), top: B:60:0x013c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList e(XE xe, ZE ze) {
        String str;
        String str2;
        String str3;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        boolean c6;
        boolean d6;
        boolean z5;
        int i6;
        String str4;
        boolean z6;
        boolean isHardwareAccelerated;
        boolean isAlias;
        XE xe2 = xe;
        String str5 = "tunneled-playback";
        try {
            ArrayList arrayList = new ArrayList();
            String str6 = xe2.f10925a;
            int b2 = ze.b();
            boolean a6 = ze.a();
            int i7 = 0;
            while (i7 < b2) {
                MediaCodecInfo v5 = ze.v(i7);
                int i8 = AbstractC1230sp.f14158a;
                if (i8 >= 29) {
                    isAlias = v5.isAlias();
                }
                String name = v5.getName();
                if (!v5.isEncoder() && (a6 || !name.endsWith(".secure"))) {
                    if (i8 < 24 && (("OMX.SEC.aac.dec".equals(name) || "OMX.Exynos.AAC.Decoder".equals(name)) && "samsung".equals(AbstractC1230sp.f14160c))) {
                        String str7 = AbstractC1230sp.f14159b;
                        if (!str7.startsWith("zeroflte")) {
                            if (!str7.startsWith("zerolte")) {
                                if (!str7.startsWith("zenlte")) {
                                    if (!"SC-05G".equals(str7)) {
                                        if (!"marinelteatt".equals(str7)) {
                                            if (!"404SC".equals(str7)) {
                                                if (!"SC-04G".equals(str7)) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (i8 > 23 || !"audio/eac3-joc".equals(str6) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(name)) {
                        String[] supportedTypes = v5.getSupportedTypes();
                        int length = supportedTypes.length;
                        int i9 = 0;
                        while (true) {
                            if (i9 < length) {
                                str = supportedTypes[i9];
                                if (str.equalsIgnoreCase(str6)) {
                                    break;
                                }
                                i9++;
                            } else {
                                str = null;
                                if (str6.equals("video/dolby-vision")) {
                                    if ("OMX.MS.HEVCDV.Decoder".equals(name)) {
                                        str = "video/hevcdv";
                                    } else if ("OMX.RTK.video.decoder".equals(name) || "OMX.realtek.video.decoder.tunneled".equals(name)) {
                                        str = "video/dv_hevc";
                                    }
                                } else if (str6.equals("audio/alac") && "OMX.lge.alac.decoder".equals(name)) {
                                    str = "audio/x-lg-alac";
                                } else if (str6.equals("audio/flac") && "OMX.lge.flac.decoder".equals(name)) {
                                    str = "audio/x-lg-flac";
                                } else if (str6.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(name)) {
                                    str = "audio/lg-ac3";
                                }
                            }
                        }
                        if (str != null) {
                            try {
                                capabilitiesForType = v5.getCapabilitiesForType(str);
                                c6 = ze.c(str5, str, capabilitiesForType);
                                d6 = ze.d(str5, capabilitiesForType);
                                str2 = str5;
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    str3 = name;
                                    if (AbstractC1230sp.f14158a > 23 && !arrayList.isEmpty()) {
                                        AbstractC0821jb.p("Skipping codec " + str3 + " (failed to query capabilities)");
                                        i7++;
                                        xe2 = xe;
                                        str5 = str2;
                                    } else {
                                        AbstractC0821jb.p("Failed to query codec " + str3 + " (" + str + ")");
                                        throw e;
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                str2 = str5;
                            }
                            if (!xe2.f10927c) {
                                if (!d6) {
                                    boolean c7 = ze.c("secure-playback", str, capabilitiesForType);
                                    boolean d7 = ze.d("secure-playback", capabilitiesForType);
                                    z5 = xe2.f10926b;
                                    if (z5) {
                                        if (d7) {
                                            continue;
                                            i7++;
                                            xe2 = xe;
                                            str5 = str2;
                                        }
                                        i6 = AbstractC1230sp.f14158a;
                                        if (i6 < 29) {
                                            isHardwareAccelerated = v5.isHardwareAccelerated();
                                            z6 = isHardwareAccelerated;
                                            str4 = ".secure";
                                        } else if (!f(v5, str6)) {
                                            str4 = ".secure";
                                            z6 = true;
                                        } else {
                                            str4 = ".secure";
                                            z6 = false;
                                        }
                                        f(v5, str6);
                                        if (i6 < 29) {
                                            v5.isVendor();
                                        } else {
                                            String j6 = L.j(v5.getName());
                                            if (!j6.startsWith("omx.google.") && !j6.startsWith("c2.android.")) {
                                                j6.startsWith("c2.google.");
                                            }
                                        }
                                        if ((!a6 && z5 == c7) || (!a6 && !z5)) {
                                            str3 = name;
                                            try {
                                                arrayList.add(OE.b(name, str6, str, capabilitiesForType, z6, false));
                                            } catch (Exception e6) {
                                                e = e6;
                                                if (AbstractC1230sp.f14158a > 23) {
                                                }
                                                AbstractC0821jb.p("Failed to query codec " + str3 + " (" + str + ")");
                                                throw e;
                                            }
                                            i7++;
                                            xe2 = xe;
                                            str5 = str2;
                                        } else {
                                            str3 = name;
                                            if (!a6 && c7) {
                                                arrayList.add(OE.b(str3 + str4, str6, str, capabilitiesForType, z6, true));
                                                break;
                                            }
                                            i7++;
                                            xe2 = xe;
                                            str5 = str2;
                                        }
                                    } else if (c7) {
                                        c7 = true;
                                        i6 = AbstractC1230sp.f14158a;
                                        if (i6 < 29) {
                                        }
                                        f(v5, str6);
                                        if (i6 < 29) {
                                        }
                                        if (!a6) {
                                        }
                                        str3 = name;
                                        if (!a6) {
                                            arrayList.add(OE.b(str3 + str4, str6, str, capabilitiesForType, z6, true));
                                            break;
                                            break;
                                        }
                                        continue;
                                        i7++;
                                        xe2 = xe;
                                        str5 = str2;
                                    } else {
                                        continue;
                                        i7++;
                                        xe2 = xe;
                                        str5 = str2;
                                    }
                                } else {
                                    continue;
                                    i7++;
                                    xe2 = xe;
                                    str5 = str2;
                                }
                            } else {
                                if (!c6) {
                                    i7++;
                                    xe2 = xe;
                                    str5 = str2;
                                }
                                boolean c72 = ze.c("secure-playback", str, capabilitiesForType);
                                boolean d72 = ze.d("secure-playback", capabilitiesForType);
                                z5 = xe2.f10926b;
                                if (z5) {
                                }
                            }
                        }
                    }
                }
                str2 = str5;
                i7++;
                xe2 = xe;
                str5 = str2;
            }
            return arrayList;
        } catch (Exception e7) {
            throw new Exception("Failed to query underlying media codecs", e7);
        }
    }

    public static boolean f(MediaCodecInfo mediaCodecInfo, String str) {
        boolean isSoftwareOnly;
        if (AbstractC1230sp.f14158a >= 29) {
            isSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
            return isSoftwareOnly;
        }
        if (!"audio".equals(AbstractC0734ha.h(str))) {
            String j6 = L.j(mediaCodecInfo.getName());
            if (!j6.startsWith("arc.")) {
                if (!j6.startsWith("omx.google.") && !j6.startsWith("omx.ffmpeg.")) {
                    if ((!j6.startsWith("omx.sec.") || !j6.contains(".sw.")) && !j6.equals("omx.qcom.video.decoder.hevcswvdec") && !j6.startsWith("c2.android.") && !j6.startsWith("c2.google.")) {
                        if (j6.startsWith("omx.") || j6.startsWith("c2.")) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }
}
