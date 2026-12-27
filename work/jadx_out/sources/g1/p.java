package g1;

import a1.C0156f;
import a1.InterfaceC0151a;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.google.android.gms.internal.ads.Up;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: f, reason: collision with root package name */
    public static final X0.h f21462f = X0.h.a(X0.a.f4035m, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");
    public static final X0.h g = new X0.h("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, X0.h.e);

    /* renamed from: h, reason: collision with root package name */
    public static final X0.h f21463h;

    /* renamed from: i, reason: collision with root package name */
    public static final X0.h f21464i;

    /* renamed from: j, reason: collision with root package name */
    public static final Set f21465j;

    /* renamed from: k, reason: collision with root package name */
    public static final com.bumptech.glide.manager.d f21466k;

    /* renamed from: l, reason: collision with root package name */
    public static final ArrayDeque f21467l;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0151a f21468a;

    /* renamed from: b, reason: collision with root package name */
    public final DisplayMetrics f21469b;

    /* renamed from: c, reason: collision with root package name */
    public final C0156f f21470c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f21471d;
    public final v e = v.a();

    static {
        C1765n c1765n = C1765n.f21455b;
        Boolean bool = Boolean.FALSE;
        f21463h = X0.h.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f21464i = X0.h.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        f21465j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f21466k = new com.bumptech.glide.manager.d(10);
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        char[] cArr = s1.m.f23994a;
        f21467l = new ArrayDeque(0);
    }

    public p(ArrayList arrayList, DisplayMetrics displayMetrics, InterfaceC0151a interfaceC0151a, C0156f c0156f) {
        this.f21471d = arrayList;
        s1.f.c(displayMetrics, "Argument must not be null");
        this.f21469b = displayMetrics;
        s1.f.c(interfaceC0151a, "Argument must not be null");
        this.f21468a = interfaceC0151a;
        s1.f.c(c0156f, "Argument must not be null");
        this.f21470c = c0156f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        throw r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap c(g2.e eVar, BitmapFactory.Options options, o oVar, InterfaceC0151a interfaceC0151a) {
        if (!options.inJustDecodeBounds) {
            oVar.y();
            switch (eVar.f21496k) {
                case 24:
                    w wVar = (w) ((com.bumptech.glide.load.data.i) eVar.f21497l).f6831l;
                    synchronized (wVar) {
                        wVar.f21484m = wVar.f21482k.length;
                        break;
                    }
            }
        }
        int i6 = options.outWidth;
        int i7 = options.outHeight;
        String str = options.outMimeType;
        Lock lock = y.f21489b;
        lock.lock();
        try {
            try {
                Bitmap n2 = eVar.n(options);
                lock.unlock();
                return n2;
            } catch (IllegalArgumentException e) {
                StringBuilder r5 = Up.r("Exception decoding bitmap, outWidth: ", i6, ", outHeight: ", i7, ", outMimeType: ");
                r5.append(str);
                r5.append(", inBitmap: ");
                r5.append(d(options.inBitmap));
                IOException iOException = new IOException(r5.toString(), e);
                Log.isLoggable("Downsampler", 3);
                Bitmap bitmap = options.inBitmap;
                if (bitmap != null) {
                    try {
                        interfaceC0151a.c(bitmap);
                        options.inBitmap = null;
                        Bitmap c6 = c(eVar, options, oVar, interfaceC0151a);
                        y.f21489b.unlock();
                        return c6;
                    } catch (IOException unused) {
                        throw iOException;
                    }
                }
                throw iOException;
            }
        } catch (Throwable th) {
            y.f21489b.unlock();
            throw th;
        }
    }

    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static void e(BitmapFactory.Options options) {
        f(options);
        ArrayDeque arrayDeque = f21467l;
        synchronized (arrayDeque) {
            arrayDeque.offer(options);
        }
    }

    public static void f(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final C1755d a(g2.e eVar, int i6, int i7, X0.i iVar, o oVar) {
        BitmapFactory.Options options;
        BitmapFactory.Options options2;
        boolean z5;
        byte[] bArr = (byte[]) this.f21470c.d(65536, byte[].class);
        synchronized (p.class) {
            ArrayDeque arrayDeque = f21467l;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                f(options);
            }
            options2 = options;
        }
        options2.inTempStorage = bArr;
        X0.a aVar = (X0.a) iVar.c(f21462f);
        X0.j jVar = (X0.j) iVar.c(g);
        C1765n c1765n = (C1765n) iVar.c(C1765n.f21459h);
        boolean booleanValue = ((Boolean) iVar.c(f21463h)).booleanValue();
        X0.h hVar = f21464i;
        if (iVar.c(hVar) != null && ((Boolean) iVar.c(hVar)).booleanValue()) {
            z5 = true;
        } else {
            z5 = false;
        }
        try {
            return C1755d.b(this.f21468a, b(eVar, options2, c1765n, aVar, jVar, z5, i6, i7, booleanValue, oVar));
        } finally {
            e(options2);
            this.f21470c.h(bArr);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0032. Please report as an issue. */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x049d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0132 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x033f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0384 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap b(g2.e eVar, BitmapFactory.Options options, C1765n c1765n, X0.a aVar, X0.j jVar, boolean z5, int i6, int i7, boolean z6, o oVar) {
        boolean z7;
        int i8;
        char c6;
        boolean z8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z9;
        boolean z10;
        p pVar;
        boolean c7;
        boolean z11;
        Bitmap.Config config;
        int i14;
        int i15;
        boolean z12;
        float f6;
        int i16;
        Bitmap c8;
        Bitmap.Config config2;
        Bitmap bitmap;
        ColorSpace colorSpace;
        boolean z13;
        ColorSpace colorSpace2;
        ColorSpace colorSpace3;
        ColorSpace colorSpace4;
        boolean isWideGamut;
        Bitmap.Config config3;
        Bitmap.Config config4;
        Bitmap.Config config5;
        int i17;
        int i18;
        int min;
        int i19;
        int max;
        int floor;
        double floor2;
        int i20;
        double b2;
        double d6;
        int i21;
        w wVar;
        ColorSpace.Named unused;
        int i22 = 0;
        int i23 = s1.h.f23986a;
        SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        InterfaceC0151a interfaceC0151a = this.f21468a;
        c(eVar, options, oVar, interfaceC0151a);
        options.inJustDecodeBounds = false;
        int[] iArr = {options.outWidth, options.outHeight};
        int i24 = iArr[0];
        int i25 = iArr[1];
        if (i24 != -1 && i25 != -1) {
            z7 = z5;
        } else {
            z7 = false;
        }
        switch (eVar.f21496k) {
            case 23:
                ByteBuffer c9 = s1.b.c((ByteBuffer) eVar.f21497l);
                C0156f c0156f = (C0156f) eVar.f21499n;
                if (c9 != null) {
                    ArrayList arrayList = (ArrayList) eVar.f21498m;
                    int size = arrayList.size();
                    int i26 = 0;
                    while (i26 < size) {
                        try {
                            int b6 = ((X0.e) arrayList.get(i26)).b(c9, c0156f);
                            C0156f c0156f2 = c0156f;
                            if (b6 != -1) {
                                i8 = b6;
                                switch (i8) {
                                    case 3:
                                    case 4:
                                        c6 = 180;
                                        break;
                                    case 5:
                                    case 6:
                                        c6 = 'Z';
                                        break;
                                    case 7:
                                    case 8:
                                        c6 = 270;
                                        break;
                                    default:
                                        c6 = 0;
                                        break;
                                }
                                switch (i8) {
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                        z8 = true;
                                        break;
                                    default:
                                        z8 = false;
                                        break;
                                }
                                i9 = i6;
                                if (i9 == Integer.MIN_VALUE) {
                                    if (c6 != 'Z' && c6 != 270) {
                                        i10 = i8;
                                        i9 = i24;
                                    } else {
                                        i10 = i8;
                                        i9 = i25;
                                    }
                                } else {
                                    i10 = i8;
                                }
                                i11 = i7;
                                if (i11 == Integer.MIN_VALUE) {
                                    if (c6 != 'Z' && c6 != 270) {
                                        i11 = i25;
                                    } else {
                                        i11 = i24;
                                    }
                                }
                                ImageHeaderParser$ImageType x2 = eVar.x();
                                if (i24 > 0 || i25 <= 0) {
                                    i12 = i25;
                                    i13 = i24;
                                    z9 = z7;
                                    z10 = z8;
                                    if (Log.isLoggable("Downsampler", 3)) {
                                        Objects.toString(x2);
                                    }
                                    pVar = this;
                                } else {
                                    if (c6 != 'Z' && c6 != 270) {
                                        i18 = i25;
                                        i17 = i24;
                                    } else {
                                        i17 = i25;
                                        i18 = i24;
                                    }
                                    z9 = z7;
                                    float b7 = c1765n.b(i17, i18, i9, i11);
                                    if (b7 > 0.0f) {
                                        z10 = z8;
                                        int a6 = c1765n.a(i17, i18, i9, i11);
                                        if (a6 != 0) {
                                            float f7 = i17;
                                            float f8 = i18;
                                            int i27 = i17 / ((int) ((b7 * f7) + 0.5d));
                                            int i28 = i18 / ((int) ((b7 * f8) + 0.5d));
                                            if (a6 == 1) {
                                                min = Math.max(i27, i28);
                                            } else {
                                                min = Math.min(i27, i28);
                                            }
                                            int i29 = Build.VERSION.SDK_INT;
                                            if (i29 <= 23) {
                                                i19 = min;
                                                if (f21465j.contains(options.outMimeType)) {
                                                    max = 1;
                                                    options.inSampleSize = max;
                                                    if (x2 != ImageHeaderParser$ImageType.JPEG) {
                                                        float min2 = Math.min(max, 8);
                                                        floor = (int) Math.ceil(f7 / min2);
                                                        i20 = (int) Math.ceil(f8 / min2);
                                                        int i30 = max / 8;
                                                        if (i30 > 0) {
                                                            floor /= i30;
                                                            i20 /= i30;
                                                        }
                                                    } else {
                                                        if (x2 != ImageHeaderParser$ImageType.PNG && x2 != ImageHeaderParser$ImageType.PNG_A) {
                                                            if (x2.isWebp()) {
                                                                if (i29 >= 24) {
                                                                    float f9 = max;
                                                                    floor = Math.round(f7 / f9);
                                                                    i20 = Math.round(f8 / f9);
                                                                } else {
                                                                    float f10 = max;
                                                                    floor = (int) Math.floor(f7 / f10);
                                                                    floor2 = Math.floor(f8 / f10);
                                                                }
                                                            } else if (i17 % max == 0 && i18 % max == 0) {
                                                                floor = i17 / max;
                                                                i20 = i18 / max;
                                                            } else {
                                                                options.inJustDecodeBounds = true;
                                                                c(eVar, options, oVar, interfaceC0151a);
                                                                options.inJustDecodeBounds = false;
                                                                int[] iArr2 = {options.outWidth, options.outHeight};
                                                                floor = iArr2[0];
                                                                i20 = iArr2[1];
                                                            }
                                                        } else {
                                                            float f11 = max;
                                                            floor = (int) Math.floor(f7 / f11);
                                                            floor2 = Math.floor(f8 / f11);
                                                        }
                                                        i20 = (int) floor2;
                                                    }
                                                    b2 = c1765n.b(floor, i20, i9, i11);
                                                    if (b2 > 1.0d) {
                                                        d6 = b2;
                                                    } else {
                                                        d6 = 1.0d / b2;
                                                    }
                                                    options.inTargetDensity = (int) (((b2 / (r13 / r9)) * ((int) ((((int) Math.round(d6 * 2.147483647E9d)) * b2) + 0.5d))) + 0.5d);
                                                    if (b2 > 1.0d) {
                                                        b2 = 1.0d / b2;
                                                    }
                                                    int round = (int) Math.round(b2 * 2.147483647E9d);
                                                    options.inDensity = round;
                                                    i21 = options.inTargetDensity;
                                                    if (i21 <= 0 && round > 0 && i21 != round) {
                                                        options.inScaled = true;
                                                    } else {
                                                        options.inTargetDensity = 0;
                                                        options.inDensity = 0;
                                                    }
                                                    Log.isLoggable("Downsampler", 2);
                                                    pVar = this;
                                                    i13 = i24;
                                                    i12 = i25;
                                                }
                                            } else {
                                                i19 = min;
                                            }
                                            max = Math.max(1, Integer.highestOneBit(i19));
                                            if (a6 == 1 && max < 1.0f / b7) {
                                                max <<= 1;
                                            }
                                            options.inSampleSize = max;
                                            if (x2 != ImageHeaderParser$ImageType.JPEG) {
                                            }
                                            b2 = c1765n.b(floor, i20, i9, i11);
                                            if (b2 > 1.0d) {
                                            }
                                            options.inTargetDensity = (int) (((b2 / (r13 / r9)) * ((int) ((((int) Math.round(d6 * 2.147483647E9d)) * b2) + 0.5d))) + 0.5d);
                                            if (b2 > 1.0d) {
                                            }
                                            int round2 = (int) Math.round(b2 * 2.147483647E9d);
                                            options.inDensity = round2;
                                            i21 = options.inTargetDensity;
                                            if (i21 <= 0) {
                                            }
                                            options.inTargetDensity = 0;
                                            options.inDensity = 0;
                                            Log.isLoggable("Downsampler", 2);
                                            pVar = this;
                                            i13 = i24;
                                            i12 = i25;
                                        } else {
                                            throw new IllegalArgumentException("Cannot round with null rounding");
                                        }
                                    } else {
                                        throw new IllegalArgumentException("Cannot scale with factor: " + b7 + " from: " + c1765n + ", source: [" + i24 + "x" + i25 + "], target: [" + i9 + "x" + i11 + "]");
                                    }
                                }
                                c7 = pVar.e.c(i9, i11, z9, z10);
                                if (c7) {
                                    config5 = Bitmap.Config.HARDWARE;
                                    options.inPreferredConfig = config5;
                                    options.inMutable = false;
                                }
                                if (!c7) {
                                    if (aVar != X0.a.f4033k) {
                                        try {
                                            z11 = eVar.x().hasAlpha();
                                        } catch (IOException unused2) {
                                            if (Log.isLoggable("Downsampler", 3)) {
                                                Objects.toString(aVar);
                                            }
                                            z11 = false;
                                        }
                                        if (z11) {
                                            config = Bitmap.Config.ARGB_8888;
                                        } else {
                                            config = Bitmap.Config.RGB_565;
                                        }
                                        options.inPreferredConfig = config;
                                        if (config == Bitmap.Config.RGB_565) {
                                            options.inDither = true;
                                        }
                                    } else {
                                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                    }
                                    i14 = Build.VERSION.SDK_INT;
                                    if (i13 >= 0 || i12 < 0 || !z6) {
                                        i15 = options.inTargetDensity;
                                        if (i15 <= 0 && (i16 = options.inDensity) > 0 && i15 != i16) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        if (!z12) {
                                            f6 = i15 / options.inDensity;
                                        } else {
                                            f6 = 1.0f;
                                        }
                                        float f12 = options.inSampleSize;
                                        int ceil = (int) Math.ceil(i13 / f12);
                                        int ceil2 = (int) Math.ceil(i12 / f12);
                                        i9 = Math.round(ceil * f6);
                                        i11 = Math.round(ceil2 * f6);
                                        Log.isLoggable("Downsampler", 2);
                                    }
                                    if (i9 > 0 && i11 > 0) {
                                        if (i14 < 26) {
                                            Bitmap.Config config6 = options.inPreferredConfig;
                                            config4 = Bitmap.Config.HARDWARE;
                                            if (config6 != config4) {
                                                config3 = options.outConfig;
                                            }
                                        } else {
                                            config3 = null;
                                        }
                                        if (config3 == null) {
                                            config3 = options.inPreferredConfig;
                                        }
                                        options.inBitmap = interfaceC0151a.a(i9, i11, config3);
                                    }
                                    if (jVar != null) {
                                        if (i14 >= 28) {
                                            if (jVar == X0.j.f4044k) {
                                                colorSpace3 = options.outColorSpace;
                                                if (colorSpace3 != null) {
                                                    colorSpace4 = options.outColorSpace;
                                                    isWideGamut = colorSpace4.isWideGamut();
                                                    if (isWideGamut) {
                                                        z13 = true;
                                                        colorSpace2 = ColorSpace.get(!z13 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
                                                        options.inPreferredColorSpace = colorSpace2;
                                                    }
                                                }
                                            }
                                            z13 = false;
                                            colorSpace2 = ColorSpace.get(!z13 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
                                            options.inPreferredColorSpace = colorSpace2;
                                        } else if (i14 >= 26) {
                                            unused = ColorSpace.Named.SRGB;
                                            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                                            options.inPreferredColorSpace = colorSpace;
                                        }
                                    }
                                    c8 = c(eVar, options, oVar, interfaceC0151a);
                                    oVar.m(interfaceC0151a, c8);
                                    if (Log.isLoggable("Downsampler", 2)) {
                                        d(c8);
                                        d(options.inBitmap);
                                        Thread.currentThread().getName();
                                        SystemClock.elapsedRealtimeNanos();
                                    }
                                    if (c8 == null) {
                                        c8.setDensity(pVar.f21469b.densityDpi);
                                        switch (i10) {
                                            case 2:
                                            case 3:
                                            case 4:
                                            case 5:
                                            case 6:
                                            case 7:
                                            case 8:
                                                Matrix matrix = new Matrix();
                                                switch (i10) {
                                                    case 2:
                                                        matrix.setScale(-1.0f, 1.0f);
                                                        break;
                                                    case 3:
                                                        matrix.setRotate(180.0f);
                                                        break;
                                                    case 4:
                                                        matrix.setRotate(180.0f);
                                                        matrix.postScale(-1.0f, 1.0f);
                                                        break;
                                                    case 5:
                                                        matrix.setRotate(90.0f);
                                                        matrix.postScale(-1.0f, 1.0f);
                                                        break;
                                                    case 6:
                                                        matrix.setRotate(90.0f);
                                                        break;
                                                    case 7:
                                                        matrix.setRotate(-90.0f);
                                                        matrix.postScale(-1.0f, 1.0f);
                                                        break;
                                                    case 8:
                                                        matrix.setRotate(-90.0f);
                                                        break;
                                                }
                                                RectF rectF = new RectF(0.0f, 0.0f, c8.getWidth(), c8.getHeight());
                                                matrix.mapRect(rectF);
                                                int round3 = Math.round(rectF.width());
                                                int round4 = Math.round(rectF.height());
                                                if (c8.getConfig() != null) {
                                                    config2 = c8.getConfig();
                                                } else {
                                                    config2 = Bitmap.Config.ARGB_8888;
                                                }
                                                Bitmap b8 = interfaceC0151a.b(round3, round4, config2);
                                                matrix.postTranslate(-rectF.left, -rectF.top);
                                                b8.setHasAlpha(c8.hasAlpha());
                                                y.a(c8, b8, matrix);
                                                bitmap = b8;
                                                break;
                                            default:
                                                bitmap = c8;
                                                break;
                                        }
                                        if (!c8.equals(bitmap)) {
                                            interfaceC0151a.c(c8);
                                            return bitmap;
                                        }
                                        return bitmap;
                                    }
                                    return null;
                                }
                                i14 = Build.VERSION.SDK_INT;
                                if (i13 >= 0) {
                                }
                                i15 = options.inTargetDensity;
                                if (i15 <= 0) {
                                }
                                z12 = false;
                                if (!z12) {
                                }
                                float f122 = options.inSampleSize;
                                int ceil3 = (int) Math.ceil(i13 / f122);
                                int ceil22 = (int) Math.ceil(i12 / f122);
                                i9 = Math.round(ceil3 * f6);
                                i11 = Math.round(ceil22 * f6);
                                Log.isLoggable("Downsampler", 2);
                                if (i9 > 0) {
                                    if (i14 < 26) {
                                    }
                                    if (config3 == null) {
                                    }
                                    options.inBitmap = interfaceC0151a.a(i9, i11, config3);
                                }
                                if (jVar != null) {
                                }
                                c8 = c(eVar, options, oVar, interfaceC0151a);
                                oVar.m(interfaceC0151a, c8);
                                if (Log.isLoggable("Downsampler", 2)) {
                                }
                                if (c8 == null) {
                                }
                            } else {
                                i26++;
                                c0156f = c0156f2;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                i8 = -1;
                switch (i8) {
                }
                switch (i8) {
                }
                i9 = i6;
                if (i9 == Integer.MIN_VALUE) {
                }
                i11 = i7;
                if (i11 == Integer.MIN_VALUE) {
                }
                ImageHeaderParser$ImageType x22 = eVar.x();
                if (i24 > 0) {
                }
                i12 = i25;
                i13 = i24;
                z9 = z7;
                z10 = z8;
                if (Log.isLoggable("Downsampler", 3)) {
                }
                pVar = this;
                c7 = pVar.e.c(i9, i11, z9, z10);
                if (c7) {
                }
                if (!c7) {
                }
                i14 = Build.VERSION.SDK_INT;
                if (i13 >= 0) {
                }
                i15 = options.inTargetDensity;
                if (i15 <= 0) {
                }
                z12 = false;
                if (!z12) {
                }
                float f1222 = options.inSampleSize;
                int ceil32 = (int) Math.ceil(i13 / f1222);
                int ceil222 = (int) Math.ceil(i12 / f1222);
                i9 = Math.round(ceil32 * f6);
                i11 = Math.round(ceil222 * f6);
                Log.isLoggable("Downsampler", 2);
                if (i9 > 0) {
                }
                if (jVar != null) {
                }
                c8 = c(eVar, options, oVar, interfaceC0151a);
                oVar.m(interfaceC0151a, c8);
                if (Log.isLoggable("Downsampler", 2)) {
                }
                if (c8 == null) {
                }
                break;
            case 24:
                w wVar2 = (w) ((com.bumptech.glide.load.data.i) eVar.f21497l).f6831l;
                wVar2.reset();
                i8 = e2.e.u((ArrayList) eVar.f21499n, wVar2, (C0156f) eVar.f21498m);
                switch (i8) {
                }
                switch (i8) {
                }
                i9 = i6;
                if (i9 == Integer.MIN_VALUE) {
                }
                i11 = i7;
                if (i11 == Integer.MIN_VALUE) {
                }
                ImageHeaderParser$ImageType x222 = eVar.x();
                if (i24 > 0) {
                }
                i12 = i25;
                i13 = i24;
                z9 = z7;
                z10 = z8;
                if (Log.isLoggable("Downsampler", 3)) {
                }
                pVar = this;
                c7 = pVar.e.c(i9, i11, z9, z10);
                if (c7) {
                }
                if (!c7) {
                }
                i14 = Build.VERSION.SDK_INT;
                if (i13 >= 0) {
                }
                i15 = options.inTargetDensity;
                if (i15 <= 0) {
                }
                z12 = false;
                if (!z12) {
                }
                float f12222 = options.inSampleSize;
                int ceil322 = (int) Math.ceil(i13 / f12222);
                int ceil2222 = (int) Math.ceil(i12 / f12222);
                i9 = Math.round(ceil322 * f6);
                i11 = Math.round(ceil2222 * f6);
                Log.isLoggable("Downsampler", 2);
                if (i9 > 0) {
                }
                if (jVar != null) {
                }
                c8 = c(eVar, options, oVar, interfaceC0151a);
                oVar.m(interfaceC0151a, c8);
                if (Log.isLoggable("Downsampler", 2)) {
                }
                if (c8 == null) {
                }
                break;
            default:
                com.bumptech.glide.load.data.i iVar = (com.bumptech.glide.load.data.i) eVar.f21499n;
                C0156f c0156f3 = (C0156f) eVar.f21497l;
                ArrayList arrayList2 = (ArrayList) eVar.f21498m;
                int size2 = arrayList2.size();
                while (i22 < size2) {
                    X0.e eVar2 = (X0.e) arrayList2.get(i22);
                    ArrayList arrayList3 = arrayList2;
                    try {
                        int i31 = i22;
                        int i32 = size2;
                        wVar = new w(new FileInputStream(iVar.e().getFileDescriptor()), c0156f3);
                        try {
                            i8 = eVar2.d(wVar, c0156f3);
                            wVar.c();
                            iVar.e();
                            if (i8 == -1) {
                                i22 = i31 + 1;
                                arrayList2 = arrayList3;
                                size2 = i32;
                            } else {
                                switch (i8) {
                                }
                                switch (i8) {
                                }
                                i9 = i6;
                                if (i9 == Integer.MIN_VALUE) {
                                }
                                i11 = i7;
                                if (i11 == Integer.MIN_VALUE) {
                                }
                                ImageHeaderParser$ImageType x2222 = eVar.x();
                                if (i24 > 0) {
                                }
                                i12 = i25;
                                i13 = i24;
                                z9 = z7;
                                z10 = z8;
                                if (Log.isLoggable("Downsampler", 3)) {
                                }
                                pVar = this;
                                c7 = pVar.e.c(i9, i11, z9, z10);
                                if (c7) {
                                }
                                if (!c7) {
                                }
                                i14 = Build.VERSION.SDK_INT;
                                if (i13 >= 0) {
                                }
                                i15 = options.inTargetDensity;
                                if (i15 <= 0) {
                                }
                                z12 = false;
                                if (!z12) {
                                }
                                float f122222 = options.inSampleSize;
                                int ceil3222 = (int) Math.ceil(i13 / f122222);
                                int ceil22222 = (int) Math.ceil(i12 / f122222);
                                i9 = Math.round(ceil3222 * f6);
                                i11 = Math.round(ceil22222 * f6);
                                Log.isLoggable("Downsampler", 2);
                                if (i9 > 0) {
                                }
                                if (jVar != null) {
                                }
                                c8 = c(eVar, options, oVar, interfaceC0151a);
                                oVar.m(interfaceC0151a, c8);
                                if (Log.isLoggable("Downsampler", 2)) {
                                }
                                if (c8 == null) {
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (wVar != null) {
                                wVar.c();
                            }
                            iVar.e();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        wVar = null;
                    }
                }
                i8 = -1;
                switch (i8) {
                }
                switch (i8) {
                }
                i9 = i6;
                if (i9 == Integer.MIN_VALUE) {
                }
                i11 = i7;
                if (i11 == Integer.MIN_VALUE) {
                }
                ImageHeaderParser$ImageType x22222 = eVar.x();
                if (i24 > 0) {
                }
                i12 = i25;
                i13 = i24;
                z9 = z7;
                z10 = z8;
                if (Log.isLoggable("Downsampler", 3)) {
                }
                pVar = this;
                c7 = pVar.e.c(i9, i11, z9, z10);
                if (c7) {
                }
                if (!c7) {
                }
                i14 = Build.VERSION.SDK_INT;
                if (i13 >= 0) {
                }
                i15 = options.inTargetDensity;
                if (i15 <= 0) {
                }
                z12 = false;
                if (!z12) {
                }
                float f1222222 = options.inSampleSize;
                int ceil32222 = (int) Math.ceil(i13 / f1222222);
                int ceil222222 = (int) Math.ceil(i12 / f1222222);
                i9 = Math.round(ceil32222 * f6);
                i11 = Math.round(ceil222222 * f6);
                Log.isLoggable("Downsampler", 2);
                if (i9 > 0) {
                }
                if (jVar != null) {
                }
                c8 = c(eVar, options, oVar, interfaceC0151a);
                oVar.m(interfaceC0151a, c8);
                if (Log.isLoggable("Downsampler", 2)) {
                }
                if (c8 == null) {
                }
                break;
        }
    }
}
