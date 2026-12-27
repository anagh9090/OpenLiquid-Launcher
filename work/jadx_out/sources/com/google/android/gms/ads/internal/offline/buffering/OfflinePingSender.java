package com.google.android.gms.ads.internal.offline.buffering;

import B1.C0013e;
import B1.C0031n;
import B1.C0035p;
import J0.g;
import J0.j;
import J0.l;
import J0.m;
import android.content.Context;
import android.os.RemoteException;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.InterfaceC1392wb;

/* loaded from: classes.dex */
public class OfflinePingSender extends Worker {

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC1392wb f6925q;

    public OfflinePingSender(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C0031n c0031n = C0035p.f435f.f437b;
        BinderC1479ya binderC1479ya = new BinderC1479ya();
        c0031n.getClass();
        this.f6925q = (InterfaceC1392wb) new C0013e(context, binderC1479ya).d(context, false);
    }

    @Override // androidx.work.Worker
    public final m doWork() {
        try {
            this.f6925q.g();
            return new l(g.f1762b);
        } catch (RemoteException unused) {
            return new j();
        }
    }
}
