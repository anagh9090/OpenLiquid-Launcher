package w3;

import com.luutinhit.launcher6.RunnableC1644r1;

/* loaded from: classes.dex */
public final /* synthetic */ class H implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f24588k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f24589l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ RunnableC1644r1 f24590m;

    public /* synthetic */ H(int i6, RunnableC1644r1 runnableC1644r1, int i7) {
        this.f24588k = i7;
        this.f24589l = i6;
        this.f24590m = runnableC1644r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24588k) {
            case 0:
                int i6 = this.f24589l;
                RunnableC1644r1 runnableC1644r1 = this.f24590m;
                if (i6 <= 0 || M.f24670x == i6) {
                    runnableC1644r1.run();
                    return;
                }
                return;
            default:
                int i7 = this.f24589l;
                RunnableC1644r1 runnableC1644r12 = this.f24590m;
                if (i7 <= 0 || M.f24670x == i7) {
                    runnableC1644r12.run();
                    return;
                }
                return;
        }
    }
}
