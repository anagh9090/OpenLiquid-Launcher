package m;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import l.InterfaceC1871A;

/* renamed from: m.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC1915g0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final float f22512k;

    /* renamed from: l, reason: collision with root package name */
    public final int f22513l;

    /* renamed from: m, reason: collision with root package name */
    public final int f22514m;

    /* renamed from: n, reason: collision with root package name */
    public final View f22515n;

    /* renamed from: o, reason: collision with root package name */
    public RunnableC1913f0 f22516o;

    /* renamed from: p, reason: collision with root package name */
    public RunnableC1913f0 f22517p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f22518q;

    /* renamed from: r, reason: collision with root package name */
    public int f22519r;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f22520s = new int[2];

    public AbstractViewOnTouchListenerC1915g0(View view) {
        this.f22515n = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f22512k = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f22513l = tapTimeout;
        this.f22514m = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        RunnableC1913f0 runnableC1913f0 = this.f22517p;
        View view = this.f22515n;
        if (runnableC1913f0 != null) {
            view.removeCallbacks(runnableC1913f0);
        }
        RunnableC1913f0 runnableC1913f02 = this.f22516o;
        if (runnableC1913f02 != null) {
            view.removeCallbacks(runnableC1913f02);
        }
    }

    public abstract InterfaceC1871A b();

    public abstract boolean e();

    public boolean f() {
        InterfaceC1871A b2 = b();
        if (b2 != null && b2.a()) {
            b2.dismiss();
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (r14 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        if (r4 != 3) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z5;
        C1909d0 f6;
        boolean z6;
        boolean z7 = this.f22518q;
        View view2 = this.f22515n;
        if (z7) {
            InterfaceC1871A b2 = b();
            if (b2 != null && b2.a() && (f6 = b2.f()) != null && f6.isShown()) {
                MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f22520s;
                view2.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                f6.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean b6 = f6.b(obtainNoHistory, this.f22519r);
                obtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 1 && actionMasked != 3) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (b6) {
                }
            }
            if (f()) {
                z5 = false;
            }
            z5 = true;
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 != 0) {
                    if (actionMasked2 != 1) {
                        if (actionMasked2 == 2) {
                            int findPointerIndex = motionEvent.findPointerIndex(this.f22519r);
                            if (findPointerIndex >= 0) {
                                float x2 = motionEvent.getX(findPointerIndex);
                                float y5 = motionEvent.getY(findPointerIndex);
                                float f7 = this.f22512k;
                                float f8 = -f7;
                                if (x2 < f8 || y5 < f8 || x2 >= (view2.getRight() - view2.getLeft()) + f7 || y5 >= (view2.getBottom() - view2.getTop()) + f7) {
                                    a();
                                    view2.getParent().requestDisallowInterceptTouchEvent(true);
                                    if (e()) {
                                        z5 = true;
                                        if (z5) {
                                            long uptimeMillis = SystemClock.uptimeMillis();
                                            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                                            view2.onTouchEvent(obtain);
                                            obtain.recycle();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    a();
                } else {
                    this.f22519r = motionEvent.getPointerId(0);
                    if (this.f22516o == null) {
                        this.f22516o = new RunnableC1913f0(this, 0);
                    }
                    view2.postDelayed(this.f22516o, this.f22513l);
                    if (this.f22517p == null) {
                        this.f22517p = new RunnableC1913f0(this, 1);
                    }
                    view2.postDelayed(this.f22517p, this.f22514m);
                }
            }
            z5 = false;
            if (z5) {
            }
        }
        this.f22518q = z5;
        if (z5 || z7) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f22518q = false;
        this.f22519r = -1;
        RunnableC1913f0 runnableC1913f0 = this.f22516o;
        if (runnableC1913f0 != null) {
            this.f22515n.removeCallbacks(runnableC1913f0);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
