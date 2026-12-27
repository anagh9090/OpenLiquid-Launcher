package O0;

import Q0.i;
import android.os.Build;

/* loaded from: classes.dex */
public final class a extends b {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(androidx.work.impl.constraints.trackers.d dVar, int i6) {
        super(dVar);
        this.e = i6;
    }

    @Override // O0.b
    public final boolean a(i iVar) {
        switch (this.e) {
            case 0:
                return iVar.f2683j.f1753b;
            case 1:
                return iVar.f2683j.f1755d;
            case 2:
                if (iVar.f2683j.f1752a == 2) {
                    return true;
                }
                return false;
            case 3:
                int i6 = iVar.f2683j.f1752a;
                if (i6 != 3 && (Build.VERSION.SDK_INT < 30 || i6 != 6)) {
                    return false;
                }
                return true;
            default:
                return iVar.f2683j.e;
        }
    }

    @Override // O0.b
    public final boolean b(Object obj) {
        switch (this.e) {
            case 0:
                return !((Boolean) obj).booleanValue();
            case 1:
                return !((Boolean) obj).booleanValue();
            case 2:
                N0.a aVar = (N0.a) obj;
                if (Build.VERSION.SDK_INT >= 26) {
                    if (!aVar.f2169a || !aVar.f2170b) {
                        return true;
                    }
                    return false;
                }
                return true ^ aVar.f2169a;
            case 3:
                N0.a aVar2 = (N0.a) obj;
                if (aVar2.f2169a && !aVar2.f2171c) {
                    return false;
                }
                return true;
            default:
                return !((Boolean) obj).booleanValue();
        }
    }
}
