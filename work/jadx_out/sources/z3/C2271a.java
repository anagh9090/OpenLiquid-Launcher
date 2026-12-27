package z3;

import I4.d;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import o3.RunnableC1985a;
import o3.ViewOnClickListenerC1988d;
import p3.C2012g;
import r0.AbstractC2049D;
import r0.AbstractC2082q;
import r0.e0;
import r3.C2093a;

/* renamed from: z3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2271a extends AbstractC2082q {

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC2049D f25175d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f25176f;
    public volatile boolean g;

    public C2271a(AbstractC2049D abstractC2049D, boolean z5, boolean z6) {
        d.e(abstractC2049D, "adapter");
        this.f25175d = abstractC2049D;
        this.e = z5;
        this.f25176f = z6;
    }

    @Override // r0.AbstractC2082q
    public final void a(RecyclerView recyclerView, e0 e0Var) {
        d.e(recyclerView, "recyclerView");
        d.e(e0Var, "viewHolder");
        this.g = false;
        super.a(recyclerView, e0Var);
        AbstractC2049D abstractC2049D = this.f25175d;
        if (abstractC2049D instanceof C2012g) {
            ((C2012g) abstractC2049D).getClass();
        }
    }

    @Override // r0.AbstractC2082q
    public final int f(RecyclerView recyclerView, e0 e0Var) {
        d.e(recyclerView, "recyclerView");
        d.e(e0Var, "viewHolder");
        return AbstractC2082q.k(15, 48);
    }

    @Override // r0.AbstractC2082q
    public final boolean i() {
        return this.f25176f;
    }

    @Override // r0.AbstractC2082q
    public final boolean j() {
        return this.e;
    }

    @Override // r0.AbstractC2082q
    public final boolean n(RecyclerView recyclerView, e0 e0Var, e0 e0Var2) {
        d.e(recyclerView, "recyclerView");
        d.e(e0Var, "viewHolder");
        if (this.e) {
            AbstractC2049D abstractC2049D = this.f25175d;
            if (abstractC2049D instanceof C2012g) {
                C2012g c2012g = (C2012g) abstractC2049D;
                int h6 = e0Var.h();
                int h7 = e0Var2.h();
                ArrayList arrayList = c2012g.f23452o;
                if (h6 < arrayList.size() && h7 < arrayList.size()) {
                    arrayList.add(h7, (C2093a) arrayList.remove(h6));
                    c2012g.f23586k.c(h6, h7);
                    ViewOnClickListenerC1988d viewOnClickListenerC1988d = c2012g.f23451n;
                    viewOnClickListenerC1988d.getClass();
                    new Thread(new RunnableC1985a(viewOnClickListenerC1988d, 1)).start();
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // r0.AbstractC2082q
    public final void o(e0 e0Var, int i6) {
        boolean z5;
        if (i6 != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.g = z5;
        if (i6 != 0) {
            AbstractC2049D abstractC2049D = this.f25175d;
            if (abstractC2049D instanceof C2012g) {
                ((C2012g) abstractC2049D).getClass();
            }
        }
    }

    @Override // r0.AbstractC2082q
    public final void p(e0 e0Var, int i6) {
        d.e(e0Var, "viewHolder");
        if (this.f25176f) {
            AbstractC2049D abstractC2049D = this.f25175d;
            if (abstractC2049D instanceof C2012g) {
                if (i6 != 16) {
                    if (i6 == 32) {
                        e0Var.h();
                        ((C2012g) abstractC2049D).getClass();
                        return;
                    }
                    return;
                }
                e0Var.h();
                ((C2012g) abstractC2049D).getClass();
            }
        }
    }
}
