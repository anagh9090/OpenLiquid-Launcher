package androidx.appcompat.app;

import O.S;
import O.X;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4922k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ u f4923l;

    public /* synthetic */ m(u uVar, int i6) {
        this.f4922k = i6;
        this.f4923l = uVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r3.isLaidOut() != false) goto L15;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z5 = true;
        u uVar = this.f4923l;
        switch (this.f4922k) {
            case 0:
                if ((1 & uVar.f4980c0) != 0) {
                    uVar.p(0);
                }
                if ((uVar.f4980c0 & 4096) != 0) {
                    uVar.p(108);
                }
                uVar.f4979b0 = false;
                uVar.f4980c0 = 0;
                return;
            default:
                uVar.f4998z.showAtLocation(uVar.f4997y, 55, 0, 0);
                X x2 = uVar.f4953B;
                if (x2 != null) {
                    x2.b();
                }
                if (uVar.f4954C && (r3 = uVar.f4955D) != null) {
                    WeakHashMap weakHashMap = S.f2213a;
                    break;
                }
                z5 = false;
                if (z5) {
                    uVar.f4997y.setAlpha(0.0f);
                    X a6 = S.a(uVar.f4997y);
                    a6.a(1.0f);
                    uVar.f4953B = a6;
                    a6.d(new o(0, this));
                    return;
                }
                uVar.f4997y.setAlpha(1.0f);
                uVar.f4997y.setVisibility(0);
                return;
        }
    }
}
