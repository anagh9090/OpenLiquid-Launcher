package r0;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* renamed from: r0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2080o implements InterfaceC2061P {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2084s f23792k;

    public C2080o(C2084s c2084s) {
        this.f23792k = c2084s;
    }

    @Override // r0.InterfaceC2061P
    public final void b(MotionEvent motionEvent) {
        C2084s c2084s = this.f23792k;
        c2084s.f23821H.f2272a.onTouchEvent(motionEvent);
        VelocityTracker velocityTracker = c2084s.f23817D;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (c2084s.f23837v != -1) {
            int actionMasked = motionEvent.getActionMasked();
            int findPointerIndex = motionEvent.findPointerIndex(c2084s.f23837v);
            if (findPointerIndex >= 0) {
                c2084s.k(actionMasked, findPointerIndex, motionEvent);
            }
            e0 e0Var = c2084s.f23828m;
            if (e0Var != null) {
                int i6 = 0;
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == c2084s.f23837v) {
                                    if (actionIndex == 0) {
                                        i6 = 1;
                                    }
                                    c2084s.f23837v = motionEvent.getPointerId(i6);
                                    c2084s.u(c2084s.f23840y, actionIndex, motionEvent);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        VelocityTracker velocityTracker2 = c2084s.f23817D;
                        if (velocityTracker2 != null) {
                            velocityTracker2.clear();
                        }
                    } else {
                        if (findPointerIndex >= 0) {
                            c2084s.u(c2084s.f23840y, findPointerIndex, motionEvent);
                            c2084s.q(e0Var);
                            RecyclerView recyclerView = c2084s.f23815B;
                            com.google.android.gms.ads.internal.util.G g = c2084s.f23816C;
                            recyclerView.removeCallbacks(g);
                            g.run();
                            c2084s.f23815B.invalidate();
                            return;
                        }
                        return;
                    }
                }
                c2084s.s(null, 0);
                c2084s.f23837v = -1;
            }
        }
    }

    @Override // r0.InterfaceC2061P
    public final boolean d(MotionEvent motionEvent) {
        int findPointerIndex;
        C2084s c2084s = this.f23792k;
        c2084s.f23821H.f2272a.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        C2081p c2081p = null;
        if (actionMasked == 0) {
            c2084s.f23837v = motionEvent.getPointerId(0);
            c2084s.f23829n = motionEvent.getX();
            c2084s.f23830o = motionEvent.getY();
            VelocityTracker velocityTracker = c2084s.f23817D;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            c2084s.f23817D = VelocityTracker.obtain();
            if (c2084s.f23828m == null) {
                ArrayList arrayList = c2084s.f23841z;
                if (!arrayList.isEmpty()) {
                    View n2 = c2084s.n(motionEvent);
                    int size = arrayList.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        C2081p c2081p2 = (C2081p) arrayList.get(size);
                        if (c2081p2.f23797o.f23681k == n2) {
                            c2081p = c2081p2;
                            break;
                        }
                        size--;
                    }
                }
                if (c2081p != null) {
                    c2084s.f23829n -= c2081p.f23801s;
                    c2084s.f23830o -= c2081p.f23802t;
                    e0 e0Var = c2081p.f23797o;
                    c2084s.m(e0Var, true);
                    if (c2084s.f23826k.remove(e0Var.f23681k)) {
                        c2084s.f23838w.a(c2084s.f23815B, e0Var);
                    }
                    c2084s.s(e0Var, c2081p.f23798p);
                    c2084s.u(c2084s.f23840y, 0, motionEvent);
                }
            }
        } else if (actionMasked != 3 && actionMasked != 1) {
            int i6 = c2084s.f23837v;
            if (i6 != -1 && (findPointerIndex = motionEvent.findPointerIndex(i6)) >= 0) {
                c2084s.k(actionMasked, findPointerIndex, motionEvent);
            }
        } else {
            c2084s.f23837v = -1;
            c2084s.s(null, 0);
        }
        VelocityTracker velocityTracker2 = c2084s.f23817D;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (c2084s.f23828m != null) {
            return true;
        }
        return false;
    }

    @Override // r0.InterfaceC2061P
    public final void e(boolean z5) {
        if (!z5) {
            return;
        }
        this.f23792k.s(null, 0);
    }
}
