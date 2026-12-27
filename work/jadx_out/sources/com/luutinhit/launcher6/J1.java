package com.luutinhit.launcher6;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class J1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17071k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int[] f17072l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f17073m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17074n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ View f17075o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Launcher f17076p;

    public J1(Launcher launcher, int i6, int[] iArr, ArrayList arrayList, int i7, View view) {
        this.f17076p = launcher;
        this.f17071k = i6;
        this.f17072l = iArr;
        this.f17073m = arrayList;
        this.f17074n = i7;
        this.f17075o = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        int i7 = this.f17071k;
        i6 = this.f17076p.mStyleSyncSeq;
        if (i7 == i6 && !this.f17076p.isFinishing() && !this.f17076p.isDestroyed()) {
            try {
                int[] iArr = this.f17072l;
                int i8 = iArr[0];
                iArr[0] = i8 + 1;
                ArrayList arrayList = this.f17073m;
                int i9 = this.f17074n;
                if (i8 < i9) {
                    V2 v22 = (V2) arrayList.get(i8);
                    if (v22 != null) {
                        v22.m();
                    }
                    this.f17075o.postOnAnimation(this);
                    return;
                }
                int i10 = i8 - i9;
                if (i10 == 0) {
                    com.luutinhit.launcher6.appslibrary.n nVar = this.f17076p.appsLibraryLayout;
                    if (nVar != null && nVar.isShown() && this.f17076p.appsLibraryLayout.getAlpha() > 0.01f) {
                        this.f17076p.appsLibraryLayout.W();
                        this.f17075o.postOnAnimation(this);
                        return;
                    } else {
                        int[] iArr2 = this.f17072l;
                        iArr2[0] = iArr2[0] + 1;
                        i10 = 1;
                    }
                }
                if (i10 == 1) {
                    if (this.f17076p.mSearchView != null && (this.f17076p.mSearchView.H() || this.f17076p.mSearchView.getVisibility() == 0)) {
                        this.f17076p.mSearchView.K();
                    }
                    Launcher launcher = this.f17076p;
                    if (launcher.mWidgetsView != null && launcher.isWidgetsViewVisible()) {
                        this.f17076p.mWidgetsView.y();
                    }
                    if (!this.f17076p.isCustomizeColorAppVisible()) {
                        w3.M.h();
                        w3.M.i();
                        FastBitmapDrawable.c(w3.M.u(), Launcher.isUseLiquidGlass);
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }
}
