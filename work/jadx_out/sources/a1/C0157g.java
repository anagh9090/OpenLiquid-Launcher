package a1;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import s1.m;

/* renamed from: a1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0157g implements InterfaceC0151a {

    /* renamed from: p, reason: collision with root package name */
    public static final Bitmap.Config f4588p = Bitmap.Config.ARGB_8888;

    /* renamed from: k, reason: collision with root package name */
    public final C0161k f4589k;

    /* renamed from: l, reason: collision with root package name */
    public final Set f4590l;

    /* renamed from: m, reason: collision with root package name */
    public final T1.j f4591m;

    /* renamed from: n, reason: collision with root package name */
    public final long f4592n;

    /* renamed from: o, reason: collision with root package name */
    public long f4593o;

    public C0157g(long j6) {
        Bitmap.Config config;
        C0161k c0161k = new C0161k();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i6 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i6 >= 26) {
            config = Bitmap.Config.HARDWARE;
            hashSet.remove(config);
        }
        Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f4592n = j6;
        this.f4589k = c0161k;
        this.f4590l = unmodifiableSet;
        this.f4591m = new T1.j(22);
    }

    @Override // a1.InterfaceC0151a
    public final Bitmap a(int i6, int i7, Bitmap.Config config) {
        Bitmap e = e(i6, i7, config);
        if (e == null) {
            if (config == null) {
                config = f4588p;
            }
            return Bitmap.createBitmap(i6, i7, config);
        }
        return e;
    }

    @Override // a1.InterfaceC0151a
    public final Bitmap b(int i6, int i7, Bitmap.Config config) {
        Bitmap e = e(i6, i7, config);
        if (e != null) {
            e.eraseColor(0);
            return e;
        }
        if (config == null) {
            config = f4588p;
        }
        return Bitmap.createBitmap(i6, i7, config);
    }

    @Override // a1.InterfaceC0151a
    public final synchronized void c(Bitmap bitmap) {
        try {
            if (bitmap != null) {
                if (!bitmap.isRecycled()) {
                    if (bitmap.isMutable()) {
                        this.f4589k.getClass();
                        if (m.c(bitmap) <= this.f4592n && this.f4590l.contains(bitmap.getConfig())) {
                            this.f4589k.getClass();
                            int c6 = m.c(bitmap);
                            this.f4589k.e(bitmap);
                            this.f4591m.getClass();
                            this.f4593o += c6;
                            if (Log.isLoggable("LruBitmapPool", 2)) {
                                this.f4589k.getClass();
                                C0161k.c(m.c(bitmap), bitmap.getConfig());
                            }
                            if (Log.isLoggable("LruBitmapPool", 2)) {
                                Objects.toString(this.f4589k);
                            }
                            g(this.f4592n);
                            return;
                        }
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        this.f4589k.getClass();
                        C0161k.c(m.c(bitmap), bitmap.getConfig());
                        bitmap.isMutable();
                        this.f4590l.contains(bitmap.getConfig());
                    }
                    bitmap.recycle();
                    return;
                }
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            throw new NullPointerException("Bitmap must not be null");
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // a1.InterfaceC0151a
    public final void d(int i6) {
        Log.isLoggable("LruBitmapPool", 3);
        if (i6 < 40 && (Build.VERSION.SDK_INT < 23 || i6 < 20)) {
            if (i6 < 20 && i6 != 15) {
                return;
            }
            g(this.f4592n / 2);
            return;
        }
        f();
    }

    public final synchronized Bitmap e(int i6, int i7, Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3;
        Bitmap b2;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                config2 = Bitmap.Config.HARDWARE;
                if (config == config2) {
                    throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
                }
            }
            C0161k c0161k = this.f4589k;
            if (config != null) {
                config3 = config;
            } else {
                config3 = f4588p;
            }
            b2 = c0161k.b(i6, i7, config3);
            if (b2 == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.f4589k.getClass();
                    C0161k.c(m.d(config) * i6 * i7, config);
                }
            } else {
                long j6 = this.f4593o;
                this.f4589k.getClass();
                this.f4593o = j6 - m.c(b2);
                this.f4591m.getClass();
                b2.setHasAlpha(true);
                b2.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f4589k.getClass();
                C0161k.c(m.d(config) * i6 * i7, config);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.f4589k);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b2;
    }

    @Override // a1.InterfaceC0151a
    public final void f() {
        Log.isLoggable("LruBitmapPool", 3);
        g(0L);
    }

    public final synchronized void g(long j6) {
        while (this.f4593o > j6) {
            C0161k c0161k = this.f4589k;
            Bitmap bitmap = (Bitmap) c0161k.f4602b.U();
            if (bitmap != null) {
                c0161k.a(Integer.valueOf(m.c(bitmap)), bitmap);
            }
            if (bitmap == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Objects.toString(this.f4589k);
                }
                this.f4593o = 0L;
                return;
            }
            this.f4591m.getClass();
            long j7 = this.f4593o;
            this.f4589k.getClass();
            this.f4593o = j7 - m.c(bitmap);
            if (Log.isLoggable("LruBitmapPool", 3)) {
                this.f4589k.getClass();
                C0161k.c(m.c(bitmap), bitmap.getConfig());
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Objects.toString(this.f4589k);
            }
            bitmap.recycle();
        }
    }
}
