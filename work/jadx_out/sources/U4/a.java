package U4;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f3584k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f3585l;

    public /* synthetic */ a(String str, boolean z5) {
        this.f3584k = str;
        this.f3585l = z5;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f3584k);
        thread.setDaemon(this.f3585l);
        return thread;
    }
}
