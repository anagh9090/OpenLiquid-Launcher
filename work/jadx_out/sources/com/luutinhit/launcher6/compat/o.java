package com.luutinhit.launcher6.compat;

import Z4.x;
import android.content.pm.PackageInstaller;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.RunnableC1672y1;
import com.luutinhit.launcher6.T1;
import java.util.Objects;

/* loaded from: classes.dex */
public final class o extends PackageInstaller.SessionCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f17878a;

    public o(p pVar) {
        this.f17878a = pVar;
    }

    public final void a(int i6) {
        p pVar = this.f17878a;
        PackageInstaller.SessionInfo sessionInfo = pVar.f17879f.getSessionInfo(i6);
        if (sessionInfo != null && sessionInfo.getAppPackageName() != null) {
            pVar.k(sessionInfo, q.b());
            T1 t12 = T1.f17364j;
            if (t12 != null) {
                String appPackageName = sessionInfo.getAppPackageName();
                LauncherModel launcherModel = t12.f17365a;
                launcherModel.getClass();
                LauncherModel.A(new RunnableC1672y1(15, launcherModel, appPackageName));
            }
        }
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onActiveChanged(int i6, boolean z5) {
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onBadgingChanged(int i6) {
        a(i6);
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onCreated(int i6) {
        a(i6);
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onFinished(int i6, boolean z5) {
        int i7;
        p pVar = this.f17878a;
        String str = (String) pVar.e.get(i6);
        pVar.e.remove(i6);
        if (str != null) {
            if (z5) {
                i7 = 0;
            } else {
                i7 = 2;
            }
            x xVar = new x(str, i7, 0);
            T1 t12 = T1.f17364j;
            if (t12 != null) {
                LauncherModel launcherModel = t12.f17365a;
                launcherModel.getClass();
                Objects.toString(xVar);
                LauncherModel.A(new RunnableC1672y1(14, launcherModel, xVar));
            }
        }
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onProgressChanged(int i6, float f6) {
        PackageInstaller.SessionInfo sessionInfo = this.f17878a.f17879f.getSessionInfo(i6);
        if (sessionInfo != null && sessionInfo.getAppPackageName() != null) {
            x xVar = new x(sessionInfo.getAppPackageName(), 1, (int) (sessionInfo.getProgress() * 100.0f));
            T1 t12 = T1.f17364j;
            if (t12 != null) {
                LauncherModel launcherModel = t12.f17365a;
                launcherModel.getClass();
                Objects.toString(xVar);
                LauncherModel.A(new RunnableC1672y1(14, launcherModel, xVar));
            }
        }
    }
}
