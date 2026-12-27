package r0;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: r0.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC2047B implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23583k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f23584l;

    public /* synthetic */ RunnableC2047B(RecyclerView recyclerView, int i6) {
        this.f23583k = i6;
        this.f23584l = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        long j6;
        RecyclerView recyclerView3 = this.f23584l;
        int i6 = 1;
        switch (this.f23583k) {
            case 0:
                if (recyclerView3.f6409E && !recyclerView3.isLayoutRequested()) {
                    if (!recyclerView3.f6405C) {
                        recyclerView3.requestLayout();
                        return;
                    } else if (recyclerView3.f6415H) {
                        recyclerView3.f6413G = true;
                        return;
                    } else {
                        recyclerView3.s();
                        return;
                    }
                }
                return;
            default:
                AbstractC2054I abstractC2054I = recyclerView3.f6433W;
                if (abstractC2054I != null) {
                    C2073h c2073h = (C2073h) abstractC2054I;
                    ArrayList arrayList = c2073h.f23711h;
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = c2073h.f23713j;
                    boolean isEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = c2073h.f23714k;
                    boolean isEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = c2073h.f23712i;
                    boolean isEmpty4 = arrayList4.isEmpty();
                    if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
                        recyclerView2 = recyclerView3;
                    } else {
                        int size = arrayList.size();
                        recyclerView2 = recyclerView3;
                        int i7 = 0;
                        while (true) {
                            long j7 = c2073h.f23592d;
                            if (i7 < size) {
                                Object obj = arrayList.get(i7);
                                i7 += i6;
                                e0 e0Var = (e0) obj;
                                View view = e0Var.f23681k;
                                ViewPropertyAnimator animate = view.animate();
                                c2073h.f23720q.add(e0Var);
                                animate.setDuration(j7).alpha(0.0f).setListener(new C2068c(c2073h, e0Var, animate, view)).start();
                                arrayList = arrayList;
                                i6 = 1;
                            } else {
                                arrayList.clear();
                                if (!isEmpty2) {
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.addAll(arrayList2);
                                    c2073h.f23716m.add(arrayList5);
                                    arrayList2.clear();
                                    RunnableC2067b runnableC2067b = new RunnableC2067b(c2073h, arrayList5, 0);
                                    if (!isEmpty) {
                                        View view2 = ((C2072g) arrayList5.get(0)).f23704a.f23681k;
                                        WeakHashMap weakHashMap = O.S.f2213a;
                                        view2.postOnAnimationDelayed(runnableC2067b, j7);
                                    } else {
                                        runnableC2067b.run();
                                    }
                                }
                                if (!isEmpty3) {
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList3);
                                    c2073h.f23717n.add(arrayList6);
                                    arrayList3.clear();
                                    RunnableC2067b runnableC2067b2 = new RunnableC2067b(c2073h, arrayList6, 1);
                                    if (!isEmpty) {
                                        View view3 = ((C2071f) arrayList6.get(0)).f23697a.f23681k;
                                        WeakHashMap weakHashMap2 = O.S.f2213a;
                                        view3.postOnAnimationDelayed(runnableC2067b2, j7);
                                    } else {
                                        runnableC2067b2.run();
                                    }
                                }
                                if (!isEmpty4) {
                                    ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList4);
                                    c2073h.f23715l.add(arrayList7);
                                    arrayList4.clear();
                                    RunnableC2067b runnableC2067b3 = new RunnableC2067b(c2073h, arrayList7, 2);
                                    if (isEmpty && isEmpty2 && isEmpty3) {
                                        runnableC2067b3.run();
                                    } else {
                                        long j8 = 0;
                                        if (isEmpty) {
                                            j7 = 0;
                                        }
                                        if (!isEmpty2) {
                                            j6 = c2073h.e;
                                        } else {
                                            j6 = 0;
                                        }
                                        if (!isEmpty3) {
                                            j8 = c2073h.f23593f;
                                        }
                                        long max = Math.max(j6, j8) + j7;
                                        View view4 = ((e0) arrayList7.get(0)).f23681k;
                                        WeakHashMap weakHashMap3 = O.S.f2213a;
                                        view4.postOnAnimationDelayed(runnableC2067b3, max);
                                    }
                                }
                            }
                        }
                    }
                    recyclerView = recyclerView2;
                } else {
                    recyclerView = recyclerView3;
                }
                recyclerView.f6470x0 = false;
                return;
        }
    }
}
