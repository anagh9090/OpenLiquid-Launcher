package com.luutinhit.launcher6.compat;

import android.content.Context;
import android.content.pm.PackageInstaller;
import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.T0;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.X0;
import com.luutinhit.launcher6.f3;
import java.util.HashMap;
import w3.C2191m;

/* loaded from: classes.dex */
public final class p extends j {
    public final SparseArray e = new SparseArray();

    /* renamed from: f, reason: collision with root package name */
    public final PackageInstaller f17879f;
    public final X0 g;

    public p(Context context) {
        o oVar = new o(this);
        PackageInstaller packageInstaller = context.getPackageManager().getPackageInstaller();
        this.f17879f = packageInstaller;
        this.g = T1.b().f17366b;
        packageInstaller.registerSessionCallback(oVar, new Handler(LauncherModel.f17119A.getLooper()));
    }

    @Override // com.luutinhit.launcher6.compat.j
    public final HashMap j() {
        HashMap hashMap = new HashMap();
        q b2 = q.b();
        for (PackageInstaller.SessionInfo sessionInfo : this.f17879f.getAllSessions()) {
            k(sessionInfo, b2);
            if (sessionInfo.getAppPackageName() != null) {
                hashMap.put(sessionInfo.getAppPackageName(), Integer.valueOf((int) (sessionInfo.getProgress() * 100.0f)));
                this.e.put(sessionInfo.getSessionId(), sessionInfo.getAppPackageName());
            }
        }
        return hashMap;
    }

    public final void k(PackageInstaller.SessionInfo sessionInfo, q qVar) {
        String appPackageName = sessionInfo.getAppPackageName();
        if (appPackageName != null) {
            X0 x02 = this.g;
            Bitmap appIcon = sessionInfo.getAppIcon();
            CharSequence appLabel = sessionInfo.getAppLabel();
            synchronized (x02) {
                try {
                    if (x02.G(appPackageName, qVar)) {
                        return;
                    }
                    x02.P(appPackageName, qVar);
                    C2191m x2 = X0.x(appPackageName, qVar);
                    T0 t02 = (T0) x02.f17522l.get(x2);
                    if (t02 == null) {
                        t02 = new T0();
                        x02.f17522l.put(x2, t02);
                    }
                    if (!TextUtils.isEmpty(appLabel)) {
                        t02.f17360d = appLabel;
                    }
                    String l2 = x02.l(x2.f24799a);
                    if (l2 != null) {
                        t02.f17360d = l2;
                    }
                    if (appIcon != null) {
                        t02.f17357a = f3.f(x02.f17518h, appIcon);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
