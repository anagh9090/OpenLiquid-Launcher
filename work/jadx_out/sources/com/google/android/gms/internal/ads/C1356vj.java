package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.vj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1356vj implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15020a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f15021b;

    /* renamed from: c, reason: collision with root package name */
    public final C1430xC f15022c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f15023d;
    public final C1430xC e;

    public /* synthetic */ C1356vj(C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, C1430xC c1430xC4, int i6) {
        this.f15020a = i6;
        this.f15021b = c1430xC;
        this.f15022c = c1430xC2;
        this.f15023d = c1430xC3;
        this.e = c1430xC4;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, Q0.j] */
    public Q0.j a() {
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f15021b.e();
        Ug ug = (Ug) this.f15022c.e();
        Tn tn = (Tn) this.f15023d.e();
        Mr mr = (Mr) this.e.e();
        ?? obj = new Object();
        obj.f2696f = new Object();
        obj.g = new AtomicBoolean();
        obj.f2692a = c0250Ad;
        obj.f2693b = scheduledExecutorService;
        obj.f2694c = ug;
        obj.f2695d = tn;
        obj.e = mr;
        return obj;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final /* bridge */ /* synthetic */ Object e() {
        switch (this.f15020a) {
            case 0:
                C5 c52 = (C5) this.f15021b.e();
                Executor executor = (Executor) this.f15022c.e();
                Context context = (Context) this.f15023d.e();
                return new C1134qg(executor, new C0958mg(context, c52), (C0162a) this.e.e());
            case 1:
                return new C1094pk((Executor) this.f15021b.e(), (C1134qg) this.f15022c.e(), (Pi) this.f15023d.e(), (C0521cg) this.e.e());
            default:
                return a();
        }
    }
}
