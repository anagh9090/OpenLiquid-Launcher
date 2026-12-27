package G3;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.util.Pair;
import com.google.android.gms.internal.ads.Up;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Rect f1312a = new Rect();

    /* renamed from: b, reason: collision with root package name */
    public static final RectF f1313b = new RectF();

    /* renamed from: c, reason: collision with root package name */
    public static final RectF f1314c = new RectF();

    /* renamed from: d, reason: collision with root package name */
    public static final float[] f1315d = new float[6];
    public static final float[] e = new float[6];

    /* renamed from: f, reason: collision with root package name */
    public static int f1316f;
    public static Pair g;

    public static int a(int i6, int i7) {
        int i8 = 1;
        if (f1316f == 0) {
            int i9 = 2048;
            try {
                EGL10 egl10 = (EGL10) EGLContext.getEGL();
                EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
                egl10.eglInitialize(eglGetDisplay, new int[2]);
                int[] iArr = new int[1];
                egl10.eglGetConfigs(eglGetDisplay, null, 0, iArr);
                int i10 = iArr[0];
                EGLConfig[] eGLConfigArr = new EGLConfig[i10];
                egl10.eglGetConfigs(eglGetDisplay, eGLConfigArr, i10, iArr);
                int[] iArr2 = new int[1];
                int i11 = 0;
                for (int i12 = 0; i12 < iArr[0]; i12++) {
                    egl10.eglGetConfigAttrib(eglGetDisplay, eGLConfigArr[i12], 12332, iArr2);
                    int i13 = iArr2[0];
                    if (i11 < i13) {
                        i11 = i13;
                    }
                }
                egl10.eglTerminate(eglGetDisplay);
                i9 = Math.max(i11, 2048);
            } catch (Exception unused) {
            }
            f1316f = i9;
        }
        if (f1316f > 0) {
            while (true) {
                int i14 = i7 / i8;
                int i15 = f1316f;
                if (i14 <= i15 && i6 / i8 <= i15) {
                    break;
                }
                i8 *= 2;
            }
        }
        return i8;
    }

    public static int b(int i6, int i7, int i8, int i9) {
        int i10 = 1;
        if (i7 <= i9 && i6 <= i8) {
            return 1;
        }
        while ((i7 / 2) / i10 > i9 && (i6 / 2) / i10 > i8) {
            i10 *= 2;
        }
        return i10;
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static e d(Context context, Uri uri, float[] fArr, int i6, int i7, int i8, boolean z5, int i9, int i10, int i11, int i12, boolean z6, boolean z7) {
        int i13 = 1;
        Context context2 = context;
        Uri uri2 = uri;
        float[] fArr2 = fArr;
        int i14 = i6;
        int i15 = i7;
        int i16 = i8;
        boolean z8 = z5;
        int i17 = i9;
        int i18 = i10;
        int i19 = i11;
        int i20 = i12;
        boolean z9 = z6;
        boolean z10 = z7;
        while (true) {
            try {
                return e(context2, uri2, fArr2, i14, i15, i16, z8, i17, i18, i19, i20, z9, z10, i13);
            } catch (OutOfMemoryError e4) {
                int i21 = i13 * 2;
                if (i21 <= 16) {
                    i13 = i21;
                    uri2 = uri;
                    fArr2 = fArr;
                    i14 = i6;
                    i15 = i7;
                    i16 = i8;
                    z8 = z5;
                    i17 = i9;
                    i18 = i10;
                    i19 = i11;
                    i20 = i12;
                    z9 = z6;
                    z10 = z7;
                    context2 = context;
                } else {
                    throw new RuntimeException("Failed to handle OOM by sampling (" + i21 + "): " + uri + "\r\n" + e4.getMessage(), e4);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static e e(Context context, Uri uri, float[] fArr, int i6, int i7, int i8, boolean z5, int i9, int i10, int i11, int i12, boolean z6, boolean z7, int i13) {
        int width;
        int height;
        Uri uri2;
        Bitmap bitmap;
        Bitmap bitmap2;
        int i14;
        Bitmap bitmap3;
        float[] fArr2;
        Bitmap bitmap4;
        Matrix matrix;
        float f6;
        e k5;
        Rect n2 = n(fArr, i7, i8, z5, i9, i10);
        if (i11 > 0) {
            width = i11;
        } else {
            width = n2.width();
        }
        if (i12 > 0) {
            height = i12;
        } else {
            height = n2.height();
        }
        Bitmap bitmap5 = null;
        try {
            k5 = k(context, uri, n2, width, height, i13);
            uri2 = uri;
        } catch (Exception unused) {
            uri2 = uri;
        }
        try {
            bitmap = k5.f1310a;
            try {
                bitmap2 = bitmap;
                i14 = k5.f1311b;
            } catch (Exception unused2) {
                bitmap2 = bitmap;
                i14 = 1;
                if (bitmap2 != null) {
                }
            }
        } catch (Exception unused3) {
            bitmap = null;
            bitmap2 = bitmap;
            i14 = 1;
            if (bitmap2 != null) {
            }
        }
        if (bitmap2 != null) {
            if (i6 > 0 || z6 || z7) {
                try {
                    matrix = new Matrix();
                    matrix.setRotate(i6);
                    float f7 = 1.0f;
                    if (z6) {
                        f6 = -1.0f;
                    } else {
                        f6 = 1.0f;
                    }
                    if (z7) {
                        f7 = -1.0f;
                    }
                    matrix.postScale(f6, f7);
                    bitmap4 = bitmap2;
                } catch (OutOfMemoryError e4) {
                    e = e4;
                    bitmap4 = bitmap2;
                }
                try {
                    bitmap2 = Bitmap.createBitmap(bitmap4, 0, 0, bitmap2.getWidth(), bitmap2.getHeight(), matrix, false);
                    if (bitmap2 != bitmap4) {
                        bitmap4.recycle();
                    }
                } catch (OutOfMemoryError e6) {
                    e = e6;
                    bitmap2 = bitmap4;
                    if (bitmap2 != null) {
                    }
                    throw e;
                }
            }
            try {
                if (i6 % 90 != 0) {
                    bitmap2 = h(bitmap2, fArr, n2, i6, z5, i9, i10);
                }
                return new e(bitmap2, i14);
            } catch (OutOfMemoryError e7) {
                e = e7;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                throw e;
            }
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int b2 = b(n2.width(), n2.height(), width, height) * i13;
            options.inSampleSize = b2;
            Bitmap i15 = i(context.getContentResolver(), uri2, options);
            if (i15 != null) {
                try {
                    int length = fArr.length;
                    fArr2 = new float[length];
                    System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                    for (int i16 = 0; i16 < length; i16++) {
                        fArr2[i16] = fArr2[i16] / options.inSampleSize;
                    }
                    bitmap3 = i15;
                } catch (Throwable th) {
                    th = th;
                    bitmap3 = i15;
                }
                try {
                    bitmap5 = g(bitmap3, fArr2, i6, z5, i9, i10, 1.0f, z6, z7);
                    if (bitmap5 != bitmap3) {
                        bitmap3.recycle();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bitmap3.recycle();
                    throw th;
                }
            }
            return new e(bitmap5, b2);
        } catch (Exception e8) {
            throw new RuntimeException("Failed to load sampled bitmap: " + uri2 + "\r\n" + e8.getMessage(), e8);
        } catch (OutOfMemoryError e9) {
            if (0 != 0) {
                bitmap5.recycle();
            }
            throw e9;
        }
    }

    public static e f(Bitmap bitmap, float[] fArr, int i6, boolean z5, int i7, int i8, boolean z6, boolean z7) {
        int i9 = 1;
        do {
            try {
                return new e(g(bitmap, fArr, i6, z5, i7, i8, 1.0f / i9, z6, z7), i9);
            } catch (OutOfMemoryError e4) {
                i9 *= 2;
            }
        } while (i9 <= 8);
        throw e4;
    }

    public static Bitmap g(Bitmap bitmap, float[] fArr, int i6, boolean z5, int i7, int i8, float f6, boolean z6, boolean z7) {
        float f7;
        float f8;
        Rect n2 = n(fArr, bitmap.getWidth(), bitmap.getHeight(), z5, i7, i8);
        Matrix matrix = new Matrix();
        matrix.setRotate(i6, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        if (z6) {
            f7 = -f6;
        } else {
            f7 = f6;
        }
        if (z7) {
            f8 = -f6;
        } else {
            f8 = f6;
        }
        matrix.postScale(f7, f8);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, n2.left, n2.top, n2.width(), n2.height(), matrix, true);
        if (createBitmap == bitmap) {
            createBitmap = bitmap.copy(bitmap.getConfig(), false);
        }
        Bitmap bitmap2 = createBitmap;
        if (i6 % 90 != 0) {
            return h(bitmap2, fArr, n2, i6, z5, i7, i8);
        }
        return bitmap2;
    }

    public static Bitmap h(Bitmap bitmap, float[] fArr, Rect rect, int i6, boolean z5, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        if (i6 % 90 != 0) {
            double radians = Math.toRadians(i6);
            if (i6 >= 90 && (i6 <= 180 || i6 >= 270)) {
                i9 = rect.right;
            } else {
                i9 = rect.left;
            }
            int i13 = 0;
            int i14 = 0;
            while (true) {
                if (i14 < fArr.length) {
                    float f6 = fArr[i14];
                    if (f6 >= i9 - 1 && f6 <= i9 + 1) {
                        int i15 = i14 + 1;
                        i13 = (int) Math.abs(Math.sin(radians) * (rect.bottom - fArr[i15]));
                        i11 = (int) Math.abs(Math.cos(radians) * (fArr[i15] - rect.top));
                        i12 = (int) Math.abs((fArr[i15] - rect.top) / Math.sin(radians));
                        i10 = (int) Math.abs((rect.bottom - fArr[i15]) / Math.cos(radians));
                        break;
                    }
                    i14 += 2;
                } else {
                    i10 = 0;
                    i11 = 0;
                    i12 = 0;
                    break;
                }
            }
            rect.set(i13, i11, i12 + i13, i10 + i11);
            if (z5) {
                l(i7, i8, rect);
            }
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
            if (bitmap != createBitmap) {
                bitmap.recycle();
            }
            return createBitmap;
        }
        return bitmap;
    }

    public static Bitmap i(ContentResolver contentResolver, Uri uri, BitmapFactory.Options options) {
        do {
            InputStream inputStream = null;
            try {
                try {
                    inputStream = contentResolver.openInputStream(uri);
                    return BitmapFactory.decodeStream(inputStream, f1312a, options);
                } catch (OutOfMemoryError unused) {
                    options.inSampleSize *= 2;
                    c(inputStream);
                }
            } finally {
                c(inputStream);
            }
        } while (options.inSampleSize <= 512);
        throw new RuntimeException(Up.k(uri, "Failed to decode image: "));
    }

    public static e j(Context context, Uri uri, int i6, int i7) {
        InputStream inputStream;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            try {
                inputStream = contentResolver.openInputStream(uri);
            } catch (Throwable th) {
                th = th;
                inputStream = null;
            }
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStream, f1312a, options);
                options.inJustDecodeBounds = false;
                c(inputStream);
                int i8 = options.outWidth;
                if (i8 == -1 && options.outHeight == -1) {
                    throw new RuntimeException("File is not a picture");
                }
                options.inSampleSize = Math.max(b(i8, options.outHeight, i6, i7), a(options.outWidth, options.outHeight));
                return new e(i(contentResolver, uri, options), options.inSampleSize);
            } catch (Throwable th2) {
                th = th2;
                c(inputStream);
                throw th;
            }
        } catch (Exception e4) {
            throw new RuntimeException("Failed to load sampled bitmap: " + uri + "\r\n" + e4.getMessage(), e4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static e k(Context context, Uri uri, Rect rect, int i6, int i7, int i8) {
        BitmapRegionDecoder bitmapRegionDecoder;
        int i9;
        InputStream inputStream = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = i8 * b(rect.width(), rect.height(), i6, i7);
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            try {
                bitmapRegionDecoder = BitmapRegionDecoder.newInstance(openInputStream, false);
                do {
                    try {
                        try {
                            e eVar = new e(bitmapRegionDecoder.decodeRegion(rect, options), options.inSampleSize);
                            c(openInputStream);
                            bitmapRegionDecoder.recycle();
                            return eVar;
                        } catch (OutOfMemoryError unused) {
                            i9 = options.inSampleSize * 2;
                            options.inSampleSize = i9;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        inputStream = openInputStream;
                        try {
                            throw new RuntimeException("Failed to load sampled bitmap: " + uri + "\r\n" + e.getMessage(), e);
                        } catch (Throwable th) {
                            th = th;
                            c(inputStream);
                            if (bitmapRegionDecoder != null) {
                                bitmapRegionDecoder.recycle();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = openInputStream;
                        c(inputStream);
                        if (bitmapRegionDecoder != null) {
                        }
                        throw th;
                    }
                } while (i9 <= 512);
                c(openInputStream);
                if (bitmapRegionDecoder != null) {
                    bitmapRegionDecoder.recycle();
                }
                return new e(null, 1);
            } catch (Exception e6) {
                e = e6;
                bitmapRegionDecoder = null;
            } catch (Throwable th3) {
                th = th3;
                bitmapRegionDecoder = null;
            }
        } catch (Exception e7) {
            e = e7;
            bitmapRegionDecoder = null;
        } catch (Throwable th4) {
            th = th4;
            bitmapRegionDecoder = null;
        }
    }

    public static void l(int i6, int i7, Rect rect) {
        if (i6 == i7 && rect.width() != rect.height()) {
            if (rect.height() > rect.width()) {
                rect.bottom -= rect.height() - rect.width();
            } else {
                rect.right -= rect.width() - rect.height();
            }
        }
    }

    public static float m(float[] fArr) {
        return Math.max(Math.max(Math.max(fArr[1], fArr[3]), fArr[5]), fArr[7]);
    }

    public static Rect n(float[] fArr, int i6, int i7, boolean z5, int i8, int i9) {
        Rect rect = new Rect(Math.round(Math.max(0.0f, o(fArr))), Math.round(Math.max(0.0f, q(fArr))), Math.round(Math.min(i6, p(fArr))), Math.round(Math.min(i7, m(fArr))));
        if (z5) {
            l(i8, i9, rect);
        }
        return rect;
    }

    public static float o(float[] fArr) {
        return Math.min(Math.min(Math.min(fArr[0], fArr[2]), fArr[4]), fArr[6]);
    }

    public static float p(float[] fArr) {
        return Math.max(Math.max(Math.max(fArr[0], fArr[2]), fArr[4]), fArr[6]);
    }

    public static float q(float[] fArr) {
        return Math.min(Math.min(Math.min(fArr[1], fArr[3]), fArr[5]), fArr[7]);
    }

    public static Bitmap r(Bitmap bitmap, int i6, int i7, int i8) {
        Bitmap createScaledBitmap;
        if (i6 > 0 && i7 > 0 && (i8 == 4 || i8 == 3 || i8 == 5)) {
            try {
                if (i8 == 5) {
                    createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i6, i7, false);
                } else {
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    float max = Math.max(width / i6, height / i7);
                    if (max <= 1.0f && i8 != 4) {
                        createScaledBitmap = null;
                    }
                    createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (width / max), (int) (height / max), false);
                }
                if (createScaledBitmap != null) {
                    if (createScaledBitmap != bitmap) {
                        bitmap.recycle();
                    }
                    return createScaledBitmap;
                }
            } catch (Exception unused) {
            }
        }
        return bitmap;
    }
}
