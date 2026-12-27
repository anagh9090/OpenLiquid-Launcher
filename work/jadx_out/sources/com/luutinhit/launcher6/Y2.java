package com.luutinhit.launcher6;

import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class Y2 {

    /* renamed from: a, reason: collision with root package name */
    public final Launcher f17538a;

    /* renamed from: b, reason: collision with root package name */
    public final String f17539b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f17540c;

    public Y2(Launcher launcher) {
        this.f17538a = launcher;
        this.f17539b = launcher.getResources().getString(R.string.receive_launch_broadcasts_permission);
        this.f17540c = launcher.getResources().getStringArray(R.array.launch_broadcast_targets);
    }
}
