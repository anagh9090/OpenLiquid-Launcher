package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.bumptech.glide.manager.e;
import com.luutinhit.launcher6.leftpage.widgets.RunnableC1600c;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import z0.InterfaceC2265b;

/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC2265b {
    @Override // z0.InterfaceC2265b
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // z0.InterfaceC2265b
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new e(18);
        }
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: p0.d
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j6) {
                Handler handler;
                ProfileInstallerInitializer.this.getClass();
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = Handler.createAsync(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new RunnableC1600c(applicationContext, 2), new Random().nextInt(Math.max(1000, 1)) + 5000);
            }
        });
        return new e(18);
    }
}
