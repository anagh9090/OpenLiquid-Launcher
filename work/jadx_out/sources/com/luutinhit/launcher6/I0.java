package com.luutinhit.launcher6;

/* loaded from: classes.dex */
public final class I0 implements I2 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17053k;

    /* renamed from: l, reason: collision with root package name */
    public final C1636p0 f17054l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Folder f17055m;

    public /* synthetic */ I0(Folder folder, C1636p0 c1636p0, int i6) {
        this.f17053k = i6;
        this.f17055m = folder;
        this.f17054l = c1636p0;
    }

    @Override // com.luutinhit.launcher6.I2
    public final void j(RunnableC1550a runnableC1550a) {
        switch (this.f17053k) {
            case 0:
                this.f17055m.T(this.f17054l);
                return;
            default:
                Folder folder = this.f17055m;
                int i6 = folder.f16862i0;
                if (i6 == 0) {
                    folder.f16875u.i0();
                    folder.f16861h0 = -1;
                } else if (i6 == 1) {
                    folder.f16875u.j0();
                    folder.f16861h0 = -1;
                } else {
                    return;
                }
                folder.f16862i0 = -1;
                I0 i02 = new I0(folder, this.f17054l, 0);
                RunnableC1550a runnableC1550a2 = folder.f16868n;
                runnableC1550a2.f17546n = i02;
                runnableC1550a2.b(900L);
                return;
        }
    }
}
