package h3;

import android.view.View;
import com.luutinhit.launcher6.Launcher;

/* renamed from: h3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1788c implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1791f f21635k;

    public ViewOnClickListenerC1788c(C1791f c1791f) {
        this.f21635k = c1791f;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C1791f c1791f = this.f21635k;
        Launcher launcher = c1791f.f21645n;
        c1791f.getClass();
        launcher.startActivitySafely(view, null, null);
    }
}
