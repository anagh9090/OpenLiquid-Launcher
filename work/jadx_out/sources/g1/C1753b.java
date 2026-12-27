package g1;

import a1.C0156f;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;

/* renamed from: g1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1753b implements X0.l {

    /* renamed from: l, reason: collision with root package name */
    public static final X0.h f21438l = X0.h.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* renamed from: m, reason: collision with root package name */
    public static final X0.h f21439m = new X0.h("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, X0.h.e);

    /* renamed from: k, reason: collision with root package name */
    public final C0156f f21440k;

    public C1753b(C0156f c0156f) {
        this.f21440k = c0156f;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    @Override // X0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(Object obj, File file, X0.i iVar) {
        boolean z5;
        Bitmap bitmap = (Bitmap) ((Z0.z) obj).get();
        X0.h hVar = f21439m;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) iVar.c(hVar);
        if (compressFormat == null) {
            if (bitmap.hasAlpha()) {
                compressFormat = Bitmap.CompressFormat.PNG;
            } else {
                compressFormat = Bitmap.CompressFormat.JPEG;
            }
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i6 = s1.h.f23986a;
        SystemClock.elapsedRealtimeNanos();
        int intValue = ((Integer) iVar.c(f21438l)).intValue();
        OutputStream outputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                C0156f c0156f = this.f21440k;
                if (c0156f != null) {
                    try {
                        outputStream = new com.bumptech.glide.load.data.c(fileOutputStream, c0156f);
                    } catch (IOException unused) {
                        outputStream = fileOutputStream;
                        Log.isLoggable("BitmapEncoder", 3);
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        z5 = false;
                        if (Log.isLoggable("BitmapEncoder", 2)) {
                        }
                        return z5;
                    } catch (Throwable th) {
                        th = th;
                        outputStream = fileOutputStream;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } else {
                    outputStream = fileOutputStream;
                }
                bitmap.compress(compressFormat, intValue, outputStream);
                outputStream.close();
                try {
                    outputStream.close();
                } catch (IOException unused4) {
                }
                z5 = true;
            } catch (IOException unused5) {
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Objects.toString(compressFormat);
                s1.m.c(bitmap);
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(iVar.c(hVar));
                bitmap.hasAlpha();
            }
            return z5;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // X0.l
    public final int l(X0.i iVar) {
        return 2;
    }
}
