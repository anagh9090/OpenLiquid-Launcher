package U4;

import D3.f;
import T4.C0131l;
import T4.H;
import T4.p;
import T4.r;
import d5.i;
import d5.o;
import d5.v;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f3586a;

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f3587b = new String[0];

    /* renamed from: c, reason: collision with root package name */
    public static final p f3588c = p.f(new String[0]);

    /* renamed from: d, reason: collision with root package name */
    public static final H f3589d;
    public static final o e;

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f3590f;
    public static final Charset g;

    /* renamed from: h, reason: collision with root package name */
    public static final TimeZone f3591h;

    /* renamed from: i, reason: collision with root package name */
    public static final f f3592i;

    /* renamed from: j, reason: collision with root package name */
    public static final Method f3593j;

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f3594k;

    /* JADX WARN: Code restructure failed: missing block: B:42:0x010f, code lost:
    
        continue;
     */
    /* JADX WARN: Type inference failed for: r12v0, types: [d5.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [d5.h, d5.f, java.lang.Object] */
    static {
        byte[] bArr = new byte[0];
        f3586a = bArr;
        ?? obj = new Object();
        obj.N(bArr, 0, 0);
        long j6 = 0;
        Method method = null;
        f3589d = new H(method, j6, obj, 0);
        if (j6 >= 0 && j6 <= j6 && 0 >= j6) {
            i[] iVarArr = {i.a("efbbbf"), i.a("feff"), i.a("fffe"), i.a("0000ffff"), i.a("ffff0000")};
            int i6 = o.f21237m;
            ArrayList arrayList = new ArrayList(Arrays.asList(iVarArr));
            Collections.sort(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                arrayList2.add(-1);
            }
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                arrayList2.set(Collections.binarySearch(arrayList, iVarArr[i8]), Integer.valueOf(i8));
            }
            if (((i) arrayList.get(0)).i() != 0) {
                int i9 = 0;
                while (i9 < arrayList.size()) {
                    i iVar = (i) arrayList.get(i9);
                    int i10 = i9 + 1;
                    int i11 = i10;
                    while (i11 < arrayList.size()) {
                        i iVar2 = (i) arrayList.get(i11);
                        iVar2.getClass();
                        if (!iVar2.h(iVar, iVar.i())) {
                            break;
                        }
                        if (iVar2.i() != iVar.i()) {
                            if (((Integer) arrayList2.get(i11)).intValue() > ((Integer) arrayList2.get(i9)).intValue()) {
                                arrayList.remove(i11);
                                arrayList2.remove(i11);
                            } else {
                                i11++;
                            }
                        } else {
                            throw new IllegalArgumentException("duplicate option: " + iVar2);
                        }
                    }
                    i9 = i10;
                }
                ?? obj2 = new Object();
                o.c(0L, obj2, 0, arrayList, 0, arrayList.size(), arrayList2);
                int i12 = (int) (obj2.f21220l / 4);
                int[] iArr = new int[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    iArr[i13] = obj2.F();
                }
                if (obj2.z()) {
                    e = new o((i[]) iVarArr.clone(), iArr);
                    f3590f = Charset.forName("UTF-32BE");
                    g = Charset.forName("UTF-32LE");
                    f3591h = TimeZone.getTimeZone("GMT");
                    f3592i = new f(6);
                    try {
                        method = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
                    } catch (Exception unused) {
                    }
                    f3593j = method;
                    f3594k = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
                    return;
                }
                throw new AssertionError();
            }
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* JADX WARN: Type inference failed for: r8v13, types: [d5.f, java.lang.Object] */
    public static String a(String str) {
        InetAddress f6;
        int i6 = -1;
        int i7 = 0;
        if (str.contains(":")) {
            if (str.startsWith("[") && str.endsWith("]")) {
                f6 = f(str, 1, str.length() - 1);
            } else {
                f6 = f(str, 0, str.length());
            }
            if (f6 != null) {
                byte[] address = f6.getAddress();
                if (address.length == 16) {
                    int i8 = 0;
                    int i9 = 0;
                    while (i8 < address.length) {
                        int i10 = i8;
                        while (i10 < 16 && address[i10] == 0 && address[i10 + 1] == 0) {
                            i10 += 2;
                        }
                        int i11 = i10 - i8;
                        if (i11 > i9 && i11 >= 4) {
                            i6 = i8;
                            i9 = i11;
                        }
                        i8 = i10 + 2;
                    }
                    ?? obj = new Object();
                    while (i7 < address.length) {
                        if (i7 == i6) {
                            obj.O(58);
                            i7 += i9;
                            if (i7 == 16) {
                                obj.O(58);
                            }
                        } else {
                            if (i7 > 0) {
                                obj.O(58);
                            }
                            obj.Q(((address[i7] & 255) << 8) | (address[i7 + 1] & 255));
                            i7 += 2;
                        }
                    }
                    return obj.I();
                }
                if (address.length == 4) {
                    return f6.getHostAddress();
                }
                throw new AssertionError(AbstractC1854a.o("Invalid IPv6 address: '", str, "'"));
            }
            return null;
        }
        try {
            String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
            if (!lowerCase.isEmpty()) {
                while (i7 < lowerCase.length()) {
                    char charAt = lowerCase.charAt(i7);
                    if (charAt > 31 && charAt < 127 && " #%/:?@[\\]".indexOf(charAt) == -1) {
                        i7++;
                    } else {
                        return null;
                    }
                }
                return lowerCase;
            }
            return null;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static int b(long j6) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (j6 >= 0) {
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j6);
                if (millis <= 2147483647L) {
                    if (millis == 0 && j6 > 0) {
                        throw new IllegalArgumentException("timeout too small.");
                    }
                    return (int) millis;
                }
                throw new IllegalArgumentException("timeout too large.");
            }
            throw new NullPointerException("unit == null");
        }
        throw new IllegalArgumentException("timeout < 0");
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e4) {
                throw e4;
            } catch (Exception unused) {
            }
        }
    }

    public static void d(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e4) {
                if (!m(e4)) {
                    throw e4;
                }
            } catch (RuntimeException e6) {
                throw e6;
            } catch (Exception unused) {
            }
        }
    }

    public static int e(char c6) {
        if (c6 >= '0' && c6 <= '9') {
            return c6 - '0';
        }
        if (c6 >= 'a' && c6 <= 'f') {
            return c6 - 'W';
        }
        if (c6 >= 'A' && c6 <= 'F') {
            return c6 - '7';
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InetAddress f(String str, int i6, int i7) {
        int i8;
        byte[] bArr = new byte[16];
        int i9 = i6;
        int i10 = 0;
        int i11 = -1;
        int i12 = -1;
        while (true) {
            if (i9 >= i7) {
                break;
            }
            if (i10 != 16) {
                int i13 = i9 + 2;
                if (i13 <= i7 && str.regionMatches(i9, "::", 0, 2)) {
                    if (i11 == -1) {
                        i10 += 2;
                        i11 = i10;
                        if (i13 == i7) {
                            break;
                        }
                        i12 = i13;
                        i9 = i12;
                        int i14 = 0;
                        while (i9 < i7) {
                        }
                        i8 = i9 - i12;
                        return i8 == 0 ? null : null;
                    }
                    return null;
                }
                if (i10 != 0) {
                    if (str.regionMatches(i9, ":", 0, 1)) {
                        i9++;
                    } else if (str.regionMatches(i9, ".", 0, 1)) {
                        int i15 = i10 - 2;
                        int i16 = i15;
                        while (i12 < i7) {
                            if (i16 != 16) {
                                if (i16 != i15) {
                                    if (str.charAt(i12) == '.') {
                                        i12++;
                                    } else {
                                        return null;
                                    }
                                }
                                int i17 = i12;
                                int i18 = 0;
                                while (i17 < i7) {
                                    char charAt = str.charAt(i17);
                                    if (charAt < '0' || charAt > '9') {
                                        break;
                                    }
                                    if ((i18 != 0 || i12 == i17) && ((i18 * 10) + charAt) - 48 <= 255) {
                                        i17++;
                                    } else {
                                        return null;
                                    }
                                }
                                if (i17 - i12 != 0) {
                                    bArr[i16] = (byte) i18;
                                    i16++;
                                    i12 = i17;
                                } else {
                                    return null;
                                }
                            } else {
                                return null;
                            }
                        }
                        if (i16 == i10 + 2) {
                            i10 += 2;
                        } else {
                            return null;
                        }
                    } else {
                        return null;
                    }
                }
                i12 = i9;
                i9 = i12;
                int i142 = 0;
                while (i9 < i7) {
                    int e4 = e(str.charAt(i9));
                    if (e4 == -1) {
                        break;
                    }
                    i142 = (i142 << 4) + e4;
                    i9++;
                }
                i8 = i9 - i12;
                if (i8 == 0 && i8 <= 4) {
                    int i19 = i10 + 1;
                    bArr[i10] = (byte) (255 & (i142 >>> 8));
                    i10 += 2;
                    bArr[i19] = (byte) (i142 & 255);
                }
            } else {
                return null;
            }
        }
        if (i10 != 16) {
            if (i11 == -1) {
                return null;
            }
            int i20 = i10 - i11;
            System.arraycopy(bArr, i11, bArr, 16 - i20, i20);
            Arrays.fill(bArr, i11, (16 - i10) + i11, (byte) 0);
        }
        try {
            return InetAddress.getByAddress(bArr);
        } catch (UnknownHostException unused) {
            throw new AssertionError();
        }
    }

    public static int g(int i6, int i7, String str, String str2) {
        while (i6 < i7) {
            if (str2.indexOf(str.charAt(i6)) != -1) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static int h(String str, int i6, int i7, char c6) {
        while (i6 < i7) {
            if (str.charAt(i6) == c6) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static String i(r rVar, boolean z5) {
        boolean contains = rVar.f3456d.contains(":");
        String str = rVar.f3456d;
        if (contains) {
            str = AbstractC1854a.o("[", str, "]");
        }
        int i6 = rVar.e;
        if (!z5 && i6 == r.b(rVar.f3453a)) {
            return str;
        }
        return str + ":" + i6;
    }

    public static List j(List list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static List k(Object... objArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) objArr.clone()));
    }

    public static String[] l(Comparator comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i6]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i6++;
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean m(AssertionError assertionError) {
        if (assertionError.getCause() != null && assertionError.getMessage() != null && assertionError.getMessage().contains("getsockname failed")) {
            return true;
        }
        return false;
    }

    public static boolean n(Comparator comparator, String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean o(r rVar, r rVar2) {
        if (rVar.f3456d.equals(rVar2.f3456d) && rVar.e == rVar2.e && rVar.f3453a.equals(rVar2.f3453a)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [d5.f, java.lang.Object] */
    public static boolean p(v vVar, int i6) {
        long j6;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long nanoTime = System.nanoTime();
        if (vVar.b().e()) {
            j6 = vVar.b().c() - nanoTime;
        } else {
            j6 = Long.MAX_VALUE;
        }
        vVar.b().d(Math.min(j6, timeUnit.toNanos(i6)) + nanoTime);
        try {
            ?? obj = new Object();
            while (vVar.m(obj, 8192L) != -1) {
                obj.a();
            }
            if (j6 == Long.MAX_VALUE) {
                vVar.b().a();
                return true;
            }
            vVar.b().d(nanoTime + j6);
            return true;
        } catch (InterruptedIOException unused) {
            if (j6 == Long.MAX_VALUE) {
                vVar.b().a();
                return false;
            }
            vVar.b().d(nanoTime + j6);
            return false;
        } catch (Throwable th) {
            if (j6 == Long.MAX_VALUE) {
                vVar.b().a();
            } else {
                vVar.b().d(nanoTime + j6);
            }
            throw th;
        }
    }

    public static int q(String str, int i6, int i7) {
        while (i6 < i7) {
            char charAt = str.charAt(i6);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static int r(String str, int i6, int i7) {
        for (int i8 = i7 - 1; i8 >= i6; i8--) {
            char charAt = str.charAt(i8);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i8 + 1;
            }
        }
        return i6;
    }

    public static p s(ArrayList arrayList) {
        T4.o oVar = new T4.o(0);
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            Z4.b bVar = (Z4.b) obj;
            C0131l c0131l = C0131l.f3435c;
            String l2 = bVar.f4398a.l();
            String l5 = bVar.f4399b.l();
            c0131l.getClass();
            oVar.a(l2, l5);
        }
        return new p(oVar);
    }
}
