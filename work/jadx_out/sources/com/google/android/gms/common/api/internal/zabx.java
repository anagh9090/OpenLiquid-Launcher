package com.google.android.gms.common.api.internal;

import V1.C;
import V1.m;
import V1.r;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.internal.ads.Xs;

/* loaded from: classes.dex */
public final class zabx extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public Context f7105a;

    /* renamed from: b, reason: collision with root package name */
    public final r f7106b;

    public zabx(r rVar) {
        this.f7106b = rVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        Uri data = intent.getData();
        if (data != null) {
            str = data.getSchemeSpecificPart();
        } else {
            str = null;
        }
        if ("com.google.android.gms".equals(str)) {
            C c6 = (C) this.f7106b;
            m mVar = (m) c6.f3672b.f12m;
            mVar.f3714m.set(null);
            Xs xs = mVar.f3718q.f3702x;
            xs.sendMessage(xs.obtainMessage(3));
            AlertDialog alertDialog = c6.f3671a;
            if (alertDialog.isShowing()) {
                alertDialog.dismiss();
            }
            synchronized (this) {
                try {
                    Context context2 = this.f7105a;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.f7105a = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
