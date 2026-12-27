package y0;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: y0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2248a {
    public static final HashMap e = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f25111a;

    /* renamed from: b, reason: collision with root package name */
    public final File f25112b;

    /* renamed from: c, reason: collision with root package name */
    public final Lock f25113c;

    /* renamed from: d, reason: collision with root package name */
    public FileChannel f25114d;

    public C2248a(String str, File file, boolean z5) {
        File file2;
        Lock lock;
        this.f25111a = z5;
        if (file != null) {
            file2 = new File(file, str.concat(".lck"));
        } else {
            file2 = null;
        }
        this.f25112b = file2;
        HashMap hashMap = e;
        synchronized (hashMap) {
            try {
                Object obj = hashMap.get(str);
                if (obj == null) {
                    obj = new ReentrantLock();
                    hashMap.put(str, obj);
                }
                lock = (Lock) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f25113c = lock;
    }

    public final void a(boolean z5) {
        this.f25113c.lock();
        if (z5) {
            File file = this.f25112b;
            try {
                if (file != null) {
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FileChannel channel = new FileOutputStream(file).getChannel();
                    channel.lock();
                    this.f25114d = channel;
                    return;
                }
                throw new IOException("No lock directory was provided.");
            } catch (IOException unused) {
                this.f25114d = null;
            }
        }
    }

    public final void b() {
        try {
            FileChannel fileChannel = this.f25114d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f25113c.unlock();
    }
}
