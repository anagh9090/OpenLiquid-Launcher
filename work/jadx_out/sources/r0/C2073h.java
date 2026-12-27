package r0;

import O.C0083p;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import k0.AbstractC1854a;

/* renamed from: r0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2073h extends AbstractC2054I {

    /* renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f23710s;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f23711h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f23712i;

    /* renamed from: j, reason: collision with root package name */
    public ArrayList f23713j;

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f23714k;

    /* renamed from: l, reason: collision with root package name */
    public ArrayList f23715l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f23716m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f23717n;

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f23718o;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f23719p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f23720q;

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f23721r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((e0) arrayList.get(size)).f23681k.animate().cancel();
        }
    }

    /* JADX WARN: Type inference failed for: r12v4, types: [r0.f, java.lang.Object] */
    @Override // r0.AbstractC2054I
    public final boolean a(e0 e0Var, e0 e0Var2, C0083p c0083p, C0083p c0083p2) {
        int i6;
        int i7;
        int i8 = c0083p.f2280a;
        int i9 = c0083p.f2281b;
        if (e0Var2.D()) {
            int i10 = c0083p.f2280a;
            i7 = c0083p.f2281b;
            i6 = i10;
        } else {
            i6 = c0083p2.f2280a;
            i7 = c0083p2.f2281b;
        }
        if (e0Var == e0Var2) {
            return g(e0Var, i8, i9, i6, i7);
        }
        View view = e0Var.f23681k;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        l(e0Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        l(e0Var2);
        float f6 = -((int) ((i6 - i8) - translationX));
        View view2 = e0Var2.f23681k;
        view2.setTranslationX(f6);
        view2.setTranslationY(-((int) ((i7 - i9) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.f23714k;
        ?? obj = new Object();
        obj.f23697a = e0Var;
        obj.f23698b = e0Var2;
        obj.f23699c = i8;
        obj.f23700d = i9;
        obj.e = i6;
        obj.f23701f = i7;
        arrayList.add(obj);
        return true;
    }

    @Override // r0.AbstractC2054I
    public final void d(e0 e0Var) {
        View view = e0Var.f23681k;
        view.animate().cancel();
        ArrayList arrayList = this.f23713j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((C2072g) arrayList.get(size)).f23704a == e0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(e0Var);
                arrayList.remove(size);
            }
        }
        j(this.f23714k, e0Var);
        if (this.f23711h.remove(e0Var)) {
            view.setAlpha(1.0f);
            c(e0Var);
        }
        if (this.f23712i.remove(e0Var)) {
            view.setAlpha(1.0f);
            c(e0Var);
        }
        ArrayList arrayList2 = this.f23717n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(arrayList3, e0Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f23716m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((C2072g) arrayList5.get(size4)).f23704a == e0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(e0Var);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.f23715l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(e0Var)) {
                view.setAlpha(1.0f);
                c(e0Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f23720q.remove(e0Var);
        this.f23718o.remove(e0Var);
        this.f23721r.remove(e0Var);
        this.f23719p.remove(e0Var);
        i();
    }

    @Override // r0.AbstractC2054I
    public final void e() {
        ArrayList arrayList = this.f23713j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C2072g c2072g = (C2072g) arrayList.get(size);
            View view = c2072g.f23704a.f23681k;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(c2072g.f23704a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f23711h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((e0) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f23712i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            e0 e0Var = (e0) arrayList3.get(size3);
            e0Var.f23681k.setAlpha(1.0f);
            c(e0Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f23714k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C2071f c2071f = (C2071f) arrayList4.get(size4);
            e0 e0Var2 = c2071f.f23697a;
            if (e0Var2 != null) {
                k(c2071f, e0Var2);
            }
            e0 e0Var3 = c2071f.f23698b;
            if (e0Var3 != null) {
                k(c2071f, e0Var3);
            }
        }
        arrayList4.clear();
        if (!f()) {
            return;
        }
        ArrayList arrayList5 = this.f23716m;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
            for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                C2072g c2072g2 = (C2072g) arrayList6.get(size6);
                View view2 = c2072g2.f23704a.f23681k;
                view2.setTranslationY(0.0f);
                view2.setTranslationX(0.0f);
                c(c2072g2.f23704a);
                arrayList6.remove(size6);
                if (arrayList6.isEmpty()) {
                    arrayList5.remove(arrayList6);
                }
            }
        }
        ArrayList arrayList7 = this.f23715l;
        for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
            ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
            for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                e0 e0Var4 = (e0) arrayList8.get(size8);
                e0Var4.f23681k.setAlpha(1.0f);
                c(e0Var4);
                arrayList8.remove(size8);
                if (arrayList8.isEmpty()) {
                    arrayList7.remove(arrayList8);
                }
            }
        }
        ArrayList arrayList9 = this.f23717n;
        for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
            ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
            for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                C2071f c2071f2 = (C2071f) arrayList10.get(size10);
                e0 e0Var5 = c2071f2.f23697a;
                if (e0Var5 != null) {
                    k(c2071f2, e0Var5);
                }
                e0 e0Var6 = c2071f2.f23698b;
                if (e0Var6 != null) {
                    k(c2071f2, e0Var6);
                }
                if (arrayList10.isEmpty()) {
                    arrayList9.remove(arrayList10);
                }
            }
        }
        h(this.f23720q);
        h(this.f23719p);
        h(this.f23718o);
        h(this.f23721r);
        ArrayList arrayList11 = this.f23590b;
        if (arrayList11.size() <= 0) {
            arrayList11.clear();
            return;
        }
        throw AbstractC1854a.l(0, arrayList11);
    }

    @Override // r0.AbstractC2054I
    public final boolean f() {
        if (this.f23712i.isEmpty() && this.f23714k.isEmpty() && this.f23713j.isEmpty() && this.f23711h.isEmpty() && this.f23719p.isEmpty() && this.f23720q.isEmpty() && this.f23718o.isEmpty() && this.f23721r.isEmpty() && this.f23716m.isEmpty() && this.f23715l.isEmpty() && this.f23717n.isEmpty()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [r0.g, java.lang.Object] */
    public final boolean g(e0 e0Var, int i6, int i7, int i8, int i9) {
        View view = e0Var.f23681k;
        int translationX = i6 + ((int) view.getTranslationX());
        int translationY = i7 + ((int) e0Var.f23681k.getTranslationY());
        l(e0Var);
        int i10 = i8 - translationX;
        int i11 = i9 - translationY;
        if (i10 == 0 && i11 == 0) {
            c(e0Var);
            return false;
        }
        if (i10 != 0) {
            view.setTranslationX(-i10);
        }
        if (i11 != 0) {
            view.setTranslationY(-i11);
        }
        ArrayList arrayList = this.f23713j;
        ?? obj = new Object();
        obj.f23704a = e0Var;
        obj.f23705b = translationX;
        obj.f23706c = translationY;
        obj.f23707d = i8;
        obj.e = i9;
        arrayList.add(obj);
        return true;
    }

    public final void i() {
        if (!f()) {
            ArrayList arrayList = this.f23590b;
            if (arrayList.size() <= 0) {
                arrayList.clear();
                return;
            }
            throw AbstractC1854a.l(0, arrayList);
        }
    }

    public final void j(ArrayList arrayList, e0 e0Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C2071f c2071f = (C2071f) arrayList.get(size);
            if (k(c2071f, e0Var) && c2071f.f23697a == null && c2071f.f23698b == null) {
                arrayList.remove(c2071f);
            }
        }
    }

    public final boolean k(C2071f c2071f, e0 e0Var) {
        if (c2071f.f23698b == e0Var) {
            c2071f.f23698b = null;
        } else if (c2071f.f23697a == e0Var) {
            c2071f.f23697a = null;
        } else {
            return false;
        }
        e0Var.f23681k.setAlpha(1.0f);
        View view = e0Var.f23681k;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(e0Var);
        return true;
    }

    public final void l(e0 e0Var) {
        if (f23710s == null) {
            f23710s = new ValueAnimator().getInterpolator();
        }
        e0Var.f23681k.animate().setInterpolator(f23710s);
        d(e0Var);
    }
}
