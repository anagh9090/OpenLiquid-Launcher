package R0;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f2862m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ K0.m f2863n;

    public /* synthetic */ b(K0.m mVar, int i6) {
        this.f2862m = i6;
        this.f2863n = mVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // R0.c
    public final void c() {
        switch (this.f2862m) {
            case 0:
                K0.m mVar = this.f2863n;
                WorkDatabase workDatabase = mVar.f1846m;
                workDatabase.c();
                try {
                    ArrayList g = workDatabase.t().g();
                    int size = g.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = g.get(i6);
                        i6++;
                        c.a(mVar, (String) obj);
                    }
                    workDatabase.m();
                    workDatabase.j();
                    K0.d.a(mVar.f1845l, mVar.f1846m, mVar.f1848o);
                    return;
                } catch (Throwable th) {
                    workDatabase.j();
                    throw th;
                }
            default:
                K0.m mVar2 = this.f2863n;
                WorkDatabase workDatabase2 = mVar2.f1846m;
                workDatabase2.c();
                try {
                    ArrayList f6 = workDatabase2.t().f();
                    int size2 = f6.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = f6.get(i7);
                        i7++;
                        c.a(mVar2, (String) obj2);
                    }
                    workDatabase2.m();
                    workDatabase2.j();
                    return;
                } catch (Throwable th2) {
                    workDatabase2.j();
                    throw th2;
                }
        }
    }
}
