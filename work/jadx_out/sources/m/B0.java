package m;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public final class B0 extends TouchDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final View f22340a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f22341b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f22342c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f22343d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f22344f;

    public B0(View view, Rect rect, Rect rect2) {
        super(rect, view);
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f22341b = rect3;
        Rect rect4 = new Rect();
        this.f22343d = rect4;
        Rect rect5 = new Rect();
        this.f22342c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i6 = -scaledTouchSlop;
        rect4.inset(i6, i6);
        rect5.set(rect2);
        this.f22340a = view;
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        boolean z6;
        int x2 = (int) motionEvent.getX();
        int y5 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z7 = true;
        if (action != 0) {
            if (action != 1 && action != 2) {
                if (action == 3) {
                    z6 = this.f22344f;
                    this.f22344f = false;
                }
                z5 = true;
                z7 = false;
            } else {
                z6 = this.f22344f;
                if (z6 && !this.f22343d.contains(x2, y5)) {
                    z7 = z6;
                    z5 = false;
                }
            }
            z7 = z6;
            z5 = true;
        } else {
            if (this.f22341b.contains(x2, y5)) {
                this.f22344f = true;
                z5 = true;
            }
            z5 = true;
            z7 = false;
        }
        if (!z7) {
            return false;
        }
        Rect rect = this.f22342c;
        View view = this.f22340a;
        if (z5 && !rect.contains(x2, y5)) {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        } else {
            motionEvent.setLocation(x2 - rect.left, y5 - rect.top);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}
