package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.ha, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0734ha {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f12365a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f12366b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int a(String str, String str2) {
        char c6;
        J0.n c7;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case -1365340241:
                if (str.equals("audio/vnd.dts.hd;profile=lbr")) {
                    c6 = '\b';
                    break;
                }
                c6 = 65535;
                break;
            case -1095064472:
                if (str.equals("audio/vnd.dts")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case 187078297:
                if (str.equals("audio/ac4")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case 550520934:
                if (str.equals("audio/vnd.dts.uhd;profile=p2")) {
                    c6 = '\t';
                    break;
                }
                c6 = 65535;
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 1504891608:
                if (str.equals("audio/opus")) {
                    c6 = 11;
                    break;
                }
                c6 = 65535;
                break;
            case 1505942594:
                if (str.equals("audio/vnd.dts.hd")) {
                    c6 = 7;
                    break;
                }
                c6 = 65535;
                break;
            case 1556697186:
                if (str.equals("audio/true-hd")) {
                    c6 = '\n';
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
                return 9;
            case 1:
                if (str2 == null || (c7 = c(str2)) == null) {
                    return 0;
                }
                return c7.h();
            case 2:
                return 5;
            case 3:
                return 6;
            case 4:
                return 18;
            case 5:
                return 17;
            case 6:
                return 7;
            case 7:
            case '\b':
                return 8;
            case '\t':
                return 30;
            case '\n':
                return 14;
            case 11:
                return 20;
            default:
                return 0;
        }
    }

    public static int b(String str) {
        if (!TextUtils.isEmpty(str)) {
            if ("audio".equals(h(str))) {
                return 1;
            }
            if (!g(str)) {
                if (!"text".equals(h(str)) && !"application/x-media3-cues".equals(str) && !"application/cea-608".equals(str) && !"application/cea-708".equals(str) && !"application/x-mp4-cea-608".equals(str) && !"application/x-subrip".equals(str) && !"application/ttml+xml".equals(str) && !"application/x-quicktime-tx3g".equals(str) && !"application/x-mp4-vtt".equals(str) && !"application/x-rawcc".equals(str) && !"application/vobsub".equals(str) && !"application/pgs".equals(str) && !"application/dvbsubs".equals(str)) {
                    if (!"image".equals(h(str)) && !"application/x-image-uri".equals(str)) {
                        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str)) {
                            if (!"application/x-camera-motion".equals(str)) {
                                ArrayList arrayList = f12365a;
                                if (arrayList.size() <= 0) {
                                    return -1;
                                }
                                throw AbstractC1854a.l(0, arrayList);
                            }
                            return 6;
                        }
                        return 5;
                    }
                    return 4;
                }
                return 3;
            }
            return 2;
        }
        return -1;
    }

    public static J0.n c(String str) {
        int i6;
        Matcher matcher = f12366b.matcher(str);
        if (matcher.matches()) {
            String group = matcher.group(1);
            group.getClass();
            String group2 = matcher.group(2);
            try {
                Integer.parseInt(group, 16);
                if (group2 != null) {
                    i6 = Integer.parseInt(group2);
                } else {
                    i6 = 0;
                }
                return new J0.n(i6, 2);
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return null;
    }

    public static String d(int i6) {
        if (i6 == 32) {
            return "video/mp4v-es";
        }
        if (i6 == 33) {
            return "video/avc";
        }
        if (i6 == 35) {
            return "video/hevc";
        }
        if (i6 == 64) {
            return "audio/mp4a-latm";
        }
        if (i6 == 163) {
            return "video/wvc1";
        }
        if (i6 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i6 == 221) {
            return "audio/vorbis";
        }
        if (i6 == 165) {
            return "audio/ac3";
        }
        if (i6 == 166) {
            return "audio/eac3";
        }
        switch (i6) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i6) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String e(String str) {
        char c6;
        if (str == null) {
            return null;
        }
        String j6 = L.j(str);
        switch (j6.hashCode()) {
            case -1007807498:
                if (j6.equals("audio/x-flac")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case -979095690:
                if (j6.equals("application/x-mpegurl")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case -586683234:
                if (j6.equals("audio/x-wav")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -432836268:
                if (j6.equals("audio/mpeg-l1")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case -432836267:
                if (j6.equals("audio/mpeg-l2")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case 187090231:
                if (j6.equals("audio/mp3")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        if (c6 != 0) {
            if (c6 != 1) {
                if (c6 != 2) {
                    if (c6 != 3) {
                        if (c6 != 4) {
                            if (c6 != 5) {
                                return j6;
                            }
                            return "audio/mpeg-L2";
                        }
                        return "audio/mpeg-L1";
                    }
                    return "application/x-mpegURL";
                }
                return "audio/wav";
            }
            return "audio/mpeg";
        }
        return "audio/flac";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean f(String str, String str2) {
        char c6;
        J0.n c7;
        int h6;
        if (str == null) {
            return false;
        }
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    c6 = '\t';
                    break;
                }
                c6 = 65535;
                break;
            case -432837260:
                if (str.equals("audio/mpeg-L1")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -432837259:
                if (str.equals("audio/mpeg-L2")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c6 = '\n';
                    break;
                }
                c6 = 65535;
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c6 = 7;
                    break;
                }
                c6 = 65535;
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    c6 = '\b';
                    break;
                }
                c6 = 65535;
                break;
            case 1504619009:
                if (str.equals("audio/flac")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 1903589369:
                if (str.equals("audio/g711-mlaw")) {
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
                return true;
            case '\n':
                if (str2 == null || (c7 = c(str2)) == null || (h6 = c7.h()) == 0 || h6 == 16) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }

    public static boolean g(String str) {
        return "video".equals(h(str));
    }

    public static String h(String str) {
        int indexOf;
        if (str != null && (indexOf = str.indexOf(47)) != -1) {
            return str.substring(0, indexOf);
        }
        return null;
    }
}
