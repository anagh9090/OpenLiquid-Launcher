package W4;

import Z4.p;
import Z4.v;
import d5.n;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class i extends d5.c {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3985k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3986l;

    public /* synthetic */ i(int i6, Object obj) {
        this.f3985k = i6;
        this.f3986l = obj;
    }

    @Override // d5.c
    public IOException l(IOException iOException) {
        switch (this.f3985k) {
            case 1:
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            case 2:
                SocketTimeoutException socketTimeoutException2 = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException2.initCause(iOException);
                }
                return socketTimeoutException2;
            default:
                return super.l(iOException);
        }
    }

    @Override // d5.c
    public final void m() {
        switch (this.f3985k) {
            case 0:
                ((k) this.f3986l).a();
                return;
            case 1:
                ((v) this.f3986l).e(6);
                p pVar = ((v) this.f3986l).f4495d;
                synchronized (pVar) {
                    try {
                        long j6 = pVar.f4461w;
                        long j7 = pVar.f4460v;
                        if (j6 >= j7) {
                            pVar.f4460v = j7 + 1;
                            pVar.f4462x = System.nanoTime() + 1000000000;
                            try {
                                pVar.f4456r.execute(new Z4.i(pVar, new Object[]{pVar.f4452n}));
                                return;
                            } catch (RejectedExecutionException unused) {
                                return;
                            }
                        }
                        return;
                    } finally {
                    }
                }
            default:
                Socket socket = (Socket) this.f3986l;
                try {
                    socket.close();
                    return;
                } catch (AssertionError e) {
                    if (e.getCause() != null && e.getMessage() != null && e.getMessage().contains("getsockname failed")) {
                        n.f21236a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
                        return;
                    }
                    throw e;
                } catch (Exception e4) {
                    n.f21236a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e4);
                    return;
                }
        }
    }

    public void n() {
        if (!k()) {
        } else {
            throw l(null);
        }
    }
}
