package com.google.android.gms.ads;

import B1.C0013e;
import B1.C0031n;
import B1.C0035p;
import E1.k;
import android.app.IntentService;
import android.content.Intent;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.InterfaceC1392wb;

/* loaded from: classes.dex */
public class AdService extends IntentService {
    public AdService() {
        super("AdService");
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        try {
            C0031n c0031n = C0035p.f435f.f437b;
            BinderC1479ya binderC1479ya = new BinderC1479ya();
            c0031n.getClass();
            ((InterfaceC1392wb) new C0013e(this, binderC1479ya).d(this, false)).l0(intent);
        } catch (RemoteException e) {
            k.e("RemoteException calling handleNotificationIntent: ".concat(e.toString()));
        }
    }
}
