package w3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.util.WeakHashMap;

/* renamed from: w3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2180b {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f24722a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f24723b = new WeakHashMap(64);

    /* JADX WARN: Code restructure failed: missing block: B:69:0x015c, code lost:
    
        if (r3[1] < 0.35f) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(Drawable drawable, boolean z5) {
        int i6;
        int i7;
        int i8;
        if (drawable == null) {
            return 83886079;
        }
        if (drawable instanceof ColorDrawable) {
            return c(((ColorDrawable) drawable).getColor());
        }
        Bitmap createBitmap = Bitmap.createBitmap(24, 24, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(createBitmap);
            Rect rect = new Rect(drawable.getBounds());
            if (z5) {
                i6 = Math.round(6.0f);
            } else {
                i6 = 0;
            }
            int i9 = -i6;
            int i10 = i6 + 24;
            drawable.setBounds(i9, i9, i10, i10);
            drawable.draw(canvas);
            drawable.setBounds(rect);
            canvas.setBitmap(null);
            int i11 = 576;
            int[] iArr = new int[576];
            createBitmap.getPixels(iArr, 0, 24, 0, 0, 24, 24);
            float[] fArr = new float[3];
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            long j6 = 0;
            long j7 = 0;
            long j8 = 0;
            while (true) {
                i7 = 16;
                if (i14 >= i11) {
                    break;
                }
                int i16 = iArr[i14];
                if (((i16 >>> 24) & 255) >= 16) {
                    int i17 = (i16 >>> 16) & 255;
                    int i18 = (i16 >>> 8) & 255;
                    int i19 = i16 & 255;
                    int i20 = i12;
                    j6 += i17;
                    j7 += i18;
                    j8 += i19;
                    i15++;
                    Color.RGBToHSV(i17, i18, i19, fArr);
                    float f6 = (i19 * 0.0722f) + (i18 * 0.7152f) + (i17 * 0.2126f);
                    if (f6 >= 205.0f && fArr[1] < 0.2f) {
                        i13++;
                    } else if (f6 <= 68.0f) {
                        i12 = i20 + 1;
                    }
                    i12 = i20;
                }
                i14++;
                i11 = 576;
            }
            int i21 = i12;
            if (i15 == 0) {
                createBitmap.recycle();
                return 83886079;
            }
            long j9 = i15;
            int i22 = (int) (j6 / j9);
            int i23 = (int) (j7 / j9);
            int i24 = (int) (j8 / j9);
            int i25 = ((i22 & 255) << 16) | ((i23 & 255) << 8) | (i24 & 255);
            long j10 = 0;
            int i26 = 0;
            while (i26 < 576) {
                int i27 = iArr[i26];
                if (((i27 >>> 24) & 255) >= i7) {
                    int i28 = ((i27 >>> 16) & 255) - i22;
                    int i29 = ((i27 >>> 8) & 255) - i23;
                    int i30 = (i27 & 255) - i24;
                    int i31 = i30 * i30;
                    j10 += i31 + (i29 * i29) + (i28 * i28);
                }
                i26++;
                i7 = 16;
            }
            float sqrt = (float) Math.sqrt(j10 / i15);
            float f7 = i15;
            float f8 = i21 / f7;
            if (i13 / f7 < 0.7f) {
                if (f8 < 0.7f) {
                    if (sqrt <= 72.0f) {
                        Color.RGBToHSV(i22, i23, i24, fArr);
                        float f9 = (i24 * 0.0722f) + (i23 * 0.7152f) + (i22 * 0.2126f);
                        if (f9 < 200.0f || fArr[1] >= 0.22f) {
                            if (f9 <= 62.0f) {
                            }
                            i8 = 2;
                        }
                    } else {
                        i8 = 0;
                    }
                    int i32 = (i25 & 16777215) | (i8 << 26);
                    createBitmap.recycle();
                    return i32;
                }
                i8 = 3;
                int i322 = (i25 & 16777215) | (i8 << 26);
                createBitmap.recycle();
                return i322;
            }
            i8 = 1;
            int i3222 = (i25 & 16777215) | (i8 << 26);
            createBitmap.recycle();
            return i3222;
        } catch (Throwable th) {
            createBitmap.recycle();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0079, code lost:
    
        if (((r2 * r2) + (r0 * r0)) > r12) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007c, code lost:
    
        r23 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008e, code lost:
    
        r2 = r26.getPixel(r1, r14);
        r15 = r15 + 1;
        r0 = (r2 >>> 24) & 255;
        r24 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x009c, code lost:
    
        if (r0 >= 24) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009e, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a3, code lost:
    
        if (r0 < 160) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a5, code lost:
    
        r11 = r11 + 1;
        r0 = (r2 >>> 16) & 255;
        r1 = (r2 >>> 8) & 255;
        r2 = r2 & 255;
        android.graphics.Color.RGBToHSV(r0, r1, r2, r13);
        r2 = (r2 * 0.0722f) + ((r1 * 0.7152f) + (r0 * 0.2126f));
        r0 = r13[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00cf, code lost:
    
        if (r0 <= 0.28f) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d5, code lost:
    
        if (r2 <= 36.0f) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d7, code lost:
    
        r19 = r19 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00de, code lost:
    
        if (r2 < 205.0f) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e5, code lost:
    
        if (r0 > 0.18f) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e7, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ee, code lost:
    
        if (r2 > 72.0f) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f4, code lost:
    
        if (r0 > 0.25f) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f6, code lost:
    
        r20 = r20 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0089, code lost:
    
        r24 = r1;
        r23 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0087, code lost:
    
        if (java.lang.Math.max(r0, r2) > r8) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0158 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Z0.h b(Bitmap bitmap) {
        float f6;
        int i6;
        int i7;
        boolean z5;
        boolean z6;
        int i8;
        float f7;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            int max = Math.max(1, Math.min(width, height) / 36);
            float f8 = width * 0.5f;
            float f9 = height * 0.5f;
            float min = Math.min(width, height) * 0.225f;
            float f10 = f8 - min;
            float f11 = f9 - min;
            float f12 = min - 2.0f;
            if (f12 > 0.0f) {
                f6 = f12 * f12;
            } else {
                f6 = 0.0f;
            }
            float[] fArr = new float[3];
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (i12 < height) {
                float abs = Math.abs((i12 + 0.5f) - f9) - f11;
                int i16 = height;
                int i17 = 0;
                while (i17 < width) {
                    int i18 = width;
                    float abs2 = Math.abs((i17 + 0.5f) - f8) - f10;
                    if (abs2 > 0.0f && abs > 0.0f) {
                    }
                    i17 = i8 + max;
                    width = i18;
                    abs = f7;
                }
                i12 += max;
                height = i16;
            }
            if (i13 == 0) {
                return new Z0.h(false, false, false);
            }
            float f13 = i13;
            float f14 = i10 / f13;
            float f15 = i11;
            float f16 = f15 / f13;
            if (f14 >= 0.1f && f16 >= 0.008f) {
                if (i11 > 0 && f16 <= 0.72f && i9 / f15 >= 0.82f) {
                    i6 = i14;
                    if (i6 / f15 <= 0.08f) {
                        i7 = i15;
                        if (i7 / f15 <= 0.04f) {
                            z5 = true;
                            if (z5 && i11 > 0 && f16 <= 0.72f && i7 / f15 >= 0.82f && i6 / f15 <= 0.08f && i9 / f15 <= 0.04f) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            return new Z0.h(true, z5, z6);
                        }
                        z5 = false;
                        if (z5) {
                        }
                        z6 = false;
                        return new Z0.h(true, z5, z6);
                    }
                } else {
                    i6 = i14;
                }
                i7 = i15;
                z5 = false;
                if (z5) {
                }
                z6 = false;
                return new Z0.h(true, z5, z6);
            }
            return new Z0.h(false, false, false);
        }
        return new Z0.h(false, false, false);
    }

    public static int c(int i6) {
        int red = Color.red(i6);
        int green = Color.green(i6);
        int blue = Color.blue(i6);
        int i7 = i6 & 16777215;
        int i8 = 3;
        float[] fArr = new float[3];
        Color.RGBToHSV(red, green, blue, fArr);
        float f6 = (blue * 0.0722f) + (green * 0.7152f) + (red * 0.2126f);
        if (f6 >= 205.0f && fArr[1] < 0.2f) {
            i8 = 1;
        } else if (f6 > 64.0f || fArr[1] >= 0.35f) {
            i8 = 2;
        }
        return i7 | (i8 << 26);
    }

    public static void d() {
        synchronized (f24722a) {
            f24723b.clear();
        }
    }

    public static byte[] e(Bitmap bitmap) {
        if (q() && bitmap != null && !bitmap.isRecycled()) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((bitmap.getWidth() * bitmap.getHeight()) / 2);
                if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
                    return byteArrayOutputStream.toByteArray();
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return null;
    }

    public static Bitmap f(byte[] bArr) {
        if (q() && bArr != null && bArr.length != 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2179a g(Drawable drawable, int i6) {
        Drawable foreground;
        Drawable background;
        int i7;
        int i8;
        int i9;
        C2179a u4;
        int i10;
        int i11 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            foreground = androidx.appcompat.app.p.h(drawable).getForeground();
            background = androidx.appcompat.app.p.h(drawable).getBackground();
            if (foreground == null) {
                return new C2179a(null, 16777216, false);
            }
            Bitmap createBitmap = Bitmap.createBitmap(i6, i6, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            float f6 = i6;
            Path e = com.luutinhit.launcher6.ioslauncher.j.e(f6, f6);
            canvas.save();
            if (!e.isEmpty()) {
                canvas.clipPath(e);
            }
            int round = Math.round(f6 * 0.25f);
            Rect rect = new Rect(foreground.getBounds());
            int i12 = -round;
            int i13 = i6 + round;
            foreground.setBounds(i12, i12, i13, i13);
            foreground.draw(canvas);
            foreground.setBounds(rect);
            canvas.restore();
            canvas.setBitmap(null);
            Z0.h b2 = b(createBitmap);
            if (!b2.f4221a) {
                C2179a u5 = u(createBitmap);
                if (u5 != null) {
                    return u5;
                }
                createBitmap.recycle();
                return new C2179a(null, 16777216, false);
            }
            int a6 = a(background, true);
            if (((a6 >>> 26) & 3) != 0) {
                int width = createBitmap.getWidth();
                int height = createBitmap.getHeight();
                int i14 = width * height;
                if (width >= 16 && height >= 16 && i14 <= 262144) {
                    int i15 = (a6 >>> 16) & 255;
                    int i16 = (a6 >>> 8) & 255;
                    int i17 = a6 & 255;
                    int[] iArr = new int[i14];
                    createBitmap.getPixels(iArr, 0, width, 0, 0, width, height);
                    int i18 = -1;
                    int i19 = width;
                    int i20 = height;
                    int i21 = 0;
                    int i22 = -1;
                    int i23 = 0;
                    while (i23 < height) {
                        int i24 = i23 * width;
                        int i25 = i21;
                        int i26 = 0;
                        while (i26 < width) {
                            int i27 = i24 + i26;
                            int i28 = a6;
                            int i29 = iArr[i27];
                            int i30 = i11;
                            int[] iArr2 = iArr;
                            if (((i29 >>> 24) & 255) >= 180) {
                                if (i26 < i19) {
                                    i19 = i26;
                                }
                                if (i26 > i18) {
                                    i18 = i26;
                                }
                                if (i23 < i20) {
                                    i20 = i23;
                                }
                                if (i23 > i22) {
                                    i22 = i23;
                                }
                                if (i26 == 0 || i26 == width - 1 || i23 == 0 || i23 == height - 1 || ((iArr2[i27 - 1] >>> 24) & 255) < 180 || ((iArr2[i27 + 1] >>> 24) & 255) < 180 || ((iArr2[i27 - width] >>> 24) & 255) < 180 || ((iArr2[i27 + width] >>> 24) & 255) < 180) {
                                    i10 = i25 + 1;
                                    if (t(i29, i15, i16, i17) <= 1600) {
                                        i30++;
                                    }
                                    i26++;
                                    i25 = i10;
                                    a6 = i28;
                                    i11 = i30;
                                    iArr = iArr2;
                                }
                            }
                            i10 = i25;
                            i26++;
                            i25 = i10;
                            a6 = i28;
                            i11 = i30;
                            iArr = iArr2;
                        }
                        i23++;
                        i21 = i25;
                    }
                    i7 = a6;
                    if (i21 >= 32 && i18 >= i19 && i22 >= i20) {
                        float f7 = ((i18 - i19) + 1) / width;
                        float f8 = ((i22 - i20) + 1) / height;
                        if (f7 >= 0.55f && f8 >= 0.55f && i11 / i21 >= 0.85f && (u4 = u(createBitmap)) != null) {
                            return u4;
                        }
                    }
                    int i31 = i7 | 50331648;
                    if (!b2.f4222b) {
                        i8 = 268435456;
                    } else {
                        i8 = 0;
                    }
                    int i32 = i31 | i8;
                    if (!b2.f4223c) {
                        i9 = 536870912;
                    } else {
                        i9 = 0;
                    }
                    return new C2179a(createBitmap, i9 | i32, false);
                }
            }
            i7 = a6;
            int i312 = i7 | 50331648;
            if (!b2.f4222b) {
            }
            int i322 = i312 | i8;
            if (!b2.f4223c) {
            }
            return new C2179a(createBitmap, i9 | i322, false);
        }
        return new C2179a(null, 16777216, false);
    }

    public static C2179a h(Drawable drawable, Bitmap bitmap, int i6) {
        if (!q() || drawable == null || i6 <= 0) {
            return null;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26 && androidx.appcompat.app.p.x(drawable)) {
                return g(drawable, i6);
            }
            if (drawable instanceof LayerDrawable) {
                C2179a i7 = i((LayerDrawable) drawable, i6);
                if (i7.a()) {
                    return i7;
                }
            }
            if (bitmap != null && !bitmap.isRecycled()) {
                return k(bitmap, i6);
            }
            return j(drawable, i6);
        } catch (Throwable th) {
            th.getMessage();
            return new C2179a(null, 16777216, false);
        }
    }

    public static C2179a i(LayerDrawable layerDrawable, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int layerInsetLeft;
        int layerInsetTop;
        int layerInsetRight;
        int layerInsetBottom;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        if (numberOfLayers < 2) {
            return new C2179a(null, 16777216, false);
        }
        Drawable drawable = layerDrawable.getDrawable(0);
        if (!(drawable instanceof GradientDrawable) && !(drawable instanceof ColorDrawable) && !(drawable instanceof ShapeDrawable)) {
            return new C2179a(null, 16777216, false);
        }
        Bitmap createBitmap = Bitmap.createBitmap(i6, i6, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float f6 = i6;
        Path e = com.luutinhit.launcher6.ioslauncher.j.e(f6, f6);
        canvas.save();
        if (!e.isEmpty()) {
            canvas.clipPath(e);
        }
        for (int i13 = 1; i13 < numberOfLayers; i13++) {
            Drawable drawable2 = layerDrawable.getDrawable(i13);
            if (drawable2 != null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    layerInsetLeft = layerDrawable.getLayerInsetLeft(i13);
                    i9 = Math.max(0, layerInsetLeft);
                    layerInsetTop = layerDrawable.getLayerInsetTop(i13);
                    i10 = Math.max(0, layerInsetTop);
                    layerInsetRight = layerDrawable.getLayerInsetRight(i13);
                    i11 = Math.max(0, layerInsetRight);
                    layerInsetBottom = layerDrawable.getLayerInsetBottom(i13);
                    i12 = Math.max(0, layerInsetBottom);
                } else {
                    i9 = 0;
                    i10 = 0;
                    i11 = 0;
                    i12 = 0;
                }
                int i14 = i6 / 3;
                int min = Math.min(i9, i14);
                int min2 = Math.min(i10, i14);
                int min3 = Math.min(i11, i14);
                int min4 = Math.min(i12, i14);
                Rect rect = new Rect(drawable2.getBounds());
                drawable2.setBounds(min, min2, i6 - min3, i6 - min4);
                drawable2.draw(canvas);
                drawable2.setBounds(rect);
            }
        }
        canvas.restore();
        canvas.setBitmap(null);
        Z0.h b2 = b(createBitmap);
        if (!b2.f4221a) {
            createBitmap.recycle();
            return new C2179a(null, 16777216, false);
        }
        int a6 = a(drawable, false) | 50331648;
        if (b2.f4222b) {
            i7 = 268435456;
        } else {
            i7 = 0;
        }
        int i15 = a6 | i7;
        if (b2.f4223c) {
            i8 = 536870912;
        } else {
            i8 = 0;
        }
        return new C2179a(createBitmap, i8 | i15, false);
    }

    public static C2179a j(Drawable drawable, int i6) {
        int i7;
        int i8;
        Bitmap createBitmap = Bitmap.createBitmap(i6, i6, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float f6 = i6;
        Path e = com.luutinhit.launcher6.ioslauncher.j.e(f6, f6);
        canvas.save();
        if (!e.isEmpty()) {
            canvas.clipPath(e);
        }
        Rect rect = new Rect(drawable.getBounds());
        drawable.setBounds(0, 0, i6, i6);
        drawable.draw(canvas);
        drawable.setBounds(rect);
        canvas.restore();
        canvas.setBitmap(null);
        Z0.h b2 = b(createBitmap);
        if (b2.f4221a && o(createBitmap)) {
            if (b2.f4222b) {
                i7 = 268435456;
            } else {
                i7 = 0;
            }
            int i9 = i7 | 134217727;
            if (b2.f4223c) {
                i8 = 536870912;
            } else {
                i8 = 0;
            }
            return new C2179a(createBitmap, i9 | i8, false);
        }
        C2179a u4 = u(createBitmap);
        if (u4 != null) {
            return u4;
        }
        createBitmap.recycle();
        return new C2179a(null, 16777216, false);
    }

    public static C2179a k(Bitmap bitmap, int i6) {
        int i7;
        int i8;
        Bitmap createBitmap = Bitmap.createBitmap(i6, i6, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float f6 = i6;
        Path e = com.luutinhit.launcher6.ioslauncher.j.e(f6, f6);
        canvas.save();
        if (!e.isEmpty()) {
            canvas.clipPath(e);
        }
        canvas.drawBitmap(bitmap, (Rect) null, new Rect(0, 0, i6, i6), (Paint) null);
        canvas.restore();
        canvas.setBitmap(null);
        Z0.h b2 = b(createBitmap);
        if (b2.f4221a && o(createBitmap)) {
            if (b2.f4222b) {
                i7 = 268435456;
            } else {
                i7 = 0;
            }
            int i9 = i7 | 134217727;
            if (b2.f4223c) {
                i8 = 536870912;
            } else {
                i8 = 0;
            }
            return new C2179a(createBitmap, i8 | i9, false);
        }
        C2179a u4 = u(createBitmap);
        if (u4 != null) {
            return u4;
        }
        createBitmap.recycle();
        return new C2179a(null, 16777216, false);
    }

    public static C2179a l(Bitmap bitmap) {
        Bitmap bitmap2;
        if (!q() || bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        synchronized (f24722a) {
            try {
                WeakHashMap weakHashMap = f24723b;
                C2179a c2179a = (C2179a) weakHashMap.get(bitmap);
                if (c2179a != null && (bitmap2 = c2179a.f24720b) != null && bitmap2.isRecycled()) {
                    weakHashMap.remove(bitmap);
                    return null;
                }
                return c2179a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean m(byte[] bArr, int i6, int i7, int i8, int i9, byte b2) {
        int min = Math.min(i9 - 1, i7 + 1);
        int max = Math.max(0, i6 - 1);
        int min2 = Math.min(i8 - 1, i6 + 1);
        for (int max2 = Math.max(0, i7 - 1); max2 <= min; max2++) {
            int i10 = max2 * i8;
            for (int i11 = max; i11 <= min2; i11++) {
                if ((i11 != i6 || max2 != i7) && bArr[i10 + i11] == b2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean n(Drawable drawable) {
        Drawable foreground;
        if (Build.VERSION.SDK_INT >= 26 && androidx.appcompat.app.p.x(drawable)) {
            foreground = androidx.appcompat.app.p.h(drawable).getForeground();
            if (foreground != null) {
                if (foreground instanceof ColorDrawable) {
                    if (Color.alpha(((ColorDrawable) foreground).getColor()) < 24) {
                    }
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                    try {
                        Canvas canvas = new Canvas(createBitmap);
                        int round = Math.round(4.0f);
                        Rect rect = new Rect(foreground.getBounds());
                        int i6 = -round;
                        int i7 = round + 16;
                        foreground.setBounds(i6, i6, i7, i7);
                        foreground.draw(canvas);
                        foreground.setBounds(rect);
                        canvas.setBitmap(null);
                        int[] iArr = new int[256];
                        createBitmap.getPixels(iArr, 0, 16, 0, 0, 16, 16);
                        for (int i8 = 0; i8 < 256; i8++) {
                            if (((iArr[i8] >>> 24) & 255) >= 24) {
                                createBitmap.recycle();
                                return false;
                            }
                        }
                        createBitmap.recycle();
                        return true;
                    } catch (Throwable unused) {
                        createBitmap.recycle();
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean o(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width < 8 || height < 8) {
            return false;
        }
        int max = Math.max(1, Math.min(width, height) / 14);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 <= 16; i8++) {
            float f6 = i8 / 16;
            float f7 = max;
            int i9 = width - 1;
            int i10 = max * 2;
            int round = Math.round(((i9 - i10) * f6) + f7);
            int i11 = height - 1;
            int round2 = Math.round(((i11 - i10) * f6) + f7);
            int i12 = i6 + 2;
            if (((bitmap.getPixel(round, max) >>> 24) & 255) < 24) {
                i7++;
            }
            if (((bitmap.getPixel(round, i11 - max) >>> 24) & 255) < 24) {
                i7++;
            }
            if (i8 > 0 && i8 < 16) {
                i6 += 4;
                if (((bitmap.getPixel(max, round2) >>> 24) & 255) < 24) {
                    i7++;
                }
                if (((bitmap.getPixel(i9 - max, round2) >>> 24) & 255) < 24) {
                    i7++;
                }
            } else {
                i6 = i12;
            }
        }
        if (i6 > 0 && i7 / i6 >= 0.72f) {
            return true;
        }
        return false;
    }

    public static boolean p(Bitmap bitmap) {
        C2179a l2 = l(bitmap);
        if (l2 != null && l2.a()) {
            return true;
        }
        return false;
    }

    public static boolean q() {
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    public static void r(Bitmap bitmap, C2179a c2179a) {
        if (q() && bitmap != null && !bitmap.isRecycled()) {
            synchronized (f24722a) {
                f24723b.put(bitmap, c2179a);
            }
        }
    }

    public static int s(int i6, int i7) {
        int i8 = ((i6 >>> 16) & 255) - ((i7 >>> 16) & 255);
        int i9 = ((i6 >>> 8) & 255) - ((i7 >>> 8) & 255);
        int i10 = (i6 & 255) - (i7 & 255);
        return (i10 * i10) + (i9 * i9) + (i8 * i8);
    }

    public static int t(int i6, int i7, int i8, int i9) {
        int i10 = ((i6 >>> 16) & 255) - i7;
        int i11 = ((i6 >>> 8) & 255) - i8;
        int i12 = (i6 & 255) - i9;
        return (i12 * i12) + (i11 * i11) + (i10 * i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2179a u(Bitmap bitmap) {
        int i6;
        int i7;
        int[] iArr;
        int[] iArr2;
        float f6;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z5;
        int sqrt;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        float f7;
        int i28;
        int min;
        int min2;
        int min3;
        int min4;
        byte b2;
        int i29;
        int i30;
        byte b6;
        int i31;
        int t5;
        int i32;
        int i33;
        int i34;
        int[] iArr3;
        int i35;
        byte[] bArr;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int[] iArr4;
        int[] iArr5;
        int i45;
        int i46;
        int i47;
        int i48;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i49 = width * height;
        if (width >= 16 && height >= 16 && i49 <= 262144) {
            int[] iArr6 = new int[i49];
            int i50 = height;
            bitmap.getPixels(iArr6, 0, width, 0, 0, width, i50);
            int[] iArr7 = iArr6;
            int min5 = Math.min(i49, (width + i50) * 4);
            int[] iArr8 = new int[min5];
            int i51 = 0;
            int i52 = 0;
            int i53 = 0;
            while (true) {
                i6 = 255;
                if (i51 >= i50) {
                    break;
                }
                int i54 = i51 * width;
                for (int i55 = 0; i55 < width; i55++) {
                    int i56 = i54 + i55;
                    if (((iArr7[i56] >>> 24) & 255) >= 180) {
                        i53++;
                        if ((i55 == 0 || i55 == width - 1 || i51 == 0 || i51 == i50 - 1 || ((iArr7[i56 - 1] >>> 24) & 255) < 180 || ((iArr7[i56 + 1] >>> 24) & 255) < 180 || ((iArr7[i56 - width] >>> 24) & 255) < 180 || ((iArr7[i56 + width] >>> 24) & 255) < 180) && i52 < min5) {
                            iArr8[i52] = i56;
                            i52++;
                        }
                    }
                }
                i51++;
            }
            if (i52 >= 16 && i53 >= 64) {
                int[] iArr9 = new int[4096];
                int i57 = 0;
                int i58 = 0;
                for (int i59 = 0; i59 < i52; i59++) {
                    int i60 = iArr7[iArr8[i59]];
                    int i61 = (((i60 >>> 20) & 15) << 8) | (((i60 >>> 12) & 15) << 4) | ((i60 >>> 4) & 15);
                    int i62 = iArr9[i61] + 1;
                    iArr9[i61] = i62;
                    if (i62 > i58) {
                        i58 = i62;
                        i57 = i61;
                    }
                }
                int i63 = (i57 >>> 8) & 15;
                int i64 = (i57 >>> 4) & 15;
                int i65 = i57 & 15;
                long j6 = 0;
                long j7 = 0;
                long j8 = 0;
                long j9 = 0;
                int i66 = 0;
                int i67 = 0;
                while (i66 < i52) {
                    int i68 = iArr7[iArr8[i66]];
                    int i69 = (i68 >>> 16) & i6;
                    int i70 = (i68 >>> 8) & i6;
                    int i71 = i68 & i6;
                    int i72 = i63;
                    if (Math.abs((i69 >>> 4) - i63) <= 1 && Math.abs((i70 >>> 4) - i64) <= 1 && Math.abs((i71 >>> 4) - i65) <= 1) {
                        j7 += i69;
                        j8 += i70;
                        j9 += i71;
                        i67++;
                    }
                    i66++;
                    i63 = i72;
                    i6 = 255;
                }
                if (i67 != 0) {
                    long j10 = i67;
                    int i73 = (int) (j7 / j10);
                    int i74 = (int) (j8 / j10);
                    int i75 = (int) (j9 / j10);
                    float f8 = (i75 * 0.0722f) + (i74 * 0.7152f) + (i73 * 0.2126f);
                    if (f8 < 240.0f && f8 > 20.0f) {
                        i7 = 36;
                    } else {
                        i7 = 40;
                    }
                    int i76 = i7 * i7;
                    int i77 = 0;
                    for (int i78 = 0; i78 < i52; i78++) {
                        if (t(iArr7[iArr8[i78]], i73, i74, i75) <= i76) {
                            i77++;
                        }
                    }
                    float f9 = i52;
                    if (i77 / f9 < 0.72f) {
                        int max = Math.max(2, i50 / 5);
                        int i79 = (i50 - 1) - max;
                        iArr = iArr8;
                        long j11 = 0;
                        long j12 = 0;
                        long j13 = 0;
                        long j14 = 0;
                        long j15 = 0;
                        int i80 = 0;
                        int i81 = 0;
                        int i82 = 0;
                        f6 = 1.0f;
                        while (i81 < i52) {
                            int i83 = iArr[i81];
                            int[] iArr10 = iArr7;
                            int i84 = i83 / width;
                            int i85 = i81;
                            int i86 = iArr10[i83];
                            if (i84 <= max) {
                                i47 = max;
                                i48 = i75;
                                j6 += (i86 >>> 16) & 255;
                                j11 += (i86 >>> 8) & 255;
                                j12 += i86 & 255;
                                i82++;
                            } else {
                                i47 = max;
                                i48 = i75;
                                if (i84 >= i79) {
                                    j13 += (i86 >>> 16) & 255;
                                    j14 += (i86 >>> 8) & 255;
                                    j15 += i86 & 255;
                                    i80++;
                                }
                            }
                            i81 = i85 + 1;
                            max = i47;
                            iArr7 = iArr10;
                            i75 = i48;
                        }
                        int i87 = i75;
                        iArr2 = iArr7;
                        int i88 = i80;
                        if (i82 >= 4 && i88 >= 4) {
                            long j16 = i82;
                            int i89 = (int) (j6 / j16);
                            i12 = (int) (j11 / j16);
                            int i90 = (int) (j12 / j16);
                            long j17 = i88;
                            int i91 = (int) (j13 / j17);
                            int i92 = (int) (j14 / j17);
                            i15 = (int) (j15 / j17);
                            int i93 = i89 - i91;
                            int i94 = i12 - i92;
                            int i95 = (i94 * i94) + (i93 * i93);
                            int i96 = i90 - i15;
                            int i97 = (i96 * i96) + i95;
                            i11 = i91;
                            if (i97 <= 21025) {
                                float max2 = 1.0f / Math.max(1, r9);
                                int i98 = 0;
                                int i99 = 0;
                                while (i98 < i52) {
                                    float f10 = (r23 / width) * max2;
                                    int i100 = i89;
                                    int i101 = i92;
                                    int i102 = i90;
                                    if (t(iArr2[iArr[i98]], Math.round(((i11 - i89) * f10) + i89), Math.round(((i92 - i12) * f10) + i12), Math.round(((i15 - i102) * f10) + i90)) <= 1156) {
                                        i99++;
                                    }
                                    i98++;
                                    i89 = i100;
                                    i92 = i101;
                                    i90 = i102;
                                }
                                int i103 = i90;
                                int i104 = i89;
                                i13 = i92;
                                if (i99 / f9 >= 0.78f) {
                                    i10 = i104;
                                    i14 = i103;
                                    i8 = i87;
                                    i9 = 1156;
                                    z5 = true;
                                } else {
                                    return null;
                                }
                            } else {
                                return null;
                            }
                        } else {
                            return null;
                        }
                    } else {
                        int i105 = i75;
                        iArr = iArr8;
                        iArr2 = iArr7;
                        f6 = 1.0f;
                        int[] iArr11 = new int[443];
                        int i106 = 0;
                        while (i106 < i52) {
                            int i107 = i105;
                            int t6 = t(iArr2[iArr[i106]], i73, i74, i107);
                            int[] iArr12 = iArr11;
                            if (t6 <= i76 && (sqrt = (int) Math.sqrt(t6)) < 443) {
                                iArr12[sqrt] = iArr12[sqrt] + 1;
                            }
                            i106++;
                            i105 = i107;
                            iArr11 = iArr12;
                        }
                        int[] iArr13 = iArr11;
                        i8 = i105;
                        int max3 = Math.max(1, ((i77 * 4) + 4) / 5);
                        int i108 = 0;
                        int i109 = 0;
                        while (true) {
                            if (i108 < 443) {
                                i109 += iArr13[i108];
                                if (i109 >= max3) {
                                    break;
                                }
                                i108++;
                            } else {
                                i108 = i7;
                                break;
                            }
                        }
                        if (i108 <= 4) {
                            i7 = 16;
                        } else if (i108 <= 12) {
                            i7 = 24;
                        }
                        i9 = i7 * i7;
                        i10 = i73;
                        i11 = i10;
                        i12 = i74;
                        i13 = i12;
                        i14 = i8;
                        i15 = i14;
                        z5 = false;
                    }
                    int[] iArr14 = new int[i50];
                    int[] iArr15 = new int[i50];
                    int[] iArr16 = new int[i50];
                    if (z5) {
                        float max4 = f6 / Math.max(1, i50 - 1);
                        int i110 = 0;
                        while (i110 < i50) {
                            float f11 = i110 * max4;
                            iArr14[i110] = Math.round(((i11 - i10) * f11) + i10);
                            iArr15[i110] = Math.round(((i13 - i12) * f11) + i12);
                            iArr16[i110] = Math.round(((i15 - i14) * f11) + i14);
                            i110++;
                            max4 = max4;
                        }
                    } else {
                        for (int i111 = 0; i111 < i50; i111++) {
                            iArr14[i111] = i73;
                            iArr15[i111] = i74;
                            iArr16[i111] = i8;
                        }
                    }
                    byte[] bArr2 = new byte[i49];
                    int[] iArr17 = new int[i49];
                    int i112 = 0;
                    int i113 = 0;
                    int i114 = 0;
                    while (i112 < i52) {
                        int i115 = iArr[i112];
                        if (bArr2[i115] != 0) {
                            iArr4 = iArr17;
                            iArr5 = iArr15;
                            i45 = i112;
                            i46 = i52;
                        } else {
                            int i116 = i115 / width;
                            iArr4 = iArr17;
                            iArr5 = iArr15;
                            i45 = i112;
                            i46 = i52;
                            if (t(iArr2[i115], iArr14[i116], iArr5[i116], iArr16[i116]) <= i9) {
                                bArr2[i115] = 1;
                                iArr4[i113] = i115;
                                i114++;
                                i113++;
                            }
                        }
                        i112 = i45 + 1;
                        iArr17 = iArr4;
                        iArr15 = iArr5;
                        i52 = i46;
                    }
                    int[] iArr18 = iArr17;
                    int[] iArr19 = iArr15;
                    int i117 = 0;
                    while (i117 < i50) {
                        int i118 = i117 * width;
                        int i119 = 0;
                        while (i119 < width) {
                            int i120 = i118 + i119;
                            if (bArr2[i120] != 0) {
                                i42 = i117;
                                i43 = i118;
                                i44 = i119;
                            } else {
                                i42 = i117;
                                int i121 = iArr2[i120];
                                i43 = i118;
                                i44 = i119;
                                int i122 = (i121 >>> 24) & 255;
                                if (i122 >= 16 && i122 < 180 && t(i121, iArr14[i42], iArr19[i42], iArr16[i42]) <= i9) {
                                    bArr2[i120] = 1;
                                    iArr18[i113] = i120;
                                    i113++;
                                }
                            }
                            i119 = i44 + 1;
                            i117 = i42;
                            i118 = i43;
                        }
                        i117++;
                    }
                    int i123 = i114;
                    int i124 = 0;
                    while (i124 < i113) {
                        int i125 = i124 + 1;
                        int i126 = iArr18[i124];
                        int i127 = i126 % width;
                        int i128 = i126 / width;
                        int i129 = iArr2[i126];
                        if (i127 > 0) {
                            int i130 = i126 - 1;
                            if (bArr2[i130] == 0) {
                                int i131 = iArr2[i130];
                                i34 = i127;
                                iArr3 = iArr16;
                                int i132 = (i131 >>> 24) & 255;
                                if (i132 >= 16) {
                                    i35 = i14;
                                    bArr = bArr2;
                                    if (t(i131, iArr14[i128], iArr19[i128], iArr3[i128]) <= i9 && s(i131, i129) <= 784) {
                                        bArr[i130] = 1;
                                        int i133 = i113 + 1;
                                        iArr18[i113] = i130;
                                        if (i132 >= 180) {
                                            i123++;
                                        }
                                        i113 = i133;
                                    }
                                    if (i34 + 1 < width) {
                                        int i134 = i126 + 1;
                                        if (bArr[i134] == 0) {
                                            int i135 = iArr2[i134];
                                            int i136 = (i135 >>> 24) & 255;
                                            if (i136 >= 16) {
                                                i36 = i123;
                                                if (t(i135, iArr14[i128], iArr19[i128], iArr3[i128]) <= i9 && s(i135, i129) <= 784) {
                                                    bArr[i134] = 1;
                                                    int i137 = i113 + 1;
                                                    iArr18[i113] = i134;
                                                    if (i136 >= 180) {
                                                        i113 = i137;
                                                        i37 = i36 + 1;
                                                        if (i128 > 0) {
                                                            int i138 = i126 - width;
                                                            int i139 = i128 - 1;
                                                            if (bArr[i138] == 0) {
                                                                int i140 = iArr2[i138];
                                                                int i141 = (i140 >>> 24) & 255;
                                                                if (i141 >= 16) {
                                                                    i38 = i37;
                                                                    if (t(i140, iArr14[i139], iArr19[i139], iArr3[i139]) <= i9 && s(i140, i129) <= 784) {
                                                                        bArr[i138] = 1;
                                                                        int i142 = i113 + 1;
                                                                        iArr18[i113] = i138;
                                                                        if (i141 >= 180) {
                                                                            i113 = i142;
                                                                            i39 = i38 + 1;
                                                                            i40 = i128 + 1;
                                                                            if (i40 < i50) {
                                                                                int i143 = i126 + width;
                                                                                if (bArr[i143] == 0) {
                                                                                    int i144 = iArr2[i143];
                                                                                    int i145 = (i144 >>> 24) & 255;
                                                                                    if (i145 >= 16) {
                                                                                        i41 = i39;
                                                                                        if (t(i144, iArr14[i40], iArr19[i40], iArr3[i40]) <= i9 && s(i144, i129) <= 784) {
                                                                                            bArr[i143] = 1;
                                                                                            int i146 = i113 + 1;
                                                                                            iArr18[i113] = i143;
                                                                                            if (i145 >= 180) {
                                                                                                i123 = i41 + 1;
                                                                                                i113 = i146;
                                                                                                i124 = i125;
                                                                                                iArr16 = iArr3;
                                                                                                i14 = i35;
                                                                                                bArr2 = bArr;
                                                                                            } else {
                                                                                                i113 = i146;
                                                                                                i123 = i41;
                                                                                                i124 = i125;
                                                                                                iArr16 = iArr3;
                                                                                                i14 = i35;
                                                                                                bArr2 = bArr;
                                                                                            }
                                                                                        }
                                                                                        i123 = i41;
                                                                                        i124 = i125;
                                                                                        iArr16 = iArr3;
                                                                                        i14 = i35;
                                                                                        bArr2 = bArr;
                                                                                    }
                                                                                }
                                                                            }
                                                                            i41 = i39;
                                                                            i123 = i41;
                                                                            i124 = i125;
                                                                            iArr16 = iArr3;
                                                                            i14 = i35;
                                                                            bArr2 = bArr;
                                                                        } else {
                                                                            i113 = i142;
                                                                        }
                                                                    }
                                                                    i39 = i38;
                                                                    i40 = i128 + 1;
                                                                    if (i40 < i50) {
                                                                    }
                                                                    i41 = i39;
                                                                    i123 = i41;
                                                                    i124 = i125;
                                                                    iArr16 = iArr3;
                                                                    i14 = i35;
                                                                    bArr2 = bArr;
                                                                }
                                                            }
                                                        }
                                                        i38 = i37;
                                                        i39 = i38;
                                                        i40 = i128 + 1;
                                                        if (i40 < i50) {
                                                        }
                                                        i41 = i39;
                                                        i123 = i41;
                                                        i124 = i125;
                                                        iArr16 = iArr3;
                                                        i14 = i35;
                                                        bArr2 = bArr;
                                                    } else {
                                                        i113 = i137;
                                                    }
                                                }
                                                i37 = i36;
                                                if (i128 > 0) {
                                                }
                                                i38 = i37;
                                                i39 = i38;
                                                i40 = i128 + 1;
                                                if (i40 < i50) {
                                                }
                                                i41 = i39;
                                                i123 = i41;
                                                i124 = i125;
                                                iArr16 = iArr3;
                                                i14 = i35;
                                                bArr2 = bArr;
                                            }
                                        }
                                    }
                                    i36 = i123;
                                    i37 = i36;
                                    if (i128 > 0) {
                                    }
                                    i38 = i37;
                                    i39 = i38;
                                    i40 = i128 + 1;
                                    if (i40 < i50) {
                                    }
                                    i41 = i39;
                                    i123 = i41;
                                    i124 = i125;
                                    iArr16 = iArr3;
                                    i14 = i35;
                                    bArr2 = bArr;
                                }
                                i35 = i14;
                                bArr = bArr2;
                                if (i34 + 1 < width) {
                                }
                                i36 = i123;
                                i37 = i36;
                                if (i128 > 0) {
                                }
                                i38 = i37;
                                i39 = i38;
                                i40 = i128 + 1;
                                if (i40 < i50) {
                                }
                                i41 = i39;
                                i123 = i41;
                                i124 = i125;
                                iArr16 = iArr3;
                                i14 = i35;
                                bArr2 = bArr;
                            }
                        }
                        i34 = i127;
                        iArr3 = iArr16;
                        i35 = i14;
                        bArr = bArr2;
                        if (i34 + 1 < width) {
                        }
                        i36 = i123;
                        i37 = i36;
                        if (i128 > 0) {
                        }
                        i38 = i37;
                        i39 = i38;
                        i40 = i128 + 1;
                        if (i40 < i50) {
                        }
                        i41 = i39;
                        i123 = i41;
                        i124 = i125;
                        iArr16 = iArr3;
                        i14 = i35;
                        bArr2 = bArr;
                    }
                    int[] iArr20 = iArr16;
                    int i147 = i14;
                    byte[] bArr3 = bArr2;
                    float f12 = i123 / i53;
                    if (f12 >= 0.24f && f12 <= 0.94f) {
                        byte[] bArr4 = new byte[i49];
                        int i148 = 0;
                        while (true) {
                            byte b7 = 3;
                            if (i148 >= i49) {
                                break;
                            }
                            if (bArr3[i148] != 0 || ((iArr2[i148] >>> 24) & 255) < 16) {
                                b7 = 0;
                            }
                            bArr4[i148] = b7;
                            i148++;
                        }
                        for (int i149 = 0; i149 < i50; i149++) {
                            int i150 = i149 * width;
                            for (int i151 = 0; i151 < width; i151++) {
                                int i152 = i150 + i151;
                                if (bArr4[i152] == 3 && m(bArr4, i151, i149, width, i50, (byte) 0)) {
                                    bArr4[i152] = 1;
                                }
                            }
                        }
                        for (int i153 = 0; i153 < i50; i153++) {
                            int i154 = i153 * width;
                            for (int i155 = 0; i155 < width; i155++) {
                                int i156 = i154 + i155;
                                if (bArr4[i156] == 3 && m(bArr4, i155, i153, width, i50, (byte) 1)) {
                                    bArr4[i156] = 2;
                                }
                            }
                        }
                        int[] iArr21 = (int[]) iArr2.clone();
                        int i157 = 0;
                        while (i157 < i50) {
                            int i158 = i157 * width;
                            int i159 = iArr14[i157];
                            int i160 = iArr19[i157];
                            int i161 = iArr20[i157];
                            int max5 = Math.max(0, i157 - 3);
                            int min6 = Math.min(i50 - 1, i157 + 3);
                            int i162 = 0;
                            while (i162 < width) {
                                int i163 = i158 + i162;
                                byte[] bArr5 = bArr4;
                                byte b8 = bArr5[i163];
                                int[] iArr22 = iArr21;
                                if (b8 != 1 && b8 != 2) {
                                    i18 = i157;
                                    i19 = width;
                                } else {
                                    int i164 = iArr2[i163];
                                    i18 = i157;
                                    i19 = width;
                                    int i165 = (i164 >>> 24) & 255;
                                    if (i165 >= 16) {
                                        i20 = i158;
                                        int max6 = Math.max(0, i162 - 3);
                                        int min7 = Math.min(i19 - 1, i162 + 3);
                                        i21 = i50;
                                        int i166 = 0;
                                        float f13 = 0.0f;
                                        float f14 = 0.0f;
                                        float f15 = 0.0f;
                                        float f16 = 0.0f;
                                        while (i166 < 2 && f13 == 0.0f) {
                                            if (i166 == 0) {
                                                b2 = 3;
                                            } else {
                                                b2 = 2;
                                            }
                                            if (i166 == 0) {
                                                i29 = i166;
                                                i30 = 220;
                                            } else {
                                                i29 = i166;
                                                i30 = 200;
                                            }
                                            int i167 = max5;
                                            while (max5 <= min6) {
                                                int i168 = max5 * i19;
                                                int i169 = max5 - i18;
                                                int i170 = i169 * i169;
                                                int i171 = min6;
                                                int i172 = iArr14[max5];
                                                int i173 = max5;
                                                int i174 = iArr19[i173];
                                                int i175 = i10;
                                                int i176 = iArr20[i173];
                                                int i177 = i12;
                                                int i178 = max6;
                                                while (i178 <= min7) {
                                                    int i179 = i168 + i178;
                                                    int i180 = min7;
                                                    if (bArr5[i179] < b2) {
                                                        b6 = b2;
                                                        i31 = i178;
                                                    } else {
                                                        int i181 = iArr2[i179];
                                                        b6 = b2;
                                                        i31 = i178;
                                                        if (((i181 >>> 24) & 255) >= i30 && (t5 = t(i181, i172, i174, i176)) >= 1296) {
                                                            int i182 = i31 - i162;
                                                            i32 = i174;
                                                            i33 = i176;
                                                            float sqrt2 = ((float) Math.sqrt(t5)) / (((i182 * i182) + i170) + 0.5f);
                                                            f13 += sqrt2;
                                                            f16 = ((i181 & 255) * sqrt2) + f16;
                                                            f14 = (((i181 >>> 16) & 255) * sqrt2) + f14;
                                                            f15 = (((i181 >>> 8) & 255) * sqrt2) + f15;
                                                            i178 = i31 + 1;
                                                            b2 = b6;
                                                            min7 = i180;
                                                            i174 = i32;
                                                            i176 = i33;
                                                        }
                                                    }
                                                    i32 = i174;
                                                    i33 = i176;
                                                    i178 = i31 + 1;
                                                    b2 = b6;
                                                    min7 = i180;
                                                    i174 = i32;
                                                    i176 = i33;
                                                }
                                                max5 = i173 + 1;
                                                min6 = i171;
                                                i10 = i175;
                                                i12 = i177;
                                            }
                                            i166 = i29 + 1;
                                            max5 = i167;
                                        }
                                        i22 = min6;
                                        i23 = max5;
                                        i24 = i10;
                                        i25 = i12;
                                        if (f13 > 0.0f) {
                                            float f17 = f14 / f13;
                                            float f18 = f15 / f13;
                                            float f19 = f16 / f13;
                                            float f20 = i159;
                                            float f21 = f17 - f20;
                                            float f22 = i160;
                                            float f23 = f18 - f22;
                                            float f24 = i161;
                                            float f25 = f19 - f24;
                                            float f26 = (f25 * f25) + (f23 * f23) + (f21 * f21);
                                            if (f26 >= 1296.0f) {
                                                int i183 = (i164 >>> 16) & 255;
                                                i26 = i159;
                                                int i184 = (i164 >>> 8) & 255;
                                                int i185 = i164 & 255;
                                                float f27 = i183 - i26;
                                                float f28 = i184 - i160;
                                                float f29 = i185 - i161;
                                                float f30 = ((f29 * f25) + ((f28 * f23) + (f27 * f21))) / f26;
                                                i27 = i160;
                                                if ((b8 != 2 || f30 < 0.9f) && f30 < 0.96f) {
                                                    if (f30 <= 0.03f) {
                                                        iArr22[i163] = 0;
                                                    } else {
                                                        float f31 = f27 - (f30 * f21);
                                                        float f32 = f28 - (f23 * f30);
                                                        float f33 = f29 - (f25 * f30);
                                                        float f34 = (f33 * f33) + (f32 * f32) + (f31 * f31);
                                                        float max7 = Math.max(26.0f, ((float) Math.sqrt(f26)) * 0.28f);
                                                        if (f34 <= max7 * max7) {
                                                            float min8 = Math.min(1.0f, Math.max(0.0f, f30));
                                                            float f35 = 1.0f - min8;
                                                            float max8 = Math.max(min8, 0.18f);
                                                            float f36 = (i183 - (f35 * f20)) / max8;
                                                            float f37 = (i184 - (f22 * f35)) / max8;
                                                            float f38 = (i185 - (f35 * f24)) / max8;
                                                            float f39 = (min8 - 0.18f) / 0.52f;
                                                            if (f39 < 0.0f) {
                                                                f39 = 0.0f;
                                                                f7 = 1.0f;
                                                            } else {
                                                                f7 = 1.0f;
                                                                if (f39 > 1.0f) {
                                                                    f39 = 1.0f;
                                                                }
                                                            }
                                                            float f40 = f7 - f39;
                                                            int round = Math.round((f17 * f40) + (f36 * f39));
                                                            if (round < 0) {
                                                                min = 0;
                                                                i28 = 255;
                                                            } else {
                                                                i28 = 255;
                                                                min = Math.min(round, 255);
                                                            }
                                                            int round2 = Math.round((f18 * f40) + (f37 * f39));
                                                            if (round2 < 0) {
                                                                min2 = 0;
                                                            } else {
                                                                min2 = Math.min(round2, i28);
                                                            }
                                                            int round3 = Math.round((f40 * f19) + (f39 * f38));
                                                            if (round3 < 0) {
                                                                min3 = 0;
                                                            } else {
                                                                min3 = Math.min(round3, i28);
                                                            }
                                                            int round4 = Math.round(i165 * min8);
                                                            if (round4 < 0) {
                                                                min4 = 0;
                                                            } else {
                                                                min4 = Math.min(round4, i28);
                                                            }
                                                            iArr22[i163] = min3 | (min4 << 24) | (min << 16) | (min2 << 8);
                                                            i162++;
                                                            bArr4 = bArr5;
                                                            iArr21 = iArr22;
                                                            i157 = i18;
                                                            width = i19;
                                                            i158 = i20;
                                                            i50 = i21;
                                                            max5 = i23;
                                                            i159 = i26;
                                                            min6 = i22;
                                                            i160 = i27;
                                                            i10 = i24;
                                                            i12 = i25;
                                                        }
                                                    }
                                                }
                                                i162++;
                                                bArr4 = bArr5;
                                                iArr21 = iArr22;
                                                i157 = i18;
                                                width = i19;
                                                i158 = i20;
                                                i50 = i21;
                                                max5 = i23;
                                                i159 = i26;
                                                min6 = i22;
                                                i160 = i27;
                                                i10 = i24;
                                                i12 = i25;
                                            }
                                        }
                                        i26 = i159;
                                        i27 = i160;
                                        i162++;
                                        bArr4 = bArr5;
                                        iArr21 = iArr22;
                                        i157 = i18;
                                        width = i19;
                                        i158 = i20;
                                        i50 = i21;
                                        max5 = i23;
                                        i159 = i26;
                                        min6 = i22;
                                        i160 = i27;
                                        i10 = i24;
                                        i12 = i25;
                                    }
                                }
                                i20 = i158;
                                i26 = i159;
                                i27 = i160;
                                i21 = i50;
                                i22 = min6;
                                i23 = max5;
                                i24 = i10;
                                i25 = i12;
                                i162++;
                                bArr4 = bArr5;
                                iArr21 = iArr22;
                                i157 = i18;
                                width = i19;
                                i158 = i20;
                                i50 = i21;
                                max5 = i23;
                                i159 = i26;
                                min6 = i22;
                                i160 = i27;
                                i10 = i24;
                                i12 = i25;
                            }
                            i157++;
                            i12 = i12;
                        }
                        int[] iArr23 = iArr21;
                        int i186 = width;
                        int i187 = i50;
                        int i188 = i10;
                        int i189 = i12;
                        for (int i190 = 0; i190 < i49; i190++) {
                            if (bArr3[i190] != 0) {
                                iArr23[i190] = 0;
                            }
                        }
                        bitmap.setPixels(iArr23, 0, i186, 0, 0, i186, i187);
                        Z0.h b9 = b(bitmap);
                        if (b9.f4221a) {
                            int c6 = c(Color.rgb((i188 + i11) >>> 1, (i189 + i13) >>> 1, (i147 + i15) >>> 1)) | 50331648;
                            if (b9.f4222b) {
                                i16 = 268435456;
                            } else {
                                i16 = 0;
                            }
                            int i191 = c6 | i16;
                            if (b9.f4223c) {
                                i17 = 536870912;
                            } else {
                                i17 = 0;
                            }
                            return new C2179a(bitmap, i191 | i17, false);
                        }
                        return null;
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static void v(Bitmap bitmap) {
        if (q() && bitmap != null) {
            synchronized (f24722a) {
                f24723b.remove(bitmap);
            }
        }
    }
}
