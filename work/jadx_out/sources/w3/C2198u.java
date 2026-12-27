package w3;

import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import java.lang.ref.WeakReference;

/* renamed from: w3.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2198u implements Handler.Callback {

    /* renamed from: k, reason: collision with root package name */
    public Messenger f24904k;

    /* renamed from: l, reason: collision with root package name */
    public WeakReference f24905l;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        InterfaceC2199v interfaceC2199v = (InterfaceC2199v) this.f24905l.get();
        if (interfaceC2199v != null) {
            ViewTreeObserverOnGlobalLayoutListenerC2202y viewTreeObserverOnGlobalLayoutListenerC2202y = (ViewTreeObserverOnGlobalLayoutListenerC2202y) interfaceC2199v;
            if (message.arg1 == viewTreeObserverOnGlobalLayoutListenerC2202y.getSessionId() && !viewTreeObserverOnGlobalLayoutListenerC2202y.f24930z && !viewTreeObserverOnGlobalLayoutListenerC2202y.f24912A) {
                viewTreeObserverOnGlobalLayoutListenerC2202y.f24928x = true;
                viewTreeObserverOnGlobalLayoutListenerC2202y.removeCallbacks(viewTreeObserverOnGlobalLayoutListenerC2202y.f24914C);
                viewTreeObserverOnGlobalLayoutListenerC2202y.f();
            }
        }
        return true;
    }
}
