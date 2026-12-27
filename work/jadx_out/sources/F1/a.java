package F1;

import B1.r;
import W1.w;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.Q9;
import com.google.android.gms.internal.ads.T7;
import u1.C2148d;
import u1.p;

/* loaded from: classes.dex */
public abstract class a {
    public static void a(Context context, String str, C2148d c2148d, b bVar) {
        w.f(context, "Context cannot be null.");
        w.f(str, "AdUnitId cannot be null.");
        w.f(c2148d, "AdRequest cannot be null.");
        w.b("#008 Must be called on the main UI thread.");
        AbstractC1293u7.a(context);
        if (((Boolean) T7.f10285i.t()).booleanValue()) {
            if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.ia)).booleanValue()) {
                E1.c.f1058b.execute(new c(context, str, c2148d, bVar, 0));
                return;
            }
        }
        new Q9(context, str).d(c2148d.f24264a, bVar);
    }

    public abstract void b(p pVar);

    public abstract void c(Activity activity);
}
