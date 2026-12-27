package com.luutinhit.launcher6.leftpage.widgets;

import android.content.DialogInterface;
import androidx.appcompat.widget.AppCompatEditText;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnDismissListenerC1619w implements DialogInterface.OnDismissListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18972k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AppCompatEditText f18973l;

    public /* synthetic */ DialogInterfaceOnDismissListenerC1619w(AppCompatEditText appCompatEditText, int i6) {
        this.f18972k = i6;
        this.f18973l = appCompatEditText;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f18972k) {
            case 0:
                com.bumptech.glide.d.y(this.f18973l);
                r.f18952f = null;
                return;
            case 1:
                com.bumptech.glide.d.y(this.f18973l);
                r.f18953h = null;
                return;
            default:
                com.bumptech.glide.d.y(this.f18973l);
                r.f18956k = null;
                return;
        }
    }
}
