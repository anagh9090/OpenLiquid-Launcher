package T0;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.ads.Xs;
import g2.e;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class b implements Executor {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3171k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f3172l;

    public /* synthetic */ b(int i6, Object obj) {
        this.f3171k = i6;
        this.f3172l = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f3171k) {
            case 0:
                ((Handler) ((e) this.f3172l).f21498m).post(runnable);
                return;
            case 1:
                ((Xs) this.f3172l).post(runnable);
                return;
            case 2:
                ((Xs) this.f3172l).post(runnable);
                return;
            default:
                ((Xs) this.f3172l).post(runnable);
                return;
        }
    }

    public b() {
        this.f3171k = 3;
        Xs xs = new Xs(Looper.getMainLooper(), 3, false);
        Looper.getMainLooper();
        this.f3172l = xs;
    }

    public b(Looper looper) {
        this.f3171k = 2;
        this.f3172l = new Xs(looper, 2);
    }
}
