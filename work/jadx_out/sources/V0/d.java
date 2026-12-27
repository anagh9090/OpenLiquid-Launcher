package V0;

import A1.n;
import android.os.Build;
import android.os.StrictMode;
import f5.h;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class d implements Closeable, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final File f3645k;

    /* renamed from: l, reason: collision with root package name */
    public final File f3646l;

    /* renamed from: m, reason: collision with root package name */
    public final File f3647m;

    /* renamed from: n, reason: collision with root package name */
    public final File f3648n;

    /* renamed from: p, reason: collision with root package name */
    public final long f3650p;

    /* renamed from: s, reason: collision with root package name */
    public BufferedWriter f3653s;

    /* renamed from: u, reason: collision with root package name */
    public int f3655u;

    /* renamed from: r, reason: collision with root package name */
    public long f3652r = 0;

    /* renamed from: t, reason: collision with root package name */
    public final LinkedHashMap f3654t = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: v, reason: collision with root package name */
    public long f3656v = 0;

    /* renamed from: w, reason: collision with root package name */
    public final ThreadPoolExecutor f3657w = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), (ThreadFactory) new Object());

    /* renamed from: x, reason: collision with root package name */
    public final n f3658x = new n(3, this);

    /* renamed from: o, reason: collision with root package name */
    public final int f3649o = 1;

    /* renamed from: q, reason: collision with root package name */
    public final int f3651q = 1;

    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, java.util.concurrent.ThreadFactory] */
    public d(File file, long j6) {
        this.f3645k = file;
        this.f3646l = new File(file, "journal");
        this.f3647m = new File(file, "journal.tmp");
        this.f3648n = new File(file, "journal.bkp");
        this.f3650p = j6;
    }

    public static void E(File file, File file2, boolean z5) {
        if (z5) {
            g(file2);
        }
        if (file.renameTo(file2)) {
        } else {
            throw new IOException();
        }
    }

    public static void a(d dVar, b bVar, boolean z5) {
        synchronized (dVar) {
            c cVar = (c) bVar.f3637l;
            if (cVar.f3644f == bVar) {
                if (z5 && !cVar.e) {
                    for (int i6 = 0; i6 < dVar.f3651q; i6++) {
                        if (((boolean[]) bVar.f3638m)[i6]) {
                            if (!cVar.f3643d[i6].exists()) {
                                bVar.c();
                                return;
                            }
                        } else {
                            bVar.c();
                            throw new IllegalStateException("Newly created entry didn't create value for index " + i6);
                        }
                    }
                }
                for (int i7 = 0; i7 < dVar.f3651q; i7++) {
                    File file = cVar.f3643d[i7];
                    if (z5) {
                        if (file.exists()) {
                            File file2 = cVar.f3642c[i7];
                            file.renameTo(file2);
                            long j6 = cVar.f3641b[i7];
                            long length = file2.length();
                            cVar.f3641b[i7] = length;
                            dVar.f3652r = (dVar.f3652r - j6) + length;
                        }
                    } else {
                        g(file);
                    }
                }
                dVar.f3655u++;
                cVar.f3644f = null;
                if (cVar.e | z5) {
                    cVar.e = true;
                    dVar.f3653s.append((CharSequence) "CLEAN");
                    dVar.f3653s.append(' ');
                    dVar.f3653s.append((CharSequence) cVar.f3640a);
                    dVar.f3653s.append((CharSequence) cVar.a());
                    dVar.f3653s.append('\n');
                    if (z5) {
                        dVar.f3656v++;
                    }
                } else {
                    dVar.f3654t.remove(cVar.f3640a);
                    dVar.f3653s.append((CharSequence) "REMOVE");
                    dVar.f3653s.append(' ');
                    dVar.f3653s.append((CharSequence) cVar.f3640a);
                    dVar.f3653s.append('\n');
                }
                l(dVar.f3653s);
                if (dVar.f3652r > dVar.f3650p || dVar.y()) {
                    dVar.f3657w.submit(dVar.f3658x);
                }
                return;
            }
            throw new IllegalStateException();
        }
    }

    public static void c(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy.Builder permitUnbufferedIo;
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        permitUnbufferedIo = new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo();
        StrictMode.setThreadPolicy(permitUnbufferedIo.build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void g(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void l(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy.Builder permitUnbufferedIo;
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        permitUnbufferedIo = new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo();
        StrictMode.setThreadPolicy(permitUnbufferedIo.build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static d z(File file, long j6) {
        if (j6 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    E(file2, file3, false);
                }
            }
            d dVar = new d(file, j6);
            if (dVar.f3646l.exists()) {
                try {
                    dVar.B();
                    dVar.A();
                    return dVar;
                } catch (IOException e) {
                    System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    dVar.close();
                    g.a(dVar.f3645k);
                }
            }
            file.mkdirs();
            d dVar2 = new d(file, j6);
            dVar2.D();
            return dVar2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final void A() {
        g(this.f3647m);
        Iterator it = this.f3654t.values().iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            b bVar = cVar.f3644f;
            int i6 = this.f3651q;
            int i7 = 0;
            if (bVar == null) {
                while (i7 < i6) {
                    this.f3652r += cVar.f3641b[i7];
                    i7++;
                }
            } else {
                cVar.f3644f = null;
                while (i7 < i6) {
                    g(cVar.f3642c[i7]);
                    g(cVar.f3643d[i7]);
                    i7++;
                }
                it.remove();
            }
        }
    }

    public final void B() {
        File file = this.f3646l;
        f fVar = new f(new FileInputStream(file), g.f3665a);
        try {
            String a6 = fVar.a();
            String a7 = fVar.a();
            String a8 = fVar.a();
            String a9 = fVar.a();
            String a10 = fVar.a();
            if ("libcore.io.DiskLruCache".equals(a6) && "1".equals(a7) && Integer.toString(this.f3649o).equals(a8) && Integer.toString(this.f3651q).equals(a9) && "".equals(a10)) {
                int i6 = 0;
                while (true) {
                    try {
                        C(fVar.a());
                        i6++;
                    } catch (EOFException unused) {
                        this.f3655u = i6 - this.f3654t.size();
                        if (fVar.f3664o == -1) {
                            D();
                        } else {
                            this.f3653s = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), g.f3665a));
                        }
                        try {
                            fVar.close();
                            return;
                        } catch (RuntimeException e) {
                            throw e;
                        } catch (Exception unused2) {
                            return;
                        }
                    }
                }
            } else {
                throw new IOException("unexpected journal header: [" + a6 + ", " + a7 + ", " + a9 + ", " + a10 + "]");
            }
        } catch (Throwable th) {
            try {
                fVar.close();
            } catch (RuntimeException e4) {
                throw e4;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final void C(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i6 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i6);
            LinkedHashMap linkedHashMap = this.f3654t;
            if (indexOf2 == -1) {
                substring = str.substring(i6);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    linkedHashMap.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i6, indexOf2);
            }
            c cVar = (c) linkedHashMap.get(substring);
            if (cVar == null) {
                cVar = new c(this, substring);
                linkedHashMap.put(substring, cVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                cVar.e = true;
                cVar.f3644f = null;
                if (split.length == cVar.g.f3651q) {
                    for (int i7 = 0; i7 < split.length; i7++) {
                        try {
                            cVar.f3641b[i7] = Long.parseLong(split[i7]);
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + Arrays.toString(split));
                        }
                    }
                    return;
                }
                throw new IOException("unexpected journal line: " + Arrays.toString(split));
            }
            if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                cVar.f3644f = new b(this, cVar);
                return;
            } else if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
                return;
            } else {
                throw new IOException("unexpected journal line: ".concat(str));
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    public final synchronized void D() {
        try {
            BufferedWriter bufferedWriter = this.f3653s;
            if (bufferedWriter != null) {
                c(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3647m), g.f3665a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f3649o));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f3651q));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (c cVar : this.f3654t.values()) {
                    if (cVar.f3644f != null) {
                        bufferedWriter2.write("DIRTY " + cVar.f3640a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + cVar.f3640a + cVar.a() + '\n');
                    }
                }
                c(bufferedWriter2);
                if (this.f3646l.exists()) {
                    E(this.f3646l, this.f3648n, true);
                }
                E(this.f3647m, this.f3646l, false);
                this.f3648n.delete();
                this.f3653s = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3646l, true), g.f3665a));
            } catch (Throwable th) {
                c(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void F() {
        while (this.f3652r > this.f3650p) {
            String str = (String) ((Map.Entry) this.f3654t.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.f3653s != null) {
                        c cVar = (c) this.f3654t.get(str);
                        if (cVar != null && cVar.f3644f == null) {
                            for (int i6 = 0; i6 < this.f3651q; i6++) {
                                File file = cVar.f3642c[i6];
                                if (file.exists() && !file.delete()) {
                                    throw new IOException("failed to delete " + file);
                                }
                                long j6 = this.f3652r;
                                long[] jArr = cVar.f3641b;
                                this.f3652r = j6 - jArr[i6];
                                jArr[i6] = 0;
                            }
                            this.f3655u++;
                            this.f3653s.append((CharSequence) "REMOVE");
                            this.f3653s.append(' ');
                            this.f3653s.append((CharSequence) str);
                            this.f3653s.append('\n');
                            this.f3654t.remove(str);
                            if (y()) {
                                this.f3657w.submit(this.f3658x);
                            }
                        }
                    } else {
                        throw new IllegalStateException("cache is closed");
                    }
                } finally {
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f3653s == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f3654t.values());
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                b bVar = ((c) obj).f3644f;
                if (bVar != null) {
                    bVar.c();
                }
            }
            F();
            c(this.f3653s);
            this.f3653s = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final b j(String str) {
        synchronized (this) {
            try {
                if (this.f3653s != null) {
                    c cVar = (c) this.f3654t.get(str);
                    if (cVar == null) {
                        cVar = new c(this, str);
                        this.f3654t.put(str, cVar);
                    } else if (cVar.f3644f != null) {
                        return null;
                    }
                    b bVar = new b(this, cVar);
                    cVar.f3644f = bVar;
                    this.f3653s.append((CharSequence) "DIRTY");
                    this.f3653s.append(' ');
                    this.f3653s.append((CharSequence) str);
                    this.f3653s.append('\n');
                    l(this.f3653s);
                    return bVar;
                }
                throw new IllegalStateException("cache is closed");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized h p(String str) {
        if (this.f3653s != null) {
            c cVar = (c) this.f3654t.get(str);
            if (cVar == null) {
                return null;
            }
            if (!cVar.e) {
                return null;
            }
            for (File file : cVar.f3642c) {
                if (!file.exists()) {
                    return null;
                }
            }
            this.f3655u++;
            this.f3653s.append((CharSequence) "READ");
            this.f3653s.append(' ');
            this.f3653s.append((CharSequence) str);
            this.f3653s.append('\n');
            if (y()) {
                this.f3657w.submit(this.f3658x);
            }
            return new h(18, cVar.f3642c);
        }
        throw new IllegalStateException("cache is closed");
    }

    public final boolean y() {
        int i6 = this.f3655u;
        if (i6 >= 2000 && i6 >= this.f3654t.size()) {
            return true;
        }
        return false;
    }
}
