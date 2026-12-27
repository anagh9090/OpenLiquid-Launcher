package com.luutinhit.launcher6;

import java.util.Objects;

/* loaded from: classes.dex */
public final class q3 implements I2 {

    /* renamed from: k, reason: collision with root package name */
    public final CellLayout f19088k;

    /* renamed from: l, reason: collision with root package name */
    public final int f19089l;

    /* renamed from: m, reason: collision with root package name */
    public final int f19090m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Workspace f19091n;

    public q3(Workspace workspace, CellLayout cellLayout, int i6, int i7) {
        this.f19091n = workspace;
        this.f19088k = cellLayout;
        this.f19089l = i6;
        this.f19090m = i7;
    }

    @Override // com.luutinhit.launcher6.I2
    public final void j(RunnableC1550a runnableC1550a) {
        Objects.toString(runnableC1550a);
        Workspace workspace = this.f19091n;
        M0 m02 = workspace.f17509z1;
        if (m02 != null) {
            m02.b();
        }
        M0 m03 = new M0(workspace.f17487b1, null);
        workspace.f17509z1 = m03;
        m03.f17173a = this.f19089l;
        m03.f17174b = this.f19090m;
        CellLayout cellLayout = this.f19088k;
        Objects.toString(cellLayout);
        m03.f17175c = cellLayout;
        workspace.f17509z1.a();
        cellLayout.I(workspace.f17509z1);
        workspace.setDragMode(1);
    }
}
