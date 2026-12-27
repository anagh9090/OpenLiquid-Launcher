package com.luutinhit.launcherios.activity;

import android.widget.EditText;

/* loaded from: classes.dex */
public final /* synthetic */ class J implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19790k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WallpaperActivity f19791l;

    public /* synthetic */ J(WallpaperActivity wallpaperActivity, int i6) {
        this.f19790k = i6;
        this.f19791l = wallpaperActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditText editText;
        switch (this.f19790k) {
            case 0:
                WallpaperActivity wallpaperActivity = this.f19791l;
                if (!wallpaperActivity.f20014x0 && (editText = wallpaperActivity.f19990Y) != null) {
                    wallpaperActivity.S(editText.getText().toString());
                    return;
                }
                return;
            case 1:
                WallpaperActivity.L(this.f19791l, true);
                return;
            default:
                WallpaperActivity.L(this.f19791l, false);
                return;
        }
    }
}
