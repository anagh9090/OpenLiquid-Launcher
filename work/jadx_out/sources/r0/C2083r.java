package r0;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* renamed from: r0.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2083r extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a, reason: collision with root package name */
    public boolean f23812a = true;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2084s f23813b;

    public C2083r(C2084s c2084s) {
        this.f23813b = c2084s;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        C2084s c2084s;
        View n2;
        e0 R5;
        if (this.f23812a && (n2 = (c2084s = this.f23813b).n(motionEvent)) != null && (R5 = c2084s.f23815B.R(n2)) != null) {
            AbstractC2082q abstractC2082q = c2084s.f23838w;
            RecyclerView recyclerView = c2084s.f23815B;
            int f6 = abstractC2082q.f(recyclerView, R5);
            WeakHashMap weakHashMap = O.S.f2213a;
            if ((AbstractC2082q.b(f6, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i6 = c2084s.f23837v;
                if (pointerId == i6) {
                    int findPointerIndex = motionEvent.findPointerIndex(i6);
                    float x2 = motionEvent.getX(findPointerIndex);
                    float y5 = motionEvent.getY(findPointerIndex);
                    c2084s.f23829n = x2;
                    c2084s.f23830o = y5;
                    c2084s.f23834s = 0.0f;
                    c2084s.f23833r = 0.0f;
                    if (c2084s.f23838w.j()) {
                        c2084s.s(R5, 2);
                    }
                }
            }
        }
    }
}
