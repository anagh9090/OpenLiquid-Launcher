package R0;

import android.content.Context;
import androidx.work.ListenableWorker;

/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f2885q = 0;

    /* renamed from: k, reason: collision with root package name */
    public final S0.k f2886k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public final Context f2887l;

    /* renamed from: m, reason: collision with root package name */
    public final Q0.i f2888m;

    /* renamed from: n, reason: collision with root package name */
    public final ListenableWorker f2889n;

    /* renamed from: o, reason: collision with root package name */
    public final p f2890o;

    /* renamed from: p, reason: collision with root package name */
    public final g2.e f2891p;

    static {
        J0.n.e("WorkForegroundRunnable");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, S0.k] */
    public n(Context context, Q0.i iVar, ListenableWorker listenableWorker, p pVar, g2.e eVar) {
        this.f2887l = context;
        this.f2888m = iVar;
        this.f2889n = listenableWorker;
        this.f2890o = pVar;
        this.f2891p = eVar;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, S0.k, S0.i] */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.f2888m.f2690q && !K.a.a()) {
            ?? obj = new Object();
            g2.e eVar = this.f2891p;
            ((T0.b) eVar.f21499n).execute(new m(this, obj, 0));
            obj.a(new m(this, obj, 1), (T0.b) eVar.f21499n);
            return;
        }
        this.f2886k.j(null);
    }
}
