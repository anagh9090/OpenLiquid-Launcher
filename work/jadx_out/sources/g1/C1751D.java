package g1;

import P4.C0104l;
import a1.InterfaceC0151a;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.internal.ads.Up;
import f3.C1740a;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: g1.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1751D implements X0.k {

    /* renamed from: d, reason: collision with root package name */
    public static final X0.h f21430d = new X0.h("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new C1740a());
    public static final X0.h e = new X0.h("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new C1761j());

    /* renamed from: f, reason: collision with root package name */
    public static final com.bumptech.glide.manager.e f21431f = new com.bumptech.glide.manager.e(11);
    public static final List g = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1750C f21432a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0151a f21433b;

    /* renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.manager.e f21434c = f21431f;

    public C1751D(InterfaceC0151a interfaceC0151a, InterfaceC1750C interfaceC1750C) {
        this.f21433b = interfaceC0151a;
        this.f21432a = interfaceC1750C;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X0.k
    public final Z0.z a(Object obj, int i6, int i7, X0.i iVar) {
        long longValue = ((Long) iVar.c(f21430d)).longValue();
        if (longValue < 0 && longValue != -1) {
            throw new IllegalArgumentException(Up.m("Requested frame must be non-negative, or DEFAULT_FRAME, given: ", longValue));
        }
        Integer num = (Integer) iVar.c(e);
        if (num == null) {
            num = 2;
        }
        C1765n c1765n = (C1765n) iVar.c(C1765n.f21459h);
        if (c1765n == null) {
            c1765n = C1765n.g;
        }
        C1765n c1765n2 = c1765n;
        this.f21434c.getClass();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            this.f21432a.r(mediaMetadataRetriever, obj);
            try {
                Bitmap c6 = c(obj, mediaMetadataRetriever, longValue, num.intValue(), i6, i7, c1765n2);
                if (Build.VERSION.SDK_INT >= 29) {
                    if (mediaMetadataRetriever instanceof AutoCloseable) {
                        mediaMetadataRetriever.close();
                    } else if (mediaMetadataRetriever instanceof ExecutorService) {
                        B2.a.u((ExecutorService) mediaMetadataRetriever);
                    } else {
                        mediaMetadataRetriever.release();
                    }
                } else {
                    mediaMetadataRetriever.release();
                }
                return C1755d.b(this.f21433b, c6);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                if (Build.VERSION.SDK_INT >= 29) {
                    if (!(mediaMetadataRetriever instanceof AutoCloseable)) {
                        if (!(mediaMetadataRetriever instanceof ExecutorService)) {
                            mediaMetadataRetriever.release();
                            throw th2;
                        }
                        B2.a.u((ExecutorService) mediaMetadataRetriever);
                        throw th2;
                    }
                    mediaMetadataRetriever.close();
                    throw th2;
                }
                mediaMetadataRetriever.release();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // X0.k
    public final boolean b(Object obj, X0.i iVar) {
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:1|(4:5|6|7|(1:9)(6:10|12|13|(2:15|(1:17)(3:18|19|20))|23|24))|35|(5:42|43|44|(1:50)|48)|(1:53)|54|(3:82|(0)|(1:70)(2:71|72))(4:58|(3:61|(1:63)(1:80)|59)|81|(0)(0))|64|65|66|(3:74|75|(1:77))|(0)(0)|(3:(0)|(1:29)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        if (r4 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x015c, code lost:
    
        android.util.Log.isLoggable("VideoDecoder", 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00f7, code lost:
    
        if (r1 < 33) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0161 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap c(Object obj, MediaMetadataRetriever mediaMetadataRetriever, long j6, int i6, int i7, int i8, C1765n c1765n) {
        MediaExtractor mediaExtractor;
        String str = Build.DEVICE;
        Bitmap bitmap = null;
        if (str != null && str.matches(".+_cheets|cheets_.+")) {
            try {
            } catch (Throwable unused) {
                mediaExtractor = null;
            }
            if ("video/webm".equals(mediaMetadataRetriever.extractMetadata(12))) {
                mediaExtractor = new MediaExtractor();
                try {
                    this.f21432a.s(mediaExtractor, obj);
                    int trackCount = mediaExtractor.getTrackCount();
                    for (int i9 = 0; i9 < trackCount; i9++) {
                        if ("video/x-vnd.on2.vp8".equals(mediaExtractor.getTrackFormat(i9).getString("mime"))) {
                            mediaExtractor.release();
                            throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
                        }
                    }
                } catch (Throwable unused2) {
                    try {
                        Log.isLoggable("VideoDecoder", 3);
                    } catch (Throwable th) {
                        if (mediaExtractor != null) {
                            mediaExtractor.release();
                        }
                        throw th;
                    }
                }
                mediaExtractor.release();
            }
        }
        if (Build.VERSION.SDK_INT >= 27 && i7 != Integer.MIN_VALUE && i8 != Integer.MIN_VALUE && c1765n != C1765n.f21458f) {
            try {
                int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                int parseInt3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
                if (parseInt3 == 90 || parseInt3 == 270) {
                    parseInt2 = parseInt;
                    parseInt = parseInt2;
                }
                float b2 = c1765n.b(parseInt, parseInt2, i7, i8);
                bitmap = mediaMetadataRetriever.getScaledFrameAtTime(j6, i6, Math.round(parseInt * b2), Math.round(b2 * parseInt2));
            } catch (Throwable unused3) {
                Log.isLoggable("VideoDecoder", 3);
            }
        }
        if (bitmap == null) {
            bitmap = mediaMetadataRetriever.getFrameAtTime(j6, i6);
        }
        if (Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            Iterator it = g.iterator();
            while (it.hasNext()) {
                if (Build.ID.startsWith((String) it.next())) {
                }
            }
            if (bitmap != null) {
            }
        } else {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
            }
            if (bitmap != null) {
                return bitmap;
            }
            throw new C0104l("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details", 9);
        }
        String extractMetadata = mediaMetadataRetriever.extractMetadata(36);
        String extractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
        int parseInt4 = Integer.parseInt(extractMetadata);
        int parseInt5 = Integer.parseInt(extractMetadata2);
        if ((parseInt4 == 7 || parseInt4 == 6) && parseInt5 == 6) {
            if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) == 180) {
                Log.isLoggable("VideoDecoder", 3);
                Matrix matrix = new Matrix();
                matrix.postRotate(180.0f, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            }
        }
        if (bitmap != null) {
        }
    }
}
