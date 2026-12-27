package androidx.core.app;

import I4.d;
import O.InterfaceC0079l;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.C;
import androidx.lifecycle.E;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import e2.e;

/* loaded from: classes.dex */
public class ComponentActivity extends Activity implements r, InterfaceC0079l {

    /* renamed from: k, reason: collision with root package name */
    public final t f5874k = new t(this);

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        d.e(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        d.d(decorView, "window.decorView");
        if (e.m(decorView, keyEvent)) {
            return true;
        }
        return e.n(this, decorView, this, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        d.e(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        d.d(decorView, "window.decorView");
        if (e.m(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // O.InterfaceC0079l
    public final boolean h(KeyEvent keyEvent) {
        d.e(keyEvent, "event");
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i6 = E.f6248l;
        C.b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        d.e(bundle, "outState");
        this.f5874k.g();
        super.onSaveInstanceState(bundle);
    }

    public t u() {
        return this.f5874k;
    }

    public void w() {
        invalidateOptionsMenu();
    }
}
