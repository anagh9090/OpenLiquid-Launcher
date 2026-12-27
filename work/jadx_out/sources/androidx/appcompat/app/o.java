package androidx.appcompat.app;

import O.G;
import O.S;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class o extends e5.b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4925k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f4926l;

    public /* synthetic */ o(int i6, Object obj) {
        this.f4925k = i6;
        this.f4926l = obj;
    }

    @Override // O.Y
    public final void a() {
        Object obj = this.f4926l;
        switch (this.f4925k) {
            case 0:
                u uVar = ((m) obj).f4923l;
                uVar.f4997y.setAlpha(1.0f);
                uVar.f4953B.d(null);
                uVar.f4953B = null;
                return;
            case 1:
                u uVar2 = (u) obj;
                uVar2.f4997y.setAlpha(1.0f);
                uVar2.f4953B.d(null);
                uVar2.f4953B = null;
                return;
            default:
                g2.g gVar = (g2.g) obj;
                ((u) gVar.f21505m).f4997y.setVisibility(8);
                u uVar3 = (u) gVar.f21505m;
                PopupWindow popupWindow = uVar3.f4998z;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (uVar3.f4997y.getParent() instanceof View) {
                    View view = (View) uVar3.f4997y.getParent();
                    WeakHashMap weakHashMap = S.f2213a;
                    G.c(view);
                }
                uVar3.f4997y.e();
                uVar3.f4953B.d(null);
                uVar3.f4953B = null;
                ViewGroup viewGroup = uVar3.f4955D;
                WeakHashMap weakHashMap2 = S.f2213a;
                G.c(viewGroup);
                return;
        }
    }

    @Override // e5.b, O.Y
    public void c() {
        Object obj = this.f4926l;
        switch (this.f4925k) {
            case 0:
                ((m) obj).f4923l.f4997y.setVisibility(0);
                return;
            case 1:
                u uVar = (u) obj;
                uVar.f4997y.setVisibility(0);
                if (uVar.f4997y.getParent() instanceof View) {
                    View view = (View) uVar.f4997y.getParent();
                    WeakHashMap weakHashMap = S.f2213a;
                    G.c(view);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
