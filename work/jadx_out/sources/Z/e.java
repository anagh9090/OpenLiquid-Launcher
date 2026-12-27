package Z;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;

/* loaded from: classes.dex */
public final class e implements KeyListener {

    /* renamed from: a, reason: collision with root package name */
    public final KeyListener f4158a;

    /* renamed from: b, reason: collision with root package name */
    public final T1.j f4159b;

    public e(KeyListener keyListener) {
        T1.j jVar = new T1.j(14);
        this.f4158a = keyListener;
        this.f4159b = jVar;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i6) {
        this.f4158a.clearMetaKeyState(view, editable, i6);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f4158a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i6, KeyEvent keyEvent) {
        boolean q5;
        boolean z5;
        this.f4159b.getClass();
        if (i6 != 67) {
            if (i6 != 112) {
                q5 = false;
            } else {
                q5 = m2.h.q(editable, keyEvent, true);
            }
        } else {
            q5 = m2.h.q(editable, keyEvent, false);
        }
        if (q5) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5 && !this.f4158a.onKeyDown(view, editable, i6, keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f4158a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i6, KeyEvent keyEvent) {
        return this.f4158a.onKeyUp(view, editable, i6, keyEvent);
    }
}
