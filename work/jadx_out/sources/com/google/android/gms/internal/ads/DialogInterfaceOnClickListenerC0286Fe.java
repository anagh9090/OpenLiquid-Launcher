package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsResult;

/* renamed from: com.google.android.gms.internal.ads.Fe, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC0286Fe implements DialogInterface.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8166k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ JsResult f8167l;

    public /* synthetic */ DialogInterfaceOnClickListenerC0286Fe(JsResult jsResult, int i6) {
        this.f8166k = i6;
        this.f8167l = jsResult;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f8166k) {
            case 0:
                this.f8167l.cancel();
                return;
            default:
                this.f8167l.confirm();
                return;
        }
    }
}
