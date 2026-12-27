package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.Workspace;
import g3.C1771d;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.oe, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1044oe implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13392k = 1;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f13393l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f13394m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f13395n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f13396o;

    public RunnableC1044oe(AbstractC1088pe abstractC1088pe, String str, String str2, long j6) {
        this.f13394m = str;
        this.f13395n = str2;
        this.f13393l = j6;
        this.f13396o = abstractC1088pe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13392k) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put("event", "precacheComplete");
                hashMap.put("src", (String) this.f13394m);
                hashMap.put("cachedSrc", (String) this.f13395n);
                hashMap.put("totalDuration", Long.toString(this.f13393l));
                AbstractC1088pe.h((AbstractC1088pe) this.f13396o, hashMap);
                return;
            case 1:
                Hp hp = (Hp) this.f13394m;
                long j6 = this.f13393l;
                Gp gp = (Gp) this.f13395n;
                Bundle bundle = (Bundle) this.f13396o;
                hp.getClass();
                A1.r rVar = A1.r.f67A;
                rVar.f75j.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime() - j6;
                if (((Boolean) X7.f10914a.t()).booleanValue()) {
                    String canonicalName = gp.getClass().getCanonicalName();
                    if (canonicalName == null) {
                        canonicalName = "";
                    }
                    com.google.android.gms.ads.internal.util.E.k("Signal runtime (ms) : " + canonicalName + " = " + elapsedRealtime);
                }
                C1161r7 c1161r7 = AbstractC1293u7.f14513S1;
                B1.r rVar2 = B1.r.f441d;
                if (((Boolean) rVar2.f444c.a(c1161r7)).booleanValue()) {
                    if (((Boolean) rVar2.f444c.a(AbstractC1293u7.f14519T1)).booleanValue()) {
                        synchronized (hp) {
                            bundle.putLong("sig" + gp.b(), elapsedRealtime);
                        }
                    }
                }
                if (((Boolean) rVar2.f444c.a(AbstractC1293u7.f14502Q1)).booleanValue()) {
                    C1049oj a6 = hp.e.a();
                    a6.p("action", "lat_ms");
                    a6.p("lat_grp", "sig_lat_grp");
                    a6.p("lat_id", String.valueOf(gp.b()));
                    a6.p("clat_ms", String.valueOf(elapsedRealtime));
                    if (((Boolean) rVar2.f444c.a(AbstractC1293u7.R1)).booleanValue()) {
                        synchronized (hp) {
                            hp.g++;
                        }
                        a6.p("seq_num", rVar.g.f15156c.f15542c.j());
                        synchronized (hp) {
                            try {
                                if (hp.g == hp.f8641b.size() && hp.f8644f != 0) {
                                    hp.g = 0;
                                    rVar.f75j.getClass();
                                    String valueOf = String.valueOf(SystemClock.elapsedRealtime() - hp.f8644f);
                                    if (gp.b() > 39 && gp.b() < 52) {
                                        a6.p("lat_gmssg", valueOf);
                                    } else {
                                        a6.p("lat_clsg", valueOf);
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                    ((C0875kl) a6.f13420m).f12834b.execute(new RunnableC0831jl(a6, 1));
                    return;
                }
                return;
            default:
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) this.f13394m;
                boolean z5 = abstractC1584i1 instanceof C1558c;
                C1771d c1771d = (C1771d) this.f13396o;
                int[] iArr = (int[]) this.f13395n;
                Launcher launcher = c1771d.f21514l;
                if (z5) {
                    com.luutinhit.launcher6.W2 i6 = ((C1558c) abstractC1584i1).i();
                    LauncherModel.c(c1771d.f21514l, i6, -100L, this.f13393l, iArr[0], iArr[1]);
                    ArrayList<AbstractC1584i1> arrayList = new ArrayList<>();
                    arrayList.add(i6);
                    launcher.bindItems(arrayList, 0, arrayList.size(), true);
                } else if (abstractC1584i1 instanceof com.luutinhit.launcher6.Q2) {
                    com.luutinhit.launcher6.Q2 q22 = (com.luutinhit.launcher6.Q2) abstractC1584i1;
                    Workspace workspace = launcher.getWorkspace();
                    workspace.n0(workspace.T0(this.f13393l));
                    c1771d.f21514l.addPendingItem(q22, -100L, this.f13393l, iArr, q22.f18363q, q22.f18364r);
                }
                launcher.getDragLayer().announceForAccessibility(launcher.getResources().getString(R.string.item_added_to_workspace));
                return;
        }
    }

    public /* synthetic */ RunnableC1044oe(Hp hp, long j6, Gp gp, Bundle bundle) {
        this.f13394m = hp;
        this.f13393l = j6;
        this.f13395n = gp;
        this.f13396o = bundle;
    }

    public RunnableC1044oe(C1771d c1771d, AbstractC1584i1 abstractC1584i1, long j6, int[] iArr) {
        this.f13396o = c1771d;
        this.f13394m = abstractC1584i1;
        this.f13393l = j6;
        this.f13395n = iArr;
    }
}
