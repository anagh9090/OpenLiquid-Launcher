package com.google.android.renderscript;

import I4.d;
import android.graphics.Bitmap;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class ToolkitKt {
    private static final String externalName = "RenderScript Toolkit";

    /* loaded from: classes.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final Bitmap createCompatibleBitmap(Bitmap bitmap) {
        d.e(bitmap, "inputBitmap");
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), config);
    }

    public static final int paddedSize(int i6) {
        if (i6 == 3) {
            return 4;
        }
        return i6;
    }

    public static final void validateBitmap(String str, Bitmap bitmap, boolean z5) {
        d.e(str, "function");
        d.e(bitmap, "inputBitmap");
        if (z5) {
            if (bitmap.getConfig() != Bitmap.Config.ARGB_8888 && bitmap.getConfig() != Bitmap.Config.ALPHA_8) {
                StringBuilder p5 = AbstractC1854a.p("RenderScript Toolkit. ", str, " supports only ARGB_8888 and ALPHA_8 bitmaps. ");
                p5.append(bitmap.getConfig());
                p5.append(" provided.");
                throw new IllegalArgumentException(p5.toString().toString());
            }
        } else if (bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
            StringBuilder p6 = AbstractC1854a.p("RenderScript Toolkit. ", str, " supports only ARGB_8888. ");
            p6.append(bitmap.getConfig());
            p6.append(" provided.");
            throw new IllegalArgumentException(p6.toString().toString());
        }
        if (vectorSize(bitmap) * bitmap.getWidth() == bitmap.getRowBytes()) {
            return;
        }
        StringBuilder p7 = AbstractC1854a.p("RenderScript Toolkit ", str, ". Only bitmaps with rowSize equal to the width * vectorSize are currently supported. Provided were rowBytes=");
        p7.append(bitmap.getRowBytes());
        p7.append(", width={");
        p7.append(bitmap.getWidth());
        p7.append(", and vectorSize=");
        p7.append(vectorSize(bitmap));
        p7.append('.');
        throw new IllegalArgumentException(p7.toString().toString());
    }

    public static /* synthetic */ void validateBitmap$default(String str, Bitmap bitmap, boolean z5, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z5 = true;
        }
        validateBitmap(str, bitmap, z5);
    }

    public static final void validateHistogramDotCoefficients(float[] fArr, int i6) {
        if (fArr != null && fArr.length != i6) {
            throw new IllegalArgumentException(AbstractC1854a.n(i6, "RenderScript Toolkit histogramDot. The coefficients should be null or have ", " values.").toString());
        }
        if (fArr != null) {
            float f6 = 0.0f;
            for (int i7 = 0; i7 < i6; i7++) {
                float f7 = fArr[i7];
                if (f7 >= 0.0f) {
                    f6 += f7;
                } else {
                    throw new IllegalArgumentException(("RenderScript Toolkit histogramDot. Coefficients should not be negative. Coefficient " + i7 + " was " + fArr[i7] + '.').toString());
                }
            }
            if (f6 > 1.0f) {
                throw new IllegalArgumentException(("RenderScript Toolkit histogramDot. Coefficients should add to 1 or less. Their sum is " + f6 + '.').toString());
            }
        }
    }

    public static final void validateRestriction(String str, Bitmap bitmap, Range2d range2d) {
        d.e(str, "tag");
        d.e(bitmap, "bitmap");
        validateRestriction(str, bitmap.getWidth(), bitmap.getHeight(), range2d);
    }

    public static /* synthetic */ void validateRestriction$default(String str, Bitmap bitmap, Range2d range2d, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            range2d = null;
        }
        validateRestriction(str, bitmap, range2d);
    }

    public static final int vectorSize(Bitmap bitmap) {
        int i6;
        d.e(bitmap, "bitmap");
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            i6 = -1;
        } else {
            i6 = WhenMappings.$EnumSwitchMapping$0[config.ordinal()];
        }
        if (i6 != 1) {
            if (i6 == 2) {
                return 1;
            }
            throw new IllegalArgumentException("RenderScript Toolkit. Only ARGB_8888 and ALPHA_8 Bitmap are supported.");
        }
        return 4;
    }

    public static final void validateRestriction(String str, int i6, int i7, Range2d range2d) {
        d.e(str, "tag");
        if (range2d == null) {
            return;
        }
        if (range2d.getStartX() < i6 && range2d.getEndX() <= i6) {
            if (range2d.getStartY() < i7 && range2d.getEndY() <= i7) {
                if (range2d.getStartX() < range2d.getEndX()) {
                    if (range2d.getStartY() < range2d.getEndY()) {
                        return;
                    }
                    StringBuilder p5 = AbstractC1854a.p("RenderScript Toolkit ", str, ". Restriction startY should be less than endY. ");
                    p5.append(range2d.getStartY());
                    p5.append(" and ");
                    p5.append(range2d.getEndY());
                    p5.append(" were provided respectively.");
                    throw new IllegalArgumentException(p5.toString().toString());
                }
                StringBuilder p6 = AbstractC1854a.p("RenderScript Toolkit ", str, ". Restriction startX should be less than endX. ");
                p6.append(range2d.getStartX());
                p6.append(" and ");
                p6.append(range2d.getEndX());
                p6.append(" were provided respectively.");
                throw new IllegalArgumentException(p6.toString().toString());
            }
            throw new IllegalArgumentException(("RenderScript Toolkit " + str + ". sizeY should be greater than restriction.startY and greater or equal to restriction.endY. " + i7 + ", " + range2d.getStartY() + ", and " + range2d.getEndY() + " were provided respectively.").toString());
        }
        throw new IllegalArgumentException(("RenderScript Toolkit " + str + ". sizeX should be greater than restriction.startX and greater or equal to restriction.endX. " + i6 + ", " + range2d.getStartX() + ", and " + range2d.getEndX() + " were provided respectively.").toString());
    }

    public static /* synthetic */ void validateRestriction$default(String str, int i6, int i7, Range2d range2d, int i8, Object obj) {
        if ((i8 & 8) != 0) {
            range2d = null;
        }
        validateRestriction(str, i6, i7, range2d);
    }
}
