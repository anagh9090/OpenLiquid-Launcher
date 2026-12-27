package L;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class l implements Executor {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2041k;

    /* renamed from: l, reason: collision with root package name */
    public final Handler f2042l;

    public l(Handler handler) {
        this.f2041k = 0;
        this.f2042l = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f2041k) {
            case 0:
                runnable.getClass();
                Handler handler = this.f2042l;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            default:
                this.f2042l.post(runnable);
                return;
        }
    }

    public l() {
        this.f2041k = 1;
        this.f2042l = new Handler(Looper.getMainLooper());
    }
}
