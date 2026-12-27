package K0;

import android.os.Build;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f1822a = 0;

    static {
        J0.n.e("Schedulers");
    }

    public static void a(J0.b bVar, WorkDatabase workDatabase, List list) {
        if (list != null && list.size() != 0) {
            Q0.j t5 = workDatabase.t();
            workDatabase.c();
            try {
                int i6 = Build.VERSION.SDK_INT;
                int i7 = bVar.f1750h;
                if (i6 == 23) {
                    i7 /= 2;
                }
                ArrayList b2 = t5.b(i7);
                ArrayList a6 = t5.a();
                if (b2.size() > 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int size = b2.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = b2.get(i8);
                        i8++;
                        t5.i(((Q0.i) obj).f2676a, currentTimeMillis);
                    }
                }
                workDatabase.m();
                workDatabase.j();
                if (b2.size() > 0) {
                    Q0.i[] iVarArr = (Q0.i[]) b2.toArray(new Q0.i[b2.size()]);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        c cVar = (c) it.next();
                        if (cVar.f()) {
                            cVar.c(iVarArr);
                        }
                    }
                }
                if (a6.size() > 0) {
                    Q0.i[] iVarArr2 = (Q0.i[]) a6.toArray(new Q0.i[a6.size()]);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        c cVar2 = (c) it2.next();
                        if (!cVar2.f()) {
                            cVar2.c(iVarArr2);
                        }
                    }
                }
            } catch (Throwable th) {
                workDatabase.j();
                throw th;
            }
        }
    }
}
