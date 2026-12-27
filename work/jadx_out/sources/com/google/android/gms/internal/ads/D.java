package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class D implements I {

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f7573m = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* renamed from: n, reason: collision with root package name */
    public static final C1049oj f7574n = new C1049oj(new C1110q(11));

    /* renamed from: o, reason: collision with root package name */
    public static final C1049oj f7575o = new C1049oj(new C1110q(12));

    /* renamed from: k, reason: collision with root package name */
    public Iu f7576k;

    /* renamed from: l, reason: collision with root package name */
    public final C1110q f7577l = new C1110q(19);

    /* JADX WARN: Code restructure failed: missing block: B:19:0x03c1, code lost:
    
        if (r14 == r4) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x03c3, code lost:
    
        b(r14, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x020a A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:4:0x0003, B:6:0x0018, B:9:0x001f, B:14:0x020a, B:15:0x020d, B:20:0x03c3, B:21:0x03c6, B:23:0x03cb, B:26:0x03d1, B:28:0x03d4, B:32:0x03d7, B:33:0x03de, B:35:0x03e4, B:37:0x03f2, B:39:0x03fa, B:41:0x0402, B:43:0x040a, B:45:0x0412, B:46:0x041a, B:53:0x0216, B:55:0x021e, B:57:0x0229, B:60:0x0234, B:62:0x023c, B:64:0x0247, B:67:0x0252, B:70:0x025d, B:73:0x0268, B:75:0x0270, B:77:0x0278, B:79:0x0284, B:81:0x0292, B:83:0x029d, B:86:0x02a8, B:88:0x02b0, B:90:0x02be, B:92:0x02cc, B:94:0x02de, B:96:0x02ec, B:98:0x02f8, B:100:0x0300, B:102:0x0308, B:104:0x0310, B:106:0x031c, B:108:0x0324, B:110:0x0336, B:112:0x033e, B:114:0x034a, B:116:0x0352, B:118:0x035d, B:120:0x0365, B:122:0x0370, B:125:0x037b, B:128:0x0386, B:131:0x0391, B:133:0x0399, B:135:0x03a4, B:137:0x03ac, B:140:0x03b5, B:155:0x004f, B:156:0x0057, B:159:0x01cc, B:182:0x005c, B:185:0x0068, B:188:0x0074, B:191:0x0080, B:194:0x008c, B:197:0x0097, B:200:0x00a2, B:203:0x00ad, B:206:0x00b9, B:209:0x00c5, B:212:0x00d1, B:215:0x00dd, B:218:0x00e8, B:221:0x00f3, B:224:0x00fe, B:227:0x010a, B:230:0x0116, B:233:0x0122, B:236:0x012e, B:239:0x013a, B:242:0x0146, B:245:0x0152, B:248:0x015e, B:251:0x016a, B:254:0x0175, B:257:0x0180, B:260:0x018b, B:263:0x0196, B:266:0x01a0, B:269:0x01ab, B:272:0x01b6, B:275:0x01c1), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03cb A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:4:0x0003, B:6:0x0018, B:9:0x001f, B:14:0x020a, B:15:0x020d, B:20:0x03c3, B:21:0x03c6, B:23:0x03cb, B:26:0x03d1, B:28:0x03d4, B:32:0x03d7, B:33:0x03de, B:35:0x03e4, B:37:0x03f2, B:39:0x03fa, B:41:0x0402, B:43:0x040a, B:45:0x0412, B:46:0x041a, B:53:0x0216, B:55:0x021e, B:57:0x0229, B:60:0x0234, B:62:0x023c, B:64:0x0247, B:67:0x0252, B:70:0x025d, B:73:0x0268, B:75:0x0270, B:77:0x0278, B:79:0x0284, B:81:0x0292, B:83:0x029d, B:86:0x02a8, B:88:0x02b0, B:90:0x02be, B:92:0x02cc, B:94:0x02de, B:96:0x02ec, B:98:0x02f8, B:100:0x0300, B:102:0x0308, B:104:0x0310, B:106:0x031c, B:108:0x0324, B:110:0x0336, B:112:0x033e, B:114:0x034a, B:116:0x0352, B:118:0x035d, B:120:0x0365, B:122:0x0370, B:125:0x037b, B:128:0x0386, B:131:0x0391, B:133:0x0399, B:135:0x03a4, B:137:0x03ac, B:140:0x03b5, B:155:0x004f, B:156:0x0057, B:159:0x01cc, B:182:0x005c, B:185:0x0068, B:188:0x0074, B:191:0x0080, B:194:0x008c, B:197:0x0097, B:200:0x00a2, B:203:0x00ad, B:206:0x00b9, B:209:0x00c5, B:212:0x00d1, B:215:0x00dd, B:218:0x00e8, B:221:0x00f3, B:224:0x00fe, B:227:0x010a, B:230:0x0116, B:233:0x0122, B:236:0x012e, B:239:0x013a, B:242:0x0146, B:245:0x0152, B:248:0x015e, B:251:0x016a, B:254:0x0175, B:257:0x0180, B:260:0x018b, B:263:0x0196, B:266:0x01a0, B:269:0x01ab, B:272:0x01b6, B:275:0x01c1), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x03e4 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:4:0x0003, B:6:0x0018, B:9:0x001f, B:14:0x020a, B:15:0x020d, B:20:0x03c3, B:21:0x03c6, B:23:0x03cb, B:26:0x03d1, B:28:0x03d4, B:32:0x03d7, B:33:0x03de, B:35:0x03e4, B:37:0x03f2, B:39:0x03fa, B:41:0x0402, B:43:0x040a, B:45:0x0412, B:46:0x041a, B:53:0x0216, B:55:0x021e, B:57:0x0229, B:60:0x0234, B:62:0x023c, B:64:0x0247, B:67:0x0252, B:70:0x025d, B:73:0x0268, B:75:0x0270, B:77:0x0278, B:79:0x0284, B:81:0x0292, B:83:0x029d, B:86:0x02a8, B:88:0x02b0, B:90:0x02be, B:92:0x02cc, B:94:0x02de, B:96:0x02ec, B:98:0x02f8, B:100:0x0300, B:102:0x0308, B:104:0x0310, B:106:0x031c, B:108:0x0324, B:110:0x0336, B:112:0x033e, B:114:0x034a, B:116:0x0352, B:118:0x035d, B:120:0x0365, B:122:0x0370, B:125:0x037b, B:128:0x0386, B:131:0x0391, B:133:0x0399, B:135:0x03a4, B:137:0x03ac, B:140:0x03b5, B:155:0x004f, B:156:0x0057, B:159:0x01cc, B:182:0x005c, B:185:0x0068, B:188:0x0074, B:191:0x0080, B:194:0x008c, B:197:0x0097, B:200:0x00a2, B:203:0x00ad, B:206:0x00b9, B:209:0x00c5, B:212:0x00d1, B:215:0x00dd, B:218:0x00e8, B:221:0x00f3, B:224:0x00fe, B:227:0x010a, B:230:0x0116, B:233:0x0122, B:236:0x012e, B:239:0x013a, B:242:0x0146, B:245:0x0152, B:248:0x015e, B:251:0x016a, B:254:0x0175, B:257:0x0180, B:260:0x018b, B:263:0x0196, B:266:0x01a0, B:269:0x01ab, B:272:0x01b6, B:275:0x01c1), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0216 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:4:0x0003, B:6:0x0018, B:9:0x001f, B:14:0x020a, B:15:0x020d, B:20:0x03c3, B:21:0x03c6, B:23:0x03cb, B:26:0x03d1, B:28:0x03d4, B:32:0x03d7, B:33:0x03de, B:35:0x03e4, B:37:0x03f2, B:39:0x03fa, B:41:0x0402, B:43:0x040a, B:45:0x0412, B:46:0x041a, B:53:0x0216, B:55:0x021e, B:57:0x0229, B:60:0x0234, B:62:0x023c, B:64:0x0247, B:67:0x0252, B:70:0x025d, B:73:0x0268, B:75:0x0270, B:77:0x0278, B:79:0x0284, B:81:0x0292, B:83:0x029d, B:86:0x02a8, B:88:0x02b0, B:90:0x02be, B:92:0x02cc, B:94:0x02de, B:96:0x02ec, B:98:0x02f8, B:100:0x0300, B:102:0x0308, B:104:0x0310, B:106:0x031c, B:108:0x0324, B:110:0x0336, B:112:0x033e, B:114:0x034a, B:116:0x0352, B:118:0x035d, B:120:0x0365, B:122:0x0370, B:125:0x037b, B:128:0x0386, B:131:0x0391, B:133:0x0399, B:135:0x03a4, B:137:0x03ac, B:140:0x03b5, B:155:0x004f, B:156:0x0057, B:159:0x01cc, B:182:0x005c, B:185:0x0068, B:188:0x0074, B:191:0x0080, B:194:0x008c, B:197:0x0097, B:200:0x00a2, B:203:0x00ad, B:206:0x00b9, B:209:0x00c5, B:212:0x00d1, B:215:0x00dd, B:218:0x00e8, B:221:0x00f3, B:224:0x00fe, B:227:0x010a, B:230:0x0116, B:233:0x0122, B:236:0x012e, B:239:0x013a, B:242:0x0146, B:245:0x0152, B:248:0x015e, B:251:0x016a, B:254:0x0175, B:257:0x0180, B:260:0x018b, B:263:0x0196, B:266:0x01a0, B:269:0x01ab, B:272:0x01b6, B:275:0x01c1), top: B:3:0x0003 }] */
    @Override // com.google.android.gms.internal.ads.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized F[] a(Uri uri, Map map) {
        char c6;
        int i6;
        String lastPathSegment;
        int i7;
        F[] fArr;
        int i8;
        try {
            ArrayList arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            String str = null;
            if (list != null && !list.isEmpty()) {
                str = (String) list.get(0);
            }
            int i9 = 20;
            if (str != null) {
                String e = AbstractC0734ha.e(str);
                switch (e.hashCode()) {
                    case -2123537834:
                        if (e.equals("audio/eac3-joc")) {
                            c6 = 2;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1662384011:
                        if (e.equals("video/mp2p")) {
                            c6 = 20;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1662384007:
                        if (e.equals("video/mp2t")) {
                            c6 = 21;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1662095187:
                        if (e.equals("video/webm")) {
                            c6 = '\f';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1606874997:
                        if (e.equals("audio/amr-wb")) {
                            c6 = 6;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1487656890:
                        if (e.equals("image/avif")) {
                            c6 = 31;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1487464693:
                        if (e.equals("image/heic")) {
                            c6 = 30;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1487464690:
                        if (e.equals("image/heif")) {
                            c6 = 29;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1487394660:
                        if (e.equals("image/jpeg")) {
                            c6 = 24;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1487018032:
                        if (e.equals("image/webp")) {
                            c6 = 27;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1248337486:
                        if (e.equals("application/mp4")) {
                            c6 = 18;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1079884372:
                        if (e.equals("video/x-msvideo")) {
                            c6 = 25;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1004728940:
                        if (e.equals("text/vtt")) {
                            c6 = 23;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -879272239:
                        if (e.equals("image/bmp")) {
                            c6 = 28;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -879258763:
                        if (e.equals("image/png")) {
                            c6 = 26;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -387023398:
                        if (e.equals("audio/x-matroska")) {
                            c6 = 11;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -43467528:
                        if (e.equals("application/webm")) {
                            c6 = 14;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 13915911:
                        if (e.equals("video/x-flv")) {
                            c6 = '\b';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 187078296:
                        if (e.equals("audio/ac3")) {
                            c6 = 0;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 187078297:
                        if (e.equals("audio/ac4")) {
                            c6 = 3;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 187078669:
                        if (e.equals("audio/amr")) {
                            c6 = 4;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 187090232:
                        if (e.equals("audio/mp4")) {
                            c6 = 17;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 187091926:
                        if (e.equals("audio/ogg")) {
                            c6 = 19;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 187099443:
                        if (e.equals("audio/wav")) {
                            c6 = 22;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1331848029:
                        if (e.equals("video/mp4")) {
                            c6 = 16;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1503095341:
                        if (e.equals("audio/3gpp")) {
                            c6 = 5;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1504578661:
                        if (e.equals("audio/eac3")) {
                            c6 = 1;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1504619009:
                        if (e.equals("audio/flac")) {
                            c6 = 7;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1504824762:
                        if (e.equals("audio/midi")) {
                            c6 = '\t';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1504831518:
                        if (e.equals("audio/mpeg")) {
                            c6 = 15;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1505118770:
                        if (e.equals("audio/webm")) {
                            c6 = '\r';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 2039520277:
                        if (e.equals("video/x-matroska")) {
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
                    case 1:
                    case 2:
                        i6 = 0;
                        break;
                    case 3:
                        i6 = 1;
                        break;
                    case 4:
                    case 5:
                    case 6:
                        i6 = 3;
                        break;
                    case 7:
                        i6 = 4;
                        break;
                    case '\b':
                        i6 = 5;
                        break;
                    case '\t':
                        i6 = 15;
                        break;
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                    case 14:
                        i6 = 6;
                        break;
                    case 15:
                        i6 = 7;
                        break;
                    case 16:
                    case 17:
                    case 18:
                        i6 = 8;
                        break;
                    case 19:
                        i6 = 9;
                        break;
                    case 20:
                        i6 = 10;
                        break;
                    case C0898l7.zzm /* 21 */:
                        i6 = 11;
                        break;
                    case 22:
                        i6 = 12;
                        break;
                    case 23:
                        i6 = 13;
                        break;
                    case 24:
                        i6 = 14;
                        break;
                    case 25:
                        i6 = 16;
                        break;
                    case 26:
                        i6 = 17;
                        break;
                    case 27:
                        i6 = 18;
                        break;
                    case 28:
                        i6 = 19;
                        break;
                    case 29:
                    case 30:
                        i6 = 20;
                        break;
                    case 31:
                        i6 = 21;
                        break;
                }
                if (i6 != -1) {
                    b(i6, arrayList);
                }
                lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
                        i9 = 0;
                    } else if (lastPathSegment.endsWith(".ac4")) {
                        i9 = 1;
                    } else if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
                        i9 = 2;
                    } else if (lastPathSegment.endsWith(".amr")) {
                        i9 = 3;
                    } else if (lastPathSegment.endsWith(".flac")) {
                        i9 = 4;
                    } else if (lastPathSegment.endsWith(".flv")) {
                        i9 = 5;
                    } else if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
                        i9 = 15;
                    } else if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
                        i9 = 6;
                    } else if (lastPathSegment.endsWith(".mp3")) {
                        i9 = 7;
                    } else if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
                        i9 = 8;
                    } else if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
                        i9 = 9;
                    } else if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
                        i9 = 10;
                    } else if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
                        i9 = 11;
                    } else if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
                        i9 = 12;
                    } else if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
                        i9 = 13;
                    } else if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
                        i9 = 14;
                    } else if (lastPathSegment.endsWith(".avi")) {
                        i9 = 16;
                    } else if (lastPathSegment.endsWith(".png")) {
                        i9 = 17;
                    } else if (lastPathSegment.endsWith(".webp")) {
                        i9 = 18;
                    } else if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
                        i9 = 19;
                    } else if (!lastPathSegment.endsWith(".heic") && !lastPathSegment.endsWith(".heif")) {
                        if (lastPathSegment.endsWith(".avif")) {
                            i9 = 21;
                        }
                    }
                    int[] iArr = f7573m;
                    for (i7 = 0; i7 < 21; i7++) {
                        int i10 = iArr[i7];
                        if (i10 != i6 && i10 != i9) {
                            b(i10, arrayList);
                        }
                    }
                    fArr = new F[arrayList.size()];
                    for (i8 = 0; i8 < arrayList.size(); i8++) {
                        F f6 = (F) arrayList.get(i8);
                        if (!(f6.f() instanceof C1507z1) && !(f6.f() instanceof B1) && !(f6.f() instanceof C0764i3) && !(f6.f() instanceof C0761i0) && !(f6.f() instanceof C0543d1)) {
                            f6 = new Z1(f6, this.f7577l);
                        }
                        fArr[i8] = f6;
                    }
                }
                i9 = -1;
                int[] iArr2 = f7573m;
                while (i7 < 21) {
                }
                fArr = new F[arrayList.size()];
                while (i8 < arrayList.size()) {
                }
            }
            i6 = -1;
            if (i6 != -1) {
            }
            lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
            }
            i9 = -1;
            int[] iArr22 = f7573m;
            while (i7 < 21) {
            }
            fArr = new F[arrayList.size()];
            while (i8 < arrayList.size()) {
            }
        } catch (Throwable th) {
            throw th;
        }
        return fArr;
    }

    /* JADX WARN: Type inference failed for: r6v20, types: [com.google.android.gms.internal.ads.p3, java.lang.Object] */
    public final void b(int i6, ArrayList arrayList) {
        C1110q c1110q = this.f7577l;
        switch (i6) {
            case 0:
                arrayList.add(new M1(1));
                return;
            case 1:
                arrayList.add(new M1(2));
                return;
            case 2:
                arrayList.add(new I2());
                return;
            case 3:
                arrayList.add(new C0673g0());
                return;
            case 4:
                F h6 = f7574n.h(0);
                if (h6 != null) {
                    arrayList.add(h6);
                    return;
                } else {
                    arrayList.add(new C1198s0());
                    return;
                }
            case 5:
                arrayList.add(new C1286u0());
                return;
            case 6:
                arrayList.add(new C0543d1(new C0456b1(), 0, c1110q));
                return;
            case 7:
                arrayList.add(new C0718h1());
                return;
            case 8:
                arrayList.add(new C1507z1(c1110q, 0, Iu.f8795o));
                arrayList.add(new B1(c1110q, 0));
                return;
            case 9:
                arrayList.add(new M1(0));
                return;
            case 10:
                arrayList.add(new C0588e3());
                return;
            case 11:
                if (this.f7576k == null) {
                    C1104pu c1104pu = AbstractC1191ru.f14031l;
                    this.f7576k = Iu.f8795o;
                }
                arrayList.add(new C0764i3(c1110q, new C1055op(), new O4(5, this.f7576k)));
                return;
            case 12:
                ?? obj = new Object();
                obj.f13507c = 0;
                obj.f13508d = -1L;
                obj.f13509f = -1;
                obj.g = -1L;
                arrayList.add(obj);
                return;
            case 13:
            default:
                return;
            case 14:
                arrayList.add(new C1111q0(2));
                return;
            case 15:
                F h7 = f7575o.h(new Object[0]);
                if (h7 != null) {
                    arrayList.add(h7);
                    return;
                }
                return;
            case 16:
                arrayList.add(new C0761i0(c1110q));
                return;
            case 17:
                arrayList.add(new C1111q0(1));
                return;
            case 18:
                arrayList.add(new C1067p0(2));
                return;
            case 19:
                arrayList.add(new C1111q0(0));
                return;
            case 20:
                arrayList.add(new C1067p0(1));
                return;
            case C0898l7.zzm /* 21 */:
                arrayList.add(new C1067p0(0));
                return;
        }
    }
}
