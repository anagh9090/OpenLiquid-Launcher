package androidx.core.app;

import A1.o;
import D.i;
import D.j;
import D.n;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashMap;

@Deprecated
/* loaded from: classes.dex */
public abstract class JobIntentService extends Service {

    /* renamed from: p, reason: collision with root package name */
    public static final HashMap f5875p = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    public n f5876k;

    /* renamed from: l, reason: collision with root package name */
    public i f5877l;

    /* renamed from: m, reason: collision with root package name */
    public o f5878m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f5879n = false;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f5880o;

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f5880o = null;
        } else {
            this.f5880o = new ArrayList();
        }
    }

    public final void a(boolean z5) {
        if (this.f5878m == null) {
            this.f5878m = new o(1, this);
            i iVar = this.f5877l;
            if (iVar != null && z5) {
                synchronized (iVar) {
                    try {
                        if (!iVar.f778c) {
                            iVar.f778c = true;
                            iVar.f777b.acquire(600000L);
                            iVar.f776a.release();
                        }
                    } finally {
                    }
                }
            }
            this.f5878m.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public abstract void b();

    public final void c() {
        ArrayList arrayList = this.f5880o;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f5878m = null;
                    ArrayList arrayList2 = this.f5880o;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        a(false);
                    } else if (!this.f5879n) {
                        this.f5877l.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        IBinder binder;
        n nVar = this.f5876k;
        if (nVar != null) {
            binder = nVar.getBinder();
            return binder;
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            this.f5876k = new n(this);
            this.f5877l = null;
            return;
        }
        this.f5876k = null;
        ComponentName componentName = new ComponentName(this, getClass());
        HashMap hashMap = f5875p;
        i iVar = (i) hashMap.get(componentName);
        if (iVar == null) {
            if (i6 < 26) {
                iVar = new i(this, componentName);
                hashMap.put(componentName, iVar);
            } else {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
        }
        this.f5877l = iVar;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.f5880o;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f5879n = true;
                this.f5877l.a();
            }
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i6, int i7) {
        if (this.f5880o != null) {
            this.f5877l.b();
            synchronized (this.f5880o) {
                ArrayList arrayList = this.f5880o;
                if (intent == null) {
                    intent = new Intent();
                }
                arrayList.add(new j(this, intent, i7));
                a(true);
            }
            return 3;
        }
        return 2;
    }
}
