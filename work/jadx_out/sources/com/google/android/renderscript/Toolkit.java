package com.google.android.renderscript;

import I4.d;
import android.graphics.Bitmap;
import com.google.android.gms.internal.ads.Up;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Toolkit {
    public static final Toolkit INSTANCE;
    private static long nativeHandle;

    static {
        Toolkit toolkit = new Toolkit();
        INSTANCE = toolkit;
        System.loadLibrary("renderscript-toolkit");
        nativeHandle = toolkit.createNative();
    }

    private Toolkit() {
    }

    public static /* synthetic */ void blend$default(Toolkit toolkit, BlendingMode blendingMode, byte[] bArr, byte[] bArr2, int i6, int i7, Range2d range2d, int i8, Object obj) {
        if ((i8 & 32) != 0) {
            range2d = null;
        }
        toolkit.blend(blendingMode, bArr, bArr2, i6, i7, range2d);
    }

    public static /* synthetic */ byte[] blur$default(Toolkit toolkit, byte[] bArr, int i6, int i7, int i8, int i9, Range2d range2d, int i10, Object obj) {
        int i11 = (i10 & 16) != 0 ? 5 : i9;
        if ((i10 & 32) != 0) {
            range2d = null;
        }
        return toolkit.blur(bArr, i6, i7, i8, i11, range2d);
    }

    public static /* synthetic */ void blurInto$default(Toolkit toolkit, Bitmap bitmap, Bitmap bitmap2, int i6, Range2d range2d, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            i6 = 5;
        }
        if ((i7 & 8) != 0) {
            range2d = null;
        }
        toolkit.blurInto(bitmap, bitmap2, i6, range2d);
    }

    public static /* synthetic */ byte[] colorMatrix$default(Toolkit toolkit, byte[] bArr, int i6, int i7, int i8, int i9, float[] fArr, float[] fArr2, Range2d range2d, int i10, Object obj) {
        return toolkit.colorMatrix(bArr, i6, i7, i8, i9, fArr, (i10 & 64) != 0 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : fArr2, (i10 & 128) != 0 ? null : range2d);
    }

    public static /* synthetic */ byte[] convolve$default(Toolkit toolkit, byte[] bArr, int i6, int i7, int i8, float[] fArr, Range2d range2d, int i9, Object obj) {
        if ((i9 & 32) != 0) {
            range2d = null;
        }
        return toolkit.convolve(bArr, i6, i7, i8, fArr, range2d);
    }

    private final native long createNative();

    private final native void destroyNative(long j6);

    public static /* synthetic */ int[] histogram$default(Toolkit toolkit, byte[] bArr, int i6, int i7, int i8, Range2d range2d, int i9, Object obj) {
        if ((i9 & 16) != 0) {
            range2d = null;
        }
        return toolkit.histogram(bArr, i6, i7, i8, range2d);
    }

    public static /* synthetic */ int[] histogramDot$default(Toolkit toolkit, byte[] bArr, int i6, int i7, int i8, float[] fArr, Range2d range2d, int i9, Object obj) {
        if ((i9 & 16) != 0) {
            fArr = null;
        }
        if ((i9 & 32) != 0) {
            range2d = null;
        }
        return toolkit.histogramDot(bArr, i6, i7, i8, fArr, range2d);
    }

    public static /* synthetic */ byte[] lut$default(Toolkit toolkit, byte[] bArr, int i6, int i7, LookupTable lookupTable, Range2d range2d, int i8, Object obj) {
        if ((i8 & 16) != 0) {
            range2d = null;
        }
        return toolkit.lut(bArr, i6, i7, lookupTable, range2d);
    }

    public static /* synthetic */ byte[] lut3d$default(Toolkit toolkit, byte[] bArr, int i6, int i7, Rgba3dArray rgba3dArray, Range2d range2d, int i8, Object obj) {
        if ((i8 & 16) != 0) {
            range2d = null;
        }
        return toolkit.lut3d(bArr, i6, i7, rgba3dArray, range2d);
    }

    private final native void nativeBlend(long j6, int i6, byte[] bArr, byte[] bArr2, int i7, int i8, Range2d range2d);

    private final native void nativeBlendBitmap(long j6, int i6, Bitmap bitmap, Bitmap bitmap2, Range2d range2d);

    private final native void nativeBlur(long j6, byte[] bArr, int i6, int i7, int i8, int i9, byte[] bArr2, Range2d range2d);

    private final native void nativeBlurBitmap(long j6, Bitmap bitmap, Bitmap bitmap2, int i6, Range2d range2d);

    private final native void nativeColorMatrix(long j6, byte[] bArr, int i6, int i7, int i8, byte[] bArr2, int i9, float[] fArr, float[] fArr2, Range2d range2d);

    private final native void nativeColorMatrixBitmap(long j6, Bitmap bitmap, Bitmap bitmap2, float[] fArr, float[] fArr2, Range2d range2d);

    private final native void nativeConvolve(long j6, byte[] bArr, int i6, int i7, int i8, byte[] bArr2, float[] fArr, Range2d range2d);

    private final native void nativeConvolveBitmap(long j6, Bitmap bitmap, Bitmap bitmap2, float[] fArr, Range2d range2d);

    private final native void nativeHistogram(long j6, byte[] bArr, int i6, int i7, int i8, int[] iArr, Range2d range2d);

    private final native void nativeHistogramBitmap(long j6, Bitmap bitmap, int[] iArr, Range2d range2d);

    private final native void nativeHistogramDot(long j6, byte[] bArr, int i6, int i7, int i8, int[] iArr, float[] fArr, Range2d range2d);

    private final native void nativeHistogramDotBitmap(long j6, Bitmap bitmap, int[] iArr, float[] fArr, Range2d range2d);

    private final native void nativeLut(long j6, byte[] bArr, byte[] bArr2, int i6, int i7, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, Range2d range2d);

    private final native void nativeLut3d(long j6, byte[] bArr, byte[] bArr2, int i6, int i7, byte[] bArr3, int i8, int i9, int i10, Range2d range2d);

    private final native void nativeLut3dBitmap(long j6, Bitmap bitmap, Bitmap bitmap2, byte[] bArr, int i6, int i7, int i8, Range2d range2d);

    private final native void nativeLutBitmap(long j6, Bitmap bitmap, Bitmap bitmap2, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, Range2d range2d);

    private final native void nativeResize(long j6, byte[] bArr, int i6, int i7, int i8, byte[] bArr2, int i9, int i10, Range2d range2d);

    private final native void nativeResizeBitmap(long j6, Bitmap bitmap, Bitmap bitmap2, Range2d range2d);

    private final native void nativeYuvToRgb(long j6, byte[] bArr, byte[] bArr2, int i6, int i7, int i8);

    private final native void nativeYuvToRgbBitmap(long j6, byte[] bArr, int i6, int i7, Bitmap bitmap, int i8);

    public static /* synthetic */ byte[] resize$default(Toolkit toolkit, byte[] bArr, int i6, int i7, int i8, int i9, int i10, Range2d range2d, int i11, Object obj) {
        return toolkit.resize(bArr, i6, i7, i8, i9, i10, (i11 & 64) != 0 ? null : range2d);
    }

    public final void blend(BlendingMode blendingMode, Bitmap bitmap, Bitmap bitmap2) {
        d.e(blendingMode, "mode");
        d.e(bitmap, "sourceBitmap");
        d.e(bitmap2, "destBitmap");
        blend$default(this, blendingMode, bitmap, bitmap2, null, 8, null);
    }

    public final Bitmap blur(Bitmap bitmap) {
        d.e(bitmap, "inputBitmap");
        return blur$default(this, bitmap, 0, null, 6, null);
    }

    public final void blurInto(Bitmap bitmap, Bitmap bitmap2) {
        d.e(bitmap, "inputBitmap");
        d.e(bitmap2, "outputBitmap");
        blurInto$default(this, bitmap, bitmap2, 0, null, 12, null);
    }

    public final Bitmap colorMatrix(Bitmap bitmap, float[] fArr) {
        d.e(bitmap, "inputBitmap");
        d.e(fArr, "matrix");
        return colorMatrix$default(this, bitmap, fArr, null, null, 12, null);
    }

    public final Bitmap convolve(Bitmap bitmap, float[] fArr) {
        d.e(bitmap, "inputBitmap");
        d.e(fArr, "coefficients");
        return convolve$default(this, bitmap, fArr, null, 4, null);
    }

    public final float[] getGreyScaleColorMatrix() {
        return new float[]{0.299f, 0.299f, 0.299f, 0.0f, 0.587f, 0.587f, 0.587f, 0.0f, 0.114f, 0.114f, 0.114f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public final float[] getIdentityMatrix() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public final float[] getRgbToYuvMatrix() {
        return new float[]{0.299f, -0.14713f, 0.615f, 0.0f, 0.587f, -0.28886f, -0.51499f, 0.0f, 0.114f, 0.436f, -0.10001f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public final float[] getYuvToRgbMatrix() {
        return new float[]{1.0f, 1.0f, 1.0f, 0.0f, 0.0f, -0.39465f, 2.03211f, 0.0f, 1.13983f, -0.5806f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public final int[] histogram(Bitmap bitmap) {
        d.e(bitmap, "inputBitmap");
        return histogram$default(this, bitmap, null, 2, null);
    }

    public final int[] histogramDot(Bitmap bitmap) {
        d.e(bitmap, "inputBitmap");
        return histogramDot$default(this, bitmap, null, null, 6, null);
    }

    public final Bitmap lut(Bitmap bitmap, LookupTable lookupTable) {
        d.e(bitmap, "inputBitmap");
        d.e(lookupTable, "table");
        return lut$default(this, bitmap, lookupTable, null, 4, null);
    }

    public final Bitmap lut3d(Bitmap bitmap, Rgba3dArray rgba3dArray) {
        d.e(bitmap, "inputBitmap");
        d.e(rgba3dArray, "cube");
        return lut3d$default(this, bitmap, rgba3dArray, null, 4, null);
    }

    public final Bitmap resize(Bitmap bitmap, int i6, int i7) {
        d.e(bitmap, "inputBitmap");
        return resize$default(this, bitmap, i6, i7, null, 8, null);
    }

    public final void shutdown() {
        destroyNative(nativeHandle);
        nativeHandle = 0L;
    }

    public final byte[] yuvToRgb(byte[] bArr, int i6, int i7, YuvFormat yuvFormat) {
        d.e(bArr, "inputArray");
        d.e(yuvFormat, "format");
        if (i6 % 2 == 0 && i7 % 2 == 0) {
            byte[] bArr2 = new byte[i6 * i7 * 4];
            nativeYuvToRgb(nativeHandle, bArr, bArr2, i6, i7, yuvFormat.getValue());
            return bArr2;
        }
        throw new IllegalArgumentException(("RenderScript Toolkit yuvToRgb. Non-even dimensions are not supported. " + i6 + " and " + i7 + " were provided.").toString());
    }

    public final Bitmap yuvToRgbBitmap(byte[] bArr, int i6, int i7, YuvFormat yuvFormat) {
        d.e(bArr, "inputArray");
        d.e(yuvFormat, "format");
        if (i6 % 2 == 0 && i7 % 2 == 0) {
            Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
            d.d(createBitmap, "createBitmap(...)");
            nativeYuvToRgbBitmap(nativeHandle, bArr, i6, i7, createBitmap, yuvFormat.getValue());
            return createBitmap;
        }
        throw new IllegalArgumentException(("RenderScript Toolkit yuvToRgbBitmap. Non-even dimensions are not supported. " + i6 + " and " + i7 + " were provided.").toString());
    }

    public static /* synthetic */ void blend$default(Toolkit toolkit, BlendingMode blendingMode, Bitmap bitmap, Bitmap bitmap2, Range2d range2d, int i6, Object obj) {
        if ((i6 & 8) != 0) {
            range2d = null;
        }
        toolkit.blend(blendingMode, bitmap, bitmap2, range2d);
    }

    public static /* synthetic */ Bitmap blur$default(Toolkit toolkit, Bitmap bitmap, int i6, Range2d range2d, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 5;
        }
        if ((i7 & 4) != 0) {
            range2d = null;
        }
        return toolkit.blur(bitmap, i6, range2d);
    }

    public static /* synthetic */ Bitmap convolve$default(Toolkit toolkit, Bitmap bitmap, float[] fArr, Range2d range2d, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            range2d = null;
        }
        return toolkit.convolve(bitmap, fArr, range2d);
    }

    public static /* synthetic */ int[] histogram$default(Toolkit toolkit, Bitmap bitmap, Range2d range2d, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            range2d = null;
        }
        return toolkit.histogram(bitmap, range2d);
    }

    public static /* synthetic */ int[] histogramDot$default(Toolkit toolkit, Bitmap bitmap, float[] fArr, Range2d range2d, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            fArr = null;
        }
        if ((i6 & 4) != 0) {
            range2d = null;
        }
        return toolkit.histogramDot(bitmap, fArr, range2d);
    }

    public static /* synthetic */ Bitmap lut$default(Toolkit toolkit, Bitmap bitmap, LookupTable lookupTable, Range2d range2d, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            range2d = null;
        }
        return toolkit.lut(bitmap, lookupTable, range2d);
    }

    public static /* synthetic */ Bitmap lut3d$default(Toolkit toolkit, Bitmap bitmap, Rgba3dArray rgba3dArray, Range2d range2d, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            range2d = null;
        }
        return toolkit.lut3d(bitmap, rgba3dArray, range2d);
    }

    public static /* synthetic */ Bitmap resize$default(Toolkit toolkit, Bitmap bitmap, int i6, int i7, Range2d range2d, int i8, Object obj) {
        if ((i8 & 8) != 0) {
            range2d = null;
        }
        return toolkit.resize(bitmap, i6, i7, range2d);
    }

    public final void blend(BlendingMode blendingMode, byte[] bArr, byte[] bArr2, int i6, int i7) {
        d.e(blendingMode, "mode");
        d.e(bArr, "sourceArray");
        d.e(bArr2, "destArray");
        blend$default(this, blendingMode, bArr, bArr2, i6, i7, null, 32, null);
    }

    public final Bitmap blur(Bitmap bitmap, int i6) {
        d.e(bitmap, "inputBitmap");
        return blur$default(this, bitmap, i6, null, 4, null);
    }

    public final void blurInto(Bitmap bitmap, Bitmap bitmap2, int i6) {
        d.e(bitmap, "inputBitmap");
        d.e(bitmap2, "outputBitmap");
        blurInto$default(this, bitmap, bitmap2, i6, null, 8, null);
    }

    public final Bitmap colorMatrix(Bitmap bitmap, float[] fArr, float[] fArr2) {
        d.e(bitmap, "inputBitmap");
        d.e(fArr, "matrix");
        d.e(fArr2, "addVector");
        return colorMatrix$default(this, bitmap, fArr, fArr2, null, 8, null);
    }

    public final byte[] convolve(byte[] bArr, int i6, int i7, int i8, float[] fArr) {
        d.e(bArr, "inputArray");
        d.e(fArr, "coefficients");
        return convolve$default(this, bArr, i6, i7, i8, fArr, null, 32, null);
    }

    public final int[] histogram(byte[] bArr, int i6, int i7, int i8) {
        d.e(bArr, "inputArray");
        return histogram$default(this, bArr, i6, i7, i8, null, 16, null);
    }

    public final int[] histogramDot(Bitmap bitmap, float[] fArr) {
        d.e(bitmap, "inputBitmap");
        return histogramDot$default(this, bitmap, fArr, null, 4, null);
    }

    public final byte[] lut(byte[] bArr, int i6, int i7, LookupTable lookupTable) {
        d.e(bArr, "inputArray");
        d.e(lookupTable, "table");
        return lut$default(this, bArr, i6, i7, lookupTable, null, 16, null);
    }

    public final byte[] lut3d(byte[] bArr, int i6, int i7, Rgba3dArray rgba3dArray) {
        d.e(bArr, "inputArray");
        d.e(rgba3dArray, "cube");
        return lut3d$default(this, bArr, i6, i7, rgba3dArray, null, 16, null);
    }

    public final byte[] resize(byte[] bArr, int i6, int i7, int i8, int i9, int i10) {
        d.e(bArr, "inputArray");
        return resize$default(this, bArr, i6, i7, i8, i9, i10, null, 64, null);
    }

    public static /* synthetic */ Bitmap colorMatrix$default(Toolkit toolkit, Bitmap bitmap, float[] fArr, float[] fArr2, Range2d range2d, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            fArr2 = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        }
        if ((i6 & 8) != 0) {
            range2d = null;
        }
        return toolkit.colorMatrix(bitmap, fArr, fArr2, range2d);
    }

    public final void blend(BlendingMode blendingMode, byte[] bArr, byte[] bArr2, int i6, int i7, Range2d range2d) {
        d.e(blendingMode, "mode");
        d.e(bArr, "sourceArray");
        d.e(bArr2, "destArray");
        int i8 = i6 * i7 * 4;
        if (bArr.length >= i8) {
            if (bArr2.length >= i8) {
                ToolkitKt.validateRestriction("blend", i6, i7, range2d);
                nativeBlend(nativeHandle, blendingMode.getValue(), bArr, bArr2, i6, i7, range2d);
                return;
            }
            throw new IllegalArgumentException(("RenderScript Toolkit blend. sourceArray is too small for the given dimensions. " + i6 + '*' + i7 + "*4 < " + bArr.length + '.').toString());
        }
        throw new IllegalArgumentException(("RenderScript Toolkit blend. sourceArray is too small for the given dimensions. " + i6 + '*' + i7 + "*4 < " + bArr.length + '.').toString());
    }

    public final byte[] blur(byte[] bArr, int i6, int i7, int i8) {
        d.e(bArr, "inputArray");
        return blur$default(this, bArr, i6, i7, i8, 0, null, 48, null);
    }

    public final void blurInto(Bitmap bitmap, Bitmap bitmap2, int i6, Range2d range2d) {
        d.e(bitmap, "inputBitmap");
        d.e(bitmap2, "outputBitmap");
        ToolkitKt.validateBitmap$default("blurInto", bitmap, false, 4, null);
        ToolkitKt.validateBitmap$default("blurInto", bitmap2, false, 4, null);
        if (bitmap.getWidth() == bitmap2.getWidth() && bitmap.getHeight() == bitmap2.getHeight()) {
            if (bitmap.getConfig() == bitmap2.getConfig()) {
                if (1 <= i6 && i6 < 26) {
                    ToolkitKt.validateRestriction("blurInto", bitmap.getWidth(), bitmap.getHeight(), range2d);
                    nativeBlurBitmap(nativeHandle, bitmap, bitmap2, i6, range2d);
                    return;
                }
                throw new IllegalArgumentException(AbstractC1854a.n(i6, "RenderScript Toolkit blurInto. The radius should be between 1 and 25. ", " provided.").toString());
            }
            throw new IllegalArgumentException(("RenderScript Toolkit blurInto. Input and output bitmaps must have the same config. " + bitmap.getConfig() + " and " + bitmap2.getConfig() + " provided.").toString());
        }
        throw new IllegalArgumentException(("RenderScript Toolkit blurInto. Input and output bitmaps must have the same dimensions. " + bitmap.getWidth() + 'x' + bitmap.getHeight() + " and " + bitmap2.getWidth() + 'x' + bitmap2.getHeight() + " provided.").toString());
    }

    public final byte[] colorMatrix(byte[] bArr, int i6, int i7, int i8, int i9, float[] fArr) {
        d.e(bArr, "inputArray");
        d.e(fArr, "matrix");
        return colorMatrix$default(this, bArr, i6, i7, i8, i9, fArr, null, null, 192, null);
    }

    public final byte[] convolve(byte[] bArr, int i6, int i7, int i8, float[] fArr, Range2d range2d) {
        d.e(bArr, "inputArray");
        d.e(fArr, "coefficients");
        if (1 <= i6 && i6 < 5) {
            if (bArr.length >= i7 * i8 * i6) {
                if (fArr.length != 9 && fArr.length != 25) {
                    throw new IllegalArgumentException(Up.p(new StringBuilder("RenderScript Toolkit convolve. Only 3x3 or 5x5 convolutions are supported. "), fArr.length, " coefficients provided.").toString());
                }
                ToolkitKt.validateRestriction("convolve", i7, i8, range2d);
                byte[] bArr2 = new byte[bArr.length];
                nativeConvolve(nativeHandle, bArr, i6, i7, i8, bArr2, fArr, range2d);
                return bArr2;
            }
            throw new IllegalArgumentException(("RenderScript Toolkit convolve. inputArray is too small for the given dimensions. " + i7 + '*' + i8 + '*' + i6 + " < " + bArr.length + '.').toString());
        }
        throw new IllegalArgumentException(AbstractC1854a.n(i6, "RenderScript Toolkit convolve. The vectorSize should be between 1 and 4. ", " provided.").toString());
    }

    public final int[] histogram(byte[] bArr, int i6, int i7, int i8, Range2d range2d) {
        d.e(bArr, "inputArray");
        if (1 <= i6 && i6 < 5) {
            if (bArr.length >= i7 * i8 * i6) {
                ToolkitKt.validateRestriction("histogram", i7, i8, range2d);
                int[] iArr = new int[ToolkitKt.paddedSize(i6) * 256];
                nativeHistogram(nativeHandle, bArr, i6, i7, i8, iArr, range2d);
                return iArr;
            }
            throw new IllegalArgumentException(("RenderScript Toolkit histogram. inputArray is too small for the given dimensions. " + i7 + '*' + i8 + '*' + i6 + " < " + bArr.length + '.').toString());
        }
        throw new IllegalArgumentException(AbstractC1854a.n(i6, "RenderScript Toolkit histogram. The vectorSize should be between 1 and 4. ", " provided.").toString());
    }

    public final int[] histogramDot(byte[] bArr, int i6, int i7, int i8) {
        d.e(bArr, "inputArray");
        return histogramDot$default(this, bArr, i6, i7, i8, null, null, 48, null);
    }

    public final byte[] lut(byte[] bArr, int i6, int i7, LookupTable lookupTable, Range2d range2d) {
        d.e(bArr, "inputArray");
        d.e(lookupTable, "table");
        if (bArr.length >= i6 * i7 * 4) {
            ToolkitKt.validateRestriction("lut", i6, i7, range2d);
            byte[] bArr2 = new byte[bArr.length];
            nativeLut(nativeHandle, bArr, bArr2, i6, i7, lookupTable.getRed(), lookupTable.getGreen(), lookupTable.getBlue(), lookupTable.getAlpha(), range2d);
            return bArr2;
        }
        throw new IllegalArgumentException(("RenderScript Toolkit lut. inputArray is too small for the given dimensions. " + i6 + '*' + i7 + "*4 < " + bArr.length + '.').toString());
    }

    public final byte[] lut3d(byte[] bArr, int i6, int i7, Rgba3dArray rgba3dArray, Range2d range2d) {
        d.e(bArr, "inputArray");
        d.e(rgba3dArray, "cube");
        if (bArr.length >= i6 * i7 * 4) {
            if (rgba3dArray.getSizeX() >= 2 && rgba3dArray.getSizeY() >= 2 && rgba3dArray.getSizeZ() >= 2 && rgba3dArray.getSizeX() <= 256 && rgba3dArray.getSizeY() <= 256 && rgba3dArray.getSizeZ() <= 256) {
                ToolkitKt.validateRestriction("lut3d", i6, i7, range2d);
                byte[] bArr2 = new byte[bArr.length];
                nativeLut3d(nativeHandle, bArr, bArr2, i6, i7, rgba3dArray.getValues(), rgba3dArray.getSizeX(), rgba3dArray.getSizeY(), rgba3dArray.getSizeZ(), range2d);
                return bArr2;
            }
            throw new IllegalArgumentException(("RenderScript Toolkit lut3d. The dimensions of the cube should be between 2 and 256. (" + rgba3dArray.getSizeX() + ", " + rgba3dArray.getSizeY() + ", " + rgba3dArray.getSizeZ() + ") provided.").toString());
        }
        throw new IllegalArgumentException(("RenderScript Toolkit lut3d. inputArray is too small for the given dimensions. " + i6 + '*' + i7 + "*4 < " + bArr.length + '.').toString());
    }

    public final byte[] resize(byte[] bArr, int i6, int i7, int i8, int i9, int i10, Range2d range2d) {
        d.e(bArr, "inputArray");
        if (1 <= i6 && i6 < 5) {
            if (bArr.length >= i7 * i8 * i6) {
                ToolkitKt.validateRestriction("resize", i9, i10, range2d);
                byte[] bArr2 = new byte[ToolkitKt.paddedSize(i6) * i9 * i10];
                nativeResize(nativeHandle, bArr, i6, i7, i8, bArr2, i9, i10, range2d);
                return bArr2;
            }
            throw new IllegalArgumentException(("RenderScript Toolkit resize. inputArray is too small for the given dimensions. " + i7 + '*' + i8 + '*' + i6 + " < " + bArr.length + '.').toString());
        }
        throw new IllegalArgumentException(AbstractC1854a.n(i6, "RenderScript Toolkit resize. The vectorSize should be between 1 and 4. ", " provided.").toString());
    }

    public final byte[] blur(byte[] bArr, int i6, int i7, int i8, int i9) {
        d.e(bArr, "inputArray");
        return blur$default(this, bArr, i6, i7, i8, i9, null, 32, null);
    }

    public final byte[] colorMatrix(byte[] bArr, int i6, int i7, int i8, int i9, float[] fArr, float[] fArr2) {
        d.e(bArr, "inputArray");
        d.e(fArr, "matrix");
        d.e(fArr2, "addVector");
        return colorMatrix$default(this, bArr, i6, i7, i8, i9, fArr, fArr2, null, 128, null);
    }

    public final int[] histogramDot(byte[] bArr, int i6, int i7, int i8, float[] fArr) {
        d.e(bArr, "inputArray");
        return histogramDot$default(this, bArr, i6, i7, i8, fArr, null, 32, null);
    }

    public final byte[] blur(byte[] bArr, int i6, int i7, int i8, int i9, Range2d range2d) {
        d.e(bArr, "inputArray");
        if (i6 != 1 && i6 != 4) {
            throw new IllegalArgumentException(AbstractC1854a.n(i6, "RenderScript Toolkit blur. The vectorSize should be 1 or 4. ", " provided.").toString());
        }
        if (bArr.length >= i7 * i8 * i6) {
            if (1 <= i9 && i9 < 26) {
                ToolkitKt.validateRestriction("blur", i7, i8, range2d);
                byte[] bArr2 = new byte[bArr.length];
                nativeBlur(nativeHandle, bArr, i6, i7, i8, i9, bArr2, range2d);
                return bArr2;
            }
            throw new IllegalArgumentException(AbstractC1854a.n(i9, "RenderScript Toolkit blur. The radius should be between 1 and 25. ", " provided.").toString());
        }
        throw new IllegalArgumentException(("RenderScript Toolkit blur. inputArray is too small for the given dimensions. " + i7 + '*' + i8 + '*' + i6 + " < " + bArr.length + '.').toString());
    }

    public final byte[] colorMatrix(byte[] bArr, int i6, int i7, int i8, int i9, float[] fArr, float[] fArr2, Range2d range2d) {
        d.e(bArr, "inputArray");
        d.e(fArr, "matrix");
        d.e(fArr2, "addVector");
        if (1 > i6 || i6 >= 5) {
            throw new IllegalArgumentException(AbstractC1854a.n(i6, "RenderScript Toolkit colorMatrix. The inputVectorSize should be between 1 and 4. ", " provided.").toString());
        }
        if (1 <= i9 && i9 < 5) {
            int i10 = i7 * i8;
            if (bArr.length >= i10 * i6) {
                if (fArr.length == 16) {
                    if (fArr2.length == 4) {
                        ToolkitKt.validateRestriction("colorMatrix", i7, i8, range2d);
                        byte[] bArr2 = new byte[ToolkitKt.paddedSize(i9) * i10];
                        nativeColorMatrix(nativeHandle, bArr, i6, i7, i8, bArr2, i9, fArr, fArr2, range2d);
                        return bArr2;
                    }
                    throw new IllegalArgumentException(Up.p(new StringBuilder("RenderScript Toolkit colorMatrix. addVector should have 4 entries. "), fArr2.length, " provided.").toString());
                }
                throw new IllegalArgumentException(Up.p(new StringBuilder("RenderScript Toolkit colorMatrix. matrix should have 16 entries. "), fArr.length, " provided.").toString());
            }
            throw new IllegalArgumentException(("RenderScript Toolkit colorMatrix. inputArray is too small for the given dimensions. " + i7 + '*' + i8 + '*' + i6 + " < " + bArr.length + '.').toString());
        }
        throw new IllegalArgumentException(AbstractC1854a.n(i9, "RenderScript Toolkit colorMatrix. The outputVectorSize should be between 1 and 4. ", " provided.").toString());
    }

    public final int[] histogramDot(byte[] bArr, int i6, int i7, int i8, float[] fArr, Range2d range2d) {
        d.e(bArr, "inputArray");
        if (1 <= i6 && i6 < 5) {
            if (bArr.length >= i7 * i8 * i6) {
                ToolkitKt.validateHistogramDotCoefficients(fArr, i6);
                ToolkitKt.validateRestriction("histogramDot", i7, i8, range2d);
                int[] iArr = new int[256];
                nativeHistogramDot(nativeHandle, bArr, i6, i7, i8, iArr, fArr == null ? new float[]{0.299f, 0.587f, 0.114f, 0.0f} : fArr, range2d);
                return iArr;
            }
            throw new IllegalArgumentException(("RenderScript Toolkit histogramDot. inputArray is too small for the given dimensions. " + i7 + '*' + i8 + '*' + i6 + " < " + bArr.length + '.').toString());
        }
        throw new IllegalArgumentException(AbstractC1854a.n(i6, "RenderScript Toolkit histogramDot. The vectorSize should be between 1 and 4. ", " provided.").toString());
    }

    public final void blend(BlendingMode blendingMode, Bitmap bitmap, Bitmap bitmap2, Range2d range2d) {
        d.e(blendingMode, "mode");
        d.e(bitmap, "sourceBitmap");
        d.e(bitmap2, "destBitmap");
        ToolkitKt.validateBitmap$default("blend", bitmap, false, 4, null);
        ToolkitKt.validateBitmap$default("blend", bitmap2, false, 4, null);
        if (bitmap.getWidth() == bitmap2.getWidth() && bitmap.getHeight() == bitmap2.getHeight()) {
            if (bitmap.getConfig() == bitmap2.getConfig()) {
                ToolkitKt.validateRestriction("blend", bitmap.getWidth(), bitmap.getHeight(), range2d);
                nativeBlendBitmap(nativeHandle, blendingMode.getValue(), bitmap, bitmap2, range2d);
                return;
            }
            throw new IllegalArgumentException(("RenderScript Toolkit blend. Source and destination bitmaps should have the same config. " + bitmap.getConfig() + " and " + bitmap2.getConfig() + " provided.").toString());
        }
        throw new IllegalArgumentException(("RenderScript Toolkit blend. Source and destination bitmaps should be the same size. " + bitmap.getWidth() + 'x' + bitmap.getHeight() + " and " + bitmap2.getWidth() + 'x' + bitmap2.getHeight() + " provided.").toString());
    }

    public final Bitmap lut(Bitmap bitmap, LookupTable lookupTable, Range2d range2d) {
        d.e(bitmap, "inputBitmap");
        d.e(lookupTable, "table");
        ToolkitKt.validateBitmap$default("lut", bitmap, false, 4, null);
        ToolkitKt.validateRestriction("lut", bitmap, range2d);
        Bitmap createCompatibleBitmap = ToolkitKt.createCompatibleBitmap(bitmap);
        nativeLutBitmap(nativeHandle, bitmap, createCompatibleBitmap, lookupTable.getRed(), lookupTable.getGreen(), lookupTable.getBlue(), lookupTable.getAlpha(), range2d);
        return createCompatibleBitmap;
    }

    public final Bitmap resize(Bitmap bitmap, int i6, int i7, Range2d range2d) {
        d.e(bitmap, "inputBitmap");
        ToolkitKt.validateBitmap$default("resize", bitmap, false, 4, null);
        ToolkitKt.validateRestriction("resize", i6, i7, range2d);
        Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
        d.d(createBitmap, "createBitmap(...)");
        nativeResizeBitmap(nativeHandle, bitmap, createBitmap, range2d);
        return createBitmap;
    }

    public final int[] histogram(Bitmap bitmap, Range2d range2d) {
        d.e(bitmap, "inputBitmap");
        ToolkitKt.validateBitmap$default("histogram", bitmap, false, 4, null);
        ToolkitKt.validateRestriction("histogram", bitmap, range2d);
        int[] iArr = new int[ToolkitKt.vectorSize(bitmap) * 256];
        nativeHistogramBitmap(nativeHandle, bitmap, iArr, range2d);
        return iArr;
    }

    public final int[] histogramDot(Bitmap bitmap, float[] fArr, Range2d range2d) {
        d.e(bitmap, "inputBitmap");
        ToolkitKt.validateBitmap$default("histogramDot", bitmap, false, 4, null);
        ToolkitKt.validateHistogramDotCoefficients(fArr, ToolkitKt.vectorSize(bitmap));
        ToolkitKt.validateRestriction("histogramDot", bitmap, range2d);
        int[] iArr = new int[256];
        if (fArr == null) {
            fArr = new float[]{0.299f, 0.587f, 0.114f, 0.0f};
        }
        nativeHistogramDotBitmap(nativeHandle, bitmap, iArr, fArr, range2d);
        return iArr;
    }

    public final Bitmap lut3d(Bitmap bitmap, Rgba3dArray rgba3dArray, Range2d range2d) {
        d.e(bitmap, "inputBitmap");
        d.e(rgba3dArray, "cube");
        ToolkitKt.validateBitmap$default("lut3d", bitmap, false, 4, null);
        ToolkitKt.validateRestriction("lut3d", bitmap, range2d);
        Bitmap createCompatibleBitmap = ToolkitKt.createCompatibleBitmap(bitmap);
        nativeLut3dBitmap(nativeHandle, bitmap, createCompatibleBitmap, rgba3dArray.getValues(), rgba3dArray.getSizeX(), rgba3dArray.getSizeY(), rgba3dArray.getSizeZ(), range2d);
        return createCompatibleBitmap;
    }

    public final Bitmap blur(Bitmap bitmap, int i6, Range2d range2d) {
        d.e(bitmap, "inputBitmap");
        ToolkitKt.validateBitmap$default("blur", bitmap, false, 4, null);
        if (1 <= i6 && i6 < 26) {
            ToolkitKt.validateRestriction("blur", bitmap.getWidth(), bitmap.getHeight(), range2d);
            Bitmap createCompatibleBitmap = ToolkitKt.createCompatibleBitmap(bitmap);
            nativeBlurBitmap(nativeHandle, bitmap, createCompatibleBitmap, i6, range2d);
            return createCompatibleBitmap;
        }
        throw new IllegalArgumentException(AbstractC1854a.n(i6, "RenderScript Toolkit blur. The radius should be between 1 and 25. ", " provided.").toString());
    }

    public final Bitmap convolve(Bitmap bitmap, float[] fArr, Range2d range2d) {
        d.e(bitmap, "inputBitmap");
        d.e(fArr, "coefficients");
        ToolkitKt.validateBitmap$default("convolve", bitmap, false, 4, null);
        if (fArr.length != 9 && fArr.length != 25) {
            throw new IllegalArgumentException(Up.p(new StringBuilder("RenderScript Toolkit convolve. Only 3x3 or 5x5 convolutions are supported. "), fArr.length, " coefficients provided.").toString());
        }
        ToolkitKt.validateRestriction("convolve", bitmap, range2d);
        Bitmap createCompatibleBitmap = ToolkitKt.createCompatibleBitmap(bitmap);
        nativeConvolveBitmap(nativeHandle, bitmap, createCompatibleBitmap, fArr, range2d);
        return createCompatibleBitmap;
    }

    public final Bitmap colorMatrix(Bitmap bitmap, float[] fArr, float[] fArr2, Range2d range2d) {
        d.e(bitmap, "inputBitmap");
        d.e(fArr, "matrix");
        d.e(fArr2, "addVector");
        ToolkitKt.validateBitmap$default("colorMatrix", bitmap, false, 4, null);
        if (fArr.length == 16) {
            if (fArr2.length == 4) {
                ToolkitKt.validateRestriction("colorMatrix", bitmap.getWidth(), bitmap.getHeight(), range2d);
                Bitmap createCompatibleBitmap = ToolkitKt.createCompatibleBitmap(bitmap);
                nativeColorMatrixBitmap(nativeHandle, bitmap, createCompatibleBitmap, fArr, fArr2, range2d);
                return createCompatibleBitmap;
            }
            throw new IllegalArgumentException("RenderScript Toolkit colorMatrix. addVector should have 4 entries.");
        }
        throw new IllegalArgumentException(Up.p(new StringBuilder("RenderScript Toolkit colorMatrix. matrix should have 16 entries. "), fArr.length, " provided.").toString());
    }
}
