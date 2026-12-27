package g4;

import android.os.Handler;
import android.os.Message;
import h4.InterfaceC1795b;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class e extends f4.e {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f21526a;

    public e(Handler handler) {
        this.f21526a = handler;
    }

    @Override // f4.e
    public final f4.d a() {
        return new c(this.f21526a);
    }

    @Override // f4.e
    public final InterfaceC1795b c(Runnable runnable) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (timeUnit != null) {
            Handler handler = this.f21526a;
            d dVar = new d(handler, runnable);
            handler.sendMessageDelayed(Message.obtain(handler, dVar), timeUnit.toMillis(0L));
            return dVar;
        }
        throw new NullPointerException("unit == null");
    }
}
