package com.google.android.gms.internal.ads;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.qe, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1132qe extends AbstractC1088pe {

    /* renamed from: p, reason: collision with root package name */
    public static final Set f13836p = Collections.synchronizedSet(new HashSet());

    /* renamed from: q, reason: collision with root package name */
    public static final DecimalFormat f13837q = new DecimalFormat("#,###");

    /* renamed from: n, reason: collision with root package name */
    public File f13838n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f13839o;

    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final void j() {
        this.f13839o = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03cf  */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.lang.Object, com.google.android.gms.internal.ads.Ws] */
    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(String str) {
        int i6;
        String str2;
        String str3;
        FileOutputStream fileOutputStream;
        String str4;
        String str5;
        FileOutputStream fileOutputStream2;
        FileChannel fileChannel;
        ByteBuffer byteBuffer;
        com.google.android.gms.ads.internal.util.x xVar;
        int i7;
        int i8;
        boolean z5;
        if (this.f13838n == null) {
            l(str, null, "noCacheDir", null);
            return false;
        }
        do {
            File file = this.f13838n;
            if (file == null) {
                i6 = 0;
            } else {
                i6 = 0;
                for (File file2 : file.listFiles()) {
                    if (!file2.getName().endsWith(".done")) {
                        i6++;
                    }
                }
            }
            C1161r7 c1161r7 = AbstractC1293u7.f14640o;
            B1.r rVar = B1.r.f441d;
            if (i6 > ((Integer) rVar.f444c.a(c1161r7)).intValue()) {
                File file3 = this.f13838n;
                if (file3 == null) {
                    break;
                }
                long j6 = Long.MAX_VALUE;
                File file4 = null;
                for (File file5 : file3.listFiles()) {
                    if (!file5.getName().endsWith(".done")) {
                        long lastModified = file5.lastModified();
                        if (lastModified < j6) {
                            file4 = file5;
                            j6 = lastModified;
                        }
                    }
                }
                if (file4 != null) {
                    z5 = file4.delete();
                    File t5 = t(file4);
                    if (t5.isFile()) {
                        z5 &= t5.delete();
                    }
                } else {
                    z5 = false;
                }
            } else {
                String a6 = E1.f.a(str, "MD5");
                File file6 = this.f13838n;
                int i9 = Us.f10477a;
                File file7 = new File(new File(file6, a6).getPath());
                File t6 = t(file7);
                if (file7.isFile() && t6.isFile()) {
                    int length = (int) file7.length();
                    E1.k.d("Stream cache hit at ".concat(String.valueOf(str)));
                    E1.f.f1061b.post(new RunnableC1000ne(this, str, file7.getAbsolutePath(), length));
                    return true;
                }
                String valueOf = String.valueOf(this.f13838n.getAbsolutePath());
                String valueOf2 = String.valueOf(str);
                Set set = f13836p;
                String concat = valueOf.concat(valueOf2);
                synchronized (set) {
                    try {
                        if (set.contains(concat)) {
                            E1.k.h("Stream cache already in progress at " + str);
                            l(str, file7.getAbsolutePath(), "inProgress", null);
                            return false;
                        }
                        set.add(concat);
                        String str6 = "error";
                        try {
                            C1189rs c1189rs = new C1189rs(1);
                            ?? obj = new Object();
                            obj.f10871k = c1189rs;
                            obj.f10872l = null;
                            HttpURLConnection a7 = obj.a(new C0974mw(str, 7));
                            int responseCode = a7.getResponseCode();
                            if (responseCode < 400) {
                                int contentLength = a7.getContentLength();
                                if (contentLength < 0) {
                                    E1.k.h("Stream cache aborted, missing content-length header at " + str);
                                    l(str, file7.getAbsolutePath(), "contentLengthMissing", null);
                                    set.remove(concat);
                                    return false;
                                }
                                String format = f13837q.format(contentLength);
                                int intValue = ((Integer) rVar.f444c.a(AbstractC1293u7.f14646p)).intValue();
                                if (contentLength > intValue) {
                                    E1.k.h("Content length " + format + " exceeds limit at " + str);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("File too big for full file cache. Size: ");
                                    sb.append(format);
                                    l(str, file7.getAbsolutePath(), "sizeExceeded", sb.toString());
                                    set.remove(concat);
                                    return false;
                                }
                                E1.k.d("Caching " + format + " bytes from " + str);
                                ReadableByteChannel newChannel = Channels.newChannel(a7.getInputStream());
                                FileOutputStream fileOutputStream3 = new FileOutputStream(file7);
                                try {
                                    FileChannel channel = fileOutputStream3.getChannel();
                                    ByteBuffer allocate = ByteBuffer.allocate(1048576);
                                    A1.r.f67A.f75j.getClass();
                                    long currentTimeMillis = System.currentTimeMillis();
                                    C1161r7 c1161r72 = AbstractC1293u7.f14664s;
                                    try {
                                        com.google.android.gms.ads.internal.util.x xVar2 = new com.google.android.gms.ads.internal.util.x(0, ((Long) rVar.f444c.a(c1161r72)).longValue());
                                        long longValue = ((Long) rVar.f444c.a(AbstractC1293u7.f14658r)).longValue();
                                        int i10 = 0;
                                        while (true) {
                                            int read = newChannel.read(allocate);
                                            if (read >= 0) {
                                                int i11 = i10 + read;
                                                try {
                                                    if (i11 <= intValue) {
                                                        allocate.flip();
                                                        do {
                                                        } while (channel.write(allocate) > 0);
                                                        allocate.clear();
                                                        if (System.currentTimeMillis() - currentTimeMillis <= 1000 * longValue) {
                                                            if (!this.f13839o) {
                                                                if (xVar2.i()) {
                                                                    String absolutePath = file7.getAbsolutePath();
                                                                    ByteBuffer byteBuffer2 = allocate;
                                                                    Xs xs = E1.f.f1061b;
                                                                    fileChannel = channel;
                                                                    xVar = xVar2;
                                                                    byteBuffer = byteBuffer2;
                                                                    fileOutputStream2 = fileOutputStream3;
                                                                    i7 = contentLength;
                                                                    i8 = i11;
                                                                    try {
                                                                        RunnableC0868ke runnableC0868ke = new RunnableC0868ke(this, str, absolutePath, i8, i7, 0);
                                                                        str5 = str;
                                                                        try {
                                                                            try {
                                                                                xs.post(runnableC0868ke);
                                                                            } catch (IOException e) {
                                                                                e = e;
                                                                                fileOutputStream = fileOutputStream2;
                                                                                str3 = null;
                                                                                str4 = str5;
                                                                                if (e instanceof RuntimeException) {
                                                                                    A1.r.f67A.g.i("VideoStreamFullFileCache.preload", e);
                                                                                }
                                                                                try {
                                                                                    fileOutputStream.close();
                                                                                } catch (IOException | NullPointerException unused) {
                                                                                }
                                                                                if (this.f13839o) {
                                                                                    E1.k.g("Preload aborted for URL \"" + str4 + "\"");
                                                                                } else {
                                                                                    E1.k.j(5);
                                                                                }
                                                                                if (file7.exists() && !file7.delete()) {
                                                                                    E1.k.h("Could not delete partial cache file at ".concat(String.valueOf(file7.getAbsolutePath())));
                                                                                }
                                                                                l(str4, file7.getAbsolutePath(), str6, str3);
                                                                                f13836p.remove(concat);
                                                                                return false;
                                                                            }
                                                                        } catch (RuntimeException e4) {
                                                                            e = e4;
                                                                            fileOutputStream = fileOutputStream2;
                                                                            str3 = null;
                                                                            str4 = str5;
                                                                            if (e instanceof RuntimeException) {
                                                                            }
                                                                            fileOutputStream.close();
                                                                            if (this.f13839o) {
                                                                            }
                                                                            if (file7.exists()) {
                                                                                E1.k.h("Could not delete partial cache file at ".concat(String.valueOf(file7.getAbsolutePath())));
                                                                            }
                                                                            l(str4, file7.getAbsolutePath(), str6, str3);
                                                                            f13836p.remove(concat);
                                                                            return false;
                                                                        }
                                                                    } catch (IOException e6) {
                                                                        e = e6;
                                                                        str5 = str;
                                                                        fileOutputStream = fileOutputStream2;
                                                                        str3 = null;
                                                                        str4 = str5;
                                                                        if (e instanceof RuntimeException) {
                                                                        }
                                                                        fileOutputStream.close();
                                                                        if (this.f13839o) {
                                                                        }
                                                                        if (file7.exists()) {
                                                                        }
                                                                        l(str4, file7.getAbsolutePath(), str6, str3);
                                                                        f13836p.remove(concat);
                                                                        return false;
                                                                    } catch (RuntimeException e7) {
                                                                        e = e7;
                                                                        str5 = str;
                                                                        fileOutputStream = fileOutputStream2;
                                                                        str3 = null;
                                                                        str4 = str5;
                                                                        if (e instanceof RuntimeException) {
                                                                        }
                                                                        fileOutputStream.close();
                                                                        if (this.f13839o) {
                                                                        }
                                                                        if (file7.exists()) {
                                                                        }
                                                                        l(str4, file7.getAbsolutePath(), str6, str3);
                                                                        f13836p.remove(concat);
                                                                        return false;
                                                                    }
                                                                } else {
                                                                    fileChannel = channel;
                                                                    fileOutputStream2 = fileOutputStream3;
                                                                    byteBuffer = allocate;
                                                                    xVar = xVar2;
                                                                    i7 = contentLength;
                                                                    i8 = i11;
                                                                }
                                                                i10 = i8;
                                                                contentLength = i7;
                                                                fileOutputStream3 = fileOutputStream2;
                                                                channel = fileChannel;
                                                                allocate = byteBuffer;
                                                                xVar2 = xVar;
                                                            } else {
                                                                throw new IOException("abort requested");
                                                            }
                                                        } else {
                                                            String str7 = "Timeout exceeded. Limit: " + Long.toString(longValue) + " sec";
                                                            throw new IOException("stream cache time limit exceeded");
                                                        }
                                                    } else {
                                                        String str8 = "File too big for full file cache. Size: " + Integer.toString(i11);
                                                        throw new IOException("stream cache file size limit exceeded");
                                                    }
                                                } catch (IOException | RuntimeException e8) {
                                                    e = e8;
                                                    str3 = c1161r72;
                                                    fileOutputStream = fileOutputStream2;
                                                    str4 = read;
                                                    if (e instanceof RuntimeException) {
                                                    }
                                                    fileOutputStream.close();
                                                    if (this.f13839o) {
                                                    }
                                                    if (file7.exists()) {
                                                    }
                                                    l(str4, file7.getAbsolutePath(), str6, str3);
                                                    f13836p.remove(concat);
                                                    return false;
                                                }
                                            } else {
                                                fileOutputStream3.close();
                                                if (E1.k.j(3)) {
                                                    E1.k.d("Preloaded " + f13837q.format(i10) + " bytes from " + str);
                                                }
                                                file7.setReadable(true, false);
                                                if (t6.isFile()) {
                                                    t6.setLastModified(System.currentTimeMillis());
                                                } else {
                                                    try {
                                                        t6.createNewFile();
                                                    } catch (IOException unused2) {
                                                    }
                                                }
                                                E1.f.f1061b.post(new RunnableC1000ne(this, str, file7.getAbsolutePath(), i10));
                                                f13836p.remove(concat);
                                                return true;
                                            }
                                        }
                                    } catch (IOException e9) {
                                        e = e9;
                                        str5 = str;
                                        fileOutputStream2 = fileOutputStream3;
                                        fileOutputStream = fileOutputStream2;
                                        str3 = null;
                                        str4 = str5;
                                        if (e instanceof RuntimeException) {
                                        }
                                        fileOutputStream.close();
                                        if (this.f13839o) {
                                        }
                                        if (file7.exists()) {
                                        }
                                        l(str4, file7.getAbsolutePath(), str6, str3);
                                        f13836p.remove(concat);
                                        return false;
                                    } catch (RuntimeException e10) {
                                        e = e10;
                                        str5 = str;
                                        fileOutputStream2 = fileOutputStream3;
                                        fileOutputStream = fileOutputStream2;
                                        str3 = null;
                                        str4 = str5;
                                        if (e instanceof RuntimeException) {
                                        }
                                        fileOutputStream.close();
                                        if (this.f13839o) {
                                        }
                                        if (file7.exists()) {
                                        }
                                        l(str4, file7.getAbsolutePath(), str6, str3);
                                        f13836p.remove(concat);
                                        return false;
                                    }
                                } catch (IOException | RuntimeException e11) {
                                    e = e11;
                                    str5 = str;
                                }
                            } else {
                                str2 = str;
                                try {
                                    str6 = "badUrl";
                                    str3 = "HTTP request failed. Code: " + Integer.toString(responseCode);
                                    try {
                                        throw new IOException("HTTP status code " + responseCode + " at " + str2);
                                    } catch (IOException e12) {
                                        e = e12;
                                        fileOutputStream = null;
                                        str4 = str2;
                                        if (e instanceof RuntimeException) {
                                        }
                                        fileOutputStream.close();
                                        if (this.f13839o) {
                                        }
                                        if (file7.exists()) {
                                        }
                                        l(str4, file7.getAbsolutePath(), str6, str3);
                                        f13836p.remove(concat);
                                        return false;
                                    } catch (RuntimeException e13) {
                                        e = e13;
                                        fileOutputStream = null;
                                        str4 = str2;
                                        if (e instanceof RuntimeException) {
                                        }
                                        fileOutputStream.close();
                                        if (this.f13839o) {
                                        }
                                        if (file7.exists()) {
                                        }
                                        l(str4, file7.getAbsolutePath(), str6, str3);
                                        f13836p.remove(concat);
                                        return false;
                                    }
                                } catch (IOException e14) {
                                    e = e14;
                                    str3 = null;
                                    fileOutputStream = null;
                                    str4 = str2;
                                    if (e instanceof RuntimeException) {
                                    }
                                    fileOutputStream.close();
                                    if (this.f13839o) {
                                    }
                                    if (file7.exists()) {
                                    }
                                    l(str4, file7.getAbsolutePath(), str6, str3);
                                    f13836p.remove(concat);
                                    return false;
                                } catch (RuntimeException e15) {
                                    e = e15;
                                    str3 = null;
                                    fileOutputStream = null;
                                    str4 = str2;
                                    if (e instanceof RuntimeException) {
                                    }
                                    fileOutputStream.close();
                                    if (this.f13839o) {
                                    }
                                    if (file7.exists()) {
                                    }
                                    l(str4, file7.getAbsolutePath(), str6, str3);
                                    f13836p.remove(concat);
                                    return false;
                                }
                            }
                        } catch (IOException e16) {
                            e = e16;
                            str2 = str;
                            str3 = null;
                            fileOutputStream = null;
                            str4 = str2;
                            if (e instanceof RuntimeException) {
                            }
                            fileOutputStream.close();
                            if (this.f13839o) {
                            }
                            if (file7.exists()) {
                            }
                            l(str4, file7.getAbsolutePath(), str6, str3);
                            f13836p.remove(concat);
                            return false;
                        } catch (RuntimeException e17) {
                            e = e17;
                            str2 = str;
                            str3 = null;
                            fileOutputStream = null;
                            str4 = str2;
                            if (e instanceof RuntimeException) {
                            }
                            fileOutputStream.close();
                            if (this.f13839o) {
                            }
                            if (file7.exists()) {
                            }
                            l(str4, file7.getAbsolutePath(), str6, str3);
                            f13836p.remove(concat);
                            return false;
                        }
                    } finally {
                    }
                }
            }
        } while (z5);
        E1.k.h("Unable to expire stream cache");
        l(str, null, "expireFailed", null);
        return false;
    }

    public final File t(File file) {
        File file2 = this.f13838n;
        String concat = String.valueOf(file.getName()).concat(".done");
        int i6 = Us.f10477a;
        return new File(new File(file2, concat).getPath());
    }
}
