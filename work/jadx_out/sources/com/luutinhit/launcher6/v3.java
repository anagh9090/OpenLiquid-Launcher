package com.luutinhit.launcher6;

import android.animation.AnimatorSet;
import android.content.res.Resources;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class v3 {

    /* renamed from: a, reason: collision with root package name */
    public final Launcher f19344a;

    /* renamed from: b, reason: collision with root package name */
    public final Workspace f19345b;

    /* renamed from: c, reason: collision with root package name */
    public AnimatorSet f19346c;

    /* renamed from: d, reason: collision with root package name */
    public float[] f19347d;
    public float[] e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f19348f;
    public float[] g;

    /* renamed from: h, reason: collision with root package name */
    public float f19349h;

    /* renamed from: i, reason: collision with root package name */
    public final x3 f19350i = new x3();

    /* renamed from: j, reason: collision with root package name */
    public final float f19351j;

    /* renamed from: k, reason: collision with root package name */
    public final float f19352k;

    /* renamed from: l, reason: collision with root package name */
    public final float f19353l;

    /* renamed from: m, reason: collision with root package name */
    public final int f19354m;

    /* renamed from: n, reason: collision with root package name */
    public final int f19355n;

    /* renamed from: o, reason: collision with root package name */
    public final int f19356o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f19357p;

    public v3(Launcher launcher, Workspace workspace) {
        this.f19344a = launcher;
        this.f19345b = workspace;
        C1555b0 deviceProfile = launcher.getDeviceProfile();
        Resources resources = launcher.getResources();
        this.f19354m = resources.getInteger(R.integer.config_allAppsTransitionTime);
        this.f19355n = resources.getInteger(R.integer.config_overviewTransitionTime);
        this.f19356o = resources.getInteger(R.integer.config_overlayTransitionTime);
        this.f19351j = resources.getInteger(R.integer.config_workspaceSpringLoadShrinkPercentage) / 100.0f;
        this.f19352k = resources.getInteger(R.integer.config_workspaceOverviewShrinkPercentage) / 100.0f;
        this.f19353l = resources.getInteger(R.integer.config_workspaceScrimAlpha) / 100.0f;
        this.f19357p = deviceProfile.e;
    }
}
