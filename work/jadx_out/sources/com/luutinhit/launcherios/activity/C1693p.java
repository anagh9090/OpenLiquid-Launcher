package com.luutinhit.launcherios.activity;

import android.graphics.Bitmap;
import j4.InterfaceC1844b;

/* renamed from: com.luutinhit.launcherios.activity.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1693p implements InterfaceC1844b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20075k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ IconChangeActivity f20076l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f20077m;

    public /* synthetic */ C1693p(IconChangeActivity iconChangeActivity, int i6, int i7) {
        this.f20075k = i7;
        this.f20076l = iconChangeActivity;
        this.f20077m = i6;
    }

    @Override // j4.InterfaceC1844b
    public final void f(Object obj) {
        int i6 = this.f20077m;
        IconChangeActivity iconChangeActivity = this.f20076l;
        Bitmap bitmap = (Bitmap) obj;
        switch (this.f20075k) {
            case 0:
                int i7 = IconChangeActivity.f19777W;
                if (!iconChangeActivity.isFinishing() && !iconChangeActivity.isDestroyed() && bitmap != null) {
                    iconChangeActivity.f19781N.t(bitmap, i6);
                    iconChangeActivity.F();
                    return;
                }
                return;
            default:
                int i8 = IconChangeActivity.f19777W;
                if (!iconChangeActivity.isFinishing() && !iconChangeActivity.isDestroyed() && bitmap != null) {
                    iconChangeActivity.f19781N.t(bitmap, i6);
                    iconChangeActivity.F();
                    return;
                }
                return;
        }
    }
}
