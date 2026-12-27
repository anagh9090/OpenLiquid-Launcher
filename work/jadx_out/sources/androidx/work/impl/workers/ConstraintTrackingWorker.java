package androidx.work.impl.workers;

import A3.h;
import J0.n;
import K0.m;
import N0.b;
import S0.k;
import T0.a;
import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements b {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f6666u = 0;

    /* renamed from: p, reason: collision with root package name */
    public final WorkerParameters f6667p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f6668q;

    /* renamed from: r, reason: collision with root package name */
    public volatile boolean f6669r;

    /* renamed from: s, reason: collision with root package name */
    public final k f6670s;

    /* renamed from: t, reason: collision with root package name */
    public ListenableWorker f6671t;

    static {
        n.e("ConstraintTrkngWrkr");
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, S0.k] */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f6667p = workerParameters;
        this.f6668q = new Object();
        this.f6669r = false;
        this.f6670s = new Object();
    }

    @Override // N0.b
    public final void d(ArrayList arrayList) {
        n c6 = n.c();
        String.format("Constraints changed for %s", arrayList);
        c6.a(new Throwable[0]);
        synchronized (this.f6668q) {
            this.f6669r = true;
        }
    }

    @Override // N0.b
    public final void e(List list) {
    }

    @Override // androidx.work.ListenableWorker
    public final a getTaskExecutor() {
        return m.Z(getApplicationContext()).f1847n;
    }

    @Override // androidx.work.ListenableWorker
    public final boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.f6671t;
        if (listenableWorker != null && listenableWorker.isRunInForeground()) {
            return true;
        }
        return false;
    }

    @Override // androidx.work.ListenableWorker
    public final void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.f6671t;
        if (listenableWorker != null && !listenableWorker.isStopped()) {
            this.f6671t.stop();
        }
    }

    @Override // androidx.work.ListenableWorker
    public final W2.a startWork() {
        getBackgroundExecutor().execute(new h(14, this));
        return this.f6670s;
    }
}
