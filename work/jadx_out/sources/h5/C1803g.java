package h5;

import java.util.concurrent.CompletableFuture;

/* renamed from: h5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1803g extends CompletableFuture {

    /* renamed from: k, reason: collision with root package name */
    public final C1816u f21778k;

    public C1803g(C1816u c1816u) {
        this.f21778k = c1816u;
    }

    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        if (z5) {
            this.f21778k.cancel();
        }
        return super.cancel(z5);
    }
}
