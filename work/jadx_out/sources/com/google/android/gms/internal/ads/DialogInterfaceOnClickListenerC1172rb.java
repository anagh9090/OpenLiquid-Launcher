package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsPromptResult;

/* renamed from: com.google.android.gms.internal.ads.rb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC1172rb implements DialogInterface.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13956k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f13957l;

    public /* synthetic */ DialogInterfaceOnClickListenerC1172rb(int i6, Object obj) {
        this.f13956k = i6;
        this.f13957l = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f13956k) {
            case 0:
                ((C1216sb) this.f13957l).q("User canceled the download.");
                return;
            default:
                ((JsPromptResult) this.f13957l).cancel();
                return;
        }
    }
}
