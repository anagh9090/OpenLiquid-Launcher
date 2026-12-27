package P3;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.B3;
import com.google.android.gms.internal.ads.C1049oj;
import com.google.android.gms.internal.ads.C1421x3;
import com.google.android.gms.internal.ads.N3;
import com.google.android.gms.internal.ads.O4;
import com.google.android.gms.internal.ads.P3;
import com.google.android.gms.internal.ads.Q3;
import com.google.android.gms.internal.ads.R3;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public long f2523a;

    /* renamed from: b, reason: collision with root package name */
    public final Serializable f2524b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2525c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2526d;

    public h(long j6, String str, String str2, int i6) {
        this.f2523a = j6;
        this.f2524b = str;
        this.f2525c = str2;
        this.f2526d = i6;
    }

    public static int d(Q3 q32) {
        return (m(q32) << 24) | m(q32) | (m(q32) << 8) | (m(q32) << 16);
    }

    public static long e(Q3 q32) {
        return (m(q32) & 255) | ((m(q32) & 255) << 8) | ((m(q32) & 255) << 16) | ((m(q32) & 255) << 24) | ((m(q32) & 255) << 32) | ((m(q32) & 255) << 40) | ((m(q32) & 255) << 48) | ((m(q32) & 255) << 56);
    }

    public static String g(Q3 q32) {
        return new String(l(q32, e(q32)), "UTF-8");
    }

    public static void i(BufferedOutputStream bufferedOutputStream, int i6) {
        bufferedOutputStream.write(i6 & 255);
        bufferedOutputStream.write((i6 >> 8) & 255);
        bufferedOutputStream.write((i6 >> 16) & 255);
        bufferedOutputStream.write((i6 >> 24) & 255);
    }

    public static void j(BufferedOutputStream bufferedOutputStream, long j6) {
        bufferedOutputStream.write((byte) j6);
        bufferedOutputStream.write((byte) (j6 >>> 8));
        bufferedOutputStream.write((byte) (j6 >>> 16));
        bufferedOutputStream.write((byte) (j6 >>> 24));
        bufferedOutputStream.write((byte) (j6 >>> 32));
        bufferedOutputStream.write((byte) (j6 >>> 40));
        bufferedOutputStream.write((byte) (j6 >>> 48));
        bufferedOutputStream.write((byte) (j6 >>> 56));
    }

    public static void k(BufferedOutputStream bufferedOutputStream, String str) {
        byte[] bytes = str.getBytes("UTF-8");
        int length = bytes.length;
        j(bufferedOutputStream, length);
        bufferedOutputStream.write(bytes, 0, length);
    }

    public static byte[] l(Q3 q32, long j6) {
        long j7 = q32.f9821l - q32.f9822m;
        if (j6 >= 0 && j6 <= j7) {
            int i6 = (int) j6;
            if (i6 == j6) {
                byte[] bArr = new byte[i6];
                new DataInputStream(q32).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j6 + ", maxLength=" + j7);
    }

    public static int m(Q3 q32) {
        int read = q32.read();
        if (read != -1) {
            return read;
        }
        throw new EOFException();
    }

    public static final String o(String str) {
        int length = str.length() / 2;
        return String.valueOf(String.valueOf(str.substring(0, length).hashCode())).concat(String.valueOf(String.valueOf(str.substring(length).hashCode())));
    }

    public synchronized C1421x3 a(String str) {
        P3 p32 = (P3) ((LinkedHashMap) this.f2524b).get(str);
        if (p32 == null) {
            return null;
        }
        File f6 = f(str);
        try {
            Q3 q32 = new Q3(new BufferedInputStream(new FileInputStream(f6)), f6.length());
            try {
                P3 a6 = P3.a(q32);
                if (!TextUtils.equals(str, a6.f9689b)) {
                    N3.b("%s: key=%s, found=%s", f6.getAbsolutePath(), str, a6.f9689b);
                    P3 p33 = (P3) ((LinkedHashMap) this.f2524b).remove(str);
                    if (p33 != null) {
                        this.f2523a -= p33.f9688a;
                    }
                    return null;
                }
                byte[] l2 = l(q32, q32.f9821l - q32.f9822m);
                C1421x3 c1421x3 = new C1421x3();
                c1421x3.f15266a = l2;
                c1421x3.f15267b = p32.f9690c;
                c1421x3.f15268c = p32.f9691d;
                c1421x3.f15269d = p32.e;
                c1421x3.e = p32.f9692f;
                c1421x3.f15270f = p32.g;
                List<B3> list = p32.f9693h;
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                for (B3 b32 : list) {
                    treeMap.put(b32.f7288a, b32.f7289b);
                }
                c1421x3.g = treeMap;
                c1421x3.f15271h = Collections.unmodifiableList(p32.f9693h);
                return c1421x3;
            } finally {
                q32.close();
            }
        } catch (IOException e) {
            N3.b("%s: %s", f6.getAbsolutePath(), e.toString());
            h(str);
            return null;
        }
    }

    public synchronized void b() {
        long length;
        Q3 q32;
        synchronized (this) {
            File b2 = ((R3) this.f2525c).b();
            if (!b2.exists()) {
                if (!b2.mkdirs()) {
                    N3.b("Unable to create cache dir %s", b2.getAbsolutePath());
                }
            } else {
                File[] listFiles = b2.listFiles();
                if (listFiles != null) {
                    for (File file : listFiles) {
                        try {
                            length = file.length();
                            q32 = new Q3(new BufferedInputStream(new FileInputStream(file)), length);
                        } catch (IOException unused) {
                            file.delete();
                        }
                        try {
                            P3 a6 = P3.a(q32);
                            a6.f9688a = length;
                            n(a6.f9689b, a6);
                            q32.close();
                        } catch (Throwable th) {
                            q32.close();
                            throw th;
                            break;
                        }
                    }
                }
            }
        }
    }

    public synchronized void c(String str, C1421x3 c1421x3) {
        float f6;
        try {
            long j6 = this.f2523a;
            int length = c1421x3.f15266a.length;
            long j7 = j6 + length;
            int i6 = this.f2526d;
            if (j7 <= i6 || length <= i6 * 0.9f) {
                File f7 = f(str);
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(f7));
                    P3 p32 = new P3(str, c1421x3);
                    try {
                        i(bufferedOutputStream, 538247942);
                        k(bufferedOutputStream, str);
                        String str2 = p32.f9690c;
                        if (str2 == null) {
                            str2 = "";
                        }
                        k(bufferedOutputStream, str2);
                        j(bufferedOutputStream, p32.f9691d);
                        j(bufferedOutputStream, p32.e);
                        j(bufferedOutputStream, p32.f9692f);
                        j(bufferedOutputStream, p32.g);
                        List<B3> list = p32.f9693h;
                        if (list != null) {
                            i(bufferedOutputStream, list.size());
                            for (B3 b32 : list) {
                                k(bufferedOutputStream, b32.f7288a);
                                k(bufferedOutputStream, b32.f7289b);
                            }
                        } else {
                            i(bufferedOutputStream, 0);
                        }
                        bufferedOutputStream.flush();
                        bufferedOutputStream.write(c1421x3.f15266a);
                        bufferedOutputStream.close();
                        p32.f9688a = f7.length();
                        n(str, p32);
                        if (this.f2523a >= this.f2526d) {
                            if (N3.f9418a) {
                                N3.a("Pruning old cache entries.", new Object[0]);
                            }
                            long j8 = this.f2523a;
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            Iterator it = ((LinkedHashMap) this.f2524b).entrySet().iterator();
                            int i7 = 0;
                            while (it.hasNext()) {
                                P3 p33 = (P3) ((Map.Entry) it.next()).getValue();
                                if (f(p33.f9689b).delete()) {
                                    f6 = 0.9f;
                                    this.f2523a -= p33.f9688a;
                                } else {
                                    f6 = 0.9f;
                                    String str3 = p33.f9689b;
                                    N3.b("Could not delete cache entry for key=%s, filename=%s", str3, o(str3));
                                }
                                it.remove();
                                i7++;
                                if (((float) this.f2523a) < this.f2526d * f6) {
                                    break;
                                }
                            }
                            if (N3.f9418a) {
                                N3.a("pruned %d files, %d bytes, %d ms", Integer.valueOf(i7), Long.valueOf(this.f2523a - j8), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
                            }
                        }
                    } catch (IOException e) {
                        N3.b("%s", e.toString());
                        bufferedOutputStream.close();
                        N3.b("Failed to write header for %s", f7.getAbsolutePath());
                        throw new IOException();
                    }
                } catch (IOException unused) {
                    if (!f7.delete()) {
                        N3.b("Could not clean up file %s", f7.getAbsolutePath());
                    }
                    if (!((R3) this.f2525c).b().exists()) {
                        N3.b("Re-initializing cache after external clearing.", new Object[0]);
                        ((LinkedHashMap) this.f2524b).clear();
                        this.f2523a = 0L;
                        b();
                    }
                }
            }
        } finally {
        }
    }

    public File f(String str) {
        return new File(((R3) this.f2525c).b(), o(str));
    }

    public synchronized void h(String str) {
        boolean delete = f(str).delete();
        P3 p32 = (P3) ((LinkedHashMap) this.f2524b).remove(str);
        if (p32 != null) {
            this.f2523a -= p32.f9688a;
        }
        if (!delete) {
            N3.b("Could not delete cache entry for key=%s, filename=%s", str, o(str));
        }
    }

    public void n(String str, P3 p32) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f2524b;
        if (!linkedHashMap.containsKey(str)) {
            this.f2523a += p32.f9688a;
        } else {
            this.f2523a = (p32.f9688a - ((P3) linkedHashMap.get(str)).f9688a) + this.f2523a;
        }
        linkedHashMap.put(str, p32);
    }

    public h(C1049oj c1049oj) {
        this.f2524b = new LinkedHashMap(16, 0.75f, true);
        this.f2523a = 0L;
        this.f2525c = c1049oj;
        this.f2526d = 5242880;
    }

    public h(File file) {
        this.f2524b = new LinkedHashMap(16, 0.75f, true);
        this.f2523a = 0L;
        this.f2525c = new O4(7, file);
        this.f2526d = 20971520;
    }

    public h(String str, String str2, long j6, int i6) {
        this.f2524b = str;
        this.f2525c = str2;
        this.f2523a = j6;
        this.f2526d = i6;
    }
}
