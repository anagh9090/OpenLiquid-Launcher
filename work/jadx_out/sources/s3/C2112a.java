package s3;

import android.content.Context;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.compat.q;
import com.luutinhit.launcher6.compat.r;
import java.util.Comparator;

/* renamed from: s3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2112a implements Comparator {

    /* renamed from: k, reason: collision with root package name */
    public final r f24030k;

    /* renamed from: l, reason: collision with root package name */
    public final q f24031l = q.b();

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g2.e f24032m;

    public C2112a(Context context, g2.e eVar) {
        this.f24032m = eVar;
        this.f24030k = r.e(context);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj;
        AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) obj2;
        int m5 = this.f24032m.m(abstractC1584i1.f18371y.toString(), abstractC1584i12.f18371y.toString());
        if (m5 == 0 && (abstractC1584i1 instanceof C1558c) && (abstractC1584i12 instanceof C1558c) && (m5 = ((C1558c) abstractC1584i1).f17842E.compareTo(((C1558c) abstractC1584i12).f17842E)) == 0) {
            if (this.f24031l.equals(abstractC1584i1.f18356A)) {
                return -1;
            }
            q qVar = abstractC1584i1.f18356A;
            r rVar = this.f24030k;
            return Long.valueOf(rVar.f(qVar)).compareTo(Long.valueOf(rVar.f(abstractC1584i12.f18356A)));
        }
        return m5;
    }
}
