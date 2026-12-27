package l;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* renamed from: l.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnKeyListenerC1885l implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, v {

    /* renamed from: k, reason: collision with root package name */
    public SubMenuC1873C f22205k;

    /* renamed from: l, reason: collision with root package name */
    public androidx.appcompat.app.h f22206l;

    /* renamed from: m, reason: collision with root package name */
    public C1880g f22207m;

    @Override // l.v
    public final void e(MenuC1884k menuC1884k, boolean z5) {
        androidx.appcompat.app.h hVar;
        if ((z5 || menuC1884k == this.f22205k) && (hVar = this.f22206l) != null) {
            hVar.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i6) {
        C1880g c1880g = this.f22207m;
        if (c1880g.f22173p == null) {
            c1880g.f22173p = new C1879f(c1880g);
        }
        this.f22205k.q(c1880g.f22173p.getItem(i6), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f22207m.e(this.f22205k, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i6, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        SubMenuC1873C subMenuC1873C = this.f22205k;
        if (i6 == 82 || i6 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f22206l.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f22206l.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                subMenuC1873C.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return subMenuC1873C.performShortcut(i6, keyEvent, 0);
    }

    @Override // l.v
    public final boolean q(MenuC1884k menuC1884k) {
        return false;
    }
}
