package m3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RuntimeShader;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.renderscript.Toolkit;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final ExecutorService f22899a = Executors.newFixedThreadPool(2, new com.luutinhit.launcher6.appslibrary.b(6));

    /* renamed from: b, reason: collision with root package name */
    public static final Handler f22900b = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f22901c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f22902d = new AtomicBoolean(false);
    public static final AtomicBoolean e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicBoolean f22903f = new AtomicBoolean(false);
    public static final AtomicBoolean g = new AtomicBoolean(false);

    public static Bitmap a(Bitmap bitmap, Bitmap bitmap2, int i6, int i7) {
        Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(bitmap, (Rect) null, new Rect(0, 0, i6, i7), (Paint) null);
        }
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        try {
            Bitmap blur = Toolkit.INSTANCE.blur(createBitmap, 6);
            if (createBitmap != blur && !createBitmap.isRecycled()) {
                createBitmap.recycle();
            }
            return blur;
        } catch (Throwable unused) {
            try {
                Bitmap O5 = com.bumptech.glide.d.O(createBitmap, i6, i7, 6);
                if (createBitmap != O5 && !createBitmap.isRecycled()) {
                    createBitmap.recycle();
                }
                return O5;
            } catch (Throwable th) {
                if (createBitmap != null && !createBitmap.isRecycled()) {
                    createBitmap.recycle();
                }
                throw th;
            }
        }
    }

    public static RuntimeShader b() {
        ArrayDeque arrayDeque = AbstractC1960h.f22853a;
        synchronized (arrayDeque) {
            try {
                RuntimeShader b2 = P.d.b(arrayDeque.pollFirst());
                if (b2 != null) {
                    return b2;
                }
                P.d.u();
                return P.d.c(n.j());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c() {
        if (Build.VERSION.SDK_INT >= 33) {
            ArrayDeque arrayDeque = AbstractC1960h.f22853a;
            synchronized (arrayDeque) {
                arrayDeque.clear();
            }
        }
        f22902d.set(false);
    }
}
