package com.luutinhit.launcherios;

import android.content.Intent;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20290k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ MainActivity f20291l;

    public /* synthetic */ e(MainActivity mainActivity, int i6) {
        this.f20290k = i6;
        this.f20291l = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MainActivity mainActivity = this.f20291l;
        switch (this.f20290k) {
            case 0:
                mainActivity.f19659U = null;
                return;
            default:
                int i6 = MainActivity.f19648Z;
                mainActivity.getClass();
                try {
                    Intent intent = new Intent("com.luutinhit.launcherios.ACTION_FORCE_RELOAD_LAUNCHER");
                    intent.setPackage(mainActivity.getPackageName());
                    mainActivity.sendBroadcast(intent);
                    mainActivity.finish();
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
        }
    }
}
