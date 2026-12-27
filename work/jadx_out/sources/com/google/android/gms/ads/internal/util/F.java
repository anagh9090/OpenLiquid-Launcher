package com.google.android.gms.ads.internal.util;

import android.os.Message;
import com.google.android.gms.internal.ads.AbstractC0593e8;
import com.google.android.gms.internal.ads.Xs;

/* loaded from: classes.dex */
public final class F extends Xs {
    @Override // com.google.android.gms.internal.ads.Xs
    public final void a(Message message) {
        try {
            super.a(message);
        } catch (Throwable th) {
            A1.r rVar = A1.r.f67A;
            J j6 = rVar.f70c;
            if (rVar.g.e != null) {
                try {
                    ((Boolean) AbstractC0593e8.f11988b.t()).booleanValue();
                } catch (IllegalStateException unused) {
                }
            }
            throw th;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            super.handleMessage(message);
        } catch (Exception e) {
            A1.r.f67A.g.i("AdMobHandler.handleMessage", e);
        }
    }
}
