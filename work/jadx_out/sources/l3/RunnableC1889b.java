package l3;

import com.luutinhit.launcher6.Launcher;

/* renamed from: l3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1889b implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22300k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Launcher f22301l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f22302m;

    public /* synthetic */ RunnableC1889b(Launcher launcher, int i6, int i7) {
        this.f22300k = i7;
        this.f22301l = launcher;
        this.f22302m = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22300k) {
            case 0:
                this.f22301l.updateIconTextColor(this.f22302m);
                return;
            default:
                this.f22301l.updateIconTextColor(this.f22302m);
                return;
        }
    }
}
