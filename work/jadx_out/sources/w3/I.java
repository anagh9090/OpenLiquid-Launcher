package w3;

import com.luutinhit.launcher6.RunnableC1644r1;

/* loaded from: classes.dex */
public final /* synthetic */ class I implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f24591k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f24592l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ RunnableC1644r1 f24593m;

    public /* synthetic */ I(int i6, RunnableC1644r1 runnableC1644r1, int i7) {
        this.f24591k = i7;
        this.f24592l = i6;
        this.f24593m = runnableC1644r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24591k) {
            case 0:
                int i6 = this.f24592l;
                RunnableC1644r1 runnableC1644r1 = this.f24593m;
                if (i6 <= 0 || M.f24670x == i6) {
                    runnableC1644r1.run();
                    return;
                }
                return;
            default:
                int i7 = this.f24592l;
                RunnableC1644r1 runnableC1644r12 = this.f24593m;
                if (i7 <= 0 || M.f24670x == i7) {
                    runnableC1644r12.run();
                    return;
                }
                return;
        }
    }
}
