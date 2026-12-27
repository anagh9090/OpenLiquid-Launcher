package com.google.android.gms.internal.ads;

import android.content.Intent;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.tt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1278tt implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f14366k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0363Sb f14367l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Runnable f14368m;

    public /* synthetic */ RunnableC1278tt(C0363Sb c0363Sb, Runnable runnable, int i6) {
        this.f14366k = i6;
        this.f14367l = c0363Sb;
        this.f14368m = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14366k) {
            case 0:
                Runnable runnable = this.f14368m;
                C0363Sb c0363Sb = this.f14367l;
                c0363Sb.getClass();
                try {
                    runnable.run();
                    return;
                } catch (RuntimeException e) {
                    ((Gw) c0363Sb.f10131n).b("error caused by ", e);
                    return;
                }
            default:
                C0363Sb c0363Sb2 = this.f14367l;
                Runnable runnable2 = this.f14368m;
                if (((InterfaceC0753ht) c0363Sb2.f10137t) == null && !c0363Sb2.f10129l) {
                    ((Gw) c0363Sb2.f10131n).d("Initiate binding to the service.", new Object[0]);
                    synchronized (((ArrayList) c0363Sb2.f10132o)) {
                        ((ArrayList) c0363Sb2.f10132o).add(runnable2);
                    }
                    ServiceConnectionC1322ut serviceConnectionC1322ut = new ServiceConnectionC1322ut(c0363Sb2);
                    c0363Sb2.f10136s = serviceConnectionC1322ut;
                    c0363Sb2.f10129l = true;
                    if (!c0363Sb2.f10128k.bindService((Intent) c0363Sb2.f10133p, serviceConnectionC1322ut, 1)) {
                        ((Gw) c0363Sb2.f10131n).d("Failed to bind to the service.", new Object[0]);
                        c0363Sb2.f10129l = false;
                        synchronized (((ArrayList) c0363Sb2.f10132o)) {
                            ((ArrayList) c0363Sb2.f10132o).clear();
                        }
                        return;
                    }
                    return;
                }
                if (c0363Sb2.f10129l) {
                    ((Gw) c0363Sb2.f10131n).d("Waiting to bind to the service.", new Object[0]);
                    synchronized (((ArrayList) c0363Sb2.f10132o)) {
                        ((ArrayList) c0363Sb2.f10132o).add(runnable2);
                    }
                    return;
                }
                runnable2.run();
                return;
        }
    }
}
