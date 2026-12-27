package com.luutinhit.launcher6.ioslauncher;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.LruCache;
import m3.w;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final Path f18398a = new Path();

    /* renamed from: b, reason: collision with root package name */
    public static final LruCache f18399b = new LruCache(32);

    /* renamed from: c, reason: collision with root package name */
    public static volatile float f18400c = 0.45f;

    /* renamed from: d, reason: collision with root package name */
    public static volatile int f18401d = 45;
    public static volatile int e = 1;

    /* renamed from: f, reason: collision with root package name */
    public static volatile boolean f18402f = false;
    public static float g = -1.0f;

    /* renamed from: h, reason: collision with root package name */
    public static float f18403h = -1.0f;

    /* renamed from: i, reason: collision with root package name */
    public static float f18404i = -1.0f;

    /* renamed from: j, reason: collision with root package name */
    public static Path f18405j;

    public static void a(Path path, float f6, float f7, float f8) {
        if (f6 > 0.0f && f7 > 0.0f && !Float.isNaN(f6) && !Float.isNaN(f7)) {
            float max = Math.max(0.0f, Math.min(1.0f, f8));
            if (max <= 0.001f) {
                path.reset();
                path.addRect(0.0f, 0.0f, f6, f7, Path.Direction.CW);
                return;
            } else if (max >= 0.995f) {
                path.reset();
                path.addOval(0.0f, 0.0f, f6, f7, Path.Direction.CW);
                return;
            } else {
                float min = Math.min(f6, f7) * 0.5f * max;
                w.b(path, 0.0f, 0.0f, f6, f7, min, min);
                return;
            }
        }
        path.reset();
    }

    public static void b(Canvas canvas, float f6, float f7, Paint paint) {
        if (canvas != null && f6 > 0.0f && f7 > 0.0f) {
            canvas.drawPath(e(f6, f7), paint);
        }
    }

    public static void c(Canvas canvas, RectF rectF, float f6, float f7, float f8, Paint paint) {
        Path path;
        Paint paint2;
        float f9;
        if (canvas != null && rectF != null && f7 > 0.0f && f8 > 0.0f) {
            int save = canvas.save();
            float f10 = 0;
            canvas.translate(rectF.left + f10, rectF.top + f10);
            synchronized (j.class) {
                if (f7 > 0.0f && f8 > 0.0f) {
                    try {
                        if (!Float.isNaN(f7) && !Float.isNaN(f8)) {
                            float min = Math.min(f7, f8) * 0.5f;
                            if (f6 >= 0.0f) {
                                f9 = Math.min(f6, min);
                            } else {
                                f9 = 0.8f * min;
                            }
                            float f11 = f9;
                            if (f18405j != null && g == f7 && f18403h == f8 && Math.abs(f18404i - f11) < 0.25f) {
                                path = f18405j;
                                paint2 = paint;
                            } else {
                                Path path2 = new Path();
                                w.b(path2, 0.0f, 0.0f, f7, f8, f11, f11);
                                g = f7;
                                f18403h = f8;
                                f18404i = f11;
                                f18405j = path2;
                                paint2 = paint;
                                path = path2;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                path = f18398a;
                paint2 = paint;
            }
            canvas.drawPath(path, paint2);
            canvas.restoreToCount(save);
        }
    }

    public static void d(Context context) {
        if (!f18402f && context != null) {
            g(context);
        }
    }

    public static synchronized Path e(float f6, float f7) {
        synchronized (j.class) {
            if (f6 > 0.0f && f7 > 0.0f) {
                if (!Float.isNaN(f6) && !Float.isNaN(f7)) {
                    long floatToRawIntBits = (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f7) & 4294967295L);
                    LruCache lruCache = f18399b;
                    Path path = (Path) lruCache.get(Long.valueOf(floatToRawIntBits));
                    if (path != null) {
                        return path;
                    }
                    Path path2 = new Path();
                    a(path2, f6, f7, f18400c);
                    lruCache.put(Long.valueOf(floatToRawIntBits), path2);
                    return path2;
                }
            }
            return f18398a;
        }
    }

    public static float f(int i6) {
        return Math.max(0, Math.min(100, i6)) / 100.0f;
    }

    public static void g(Context context) {
        float f6;
        if (context != null) {
            try {
                SharedPreferences x2 = e5.b.x(context.getApplicationContext());
                int i6 = 45;
                if (x2.contains("preference_icon_corner_radius_percent")) {
                    i6 = x2.getInt("preference_icon_corner_radius_percent", 45);
                } else if (x2.contains("preference_icon_corner_radius_dp")) {
                    int max = Math.max(0, Math.min(28, x2.getInt("preference_icon_corner_radius_dp", 13)));
                    if (max == 13) {
                        f6 = 0.45f;
                    } else {
                        f6 = max / 28.0f;
                    }
                    i6 = Math.round(Math.max(0.0f, Math.min(1.0f, f6)) * 100.0f);
                }
                h(i6);
                f18402f = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static void h(int i6) {
        int max = Math.max(0, Math.min(100, i6));
        float f6 = max / 100.0f;
        synchronized (j.class) {
            if (f18401d == max && Math.abs(f18400c - f6) < 5.0E-4f) {
                return;
            }
            f18401d = max;
            f18400c = f6;
            e++;
            f18399b.evictAll();
        }
    }
}
