package androidx.emoji2.text;

import java.util.concurrent.ThreadPoolExecutor;
import m3.C1956d;

/* loaded from: classes.dex */
public final class i extends e2.e {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e2.e f5966i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f5967j;

    public i(e2.e eVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f5966i = eVar;
        this.f5967j = threadPoolExecutor;
    }

    @Override // e2.e
    public final void F(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f5967j;
        try {
            this.f5966i.F(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // e2.e
    public final void G(C1956d c1956d) {
        ThreadPoolExecutor threadPoolExecutor = this.f5967j;
        try {
            this.f5966i.G(c1956d);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
