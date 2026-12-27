package g0;

import android.content.SharedPreferences;
import androidx.multidex.MultiDexApplication;
import com.google.android.gms.internal.ads.C0584e;
import com.google.android.gms.internal.ads.Up;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* renamed from: g0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1747d implements Closeable, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final File f21422k;

    /* renamed from: l, reason: collision with root package name */
    public final long f21423l;

    /* renamed from: m, reason: collision with root package name */
    public final File f21424m;

    /* renamed from: n, reason: collision with root package name */
    public final RandomAccessFile f21425n;

    /* renamed from: o, reason: collision with root package name */
    public final FileChannel f21426o;

    /* renamed from: p, reason: collision with root package name */
    public final FileLock f21427p;

    public C1747d(File file, File file2) {
        file.getPath();
        file2.getPath();
        this.f21422k = file;
        this.f21424m = file2;
        this.f21423l = c(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f21425n = randomAccessFile;
        try {
            try {
                FileChannel channel = randomAccessFile.getChannel();
                this.f21426o = channel;
                try {
                    file3.getPath();
                    this.f21427p = channel.lock();
                    file3.getPath();
                } catch (IOException e) {
                    e = e;
                    try {
                        this.f21426o.close();
                    } catch (IOException unused) {
                    }
                    throw e;
                } catch (Error e4) {
                    e = e4;
                    this.f21426o.close();
                    throw e;
                } catch (RuntimeException e6) {
                    e = e6;
                    this.f21426o.close();
                    throw e;
                }
            } catch (IOException e7) {
                e = e7;
                try {
                    this.f21425n.close();
                } catch (IOException unused2) {
                }
                throw e;
            }
        } catch (Error e8) {
            e = e8;
            this.f21425n.close();
            throw e;
        } catch (RuntimeException e9) {
            e = e9;
            this.f21425n.close();
            throw e;
        }
    }

    public static void a(ZipFile zipFile, ZipEntry zipEntry, C1746c c1746c, String str) {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile("tmp-" + str, ".zip", c1746c.getParentFile());
        createTempFile.getPath();
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(createTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                for (int read = inputStream.read(bArr); read != -1; read = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, read);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (createTempFile.setReadOnly()) {
                    c1746c.getPath();
                    if (createTempFile.renameTo(c1746c)) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                        }
                        createTempFile.delete();
                        return;
                    }
                    throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + c1746c.getAbsolutePath() + "\"");
                }
                throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + c1746c.getAbsolutePath() + "\")");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
            createTempFile.delete();
            throw th2;
        }
    }

    public static long c(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            C0584e p5 = com.bumptech.glide.d.p(randomAccessFile);
            CRC32 crc32 = new CRC32();
            long j6 = p5.f11930b;
            randomAccessFile.seek(p5.f11929a);
            byte[] bArr = new byte[16384];
            int read = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j6));
            while (read != -1) {
                crc32.update(bArr, 0, read);
                j6 -= read;
                if (j6 == 0) {
                    break;
                }
                read = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j6));
            }
            long value = crc32.getValue();
            randomAccessFile.close();
            if (value == -1) {
                return value - 1;
            }
            return value;
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    public static void p(MultiDexApplication multiDexApplication, long j6, long j7, ArrayList arrayList) {
        SharedPreferences.Editor edit = multiDexApplication.getSharedPreferences("multidex.version", 4).edit();
        edit.putLong("timestamp", j6);
        edit.putLong("crc", j7);
        edit.putInt("dex.number", arrayList.size() + 1);
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 2;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            C1746c c1746c = (C1746c) obj;
            edit.putLong(Up.j(i7, "dex.crc."), c1746c.f21421k);
            edit.putLong("dex.time." + i7, c1746c.lastModified());
            i7++;
        }
        edit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f21427p.release();
        this.f21426o.close();
        this.f21425n.close();
    }

    public final ArrayList g(MultiDexApplication multiDexApplication, boolean z5) {
        ArrayList arrayList;
        File file = this.f21422k;
        file.getPath();
        if (this.f21427p.isValid()) {
            if (!z5) {
                SharedPreferences sharedPreferences = multiDexApplication.getSharedPreferences("multidex.version", 4);
                long j6 = sharedPreferences.getLong("timestamp", -1L);
                long lastModified = file.lastModified();
                if (lastModified == -1) {
                    lastModified--;
                }
                if (j6 == lastModified && sharedPreferences.getLong("crc", -1L) == this.f21423l) {
                    try {
                        arrayList = j(multiDexApplication);
                    } catch (IOException unused) {
                        ArrayList l2 = l();
                        long lastModified2 = file.lastModified();
                        if (lastModified2 == -1) {
                            lastModified2--;
                        }
                        p(multiDexApplication, lastModified2, this.f21423l, l2);
                        arrayList = l2;
                    }
                    arrayList.size();
                    return arrayList;
                }
            }
            ArrayList l5 = l();
            long lastModified3 = file.lastModified();
            if (lastModified3 == -1) {
                lastModified3--;
            }
            p(multiDexApplication, lastModified3, this.f21423l, l5);
            arrayList = l5;
            arrayList.size();
            return arrayList;
        }
        throw new IllegalStateException("MultiDexExtractor was closed");
    }

    public final ArrayList j(MultiDexApplication multiDexApplication) {
        String str = this.f21422k.getName() + ".classes";
        SharedPreferences sharedPreferences = multiDexApplication.getSharedPreferences("multidex.version", 4);
        int i6 = sharedPreferences.getInt("dex.number", 1);
        ArrayList arrayList = new ArrayList(i6 - 1);
        for (int i7 = 2; i7 <= i6; i7++) {
            C1746c c1746c = new C1746c(this.f21424m, str + i7 + ".zip");
            if (c1746c.isFile()) {
                c1746c.f21421k = c(c1746c);
                long j6 = sharedPreferences.getLong("dex.crc." + i7, -1L);
                long j7 = sharedPreferences.getLong("dex.time." + i7, -1L);
                long lastModified = c1746c.lastModified();
                if (j7 == lastModified && j6 == c1746c.f21421k) {
                    arrayList.add(c1746c);
                } else {
                    throw new IOException("Invalid extracted dex: " + c1746c + " (key \"\"), expected modification time: " + j7 + ", modification time: " + lastModified + ", expected crc: " + j6 + ", file crc: " + c1746c.f21421k);
                }
            } else {
                throw new IOException("Missing extracted secondary dex file '" + c1746c.getPath() + "'");
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.FileFilter, java.lang.Object] */
    public final ArrayList l() {
        StringBuilder sb = new StringBuilder();
        File file = this.f21422k;
        sb.append(file.getName());
        sb.append(".classes");
        String sb2 = sb.toString();
        ?? obj = new Object();
        File file2 = this.f21424m;
        File[] listFiles = file2.listFiles((FileFilter) obj);
        if (listFiles == null) {
            file2.getPath();
        } else {
            for (File file3 : listFiles) {
                file3.getPath();
                file3.length();
                if (!file3.delete()) {
                    file3.getPath();
                } else {
                    file3.getPath();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(file);
        try {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("classes");
            int i6 = 2;
            sb3.append(2);
            sb3.append(".dex");
            ZipEntry entry = zipFile.getEntry(sb3.toString());
            while (entry != null) {
                C1746c c1746c = new C1746c(file2, sb2 + i6 + ".zip");
                arrayList.add(c1746c);
                c1746c.toString();
                int i7 = 0;
                boolean z5 = false;
                while (i7 < 3 && !z5) {
                    i7++;
                    a(zipFile, entry, c1746c, sb2);
                    try {
                        c1746c.f21421k = c(c1746c);
                        z5 = true;
                    } catch (IOException unused) {
                        c1746c.getAbsolutePath();
                        z5 = false;
                    }
                    c1746c.getAbsolutePath();
                    c1746c.length();
                    if (!z5) {
                        c1746c.delete();
                        if (c1746c.exists()) {
                            c1746c.getPath();
                        }
                    }
                }
                if (z5) {
                    i6++;
                    entry = zipFile.getEntry("classes" + i6 + ".dex");
                } else {
                    throw new IOException("Could not create zip file " + c1746c.getAbsolutePath() + " for secondary dex (" + i6 + ")");
                }
            }
            try {
                zipFile.close();
            } catch (IOException unused2) {
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                zipFile.close();
            } catch (IOException unused3) {
            }
            throw th;
        }
    }
}
