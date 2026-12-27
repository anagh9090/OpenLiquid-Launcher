package g4;

import android.os.Handler;
import android.os.Message;
import h4.InterfaceC1795b;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class c extends f4.d {

    /* renamed from: k, reason: collision with root package name */
    public final Handler f21521k;

    /* renamed from: l, reason: collision with root package name */
    public volatile boolean f21522l;

    public c(Handler handler) {
        this.f21521k = handler;
    }

    @Override // f4.d
    public final InterfaceC1795b a(f4.c cVar) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (timeUnit != null) {
            boolean z5 = this.f21522l;
            k4.b bVar = k4.b.f22097k;
            if (z5) {
                return bVar;
            }
            Handler handler = this.f21521k;
            d dVar = new d(handler, cVar);
            Message obtain = Message.obtain(handler, dVar);
            obtain.obj = this;
            this.f21521k.sendMessageDelayed(obtain, timeUnit.toMillis(0L));
            if (this.f21522l) {
                this.f21521k.removeCallbacks(dVar);
                return bVar;
            }
            return dVar;
        }
        throw new NullPointerException("unit == null");
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        this.f21522l = true;
        this.f21521k.removeCallbacksAndMessages(this);
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        return this.f21522l;
    }
}
