package H;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes.dex */
public final class j extends com.bumptech.glide.e {
    public static Font a0(FontFamily fontFamily, int i6) {
        int i7;
        int i8;
        if ((i6 & 1) != 0) {
            i7 = 700;
        } else {
            i7 = 400;
        }
        if ((i6 & 2) != 0) {
            i8 = 1;
        } else {
            i8 = 0;
        }
        FontStyle fontStyle = new FontStyle(i7, i8);
        Font font = fontFamily.getFont(0);
        int c02 = c0(fontStyle, font.getStyle());
        for (int i9 = 1; i9 < fontFamily.getSize(); i9++) {
            Font font2 = fontFamily.getFont(i9);
            int c03 = c0(fontStyle, font2.getStyle());
            if (c03 < c02) {
                font = font2;
                c02 = c03;
            }
        }
        return font;
    }

    public static FontFamily b0(L.i[] iVarArr, ContentResolver contentResolver) {
        ParcelFileDescriptor openFileDescriptor;
        FontFamily.Builder builder = null;
        for (L.i iVar : iVarArr) {
            try {
                openFileDescriptor = contentResolver.openFileDescriptor(iVar.f2035a, "r", null);
            } catch (IOException unused) {
                continue;
            }
            if (openFileDescriptor == null) {
                if (openFileDescriptor == null) {
                }
            } else {
                try {
                    Font build = new Font.Builder(openFileDescriptor).setWeight(iVar.f2037c).setSlant(iVar.f2038d ? 1 : 0).setTtcIndex(iVar.f2036b).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (Throwable th) {
                    try {
                        openFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                    break;
                }
            }
            openFileDescriptor.close();
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public static int c0(FontStyle fontStyle, FontStyle fontStyle2) {
        int i6;
        int abs = Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100;
        if (fontStyle.getSlant() == fontStyle2.getSlant()) {
            i6 = 0;
        } else {
            i6 = 2;
        }
        return abs + i6;
    }

    @Override // com.bumptech.glide.e
    public final L.i F(L.i[] iVarArr, int i6) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // com.bumptech.glide.e
    public final Typeface t(Context context, G.f fVar, Resources resources, int i6) {
        try {
            FontFamily.Builder builder = null;
            for (G.g gVar : fVar.f1221a) {
                try {
                    Font build = new Font.Builder(resources, gVar.f1226f).setWeight(gVar.f1223b).setSlant(gVar.f1224c ? 1 : 0).setTtcIndex(gVar.e).setFontVariationSettings(gVar.f1225d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(a0(build2, i6).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // com.bumptech.glide.e
    public final Typeface u(Context context, L.i[] iVarArr, int i6) {
        try {
            FontFamily b02 = b0(iVarArr, context.getContentResolver());
            if (b02 != null) {
                return new Typeface.CustomFallbackBuilder(b02).setStyle(a0(b02, i6).getStyle()).build();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bumptech.glide.e
    public final Typeface v(Context context, List list, int i6) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily b02 = b0((L.i[]) list.get(0), contentResolver);
            if (b02 != null) {
                Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(b02);
                for (int i7 = 1; i7 < list.size(); i7++) {
                    FontFamily b03 = b0((L.i[]) list.get(i7), contentResolver);
                    if (b03 != null) {
                        customFallbackBuilder.addCustomFallback(b03);
                    }
                }
                return customFallbackBuilder.setStyle(a0(b02, i6).getStyle()).build();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bumptech.glide.e
    public final Typeface w(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // com.bumptech.glide.e
    public final Typeface x(Context context, Resources resources, int i6, String str, int i7) {
        try {
            Font build = new Font.Builder(resources, i6).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }
}
