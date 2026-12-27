package A1;

import K1.s;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.manager.v;
import com.google.android.gms.internal.ads.AbstractC1230sp;
import com.google.android.gms.internal.ads.C1066p;
import com.google.android.gms.internal.ads.C1129qb;
import com.google.android.gms.internal.ads.C1140qm;
import com.google.android.gms.internal.ads.Cj;
import com.google.android.gms.internal.ads.Gy;
import com.google.android.gms.internal.ads.H4;
import com.google.android.gms.internal.ads.ZC;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f16k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f17l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f18m;

    public /* synthetic */ g(Object obj, boolean z5, int i6) {
        this.f16k = i6;
        this.f18m = obj;
        this.f17l = z5;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z5 = this.f17l;
        Object obj = this.f18m;
        switch (this.f16k) {
            case 0:
                h hVar = (h) obj;
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    String str = hVar.f30v.f1050k;
                    Context context = hVar.f28t;
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    H4.i(context, str, z5, hVar.f31w).m();
                    return;
                } catch (NullPointerException e) {
                    hVar.f26r.g(2027, System.currentTimeMillis() - currentTimeMillis, e);
                    return;
                }
            case 1:
                ((s) obj).e(z5, false);
                return;
            case 2:
                androidx.work.impl.constraints.trackers.e eVar = (androidx.work.impl.constraints.trackers.e) obj;
                eVar.getClass();
                s1.m.a();
                V0.b bVar = (V0.b) eVar.f6653b;
                boolean z6 = bVar.f3636k;
                bVar.f3636k = z5;
                if (z6 != z5) {
                    ((com.bumptech.glide.manager.s) bVar.f3637l).a(z5);
                    return;
                }
                return;
            case 3:
                ((v) obj).f6879l.a(z5);
                return;
            case 4:
                ((C1129qb) obj).u(z5);
                return;
            case 5:
                Cj cj = (Cj) obj;
                View c6 = cj.f7533u.c();
                Map l2 = cj.f7533u.l();
                Map o5 = cj.f7533u.o();
                ImageView.ScaleType p5 = cj.p();
                cj.f7524l.f(null, c6, l2, o5, this.f17l, p5, 0);
                return;
            default:
                C1066p c1066p = (C1066p) obj;
                c1066p.getClass();
                int i6 = AbstractC1230sp.f14158a;
                ZC zc = c1066p.f13486b.f10780k;
                if (zc.f11163W != z5) {
                    zc.f11163W = z5;
                    Gy gy = new Gy(z5);
                    C1140qm c1140qm = zc.f11181v;
                    c1140qm.c(23, gy);
                    c1140qm.b();
                    return;
                }
                return;
        }
    }
}
