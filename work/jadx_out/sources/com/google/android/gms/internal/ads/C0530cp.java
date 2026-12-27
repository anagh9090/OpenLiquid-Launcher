package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.cp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0530cp {

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f11658b = new ArrayList(50);

    /* renamed from: a, reason: collision with root package name */
    public final Handler f11659a;

    public C0530cp(Handler handler) {
        this.f11659a = handler;
    }

    public static /* bridge */ /* synthetic */ void d(Ro ro) {
        ArrayList arrayList = f11658b;
        synchronized (arrayList) {
            if (arrayList.size() < 50) {
                arrayList.add(ro);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Ro e() {
        Ro ro;
        ArrayList arrayList = f11658b;
        synchronized (arrayList) {
            try {
                if (arrayList.isEmpty()) {
                    ro = new Object();
                } else {
                    ro = (Ro) arrayList.remove(arrayList.size() - 1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ro;
    }

    public final Ro a(int i6, Object obj) {
        Ro e = e();
        e.f10020a = this.f11659a.obtainMessage(i6, obj);
        return e;
    }

    public final boolean b(Runnable runnable) {
        return this.f11659a.post(runnable);
    }

    public final boolean c(int i6) {
        return this.f11659a.sendEmptyMessage(i6);
    }
}
