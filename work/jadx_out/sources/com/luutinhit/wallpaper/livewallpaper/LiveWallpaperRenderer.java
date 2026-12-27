package com.luutinhit.wallpaper.livewallpaper;

import android.app.WallpaperManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import androidx.annotation.Keep;
import com.google.android.gms.ads.internal.util.G;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import l3.C1893f;

@Keep
/* loaded from: classes.dex */
public class LiveWallpaperRenderer implements GLSurfaceView.Renderer {
    private static final float MAX_BIAS_RANGE = 0.003f;
    private static final int REFRESH_RATE = 60;
    private static final int SCROLL_OFFSET_QUEUE_CAPACITY = 10;
    private static final String TAG = "LiveWallpaperRenderer";
    private float biasRange;
    private float currentOrientationOffsetX;
    private float currentOrientationOffsetY;
    private boolean isDefaultWallpaper;
    private c mCallbacks;
    private final Context mContext;
    private float orientationOffsetX;
    private float orientationOffsetY;
    private float preA;
    private float preB;
    private float screenAspectRatio;
    private int screenH;
    private float scrollRange;
    private ScheduledFuture<?> transitionHandle;
    private e wallpaper;
    private float wallpaperAspectRatio;
    private final float[] mMVPMatrix = new float[16];
    private final float[] mProjectionMatrix = new float[16];
    private final float[] mViewMatrix = new float[16];
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    private final float transitionStep = 1.0f;
    private float scrollStep = 1.0f;
    private final ArrayDeque<Float> scrollOffsetXQueue = new ArrayDeque<>(10);
    private float scrollOffsetX = 0.5f;
    private float scrollOffsetXBackup = 0.5f;
    private boolean scrollMode = true;
    private int delay = 3;
    private final Runnable transition = new G(5, this);
    private boolean needsRefreshWallpaper = true;

    public LiveWallpaperRenderer(Context context, c cVar) {
        this.mContext = context;
        this.mCallbacks = cVar;
    }

    public static /* bridge */ /* synthetic */ void a(LiveWallpaperRenderer liveWallpaperRenderer) {
        liveWallpaperRenderer.transitionCal();
    }

    private static int calculateInSampleSizeHeight(int i6, int i7) {
        int i8;
        if (i6 > i7 && i7 > 0) {
            i8 = 1;
            while (true) {
                int i9 = i8 * 2;
                if (i6 / i9 < i7) {
                    break;
                }
                i8 = i9;
            }
        } else {
            i8 = 1;
        }
        return Math.max(1, i8);
    }

    private Bitmap cropBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float f6 = width / height;
        this.wallpaperAspectRatio = f6;
        float f7 = this.screenAspectRatio;
        if (f6 < f7) {
            this.scrollRange = 1.0f;
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, ((int) (height - (width / f7))) / 2, (int) width, (int) (width / f7));
            bitmap.recycle();
            double height2 = createBitmap.getHeight();
            int i6 = this.screenH;
            if (height2 > i6 * 1.1d) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, (int) (i6 * 1.1d * this.screenAspectRatio), (int) (i6 * 1.1d), true);
                createBitmap.recycle();
                return createScaledBitmap;
            }
            return createBitmap;
        }
        double height3 = bitmap.getHeight();
        int i7 = this.screenH;
        if (height3 > i7 * 1.1d) {
            Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, (int) (i7 * 1.1d * this.wallpaperAspectRatio), (int) (i7 * 1.1d), true);
            bitmap.recycle();
            return createScaledBitmap2;
        }
        return bitmap;
    }

    private Bitmap decodeSampledRawWallpaper(int i6) {
        InputStream openRawResource;
        try {
            Resources resources = this.mContext.getResources();
            boolean equals = "raw".equals(resources.getResourceTypeName(i6));
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            if (equals) {
                openRawResource = resources.openRawResource(i6);
                try {
                    BitmapFactory.decodeStream(openRawResource, null, options);
                    if (openRawResource != null) {
                        openRawResource.close();
                    }
                } finally {
                }
            } else {
                options.inScaled = false;
                BitmapFactory.decodeResource(resources, i6, options);
            }
            if (options.outWidth > 0 && options.outHeight > 0) {
                int resolveTargetTextureHeight = resolveTargetTextureHeight();
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = calculateInSampleSizeHeight(options.outHeight, resolveTargetTextureHeight);
                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                options2.inScaled = false;
                if (equals) {
                    openRawResource = resources.openRawResource(i6);
                    try {
                        Bitmap decodeStream = BitmapFactory.decodeStream(openRawResource, null, options2);
                        if (openRawResource != null) {
                            openRawResource.close();
                        }
                        return decodeStream;
                    } finally {
                    }
                }
                return BitmapFactory.decodeResource(resources, i6, options2);
            }
            return null;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    private Bitmap getSavedWallpaperFromStorage() {
        File o5 = C1893f.o(this.mContext);
        if (o5 != null && o5.exists() && o5.isFile() && o5.length() > 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                FileInputStream fileInputStream = new FileInputStream(o5);
                try {
                    BitmapFactory.decodeStream(fileInputStream, null, options);
                    fileInputStream.close();
                    if (options.outWidth > 0 && options.outHeight > 0) {
                        int resolveTargetTextureHeight = resolveTargetTextureHeight();
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = calculateInSampleSizeHeight(options.outHeight, resolveTargetTextureHeight);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inScaled = false;
                        fileInputStream = new FileInputStream(o5);
                        try {
                            Bitmap decodeStream = BitmapFactory.decodeStream(fileInputStream, null, options2);
                            fileInputStream.close();
                            return decodeStream;
                        } finally {
                        }
                    }
                    return null;
                } finally {
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return null;
    }

    private void loadTexture() {
        e eVar;
        Bitmap cropBitmap;
        int[] iArr;
        Bitmap bitmap;
        try {
            Drawable drawable = null;
            Bitmap decodeSampledRawWallpaper = null;
            if (this.isDefaultWallpaper) {
                Bitmap savedWallpaperFromStorage = getSavedWallpaperFromStorage();
                if (savedWallpaperFromStorage == null) {
                    try {
                        WallpaperManager wallpaperManager = WallpaperManager.getInstance(this.mContext);
                        if (wallpaperManager != null) {
                            drawable = wallpaperManager.getDrawable();
                        }
                        if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null && !bitmap.isRecycled()) {
                            savedWallpaperFromStorage = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                        }
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                decodeSampledRawWallpaper = savedWallpaperFromStorage;
                if (decodeSampledRawWallpaper == null) {
                    decodeSampledRawWallpaper = decodeSampledRawWallpaper(R.drawable.bg_theme_christmas_winter_light_trail);
                }
                if (decodeSampledRawWallpaper != null && !decodeSampledRawWallpaper.isRecycled()) {
                    eVar = this.wallpaper;
                    if (eVar != null && (iArr = eVar.f20785k) != null) {
                        GLES20.glDeleteTextures(iArr.length, iArr, 0);
                        com.bumptech.glide.d.i("Destroy picture");
                    }
                    cropBitmap = cropBitmap(decodeSampledRawWallpaper);
                    if (cropBitmap == null && !cropBitmap.isRecycled()) {
                        this.wallpaper = new e(cropBitmap);
                        preCalculate();
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                decodeSampledRawWallpaper = decodeSampledRawWallpaper(R.drawable.bg_theme_christmas_winter_light_trail);
            } catch (Throwable unused) {
                this.isDefaultWallpaper = true;
            }
            if (decodeSampledRawWallpaper != null) {
                eVar = this.wallpaper;
                if (eVar != null) {
                    GLES20.glDeleteTextures(iArr.length, iArr, 0);
                    com.bumptech.glide.d.i("Destroy picture");
                }
                cropBitmap = cropBitmap(decodeSampledRawWallpaper);
                if (cropBitmap == null) {
                    return;
                } else {
                    return;
                }
            }
            return;
        } catch (Throwable th2) {
            th2.getMessage();
        }
        th2.getMessage();
    }

    private void offerScrollOffset(float f6) {
        synchronized (this.scrollOffsetXQueue) {
            while (this.scrollOffsetXQueue.size() >= 10) {
                try {
                    this.scrollOffsetXQueue.pollFirst();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.scrollOffsetXQueue.offerLast(Float.valueOf(f6));
        }
    }

    private void preCalculate() {
        float f6 = this.scrollStep;
        if (f6 > 0.0f) {
            float f7 = this.wallpaperAspectRatio;
            float f8 = this.screenAspectRatio;
            if (f7 > ((1.0f / (f6 * 3.0f)) + 1.0f) * f8) {
                this.scrollRange = (1.0f / (f6 * 3.0f)) + 1.0f;
            } else if (f7 >= f8) {
                this.scrollRange = f7 / f8;
            } else {
                this.scrollRange = 1.0f;
            }
        } else {
            this.scrollRange = 1.0f;
        }
        float f9 = this.screenAspectRatio;
        this.preA = (this.scrollRange - 1.0f) * f9;
        if (f9 < 1.0f) {
            this.preB = (this.biasRange / f9) - 1.0f;
        } else {
            this.preB = (this.biasRange * f9) - 1.0f;
        }
    }

    private int resolveTargetTextureHeight() {
        int i6 = this.screenH;
        if (i6 > 0) {
            return Up.d(1, i6, 1.12f);
        }
        return Up.d(1, C1893f.n(this.mContext)[1], 1.12f);
    }

    public void transitionCal() {
        boolean z5;
        Float pollFirst;
        boolean z6 = true;
        if (Math.abs(this.currentOrientationOffsetX - this.orientationOffsetX) <= 1.0E-4d && Math.abs(this.currentOrientationOffsetY - this.orientationOffsetY) <= 1.0E-4d) {
            z5 = false;
        } else {
            float f6 = this.orientationOffsetX;
            float f7 = this.currentOrientationOffsetX;
            int i6 = this.delay;
            float f8 = this.orientationOffsetY;
            float f9 = this.currentOrientationOffsetY;
            this.currentOrientationOffsetX = f7 + ((f6 - f7) / (i6 * 1.0f));
            this.currentOrientationOffsetY = f9 + ((f8 - f9) / (i6 * 1.0f));
            z5 = true;
        }
        synchronized (this.scrollOffsetXQueue) {
            pollFirst = this.scrollOffsetXQueue.pollFirst();
        }
        if (pollFirst != null) {
            this.scrollOffsetX = pollFirst.floatValue();
        } else {
            z6 = z5;
        }
        if (z6) {
            ((d) this.mCallbacks).b();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        try {
            if (this.needsRefreshWallpaper) {
                loadTexture();
                this.needsRefreshWallpaper = false;
            }
            GLES20.glClear(16640);
            float f6 = (((this.scrollOffsetX * (-2.0f)) + 1.0f) * this.preA) + this.currentOrientationOffsetX;
            float f7 = this.currentOrientationOffsetY;
            Matrix.setLookAtM(this.mViewMatrix, 0, f6, f7, this.preB, f6, f7, 0.0f, 0.0f, 1.0f, 0.0f);
            Matrix.multiplyMM(this.mMVPMatrix, 0, this.mProjectionMatrix, 0, this.mViewMatrix, 0);
            e eVar = this.wallpaper;
            if (eVar != null) {
                eVar.a(this.mMVPMatrix);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i6, int i7) {
        if (i7 == 0) {
            i7 = 1;
        }
        this.screenAspectRatio = i6 / i7;
        this.screenH = i7;
        GLES20.glViewport(0, 0, i6, i7);
        float[] fArr = this.mProjectionMatrix;
        float f6 = this.screenAspectRatio;
        Matrix.frustumM(fArr, 0, f6 * (-0.1f), f6 * 0.1f, -0.1f, 0.1f, 0.1f, 2.0f);
        this.needsRefreshWallpaper = true;
        ((d) this.mCallbacks).b();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 1);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        int glCreateShader = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(glCreateShader, "uniform mat4 uMVPMatrix;attribute vec4 aPosition;attribute vec2 aTexCoords;varying vec2 vTexCoords;void main(){  vTexCoords = aTexCoords;  gl_Position = uMVPMatrix * aPosition;}");
        GLES20.glCompileShader(glCreateShader);
        com.bumptech.glide.d.i("glCompileShader");
        int glCreateShader2 = GLES20.glCreateShader(35632);
        GLES20.glShaderSource(glCreateShader2, "#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nuniform sampler2D uTexture;\nvarying vec2 vTexCoords;\nvoid main(){\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}");
        GLES20.glCompileShader(glCreateShader2);
        com.bumptech.glide.d.i("glCompileShader");
        int glCreateProgram = GLES20.glCreateProgram();
        com.bumptech.glide.d.i("glCreateProgram");
        GLES20.glAttachShader(glCreateProgram, glCreateShader);
        GLES20.glAttachShader(glCreateProgram, glCreateShader2);
        GLES20.glLinkProgram(glCreateProgram);
        com.bumptech.glide.d.i("glLinkProgram");
        GLES20.glDeleteShader(glCreateShader);
        GLES20.glDeleteShader(glCreateShader2);
        e.f20772n = glCreateProgram;
        e.f20773o = GLES20.glGetAttribLocation(glCreateProgram, "aPosition");
        e.f20774p = GLES20.glGetAttribLocation(e.f20772n, "aTexCoords");
        e.f20776r = GLES20.glGetUniformLocation(e.f20772n, "uMVPMatrix");
        e.f20775q = GLES20.glGetUniformLocation(e.f20772n, "uTexture");
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        e.f20771m = iArr[0];
    }

    public void release() {
        int[] iArr;
        e eVar = this.wallpaper;
        if (eVar != null && (iArr = eVar.f20785k) != null) {
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            com.bumptech.glide.d.i("Destroy picture");
        }
        stopTransition();
        this.scheduler.shutdown();
    }

    public void setBiasRange(int i6) {
        this.biasRange = (i6 * MAX_BIAS_RANGE) + 0.03f;
        preCalculate();
        ((d) this.mCallbacks).b();
    }

    public void setDelay(int i6) {
        this.delay = i6;
    }

    public void setIsDefaultWallpaper(boolean z5) {
        this.isDefaultWallpaper = z5;
        this.needsRefreshWallpaper = true;
        ((d) this.mCallbacks).b();
    }

    public void setOffset(float f6, float f7) {
        if (this.scrollMode) {
            this.scrollOffsetXBackup = f6;
            offerScrollOffset(f6);
        } else {
            this.scrollOffsetXBackup = f6;
        }
    }

    public void setOffsetStep(float f6, float f7) {
        if (this.scrollStep != f6) {
            this.scrollStep = f6;
            preCalculate();
        }
    }

    public void setOrientationAngle(float f6, float f7) {
        this.orientationOffsetX = (float) (Math.sin(f6) * this.biasRange);
        this.orientationOffsetY = (float) (Math.sin(f7) * this.biasRange);
    }

    public void setScrollMode(boolean z5) {
        this.scrollMode = z5;
        if (z5) {
            offerScrollOffset(this.scrollOffsetXBackup);
            return;
        }
        synchronized (this.scrollOffsetXQueue) {
            this.scrollOffsetXQueue.clear();
            this.scrollOffsetXQueue.offerLast(Float.valueOf(0.5f));
        }
    }

    public void startTransition() {
        try {
            stopTransition();
            this.transitionHandle = this.scheduler.scheduleAtFixedRate(this.transition, 0L, 16L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void stopTransition() {
        ScheduledFuture<?> scheduledFuture = this.transitionHandle;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }
}
