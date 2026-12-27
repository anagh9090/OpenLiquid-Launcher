package com.luutinhit.launcherios.activity;

import android.view.View;

/* renamed from: com.luutinhit.launcherios.activity.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC1681d implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20049k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.h f20050l;

    public /* synthetic */ ViewOnClickListenerC1681d(androidx.appcompat.app.h hVar, int i6) {
        this.f20049k = i6;
        this.f20050l = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        androidx.appcompat.app.h hVar = this.f20050l;
        switch (this.f20049k) {
            case 0:
                int i6 = AppsLibraryCategoryActivity.f19682Q;
                hVar.dismiss();
                return;
            case 1:
                int i7 = IconChangeActivity.f19777W;
                hVar.cancel();
                return;
            default:
                int i8 = LabelChangeActivity.f19800O;
                hVar.cancel();
                return;
        }
    }
}
