package X4;

import T4.C0130k;
import T4.C0131l;
import T4.G;
import T4.p;
import T4.r;
import a5.j;
import d5.i;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* loaded from: classes.dex */
public abstract class d {
    static {
        i.c("\"\\");
        i.c("\t ,=");
    }

    public static long a(G g) {
        String c6 = g.f3342p.c("Content-Length");
        if (c6 != null) {
            try {
                return Long.parseLong(c6);
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }
        return -1L;
    }

    public static boolean b(G g) {
        if (!g.f3337k.f3317b.equals("HEAD")) {
            int i6 = g.f3339m;
            if (((i6 >= 100 && i6 < 200) || i6 == 204 || i6 == 304) && a(g) == -1 && !"chunked".equalsIgnoreCase(g.a("Transfer-Encoding"))) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static int c(int i6, String str) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x01be, code lost:
    
        r38 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01c7, code lost:
    
        if (r18 != Long.MIN_VALUE) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01c9, code lost:
    
        r14 = Long.MIN_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01f0, code lost:
    
        r0 = r37.f3456d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01f4, code lost:
    
        if (r6 != null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01f6, code lost:
    
        r6 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x022c, code lost:
    
        if (r0.length() == r6.length()) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x022e, code lost:
    
        r10 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.f23352h;
        r10.getClass();
        r11 = java.net.IDN.toUnicode(r6).split("\\.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0243, code lost:
    
        if (r10.f23353a.get() != false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x024d, code lost:
    
        if (r10.f23353a.compareAndSet(false, true) == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x024f, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0382, code lost:
    
        if (r0 == null) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0384, code lost:
    
        r17 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03e4, code lost:
    
        r0 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0396, code lost:
    
        if (r7 == null) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x039e, code lost:
    
        if (r7.startsWith("/") != false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03d3, code lost:
    
        r17 = new T4.C0130k(r21, r38, r14, r6, r7, r24, r25, r26, r27);
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x03a5, code lost:
    
        r0 = r37.f3453a.length() + 3;
        r2 = r37.f3459i;
        r0 = r2.indexOf(47, r0);
        r0 = r2.substring(r0, U4.b.g(r0, r2.length(), r2, "?#"));
        r2 = r0.lastIndexOf(47);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x03c8, code lost:
    
        if (r2 == 0) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x03ca, code lost:
    
        r0 = r0.substring(0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x03ce, code lost:
    
        r7 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03d0, code lost:
    
        r0 = "/";
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x028b, code lost:
    
        r28 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x028d, code lost:
    
        r10.f23354b.await();
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0293, code lost:
    
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0394, code lost:
    
        r28 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x01fc, code lost:
    
        if (r0.equals(r6) == false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0203, code lost:
    
        if (r0.endsWith(r6) == false) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0216, code lost:
    
        if (r0.charAt((r0.length() - r6.length()) - 1) != '.') goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0222, code lost:
    
        if (U4.b.f3594k.matcher(r0).matches() != false) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x03e1, code lost:
    
        r28 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x01ce, code lost:
    
        if (r18 == (-1)) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x01d7, code lost:
    
        if (r18 > 9223372036854775L) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x01d9, code lost:
    
        r30 = r18 * 1000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x01dd, code lost:
    
        r30 = r11 + r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x01e1, code lost:
    
        if (r30 < r11) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x01e5, code lost:
    
        if (r30 <= 253402300799999L) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x01e8, code lost:
    
        r14 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x01eb, code lost:
    
        r14 = 253402300799999L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x01ee, code lost:
    
        r14 = r28;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(C0131l c0131l, r rVar, p pVar) {
        List list;
        List list2;
        List list3;
        String str;
        String str2;
        List list4;
        PublicSuffixDatabase publicSuffixDatabase;
        String[] split;
        String str3;
        int i6;
        String str4;
        String str5;
        String[] strArr;
        String[] strArr2;
        int length;
        int length2;
        String sb;
        boolean z5;
        String str6;
        if (c0131l != C0131l.f3433a) {
            Pattern pattern = C0130k.f3422j;
            int g = pVar.g();
            int i7 = 0;
            ArrayList arrayList = null;
            for (int i8 = 0; i8 < g; i8++) {
                if ("Set-Cookie".equalsIgnoreCase(pVar.d(i8))) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(2);
                    }
                    arrayList.add(pVar.h(i8));
                }
            }
            if (arrayList != null) {
                list = Collections.unmodifiableList(arrayList);
            } else {
                list = Collections.EMPTY_LIST;
            }
            list2 = list;
            int size = list2.size();
            int i9 = 0;
            ArrayList arrayList2 = null;
            while (i9 < size) {
                String str7 = (String) list2.get(i9);
                long currentTimeMillis = System.currentTimeMillis();
                int length3 = str7.length();
                int h6 = U4.b.h(str7, i7, length3, ';');
                int h7 = U4.b.h(str7, i7, h6, '=');
                if (h7 != h6) {
                    int q5 = U4.b.q(str7, i7, h7);
                    String substring = str7.substring(q5, U4.b.r(str7, q5, h7));
                    if (!substring.isEmpty()) {
                        int length4 = substring.length();
                        int i10 = 0;
                        while (true) {
                            if (i10 < length4) {
                                char charAt = substring.charAt(i10);
                                str = substring;
                                if (charAt <= 31 || charAt >= 127) {
                                    break;
                                }
                                i10++;
                                substring = str;
                            } else {
                                str = substring;
                                i10 = -1;
                                break;
                            }
                        }
                        if (i10 == -1) {
                            int q6 = U4.b.q(str7, h7 + 1, h6);
                            String substring2 = str7.substring(q6, U4.b.r(str7, q6, h6));
                            int length5 = substring2.length();
                            int i11 = 0;
                            while (true) {
                                if (i11 < length5) {
                                    char charAt2 = substring2.charAt(i11);
                                    if (charAt2 <= 31 || charAt2 >= 127) {
                                        break;
                                    } else {
                                        i11++;
                                    }
                                } else {
                                    i11 = -1;
                                    break;
                                }
                            }
                            if (i11 == -1) {
                                int i12 = h6 + 1;
                                str2 = null;
                                String str8 = null;
                                long j6 = -1;
                                boolean z6 = false;
                                boolean z7 = false;
                                boolean z8 = true;
                                boolean z9 = false;
                                long j7 = 253402300799999L;
                                while (true) {
                                    long j8 = Long.MAX_VALUE;
                                    if (i12 >= length3) {
                                        break;
                                    }
                                    int h8 = U4.b.h(str7, i12, length3, ';');
                                    String str9 = substring2;
                                    int h9 = U4.b.h(str7, i12, h8, '=');
                                    int q7 = U4.b.q(str7, i12, h9);
                                    String substring3 = str7.substring(q7, U4.b.r(str7, q7, h9));
                                    if (h9 < h8) {
                                        int q8 = U4.b.q(str7, h9 + 1, h8);
                                        str6 = str7.substring(q8, U4.b.r(str7, q8, h8));
                                    } else {
                                        str6 = "";
                                    }
                                    if (substring3.equalsIgnoreCase("expires")) {
                                        try {
                                            j7 = C0130k.b(str6.length(), str6);
                                            z9 = true;
                                        } catch (NumberFormatException | IllegalArgumentException unused) {
                                        }
                                        i12 = h8 + 1;
                                        substring2 = str9;
                                    } else if (substring3.equalsIgnoreCase("max-age")) {
                                        try {
                                            j6 = Long.parseLong(str6);
                                            if (j6 <= 0) {
                                                j6 = Long.MIN_VALUE;
                                            }
                                        } catch (NumberFormatException e) {
                                            if (str6.matches("-?\\d+")) {
                                                if (str6.startsWith("-")) {
                                                    j8 = Long.MIN_VALUE;
                                                }
                                                j6 = j8;
                                            } else {
                                                throw e;
                                            }
                                        }
                                        z9 = true;
                                        i12 = h8 + 1;
                                        substring2 = str9;
                                    } else {
                                        if (substring3.equalsIgnoreCase("domain")) {
                                            if (!str6.endsWith(".")) {
                                                if (str6.startsWith(".")) {
                                                    str6 = str6.substring(1);
                                                }
                                                String a6 = U4.b.a(str6);
                                                if (a6 != null) {
                                                    str2 = a6;
                                                    z8 = false;
                                                } else {
                                                    throw new IllegalArgumentException();
                                                }
                                            } else {
                                                throw new IllegalArgumentException();
                                            }
                                        } else if (substring3.equalsIgnoreCase("path")) {
                                            str8 = str6;
                                        } else if (substring3.equalsIgnoreCase("secure")) {
                                            z6 = true;
                                        } else if (substring3.equalsIgnoreCase("httponly")) {
                                            z7 = true;
                                        }
                                        i12 = h8 + 1;
                                        substring2 = str9;
                                    }
                                }
                            }
                        }
                    }
                }
                list4 = list2;
                C0130k c0130k = null;
                if (c0130k != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(c0130k);
                }
                i9++;
                list2 = list4;
                i7 = 0;
            }
            if (arrayList2 != null) {
                list3 = Collections.unmodifiableList(arrayList2);
            } else {
                list3 = Collections.EMPTY_LIST;
            }
            if (list3.isEmpty()) {
                return;
            }
            c0131l.getClass();
            return;
        }
        return;
        while (true) {
            try {
                try {
                    publicSuffixDatabase.b();
                    break;
                } catch (InterruptedIOException unused2) {
                    List list5 = list2;
                    Thread.interrupted();
                    list2 = list5;
                    z5 = true;
                } catch (IOException e4) {
                    list4 = list2;
                    j.f4708a.m(5, "Failed to read public suffix list", e4);
                    if (z5) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th) {
                if (z5) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        list4 = list2;
        synchronized (publicSuffixDatabase) {
            if (publicSuffixDatabase.f23355c == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        int length6 = split.length;
        byte[][] bArr = new byte[length6];
        for (int i13 = 0; i13 < split.length; i13++) {
            bArr[i13] = split[i13].getBytes(StandardCharsets.UTF_8);
        }
        int i14 = 0;
        while (true) {
            if (i14 < length6) {
                str3 = PublicSuffixDatabase.a(publicSuffixDatabase.f23355c, bArr, i14);
                if (str3 != null) {
                    break;
                } else {
                    i14++;
                }
            } else {
                str3 = null;
                break;
            }
        }
        if (length6 > 1) {
            byte[][] bArr2 = (byte[][]) bArr.clone();
            i6 = length6;
            for (int i15 = 0; i15 < bArr2.length - 1; i15++) {
                bArr2[i15] = PublicSuffixDatabase.e;
                str4 = PublicSuffixDatabase.a(publicSuffixDatabase.f23355c, bArr2, i15);
                if (str4 != null) {
                    break;
                }
            }
        } else {
            i6 = length6;
        }
        str4 = null;
        if (str4 != null) {
            for (int i16 = 0; i16 < i6 - 1; i16++) {
                str5 = PublicSuffixDatabase.a(publicSuffixDatabase.f23356d, bArr, i16);
                if (str5 != null) {
                    break;
                }
            }
        }
        str5 = null;
        if (str5 != null) {
            strArr2 = "!".concat(str5).split("\\.");
        } else if (str3 == null && str4 == null) {
            strArr2 = PublicSuffixDatabase.g;
        } else {
            if (str3 != null) {
                strArr = str3.split("\\.");
            } else {
                strArr = PublicSuffixDatabase.f23351f;
            }
            if (str4 != null) {
                strArr2 = str4.split("\\.");
            } else {
                strArr2 = PublicSuffixDatabase.f23351f;
            }
            if (strArr.length > strArr2.length) {
                strArr2 = strArr;
            }
        }
        if (split.length == strArr2.length && strArr2[0].charAt(0) != '!') {
            sb = null;
        } else {
            if (strArr2[0].charAt(0) == '!') {
                length = split.length;
                length2 = strArr2.length;
            } else {
                length = split.length;
                length2 = strArr2.length + 1;
            }
            StringBuilder sb2 = new StringBuilder();
            String[] split2 = str2.split("\\.");
            for (int i17 = length - length2; i17 < split2.length; i17++) {
                sb2.append(split2[i17]);
                sb2.append('.');
            }
            sb2.deleteCharAt(sb2.length() - 1);
            sb = sb2.toString();
        }
        synchronized (publicSuffixDatabase) {
        }
    }

    public static int e(int i6, String str, String str2) {
        while (i6 < str.length() && str2.indexOf(str.charAt(i6)) == -1) {
            i6++;
        }
        return i6;
    }
}
