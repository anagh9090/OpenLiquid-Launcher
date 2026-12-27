package p1;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static Integer f23431d;

    /* renamed from: a, reason: collision with root package name */
    public final ImageView f23432a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f23433b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public c f23434c;

    public g(ImageView imageView) {
        this.f23432a = imageView;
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
        ImageView imageView = this.f23432a;
        if (!imageView.isLayoutRequested() && i7 == -2) {
            Log.isLoggable("ViewTarget", 4);
            Context context = imageView.getContext();
            if (f23431d == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                s1.f.c(windowManager, "Argument must not be null");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f23431d = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f23431d.intValue();
        }
        return 0;
    }
}
