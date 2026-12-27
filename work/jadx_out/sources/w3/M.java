package w3;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.FastBitmapDrawable;
import com.luutinhit.launcher6.RunnableC1644r1;
import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashSet;
import java.util.TimeZone;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public abstract class M {

    /* renamed from: K, reason: collision with root package name */
    public static final Paint f24614K;

    /* renamed from: L, reason: collision with root package name */
    public static final Object f24615L;

    /* renamed from: M, reason: collision with root package name */
    public static final WeakHashMap f24616M;

    /* renamed from: N, reason: collision with root package name */
    public static final Object f24617N;

    /* renamed from: O, reason: collision with root package name */
    public static final WeakHashMap f24618O;

    /* renamed from: P, reason: collision with root package name */
    public static final int[] f24619P;

    /* renamed from: Q, reason: collision with root package name */
    public static final float[] f24620Q;

    /* renamed from: R, reason: collision with root package name */
    public static final LruCache f24621R;

    /* renamed from: S, reason: collision with root package name */
    public static volatile int f24622S;

    /* renamed from: T, reason: collision with root package name */
    public static volatile float f24623T;

    /* renamed from: U, reason: collision with root package name */
    public static volatile float f24624U;

    /* renamed from: V, reason: collision with root package name */
    public static volatile float f24625V;

    /* renamed from: W, reason: collision with root package name */
    public static volatile int f24626W;

    /* renamed from: X, reason: collision with root package name */
    public static volatile ColorMatrixColorFilter f24627X;

    /* renamed from: Y, reason: collision with root package name */
    public static volatile int f24628Y;

    /* renamed from: Z, reason: collision with root package name */
    public static volatile PorterDuffColorFilter f24629Z;

    /* renamed from: a0, reason: collision with root package name */
    public static volatile int f24631a0;

    /* renamed from: b0, reason: collision with root package name */
    public static volatile int f24633b0;

    /* renamed from: c0, reason: collision with root package name */
    public static volatile int f24635c0;

    /* renamed from: d0, reason: collision with root package name */
    public static volatile int f24637d0;

    /* renamed from: e0, reason: collision with root package name */
    public static volatile int f24638e0;
    public static volatile int f0;

    /* renamed from: g0, reason: collision with root package name */
    public static final J4.b f24640g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final Handler f24642h0;

    /* renamed from: i0, reason: collision with root package name */
    public static final ExecutorService f24644i0;

    /* renamed from: j0, reason: collision with root package name */
    public static final Object f24646j0;

    /* renamed from: k0, reason: collision with root package name */
    public static int f24648k0;

    /* renamed from: l0, reason: collision with root package name */
    public static boolean f24650l0;

    /* renamed from: m0, reason: collision with root package name */
    public static ColorMatrixColorFilter f24652m0;

    /* renamed from: n0, reason: collision with root package name */
    public static ColorMatrixColorFilter f24654n0;

    /* renamed from: o0, reason: collision with root package name */
    public static ColorMatrixColorFilter f24656o0;

    /* renamed from: p0, reason: collision with root package name */
    public static ColorMatrixColorFilter f24658p0;

    /* renamed from: q0, reason: collision with root package name */
    public static final Object f24660q0;

    /* renamed from: r0, reason: collision with root package name */
    public static int f24662r0;

    /* renamed from: s0, reason: collision with root package name */
    public static PorterDuffColorFilter f24664s0;

    /* renamed from: t0, reason: collision with root package name */
    public static final J4.b f24666t0;

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f24630a = new HashSet(Arrays.asList("com.android.settings", "com.samsung.android.settings", "com.sec.android.app.camera", "com.android.camera", "com.android.camera2", "com.google.android.GoogleCamera", "com.google.android.camera", "com.miui.camera", "com.oppo.camera", "com.oplus.camera", "com.oneplus.camera", "com.huawei.camera", "com.hihonor.camera", "com.android.hwcamera", "com.vivo.camera", "com.android.bbkcamera", "com.motorola.camera", "com.motorola.camera2", "com.motorola.camera3", "com.motorola.cameraone", "com.sonyericsson.android.camera", "com.lge.camera", "com.android.lgecamera", "com.asus.camera", "com.htc.camera", "com.mediatek.camera", "com.meizu.media.camera", "com.tcl.mid.android.camera", "com.jrdcom.camera", "com.sec.android.daemonapp", "com.google.android.apps.weather", "com.miui.weather2", "com.coloros.weather2", "com.oppo.weather", "com.huawei.android.totemweather", "com.vivo.weather", "com.oneplus.weather", "com.android.contacts", "com.google.android.contacts", "com.samsung.android.app.contacts", "com.android.calculator2", "com.google.android.calculator", "com.sec.android.app.popupcalculator", "com.sec.android.app.calculator", "com.samsung.android.app.notes", "com.samsung.android.email.provider", "com.android.email", "com.sec.android.app.clockpackage", "com.google.android.deskclock", "com.android.deskclock", "com.samsung.android.calendar", "com.google.android.calendar", "com.android.calendar"));

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f24632b = new HashSet(Arrays.asList("com.luutinhit.weather.WeatherActivity", "com.android.settings.Settings", "com.android.settings.MiuiSettings", "com.sec.android.app.camera.Camera", "com.android.camera.Camera", "com.android.camera.CameraActivity", "com.android.camera.CameraLauncher"));

    /* renamed from: c, reason: collision with root package name */
    public static final float f24634c = 0.05f;

    /* renamed from: d, reason: collision with root package name */
    public static final float f24636d = 0.06f;
    public static final float e = 0.95f;

    /* renamed from: f, reason: collision with root package name */
    public static final float f24639f = 1.0f;
    public static final float g = 0.72f;

    /* renamed from: h, reason: collision with root package name */
    public static final float f24641h = 1.0f;

    /* renamed from: i, reason: collision with root package name */
    public static final float f24643i = 16.0f;

    /* renamed from: j, reason: collision with root package name */
    public static final float f24645j = 0.2f;

    /* renamed from: k, reason: collision with root package name */
    public static final float f24647k = 1.9f;

    /* renamed from: l, reason: collision with root package name */
    public static final float f24649l = 1.68f;

    /* renamed from: m, reason: collision with root package name */
    public static final float f24651m = 0.38f;

    /* renamed from: n, reason: collision with root package name */
    public static volatile boolean f24653n = false;

    /* renamed from: o, reason: collision with root package name */
    public static volatile int f24655o = 1;

    /* renamed from: p, reason: collision with root package name */
    public static volatile boolean f24657p = false;

    /* renamed from: q, reason: collision with root package name */
    public static volatile boolean f24659q = false;

    /* renamed from: r, reason: collision with root package name */
    public static volatile int f24661r = -10508056;

    /* renamed from: s, reason: collision with root package name */
    public static final J4.b f24663s = new J4.b(19);

    /* renamed from: t, reason: collision with root package name */
    public static final J4.b f24665t = new J4.b(20);

    /* renamed from: u, reason: collision with root package name */
    public static volatile int f24667u = H(-10508056);

    /* renamed from: v, reason: collision with root package name */
    public static volatile int f24668v = 148;

    /* renamed from: w, reason: collision with root package name */
    public static volatile int f24669w = 88;

    /* renamed from: x, reason: collision with root package name */
    public static volatile int f24670x = 1;

    /* renamed from: y, reason: collision with root package name */
    public static final Object f24671y = new Object();

    /* renamed from: z, reason: collision with root package name */
    public static final WeakHashMap f24672z = new WeakHashMap();

    /* renamed from: A, reason: collision with root package name */
    public static final Object f24604A = new Object();

    /* renamed from: B, reason: collision with root package name */
    public static final WeakHashMap f24605B = new WeakHashMap();

    /* renamed from: C, reason: collision with root package name */
    public static final ThreadLocal f24606C = new ThreadLocal();

    /* renamed from: D, reason: collision with root package name */
    public static final LruCache f24607D = new LruCache(4);

    /* renamed from: E, reason: collision with root package name */
    public static final J4.b f24608E = new J4.b(21);

    /* renamed from: F, reason: collision with root package name */
    public static final J4.b f24609F = new J4.b(22);

    /* renamed from: G, reason: collision with root package name */
    public static final J4.b f24610G = new J4.b(23);

    /* renamed from: H, reason: collision with root package name */
    public static final LruCache f24611H = new LruCache(4);

    /* renamed from: I, reason: collision with root package name */
    public static final Object f24612I = new Object();

    /* renamed from: J, reason: collision with root package name */
    public static final WeakHashMap f24613J = new WeakHashMap();

    static {
        Paint paint = new Paint(3);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        f24614K = paint;
        f24615L = new Object();
        f24616M = new WeakHashMap();
        f24617N = new Object();
        f24618O = new WeakHashMap();
        f24619P = new int[]{620756991, 1627389951, -654311425, 1442840575, 553648127, 1442840575, -855638017, 1442840575, 620756991};
        f24620Q = new float[]{0.0f, 0.1f, 0.24f, 0.4f, 0.5f, 0.6f, 0.76f, 0.9f, 1.0f};
        f24621R = new LruCache(8);
        f24622S = -14935010;
        f24623T = 0.45f;
        f24624U = 2.4f;
        f24625V = 3.0f;
        f24626W = -855305;
        f24627X = b(-855305);
        f24628Y = 939524096;
        f24629Z = new PorterDuffColorFilter(939524096, PorterDuff.Mode.SRC_IN);
        f24631a0 = 940839958;
        f24633b0 = 654311423;
        f24635c0 = 2063597567;
        f24637d0 = 1171709158;
        f24638e0 = 2050504764;
        f0 = 1544819734;
        f24640g0 = new J4.b(24);
        f24642h0 = new Handler(Looper.getMainLooper());
        f24644i0 = Executors.newSingleThreadExecutor(new com.luutinhit.launcher6.appslibrary.b(8));
        f24646j0 = new Object();
        f24648k0 = 0;
        f24650l0 = false;
        f24660q0 = new Object();
        f24662r0 = 0;
        f24664s0 = null;
        f24666t0 = new J4.b(25);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x008c, code lost:
    
        r2 = android.graphics.Bitmap.createBitmap(r6, r10, android.graphics.Bitmap.Config.ARGB_8888);
        r4 = new android.graphics.Canvas(r2);
        r5 = w3.M.f24609F;
        r6 = (android.graphics.Paint) r5.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009f, code lost:
    
        if (r6 != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a1, code lost:
    
        r6 = new android.graphics.Paint(3);
        r5.set(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00aa, code lost:
    
        r6.setColorFilter(null);
        r4.drawBitmap(r3, 0.0f, 0.0f, r6);
        r4.drawBitmap(r0.f24598b, 0.0f, 0.0f, w3.M.f24614K);
        r4.setBitmap(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bb, code lost:
    
        r3 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap A(Bitmap bitmap) {
        C2179a l2;
        Bitmap bitmap2;
        Bitmap.Config config;
        if (!AbstractC2180b.q() || bitmap == null || bitmap.isRecycled() || (l2 = AbstractC2180b.l(bitmap)) == null || !l2.a() || (bitmap2 = l2.f24720b) == null || bitmap2.isRecycled()) {
            return null;
        }
        synchronized (f24612I) {
            try {
                Bitmap bitmap3 = (Bitmap) f24613J.get(bitmap);
                if (bitmap3 != null && !bitmap3.isRecycled()) {
                    return bitmap3;
                }
                int width = bitmap2.getWidth();
                int height = bitmap2.getHeight();
                K z5 = z(width, height);
                if (z5 == null) {
                    return bitmap2;
                }
                int i6 = width * height;
                try {
                    byte[] bArr = z5.f24599c;
                    if (bArr.length == i6) {
                        if (Build.VERSION.SDK_INT >= 26) {
                            Bitmap.Config config2 = bitmap2.getConfig();
                            config = Bitmap.Config.HARDWARE;
                            if (config2 != config) {
                            }
                        }
                        int[] M5 = M(i6);
                        bitmap2.getPixels(M5, 0, width, 0, 0, width, height);
                        int i7 = 0;
                        while (true) {
                            if (i7 < i6) {
                                if ((bArr[i7] & 255) < 240 && (M5[i7] >>> 24) > 8) {
                                    break;
                                }
                                i7++;
                            } else {
                                break;
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
                synchronized (f24612I) {
                    f24613J.put(bitmap, bitmap2);
                }
                return bitmap2;
            } finally {
            }
        }
    }

    public static ColorMatrixColorFilter B(int i6, int i7) {
        ColorMatrixColorFilter colorMatrixColorFilter;
        synchronized (f24646j0) {
            try {
                n(i7);
                if (f24648k0 == i7 && f24650l0) {
                    if (i6 == 0) {
                        colorMatrixColorFilter = f24652m0;
                    } else {
                        colorMatrixColorFilter = f24654n0;
                    }
                    return colorMatrixColorFilter;
                }
                if (i6 == 0) {
                    return e(i7);
                }
                return c(i7);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ColorMatrixColorFilter C(int i6, boolean z5) {
        int H5;
        if (i6 == f24667u) {
            H5 = f24667u;
        } else {
            H5 = H(i6);
        }
        return E(H5, z5);
    }

    public static ColorMatrixColorFilter D(Bitmap bitmap) {
        boolean z5;
        C2179a l2 = AbstractC2180b.l(bitmap);
        if (l2 != null && l2.b()) {
            z5 = true;
        } else {
            z5 = false;
        }
        return E(f24667u, z5);
    }

    public static ColorMatrixColorFilter E(int i6, boolean z5) {
        ColorMatrixColorFilter colorMatrixColorFilter;
        synchronized (f24646j0) {
            try {
                n(i6);
                if (f24648k0 == i6 && f24650l0) {
                    if (z5) {
                        colorMatrixColorFilter = f24658p0;
                    } else {
                        colorMatrixColorFilter = f24656o0;
                    }
                    return colorMatrixColorFilter;
                }
                return d(i6, z5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Bitmap F(Bitmap bitmap, int i6) {
        int H5;
        L l2;
        Bitmap bitmap2;
        if (!AbstractC2180b.q() || bitmap == null || bitmap.isRecycled()) {
            return bitmap;
        }
        if (i6 == f24667u) {
            H5 = f24667u;
        } else {
            H5 = H(i6);
        }
        Object obj = f24617N;
        synchronized (obj) {
            try {
                WeakHashMap weakHashMap = f24618O;
                J j6 = (J) weakHashMap.get(bitmap);
                if (j6 != null && j6.f24594a == 2 && j6.f24595b == H5 && (bitmap2 = j6.f24596c) != null && !bitmap2.isRecycled()) {
                    return j6.f24596c;
                }
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width > 0 && height > 0) {
                    try {
                        C2179a l5 = AbstractC2180b.l(bitmap);
                        Bitmap A5 = A(bitmap);
                        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int min = Math.min(width, height);
                        J4.b bVar = f24609F;
                        Paint paint = (Paint) bVar.get();
                        if (paint == null) {
                            paint = new Paint(3);
                            bVar.set(paint);
                        }
                        if (l5 != null && l5.a() && A5 != null && !A5.isRecycled()) {
                            j(canvas, min, true);
                            J4.b bVar2 = f24610G;
                            Rect rect = (Rect) bVar2.get();
                            if (rect == null) {
                                rect = new Rect();
                                bVar2.set(rect);
                            }
                            rect.set(0, 0, width, height);
                            k(canvas, rect, G(H5));
                            paint.setColorFilter(C(H5, l5.b()));
                            canvas.drawBitmap(A5, (Rect) null, rect, paint);
                            paint.setColorFilter(null);
                        } else {
                            paint.setColorFilter(B(f(bitmap), H5));
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                            paint.setColorFilter(null);
                            long j7 = (min << 1) | 1;
                            LruCache lruCache = f24621R;
                            synchronized (lruCache) {
                                try {
                                    l2 = (L) lruCache.get(Long.valueOf(j7));
                                    if (l2 == null) {
                                        l2 = new L(min, true);
                                        lruCache.put(Long.valueOf(j7), l2);
                                    }
                                } finally {
                                }
                            }
                            if (l2.f24600a != null) {
                                canvas.drawPath(l2.f24601b, l2.f24603d);
                            }
                        }
                        canvas.setBitmap(null);
                        synchronized (obj) {
                            weakHashMap.put(bitmap, new J(createBitmap, 2, H5));
                        }
                        return createBitmap;
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                return bitmap;
            } finally {
            }
        }
    }

    public static int G(int i6) {
        int H5;
        if (i6 == f24667u) {
            H5 = f24667u;
        } else {
            H5 = H(i6);
        }
        int s4 = s(H5);
        return (Color.rgb(Math.min(255, Math.round((Color.red(H5) * 0.24f) + (Color.red(s4) * 0.76f))), Math.min(255, Math.round((Color.green(H5) * 0.24f) + (Color.green(s4) * 0.76f))), Math.min(255, Math.round((Color.blue(H5) * 0.24f) + (Color.blue(s4) * 0.76f)))) & 16777215) | 1476395008;
    }

    public static int H(int i6) {
        int i7;
        if (i6 != -1 && i6 != 0) {
            i7 = i6 | (-16777216);
        } else {
            i7 = -10508056;
        }
        J4.b bVar = f24663s;
        float[] fArr = (float[]) bVar.get();
        if (fArr == null) {
            fArr = new float[3];
            bVar.set(fArr);
        }
        Color.colorToHSV(i7, fArr);
        float f6 = fArr[0];
        float f7 = fArr[1];
        float f8 = fArr[2];
        if (f7 > f24634c) {
            f7 = Math.min(f24639f, (f7 * e) + f24636d);
        }
        float f9 = f24641h;
        if (f6 >= 42.0f && f6 <= 195.0f) {
            f9 -= Math.max(0.0f, 1.0f - (Math.abs(f6 - 115.0f) / 77.0f)) * 0.07f;
        }
        float max = Math.max(g, Math.min(f9, f8));
        fArr[1] = f7;
        fArr[2] = max;
        return Color.HSVToColor(255, fArr);
    }

    public static void I(Context context) {
        if (context != null) {
            try {
                SharedPreferences x2 = e5.b.x(context.getApplicationContext());
                int i6 = x2.getInt("color_icon_style", 1);
                if (i6 != 0 && i6 != 1 && i6 != 2 && i6 != 3) {
                    i6 = 1;
                }
                if (i6 == 3 && !AbstractC2180b.q()) {
                    i6 = 1;
                }
                int i7 = -10508056;
                int i8 = x2.getInt("color_tinted_app", -10508056);
                if (i8 != -1 && i8 != 0) {
                    i7 = i8;
                }
                int i9 = x2.getInt("color_tinted_hue_pos", 148);
                int i10 = x2.getInt("color_tinted_sat_pos", 88);
                boolean z5 = x2.getBoolean("dark_mode_auto", false);
                f24655o = i6;
                f24657p = z5;
                f24659q = o(context.getApplicationContext());
                f24661r = (-16777216) | i7;
                f24667u = H(f24661r);
                f24668v = Math.max(0, Math.min(256, i9));
                f24669w = Math.max(0, Math.min(255, i10));
                Context applicationContext = context.getApplicationContext();
                com.luutinhit.launcher6.ioslauncher.j.d(applicationContext);
                f24622S = android.support.v4.media.session.i.l(applicationContext, R.color.icon_dark_card_bg);
                f24623T = com.luutinhit.launcher6.ioslauncher.j.f18400c;
                f24624U = applicationContext.getResources().getDimension(R.dimen.icon_glass_stroke_width);
                f24625V = applicationContext.getResources().getDisplayMetrics().density;
                LruCache lruCache = f24611H;
                synchronized (lruCache) {
                    lruCache.evictAll();
                }
                synchronized (f24612I) {
                    f24613J.clear();
                }
                f24626W = android.support.v4.media.session.i.l(applicationContext, R.color.icon_dark_monochrome_fg);
                f24627X = b(f24626W);
                f24628Y = android.support.v4.media.session.i.l(applicationContext, R.color.icon_glass_fg_shadow);
                f24629Z = new PorterDuffColorFilter(f24628Y, PorterDuff.Mode.SRC_IN);
                f24631a0 = android.support.v4.media.session.i.l(applicationContext, R.color.icon_glass_dark_tint_overlay);
                f24633b0 = android.support.v4.media.session.i.l(applicationContext, R.color.icon_glass_light_veil);
                f24635c0 = android.support.v4.media.session.i.l(applicationContext, R.color.icon_glass_mini_light_top);
                f24637d0 = android.support.v4.media.session.i.l(applicationContext, R.color.icon_glass_mini_light_bottom);
                f24638e0 = android.support.v4.media.session.i.l(applicationContext, R.color.icon_glass_mini_dark_top);
                f0 = android.support.v4.media.session.i.l(applicationContext, R.color.icon_glass_mini_dark_bottom);
                f24653n = true;
                f24670x++;
                m(f24667u);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public static boolean J(ComponentName componentName) {
        if (componentName == null) {
            return false;
        }
        if (!f24630a.contains(componentName.getPackageName()) && !f24632b.contains(componentName.getClassName())) {
            return false;
        }
        return true;
    }

    public static boolean K() {
        if (!AbstractC2180b.q()) {
            return false;
        }
        int u4 = u();
        if (u4 != 3 && u4 != 2) {
            return false;
        }
        return true;
    }

    public static boolean L() {
        if (AbstractC2180b.q() && u() == 2) {
            return true;
        }
        return false;
    }

    public static int[] M(int i6) {
        int[] iArr;
        if (i6 <= 262144) {
            ThreadLocal threadLocal = f24606C;
            SoftReference softReference = (SoftReference) threadLocal.get();
            if (softReference != null) {
                iArr = (int[]) softReference.get();
            } else {
                iArr = null;
            }
            if (iArr != null && iArr.length >= i6) {
                return iArr;
            }
            int[] iArr2 = new int[i6];
            threadLocal.set(new SoftReference(iArr2));
            return iArr2;
        }
        return new int[i6];
    }

    public static void N() {
        f24623T = com.luutinhit.launcher6.ioslauncher.j.f18400c;
        LruCache lruCache = f24607D;
        synchronized (lruCache) {
            lruCache.evictAll();
        }
        LruCache lruCache2 = f24611H;
        synchronized (lruCache2) {
            lruCache2.evictAll();
        }
        LruCache lruCache3 = f24621R;
        synchronized (lruCache3) {
            lruCache3.evictAll();
        }
        synchronized (f24612I) {
            f24613J.clear();
        }
        f24670x++;
    }

    public static void O(Context context, int i6, int i7, int i8, int i9) {
        S(i6, i7, i8, i9);
        if (context != null) {
            try {
                e5.b.x(context.getApplicationContext()).edit().putInt("color_icon_style", f24655o).putInt("color_tinted_app", f24661r).putInt("color_tinted_hue_pos", f24668v).putInt("color_tinted_sat_pos", f24669w).apply();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public static void P(int i6, RunnableC1644r1 runnableC1644r1, ArrayList arrayList, boolean z5) {
        if (arrayList.isEmpty()) {
            if (runnableC1644r1 != null) {
                f24642h0.post(new H(i6, runnableC1644r1, 0));
            }
        } else {
            f24644i0.execute(new com.luutinhit.launcher6.ioslauncher.b(i6, runnableC1644r1, arrayList, z5));
        }
    }

    public static boolean Q(Context context) {
        boolean z5 = f24659q;
        boolean o5 = o(context);
        f24659q = o5;
        if (z5 != o5 && f24655o == 0 && f24657p) {
            f24670x++;
            return true;
        }
        return false;
    }

    public static void R(Context context, boolean z5) {
        boolean z6;
        if (z5) {
            f24659q = o(context);
        }
        if (f24657p != z5) {
            z6 = true;
        } else {
            z6 = false;
        }
        f24657p = z5;
        if (z6) {
            f24670x++;
        }
        if (context != null) {
            try {
                e5.b.x(context.getApplicationContext()).edit().putBoolean("dark_mode_auto", z5).apply();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public static void S(int i6, int i7, int i8, int i9) {
        int i10;
        if (i6 != 0 && i6 != 2) {
            if (i6 == 3 && AbstractC2180b.q()) {
                i6 = 3;
            } else {
                i6 = 1;
            }
        }
        if (i7 != -1 && i7 != 0) {
            i10 = i7 | (-16777216);
        } else {
            i10 = f24661r;
        }
        int H5 = H(i10);
        f24655o = i6;
        f24661r = i10;
        f24667u = H5;
        if (i8 >= 0) {
            f24668v = Math.max(0, Math.min(256, i8));
        }
        if (i9 >= 0) {
            f24669w = Math.max(0, Math.min(255, i9));
        }
        f24653n = true;
        f24670x++;
        if (i6 == 2) {
            m(H5);
        }
    }

    public static boolean T() {
        if (f24655o == 0) {
            if (!f24657p || f24659q) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void U() {
        synchronized (f24671y) {
            f24672z.clear();
        }
        synchronized (f24604A) {
            f24605B.clear();
        }
        LruCache lruCache = f24607D;
        synchronized (lruCache) {
            lruCache.evictAll();
        }
        synchronized (f24615L) {
            f24616M.clear();
        }
        synchronized (f24612I) {
            f24613J.clear();
        }
        synchronized (f24617N) {
            f24618O.clear();
        }
        LruCache lruCache2 = f24621R;
        synchronized (lruCache2) {
            lruCache2.evictAll();
        }
        LruCache lruCache3 = f24611H;
        synchronized (lruCache3) {
            lruCache3.evictAll();
        }
        f24606C.remove();
    }

    public static int a(int i6) {
        J4.b bVar = f24663s;
        float[] fArr = (float[]) bVar.get();
        if (fArr == null) {
            fArr = new float[3];
            bVar.set(fArr);
        }
        Color.colorToHSV(i6 | (-16777216), fArr);
        float f6 = fArr[1];
        if (f6 > 0.12f) {
            fArr[1] = Math.max(0.55f, Math.min(0.95f, f6 * 1.12f));
        }
        fArr[2] = Math.max(0.82f, Math.min(1.0f, fArr[2] * 1.15f));
        return Color.HSVToColor(255, fArr);
    }

    public static ColorMatrixColorFilter b(int i6) {
        float red = Color.red(i6);
        float green = Color.green(i6);
        float blue = Color.blue(i6);
        float f6 = (-(red - 28.0f)) / 255.0f;
        float f7 = (-(green - 28.0f)) / 255.0f;
        float f8 = (-(blue - 28.0f)) / 255.0f;
        return new ColorMatrixColorFilter(new float[]{f6 * 0.2126f, f6 * 0.7152f, f6 * 0.0722f, 0.0f, red, f7 * 0.2126f, f7 * 0.7152f, f7 * 0.0722f, 0.0f, green, 0.2126f * f8, 0.7152f * f8, f8 * 0.0722f, 0.0f, blue, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrixColorFilter c(int i6) {
        float red = Color.red(i6);
        float green = Color.green(i6);
        float blue = Color.blue(i6);
        float f6 = f24645j;
        float f7 = f24643i;
        float f8 = (red * f6) + f7;
        float f9 = (green * f6) + f7;
        float f10 = (f6 * blue) + f7;
        float f11 = red - f8;
        float f12 = f24649l;
        float f13 = (f11 * f12) / 255.0f;
        float f14 = green - f9;
        float f15 = (f14 * f12) / 255.0f;
        float f16 = blue - f10;
        float f17 = (f12 * f16) / 255.0f;
        float f18 = f24651m;
        return new ColorMatrixColorFilter(new float[]{f13 * 0.2126f, f13 * 0.7152f, f13 * 0.0722f, 0.0f, f8 - (f11 * f18), f15 * 0.2126f, f15 * 0.7152f, f15 * 0.0722f, 0.0f, f9 - (f14 * f18), 0.2126f * f17, 0.7152f * f17, f17 * 0.0722f, 0.0f, f10 - (f16 * f18), 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrixColorFilter d(int i6, boolean z5) {
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float red = Color.red(i6);
        float green = Color.green(i6);
        float blue = Color.blue(i6);
        float min = Math.min(255.0f, (red * 1.06f) + 26.0f);
        float min2 = Math.min(255.0f, (green * 1.06f) + 26.0f);
        float min3 = Math.min(255.0f, (1.06f * blue) + 26.0f);
        float f11 = 0.36f;
        if (z5) {
            f6 = 0.42f;
        } else {
            f6 = 0.36f;
        }
        float f12 = red * f6;
        if (z5) {
            f7 = 0.42f;
        } else {
            f7 = 0.36f;
        }
        float f13 = green * f7;
        if (z5) {
            f11 = 0.42f;
        }
        float f14 = blue * f11;
        if (z5) {
            f8 = (-(min - f12)) / 255.0f;
            f10 = (-(min2 - f13)) / 255.0f;
            f9 = (-(min3 - f14)) / 255.0f;
        } else {
            f8 = (min - f12) / 255.0f;
            float f15 = (min3 - f14) / 255.0f;
            min3 = f14;
            f9 = f15;
            min = f12;
            f10 = (min2 - f13) / 255.0f;
            min2 = f13;
        }
        return new ColorMatrixColorFilter(new float[]{f8 * 0.2126f, f8 * 0.7152f, f8 * 0.0722f, 0.0f, min, f10 * 0.2126f, f10 * 0.7152f, f10 * 0.0722f, 0.0f, min2, 0.2126f * f9, 0.7152f * f9, f9 * 0.0722f, 0.0f, min3, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public static ColorMatrixColorFilter e(int i6) {
        float red = Color.red(i6);
        float green = Color.green(i6);
        float blue = Color.blue(i6);
        float f6 = f24645j;
        float f7 = f24643i;
        float f8 = (red * f6) + f7;
        float f9 = (green * f6) + f7;
        float f10 = (f6 * blue) + f7;
        float f11 = f24647k;
        float f12 = (red - f8) * f11;
        float f13 = (green - f9) * f11;
        float f14 = (blue - f10) * f11;
        float f15 = (-f12) / 255.0f;
        float f16 = (-f13) / 255.0f;
        float f17 = (-f14) / 255.0f;
        return new ColorMatrixColorFilter(new float[]{f15 * 0.2126f, f15 * 0.7152f, f15 * 0.0722f, 0.0f, f8 + f12, f16 * 0.2126f, f16 * 0.7152f, f16 * 0.0722f, 0.0f, f9 + f13, 0.2126f * f17, 0.7152f * f17, f17 * 0.0722f, 0.0f, f10 + f14, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f(Bitmap bitmap) {
        int i6;
        float f6;
        float f7;
        float f8;
        int i7;
        float f9;
        int g5;
        int g6;
        int g7;
        Bitmap.Config config;
        if (bitmap == null || bitmap.isRecycled()) {
            return 1;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Bitmap.Config config2 = bitmap.getConfig();
            config = Bitmap.Config.HARDWARE;
            if (config2 == config) {
                return 1;
            }
        }
        synchronized (f24671y) {
            try {
                Integer num = (Integer) f24672z.get(bitmap);
                if (num != null) {
                    return num.intValue();
                }
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width <= 2 || height <= 2) {
                    return 1;
                }
                float f10 = width;
                int d6 = Up.d(0, f10, 0.16f);
                int i8 = width - 1;
                int min = Math.min(i8, Math.round(f10 * 0.84f));
                float f11 = height;
                int d7 = Up.d(0, f11, 0.16f);
                int i9 = height - 1;
                int min2 = Math.min(i9, Math.round(0.84f * f11));
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    i6 = 6;
                    if (i10 > 6) {
                        break;
                    }
                    float f12 = i10 / 6;
                    int round = Math.round(((min - d6) * f12) + d6);
                    int round2 = Math.round(((min2 - d7) * f12) + d7);
                    int g8 = g(bitmap.getPixel(round, d7));
                    if (g8 >= 0) {
                        i11++;
                        if (g8 == 0) {
                            i12++;
                        } else {
                            f9 = f10;
                            if (g8 == 2) {
                                i13++;
                            }
                            g5 = g(bitmap.getPixel(round, min2));
                            if (g5 >= 0) {
                                i11++;
                                if (g5 == 0) {
                                    i12++;
                                } else if (g5 == 2) {
                                    i13++;
                                }
                            }
                            if (i10 > 0 && i10 < 6) {
                                g6 = g(bitmap.getPixel(d6, round2));
                                if (g6 >= 0) {
                                    i11++;
                                    if (g6 == 0) {
                                        i12++;
                                    } else if (g6 == 2) {
                                        i13++;
                                    }
                                }
                                g7 = g(bitmap.getPixel(min, round2));
                                if (g7 < 0) {
                                    i11++;
                                    if (g7 == 0) {
                                        i12++;
                                    } else if (g7 == 2) {
                                        i13++;
                                    }
                                }
                            }
                            i10++;
                            f10 = f9;
                        }
                    }
                    f9 = f10;
                    g5 = g(bitmap.getPixel(round, min2));
                    if (g5 >= 0) {
                    }
                    if (i10 > 0) {
                        g6 = g(bitmap.getPixel(d6, round2));
                        if (g6 >= 0) {
                        }
                        g7 = g(bitmap.getPixel(min, round2));
                        if (g7 < 0) {
                        }
                    }
                    i10++;
                    f10 = f9;
                }
                float f13 = f10;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                while (i14 < i6) {
                    float f14 = i6 - 1.0f;
                    float f15 = 0.14f;
                    int min3 = Math.min(i9, Math.round((((i14 * 0.72f) / f14) + 0.14f) * f11));
                    int i18 = 0;
                    while (i18 < i6) {
                        int g9 = g(bitmap.getPixel(Math.min(i8, Math.round((((i18 * 0.72f) / f14) + f15) * f13)), min3));
                        if (g9 >= 0) {
                            i15++;
                            if (g9 == 0) {
                                i16++;
                            } else {
                                if (g9 == 2) {
                                    i17++;
                                }
                                i18++;
                                i6 = 6;
                                f15 = 0.14f;
                            }
                        }
                        i18++;
                        i6 = 6;
                        f15 = 0.14f;
                    }
                    i14++;
                    i6 = 6;
                }
                float f16 = 0.0f;
                if (i11 > 0) {
                    f6 = i12 / i11;
                } else {
                    f6 = 0.0f;
                }
                if (i11 > 0) {
                    f7 = i13 / i11;
                } else {
                    f7 = 0.0f;
                }
                if (i15 > 0) {
                    f8 = i16 / i15;
                } else {
                    f8 = 0.0f;
                }
                if (i15 > 0) {
                    f16 = i17 / i15;
                }
                if (f6 < 0.42f && f8 < 0.36f) {
                    if (f7 < 0.48f && f16 < 0.5f) {
                        i7 = 1;
                    } else {
                        i7 = 2;
                    }
                } else {
                    i7 = 0;
                }
                synchronized (f24671y) {
                    f24672z.put(bitmap, Integer.valueOf(i7));
                }
                return i7;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int g(int i6) {
        if (Color.alpha(i6) < 160) {
            return -1;
        }
        int red = Color.red(i6);
        int green = Color.green(i6);
        int blue = Color.blue(i6);
        int max = Math.max(red, Math.max(green, blue)) - Math.min(red, Math.min(green, blue));
        float f6 = (blue * 0.0722f) + (green * 0.7152f) + (red * 0.2126f);
        if (f6 >= 204.0f && max <= 42) {
            return 0;
        }
        if (f6 <= 64.0f && max <= 56) {
            return 2;
        }
        return 1;
    }

    public static void h() {
        if (u() != 0) {
            synchronized (f24604A) {
                f24605B.clear();
            }
            LruCache lruCache = f24607D;
            synchronized (lruCache) {
                lruCache.evictAll();
            }
            f24606C.remove();
        }
    }

    public static void i() {
        int u4 = u();
        boolean K5 = K();
        if (u4 != 3) {
            synchronized (f24615L) {
                f24616M.clear();
            }
        }
        if (u4 != 2) {
            synchronized (f24612I) {
                f24613J.clear();
            }
        }
        if (!K5) {
            synchronized (f24617N) {
                f24618O.clear();
            }
            LruCache lruCache = f24621R;
            synchronized (lruCache) {
                lruCache.evictAll();
            }
            LruCache lruCache2 = f24611H;
            synchronized (lruCache2) {
                lruCache2.evictAll();
            }
        }
    }

    public static void j(Canvas canvas, int i6, boolean z5) {
        long j6;
        L l2;
        if (i6 > 0 && AbstractC2180b.q()) {
            long j7 = i6 << 1;
            if (z5) {
                j6 = 1;
            } else {
                j6 = 0;
            }
            long j8 = j7 | j6;
            LruCache lruCache = f24621R;
            synchronized (lruCache) {
                try {
                    l2 = (L) lruCache.get(Long.valueOf(j8));
                    if (l2 == null) {
                        l2 = new L(i6, z5);
                        lruCache.put(Long.valueOf(j8), l2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Path path = l2.f24600a;
            if (path != null) {
                canvas.drawPath(path, l2.f24602c);
                canvas.drawPath(l2.f24601b, l2.f24603d);
            }
        }
    }

    public static void k(Canvas canvas, Rect rect, int i6) {
        K z5;
        Paint paint;
        PorterDuffColorFilter porterDuffColorFilter;
        int width = rect.width();
        int height = rect.height();
        if (width > 0 && height > 0 && Color.alpha(i6) != 0 && (z5 = z(width, height)) != null && !z5.f24598b.isRecycled() && (paint = (Paint) f24666t0.get()) != null) {
            synchronized (f24660q0) {
                try {
                    porterDuffColorFilter = f24664s0;
                    if (porterDuffColorFilter == null || f24662r0 != i6) {
                        porterDuffColorFilter = new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN);
                        f24662r0 = i6;
                        f24664s0 = porterDuffColorFilter;
                    }
                } finally {
                }
            }
            paint.setColorFilter(porterDuffColorFilter);
            canvas.drawBitmap(z5.f24598b, (Rect) null, rect, paint);
        }
    }

    public static void l(Context context) {
        if (!f24653n && context != null) {
            I(context);
        }
    }

    public static void m(int i6) {
        synchronized (f24646j0) {
            n(i6);
        }
    }

    public static void n(int i6) {
        if (f24650l0 && f24648k0 == i6) {
            return;
        }
        f24648k0 = i6;
        f24652m0 = e(i6);
        f24654n0 = c(i6);
        f24656o0 = d(i6, false);
        f24658p0 = d(i6, true);
        f24650l0 = true;
    }

    public static boolean o(Context context) {
        int i6;
        int i7;
        int i8;
        long j6;
        long j7;
        int[] iArr = (int[]) f24665t.get();
        if (iArr != null) {
            Object obj = com.luutinhit.weather.network.n.f20967a;
            if (iArr.length >= 2) {
                String id = TimeZone.getDefault().getID();
                if (com.luutinhit.weather.network.n.f20968b && id.equals(com.luutinhit.weather.network.n.f20971f)) {
                    if (com.luutinhit.weather.network.n.f20969c) {
                        iArr[0] = com.luutinhit.weather.network.n.f20970d;
                        iArr[1] = com.luutinhit.weather.network.n.e;
                        i6 = iArr[0];
                        i7 = iArr[1];
                    }
                } else {
                    synchronized (com.luutinhit.weather.network.n.f20977m) {
                        try {
                            CurrentResponse currentResponse = com.luutinhit.weather.network.n.f20978n;
                            if (currentResponse != null && currentResponse.getSys() != null) {
                                j6 = com.luutinhit.weather.network.n.f20978n.getSys().getSunrise();
                                j7 = com.luutinhit.weather.network.n.f20978n.getSys().getSunset();
                            } else {
                                j6 = 0;
                                j7 = 0;
                            }
                        } finally {
                        }
                    }
                    if ((j6 <= 0 || j7 <= 0) && context != null) {
                        try {
                            SharedPreferences o5 = com.luutinhit.weather.network.n.o(context.getApplicationContext());
                            j6 = o5.getLong("cached_sunrise_ms", 0L);
                            j7 = o5.getLong("cached_sunset_ms", 0L);
                        } catch (Throwable unused) {
                        }
                    }
                    if (j6 > 0 && j7 > 0) {
                        com.luutinhit.weather.network.n.c(j6, j7);
                        if (com.luutinhit.weather.network.n.f20969c) {
                            iArr[0] = com.luutinhit.weather.network.n.f20970d;
                            iArr[1] = com.luutinhit.weather.network.n.e;
                            i6 = iArr[0];
                            i7 = iArr[1];
                        }
                    }
                    synchronized (com.luutinhit.weather.network.n.f20967a) {
                        com.luutinhit.weather.network.n.f20968b = true;
                        com.luutinhit.weather.network.n.f20969c = false;
                        com.luutinhit.weather.network.n.f20971f = id;
                    }
                }
                Calendar calendar = Calendar.getInstance();
                i8 = calendar.get(12) + (calendar.get(11) * 60);
                if (i8 < i6 && i8 < i7) {
                    return false;
                }
            }
        }
        i6 = 360;
        i7 = 1080;
        Calendar calendar2 = Calendar.getInstance();
        i8 = calendar2.get(12) + (calendar2.get(11) * 60);
        return i8 < i6 ? true : true;
    }

    public static ColorMatrixColorFilter p(Bitmap bitmap) {
        if (u() != 2) {
            return null;
        }
        return B(f(bitmap), f24667u);
    }

    public static ColorMatrixColorFilter q(Bitmap bitmap, int i6) {
        return B(f(bitmap), H(i6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (r0 == r2) goto L146;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap r(Bitmap bitmap) {
        int i6;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        float f6;
        int i10;
        int i11;
        float f7;
        float f8;
        float f9;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        C2179a l2;
        Bitmap.Config config;
        if (bitmap == null || bitmap.isRecycled()) {
            return bitmap;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Bitmap.Config config2 = bitmap.getConfig();
            config = Bitmap.Config.HARDWARE;
        }
        if (AbstractC2180b.q() && (l2 = AbstractC2180b.l(bitmap)) != null && l2.a()) {
            return x(bitmap, l2);
        }
        if (f(bitmap) == 0) {
            synchronized (f24604A) {
                try {
                    Bitmap bitmap2 = (Bitmap) f24605B.get(bitmap);
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        return bitmap2;
                    }
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    if (width > 0 && height > 0) {
                        int i17 = width * height;
                        int[] M5 = M(i17);
                        try {
                            if (!bitmap.isRecycled()) {
                                bitmap.getPixels(M5, 0, width, 0, 0, width, height);
                                int red = Color.red(f24622S);
                                int green = Color.green(f24622S);
                                int blue = Color.blue(f24622S);
                                int i18 = (red << 16) | (green << 8) | blue;
                                float f10 = red;
                                float f11 = 255.0f - f10;
                                float f12 = green;
                                float f13 = 255.0f - f12;
                                float f14 = blue;
                                float f15 = 255.0f - f14;
                                int i19 = 0;
                                while (i19 < i17) {
                                    int i20 = M5[i19];
                                    int i21 = i20 >>> 24;
                                    if (i21 < 10) {
                                        i6 = i17;
                                        iArr = M5;
                                    } else {
                                        i6 = i17;
                                        int i22 = (i20 >> 16) & 255;
                                        iArr = M5;
                                        int i23 = (i20 >> 8) & 255;
                                        int i24 = i20 & 255;
                                        if (i22 >= 249 && i23 >= 249 && i24 >= 249) {
                                            iArr[i19] = (i21 << 24) | i18;
                                        } else {
                                            if (i22 >= i23) {
                                                if (i22 >= i24) {
                                                    i7 = i22;
                                                    if (i22 > i23) {
                                                        if (i22 <= i24) {
                                                            i8 = i7;
                                                            f6 = f10;
                                                            i9 = i22;
                                                            i10 = i8 - i9;
                                                            i11 = width;
                                                            int i25 = (i24 * 19) + (i23 * 183) + (i22 * 54);
                                                            int i26 = i25 >> 8;
                                                            f7 = f12;
                                                            f8 = 0.0f;
                                                            if (i10 > 16 && (i26 < 75 || i10 <= 12)) {
                                                                if (i26 <= 165) {
                                                                    int i27 = 245 - (i25 >> 10);
                                                                    if (i27 < 185) {
                                                                        i27 = 185;
                                                                    }
                                                                    int i28 = i27 + 2;
                                                                    if (i28 > 255) {
                                                                        i28 = 255;
                                                                    }
                                                                    iArr[i19] = (i27 << 8) | (i21 << 24) | (i27 << 16) | i28;
                                                                } else if (i26 >= 235) {
                                                                    iArr[i19] = (i21 << 24) | i18;
                                                                } else {
                                                                    float f16 = (235 - i26) * 0.014285714f;
                                                                    if (f16 < 0.0f) {
                                                                        f16 = 0.0f;
                                                                    } else if (f16 > 1.0f) {
                                                                        f16 = 1.0f;
                                                                    }
                                                                    float j6 = AbstractC1854a.j(f16, 2.0f, 3.0f, f16 * f16);
                                                                    float f17 = 1.0f - j6;
                                                                    float f18 = 245.0f - (i26 * 0.25f);
                                                                    if (f18 < 185.0f) {
                                                                        f18 = 185.0f;
                                                                    }
                                                                    float f19 = f18 * j6;
                                                                    int i29 = (int) ((f6 * f17) + f19 + 0.5f);
                                                                    int i30 = (int) ((f7 * f17) + f19 + 0.5f);
                                                                    int i31 = (int) (((f18 + 2.0f) * j6) + (f17 * f14) + 0.5f);
                                                                    if (i29 < 0) {
                                                                        i29 = 0;
                                                                        i16 = 255;
                                                                    } else {
                                                                        i16 = 255;
                                                                        if (i29 > 255) {
                                                                            i29 = 255;
                                                                        }
                                                                    }
                                                                    if (i30 < 0) {
                                                                        i30 = 0;
                                                                    } else if (i30 > i16) {
                                                                        i30 = 255;
                                                                    }
                                                                    if (i31 < 0) {
                                                                        i31 = 0;
                                                                    } else if (i31 > i16) {
                                                                        i31 = 255;
                                                                    }
                                                                    iArr[i19] = i31 | (i29 << 16) | (i21 << 24) | (i30 << 8);
                                                                }
                                                            } else {
                                                                f9 = (249 - i9) * 0.0076923077f;
                                                                if (f9 > 0.0f) {
                                                                    if (f9 >= 1.0f) {
                                                                        f8 = 1.0f;
                                                                    } else {
                                                                        f8 = AbstractC1854a.j(f9, 2.0f, 3.0f, f9 * f9);
                                                                    }
                                                                }
                                                                float f20 = 1.0f - f8;
                                                                i12 = (int) ((i22 - (f20 * f11)) + 0.5f);
                                                                i13 = (int) ((i23 - (f20 * f13)) + 0.5f);
                                                                i14 = (int) ((i24 - (f20 * f15)) + 0.5f);
                                                                if (i12 >= 0) {
                                                                    i12 = 0;
                                                                    i15 = 255;
                                                                } else {
                                                                    i15 = 255;
                                                                    if (i12 > 255) {
                                                                        i12 = 255;
                                                                    }
                                                                }
                                                                if (i13 >= 0) {
                                                                    i13 = 0;
                                                                } else if (i13 > i15) {
                                                                    i13 = 255;
                                                                }
                                                                if (i14 >= 0) {
                                                                    i14 = 0;
                                                                } else if (i14 > i15) {
                                                                    i14 = 255;
                                                                }
                                                                iArr[i19] = (i13 << 8) | (i12 << 16) | (i21 << 24) | i14;
                                                            }
                                                        }
                                                        i8 = i7;
                                                        f6 = f10;
                                                        i9 = i24;
                                                        i10 = i8 - i9;
                                                        i11 = width;
                                                        int i252 = (i24 * 19) + (i23 * 183) + (i22 * 54);
                                                        int i262 = i252 >> 8;
                                                        f7 = f12;
                                                        f8 = 0.0f;
                                                        if (i10 > 16) {
                                                        }
                                                        f9 = (249 - i9) * 0.0076923077f;
                                                        if (f9 > 0.0f) {
                                                        }
                                                        float f202 = 1.0f - f8;
                                                        i12 = (int) ((i22 - (f202 * f11)) + 0.5f);
                                                        i13 = (int) ((i23 - (f202 * f13)) + 0.5f);
                                                        i14 = (int) ((i24 - (f202 * f15)) + 0.5f);
                                                        if (i12 >= 0) {
                                                        }
                                                        if (i13 >= 0) {
                                                        }
                                                        if (i14 >= 0) {
                                                        }
                                                        iArr[i19] = (i13 << 8) | (i12 << 16) | (i21 << 24) | i14;
                                                    } else {
                                                        if (i23 <= i24) {
                                                            i8 = i7;
                                                            i9 = i23;
                                                            f6 = f10;
                                                            i10 = i8 - i9;
                                                            i11 = width;
                                                            int i2522 = (i24 * 19) + (i23 * 183) + (i22 * 54);
                                                            int i2622 = i2522 >> 8;
                                                            f7 = f12;
                                                            f8 = 0.0f;
                                                            if (i10 > 16) {
                                                            }
                                                            f9 = (249 - i9) * 0.0076923077f;
                                                            if (f9 > 0.0f) {
                                                            }
                                                            float f2022 = 1.0f - f8;
                                                            i12 = (int) ((i22 - (f2022 * f11)) + 0.5f);
                                                            i13 = (int) ((i23 - (f2022 * f13)) + 0.5f);
                                                            i14 = (int) ((i24 - (f2022 * f15)) + 0.5f);
                                                            if (i12 >= 0) {
                                                            }
                                                            if (i13 >= 0) {
                                                            }
                                                            if (i14 >= 0) {
                                                            }
                                                            iArr[i19] = (i13 << 8) | (i12 << 16) | (i21 << 24) | i14;
                                                        }
                                                        i8 = i7;
                                                        f6 = f10;
                                                        i9 = i24;
                                                        i10 = i8 - i9;
                                                        i11 = width;
                                                        int i25222 = (i24 * 19) + (i23 * 183) + (i22 * 54);
                                                        int i26222 = i25222 >> 8;
                                                        f7 = f12;
                                                        f8 = 0.0f;
                                                        if (i10 > 16) {
                                                        }
                                                        f9 = (249 - i9) * 0.0076923077f;
                                                        if (f9 > 0.0f) {
                                                        }
                                                        float f20222 = 1.0f - f8;
                                                        i12 = (int) ((i22 - (f20222 * f11)) + 0.5f);
                                                        i13 = (int) ((i23 - (f20222 * f13)) + 0.5f);
                                                        i14 = (int) ((i24 - (f20222 * f15)) + 0.5f);
                                                        if (i12 >= 0) {
                                                        }
                                                        if (i13 >= 0) {
                                                        }
                                                        if (i14 >= 0) {
                                                        }
                                                        iArr[i19] = (i13 << 8) | (i12 << 16) | (i21 << 24) | i14;
                                                    }
                                                }
                                                i7 = i24;
                                                if (i22 > i23) {
                                                }
                                            } else {
                                                if (i23 >= i24) {
                                                    i7 = i23;
                                                    if (i22 > i23) {
                                                    }
                                                }
                                                i7 = i24;
                                                if (i22 > i23) {
                                                }
                                            }
                                            i19++;
                                            i17 = i6;
                                            M5 = iArr;
                                            f10 = f6;
                                            width = i11;
                                            f12 = f7;
                                        }
                                    }
                                    f6 = f10;
                                    i11 = width;
                                    f7 = f12;
                                    i19++;
                                    i17 = i6;
                                    M5 = iArr;
                                    f10 = f6;
                                    width = i11;
                                    f12 = f7;
                                }
                                int i32 = width;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(M5, 0, i32, i32, height, Bitmap.Config.ARGB_8888);
                                    synchronized (f24604A) {
                                        f24605B.put(bitmap, createBitmap);
                                    }
                                    return createBitmap;
                                } catch (Throwable th) {
                                    th.getMessage();
                                    return bitmap;
                                }
                            }
                        } catch (Throwable th2) {
                            th2.getMessage();
                        }
                    }
                } finally {
                }
            }
        }
        return bitmap;
    }

    public static int s(int i6) {
        float red = Color.red(H(i6));
        float f6 = f24645j;
        float f7 = f24643i;
        return Color.rgb(Math.min(255, Math.round((red * f6) + f7)), Math.min(255, Math.round((Color.green(r5) * f6) + f7)), Math.min(255, Math.round((Color.blue(r5) * f6) + f7)));
    }

    public static Bitmap t(Bitmap bitmap) {
        Bitmap r5;
        if (bitmap != null && !bitmap.isRecycled() && u() == 0 && (r5 = r(bitmap)) != null) {
            return r5;
        }
        return bitmap;
    }

    public static int u() {
        if (f24655o == 0 && f24657p && !f24659q) {
            return 1;
        }
        return f24655o;
    }

    public static Bitmap v(Bitmap bitmap, boolean z5) {
        C2179a l2;
        Rect rect;
        Bitmap bitmap2;
        if (AbstractC2180b.q() && bitmap != null && !bitmap.isRecycled() && (l2 = AbstractC2180b.l(bitmap)) != null && l2.a()) {
            Object obj = f24615L;
            synchronized (obj) {
                try {
                    WeakHashMap weakHashMap = f24616M;
                    J j6 = (J) weakHashMap.get(bitmap);
                    if (j6 != null && j6.f24594a == 3 && j6.f24595b == z5 && (bitmap2 = j6.f24596c) != null && !bitmap2.isRecycled()) {
                        return j6.f24596c;
                    }
                    Bitmap bitmap3 = l2.f24720b;
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        if (width > 0 && height > 0) {
                            try {
                                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                                Canvas canvas = new Canvas(createBitmap);
                                K z6 = z(width, height);
                                J4.b bVar = f24640g0;
                                Paint paint = (Paint) bVar.get();
                                if (paint == null) {
                                    paint = new Paint(3);
                                    bVar.set(paint);
                                }
                                paint.setColorFilter(f24629Z);
                                float max = Math.max(1.0f, height * 0.014f);
                                J4.b bVar2 = f24610G;
                                Rect rect2 = (Rect) bVar2.get();
                                if (rect2 == null) {
                                    rect = new Rect();
                                    bVar2.set(rect);
                                } else {
                                    rect = rect2;
                                }
                                boolean z7 = false;
                                rect.set(0, 0, width, height);
                                canvas.save();
                                canvas.translate(0.0f, max);
                                canvas.drawBitmap(bitmap3, (Rect) null, rect, paint);
                                canvas.restore();
                                J4.b bVar3 = f24609F;
                                Paint paint2 = (Paint) bVar3.get();
                                if (paint2 == null) {
                                    paint2 = new Paint(3);
                                    bVar3.set(paint2);
                                }
                                int i6 = l2.f24719a;
                                if ((268435456 & i6) != 0) {
                                    z7 = true;
                                }
                                if (z7 && ((i6 >>> 26) & 3) == 2) {
                                    paint2.setColorFilter(new PorterDuffColorFilter(a((16777215 & i6) | (-16777216)), PorterDuff.Mode.SRC_IN));
                                } else if (l2.b() && z5 && ((l2.f24719a >>> 26) & 3) != 3) {
                                    paint2.setColorFilter(f24627X);
                                } else {
                                    paint2.setColorFilter(null);
                                }
                                canvas.drawBitmap(bitmap3, (Rect) null, rect, paint2);
                                paint2.setColorFilter(null);
                                if (z6 != null && !z6.f24598b.isRecycled()) {
                                    canvas.drawBitmap(z6.f24598b, 0.0f, 0.0f, f24614K);
                                }
                                canvas.setBitmap(null);
                                synchronized (obj) {
                                    weakHashMap.put(bitmap, new J(createBitmap, 3, z5 ? 1 : 0));
                                }
                                return createBitmap;
                            } catch (Throwable th) {
                                th.getMessage();
                                return null;
                            }
                        }
                    }
                } finally {
                }
            }
        }
        return null;
    }

    public static Bitmap w(Bitmap bitmap, boolean z5) {
        ColorMatrixColorFilter colorMatrixColorFilter;
        long j6;
        L l2;
        Bitmap bitmap2;
        if (AbstractC2180b.q() && bitmap != null && !bitmap.isRecycled()) {
            Object obj = f24617N;
            synchronized (obj) {
                try {
                    WeakHashMap weakHashMap = f24618O;
                    J j7 = (J) weakHashMap.get(bitmap);
                    if (j7 != null && j7.f24594a == 3 && j7.f24595b == z5 && (bitmap2 = j7.f24596c) != null && !bitmap2.isRecycled()) {
                        return j7.f24596c;
                    }
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    if (width > 0 && height > 0) {
                        try {
                            Bitmap v5 = v(bitmap, z5);
                            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            int min = Math.min(width, height);
                            J4.b bVar = f24609F;
                            Paint paint = (Paint) bVar.get();
                            if (paint == null) {
                                paint = new Paint(3);
                                bVar.set(paint);
                            }
                            if (v5 != null && !v5.isRecycled()) {
                                j(canvas, min, z5);
                                paint.setColorFilter(null);
                                canvas.drawBitmap(v5, 0.0f, 0.0f, paint);
                            } else {
                                if (f(bitmap) == 0) {
                                    colorMatrixColorFilter = FastBitmapDrawable.f16778J;
                                } else {
                                    colorMatrixColorFilter = null;
                                }
                                paint.setColorFilter(colorMatrixColorFilter);
                                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                                paint.setColorFilter(null);
                                long j8 = min << 1;
                                if (z5) {
                                    j6 = 1;
                                } else {
                                    j6 = 0;
                                }
                                long j9 = j8 | j6;
                                LruCache lruCache = f24621R;
                                synchronized (lruCache) {
                                    try {
                                        l2 = (L) lruCache.get(Long.valueOf(j9));
                                        if (l2 == null) {
                                            l2 = new L(min, z5);
                                            lruCache.put(Long.valueOf(j9), l2);
                                        }
                                    } finally {
                                    }
                                }
                                if (l2.f24600a != null) {
                                    canvas.drawPath(l2.f24601b, l2.f24603d);
                                }
                            }
                            canvas.setBitmap(null);
                            synchronized (obj) {
                                weakHashMap.put(bitmap, new J(createBitmap, 3, z5 ? 1 : 0));
                            }
                            return createBitmap;
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                    }
                    return bitmap;
                } finally {
                }
            }
        }
        return bitmap;
    }

    public static Bitmap x(Bitmap bitmap, C2179a c2179a) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Path y5;
        Paint paint;
        int i6 = c2179a.f24719a;
        int i7 = (i6 >>> 26) & 3;
        if (i7 == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (i7 == 3) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (i7 == 2 && (i6 & 268435456) != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        boolean z9 = c2179a.f24721c;
        if (z5 || z6 || z7 || z9) {
            Object obj = f24604A;
            synchronized (obj) {
                try {
                    WeakHashMap weakHashMap = f24605B;
                    Bitmap bitmap2 = (Bitmap) weakHashMap.get(bitmap);
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        return bitmap2;
                    }
                    Bitmap bitmap3 = c2179a.f24720b;
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        if (width > 0 && height > 0) {
                            try {
                                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                                Canvas canvas = new Canvas(createBitmap);
                                Path y6 = y(width, height);
                                if (width <= 0 || height <= 0 || (y5 = y(width, height)) == null) {
                                    z8 = z7;
                                } else {
                                    J4.b bVar = f24608E;
                                    Paint paint2 = (Paint) bVar.get();
                                    if (paint2 == null) {
                                        z8 = z7;
                                        paint = new Paint(1);
                                        paint.setStyle(Paint.Style.FILL);
                                        bVar.set(paint);
                                    } else {
                                        z8 = z7;
                                        paint = paint2;
                                    }
                                    paint.setColor(f24622S);
                                    canvas.drawPath(y5, paint);
                                }
                                J4.b bVar2 = f24609F;
                                Paint paint3 = (Paint) bVar2.get();
                                if (paint3 == null) {
                                    paint3 = new Paint(3);
                                    bVar2.set(paint3);
                                }
                                if ((z5 || z9) && c2179a.b()) {
                                    paint3.setColorFilter(f24627X);
                                } else if (z8) {
                                    paint3.setColorFilter(new PorterDuffColorFilter(a((c2179a.f24719a & 16777215) | (-16777216)), PorterDuff.Mode.SRC_IN));
                                } else {
                                    paint3.setColorFilter(null);
                                }
                                canvas.save();
                                if (y6 != null) {
                                    canvas.clipPath(y6);
                                }
                                if (bitmap3.getWidth() == width && bitmap3.getHeight() == height) {
                                    canvas.drawBitmap(bitmap3, 0.0f, 0.0f, paint3);
                                } else {
                                    J4.b bVar3 = f24610G;
                                    Rect rect = (Rect) bVar3.get();
                                    if (rect == null) {
                                        rect = new Rect();
                                        bVar3.set(rect);
                                    }
                                    rect.set(0, 0, width, height);
                                    canvas.drawBitmap(bitmap3, (Rect) null, rect, paint3);
                                }
                                paint3.setColorFilter(null);
                                canvas.restore();
                                canvas.setBitmap(null);
                                synchronized (obj) {
                                    weakHashMap.put(bitmap, createBitmap);
                                }
                                return createBitmap;
                            } catch (Throwable th) {
                                th.getMessage();
                            }
                        }
                    }
                } finally {
                }
            }
        }
        return bitmap;
    }

    public static Path y(int i6, int i7) {
        long j6 = (i6 << 32) | (i7 & 4294967295L);
        LruCache lruCache = f24607D;
        synchronized (lruCache) {
            try {
                Path path = (Path) lruCache.get(Long.valueOf(j6));
                if (path != null) {
                    return path;
                }
                Path e4 = com.luutinhit.launcher6.ioslauncher.j.e(i6, i7);
                if (e4 != null) {
                    lruCache.put(Long.valueOf(j6), e4);
                }
                return e4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static K z(int i6, int i7) {
        if (i6 > 0 && i7 > 0) {
            long j6 = (i6 << 32) | (i7 & 4294967295L);
            LruCache lruCache = f24611H;
            synchronized (lruCache) {
                try {
                    K k5 = (K) lruCache.get(Long.valueOf(j6));
                    if (k5 != null && !k5.f24598b.isRecycled()) {
                        return k5;
                    }
                    float min = Math.min(i6, i7);
                    K k6 = new K(i6, Math.max(2.0f, Math.min(min * 0.06f, Math.max(Math.max(1.5f, f24625V * 0.55f) + f24624U, 0.026f * min))), i7);
                    lruCache.put(Long.valueOf(j6), k6);
                    return k6;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return null;
    }
}
