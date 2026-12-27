package B0;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final x f284a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0002c f285b;

    /* JADX WARN: Type inference failed for: r0v1, types: [B0.x, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [B0.x, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [B0.x, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [B0.x, java.lang.Object] */
    static {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            f284a = new Object();
        } else if (i6 >= 23) {
            f284a = new Object();
        } else if (i6 >= 22) {
            f284a = new Object();
        } else {
            f284a = new Object();
        }
        f285b = new C0002c(5, Float.class, "translationAlpha");
        new C0002c(6, Rect.class, "clipBounds");
    }

    public static void a(View view, int i6, int i7, int i8, int i9) {
        f284a.S(view, i6, i7, i8, i9);
    }
}
