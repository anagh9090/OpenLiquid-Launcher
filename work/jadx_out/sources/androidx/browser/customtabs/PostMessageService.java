package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import p.BinderC2000h;

/* loaded from: classes.dex */
public class PostMessageService extends Service {

    /* renamed from: k, reason: collision with root package name */
    public final BinderC2000h f5299k;

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Binder, android.os.IInterface, p.h] */
    public PostMessageService() {
        ?? binder = new Binder();
        binder.attachInterface(binder, "android.support.customtabs.IPostMessageService");
        this.f5299k = binder;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f5299k;
    }
}
