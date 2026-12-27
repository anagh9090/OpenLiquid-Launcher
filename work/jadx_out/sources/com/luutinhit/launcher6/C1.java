package com.luutinhit.launcher6;

import android.content.DialogInterface;
import android.view.View;

/* loaded from: classes.dex */
public final class C1 implements DialogInterface.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f16620k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Launcher f16621l;

    public C1(Launcher launcher, View view) {
        this.f16621l = launcher;
        this.f16620k = view;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i6) {
        this.f16621l.startAppShortcutOrInfoActivity(this.f16620k);
    }
}
