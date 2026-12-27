package m3;

import android.graphics.RuntimeShader;
import java.util.ArrayDeque;

/* renamed from: m3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1960h {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayDeque f22853a = new ArrayDeque(10);

    public static void a() {
        String j6;
        try {
            j6 = n.j();
        } catch (Throwable unused) {
            return;
        }
        if (j6 != null && !j6.isEmpty()) {
            for (int i6 = 0; i6 < 10; i6++) {
                ArrayDeque arrayDeque = f22853a;
                synchronized (arrayDeque) {
                    try {
                        if (arrayDeque.size() >= 10) {
                            return;
                        }
                    } finally {
                    }
                    return;
                }
                P.d.u();
                RuntimeShader c6 = P.d.c(j6);
                synchronized (arrayDeque) {
                    try {
                        if (arrayDeque.size() < 10) {
                            arrayDeque.addLast(c6);
                        }
                    } finally {
                    }
                }
            }
        }
    }
}
