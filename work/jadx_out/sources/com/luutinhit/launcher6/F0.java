package com.luutinhit.launcher6;

import android.view.KeyEvent;
import android.view.View;

/* loaded from: classes.dex */
public final class F0 implements View.OnKeyListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f16757k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Folder f16758l;

    public F0(Folder folder, View view) {
        this.f16758l = folder;
        this.f16757k = view;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i6, KeyEvent keyEvent) {
        if (i6 == 61 && keyEvent.hasModifiers(1) && this.f16758l.isFocused() && this.f16757k.requestFocus()) {
            return true;
        }
        return false;
    }
}
