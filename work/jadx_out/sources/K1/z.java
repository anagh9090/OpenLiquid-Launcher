package K1;

import com.google.android.gms.internal.ads.C0788il;
import com.google.android.gms.internal.ads.Xi;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class z implements Xi {

    /* renamed from: k, reason: collision with root package name */
    public final C0788il f2002k;

    /* renamed from: l, reason: collision with root package name */
    public final y f2003l;

    /* renamed from: m, reason: collision with root package name */
    public final String f2004m;

    public z(C0788il c0788il, y yVar, String str) {
        this.f2002k = c0788il;
        this.f2003l = yVar;
        this.f2004m = str;
    }

    @Override // com.google.android.gms.internal.ads.Xi
    public final void b(n nVar) {
        if (nVar == null) {
            return;
        }
        y yVar = this.f2003l;
        String str = this.f2004m;
        C0788il c0788il = this.f2002k;
        String str2 = nVar.f1959b;
        synchronized (yVar) {
            A1.r.f67A.f75j.getClass();
            yVar.e.put(str, new x(Long.valueOf(System.currentTimeMillis()), str2, new HashSet()));
            yVar.g();
            yVar.e(c0788il);
        }
    }

    @Override // com.google.android.gms.internal.ads.Xi
    public final void a(String str) {
    }
}
