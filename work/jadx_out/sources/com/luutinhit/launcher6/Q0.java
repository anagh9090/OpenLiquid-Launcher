package com.luutinhit.launcher6;

import android.view.View;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class Q0 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f17303k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f17304l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f17305m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ FolderPagedView f17306n;

    public Q0(FolderPagedView folderPagedView, View view, float f6, int i6) {
        this.f17306n = folderPagedView;
        this.f17303k = view;
        this.f17304l = f6;
        this.f17305m = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FolderPagedView folderPagedView = this.f17306n;
        HashMap hashMap = folderPagedView.f16908B0;
        View view = this.f17303k;
        hashMap.remove(view);
        view.setTranslationX(this.f17304l);
        ((CellLayout) view.getParent().getParent()).removeView(view);
        folderPagedView.w0(view, (W2) view.getTag(), this.f17305m);
    }
}
