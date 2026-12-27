package L;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class k implements ThreadFactory {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2040k;

    public /* synthetic */ k(int i6) {
        this.f2040k = i6;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f2040k) {
            case 0:
                return new j(runnable);
            default:
                return new Thread(new A3.h(19, runnable), "glide-active-resources");
        }
    }
}
