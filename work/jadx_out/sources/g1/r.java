package g1;

import a1.InterfaceC0151a;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final q f21472a = new P2.e(22);

    public static C1755d a(InterfaceC0151a interfaceC0151a, Drawable drawable, int i6, int i7) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z5 = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (!(current instanceof Animatable)) {
            if (i6 == Integer.MIN_VALUE && current.getIntrinsicWidth() <= 0) {
                if (Log.isLoggable("DrawableToBitmap", 5)) {
                    current.toString();
                }
            } else if (i7 == Integer.MIN_VALUE && current.getIntrinsicHeight() <= 0) {
                if (Log.isLoggable("DrawableToBitmap", 5)) {
                    current.toString();
                }
            } else {
                if (current.getIntrinsicWidth() > 0) {
                    i6 = current.getIntrinsicWidth();
                }
                if (current.getIntrinsicHeight() > 0) {
                    i7 = current.getIntrinsicHeight();
                }
                Lock lock = y.f21489b;
                lock.lock();
                Bitmap b2 = interfaceC0151a.b(i6, i7, Bitmap.Config.ARGB_8888);
                try {
                    Canvas canvas = new Canvas(b2);
                    current.setBounds(0, 0, i6, i7);
                    current.draw(canvas);
                    canvas.setBitmap(null);
                    lock.unlock();
                    bitmap = b2;
                    z5 = true;
                } catch (Throwable th) {
                    lock.unlock();
                    throw th;
                }
            }
            bitmap = null;
            z5 = true;
        } else {
            bitmap = null;
        }
        if (!z5) {
            interfaceC0151a = f21472a;
        }
        return C1755d.b(interfaceC0151a, bitmap);
    }
}
