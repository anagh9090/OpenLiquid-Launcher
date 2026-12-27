package V1;

import O.S;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.util.G;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.luutinhit.launcher6.RunnableC1562d;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public Object f3709a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3710b;

    /* renamed from: c, reason: collision with root package name */
    public int f3711c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3712d;

    public l(FrameLayout frameLayout) {
        this.f3711c = 500;
        this.f3712d = frameLayout;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, V1.l] */
    public static l b() {
        ?? obj = new Object();
        obj.f3710b = true;
        obj.f3711c = 0;
        return obj;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, V1.l] */
    public l a() {
        boolean z5;
        if (((k) this.f3712d) != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            T1.d[] dVarArr = (T1.d[]) this.f3709a;
            boolean z6 = this.f3710b;
            int i6 = this.f3711c;
            ?? obj = new Object();
            obj.f3712d = this;
            obj.f3709a = dVarArr;
            boolean z7 = false;
            if (dVarArr != null && z6) {
                z7 = true;
            }
            obj.f3710b = z7;
            obj.f3711c = i6;
            return obj;
        }
        throw new IllegalArgumentException("execute parameter required");
    }

    public void c() {
        this.f3710b = false;
        RunnableC1562d runnableC1562d = (RunnableC1562d) this.f3709a;
        if (runnableC1562d != null) {
            ((FrameLayout) this.f3712d).removeCallbacks(runnableC1562d);
            this.f3709a = null;
        }
    }

    public void d(int i6) {
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f3709a;
        WeakReference weakReference = bottomSheetBehavior.f16073R;
        if (weakReference != null && weakReference.get() != null) {
            this.f3711c = i6;
            if (!this.f3710b) {
                View view = (View) bottomSheetBehavior.f16073R.get();
                G g = (G) this.f3712d;
                WeakHashMap weakHashMap = S.f2213a;
                view.postOnAnimation(g);
                this.f3710b = true;
            }
        }
    }

    public void e() {
        this.f3710b = false;
        if (((RunnableC1562d) this.f3709a) == null) {
            this.f3709a = new RunnableC1562d(3, this);
        }
        ((FrameLayout) this.f3712d).postDelayed((RunnableC1562d) this.f3709a, this.f3711c);
    }

    public l(BottomSheetBehavior bottomSheetBehavior) {
        this.f3709a = bottomSheetBehavior;
        this.f3712d = new G(19, this);
    }
}
