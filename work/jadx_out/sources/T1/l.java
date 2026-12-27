package T1;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.ads.Xs;
import i2.AbstractC1826c;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class l extends Xs {

    /* renamed from: b, reason: collision with root package name */
    public final Context f3200b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f3201c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l(e eVar, Context context) {
        super(r3, 1, false);
        Looper myLooper;
        this.f3201c = eVar;
        if (Looper.myLooper() == null) {
            myLooper = Looper.getMainLooper();
        } else {
            myLooper = Looper.myLooper();
        }
        this.f3200b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        PendingIntent activity;
        if (message.what == 1) {
            int i6 = f.f3188a;
            e eVar = this.f3201c;
            Context context = this.f3200b;
            int c6 = eVar.c(context, i6);
            AtomicBoolean atomicBoolean = i.f3192a;
            if (c6 != 1 && c6 != 2 && c6 != 3 && c6 != 9) {
                return;
            }
            Intent b2 = eVar.b(c6, context, "n");
            if (b2 == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(context, 0, b2, AbstractC1826c.f21841a | 134217728);
            }
            eVar.g(context, c6, activity);
        }
    }
}
