package W1;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* renamed from: W1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0144i extends AbstractC0140e implements U1.c {

    /* renamed from: y, reason: collision with root package name */
    public final Set f3886y;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC0144i(Context context, Looper looper, int i6, A1.p pVar, U1.g gVar, U1.h hVar) {
        super(context, looper, r3, r4, i6, new l(gVar), new l(hVar), (String) pVar.f53l);
        G a6 = G.a(context);
        T1.e eVar = T1.e.f3187d;
        w.e(gVar);
        w.e(hVar);
        Set set = (Set) pVar.f55n;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f3886y = set;
    }

    @Override // U1.c
    public final Set b() {
        if (l()) {
            return this.f3886y;
        }
        return Collections.EMPTY_SET;
    }

    @Override // W1.AbstractC0140e
    public final Account q() {
        return null;
    }

    @Override // W1.AbstractC0140e
    public final Set t() {
        return this.f3886y;
    }
}
