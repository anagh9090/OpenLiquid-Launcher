package androidx.work;

import F1.c;
import J0.g;
import J0.h;
import J0.u;
import R0.o;
import R0.p;
import R0.q;
import W2.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class ListenableWorker {

    /* renamed from: k, reason: collision with root package name */
    public final Context f6579k;

    /* renamed from: l, reason: collision with root package name */
    public final WorkerParameters f6580l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f6581m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f6582n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f6583o;

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context != null) {
            if (workerParameters != null) {
                this.f6579k = context;
                this.f6580l = workerParameters;
                return;
            }
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        throw new IllegalArgumentException("Application Context is null");
    }

    public final Context getApplicationContext() {
        return this.f6579k;
    }

    public Executor getBackgroundExecutor() {
        return this.f6580l.f6589f;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [W2.a, java.lang.Object, S0.k] */
    public a getForegroundInfoAsync() {
        ?? obj = new Object();
        obj.k(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return obj;
    }

    public final UUID getId() {
        return this.f6580l.f6585a;
    }

    public final g getInputData() {
        return this.f6580l.f6586b;
    }

    public final Network getNetwork() {
        return (Network) this.f6580l.f6588d.f21499n;
    }

    public final int getRunAttemptCount() {
        return this.f6580l.e;
    }

    public final Set<String> getTags() {
        return this.f6580l.f6587c;
    }

    public T0.a getTaskExecutor() {
        return this.f6580l.g;
    }

    public final List<String> getTriggeredContentAuthorities() {
        return (List) this.f6580l.f6588d.f21497l;
    }

    public final List<Uri> getTriggeredContentUris() {
        return (List) this.f6580l.f6588d.f21498m;
    }

    public u getWorkerFactory() {
        return this.f6580l.f6590h;
    }

    public boolean isRunInForeground() {
        return this.f6583o;
    }

    public final boolean isStopped() {
        return this.f6581m;
    }

    public final boolean isUsed() {
        return this.f6582n;
    }

    public void onStopped() {
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [W2.a, java.lang.Object] */
    public final a setForegroundAsync(h hVar) {
        this.f6583o = true;
        p pVar = this.f6580l.f6592j;
        Context applicationContext = getApplicationContext();
        UUID id = getId();
        pVar.getClass();
        ?? obj = new Object();
        pVar.f2898a.o(new o((Object) pVar, (Object) obj, (Serializable) id, (Object) hVar, (Object) applicationContext, 0));
        return obj;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [W2.a, java.lang.Object] */
    public a setProgressAsync(g gVar) {
        q qVar = this.f6580l.f6591i;
        getApplicationContext();
        UUID id = getId();
        qVar.getClass();
        ?? obj = new Object();
        qVar.f2903b.o(new c(qVar, id, gVar, obj, 4, false));
        return obj;
    }

    public void setRunInForeground(boolean z5) {
        this.f6583o = z5;
    }

    public final void setUsed() {
        this.f6582n = true;
    }

    public abstract a startWork();

    public final void stop() {
        this.f6581m = true;
        onStopped();
    }
}
