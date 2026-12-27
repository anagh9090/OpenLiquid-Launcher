package com.google.android.gms.ads;

import B1.C0013e;
import B1.C0031n;
import B1.C0035p;
import E1.k;
import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.InterfaceC1392wb;

/* loaded from: classes.dex */
public final class NotificationHandlerActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            C0031n c0031n = C0035p.f435f.f437b;
            BinderC1479ya binderC1479ya = new BinderC1479ya();
            c0031n.getClass();
            InterfaceC1392wb interfaceC1392wb = (InterfaceC1392wb) new C0013e(this, binderC1479ya).d(this, false);
            if (interfaceC1392wb == null) {
                k.e("OfflineUtils is null");
            } else {
                interfaceC1392wb.l0(getIntent());
            }
        } catch (RemoteException e) {
            k.e("RemoteException calling handleNotificationIntent: ".concat(e.toString()));
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        finish();
    }
}
