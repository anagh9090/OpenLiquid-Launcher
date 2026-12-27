package com.luutinhit.launcher6.leftpage.widgets;

import android.app.Dialog;
import android.view.View;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC1620x implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18974k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Dialog f18975l;

    public /* synthetic */ ViewOnClickListenerC1620x(Dialog dialog, int i6) {
        this.f18974k = i6;
        this.f18975l = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f18974k) {
            case 0:
                this.f18975l.dismiss();
                return;
            case 1:
                this.f18975l.dismiss();
                return;
            default:
                this.f18975l.dismiss();
                return;
        }
    }
}
