package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;

/* renamed from: com.google.android.gms.internal.ads.Ee, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnCancelListenerC0279Ee implements DialogInterface.OnCancelListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7897k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f7898l;

    public /* synthetic */ DialogInterfaceOnCancelListenerC0279Ee(int i6, Object obj) {
        this.f7897k = i6;
        this.f7898l = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f7897k) {
            case 0:
                ((JsResult) this.f7898l).cancel();
                return;
            case 1:
                ((JsPromptResult) this.f7898l).cancel();
                return;
            default:
                D1.b bVar = (D1.b) this.f7898l;
                if (bVar != null) {
                    bVar.b();
                    return;
                }
                return;
        }
    }
}
