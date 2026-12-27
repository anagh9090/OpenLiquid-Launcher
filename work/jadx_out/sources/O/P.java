package O;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class P {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static C0074g b(View view, C0074g c0074g) {
        ContentInfo k5 = c0074g.f2258a.k();
        Objects.requireNonNull(k5);
        ContentInfo performReceiveContent = view.performReceiveContent(k5);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == k5) {
            return c0074g;
        }
        return new C0074g(new f5.h(performReceiveContent));
    }
}
