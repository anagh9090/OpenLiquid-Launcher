package com.luutinhit.launcherios.activity;

import java.util.concurrent.Callable;

/* renamed from: com.luutinhit.launcherios.activity.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC1679b implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20042k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f20043l;

    public /* synthetic */ CallableC1679b(BaseActivity baseActivity, int i6) {
        this.f20042k = i6;
        this.f20043l = baseActivity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        BaseActivity baseActivity = this.f20043l;
        switch (this.f20042k) {
            case 0:
                int i6 = AppsLibraryCategoryActivity.f19682Q;
                AppsLibraryCategoryActivity appsLibraryCategoryActivity = (AppsLibraryCategoryActivity) baseActivity;
                return c2.a.H(appsLibraryCategoryActivity.getApplicationContext(), appsLibraryCategoryActivity.f19685M);
            default:
                int i7 = LabelChangeActivity.f19800O;
                LabelChangeActivity labelChangeActivity = (LabelChangeActivity) baseActivity;
                return c2.a.H(labelChangeActivity.getApplicationContext(), labelChangeActivity.f19802L);
        }
    }
}
