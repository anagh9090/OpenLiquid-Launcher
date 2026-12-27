package p0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import com.google.android.gms.internal.ads.C1141qn;
import com.google.android.gms.internal.ads.Up;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final com.bumptech.glide.manager.e f23398a = new com.bumptech.glide.manager.e(17);

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f23399b = {112, 114, 111, 0};

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f23400c = {112, 114, 109, 0};

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f23401d = {48, 49, 53, 0};
    public static final byte[] e = {48, 49, 48, 0};

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f23402f = {48, 48, 57, 0};
    public static final byte[] g = {48, 48, 53, 0};

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f23403h = {48, 48, 49, 0};

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f23404i = {48, 48, 49, 0};

    /* renamed from: j, reason: collision with root package name */
    public static final byte[] f23405j = {48, 48, 50, 0};

    public static byte[] a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static byte[] b(C2001a[] c2001aArr, byte[] bArr) {
        int i6 = 0;
        int i7 = 0;
        for (C2001a c2001a : c2001aArr) {
            i7 += ((((c2001a.g * 2) + 7) & (-8)) / 8) + (c2001a.e * 2) + d(bArr, c2001a.f23391a, c2001a.f23392b).getBytes(StandardCharsets.UTF_8).length + 16 + c2001a.f23395f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i7);
        if (Arrays.equals(bArr, f23402f)) {
            int length = c2001aArr.length;
            while (i6 < length) {
                C2001a c2001a2 = c2001aArr[i6];
                q(byteArrayOutputStream, c2001a2, d(bArr, c2001a2.f23391a, c2001a2.f23392b));
                p(byteArrayOutputStream, c2001a2);
                i6++;
            }
        } else {
            for (C2001a c2001a3 : c2001aArr) {
                q(byteArrayOutputStream, c2001a3, d(bArr, c2001a3.f23391a, c2001a3.f23392b));
            }
            int length2 = c2001aArr.length;
            while (i6 < length2) {
                p(byteArrayOutputStream, c2001aArr[i6]);
                i6++;
            }
        }
        if (byteArrayOutputStream.size() == i7) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i7);
    }

    public static boolean c(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return false;
            }
            boolean z5 = true;
            for (File file2 : listFiles) {
                if (c(file2) && z5) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            return z5;
        }
        file.delete();
        return true;
    }

    public static String d(byte[] bArr, String str, String str2) {
        Object obj;
        byte[] bArr2 = f23403h;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = g;
        String str3 = "!";
        if (!equals && !Arrays.equals(bArr, bArr3)) {
            obj = "!";
        } else {
            obj = ":";
        }
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (!str2.contains("!") && !str2.contains(":")) {
                if (!str2.endsWith(".apk")) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    if (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) {
                        str3 = ":";
                    }
                    return Up.q(sb, str3, str2);
                }
            } else {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            }
        }
        return str2;
    }

    public static void e(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public static byte[] f(InputStream inputStream, int i6) {
        byte[] bArr = new byte[i6];
        int i7 = 0;
        while (i7 < i6) {
            int read = inputStream.read(bArr, i7, i6 - i7);
            if (read >= 0) {
                i7 += read;
            } else {
                throw new IllegalStateException(Up.j(i6, "Not enough bytes to read: "));
            }
        }
        return bArr;
    }

    public static int[] g(ByteArrayInputStream byteArrayInputStream, int i6) {
        int[] iArr = new int[i6];
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 += (int) m(byteArrayInputStream, 2);
            iArr[i8] = i7;
        }
        return iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] h(FileInputStream fileInputStream, int i6, int i7) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i7];
            byte[] bArr2 = new byte[2048];
            int i8 = 0;
            int i9 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i8 < i6) {
                int read = fileInputStream.read(bArr2);
                if (read >= 0) {
                    inflater.setInput(bArr2, 0, read);
                    try {
                        i9 += inflater.inflate(bArr, i9, i7 - i9);
                        i8 += read;
                    } catch (DataFormatException e4) {
                        throw new IllegalStateException(e4.getMessage());
                    }
                } else {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i6 + " bytes");
                }
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i6 + " actual=" + i8);
        } finally {
            inflater.end();
        }
    }

    public static C2001a[] i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C2001a[] c2001aArr) {
        byte[] bArr3 = f23404i;
        if (Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(f23401d, bArr2)) {
                if (Arrays.equals(bArr, bArr3)) {
                    int m5 = (int) m(fileInputStream, 1);
                    byte[] h6 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
                    if (fileInputStream.read() <= 0) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h6);
                        try {
                            C2001a[] j6 = j(byteArrayInputStream, m5, c2001aArr);
                            byteArrayInputStream.close();
                            return j6;
                        } catch (Throwable th) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    throw new IllegalStateException("Content found after the end of file");
                }
                throw new IllegalStateException("Unsupported meta version");
            }
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (Arrays.equals(bArr, f23405j)) {
            int m6 = (int) m(fileInputStream, 2);
            byte[] h7 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(h7);
                try {
                    C2001a[] k5 = k(byteArrayInputStream2, bArr2, m6, c2001aArr);
                    byteArrayInputStream2.close();
                    return k5;
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
            throw new IllegalStateException("Content found after the end of file");
        }
        throw new IllegalStateException("Unsupported meta version");
    }

    public static C2001a[] j(ByteArrayInputStream byteArrayInputStream, int i6, C2001a[] c2001aArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C2001a[0];
        }
        if (i6 == c2001aArr.length) {
            String[] strArr = new String[i6];
            int[] iArr = new int[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                int m5 = (int) m(byteArrayInputStream, 2);
                iArr[i7] = (int) m(byteArrayInputStream, 2);
                strArr[i7] = new String(f(byteArrayInputStream, m5), StandardCharsets.UTF_8);
            }
            for (int i8 = 0; i8 < i6; i8++) {
                C2001a c2001a = c2001aArr[i8];
                if (c2001a.f23392b.equals(strArr[i8])) {
                    int i9 = iArr[i8];
                    c2001a.e = i9;
                    c2001a.f23396h = g(byteArrayInputStream, i9);
                } else {
                    throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
                }
            }
            return c2001aArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static C2001a[] k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i6, C2001a[] c2001aArr) {
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new C2001a[0];
        }
        if (i6 == c2001aArr.length) {
            for (int i7 = 0; i7 < i6; i7++) {
                m(byteArrayInputStream, 2);
                String str2 = new String(f(byteArrayInputStream, (int) m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
                long m5 = m(byteArrayInputStream, 4);
                int m6 = (int) m(byteArrayInputStream, 2);
                C2001a c2001a = null;
                if (c2001aArr.length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    if (indexOf > 0) {
                        str = str2.substring(indexOf + 1);
                    } else {
                        str = str2;
                    }
                    int i8 = 0;
                    while (true) {
                        if (i8 >= c2001aArr.length) {
                            break;
                        }
                        if (c2001aArr[i8].f23392b.equals(str)) {
                            c2001a = c2001aArr[i8];
                            break;
                        }
                        i8++;
                    }
                }
                if (c2001a != null) {
                    c2001a.f23394d = m5;
                    int[] g5 = g(byteArrayInputStream, m6);
                    if (Arrays.equals(bArr, f23403h)) {
                        c2001a.e = m6;
                        c2001a.f23396h = g5;
                    }
                } else {
                    throw new IllegalStateException("Missing profile key: ".concat(str2));
                }
            }
            return c2001aArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static C2001a[] l(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, e)) {
            int m5 = (int) m(fileInputStream, 1);
            byte[] h6 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h6);
                try {
                    C2001a[] n2 = n(byteArrayInputStream, str, m5);
                    byteArrayInputStream.close();
                    return n2;
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            throw new IllegalStateException("Content found after the end of file");
        }
        throw new IllegalStateException("Unsupported version");
    }

    public static long m(InputStream inputStream, int i6) {
        byte[] f6 = f(inputStream, i6);
        long j6 = 0;
        for (int i7 = 0; i7 < i6; i7++) {
            j6 += (f6[i7] & 255) << (i7 * 8);
        }
        return j6;
    }

    public static C2001a[] n(ByteArrayInputStream byteArrayInputStream, String str, int i6) {
        TreeMap treeMap;
        int i7;
        if (byteArrayInputStream.available() == 0) {
            return new C2001a[0];
        }
        C2001a[] c2001aArr = new C2001a[i6];
        for (int i8 = 0; i8 < i6; i8++) {
            int m5 = (int) m(byteArrayInputStream, 2);
            int m6 = (int) m(byteArrayInputStream, 2);
            c2001aArr[i8] = new C2001a(str, new String(f(byteArrayInputStream, m5), StandardCharsets.UTF_8), m(byteArrayInputStream, 4), m6, (int) m(byteArrayInputStream, 4), (int) m(byteArrayInputStream, 4), new int[m6], new TreeMap());
        }
        for (int i9 = 0; i9 < i6; i9++) {
            C2001a c2001a = c2001aArr[i9];
            int available = byteArrayInputStream.available() - c2001a.f23395f;
            int i10 = 0;
            while (true) {
                int available2 = byteArrayInputStream.available();
                treeMap = c2001a.f23397i;
                if (available2 <= available) {
                    break;
                }
                i10 += (int) m(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i10), 1);
                for (int m7 = (int) m(byteArrayInputStream, 2); m7 > 0; m7--) {
                    m(byteArrayInputStream, 2);
                    int m8 = (int) m(byteArrayInputStream, 1);
                    if (m8 != 6 && m8 != 7) {
                        while (m8 > 0) {
                            m(byteArrayInputStream, 1);
                            for (int m9 = (int) m(byteArrayInputStream, 1); m9 > 0; m9--) {
                                m(byteArrayInputStream, 2);
                            }
                            m8--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() == available) {
                c2001a.f23396h = g(byteArrayInputStream, c2001a.e);
                int i11 = c2001a.g;
                BitSet valueOf = BitSet.valueOf(f(byteArrayInputStream, (((i11 * 2) + 7) & (-8)) / 8));
                for (int i12 = 0; i12 < i11; i12++) {
                    if (valueOf.get(i12)) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    if (valueOf.get(i12 + i11)) {
                        i7 |= 4;
                    }
                    if (i7 != 0) {
                        Integer num = (Integer) treeMap.get(Integer.valueOf(i12));
                        if (num == null) {
                            num = 0;
                        }
                        treeMap.put(Integer.valueOf(i12), Integer.valueOf(i7 | num.intValue()));
                    }
                }
            } else {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
        }
        return c2001aArr;
    }

    /* JADX WARN: Finally extract failed */
    public static boolean o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C2001a[] c2001aArr) {
        long j6;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f23401d;
        if (Arrays.equals(bArr, bArr2)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                v(byteArrayOutputStream2, c2001aArr.length);
                int i6 = 2;
                for (C2001a c2001a : c2001aArr) {
                    u(byteArrayOutputStream2, c2001a.f23393c, 4);
                    u(byteArrayOutputStream2, c2001a.f23394d, 4);
                    u(byteArrayOutputStream2, c2001a.g, 4);
                    String d6 = d(bArr2, c2001a.f23391a, c2001a.f23392b);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = d6.getBytes(charset).length;
                    v(byteArrayOutputStream2, length2);
                    i6 = i6 + 14 + length2;
                    byteArrayOutputStream2.write(d6.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i6 == byteArray.length) {
                    h hVar = new h(1, false, byteArray);
                    byteArrayOutputStream2.close();
                    arrayList2.add(hVar);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    int i7 = 0;
                    for (int i8 = 0; i8 < c2001aArr.length; i8++) {
                        try {
                            C2001a c2001a2 = c2001aArr[i8];
                            v(byteArrayOutputStream3, i8);
                            v(byteArrayOutputStream3, c2001a2.e);
                            i7 = i7 + 4 + (c2001a2.e * 2);
                            int[] iArr = c2001a2.f23396h;
                            int length3 = iArr.length;
                            int i9 = 0;
                            int i10 = 0;
                            while (i9 < length3) {
                                int i11 = iArr[i9];
                                v(byteArrayOutputStream3, i11 - i10);
                                i9++;
                                i10 = i11;
                            }
                        } catch (Throwable th) {
                        }
                    }
                    byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                    if (i7 == byteArray2.length) {
                        h hVar2 = new h(3, true, byteArray2);
                        byteArrayOutputStream3.close();
                        arrayList2.add(hVar2);
                        byteArrayOutputStream3 = new ByteArrayOutputStream();
                        int i12 = 0;
                        int i13 = 0;
                        while (i12 < c2001aArr.length) {
                            try {
                                C2001a c2001a3 = c2001aArr[i12];
                                Iterator it = c2001a3.f23397i.entrySet().iterator();
                                int i14 = 0;
                                while (it.hasNext()) {
                                    i14 |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
                                }
                                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                try {
                                    r(byteArrayOutputStream4, i14, c2001a3);
                                    byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                                    byteArrayOutputStream4.close();
                                    byteArrayOutputStream4 = new ByteArrayOutputStream();
                                    try {
                                        s(byteArrayOutputStream4, c2001a3);
                                        byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                                        byteArrayOutputStream4.close();
                                        v(byteArrayOutputStream3, i12);
                                        int length4 = byteArray3.length + 2 + byteArray4.length;
                                        int i15 = i13 + 6;
                                        ArrayList arrayList4 = arrayList3;
                                        u(byteArrayOutputStream3, length4, 4);
                                        v(byteArrayOutputStream3, i14);
                                        byteArrayOutputStream3.write(byteArray3);
                                        byteArrayOutputStream3.write(byteArray4);
                                        i13 = i15 + length4;
                                        i12++;
                                        arrayList3 = arrayList4;
                                    } finally {
                                    }
                                } finally {
                                }
                            } finally {
                                try {
                                    byteArrayOutputStream3.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                        }
                        ArrayList arrayList5 = arrayList3;
                        byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
                        if (i13 == byteArray5.length) {
                            h hVar3 = new h(4, true, byteArray5);
                            byteArrayOutputStream3.close();
                            arrayList2.add(hVar3);
                            long j7 = 4;
                            long size = j7 + j7 + 4 + (arrayList2.size() * 16);
                            u(byteArrayOutputStream, arrayList2.size(), 4);
                            int i16 = 0;
                            while (i16 < arrayList2.size()) {
                                h hVar4 = (h) arrayList2.get(i16);
                                int i17 = hVar4.f23415a;
                                if (i17 != 1) {
                                    if (i17 != 2) {
                                        if (i17 != 3) {
                                            if (i17 != 4) {
                                                if (i17 == 5) {
                                                    j6 = 4;
                                                } else {
                                                    throw null;
                                                }
                                            } else {
                                                j6 = 3;
                                            }
                                        } else {
                                            j6 = 2;
                                        }
                                    } else {
                                        j6 = 1;
                                    }
                                } else {
                                    j6 = 0;
                                }
                                u(byteArrayOutputStream, j6, 4);
                                u(byteArrayOutputStream, size, 4);
                                byte[] bArr3 = hVar4.f23416b;
                                if (hVar4.f23417c) {
                                    long length5 = bArr3.length;
                                    byte[] a6 = a(bArr3);
                                    arrayList = arrayList5;
                                    arrayList.add(a6);
                                    u(byteArrayOutputStream, a6.length, 4);
                                    u(byteArrayOutputStream, length5, 4);
                                    length = a6.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr3);
                                    u(byteArrayOutputStream, bArr3.length, 4);
                                    u(byteArrayOutputStream, 0L, 4);
                                    length = bArr3.length;
                                }
                                size += length;
                                i16++;
                                arrayList5 = arrayList;
                            }
                            ArrayList arrayList6 = arrayList5;
                            for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                byteArrayOutputStream.write((byte[]) arrayList6.get(i18));
                            }
                            return true;
                        }
                        throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray5.length);
                    }
                    throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
                }
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream2.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        }
        byte[] bArr4 = e;
        if (Arrays.equals(bArr, bArr4)) {
            byte[] b2 = b(c2001aArr, bArr4);
            u(byteArrayOutputStream, c2001aArr.length, 1);
            u(byteArrayOutputStream, b2.length, 4);
            byte[] a7 = a(b2);
            u(byteArrayOutputStream, a7.length, 4);
            byteArrayOutputStream.write(a7);
            return true;
        }
        byte[] bArr5 = g;
        if (Arrays.equals(bArr, bArr5)) {
            u(byteArrayOutputStream, c2001aArr.length, 1);
            for (C2001a c2001a4 : c2001aArr) {
                int size2 = c2001a4.f23397i.size() * 4;
                String d7 = d(bArr5, c2001a4.f23391a, c2001a4.f23392b);
                Charset charset2 = StandardCharsets.UTF_8;
                v(byteArrayOutputStream, d7.getBytes(charset2).length);
                v(byteArrayOutputStream, c2001a4.f23396h.length);
                u(byteArrayOutputStream, size2, 4);
                u(byteArrayOutputStream, c2001a4.f23393c, 4);
                byteArrayOutputStream.write(d7.getBytes(charset2));
                Iterator it2 = c2001a4.f23397i.keySet().iterator();
                while (it2.hasNext()) {
                    v(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                    v(byteArrayOutputStream, 0);
                }
                for (int i19 : c2001a4.f23396h) {
                    v(byteArrayOutputStream, i19);
                }
            }
            return true;
        }
        byte[] bArr6 = f23402f;
        if (Arrays.equals(bArr, bArr6)) {
            byte[] b6 = b(c2001aArr, bArr6);
            u(byteArrayOutputStream, c2001aArr.length, 1);
            u(byteArrayOutputStream, b6.length, 4);
            byte[] a8 = a(b6);
            u(byteArrayOutputStream, a8.length, 4);
            byteArrayOutputStream.write(a8);
            return true;
        }
        byte[] bArr7 = f23403h;
        if (Arrays.equals(bArr, bArr7)) {
            v(byteArrayOutputStream, c2001aArr.length);
            for (C2001a c2001a5 : c2001aArr) {
                String d8 = d(bArr7, c2001a5.f23391a, c2001a5.f23392b);
                Charset charset3 = StandardCharsets.UTF_8;
                v(byteArrayOutputStream, d8.getBytes(charset3).length);
                TreeMap treeMap = c2001a5.f23397i;
                v(byteArrayOutputStream, treeMap.size());
                v(byteArrayOutputStream, c2001a5.f23396h.length);
                u(byteArrayOutputStream, c2001a5.f23393c, 4);
                byteArrayOutputStream.write(d8.getBytes(charset3));
                Iterator it3 = treeMap.keySet().iterator();
                while (it3.hasNext()) {
                    v(byteArrayOutputStream, ((Integer) it3.next()).intValue());
                }
                for (int i20 : c2001a5.f23396h) {
                    v(byteArrayOutputStream, i20);
                }
            }
            return true;
        }
        return false;
    }

    public static void p(ByteArrayOutputStream byteArrayOutputStream, C2001a c2001a) {
        s(byteArrayOutputStream, c2001a);
        int[] iArr = c2001a.f23396h;
        int length = iArr.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int i8 = iArr[i6];
            v(byteArrayOutputStream, i8 - i7);
            i6++;
            i7 = i8;
        }
        int i9 = c2001a.g;
        byte[] bArr = new byte[(((i9 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : c2001a.f23397i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i10 = intValue / 8;
                bArr[i10] = (byte) (bArr[i10] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i11 = intValue + i9;
                int i12 = i11 / 8;
                bArr[i12] = (byte) ((1 << (i11 % 8)) | bArr[i12]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream, C2001a c2001a, String str) {
        Charset charset = StandardCharsets.UTF_8;
        v(byteArrayOutputStream, str.getBytes(charset).length);
        v(byteArrayOutputStream, c2001a.e);
        u(byteArrayOutputStream, c2001a.f23395f, 4);
        u(byteArrayOutputStream, c2001a.f23393c, 4);
        u(byteArrayOutputStream, c2001a.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream, int i6, C2001a c2001a) {
        int bitCount = Integer.bitCount(i6 & (-2));
        int i7 = c2001a.g;
        byte[] bArr = new byte[(((bitCount * i7) + 7) & (-8)) / 8];
        for (Map.Entry entry : c2001a.f23397i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i8 = 0;
            for (int i9 = 1; i9 <= 4; i9 <<= 1) {
                if (i9 != 1 && (i9 & i6) != 0) {
                    if ((i9 & intValue2) == i9) {
                        int i10 = (i8 * i7) + intValue;
                        int i11 = i10 / 8;
                        bArr[i11] = (byte) ((1 << (i10 % 8)) | bArr[i11]);
                    }
                    i8++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void s(ByteArrayOutputStream byteArrayOutputStream, C2001a c2001a) {
        int i6 = 0;
        for (Map.Entry entry : c2001a.f23397i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                v(byteArrayOutputStream, intValue - i6);
                v(byteArrayOutputStream, 0);
                i6 = intValue;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:48|(1:50)|51|52|(3:53|54|55)|56|57|(3:239|240|(4:242|243|244|245)(2:249|250))|59|(3:68|69|(3:76|77|(4:79|80|81|(1:75))(2:82|83))(3:(1:72)|73|(0)))|100|(2:104|(5:108|109|110|111|(2:113|114)(3:115|116|117))(2:106|107))|132|(1:134)(3:138|139|(13:143|144|145|146|147|148|149|150|151|(3:156|157|(9:159|(2:160|(1:162)(1:163))|164|165|166|167|168|169|170))|153|154|155)(2:141|142))|(1:136)|137) */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0116, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0117, code lost:
    
        r20.f(7, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02cd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0150 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void t(Context context, Executor executor, InterfaceC2002b interfaceC2002b, boolean z5) {
        FileInputStream fileInputStream;
        C2001a[] c2001aArr;
        C2001a[] c2001aArr2;
        C2001a[] c2001aArr3;
        byte[] bArr;
        boolean z6;
        Throwable th;
        Throwable th2;
        FileLock tryLock;
        boolean z7;
        byte[] bArr2;
        ByteArrayOutputStream byteArrayOutputStream;
        int i6;
        C1141qn c1141qn;
        FileInputStream b2;
        boolean z8;
        boolean z9;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z5) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long readLong = dataInputStream.readLong();
                            dataInputStream.close();
                            if (readLong == packageInfo.lastUpdateTime) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (z9) {
                                interfaceC2002b.f(2, null);
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                    if (z9) {
                        context.getPackageName();
                        g.c(context, false);
                        return;
                    }
                }
                z9 = false;
                if (z9) {
                }
            }
            context.getPackageName();
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            C1141qn c1141qn2 = new C1141qn(assets, executor, interfaceC2002b, name, file2);
            byte[] bArr3 = (byte[]) c1141qn2.f13888n;
            if (bArr3 == null) {
                c1141qn2.c(3, Integer.valueOf(Build.VERSION.SDK_INT));
            } else {
                if (file2.exists()) {
                    if (!file2.canWrite()) {
                        c1141qn2.c(4, null);
                    }
                    c1141qn2.f13885k = true;
                    byte[] bArr4 = f23399b;
                    try {
                        try {
                            fileInputStream = c1141qn2.b(assets, "dexopt/baseline.prof");
                        } catch (FileNotFoundException e4) {
                            interfaceC2002b.f(6, e4);
                            fileInputStream = null;
                            if (fileInputStream != null) {
                            }
                            c2001aArr2 = (C2001a[]) c1141qn2.f13891q;
                            if (c2001aArr2 != null) {
                            }
                            InterfaceC2002b interfaceC2002b2 = (InterfaceC2002b) c1141qn2.f13887m;
                            c2001aArr3 = (C2001a[]) c1141qn2.f13891q;
                            if (c2001aArr3 != null) {
                            }
                            bArr = (byte[]) c1141qn2.f13892r;
                            if (bArr != null) {
                            }
                            if (z6) {
                            }
                            z7 = z6;
                            if (!z7) {
                            }
                            z8 = false;
                            g.c(context, z8);
                        } catch (IOException e6) {
                            interfaceC2002b.f(7, e6);
                            fileInputStream = null;
                            if (fileInputStream != null) {
                            }
                            c2001aArr2 = (C2001a[]) c1141qn2.f13891q;
                            if (c2001aArr2 != null) {
                            }
                            InterfaceC2002b interfaceC2002b22 = (InterfaceC2002b) c1141qn2.f13887m;
                            c2001aArr3 = (C2001a[]) c1141qn2.f13891q;
                            if (c2001aArr3 != null) {
                            }
                            bArr = (byte[]) c1141qn2.f13892r;
                            if (bArr != null) {
                            }
                            if (z6) {
                            }
                            z7 = z6;
                            if (!z7) {
                            }
                            z8 = false;
                            g.c(context, z8);
                        }
                        if (fileInputStream != null) {
                            try {
                            } catch (IOException e7) {
                                interfaceC2002b.f(7, e7);
                                fileInputStream.close();
                                c2001aArr = null;
                                c1141qn2.f13891q = c2001aArr;
                                c2001aArr2 = (C2001a[]) c1141qn2.f13891q;
                                if (c2001aArr2 != null) {
                                }
                                InterfaceC2002b interfaceC2002b222 = (InterfaceC2002b) c1141qn2.f13887m;
                                c2001aArr3 = (C2001a[]) c1141qn2.f13891q;
                                if (c2001aArr3 != null) {
                                }
                                bArr = (byte[]) c1141qn2.f13892r;
                                if (bArr != null) {
                                }
                                if (z6) {
                                }
                                z7 = z6;
                                if (!z7) {
                                }
                                z8 = false;
                                g.c(context, z8);
                            } catch (IllegalStateException e8) {
                                interfaceC2002b.f(8, e8);
                                fileInputStream.close();
                                c2001aArr = null;
                                c1141qn2.f13891q = c2001aArr;
                                c2001aArr2 = (C2001a[]) c1141qn2.f13891q;
                                if (c2001aArr2 != null) {
                                }
                                InterfaceC2002b interfaceC2002b2222 = (InterfaceC2002b) c1141qn2.f13887m;
                                c2001aArr3 = (C2001a[]) c1141qn2.f13891q;
                                if (c2001aArr3 != null) {
                                }
                                bArr = (byte[]) c1141qn2.f13892r;
                                if (bArr != null) {
                                }
                                if (z6) {
                                }
                                z7 = z6;
                                if (!z7) {
                                }
                                z8 = false;
                                g.c(context, z8);
                            }
                            if (Arrays.equals(bArr4, f(fileInputStream, 4))) {
                                c2001aArr = l(fileInputStream, f(fileInputStream, 4), (String) c1141qn2.f13890p);
                                try {
                                    fileInputStream.close();
                                } catch (IOException e9) {
                                    interfaceC2002b.f(7, e9);
                                }
                                c1141qn2.f13891q = c2001aArr;
                            } else {
                                throw new IllegalStateException("Invalid magic");
                            }
                        }
                        c2001aArr2 = (C2001a[]) c1141qn2.f13891q;
                        if (c2001aArr2 != null && (i6 = Build.VERSION.SDK_INT) >= 24 && (i6 >= 31 || i6 == 24 || i6 == 25)) {
                            try {
                                b2 = c1141qn2.b(assets, "dexopt/baseline.profm");
                            } catch (FileNotFoundException e10) {
                                interfaceC2002b.f(9, e10);
                            } catch (IOException e11) {
                                interfaceC2002b.f(7, e11);
                            } catch (IllegalStateException e12) {
                                c1141qn2.f13891q = null;
                                interfaceC2002b.f(8, e12);
                            }
                            if (b2 == null) {
                                try {
                                    if (Arrays.equals(f23400c, f(b2, 4))) {
                                        c1141qn2.f13891q = i(b2, f(b2, 4), bArr3, c2001aArr2);
                                        b2.close();
                                        c1141qn = c1141qn2;
                                        if (c1141qn != null) {
                                            c1141qn2 = c1141qn;
                                        }
                                    } else {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                } finally {
                                }
                            } else {
                                if (b2 != null) {
                                    b2.close();
                                }
                                c1141qn = null;
                                if (c1141qn != null) {
                                }
                            }
                        }
                        InterfaceC2002b interfaceC2002b22222 = (InterfaceC2002b) c1141qn2.f13887m;
                        c2001aArr3 = (C2001a[]) c1141qn2.f13891q;
                        if (c2001aArr3 != null && (bArr2 = (byte[]) c1141qn2.f13888n) != null) {
                            if (!c1141qn2.f13885k) {
                                try {
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                    try {
                                        byteArrayOutputStream.write(bArr4);
                                        byteArrayOutputStream.write(bArr2);
                                    } finally {
                                    }
                                } catch (IOException e13) {
                                    interfaceC2002b22222.f(7, e13);
                                } catch (IllegalStateException e14) {
                                    interfaceC2002b22222.f(8, e14);
                                }
                                if (!o(byteArrayOutputStream, bArr2, c2001aArr3)) {
                                    interfaceC2002b22222.f(5, null);
                                    c1141qn2.f13891q = null;
                                    byteArrayOutputStream.close();
                                } else {
                                    c1141qn2.f13892r = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    c1141qn2.f13891q = null;
                                }
                            } else {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                        }
                        bArr = (byte[]) c1141qn2.f13892r;
                        if (bArr != null) {
                            z6 = false;
                        } else {
                            try {
                                if (c1141qn2.f13885k) {
                                    try {
                                        try {
                                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                                            try {
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream((File) c1141qn2.f13889o);
                                                    try {
                                                        try {
                                                            FileChannel channel = fileOutputStream.getChannel();
                                                            try {
                                                                tryLock = channel.tryLock();
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                            }
                                                            try {
                                                                try {
                                                                    if (tryLock != null) {
                                                                        try {
                                                                            if (tryLock.isValid()) {
                                                                                byte[] bArr5 = new byte[512];
                                                                                while (true) {
                                                                                    int read = byteArrayInputStream.read(bArr5);
                                                                                    if (read <= 0) {
                                                                                        break;
                                                                                    } else {
                                                                                        fileOutputStream.write(bArr5, 0, read);
                                                                                    }
                                                                                }
                                                                                c1141qn2.c(1, null);
                                                                                tryLock.close();
                                                                                channel.close();
                                                                                fileOutputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                c1141qn2.f13892r = null;
                                                                                c1141qn2.f13891q = null;
                                                                                z6 = true;
                                                                            }
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            Throwable th5 = th;
                                                                            if (tryLock != null) {
                                                                                try {
                                                                                    tryLock.close();
                                                                                    throw th5;
                                                                                } catch (Throwable th6) {
                                                                                    th5.addSuppressed(th6);
                                                                                    throw th5;
                                                                                }
                                                                            }
                                                                            throw th5;
                                                                        }
                                                                    }
                                                                    throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                }
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                                Throwable th9 = th;
                                                                if (channel != null) {
                                                                    try {
                                                                        channel.close();
                                                                        throw th9;
                                                                    } catch (Throwable th10) {
                                                                        th9.addSuppressed(th10);
                                                                        throw th9;
                                                                    }
                                                                }
                                                                throw th9;
                                                            }
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            th2 = th;
                                                            try {
                                                                fileOutputStream.close();
                                                                throw th2;
                                                            } catch (Throwable th12) {
                                                                th2.addSuppressed(th12);
                                                                throw th2;
                                                            }
                                                        }
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                        th2 = th;
                                                        fileOutputStream.close();
                                                        throw th2;
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    th = th;
                                                    try {
                                                        byteArrayInputStream.close();
                                                        throw th;
                                                    } catch (Throwable th15) {
                                                        th.addSuppressed(th15);
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th16) {
                                                th = th16;
                                                th = th;
                                                byteArrayInputStream.close();
                                                throw th;
                                            }
                                        } catch (FileNotFoundException e15) {
                                            e = e15;
                                            c1141qn2.c(6, e);
                                            z6 = false;
                                            if (z6) {
                                            }
                                            z7 = z6;
                                            if (!z7) {
                                            }
                                            z8 = false;
                                            g.c(context, z8);
                                        } catch (IOException e16) {
                                            e = e16;
                                            c1141qn2.c(7, e);
                                            z6 = false;
                                            if (z6) {
                                            }
                                            z7 = z6;
                                            if (!z7) {
                                            }
                                            z8 = false;
                                            g.c(context, z8);
                                        }
                                    } catch (FileNotFoundException e17) {
                                        e = e17;
                                        c1141qn2.c(6, e);
                                        z6 = false;
                                        if (z6) {
                                        }
                                        z7 = z6;
                                        if (!z7) {
                                        }
                                        z8 = false;
                                        g.c(context, z8);
                                    } catch (IOException e18) {
                                        e = e18;
                                        c1141qn2.c(7, e);
                                        z6 = false;
                                        if (z6) {
                                        }
                                        z7 = z6;
                                        if (!z7) {
                                        }
                                        z8 = false;
                                        g.c(context, z8);
                                    }
                                } else {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                            } finally {
                                c1141qn2.f13892r = null;
                                c1141qn2.f13891q = null;
                            }
                        }
                        if (z6) {
                            e(packageInfo, filesDir);
                        }
                        z7 = z6;
                    } finally {
                    }
                } else {
                    try {
                        if (!file2.createNewFile()) {
                            c1141qn2.c(4, null);
                        }
                        c1141qn2.f13885k = true;
                        byte[] bArr42 = f23399b;
                        fileInputStream = c1141qn2.b(assets, "dexopt/baseline.prof");
                        if (fileInputStream != null) {
                        }
                        c2001aArr2 = (C2001a[]) c1141qn2.f13891q;
                        if (c2001aArr2 != null) {
                            b2 = c1141qn2.b(assets, "dexopt/baseline.profm");
                            if (b2 == null) {
                            }
                        }
                        InterfaceC2002b interfaceC2002b222222 = (InterfaceC2002b) c1141qn2.f13887m;
                        c2001aArr3 = (C2001a[]) c1141qn2.f13891q;
                        if (c2001aArr3 != null) {
                            if (!c1141qn2.f13885k) {
                            }
                        }
                        bArr = (byte[]) c1141qn2.f13892r;
                        if (bArr != null) {
                        }
                        if (z6) {
                        }
                        z7 = z6;
                    } catch (IOException unused2) {
                        c1141qn2.c(4, null);
                    }
                }
                if (!z7 && z5) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                g.c(context, z8);
            }
            z7 = false;
            if (!z7) {
            }
            z8 = false;
            g.c(context, z8);
        } catch (PackageManager.NameNotFoundException e19) {
            interfaceC2002b.f(7, e19);
            g.c(context, false);
        }
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream, long j6, int i6) {
        byte[] bArr = new byte[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            bArr[i7] = (byte) ((j6 >> (i7 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void v(ByteArrayOutputStream byteArrayOutputStream, int i6) {
        u(byteArrayOutputStream, i6, 2);
    }
}
