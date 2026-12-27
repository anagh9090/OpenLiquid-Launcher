package K3;

import Z0.z;
import android.os.Handler;
import android.os.Message;
import com.luutinhit.launcherios.notification.NotificationListener;
import java.util.List;

/* loaded from: classes.dex */
public final class c implements Handler.Callback {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2012k;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f2012k) {
            case 0:
                a aVar = NotificationListener.f20329o;
                if (aVar != null && message != null) {
                    Object obj = message.obj;
                    if (obj != null) {
                        aVar.a((List) obj);
                        return true;
                    }
                    aVar.a(null);
                    return true;
                }
                return true;
            default:
                if (message.what == 1) {
                    ((z) message.obj).e();
                    return true;
                }
                return false;
        }
    }
}
