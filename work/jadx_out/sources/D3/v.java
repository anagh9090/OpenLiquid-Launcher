package D3;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f1020d;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f1021f;

    /* renamed from: a, reason: collision with root package name */
    public static final Handler f1017a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f1018b = new ArrayList(8);

    /* renamed from: c, reason: collision with root package name */
    public static final Rect f1019c = new Rect();
    public static long e = -1;
    public static final u g = new u(0);

    public static void a(View view) {
        ArrayList arrayList = f1018b;
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
        if (!f1020d) {
            f1020d = true;
            Handler handler = f1017a;
            u uVar = g;
            handler.removeCallbacks(uVar);
            handler.postDelayed(uVar, Math.max(16L, 1000 - (System.currentTimeMillis() % 1000)));
        }
    }

    public static void b(View view) {
        ArrayList arrayList = f1018b;
        arrayList.remove(view);
        if (arrayList.isEmpty() && f1020d) {
            f1020d = false;
            f1017a.removeCallbacks(g);
        }
    }
}
