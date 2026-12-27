package com.luutinhit.launcher6;

import android.view.View;
import com.luutinhit.launcherios.searchview.SearchViewLayout;

/* loaded from: classes.dex */
public final class o3 implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Workspace f19052k;

    public o3(Workspace workspace) {
        this.f19052k = workspace;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        w3.W w5 = this.f19052k.f17487b1.pullDetector;
        Launcher launcher = w5.f24714l;
        if (!launcher.isWidgetConfigOverlayShowing()) {
            Workspace workspace = launcher.getWorkspace();
            if (workspace != null) {
                if (!workspace.S()) {
                    workspace.k0();
                } else {
                    return;
                }
            }
            SearchViewLayout c6 = w5.c();
            if (c6 == null) {
                return;
            }
            w5.a();
            c6.J();
            c6.animate().alpha(1.0f).setDuration(368L).setInterpolator(w3.W.f24702p).setUpdateListener(new w3.S(w5, c6, 0)).withEndAction(new w3.T(w5, 0)).start();
            X.e eVar = w5.f24713k;
            eVar.f4016a = w5.f24707c;
            eVar.a(0.0f);
            w5.f24713k.e();
            w5.f24712j = false;
        }
    }
}
