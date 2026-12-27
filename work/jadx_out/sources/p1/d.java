package p1;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static Integer f23427d;

    /* renamed from: a, reason: collision with root package name */
    public final View f23428a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f23429b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public c f23430c;

    public d(View view) {
        this.f23428a = view;
    }

    public final int a(int i6, int i7, int i8) {
        int i9 = i7 - i8;
        if (i9 > 0) {
            return i9;
        }
        int i10 = i6 - i8;
        if (i10 > 0) {
            return i10;
        }
        View view = this.f23428a;
        if (!view.isLayoutRequested() && i7 == -2) {
            Log.isLoggable("CustomViewTarget", 4);
            Context context = view.getContext();
            if (f23427d == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                s1.f.c(windowManager, "Argument must not be null");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f23427d = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f23427d.intValue();
        }
        return 0;
    }
}
