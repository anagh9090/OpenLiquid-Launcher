package K3;

import I0.j;
import android.os.Handler;
import android.os.Message;
import android.service.notification.StatusBarNotification;
import com.luutinhit.launcher6.appslibrary.n;
import com.luutinhit.launcherios.notification.NotificationListener;
import i3.C1835i;
import java.util.ArrayList;
import k1.C1859d;
import k1.C1861f;

/* loaded from: classes.dex */
public final class b implements Handler.Callback {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2010k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2011l;

    public /* synthetic */ b(int i6, Object obj) {
        this.f2010k = i6;
        this.f2011l = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f2010k) {
            case 0:
                NotificationListener notificationListener = (NotificationListener) this.f2011l;
                try {
                    int i6 = message.what;
                    Handler handler = notificationListener.f20333m;
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 == 3) {
                                ArrayList a6 = NotificationListener.a(notificationListener, notificationListener.getActiveNotifications());
                                if (a6 != null && a6.size() > 0) {
                                    ArrayList arrayList = new ArrayList();
                                    int size = a6.size();
                                    int i7 = 0;
                                    while (i7 < size) {
                                        Object obj = a6.get(i7);
                                        i7++;
                                        StatusBarNotification statusBarNotification = (StatusBarNotification) obj;
                                        if (statusBarNotification != null) {
                                            arrayList.add(statusBarNotification.getPackageName());
                                        }
                                    }
                                    handler.obtainMessage(message.what, arrayList).sendToTarget();
                                } else {
                                    handler.obtainMessage(message.what).sendToTarget();
                                }
                            }
                        } else {
                            handler.obtainMessage(i6, message.obj).sendToTarget();
                        }
                    } else {
                        handler.obtainMessage(i6, message.obj).sendToTarget();
                    }
                    return true;
                } catch (Throwable th) {
                    th.getMessage();
                    return false;
                }
            case 1:
                if (message.what != 0) {
                    return false;
                }
                j jVar = (j) this.f2011l;
                if (message.obj == null) {
                    synchronized (jVar.f1536l) {
                        throw null;
                    }
                }
                throw new ClassCastException();
            case 2:
                try {
                    C1835i c1835i = ((n) this.f2011l).f17748y;
                    if (c1835i != null) {
                        c1835i.f21858q.filter((String) message.obj);
                        return true;
                    }
                    return true;
                } catch (Throwable th2) {
                    th2.getMessage();
                    return true;
                }
            default:
                int i8 = message.what;
                C1861f c1861f = (C1861f) this.f2011l;
                if (i8 == 1) {
                    c1861f.b((C1859d) message.obj);
                    return true;
                }
                if (i8 == 2) {
                    c1861f.f21980d.o((C1859d) message.obj);
                }
                return false;
        }
    }
}
