package r0;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;

/* renamed from: r0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC2067b implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23651k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ArrayList f23652l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C2073h f23653m;

    public /* synthetic */ RunnableC2067b(C2073h c2073h, ArrayList arrayList, int i6) {
        this.f23651k = i6;
        this.f23653m = c2073h;
        this.f23652l = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        switch (this.f23651k) {
            case 0:
                ArrayList arrayList = this.f23652l;
                int size = arrayList.size();
                int i6 = 0;
                while (true) {
                    C2073h c2073h = this.f23653m;
                    if (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        C2072g c2072g = (C2072g) obj;
                        e0 e0Var = c2072g.f23704a;
                        c2073h.getClass();
                        View view2 = e0Var.f23681k;
                        int i7 = c2072g.f23707d - c2072g.f23705b;
                        int i8 = c2072g.e - c2072g.f23706c;
                        if (i7 != 0) {
                            view2.animate().translationX(0.0f);
                        }
                        if (i8 != 0) {
                            view2.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator animate = view2.animate();
                        c2073h.f23719p.add(e0Var);
                        animate.setDuration(c2073h.e).setListener(new C2069d(c2073h, e0Var, i7, view2, i8, animate)).start();
                    } else {
                        arrayList.clear();
                        c2073h.f23716m.remove(arrayList);
                        return;
                    }
                }
            case 1:
                ArrayList arrayList2 = this.f23652l;
                int size2 = arrayList2.size();
                int i9 = 0;
                while (true) {
                    C2073h c2073h2 = this.f23653m;
                    if (i9 < size2) {
                        Object obj2 = arrayList2.get(i9);
                        i9++;
                        C2071f c2071f = (C2071f) obj2;
                        c2073h2.getClass();
                        e0 e0Var2 = c2071f.f23697a;
                        View view3 = null;
                        if (e0Var2 == null) {
                            view = null;
                        } else {
                            view = e0Var2.f23681k;
                        }
                        e0 e0Var3 = c2071f.f23698b;
                        if (e0Var3 != null) {
                            view3 = e0Var3.f23681k;
                        }
                        View view4 = view3;
                        ArrayList arrayList3 = c2073h2.f23721r;
                        long j6 = c2073h2.f23593f;
                        if (view != null) {
                            ViewPropertyAnimator duration = view.animate().setDuration(j6);
                            arrayList3.add(c2071f.f23697a);
                            duration.translationX(c2071f.e - c2071f.f23699c);
                            duration.translationY(c2071f.f23701f - c2071f.f23700d);
                            duration.alpha(0.0f).setListener(new C2070e(c2073h2, c2071f, duration, view, 0)).start();
                        }
                        if (view4 != null) {
                            ViewPropertyAnimator animate2 = view4.animate();
                            arrayList3.add(c2071f.f23698b);
                            animate2.translationX(0.0f).translationY(0.0f).setDuration(j6).alpha(1.0f).setListener(new C2070e(c2073h2, c2071f, animate2, view4, 1)).start();
                        }
                    } else {
                        arrayList2.clear();
                        c2073h2.f23717n.remove(arrayList2);
                        return;
                    }
                }
            default:
                ArrayList arrayList4 = this.f23652l;
                int size3 = arrayList4.size();
                int i10 = 0;
                while (true) {
                    C2073h c2073h3 = this.f23653m;
                    if (i10 < size3) {
                        Object obj3 = arrayList4.get(i10);
                        i10++;
                        e0 e0Var4 = (e0) obj3;
                        c2073h3.getClass();
                        View view5 = e0Var4.f23681k;
                        ViewPropertyAnimator animate3 = view5.animate();
                        c2073h3.f23718o.add(e0Var4);
                        animate3.alpha(1.0f).setDuration(c2073h3.f23591c).setListener(new C2068c(c2073h3, e0Var4, view5, animate3)).start();
                    } else {
                        arrayList4.clear();
                        c2073h3.f23715l.remove(arrayList4);
                        return;
                    }
                }
        }
    }
}
