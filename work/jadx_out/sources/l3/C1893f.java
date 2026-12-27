package l3;

import B3.l;
import D3.n;
import android.app.WallpaperManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.google.android.renderscript.Toolkit;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.f3;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import w3.P;
import w3.j0;

/* renamed from: l3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1893f {

    /* renamed from: A, reason: collision with root package name */
    public static volatile long f22309A;

    /* renamed from: z, reason: collision with root package name */
    public static volatile long f22310z;

    /* renamed from: a, reason: collision with root package name */
    public final Context f22311a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f22312b;

    /* renamed from: c, reason: collision with root package name */
    public final WallpaperManager f22313c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f22314d;
    public final DisplayMetrics e;

    /* renamed from: f, reason: collision with root package name */
    public final ExecutorService f22315f;
    public volatile Bitmap g;

    /* renamed from: h, reason: collision with root package name */
    public volatile Bitmap f22316h;

    /* renamed from: i, reason: collision with root package name */
    public volatile Bitmap f22317i;

    /* renamed from: j, reason: collision with root package name */
    public volatile int f22318j;

    /* renamed from: k, reason: collision with root package name */
    public volatile int f22319k;

    /* renamed from: l, reason: collision with root package name */
    public volatile int f22320l;

    /* renamed from: m, reason: collision with root package name */
    public volatile int f22321m;

    /* renamed from: n, reason: collision with root package name */
    public volatile float f22322n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f22323o;

    /* renamed from: p, reason: collision with root package name */
    public int f22324p;

    /* renamed from: q, reason: collision with root package name */
    public int f22325q;

    /* renamed from: r, reason: collision with root package name */
    public int f22326r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f22327s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f22328t;

    /* renamed from: u, reason: collision with root package name */
    public final RunnableC1891d f22329u;

    /* renamed from: v, reason: collision with root package name */
    public final int f22330v;

    /* renamed from: w, reason: collision with root package name */
    public final AtomicBoolean f22331w;

    /* renamed from: x, reason: collision with root package name */
    public final AtomicBoolean f22332x;

    /* renamed from: y, reason: collision with root package name */
    public final RunnableC1891d f22333y;

    public C1893f(Launcher launcher, boolean z5) {
        Boolean valueOf = Boolean.valueOf(z5);
        this.f22314d = new ArrayList();
        this.e = new DisplayMetrics();
        this.f22315f = Executors.newSingleThreadExecutor();
        this.f22320l = 0;
        this.f22321m = 0;
        this.f22322n = 0.0f;
        this.f22323o = false;
        this.f22324p = 6;
        this.f22325q = 0;
        this.f22326r = 2;
        this.f22329u = new RunnableC1891d(this, 0);
        this.f22330v = 5;
        this.f22331w = new AtomicBoolean(false);
        this.f22332x = new AtomicBoolean(false);
        this.f22333y = new RunnableC1891d(this, 1);
        Context applicationContext = launcher.getApplicationContext();
        this.f22311a = applicationContext;
        this.f22312b = valueOf;
        int i6 = 4;
        try {
            int integer = applicationContext.getResources().getInteger(R.integer.down_sample_factor);
            if (integer >= 2) {
                i6 = Math.min(integer, 4);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        this.f22330v = i6;
        this.f22313c = WallpaperManager.getInstance(this.f22311a);
        s();
        A();
        B();
    }

    public static void a(C1893f c1893f) {
        Launcher k5;
        boolean z5;
        boolean z6;
        Bitmap p5;
        Bitmap bitmap;
        Bitmap bitmap2;
        Object obj;
        if (!c1893f.f22323o) {
            Bitmap bitmap3 = null;
            Object obj2 = null;
            try {
                c1893f.s();
                Launcher k6 = k();
                c1893f.A();
                c1893f.B();
                WallpaperManager wallpaperManager = c1893f.f22313c;
                boolean z7 = false;
                if (wallpaperManager != null && wallpaperManager.getWallpaperInfo() != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                c1893f.f22327s = z5;
                WallpaperManager wallpaperManager2 = c1893f.f22313c;
                if (wallpaperManager2 != null && wallpaperManager2.getWallpaperInfo() != null && c1893f.f22311a.getPackageName().equalsIgnoreCase(c1893f.f22313c.getWallpaperInfo().getPackageName())) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                c1893f.f22328t = z6;
                if (!z6 && !v(c1893f.f22311a)) {
                    try {
                        WallpaperManager wallpaperManager3 = c1893f.f22313c;
                        if (wallpaperManager3 != null) {
                            obj = wallpaperManager3.getDrawable();
                        } else {
                            obj = null;
                        }
                        bitmap = null;
                        obj2 = obj;
                        p5 = null;
                    } catch (SecurityException e) {
                        e.getMessage();
                        p5 = c1893f.p("wallpaper", c1893f.m(), c1893f.l());
                        bitmap = p5;
                    }
                    try {
                        if ((obj2 instanceof BitmapDrawable) && (bitmap2 = ((BitmapDrawable) obj2).getBitmap()) != null && !bitmap2.isRecycled()) {
                            p5 = c1893f.D(bitmap2);
                            if (p5 != bitmap2) {
                                bitmap = p5;
                            }
                            bitmap3 = bitmap;
                            z7 = true;
                        } else {
                            bitmap3 = bitmap;
                        }
                    } catch (Throwable th) {
                        th = th;
                        bitmap3 = bitmap;
                        try {
                            th.getMessage();
                            try {
                                k5 = k();
                                if (!j0.z(c1893f.f22311a)) {
                                    k5.runOnUiThread(new l(20, c1893f));
                                }
                            } catch (Throwable th2) {
                                th2.getMessage();
                            }
                            if (bitmap3 != null) {
                                return;
                            } else {
                                return;
                            }
                        } finally {
                            if (bitmap3 != null && bitmap3 != c1893f.g && bitmap3 != c1893f.f22316h && !bitmap3.isRecycled()) {
                                bitmap3.recycle();
                            }
                        }
                    }
                } else {
                    p5 = c1893f.p("wallpaper", c1893f.m(), c1893f.l());
                    bitmap3 = p5;
                }
                if (c1893f.f22323o) {
                } else {
                    if (p5 != null && z7) {
                        p5.getWidth();
                        c1893f.d(p5.getWidth(), p5.getHeight());
                        if (c1893f.f22317i == null || c1893f.f22317i.isRecycled()) {
                            Bitmap createBitmap = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(1174405119);
                            c1893f.f22317i = createBitmap;
                        }
                        File o5 = o(c1893f.f22311a);
                        if (SystemClock.uptimeMillis() - f22310z > 5000 && (o5 == null || Math.abs(System.currentTimeMillis() - o5.lastModified()) > 5000)) {
                            c1893f.x("wallpaper", p5);
                        }
                        Bitmap c6 = c(p5, c1893f.f22326r, c1893f.f22325q);
                        c1893f.f22316h = c6;
                        c1893f.x("glass", c6);
                        Bitmap c7 = c(p5, c1893f.f22330v, c1893f.f22324p);
                        c1893f.g = c7;
                        c1893f.x("blur", c7);
                        c1893f.C(c7);
                        c1893f.z(p5, c7);
                        if (k6 != null && !k6.isDestroyed()) {
                            k6.runOnUiThread(c1893f.f22329u);
                        }
                    } else {
                        if (p5 != null) {
                            Math.max(c1893f.e.widthPixels, p5.getWidth());
                            c1893f.d(p5.getWidth(), p5.getHeight());
                            Bitmap c8 = c(p5, c1893f.f22326r, c1893f.f22325q);
                            c1893f.f22316h = c8;
                            c1893f.x("glass", c8);
                            Bitmap c9 = c(p5, c1893f.f22330v, c1893f.f22324p);
                            c1893f.g = c9;
                            c1893f.x("blur", c9);
                        } else {
                            DisplayMetrics displayMetrics = c1893f.e;
                            c1893f.d(displayMetrics.widthPixels, displayMetrics.heightPixels);
                            int max = Math.max(1, c1893f.m() / Math.max(2, c1893f.f22326r));
                            int max2 = Math.max(1, c1893f.l() / Math.max(2, c1893f.f22326r));
                            int max3 = Math.max(1, c1893f.m() / Math.max(4, c1893f.f22330v));
                            int max4 = Math.max(1, c1893f.l() / Math.max(4, c1893f.f22330v));
                            c1893f.f22316h = c1893f.p("glass", max, max2);
                            c1893f.g = c1893f.p("blur", max3, max4);
                            c1893f.m();
                        }
                        if (c1893f.g != null) {
                            c1893f.C(c1893f.g);
                            if (p5 != null) {
                                c1893f.z(p5, c1893f.g);
                            }
                        }
                        if (k6 != null && !k6.isDestroyed()) {
                            k6.runOnUiThread(c1893f.f22329u);
                        }
                    }
                    if (bitmap3 == null || bitmap3 == c1893f.g || bitmap3 == c1893f.f22316h || bitmap3.isRecycled()) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                th.getMessage();
                k5 = k();
                if (!j0.z(c1893f.f22311a) && k5 != null && !k5.isDestroyed()) {
                    k5.runOnUiThread(new l(20, c1893f));
                }
                if (bitmap3 != null || bitmap3 == c1893f.g || bitmap3 == c1893f.f22316h || bitmap3.isRecycled()) {
                }
            }
        }
    }

    public static Bitmap c(Bitmap bitmap, float f6, int i6) {
        Bitmap bitmap2 = null;
        if (bitmap.isRecycled()) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float max = Math.max(1.0f, f6);
        int max2 = Math.max(1, Math.round(width / max));
        int max3 = Math.max(1, Math.round(height / max));
        if (i6 <= 0) {
            if (max2 != width || max3 != height) {
                try {
                    return Bitmap.createScaledBitmap(bitmap, max2, max3, true);
                } catch (Throwable unused) {
                    return bitmap;
                }
            }
            return bitmap;
        }
        Bitmap bitmap3 = bitmap;
        while (width > max2 * 2 && height > max3 * 2) {
            try {
                width = Math.max(max2, width / 2);
                height = Math.max(max3, height / 2);
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap3, width, height, true);
                if (bitmap3 != bitmap && bitmap3 != createScaledBitmap && !bitmap3.isRecycled()) {
                    bitmap3.recycle();
                }
                bitmap3 = createScaledBitmap;
            } catch (Throwable unused2) {
                if (bitmap2 != null && bitmap2 != bitmap && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                return com.bumptech.glide.d.O(bitmap, max2, max3, i6);
            }
        }
        if (width == max2 && height == max3) {
            bitmap2 = bitmap3;
            Bitmap blur = Toolkit.INSTANCE.blur(bitmap2, Math.max(1, Math.min(i6, 25)));
            if (bitmap2 != bitmap && bitmap2 != blur && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            return blur;
        }
        bitmap2 = Bitmap.createScaledBitmap(bitmap3, max2, max3, true);
        if (bitmap3 != bitmap && bitmap3 != bitmap2 && !bitmap3.isRecycled()) {
            bitmap3.recycle();
        }
        Bitmap blur2 = Toolkit.INSTANCE.blur(bitmap2, Math.max(1, Math.min(i6, 25)));
        if (bitmap2 != bitmap) {
            bitmap2.recycle();
        }
        return blur2;
    }

    public static int e(Bitmap bitmap) {
        Bitmap createScaledBitmap;
        Bitmap copy;
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width > 0 && height > 0) {
                    int min = Math.min(32, width);
                    int min2 = Math.min(56, height);
                    if (width == min && height == min2 && bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
                        createScaledBitmap = bitmap;
                    } else {
                        createScaledBitmap = Bitmap.createScaledBitmap(bitmap, min, min2, true);
                    }
                    Bitmap.Config config = createScaledBitmap.getConfig();
                    Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                    if (config == config2) {
                        copy = createScaledBitmap;
                    } else {
                        copy = createScaledBitmap.copy(config2, false);
                    }
                    if (copy != createScaledBitmap && createScaledBitmap != bitmap && !createScaledBitmap.isRecycled()) {
                        createScaledBitmap.recycle();
                    }
                    if (copy != null && !copy.isRecycled()) {
                        int[] iArr = new int[min * min2];
                        copy.getPixels(iArr, 0, min, 0, 0, min, min2);
                        if (copy != bitmap && !copy.isRecycled()) {
                            copy.recycle();
                        }
                        int i6 = min2 / 12;
                        int max = Math.max(i6 + 1, min2 - (min2 / 10));
                        double d6 = 0.0d;
                        int i7 = 0;
                        int i8 = 0;
                        while (i6 < max) {
                            int i9 = i6 * min;
                            for (int i10 = 0; i10 < min; i10++) {
                                double e = H.a.e(iArr[i9 + i10]);
                                d6 += e;
                                if (e > 0.72d) {
                                    i8++;
                                }
                                i7++;
                            }
                            i6++;
                        }
                        if (i7 <= 0) {
                            return -1;
                        }
                        double d7 = i7;
                        double d8 = i8 / d7;
                        if (d6 / d7 > 0.78d && d8 > 0.65d) {
                            return -14935010;
                        }
                    }
                }
                return -1;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return -1;
    }

    public static int[] f(int i6, int i7) {
        int max = Math.max(1, Math.min(i6, i7));
        int max2 = Math.max(1, Math.max(i6, i7));
        float f6 = max;
        float f7 = max2;
        float min = Math.min(1.0f, Math.min(2160.0f / f6, 3840.0f / f7));
        return new int[]{Up.d(1, f6, min), Up.d(1, f7, min)};
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap g(File file, int i6, int i7) {
        Bitmap bitmap;
        if (file.exists() && file.length() > 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                int i8 = 1;
                options.inJustDecodeBounds = true;
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    BitmapFactory.decodeStream(fileInputStream, null, options);
                    fileInputStream.close();
                    if (options.outWidth > 0 && options.outHeight > 0) {
                        int[] f6 = f(i6, i7);
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        int i9 = options.outWidth;
                        int i10 = options.outHeight;
                        int i11 = f6[0];
                        int i12 = f6[1];
                        if (i11 > 0 && i12 > 0 && i9 > i11 && i10 > i12) {
                            while (true) {
                                int i13 = i8 * 2;
                                if (i9 / i13 < i11 || i10 / i13 < i12) {
                                    break;
                                }
                                i8 = i13;
                            }
                        }
                        options2.inSampleSize = i8;
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        fileInputStream = new FileInputStream(file);
                        try {
                            Bitmap decodeStream = BitmapFactory.decodeStream(fileInputStream, null, options2);
                            try {
                                fileInputStream.close();
                                if (decodeStream == null) {
                                    if (decodeStream != null && !decodeStream.isRecycled()) {
                                        decodeStream.recycle();
                                        return null;
                                    }
                                } else {
                                    Bitmap r5 = r(decodeStream, i6, i7);
                                    if (!decodeStream.isRecycled()) {
                                        decodeStream.recycle();
                                    }
                                    return r5;
                                }
                            } catch (Throwable th) {
                                bitmap = decodeStream;
                                th = th;
                                try {
                                    th.getMessage();
                                    return null;
                                } finally {
                                    if (bitmap != null && !bitmap.isRecycled()) {
                                        bitmap.recycle();
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                } finally {
                }
            } catch (Throwable th2) {
                th = th2;
                bitmap = null;
                th.getMessage();
                return null;
            }
        }
        return null;
    }

    public static Bitmap h(Context context, int i6, int i7) {
        Bitmap bitmap;
        boolean isRecycled;
        InputStream openRawResource;
        if (context != null) {
            try {
                Resources resources = context.getApplicationContext().getResources();
                boolean equals = "raw".equals(resources.getResourceTypeName(R.drawable.bg_theme_christmas_winter_light_trail));
                BitmapFactory.Options options = new BitmapFactory.Options();
                int i8 = 1;
                options.inJustDecodeBounds = true;
                if (equals) {
                    openRawResource = resources.openRawResource(R.drawable.bg_theme_christmas_winter_light_trail);
                    try {
                        BitmapFactory.decodeStream(openRawResource, null, options);
                        if (openRawResource != null) {
                            openRawResource.close();
                        }
                    } finally {
                    }
                } else {
                    options.inScaled = false;
                    BitmapFactory.decodeResource(resources, R.drawable.bg_theme_christmas_winter_light_trail, options);
                }
                if (options.outWidth > 0 && options.outHeight > 0) {
                    int[] f6 = f(i6, i7);
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    int i9 = options.outWidth;
                    int i10 = options.outHeight;
                    int i11 = f6[0];
                    int i12 = f6[1];
                    if (i11 > 0 && i12 > 0 && i9 > i11 && i10 > i12) {
                        while (true) {
                            int i13 = i8 * 2;
                            if (i9 / i13 < i11 || i10 / i13 < i12) {
                                break;
                            }
                            i8 = i13;
                        }
                    }
                    options2.inSampleSize = i8;
                    options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    if (equals) {
                        openRawResource = resources.openRawResource(R.drawable.bg_theme_christmas_winter_light_trail);
                        try {
                            bitmap = BitmapFactory.decodeStream(openRawResource, null, options2);
                            if (openRawResource != null) {
                                try {
                                    openRawResource.close();
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        th.getMessage();
                                        if (bitmap != null && !bitmap.isRecycled()) {
                                            bitmap.recycle();
                                        }
                                        return null;
                                    } finally {
                                        if (bitmap != null && !bitmap.isRecycled()) {
                                            bitmap.recycle();
                                        }
                                    }
                                }
                            }
                        } finally {
                        }
                    } else {
                        options2.inScaled = false;
                        bitmap = BitmapFactory.decodeResource(resources, R.drawable.bg_theme_christmas_winter_light_trail, options2);
                    }
                    if (bitmap == null) {
                        if (bitmap != null) {
                            if (!isRecycled) {
                                return null;
                            }
                        }
                    } else {
                        Bitmap r5 = r(bitmap, i6, i7);
                        if (!bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        return r5;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bitmap = null;
            }
        }
        return null;
    }

    public static Launcher k() {
        T1 t12 = T1.f17364j;
        if (t12 != null) {
            return t12.d();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006c A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0069 -> B:16:0x006a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int[] n(Context context) {
        int i6;
        int i7;
        int max;
        WindowManager windowManager;
        WindowMetrics maximumWindowMetrics;
        Rect bounds;
        int i8 = 0;
        if (context != null) {
            try {
                windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
            } catch (Throwable th) {
                th = th;
                i6 = 0;
            }
            if (windowManager != null) {
                if (Build.VERSION.SDK_INT >= 30) {
                    maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
                    bounds = maximumWindowMetrics.getBounds();
                    i6 = Math.min(bounds.width(), bounds.height());
                    try {
                        i7 = Math.max(bounds.width(), bounds.height());
                        i8 = i6;
                    } catch (Throwable th2) {
                        th = th2;
                        th.getMessage();
                        i8 = i6;
                        i7 = 0;
                        if (i8 <= 0) {
                        }
                        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                        i8 = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
                        max = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
                        return new int[]{Math.max(1, i8), Math.max(1, max)};
                    }
                } else {
                    Display defaultDisplay = windowManager.getDefaultDisplay();
                    if (defaultDisplay != null) {
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        int min = Math.min(point.x, point.y);
                        try {
                            i7 = Math.max(point.x, point.y);
                            i8 = min;
                        } catch (Throwable th3) {
                            i6 = min;
                            th = th3;
                            th.getMessage();
                            i8 = i6;
                            i7 = 0;
                            if (i8 <= 0) {
                            }
                            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                            i8 = Math.min(displayMetrics2.widthPixels, displayMetrics2.heightPixels);
                            max = Math.max(displayMetrics2.widthPixels, displayMetrics2.heightPixels);
                            return new int[]{Math.max(1, i8), Math.max(1, max)};
                        }
                    }
                }
                if (i8 <= 0 && i7 > 0) {
                    max = i7;
                } else {
                    DisplayMetrics displayMetrics22 = context.getResources().getDisplayMetrics();
                    i8 = Math.min(displayMetrics22.widthPixels, displayMetrics22.heightPixels);
                    max = Math.max(displayMetrics22.widthPixels, displayMetrics22.heightPixels);
                }
            }
            i7 = 0;
            if (i8 <= 0) {
            }
            DisplayMetrics displayMetrics222 = context.getResources().getDisplayMetrics();
            i8 = Math.min(displayMetrics222.widthPixels, displayMetrics222.heightPixels);
            max = Math.max(displayMetrics222.widthPixels, displayMetrics222.heightPixels);
        } else {
            max = 0;
        }
        return new int[]{Math.max(1, i8), Math.max(1, max)};
    }

    public static File o(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return new File(context.getApplicationContext().getDir("image", 0), "wallpaper");
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static void q(Context context, WallpaperManager wallpaperManager, int i6, int i7) {
        if (i6 > 0 && i7 > 0) {
            try {
                wallpaperManager.suggestDesiredDimensions(i6, i7);
            } catch (Throwable th) {
                th.getMessage();
            }
            try {
                context.getApplicationContext().getSharedPreferences("com.luutinhit.launcher6.WallpaperCropActivity", 0).edit().putInt("wallpaper.width", i6).putInt("wallpaper.height", i7).apply();
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0095, code lost:
    
        r0 = r17.getColorSpace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
    
        if (r8 != false) goto L108;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap r(Bitmap bitmap, int i6, int i7) {
        ColorSpace colorSpace;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap createBitmap;
        Bitmap createBitmap2;
        boolean isWideGamut;
        if (bitmap.isRecycled()) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        if (i6 > 0 && i7 > 0) {
            int min = Math.min(i6, i7);
            int max = Math.max(i6, i7);
            float f6 = min / max;
            float f7 = width;
            float f8 = height;
            if (f7 / f8 > f6) {
                f7 = Math.min(f7, f6 * f8);
            } else {
                f8 = Math.min(f8, f7 / f6);
            }
            int max2 = Math.max(1, Math.min(width, Math.round(f7)));
            int max3 = Math.max(1, Math.min(height, Math.round(f8)));
            int max4 = Math.max(0, (width - max2) / 2);
            int max5 = Math.max(0, (height - max3) / 2);
            int[] f9 = f(min, max);
            int i8 = f9[0];
            int i9 = f9[1];
            if (max4 == 0 && max5 == 0 && max2 == width && max3 == height && i8 == width && i9 == height) {
                Bitmap.Config config = bitmap.getConfig();
                Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                if (config == config2) {
                    Bitmap copy = bitmap.copy(config2, false);
                    if (copy != null) {
                        copy.setHasAlpha(false);
                    }
                    return copy;
                }
            }
            int i10 = 26;
            if (Build.VERSION.SDK_INT >= 26 && colorSpace != null) {
                isWideGamut = colorSpace.isWideGamut();
            }
            colorSpace = null;
            try {
                Paint paint = new Paint(7);
                Canvas canvas = new Canvas();
                bitmap2 = bitmap;
                while (max2 > i8 * 2 && max3 > i9 * 2) {
                    try {
                        int max6 = Math.max(i8, max2 / 2);
                        int max7 = Math.max(i9, max3 / 2);
                        if (Build.VERSION.SDK_INT >= i10 && colorSpace != null) {
                            try {
                                Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
                                createBitmap2 = Bitmap.createBitmap(max6, max7, Bitmap.Config.ARGB_8888, false, colorSpace);
                            } catch (Throwable unused) {
                            }
                            canvas.setBitmap(createBitmap2);
                            canvas.drawBitmap(bitmap2, new Rect(max4, max5, max2 + max4, max3 + max5), new Rect(0, 0, max6, max7), paint);
                            canvas.setBitmap(null);
                            if (bitmap2 != bitmap && !bitmap2.isRecycled()) {
                                bitmap2.recycle();
                            }
                            bitmap2 = createBitmap2;
                            max2 = max6;
                            max3 = max7;
                            i10 = 26;
                            max4 = 0;
                            max5 = 0;
                        }
                        createBitmap2 = Bitmap.createBitmap(max6, max7, Bitmap.Config.ARGB_8888);
                        canvas.setBitmap(createBitmap2);
                        canvas.drawBitmap(bitmap2, new Rect(max4, max5, max2 + max4, max3 + max5), new Rect(0, 0, max6, max7), paint);
                        canvas.setBitmap(null);
                        if (bitmap2 != bitmap) {
                            bitmap2.recycle();
                        }
                        bitmap2 = createBitmap2;
                        max2 = max6;
                        max3 = max7;
                        i10 = 26;
                        max4 = 0;
                        max5 = 0;
                    } catch (Throwable th) {
                        th = th;
                        bitmap3 = null;
                        try {
                            th.getMessage();
                            if (bitmap3 != null) {
                                bitmap3.recycle();
                            }
                            Bitmap copy2 = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                            if (bitmap2 != bitmap) {
                                bitmap2.recycle();
                            }
                            return copy2;
                        } finally {
                            if (bitmap2 != bitmap && bitmap2 != bitmap3 && !bitmap2.isRecycled()) {
                                bitmap2.recycle();
                            }
                        }
                    }
                }
                try {
                    if (Build.VERSION.SDK_INT >= 26 && colorSpace != null) {
                        try {
                            Bitmap.Config config4 = Bitmap.Config.ARGB_8888;
                            createBitmap = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888, false, colorSpace);
                        } catch (Throwable unused2) {
                        }
                        bitmap3 = createBitmap;
                        canvas.setBitmap(bitmap3);
                        canvas.drawBitmap(bitmap2, new Rect(max4, max5, max2 + max4, max3 + max5), new Rect(0, 0, i8, i9), paint);
                        canvas.setBitmap(null);
                        bitmap3.setHasAlpha(false);
                        if (bitmap2 != bitmap && bitmap2 != bitmap3 && !bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                        return bitmap3;
                    }
                    canvas.setBitmap(bitmap3);
                    canvas.drawBitmap(bitmap2, new Rect(max4, max5, max2 + max4, max3 + max5), new Rect(0, 0, i8, i9), paint);
                    canvas.setBitmap(null);
                    bitmap3.setHasAlpha(false);
                    if (bitmap2 != bitmap) {
                        bitmap2.recycle();
                    }
                    return bitmap3;
                } catch (Throwable th2) {
                    th = th2;
                    th.getMessage();
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        bitmap3.recycle();
                    }
                    Bitmap copy22 = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    if (bitmap2 != bitmap && bitmap2 != bitmap3 && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    return copy22;
                }
                createBitmap = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
                bitmap3 = createBitmap;
            } catch (Throwable th3) {
                th = th3;
                bitmap2 = bitmap;
            }
        } else {
            return bitmap.copy(Bitmap.Config.ARGB_8888, false);
        }
    }

    public static boolean v(Context context) {
        if (context == null || Build.VERSION.SDK_INT < 27 || j0.z(context)) {
            return false;
        }
        return true;
    }

    public static void w(Context context, String str, Bitmap bitmap, int i6) {
        if (context != null && !bitmap.isRecycled()) {
            File dir = context.getApplicationContext().getDir("image", 0);
            if (!dir.exists() && !dir.mkdirs()) {
                dir.getAbsolutePath();
                return;
            }
            File file = new File(dir, str);
            File file2 = new File(dir, str.concat(".tmp"));
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    boolean compress = bitmap.compress(Bitmap.CompressFormat.JPEG, i6, fileOutputStream);
                    fileOutputStream.flush();
                    if (!compress) {
                        file2.delete();
                        fileOutputStream.close();
                        return;
                    }
                    fileOutputStream.close();
                    if (file2.renameTo(file)) {
                        if ("wallpaper".equals(str)) {
                            f22310z = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    if (file.exists() && !file.delete()) {
                        file.getAbsolutePath();
                    }
                    if (file2.renameTo(file)) {
                        if ("wallpaper".equals(str)) {
                            f22310z = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    file2.delete();
                } finally {
                }
            } catch (Throwable th) {
                th.getMessage();
                file2.delete();
            }
        }
    }

    public final void A() {
        int i6;
        int i7 = P.f24692b.f24682i;
        if (i7 >= 0 && i7 != 70) {
            if (i7 == 0) {
                i6 = 1;
            } else if (i7 < 70) {
                i6 = Math.max(1, Math.round(((i7 / 70.0f) * 12.0f) + 1.0f));
            } else {
                i6 = Math.min(22, Math.round((((i7 - 70.0f) / 30.0f) * 9.0f) + 13.0f));
            }
        } else {
            i6 = 13;
        }
        this.f22324p = Math.max(1, Math.min(i6, 24));
    }

    public final void B() {
        int i6 = e5.b.x(this.f22311a).getInt("preference_liquid_glass_progress", 0);
        int i7 = 2;
        if (i6 <= 0) {
            this.f22326r = 2;
            this.f22325q = 0;
        } else {
            if (i6 >= 65) {
                i7 = 3;
            }
            this.f22326r = i7;
            this.f22325q = Math.max(1, Math.min(22, Math.round((i6 / 100.0f) * 20.0f)));
        }
    }

    public final void C(Bitmap bitmap) {
        if (!this.f22323o) {
            if (!P.f24692b.f24679d) {
                int i6 = P.f24692b.e;
                Launcher k5 = k();
                if (k5 != null && !k5.isDestroyed()) {
                    k5.runOnUiThread(new RunnableC1889b(k5, i6, 1));
                    return;
                }
                return;
            }
            if (bitmap != null && !bitmap.isRecycled()) {
                int e = e(bitmap);
                Launcher k6 = k();
                if (k6 != null && !k6.isDestroyed()) {
                    k6.runOnUiThread(new RunnableC1890c(this, k6, e, 0));
                }
            }
        }
    }

    public final Bitmap D(Bitmap bitmap) {
        float f6;
        float f7;
        s();
        DisplayMetrics displayMetrics = this.e;
        int i6 = displayMetrics.widthPixels;
        int i7 = displayMetrics.heightPixels;
        if (i6 > 0 && i7 > 0) {
            if (i6 > bitmap.getWidth()) {
                f6 = i6 / bitmap.getWidth();
            } else {
                f6 = 0.0f;
            }
            if (i7 > bitmap.getHeight()) {
                f7 = i7 / bitmap.getHeight();
            } else {
                f7 = 0.0f;
            }
            float max = Math.max(f6, f7);
            if (max > 0.0f) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * max), (int) (bitmap.getHeight() * max), true);
                Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas();
                canvas.setBitmap(createBitmap);
                Paint paint = new Paint(7);
                if (f6 > f7) {
                    canvas.drawBitmap(createScaledBitmap, 0.0f, (i7 - r5) / 2.0f, paint);
                } else {
                    canvas.drawBitmap(createScaledBitmap, (i6 - r6) / 2.0f, 0.0f, paint);
                }
                if (createScaledBitmap != bitmap && !createScaledBitmap.isRecycled()) {
                    createScaledBitmap.recycle();
                }
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void b(InterfaceC1892e interfaceC1892e) {
        if (this.f22323o) {
            return;
        }
        if (!this.f22314d.contains(interfaceC1892e)) {
            this.f22314d.add(interfaceC1892e);
        }
        interfaceC1892e.j();
    }

    public final void d(int i6, int i7) {
        DisplayMetrics displayMetrics = this.e;
        int i8 = displayMetrics.widthPixels;
        int i9 = displayMetrics.heightPixels;
        if (i8 <= 0 || i9 <= 0) {
            s();
            DisplayMetrics displayMetrics2 = this.e;
            i8 = displayMetrics2.widthPixels;
            i9 = displayMetrics2.heightPixels;
        }
        if (i8 > 0 && i9 > 0 && i6 > 0 && i7 > 0) {
            if (Build.VERSION.SDK_INT >= 30) {
                float f6 = i8;
                float f7 = i9;
                float f8 = f6 / f7;
                float f9 = i6;
                float f10 = i7;
                float f11 = f9 / f10;
                if (Math.abs(f11 - f8) <= 0.03f) {
                    this.f22318j = i8;
                    this.f22319k = i9;
                    this.f22320l = 0;
                    this.f22321m = 0;
                    return;
                }
                if (f11 > f8) {
                    this.f22319k = i9;
                    this.f22318j = Math.max(i8, Math.round((f7 / f10) * f9));
                    this.f22320l = -Math.round((this.f22318j - i8) * this.f22322n);
                    this.f22321m = 0;
                    return;
                }
                this.f22318j = i8;
                this.f22319k = Math.max(i9, Math.round((f6 / f9) * f10));
                this.f22320l = 0;
                this.f22321m = -Math.round((this.f22319k - i9) * 0.5f);
                return;
            }
            this.f22318j = Math.max(i8, i6);
            this.f22319k = Math.max(i9, i7);
            this.f22320l = -Math.round((this.f22318j - i8) * this.f22322n);
            this.f22321m = -Math.round((this.f22319k - i9) * 0.5f);
            return;
        }
        this.f22318j = Math.max(1, i8);
        this.f22319k = Math.max(1, i9);
        this.f22320l = 0;
        this.f22321m = 0;
    }

    public final Bitmap i() {
        Bitmap bitmap = this.f22316h;
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap p5 = p("glass", Math.max(1, m() / Math.max(2, this.f22326r)), Math.max(1, l() / Math.max(2, this.f22326r)));
        if (p5 != null && !p5.isRecycled()) {
            this.f22316h = p5;
            return p5;
        }
        Bitmap bitmap2 = this.g;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            return bitmap2;
        }
        Bitmap bitmap3 = this.f22317i;
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            return bitmap3;
        }
        Bitmap createBitmap = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(1174405119);
        this.f22317i = createBitmap;
        return createBitmap;
    }

    public final float j() {
        if (this.f22325q <= 0) {
            return 0.0f;
        }
        return Math.min(24.0f, r0 * this.f22326r * 0.5f);
    }

    public final int l() {
        if (this.f22319k <= 0) {
            s();
        }
        return this.f22319k;
    }

    public final int m() {
        if (this.f22318j <= 0) {
            s();
        }
        return this.f22318j;
    }

    public final Bitmap p(String str, int i6, int i7) {
        File file;
        BitmapFactory.Options options;
        try {
            file = new File(new ContextWrapper(this.f22311a).getDir("image", 0), str);
        } catch (FileNotFoundException e) {
            e.getMessage();
        } catch (Throwable th) {
            th.getMessage();
        }
        if (!file.exists()) {
            return null;
        }
        boolean equals = "wallpaper".equals(str);
        if (i6 > 0 && i7 > 0) {
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            int i8 = 1;
            options2.inJustDecodeBounds = true;
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                BitmapFactory.decodeStream(fileInputStream, null, options2);
                fileInputStream.close();
                if (options2.outWidth > 0 && options2.outHeight > 0) {
                    while (true) {
                        int i9 = i8 * 2;
                        if (options2.outWidth / i9 < i6 || options2.outHeight / i9 < i7) {
                            break;
                        }
                        i8 = i9;
                    }
                }
                BitmapFactory.Options options3 = new BitmapFactory.Options();
                options3.inSampleSize = i8;
                if (equals) {
                    options3.inPreferredConfig = Bitmap.Config.ARGB_8888;
                }
                fileInputStream = new FileInputStream(file);
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(fileInputStream, null, options3);
                    fileInputStream.close();
                    return decodeStream;
                } finally {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (equals) {
            options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        } else {
            options = null;
        }
        FileInputStream fileInputStream2 = new FileInputStream(file);
        try {
            Bitmap decodeStream2 = BitmapFactory.decodeStream(fileInputStream2, null, options);
            fileInputStream2.close();
            return decodeStream2;
        } catch (Throwable th4) {
            try {
                fileInputStream2.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    public final void s() {
        boolean z5;
        int min;
        int max;
        try {
            int[] n2 = n(this.f22311a);
            DisplayMetrics displayMetrics = this.f22311a.getResources().getDisplayMetrics();
            Boolean bool = this.f22312b;
            if (bool != null) {
                z5 = bool.booleanValue();
            } else if (C1555b0.j(this.f22311a) && displayMetrics.widthPixels > displayMetrics.heightPixels) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                min = Math.max(n2[0], n2[1]);
            } else {
                min = Math.min(n2[0], n2[1]);
            }
            if (z5) {
                max = Math.min(n2[0], n2[1]);
            } else {
                max = Math.max(n2[0], n2[1]);
            }
            this.e.setTo(displayMetrics);
            if (min > 0 && max > 0) {
                DisplayMetrics displayMetrics2 = this.e;
                displayMetrics2.widthPixels = min;
                displayMetrics2.heightPixels = max;
            }
            this.f22318j = this.e.widthPixels;
            this.f22319k = this.e.heightPixels;
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void t() {
        Bitmap bitmap;
        if (!this.f22323o) {
            if (!P.f24692b.f24679d) {
                int i6 = P.f24692b.e;
                Launcher k5 = k();
                if (k5 != null && !k5.isDestroyed()) {
                    k5.runOnUiThread(new RunnableC1889b(k5, i6, 0));
                    return;
                }
                return;
            }
            if (this.g != null && !this.g.isRecycled()) {
                bitmap = this.g;
            } else {
                bitmap = this.f22316h;
            }
            if (bitmap != null && !bitmap.isRecycled()) {
                C(bitmap);
            }
        }
    }

    public final void u(InterfaceC1892e interfaceC1892e) {
        this.f22314d.remove(interfaceC1892e);
    }

    public final void x(String str, Bitmap bitmap) {
        Bitmap copy;
        if (!this.f22323o && bitmap != null && !bitmap.isRecycled() && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
            try {
                this.f22315f.execute(new n(this, str, copy, 13));
            } catch (Throwable th) {
                if (!copy.isRecycled()) {
                    copy.recycle();
                }
                th.getMessage();
            }
        }
    }

    public final void y() {
        if (!this.f22323o) {
            this.f22332x.set(true);
            if (this.f22331w.compareAndSet(false, true)) {
                f3.f18262o.execute(this.f22333y);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (r2 == r3) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:9:0x0018, B:11:0x001e, B:14:0x0030, B:19:0x0041, B:24:0x0057, B:26:0x006e, B:28:0x00ac, B:38:0x00bb, B:44:0x00d1, B:46:0x00de, B:48:0x00ea, B:50:0x00f0, B:54:0x0100, B:56:0x0106, B:58:0x0112, B:60:0x012e, B:61:0x012f, B:64:0x0151, B:66:0x0157, B:68:0x015d), top: B:8:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:9:0x0018, B:11:0x001e, B:14:0x0030, B:19:0x0041, B:24:0x0057, B:26:0x006e, B:28:0x00ac, B:38:0x00bb, B:44:0x00d1, B:46:0x00de, B:48:0x00ea, B:50:0x00f0, B:54:0x0100, B:56:0x0106, B:58:0x0112, B:60:0x012e, B:61:0x012f, B:64:0x0151, B:66:0x0157, B:68:0x015d), top: B:8:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af A[EDGE_INSN: B:29:0x00af->B:30:0x00af BREAK  A[LOOP:0: B:22:0x0053->B:28:0x00ac], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:9:0x0018, B:11:0x001e, B:14:0x0030, B:19:0x0041, B:24:0x0057, B:26:0x006e, B:28:0x00ac, B:38:0x00bb, B:44:0x00d1, B:46:0x00de, B:48:0x00ea, B:50:0x00f0, B:54:0x0100, B:56:0x0106, B:58:0x0112, B:60:0x012e, B:61:0x012f, B:64:0x0151, B:66:0x0157, B:68:0x015d), top: B:8:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap bitmap3;
        int width;
        long j6;
        int i6;
        Bitmap.Config config;
        Bitmap.Config config2;
        if (!this.f22323o && !bitmap.isRecycled() && bitmap2 != null && !bitmap2.isRecycled()) {
            try {
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 26) {
                    Bitmap.Config config3 = bitmap.getConfig();
                    config2 = Bitmap.Config.HARDWARE;
                    if (config3 == config2) {
                        bitmap3 = bitmap2;
                        width = bitmap3.getWidth();
                        int height = bitmap3.getHeight();
                        if (width > 0 && height > 0) {
                            if (i7 >= 26) {
                                Bitmap.Config config4 = bitmap3.getConfig();
                                config = Bitmap.Config.HARDWARE;
                            }
                            j6 = -3750763034362895579L;
                            i6 = 0;
                            while (true) {
                                int i8 = 8;
                                if (i6 < 8) {
                                    break;
                                }
                                float f6 = 0.5f;
                                int min = Math.min(height - 1, Math.round(((i6 + 0.5f) / 8.0f) * height));
                                int i9 = 0;
                                while (i9 < i8) {
                                    int pixel = bitmap3.getPixel(Math.min(width - 1, Math.round(((i9 + f6) / 8.0f) * width)), min);
                                    j6 = (j6 ^ ((Color.blue(pixel) >>> 4) | (((Color.red(pixel) >>> 4) << 8) | ((Color.green(pixel) >>> 4) << 4)))) * 1099511628211L;
                                    i9++;
                                    i8 = 8;
                                    f6 = 0.5f;
                                }
                                i6++;
                            }
                            if (j6 == 0) {
                                j6 = 1;
                            }
                            if (j6 == 0) {
                                SharedPreferences x2 = e5.b.x(this.f22311a);
                                boolean contains = x2.contains("preference_glass_wallpaper_signature");
                                long j7 = x2.getLong("preference_glass_wallpaper_signature", 0L);
                                if (!contains || j7 != j6) {
                                    if (SystemClock.uptimeMillis() - f22309A <= 6000) {
                                        x2.edit().putLong("preference_glass_wallpaper_signature", j6).apply();
                                        return;
                                    }
                                    if (P.f24692b.f24686m) {
                                        x2.edit().putLong("preference_glass_wallpaper_signature", j6).apply();
                                        return;
                                    }
                                    if (!contains && x2.contains("preference_glass_highlight_angle")) {
                                        x2.edit().putLong("preference_glass_wallpaper_signature", j6).apply();
                                        return;
                                    }
                                    int f7 = j0.f(bitmap2);
                                    x2.edit().putInt("preference_glass_highlight_angle", f7).putLong("preference_glass_wallpaper_signature", j6).apply();
                                    float f8 = f7 % 360.0f;
                                    if (f8 < 0.0f) {
                                        f8 += 360.0f;
                                    }
                                    P.f24693c = f8;
                                    try {
                                        Intent intent = new Intent("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
                                        intent.setPackage(this.f22311a.getPackageName());
                                        intent.putExtra("extra_sync_prefs_only", true);
                                        intent.putExtra("extra_highlight_angle", f7);
                                        this.f22311a.sendBroadcast(intent);
                                    } catch (Throwable unused) {
                                    }
                                    Launcher k5 = k();
                                    if (k5 != null && !k5.isDestroyed()) {
                                        k5.runOnUiThread(new RunnableC1890c(this, k5, f7, 1));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        j6 = 0;
                        if (j6 == 0) {
                        }
                    }
                }
                bitmap3 = bitmap;
                width = bitmap3.getWidth();
                int height2 = bitmap3.getHeight();
                if (width > 0) {
                    if (i7 >= 26) {
                    }
                    j6 = -3750763034362895579L;
                    i6 = 0;
                    while (true) {
                        int i82 = 8;
                        if (i6 < 8) {
                        }
                        i6++;
                    }
                    if (j6 == 0) {
                    }
                    if (j6 == 0) {
                    }
                }
                j6 = 0;
                if (j6 == 0) {
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }
}
