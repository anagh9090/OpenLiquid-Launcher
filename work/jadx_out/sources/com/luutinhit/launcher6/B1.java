package com.luutinhit.launcher6;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* loaded from: classes.dex */
public final class B1 implements DialogInterface.OnClickListener, m.L {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f16485k = 0;

    /* renamed from: l, reason: collision with root package name */
    public KeyEvent.Callback f16486l;

    /* renamed from: m, reason: collision with root package name */
    public Object f16487m;

    /* renamed from: n, reason: collision with root package name */
    public Object f16488n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f16489o;

    public B1(m.M m5) {
        this.f16489o = m5;
    }

    @Override // m.L
    public boolean a() {
        androidx.appcompat.app.h hVar = (androidx.appcompat.app.h) this.f16486l;
        if (hVar != null) {
            return hVar.isShowing();
        }
        return false;
    }

    @Override // m.L
    public int b() {
        return 0;
    }

    @Override // m.L
    public Drawable d() {
        return null;
    }

    @Override // m.L
    public void dismiss() {
        androidx.appcompat.app.h hVar = (androidx.appcompat.app.h) this.f16486l;
        if (hVar != null) {
            hVar.dismiss();
            this.f16486l = null;
        }
    }

    @Override // m.L
    public void e(CharSequence charSequence) {
        this.f16488n = charSequence;
    }

    @Override // m.L
    public void l(int i6, int i7) {
        if (((m.H) this.f16487m) == null) {
            return;
        }
        m.M m5 = (m.M) this.f16489o;
        E1.h hVar = new E1.h(m5.getPopupContext());
        CharSequence charSequence = (CharSequence) this.f16488n;
        androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar.f1071l;
        if (charSequence != null) {
            dVar.f4880d = charSequence;
        }
        m.H h6 = (m.H) this.f16487m;
        int selectedItemPosition = m5.getSelectedItemPosition();
        dVar.f4883i = h6;
        dVar.f4884j = this;
        dVar.f4887m = selectedItemPosition;
        dVar.f4886l = true;
        androidx.appcompat.app.h f6 = hVar.f();
        this.f16486l = f6;
        AlertController$RecycleListView alertController$RecycleListView = f6.f4915m.e;
        alertController$RecycleListView.setTextDirection(i6);
        alertController$RecycleListView.setTextAlignment(i7);
        ((androidx.appcompat.app.h) this.f16486l).show();
    }

    @Override // m.L
    public int m() {
        return 0;
    }

    @Override // m.L
    public CharSequence n() {
        return (CharSequence) this.f16488n;
    }

    @Override // m.L
    public void o(ListAdapter listAdapter) {
        this.f16487m = (m.H) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f16485k) {
            case 0:
                ((Launcher) this.f16489o).startActivitySafely((R2) this.f16486l, LauncherModel.n((String) this.f16487m), (C1557b2) this.f16488n);
                return;
            default:
                m.M m5 = (m.M) this.f16489o;
                m5.setSelection(i6);
                if (m5.getOnItemClickListener() != null) {
                    m5.performItemClick(null, i6, ((m.H) this.f16487m).getItemId(i6));
                }
                dismiss();
                return;
        }
    }

    public B1(Launcher launcher, R2 r22, String str, C1557b2 c1557b2) {
        this.f16489o = launcher;
        this.f16486l = r22;
        this.f16487m = str;
        this.f16488n = c1557b2;
    }

    @Override // m.L
    public void g(Drawable drawable) {
    }

    @Override // m.L
    public void h(int i6) {
    }

    @Override // m.L
    public void i(int i6) {
    }

    @Override // m.L
    public void k(int i6) {
    }
}
